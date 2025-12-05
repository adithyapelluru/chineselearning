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
fun LessonScreen(
    words: List<Word>,
    onBack: () -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    val currentWord = if (words.isNotEmpty()) words[currentIndex] else null
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (currentWord != null) {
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
                        text = currentWord.chinese,
                        fontSize = 64.sp,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = currentWord.pinyin,
                        fontSize = 24.sp,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        text = currentWord.english,
                        fontSize = 28.sp
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text(
                        text = "Category: ${currentWord.category}",
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        if (currentIndex > 0) currentIndex--
                    },
                    enabled = currentIndex > 0
                ) {
                    Text("Previous")
                }
                
                Text(
                    text = "${currentIndex + 1} / ${words.size}",
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
                
                Button(
                    onClick = {
                        if (currentIndex < words.size - 1) currentIndex++
                    },
                    enabled = currentIndex < words.size - 1
                ) {
                    Text("Next")
                }
            }
        } else {
            Text("No words available")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(onClick = onBack) {
            Text("Back to Home")
        }
    }
}
