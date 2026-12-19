package com.nihongobuddy.app.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import com.nihongobuddy.app.data.AppDatabase
import com.nihongobuddy.app.data.SettingsStore
import com.nihongobuddy.app.domain.RomajiToKana
import com.nihongobuddy.app.domain.SrsScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.random.Random

class QuizActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        val cardId = intent.getLongExtra(NotificationHelper.EXTRA_CARD_ID, -1L)
        val notificationId = intent.getIntExtra(NotificationHelper.EXTRA_NOTIFICATION_ID, 1001)
        val replyText = RemoteInput.getResultsFromIntent(intent)
            ?.getCharSequence(NotificationHelper.KEY_REPLY_TEXT)
            ?.toString()
            ?.trim()
            .orEmpty()

        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val dao = AppDatabase.getInstance(context).appDao()
                val settings = SettingsStore(context)

                if (action == NotificationHelper.ACTION_NEXT_CARD) {
                    val nextCard = dao.getNextDueSentence() ?: return@launch
                    dao.updateSentence(nextCard.copy(lastShownAt = System.currentTimeMillis()))
                    NotificationHelper.showInitialQuiz(context, nextCard, notificationId)
                    return@launch
                }

                val card = dao.getSentenceById(cardId) ?: return@launch
                val now = System.currentTimeMillis()

                when (action) {
                    NotificationHelper.ACTION_DONT_KNOW -> {
                        val srs = SrsScheduler.calculate(card.boxLevel, wasCorrect = false, now = now)
                        dao.updateSentence(
                            card.copy(
                                boxLevel = srs.nextBoxLevel,
                                missCount = card.missCount + 1,
                                lastShownAt = now,
                                nextReviewAt = srs.nextReviewAt
                            )
                        )
                        NotificationHelper.showReveal(context, card, notificationId)
                    }

                    NotificationHelper.ACTION_I_KNOW -> {
                        val mode = when (settings.preferredMode) {
                            "reading" -> "reading"
                            "meaning" -> "meaning"
                            else -> if (Random.nextBoolean()) "reading" else "meaning"
                        }
                        NotificationHelper.showReplyPrompt(context, card, mode, notificationId)
                    }

                    NotificationHelper.ACTION_REPLY_READING -> {
                        val converted = RomajiToKana.toHiragana(replyText)
                        val isCorrect = RomajiToKana.isReadingMatch(replyText, card.hiraganaReading)
                        val srs = SrsScheduler.calculate(card.boxLevel, wasCorrect = isCorrect, now = now)
                        dao.updateSentence(
                            card.copy(
                                boxLevel = srs.nextBoxLevel,
                                correctCount = if (isCorrect) card.correctCount + 1 else card.correctCount,
                                missCount = if (!isCorrect) card.missCount + 1 else card.missCount,
                                lastShownAt = now,
                                nextReviewAt = srs.nextReviewAt
                            )
                        )
                        NotificationHelper.showReadingResult(
                            context = context,
                            card = card,
                            userInput = replyText.ifBlank { "(empty)" },
                            convertedHiragana = converted.ifBlank { "(empty)" },
                            isCorrect = isCorrect,
                            notificationId = notificationId
                        )
                    }

                    NotificationHelper.ACTION_REPLY_MEANING -> {
                        NotificationHelper.showMeaningSelfGrade(
                            context = context,
                            card = card,
                            userInput = replyText.ifBlank { "(empty)" },
                            notificationId = notificationId
                        )
                    }

                    NotificationHelper.ACTION_SELF_GOT_IT -> {
                        val srs = SrsScheduler.calculate(card.boxLevel, wasCorrect = true, now = now)
                        dao.updateSentence(
                            card.copy(
                                boxLevel = srs.nextBoxLevel,
                                correctCount = card.correctCount + 1,
                                lastShownAt = now,
                                nextReviewAt = srs.nextReviewAt
                            )
                        )
                        NotificationHelper.showSelfGradeConfirmed(
                            context = context,
                            card = card,
                            gotIt = true,
                            nextBoxLabel = SrsScheduler.formatBoxLabel(srs.nextBoxLevel),
                            notificationId = notificationId
                        )
                    }

                    NotificationHelper.ACTION_SELF_MISSED_IT -> {
                        val srs = SrsScheduler.calculate(card.boxLevel, wasCorrect = false, now = now)
                        dao.updateSentence(
                            card.copy(
                                boxLevel = srs.nextBoxLevel,
                                missCount = card.missCount + 1,
                                lastShownAt = now,
                                nextReviewAt = srs.nextReviewAt
                            )
                        )
                        NotificationHelper.showSelfGradeConfirmed(
                            context = context,
                            card = card,
                            gotIt = false,
                            nextBoxLabel = SrsScheduler.formatBoxLabel(srs.nextBoxLevel),
                            notificationId = notificationId
                        )
                    }
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
