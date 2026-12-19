package com.nihongobuddy.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sentence_cards")
data class SentenceCardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val vocabId: Long? = null,
    val japanese: String,
    val hiraganaReading: String,
    val englishMeaning: String,
    val source: String = "seed", // "seed" | "ai" | "user"
    val boxLevel: Int = 0,
    val correctCount: Int = 0,
    val missCount: Int = 0,
    val lastShownAt: Long = 0L,
    val nextReviewAt: Long = System.currentTimeMillis()
)
