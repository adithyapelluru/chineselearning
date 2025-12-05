package com.example.chineselearning.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = RedPrimary,
    secondary = GoldAccent,
    tertiary = RedLight
)

private val LightColorScheme = lightColorScheme(
    primary = RedPrimary,
    secondary = GoldAccent,
    tertiary = RedLight,
    background = BackgroundLight
)

@Composable
fun ChineseLearningTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
