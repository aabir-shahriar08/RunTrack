package com.abir.runtrack.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.Font

private val RunTrackColors = darkColorScheme(
    primary = Color(0xFFB8FF4A),
    onPrimary = Color(0xFF111A0F),
    secondary = Color(0xFF8FCB5B),
    background = Color(0xFF090E0B),
    surface = Color(0xFF121B15),
    onBackground = Color(0xFFF0F6EE),
    onSurface = Color(0xFFF0F6EE)
)

// The chosen Manrope family is downloaded through Android's Google Fonts
// provider when online and then cached by the platform. System Sans is fallback.
private val Manrope = FontFamily(
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Normal),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Medium),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.SemiBold),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Manrope"), weight = FontWeight.ExtraBold)
)

@Composable
fun RunTrackTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RunTrackColors,
        typography = Typography(fontFamily = Manrope),
        content = content
    )
}
