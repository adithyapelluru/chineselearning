package com.example.chineselearning.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.data.Word

@Composable
fun TypingQuizScreen(
    words: List<Word>,
    onUpdateProgress: (Word, Boolean) -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var pinyinInput by remember { mutableStateOf("") }
    var englishInput by remember { mutableStateOf("") }
    var showResult by remember { mutableStateOf(false) }
    var isPinyinCorrect by remember { mutableStateOf(false) }
    var isEnglishCorrect by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var totalAttempts by remember { mutableStateOf(0) }
    
    // Menu and settings
    var showMenu by remember { mutableStateOf(false) }
    var showLimitDialog by remember { mutableStateOf(false) }
    var isRandomOrder by remember { mutableStateOf(false) }
    var wordLimit by remember { mutableStateOf<Int?>(null) }
    var limitInput by remember { mutableStateOf("") }
    
    // Process words based on settings
    val processedWords = remember(words, isRandomOrder, wordLimit) {
        // First, take the limit (first N checked items)
        var result = if (wordLimit != null && wordLimit!! > 0) {
            words.take(wordLimit!!)
        } else {
            words
        }
        
        // Then apply random order if enabled
        if (isRandomOrder) {
            result.shuffled()
        } else {
            result
        }
    }
    
    val currentWord = if (processedWords.isNotEmpty() && currentIndex < processedWords.size) 
        processedWords[currentIndex] else null
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (words.isEmpty()) {
            // No learned words
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "No words to quiz!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Check some words in the HSK 1 tab first",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        } else if (currentWord != null) {
            // Progress indicator with menu
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Word ${currentIndex + 1} of ${processedWords.size}",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.secondary
                )
                
                Box {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu"
                        )
                    }
                    
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { 
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Checkbox(
                                        checked = isRandomOrder,
                                        onCheckedChange = null
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Random Order")
                                }
                            },
                            onClick = {
                                isRandomOrder = !isRandomOrder
                                currentIndex = 0
                                score = 0
                                totalAttempts = 0
                                pinyinInput = ""
                                englishInput = ""
                                showResult = false
                                showMenu = false
                            }
                        )
                        
                        DropdownMenuItem(
                            text = { Text("Limit Words...") },
                            onClick = {
                                showMenu = false
                                showLimitDialog = true
                            }
                        )
                    }
                }
            }
            
            // Limit Dialog
            if (showLimitDialog) {
                AlertDialog(
                    onDismissRequest = { showLimitDialog = false },
                    title = { Text("Limit Number of Words") },
                    text = {
                        Column {
                            Text("Enter how many words to practice (max ${words.size}):")
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedTextField(
                                value = limitInput,
                                onValueChange = { limitInput = it },
                                label = { Text("Number of words") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                singleLine = true
                            )
                            if (wordLimit != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "Current limit: $wordLimit words",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                val limit = limitInput.toIntOrNull()
                                if (limit != null && limit > 0) {
                                    wordLimit = limit.coerceAtMost(words.size)
                                    currentIndex = 0
                                    score = 0
                                    totalAttempts = 0
                                    pinyinInput = ""
                                    englishInput = ""
                                    showResult = false
                                }
                                showLimitDialog = false
                                limitInput = ""
                            }
                        ) {
                            Text("Apply")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                wordLimit = null
                                currentIndex = 0
                                score = 0
                                totalAttempts = 0
                                pinyinInput = ""
                                englishInput = ""
                                showResult = false
                                showLimitDialog = false
                                limitInput = ""
                            }
                        ) {
                            Text("Remove Limit")
                        }
                    }
                )
            }
            
            // Score
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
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
                    Text("Score: $score / ${totalAttempts * 2}", fontWeight = FontWeight.Bold)
                    Text("Accuracy: ${if (totalAttempts > 0) (score * 100 / (totalAttempts * 2)) else 0}%")
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Chinese word display
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = currentWord.chinese,
                        fontSize = 72.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Pinyin input
            OutlinedTextField(
                value = pinyinInput,
                onValueChange = { pinyinInput = it },
                label = { Text("Type Pinyin") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !showResult,
                singleLine = true,
                isError = showResult && !isPinyinCorrect,
                supportingText = {
                    if (showResult) {
                        Text(
                            text = if (isPinyinCorrect) "✓ Correct!" else "✗ Correct: ${currentWord.pinyin}",
                            color = if (isPinyinCorrect) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // English input
            OutlinedTextField(
                value = englishInput,
                onValueChange = { englishInput = it },
                label = { Text("Type English") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !showResult,
                singleLine = true,
                isError = showResult && !isEnglishCorrect,
                supportingText = {
                    if (showResult) {
                        Text(
                            text = if (isEnglishCorrect) "✓ Correct!" else "✗ Correct: ${currentWord.english}",
                            color = if (isEnglishCorrect) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Action buttons
            if (!showResult) {
                Button(
                    onClick = {
                        isPinyinCorrect = pinyinInput.trim().equals(currentWord.pinyin, ignoreCase = true)
                        isEnglishCorrect = englishInput.trim().equals(currentWord.english, ignoreCase = true)
                        showResult = true
                        totalAttempts++
                        if (isPinyinCorrect) score++
                        if (isEnglishCorrect) score++
                        
                        val bothCorrect = isPinyinCorrect && isEnglishCorrect
                        onUpdateProgress(currentWord, bothCorrect)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = pinyinInput.isNotBlank() && englishInput.isNotBlank()
                ) {
                    Text("Check Answer", fontSize = 18.sp)
                }
            } else {
                Button(
                    onClick = {
                        if (currentIndex < processedWords.size - 1) {
                            currentIndex++
                            pinyinInput = ""
                            englishInput = ""
                            showResult = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (currentIndex < processedWords.size - 1) "Next Word" else "Finish",
                        fontSize = 18.sp
                    )
                }
            }
            
            // Skip button
            if (!showResult) {
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        if (currentIndex < processedWords.size - 1) {
                            currentIndex++
                            pinyinInput = ""
                            englishInput = ""
                            showResult = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Skip")
                }
            }
        }
    }
}
