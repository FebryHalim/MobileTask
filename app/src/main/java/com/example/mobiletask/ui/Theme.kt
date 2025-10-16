package com.example.mobiletask.ui

import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColors(
        primary = Color(0xFF1B79B8),
        primaryVariant = Color(0xFF1BB893),
        secondary = Color(0xFF1BB893)
)

@Composable
fun PokeMobileTheme(content: @Composable () -> Unit) {
    MaterialTheme(colors = LightColors) {
        content()
    }
}
