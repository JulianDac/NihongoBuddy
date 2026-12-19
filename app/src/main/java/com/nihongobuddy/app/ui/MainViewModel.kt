package com.nihongobuddy.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nihongobuddy.app.data.AppDatabase
import com.nihongobuddy.app.data.SentenceCardEntity
import com.nihongobuddy.app.data.SettingsStore
import com.nihongobuddy.app.data.VocabEntity
import com.nihongobuddy.app.domain.GeminiSentenceClient
import com.nihongobuddy.app.notifications.NotificationHelper
import com.nihongobuddy.app.notifications.ReminderWorker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsUiState(
    val remindersEnabled: Boolean = true,
    val startHour: Int = 9,
    val endHour: Int = 21,
    val intervalMinutes: Int = 120,
    val preferredMode: String = "random",
    val themeMode: String = "system",
    val geminiApiKey: String = ""
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).appDao()
    private val settings = SettingsStore(application)

    val vocabList: StateFlow<List<VocabEntity>> = dao.observeVocab()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val sentenceCards: StateFlow<List<SentenceCardEntity>> = dao.observeSentences()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _settingsState = MutableStateFlow(
        SettingsUiState(
            remindersEnabled = settings.remindersEnabled,
            startHour = settings.startHour,
            endHour = settings.endHour,
            intervalMinutes = settings.intervalMinutes,
            preferredMode = settings.preferredMode,
            themeMode = settings.themeMode,
            geminiApiKey = settings.geminiApiKey
        )
    )
    val settingsState: StateFlow<SettingsUiState> = _settingsState.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _isGenerating = MutableStateFlow(false)
    val isGenerating: StateFlow<Boolean> = _isGenerating.asStateFlow()

    fun clearStatus() {
        _statusMessage.value = null
    }

    fun addVocab(japanese: String, reading: String, meaning: String) {
        val jp = japanese.trim()
        val rd = reading.trim()
        val mn = meaning.trim()
        if (jp.isEmpty() || mn.isEmpty()) {
            _statusMessage.value = "Enter at least the Japanese word and meaning."
            return
        }
        viewModelScope.launch {
            dao.insertVocab(VocabEntity(japanese = jp, reading = rd, meaning = mn, note = "Added by you"))
            _statusMessage.value = "Added $jp to your word bank."
        }
    }

    /**
     * Parses pasted lines in format: "japanese - reading - meaning" (also supports commas or tabs).
     */
    fun importVocabBatch(rawText: String) {
        val lines = rawText.lines().map { it.trim() }.filter { it.isNotEmpty() }
        if (lines.isEmpty()) {
            _statusMessage.value = "Paste one or more lines to import."
            return
        }
        val parsed = lines.mapNotNull { line ->
            val parts = when {
                line.contains("\t") -> line.split("\t")
                line.contains(" - ") -> line.split(" - ")
                line.contains(",") -> line.split(",")
                line.contains("：") -> line.split("：")
                line.contains(":") -> line.split(":")
                else -> listOf(line)
            }.map { it.trim() }.filter { it.isNotEmpty() }

            when (parts.size) {
                1 -> null
                2 -> VocabEntity(japanese = parts[0], reading = "", meaning = parts[1], note = "Imported")
                else -> VocabEntity(japanese = parts[0], reading = parts[1], meaning = parts.drop(2).joinToString(", "), note = "Imported")
            }
        }
        if (parsed.isEmpty()) {
            _statusMessage.value = "Use format: 食べる - たべる - to eat (one per line)."
            return
        }
        viewModelScope.launch {
            dao.insertVocabList(parsed)
            _statusMessage.value = "Imported ${parsed.size} word(s)."
        }
    }

    fun deleteVocab(entry: VocabEntity) {
        viewModelScope.launch { dao.deleteVocab(entry) }
    }

    fun deleteSentence(card: SentenceCardEntity) {
        viewModelScope.launch { dao.deleteSentence(card) }
    }

    fun sendTestNotification() {
        val context = getApplication<Application>()
        if (!NotificationHelper.hasNotificationPermission(context)) {
            _statusMessage.value = "Grant notification permission first."
            return
        }
        viewModelScope.launch {
            val card = dao.getNextDueSentence()
            if (card == null) {
                _statusMessage.value = "No sentence cards yet — generate or add some first."
                return@launch
            }
            dao.updateSentence(card.copy(lastShownAt = System.currentTimeMillis()))
            NotificationHelper.showInitialQuiz(context, card)
            _statusMessage.value = "Sent! Pull down the notification shade to try it."
        }
    }

    fun generateAiBatch() {
        if (_isGenerating.value) return
        viewModelScope.launch {
            _isGenerating.value = true
            val vocab = dao.getAllVocab()
            val result = GeminiSentenceClient.generateBatch(
                apiKey = settings.geminiApiKey,
                vocabList = vocab,
                count = 5
            )
            result.onSuccess { newCards ->
                dao.insertSentences(newCards)
                _statusMessage.value = "Added ${newCards.size} new AI sentence cards!"
            }.onFailure { err ->
                _statusMessage.value = err.message ?: "Failed to generate sentences."
            }
            _isGenerating.value = false
        }
    }

    fun updateReminders(enabled: Boolean, startHour: Int, endHour: Int, intervalMinutes: Int) {
        settings.remindersEnabled = enabled
        settings.startHour = startHour
        settings.endHour = endHour
        settings.intervalMinutes = intervalMinutes
        _settingsState.value = _settingsState.value.copy(
            remindersEnabled = enabled,
            startHour = startHour,
            endHour = endHour,
            intervalMinutes = intervalMinutes
        )
        ReminderWorker.schedule(getApplication(), intervalMinutes, enabled)
        _statusMessage.value = if (enabled) "Reminders scheduled every ${intervalMinutes}m." else "Reminders paused."
    }

    fun updatePreferredMode(mode: String) {
        settings.preferredMode = mode
        _settingsState.value = _settingsState.value.copy(preferredMode = mode)
    }

    fun updateThemeMode(mode: String) {
        settings.themeMode = mode
        _settingsState.value = _settingsState.value.copy(themeMode = mode)
    }

    fun updateGeminiApiKey(key: String) {
        settings.geminiApiKey = key
        _settingsState.value = _settingsState.value.copy(geminiApiKey = key.trim())
        _statusMessage.value = "Gemini API key saved."
    }
}
