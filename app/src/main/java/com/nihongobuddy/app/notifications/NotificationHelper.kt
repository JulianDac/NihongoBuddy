package com.nihongobuddy.app.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.app.Person
import androidx.core.app.RemoteInput
import androidx.core.content.ContextCompat
import com.nihongobuddy.app.MainActivity
import com.nihongobuddy.app.R
import com.nihongobuddy.app.data.SentenceCardEntity

object NotificationHelper {

    const val CHANNEL_ID = "nihongo_buddy_quiz"
    const val KEY_REPLY_TEXT = "key_reply_text"

    const val ACTION_DONT_KNOW = "com.nihongobuddy.app.ACTION_DONT_KNOW"
    const val ACTION_I_KNOW = "com.nihongobuddy.app.ACTION_I_KNOW"
    const val ACTION_REPLY_READING = "com.nihongobuddy.app.ACTION_REPLY_READING"
    const val ACTION_REPLY_MEANING = "com.nihongobuddy.app.ACTION_REPLY_MEANING"
    const val ACTION_SELF_GOT_IT = "com.nihongobuddy.app.ACTION_SELF_GOT_IT"
    const val ACTION_SELF_MISSED_IT = "com.nihongobuddy.app.ACTION_SELF_MISSED_IT"
    const val ACTION_NEXT_CARD = "com.nihongobuddy.app.ACTION_NEXT_CARD"

    const val EXTRA_CARD_ID = "extra_card_id"
    const val EXTRA_NOTIFICATION_ID = "extra_notification_id"
    const val EXTRA_USER_ANSWER = "extra_user_answer"

    private val buddyPerson: Person = Person.Builder()
        .setName("NihongoBuddy")
        .setKey("nihongo_buddy")
        .build()

