package com.storypocket.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFFFF8FA3),
    secondary = Color(0xFF7FB5FF),
    background = Color(0xFFFFF9F0),
    surface = Color(0xFFFFFDF8),
    surfaceVariant = Color(0xFFF6EFE6),
    onPrimary = Color.White,
    onBackground = Color(0xFF3A2E2E),
    onSurface = Color(0xFF3A2E2E),
    onSurfaceVariant = Color(0xFF7A6356),
    outline = Color(0xFFD6C7BA)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF8FA3),
    secondary = Color(0xFF7FB5FF),
    background = Color(0xFF2B2530),
    surface = Color(0xFF3A3242),
    surfaceVariant = Color(0xFF473E50),
    onPrimary = Color.White,
    onBackground = Color(0xFFF5EFE6),
    onSurface = Color(0xFFF5EFE6),
    onSurfaceVariant = Color(0xFFCBBFD1),
    outline = Color(0xFF6B5F75)
)

/** 夜间模式 / 睡前模式都走深色配色，画面变暗变暖。 */
@Composable
fun StoryPocketTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}
