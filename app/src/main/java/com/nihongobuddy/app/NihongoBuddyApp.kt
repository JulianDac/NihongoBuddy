package com.nihongobuddy.app

import android.app.Application
import com.nihongobuddy.app.data.AppDatabase
import com.nihongobuddy.app.data.SeedData
import com.nihongobuddy.app.data.SettingsStore
import com.nihongobuddy.app.notifications.NotificationHelper
import com.nihongobuddy.app.notifications.ReminderWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class NihongoBuddyApp : Application() {
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createNotificationChannel(this)

        val settings = SettingsStore(this)
        ReminderWorker.schedule(this, settings.intervalMinutes, settings.remindersEnabled)

        appScope.launch {
            val dao = AppDatabase.getInstance(this@NihongoBuddyApp).appDao()
            if (dao.getVocabCount() == 0) {
                dao.insertVocabList(SeedData.starterVocab)
            }
            if (dao.getSentenceCount() == 0) {
                dao.insertSentences(SeedData.starterSentences)
            }
        }
    }
}