    fun createNotificationChannel(context: Context) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Study Messages",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "WhatsApp-style Japanese recall quizzes and reviews"
            enableVibration(true)
        }
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    private fun contentIntent(context: Context): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        return PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun actionIntent(
        context: Context,
        action: String,
        cardId: Long,
        notificationId: Int,
        mutable: Boolean = false
    ): PendingIntent {
        val intent = Intent(context, QuizActionReceiver::class.java).apply {
            this.action = action
            putExtra(EXTRA_CARD_ID, cardId)
            putExtra(EXTRA_NOTIFICATION_ID, notificationId)
        }
        val requestCode = (cardId.toInt() * 31) + action.hashCode()
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or
            if (mutable) PendingIntent.FLAG_MUTABLE else PendingIntent.FLAG_IMMUTABLE
        return PendingIntent.getBroadcast(context, requestCode, intent, flags)
    }

    private fun post(context: Context, notificationId: Int, builder: NotificationCompat.Builder) {
        if (!hasNotificationPermission(context)) return
        NotificationManagerCompat.from(context).notify(notificationId, builder.build())
    }

    /**
     * Step 1: Initial chat-style prompt showing the Japanese sentence.
     */
    fun showInitialQuiz(context: Context, card: SentenceCardEntity, notificationId: Int = 1001) {
        val now = System.currentTimeMillis()
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(card.japanese, now, buddyPerson)
            .addMessage("Do you know how to read & translate this?", now + 1, buddyPerson)

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(false)
            .addAction(
                0,
                "I know this",
                actionIntent(context, ACTION_I_KNOW, card.id, notificationId)
            )
            .addAction(
                0,
                "Don't know",
                actionIntent(context, ACTION_DONT_KNOW, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }

    /**
     * Step 2a: User tapped "Don't know" — reveal reading and meaning immediately.
     */
    fun showReveal(context: Context, card: SentenceCardEntity, notificationId: Int) {
        val now = System.currentTimeMillis()
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(card.japanese, now, buddyPerson)
            .addMessage(
                "No worries! Here it is:\nReading: ${card.hiraganaReading}\nMeaning: ${card.englishMeaning}",
                now + 1,
                buddyPerson
            )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setOnlyAlertOnce(true)
            .addAction(
                0,
                "Next sentence",
                actionIntent(context, ACTION_NEXT_CARD, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }

    /**
     * Step 2b: User tapped "I know this" — ask for either romaji reading OR English meaning via RemoteInput.
     */
    fun showReplyPrompt(
        context: Context,
        card: SentenceCardEntity,
        mode: String, // "reading" | "meaning"
        notificationId: Int
    ) {
        val isReading = mode == "reading"
        val promptText = if (isReading) {
            "Nice! Reply with the reading in romaji:"
        } else {
            "Nice! Reply with the English meaning:"
        }
        val replyLabel = if (isReading) "Type romaji..." else "Type English meaning..."
        val actionName = if (isReading) ACTION_REPLY_READING else ACTION_REPLY_MEANING

        val remoteInput = RemoteInput.Builder(KEY_REPLY_TEXT)
            .setLabel(replyLabel)
            .build()

        val replyAction = NotificationCompat.Action.Builder(
            0,
            if (isReading) "Reply reading" else "Reply meaning",
            actionIntent(context, actionName, card.id, notificationId, mutable = true)
        )
            .addRemoteInput(remoteInput)
            .setAllowGeneratedReplies(false)
            .build()

        val now = System.currentTimeMillis()
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(card.japanese, now, buddyPerson)
            .addMessage(promptText, now + 1, buddyPerson)

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOnlyAlertOnce(true)
            .addAction(replyAction)
            .addAction(
                0,
                "Show answer",
                actionIntent(context, ACTION_DONT_KNOW, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }

    /**
     * Step 3a: Auto-graded reading result (romaji → hiragana).
     */
    fun showReadingResult(
        context: Context,
        card: SentenceCardEntity,
        userInput: String,
        convertedHiragana: String,
        isCorrect: Boolean,
        notificationId: Int
    ) {
        val now = System.currentTimeMillis()
        val verdict = if (isCorrect) {
            "Spot on! 🎉\nReading: ${card.hiraganaReading}\nMeaning: ${card.englishMeaning}"
        } else {
            "Not quite — you typed: $convertedHiragana\nExpected: ${card.hiraganaReading}\nMeaning: ${card.englishMeaning}"
        }

        val userPerson = Person.Builder().setName("You").build()
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(card.japanese, now, buddyPerson)
            .addMessage(userInput, now + 1, userPerson)
            .addMessage(verdict, now + 2, buddyPerson)

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setOnlyAlertOnce(true)
            .addAction(
                0,
                "Next sentence",
                actionIntent(context, ACTION_NEXT_CARD, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }

    /**
     * Step 3b: Self-grade prompt for English meaning (type-first, then judge yourself).
     */
    fun showMeaningSelfGrade(
        context: Context,
        card: SentenceCardEntity,
        userInput: String,
        notificationId: Int
    ) {
        val now = System.currentTimeMillis()
        val userPerson = Person.Builder().setName("You").build()
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(card.japanese, now, buddyPerson)
            .addMessage(userInput, now + 1, userPerson)
            .addMessage(
                "Reference:\n${card.englishMeaning}\n(${card.hiraganaReading})\nDid you get it?",
                now + 2,
                buddyPerson
            )

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setOnlyAlertOnce(true)
            .addAction(
                0,
                "Got it",
                actionIntent(context, ACTION_SELF_GOT_IT, card.id, notificationId)
            )
            .addAction(
                0,
                "Missed it",
                actionIntent(context, ACTION_SELF_MISSED_IT, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }

    /**
     * Step 4: Brief confirmation after self-grading.
     */
    fun showSelfGradeConfirmed(
        context: Context,
        card: SentenceCardEntity,
        gotIt: Boolean,
        nextBoxLabel: String,
        notificationId: Int
    ) {
        val now = System.currentTimeMillis()
        val msg = if (gotIt) {
            "Logged as Got it! ($nextBoxLabel)\n${card.japanese} = ${card.englishMeaning}"
        } else {
            "No problem — we'll bring this one back sooner. ($nextBoxLabel)\n${card.japanese}\n${card.hiraganaReading}\n${card.englishMeaning}"
        }
        val style = NotificationCompat.MessagingStyle(buddyPerson)
            .addMessage(msg, now, buddyPerson)

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setStyle(style)
            .setContentIntent(contentIntent(context))
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOnlyAlertOnce(true)
            .addAction(
                0,
                "Next sentence",
                actionIntent(context, ACTION_NEXT_CARD, card.id, notificationId)
            )

        post(context, notificationId, builder)
    }
}
