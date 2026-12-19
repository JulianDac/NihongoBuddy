package com.nihongobuddy.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    @Query("SELECT * FROM vocab_entries ORDER BY createdAt DESC")
    fun observeVocab(): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocab_entries ORDER BY nextReviewAt ASC")
    suspend fun getAllVocab(): List<VocabEntity>

    @Query("SELECT COUNT(*) FROM vocab_entries")
    suspend fun getVocabCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocab(entry: VocabEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabList(entries: List<VocabEntity>)

    @Update
    suspend fun updateVocab(entry: VocabEntity)

    @Delete
    suspend fun deleteVocab(entry: VocabEntity)

    @Query("SELECT * FROM sentence_cards ORDER BY nextReviewAt ASC")
    fun observeSentences(): Flow<List<SentenceCardEntity>>

    @Query("SELECT * FROM sentence_cards ORDER BY nextReviewAt ASC, lastShownAt ASC LIMIT 1")
    suspend fun getNextDueSentence(): SentenceCardEntity?

    @Query("SELECT * FROM sentence_cards")
    suspend fun getAllSentences(): List<SentenceCardEntity>

    @Query("SELECT * FROM sentence_cards WHERE id = :id LIMIT 1")
    suspend fun getSentenceById(id: Long): SentenceCardEntity?

    @Query("SELECT COUNT(*) FROM sentence_cards")
    suspend fun getSentenceCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSentence(card: SentenceCardEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSentences(cards: List<SentenceCardEntity>)

    @Update
    suspend fun updateSentence(card: SentenceCardEntity)

    @Delete
    suspend fun deleteSentence(card: SentenceCardEntity)
}
