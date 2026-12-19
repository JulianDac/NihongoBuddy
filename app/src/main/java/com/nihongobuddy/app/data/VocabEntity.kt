package com.nihongobuddy.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vocab_entries")
data class VocabEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val japanese: String,
    val reading: String,
    val meaning: String,
    val note: String = "",
    val boxLevel: Int = 0,
    val correctCount: Int = 0,
    val missCount: Int = 0,
    val nextReviewAt: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis()
)
