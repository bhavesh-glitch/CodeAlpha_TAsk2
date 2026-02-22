package com.example.randomquoteapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// ── Colour palette ────────────────────────────────────────────────────────────────────────────────

private val DeepPurple   = Color(0xFF6750A4)
private val LightPurple  = Color(0xFFD0BCFF)
private val SoftCream    = Color(0xFFFFFBFE)
private val DeepSurface  = Color(0xFF1C1B1F)

private val LightColors = lightColorScheme(
    primary          = DeepPurple,
    onPrimary        = Color.White,
    primaryContainer = Color(0xFFEADDFF),
    secondary        = Color(0xFF625B71),
    background       = SoftCream,
    surface          = SoftCream,
    surfaceVariant   = Color(0xFFF3EDF7),
    onSurface        = Color(0xFF1C1B1F),
    onSurfaceVariant = Color(0xFF49454F)
)

private val DarkColors = darkColorScheme(
    primary          = LightPurple,
    onPrimary        = Color(0xFF381E72),
    primaryContainer = Color(0xFF4F378B),
    secondary        = Color(0xFFCCC2DC),
    background       = DeepSurface,
    surface          = DeepSurface,
    surfaceVariant   = Color(0xFF49454F),
    onSurface        = Color(0xFFE6E1E5),
    onSurfaceVariant = Color(0xFFCAC4D0)
)

/**
 * App-wide Material 3 theme with dynamic colour support on Android 12+.
 */
@Composable
fun RandomQuoteAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,          // Uses wallpaper-derived colours on API 31+
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else           dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else      -> LightColors
    }

    // Tint the status bar to match the app background
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = Typography,
        content     = content
    )
}
