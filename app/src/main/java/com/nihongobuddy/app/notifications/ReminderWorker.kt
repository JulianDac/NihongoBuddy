package com.nihongobuddy.app.notifications

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.nihongobuddy.app.data.AppDatabase
import com.nihongobuddy.app.data.SettingsStore
import java.util.Calendar
import java.util.concurrent.TimeUnit

class ReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val settings = SettingsStore(applicationContext)
        if (!settings.remindersEnabled) return Result.success()

        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val inWindow = if (settings.startHour <= settings.endHour) {
            hour in settings.startHour..settings.endHour
        } else {
            hour >= settings.startHour || hour <= settings.endHour
        }
        if (!inWindow) return Result.success()

        val dao = AppDatabase.getInstance(applicationContext).appDao()
        val card = dao.getNextDueSentence() ?: return Result.success()
        dao.updateSentence(card.copy(lastShownAt = System.currentTimeMillis()))
        NotificationHelper.showInitialQuiz(applicationContext, card)
        return Result.success()
    }

    companion object {
        private const val WORK_NAME = "nihongo_buddy_reminders"

        fun schedule(context: Context, intervalMinutes: Int, enabled: Boolean) {
            val manager = WorkManager.getInstance(context)
            if (!enabled) {
                manager.cancelUniqueWork(WORK_NAME)
                return
            }
            val safeInterval = intervalMinutes.coerceAtLeast(15).toLong()
            val request = PeriodicWorkRequestBuilder<ReminderWorker>(
                safeInterval, TimeUnit.MINUTES,
                (safeInterval / 3).coerceAtLeast(5), TimeUnit.MINUTES
            ).build()

            manager.enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
        }
    }
}
