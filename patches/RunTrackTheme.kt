package com.abir.runtrack.ui

import com.abir.runtrack.R
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

private val RunTrackColors = darkColorScheme(
    primary = Color(0xFFB8FF4A),
    onPrimary = Color(0xFF111A0F),
    secondary = Color(0xFF8FCB5B),
    background = Color(0xFF090E0B),
    surface = Color(0xFF121B15),
    onBackground = Color(0xFFF0F6EE),
    onSurface = Color(0xFFF0F6EE)
)

// Manrope is downloaded during the APK build and packaged as an Android font
// resource, so it works offline and does not need Google Play font-provider APIs.
private val Manrope = FontFamily(
    Font(R.font.manrope_variable, weight = FontWeight.Normal),
    Font(R.font.manrope_variable, weight = FontWeight.Medium),
    Font(R.font.manrope_variable, weight = FontWeight.SemiBold),
    Font(R.font.manrope_variable, weight = FontWeight.Bold),
    Font(R.font.manrope_variable, weight = FontWeight.ExtraBold)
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
