package com.example.chineselearning.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.chineselearning.data.Word
import com.example.chineselearning.data.WordDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WordViewModel(application: Application) : AndroidViewModel(application) {
    private val wordDao = WordDatabase.getDatabase(application).wordDao()
    
    private val _words = MutableStateFlow<List<Word>>(emptyList())
    val words: StateFlow<List<Word>> = _words
    
    private val _currentWord = MutableStateFlow<Word?>(null)
    val currentWord: StateFlow<Word?> = _currentWord
    
    init {
        loadWords()
    }
    
    private fun loadWords() {
        viewModelScope.launch {
            wordDao.getAllWords().collect { wordList ->
                _words.value = wordList
            }
        }
    }
    
    fun getWordsByLevel(level: Int) {
        viewModelScope.launch {
            wordDao.getWordsByLevel(level).collect { wordList ->
                _words.value = wordList
            }
        }
    }
    
    fun getWordsByCategory(category: String) {
        viewModelScope.launch {
            wordDao.getWordsByCategory(category).collect { wordList ->
                _words.value = wordList
            }
        }
    }
    
    fun updateWordProgress(word: Word, isCorrect: Boolean) {
        viewModelScope.launch {
            val updatedWord = word.copy(
                timesStudied = word.timesStudied + 1,
                correctAnswers = if (isCorrect) word.correctAnswers + 1 else word.correctAnswers
            )
            wordDao.updateWord(updatedWord)
        }
    }
    
    fun setCurrentWord(word: Word) {
        _currentWord.value = word
    }
    
    fun toggleWordLearned(word: Word) {
        viewModelScope.launch {
            val updatedWord = word.copy(isLearned = !word.isLearned)
            wordDao.updateWord(updatedWord)
        }
    }
}
