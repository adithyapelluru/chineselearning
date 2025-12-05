package com.example.chineselearning.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val chinese: String,
    val pinyin: String,
    val english: String,
    val category: String = "General",
    val level: Int = 1,
    val timesStudied: Int = 0,
    val correctAnswers: Int = 0,
    val isLearned: Boolean = false
)
