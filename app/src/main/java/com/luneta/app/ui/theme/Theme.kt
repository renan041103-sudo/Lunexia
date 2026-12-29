package com.luneta.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val LunexiaColorScheme = darkColorScheme(
    primary = LunexiaPurple,
    onPrimary = LunexiaBackground,
    secondary = LunexiaRed,
    onSecondary = LunexiaText,
    background = LunexiaBackground,
    onBackground = LunexiaText,
    surface = LunexiaSurface,
    onSurface = LunexiaText,
    surfaceVariant = LunexiaSurfaceElevated,
    onSurfaceVariant = LunexiaMuted,
)

@Composable
fun LunexiaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LunexiaColorScheme,
        content = content,
    )
}
