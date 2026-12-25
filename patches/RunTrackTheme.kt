package com.abir.runtrack.ui

import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont

private val RunTrackColors = darkColorScheme(
    primary = Color(0xFFB8FF4A),
    onPrimary = Color(0xFF111A0F),
    secondary = Color(0xFF8FCB5B),
    background = Color(0xFF090E0B),
    surface = Color(0xFF121B15),
    onBackground = Color(0xFFF0F6EE),
    onSurface = Color(0xFFF0F6EE)
)

// Manrope is applied through Material 3's public LocalTextStyle API.
// This avoids relying on the internal Typography constructor.
private val Manrope = FontFamily(
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Normal),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Medium),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.SemiBold),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.ExtraBold)
)

@Composable
fun RunTrackTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = RunTrackColors) {
        ProvideTextStyle(
            value = LocalTextStyle.current.copy(fontFamily = Manrope),
            content = content
        )
    }
}
