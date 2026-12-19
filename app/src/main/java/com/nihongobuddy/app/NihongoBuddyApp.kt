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
            if (settings.seedVersion < SeedData.SEED_VERSION) {
                val existingVocab = dao.getAllVocab().map { it.japanese }.toSet()
                val newVocab = SeedData.starterVocab.filter { it.japanese !in existingVocab }
                if (newVocab.isNotEmpty()) {
                    dao.insertVocabList(newVocab)
                }

                val existingSentences = dao.getAllSentences().map { it.japanese }.toSet()
                val newSentences = SeedData.starterSentences.filter { it.japanese !in existingSentences }
                if (newSentences.isNotEmpty()) {
                    dao.insertSentences(newSentences)
                }

                settings.seedVersion = SeedData.SEED_VERSION
            }
        }
    }
}
