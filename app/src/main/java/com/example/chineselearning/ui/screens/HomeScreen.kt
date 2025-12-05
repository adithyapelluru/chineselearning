package com.example.chineselearning.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.data.Word

@Composable
fun HomeScreen(
    words: List<Word>,
    onToggleWordLearned: (Word) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "学习中文",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            
            Text(
                text = "HSK 1.0 (2024) - 500 Words",
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            // Progress Stats
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${words.size}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Total", fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${words.count { it.isLearned }}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text("Learned", fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${words.size - words.count { it.isLearned }}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Remaining", fontSize = 12.sp)
                    }
                }
            }
        }
        
        // Vocabulary List
        VocabularyList(words, onToggleWordLearned)
    }
}

@Composable
fun VocabularyList(
    words: List<Word>,
    onToggleWordLearned: (Word) -> Unit
) {
    val groupedWords = words.groupBy { it.category }
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        groupedWords.forEach { (category, categoryWords) ->
            item {
                Text(
                    text = category,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
            
            items(categoryWords) { word ->
                WordItem(word = word, onToggleLearned = { onToggleWordLearned(word) })
            }
            
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun WordItem(
    word: Word,
    onToggleLearned: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = word.isLearned,
            onCheckedChange = { onToggleLearned() },
            modifier = Modifier.padding(end = 8.dp)
        )
        
        Text(
            text = word.chinese,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(60.dp)
        )
        
        Text(
            text = word.pinyin,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.width(100.dp)
        )
        
        Text(
            text = word.english,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
    }
}


