package com.nihongobuddy.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nihongobuddy.app.data.SentenceCardEntity
import com.nihongobuddy.app.data.VocabEntity
import com.nihongobuddy.app.domain.SrsScheduler

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onRequestNotificationPermission: () -> Unit,
    vm: MainViewModel = viewModel()
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val vocabList by vm.vocabList.collectAsState()
    val sentenceCards by vm.sentenceCards.collectAsState()
    val settingsState by vm.settingsState.collectAsState()
    val statusMessage by vm.statusMessage.collectAsState()
    val isGenerating by vm.isGenerating.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(statusMessage) {
        statusMessage?.let {
            snackbarHostState.showSnackbar(it)
            vm.clearStatus()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "NihongoBuddy",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${vocabList.size} words · ${sentenceCards.size} sentence cards",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Style, contentDescription = "Quiz") },
                    label = { Text("Quiz") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Book, contentDescription = "Words") },
                    label = { Text("Words") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") }
                )
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> QuizTab(
                modifier = Modifier.padding(padding),
                cards = sentenceCards,
                isGenerating = isGenerating,
                onSendTestNotification = {
                    onRequestNotificationPermission()
                    vm.sendTestNotification()
                },
                onGenerateAiBatch = vm::generateAiBatch,
                onDeleteCard = vm::deleteSentence
            )
            1 -> WordsTab(
                modifier = Modifier.padding(padding),
                vocabList = vocabList,
                onAddVocab = vm::addVocab,
                onImportBatch = vm::importVocabBatch,
                onDeleteVocab = vm::deleteVocab
            )
            2 -> SettingsTab(
                modifier = Modifier.padding(padding),
                state = settingsState,
                onUpdateReminders = vm::updateReminders,
                onUpdatePreferredMode = vm::updatePreferredMode,
                onUpdateThemeMode = vm::updateThemeMode,
                onSaveApiKey = vm::updateGeminiApiKey
            )
        }
    }
}

