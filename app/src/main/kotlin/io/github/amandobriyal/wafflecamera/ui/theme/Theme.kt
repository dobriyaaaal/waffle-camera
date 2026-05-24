package io.github.amandobriyal.wafflecamera.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val WaffleColorScheme = darkColorScheme(
    primary = Accent,
    onPrimary = PitchBlack,
    background = PitchBlack,
    onBackground = OffWhite,
    surface = PitchBlack,
    onSurface = OffWhite,
)

@Composable
fun WaffleCameraTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WaffleColorScheme,
        typography = WaffleTypography,
        content = content
    )
}
