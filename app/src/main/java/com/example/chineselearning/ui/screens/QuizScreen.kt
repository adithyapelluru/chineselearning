package com.example.chineselearning.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.data.Word

@Composable
fun QuizScreen(
    words: List<Word>,
    onUpdateProgress: (Word, Boolean) -> Unit,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var showAnswer by remember { mutableStateOf(false) }
    var selectedAnswer by remember { mutableStateOf("") }
    var quizComplete by remember { mutableStateOf(false) }
    
    val shuffledWords = remember { words.shuffled().take(10) }
    val currentWord = if (shuffledWords.isNotEmpty() && currentIndex < shuffledWords.size) 
        shuffledWords[currentIndex] else null
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (!quizComplete && currentWord != null) {
            Text(
                text = "Question ${currentIndex + 1} of ${shuffledWords.size}",
                fontSize = 18.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "What does this mean?",
                        fontSize = 20.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    Text(
                        text = currentWord.chinese,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = currentWord.pinyin,
                        fontSize = 20.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            
            // Answer options
            val options = remember(currentWord) {
                (words.map { it.english }.shuffled().take(3) + currentWord.english).shuffled()
            }
            
            options.forEach { option ->
                Button(
                    onClick = {
                        selectedAnswer = option
                        showAnswer = true
                        val isCorrect = option == currentWord.english
                        if (isCorrect) score++
                        onUpdateProgress(currentWord, isCorrect)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    enabled = !showAnswer,
                    colors = if (showAnswer && option == currentWord.english) {
                        ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                    } else {
                        ButtonDefaults.buttonColors()
                    }
                ) {
                    Text(option)
                }
            }
            
            if (showAnswer) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (selectedAnswer == currentWord.english) "Correct! ✓" else "Incorrect ✗",
                    fontSize = 20.sp,
                    color = if (selectedAnswer == currentWord.english) 
                        MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(onClick = {
                    if (currentIndex < shuffledWords.size - 1) {
                        currentIndex++
                        showAnswer = false
                        selectedAnswer = ""
                    } else {
                        quizComplete = true
                    }
                }) {
                    Text("Next")
                }
            }
        } else {
            // Quiz complete
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Quiz Complete!",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Your Score: $score / ${shuffledWords.size}",
                        fontSize = 24.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "${(score * 100 / shuffledWords.size)}%",
                        fontSize = 32.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = onBack) {
                Text("Back to Home")
            }
        }
    }
}