@Composable
private fun QuizTab(
    modifier: Modifier = Modifier,
    cards: List<SentenceCardEntity>,
    isGenerating: Boolean,
    onSendTestNotification: () -> Unit,
    onGenerateAiBatch: () -> Unit,
    onDeleteCard: (SentenceCardEntity) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Try the WhatsApp-style quiz",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Tap below to send a chat notification right now. Try \"Don't know\" or \"I know this\" → quick reply right from the shade.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onSendTestNotification,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Send Quiz Now")
                        }
                        OutlinedButton(
                            onClick = onGenerateAiBatch,
                            enabled = !isGenerating
                        ) {
                            if (isGenerating) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
                            Spacer(Modifier.width(4.dp))
                            Text("AI +5")
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Queued Sentence Cards (${cards.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        items(cards, key = { it.id }) { card ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = card.japanese,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = card.hiraganaReading,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = card.englishMeaning,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            BadgePill(text = SrsScheduler.formatBoxLabel(card.boxLevel))
                            BadgePill(text = card.source.uppercase())
                            BadgePill(text = "✓ ${card.correctCount} / ✗ ${card.missCount}")
                        }
                    }
                    IconButton(onClick = { onDeleteCard(card) }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete card",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WordsTab(
    modifier: Modifier = Modifier,
    vocabList: List<VocabEntity>,
    onAddVocab: (String, String, String) -> Unit,
    onImportBatch: (String) -> Unit,
    onDeleteVocab: (VocabEntity) -> Unit
) {
    var japanese by remember { mutableStateOf("") }
    var reading by remember { mutableStateOf("") }
    var meaning by remember { mutableStateOf("") }
    var batchText by remember { mutableStateOf("") }
    var showBatch by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (showBatch) "Paste Word List" else "Add a Word",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        FilterChip(
                            selected = showBatch,
                            onClick = { showBatch = !showBatch },
                            label = { Text(if (showBatch) "Single" else "Paste List") }
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    if (!showBatch) {
                        OutlinedTextField(
                            value = japanese,
                            onValueChange = { japanese = it },
                            label = { Text("Japanese / Kanji (e.g. 食べる)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = reading,
                                onValueChange = { reading = it },
                                label = { Text("Reading (たべる)") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedTextField(
                                value = meaning,
                                onValueChange = { meaning = it },
                                label = { Text("Meaning (to eat)") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = {
                                onAddVocab(japanese, reading, meaning)
                                japanese = ""
                                reading = ""
                                meaning = ""
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Add to Word Bank")
                        }
                    } else {
                        OutlinedTextField(
                            value = batchText,
                            onValueChange = { batchText = it },
                            label = { Text("One per line: 食べる - たべる - to eat") },
                            minLines = 4,
                            maxLines = 8,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                        Button(
                            onClick = {
                                onImportBatch(batchText)
                                batchText = ""
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Import Lines")
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "Your Word Bank (${vocabList.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        items(vocabList, key = { it.id }) { word ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = word.japanese,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (word.reading.isNotBlank()) {
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = word.reading,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Text(
                            text = word.meaning,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteVocab(word) }) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "Delete word",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsTab(
    modifier: Modifier = Modifier,
    state: SettingsUiState,
    onUpdateReminders: (Boolean, Int, Int, Int) -> Unit,
    onUpdatePreferredMode: (String) -> Unit,
    onUpdateThemeMode: (String) -> Unit,
    onSaveApiKey: (String) -> Unit
) {
    var apiKeyInput by remember(state.geminiApiKey) { mutableStateOf(state.geminiApiKey) }
    var startHourText by remember(state.startHour) { mutableStateOf(state.startHour.toString()) }
    var endHourText by remember(state.endHour) { mutableStateOf(state.endHour.toString()) }
    var intervalText by remember(state.intervalMinutes) { mutableStateOf(state.intervalMinutes.toString()) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Appearance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Choose light, dark (night mode), or follow system settings.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = state.themeMode == "system",
                            onClick = { onUpdateThemeMode("system") },
                            label = { Text("System") }
                        )
                        FilterChip(
                            selected = state.themeMode == "light",
                            onClick = { onUpdateThemeMode("light") },
                            label = { Text("Light") }
                        )
                        FilterChip(
                            selected = state.themeMode == "dark",
                            onClick = { onUpdateThemeMode("dark") },
                            label = { Text("Dark") }
                        )
                    }
                }
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Scheduled Reminders", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Send quiz messages during active hours", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = state.remindersEnabled,
                            onCheckedChange = { enabled ->
                                onUpdateReminders(enabled, state.startHour, state.endHour, state.intervalMinutes)
                            }
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = startHourText,
                            onValueChange = { startHourText = it.filter(Char::isDigit).take(2) },
                            label = { Text("Start hr") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = endHourText,
                            onValueChange = { endHourText = it.filter(Char::isDigit).take(2) },
                            label = { Text("End hr") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = intervalText,
                            onValueChange = { intervalText = it.filter(Char::isDigit).take(4) },
                            label = { Text("Every (m)") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = {
                            onUpdateReminders(
                                state.remindersEnabled,
                                startHourText.toIntOrNull() ?: 9,
                                endHourText.toIntOrNull() ?: 21,
                                (intervalText.toIntOrNull() ?: 120).coerceAtLeast(15)
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save Schedule")
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("\"I know this\" Check Mode", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = state.preferredMode == "random",
                            onClick = { onUpdatePreferredMode("random") },
                            label = { Text("Random") }
                        )
                        FilterChip(
                            selected = state.preferredMode == "reading",
                            onClick = { onUpdatePreferredMode("reading") },
                            label = { Text("Romaji") }
                        )
                        FilterChip(
                            selected = state.preferredMode == "meaning",
                            onClick = { onUpdatePreferredMode("meaning") },
                            label = { Text("English") }
                        )
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("AI Sentence Generator (Gemini)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Optional for MVP: paste a Gemini API key to generate fresh sentences from your word bank.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = apiKeyInput,
                        onValueChange = { apiKeyInput = it },
                        label = { Text("Gemini API Key") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = { onSaveApiKey(apiKeyInput) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save API Key")
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgePill(text: String) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}
