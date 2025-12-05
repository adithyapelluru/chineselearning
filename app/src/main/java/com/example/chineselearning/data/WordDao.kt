package com.example.chineselearning.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT * FROM words ORDER BY level, category")
    fun getAllWords(): Flow<List<Word>>
    
    @Query("SELECT * FROM words WHERE level = :level")
    fun getWordsByLevel(level: Int): Flow<List<Word>>
    
    @Query("SELECT * FROM words WHERE category = :category")
    fun getWordsByCategory(category: String): Flow<List<Word>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: Word)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWords(words: List<Word>)
    
    @Update
    suspend fun updateWord(word: Word)
    
    @Delete
    suspend fun deleteWord(word: Word)
    
    @Query("DELETE FROM words")
    suspend fun deleteAllWords()
}
