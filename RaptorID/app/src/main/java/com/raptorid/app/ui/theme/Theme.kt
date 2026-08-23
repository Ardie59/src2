package com.raptorid.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = CanopyGreen,
    onPrimary = Cream,
    secondary = VeldGold,
    onSecondary = Charcoal,
    tertiary = SkyBlue,
    background = Cream,
    onBackground = Charcoal,
    surface = Cream,
    onSurface = Charcoal,
    error = ErrorRust,
)

private val DarkColors = darkColorScheme(
    primary = VeldGold,
    onPrimary = Charcoal,
    secondary = CanopyGreen,
    onSecondary = Cream,
    tertiary = SkyBlue,
    background = Charcoal,
    onBackground = Cream,
    surface = CanopyGreenDark,
    onSurface = Cream,
    error = ErrorRust,
)

@Composable
fun RaptorIdTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = RaptorIdTypography,
        content = content,
    )
}
