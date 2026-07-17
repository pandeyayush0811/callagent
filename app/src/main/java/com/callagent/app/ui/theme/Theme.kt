package com.callagent.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Success/Warning have no Material 3 slot — use the Color.kt vals directly
// where those states appear (bubble states, match indicators).

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,
    error = RedError,
    background = BackgroundLight,
    onBackground = TextPrimaryLight,
    surface = BackgroundLight,
    onSurface = TextPrimaryLight,
    onSurfaceVariant = TextSecondary
)

private val DarkColorScheme = darkColorScheme(
    primary = BluePrimary,
    error = RedError,
    background = BackgroundDark,
    onBackground = TextPrimaryDark,
    surface = BackgroundDark,
    onSurface = TextPrimaryDark,
    onSurfaceVariant = TextSecondary
)

/**
 * App theme. Light/dark follows the system setting (04_UIUX_Spec §2:
 * "auto dark-mode support"). Dynamic color is intentionally NOT used —
 * the spec mandates the exact brand palette.
 */
@Composable
fun CallAgentTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = CallAgentTypography,
        content = content
    )
}
