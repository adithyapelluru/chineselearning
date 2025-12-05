package com.example.chineselearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chineselearning.ui.screens.*
import com.example.chineselearning.ui.theme.ChineseLearningTheme
import com.example.chineselearning.viewmodel.WordViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChineseLearningTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ChineseLearningApp()
                }
            }
        }
    }
}

@Composable
fun ChineseLearningApp() {
    val viewModel: WordViewModel = viewModel()
    val words by viewModel.words.collectAsState()
    
    var selectedTab by remember { mutableStateOf(0) }
    
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { },
                    label = { Text("HSK 1") },
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 }
                )
                NavigationBarItem(
                    icon = { },
                    label = { Text("Quiz") },
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> HomeScreen(
                    words = words,
                    onToggleWordLearned = { word ->
                        viewModel.toggleWordLearned(word)
                    }
                )
                1 -> TypingQuizScreen(
                    words = words.filter { it.isLearned },
                    onUpdateProgress = { word, isCorrect ->
                        viewModel.updateWordProgress(word, isCorrect)
                    }
                )
            }
        }
    }
}
