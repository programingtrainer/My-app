package com.foodies.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val Orange = Color(0xFFFF6B35)

private val DarkColors = darkColorScheme(
    primary = Orange, onPrimary = Color.White,
    background = Color(0xFF101114), surface = Color(0xFF1B1D22),
    onBackground = Color(0xFFF2F2F2), onSurface = Color(0xFFF2F2F2)
)
private val LightColors = lightColorScheme(
    primary = Orange, onPrimary = Color.White,
    background = Color(0xFFFAF7F5), surface = Color.White
)

/** App theme: Material 3, dark/light by system, always right-to-left (Arabic first). */
@Composable
fun FoodiesTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) DarkColors else LightColors
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(colorScheme = colors, content = content)
    }
}
