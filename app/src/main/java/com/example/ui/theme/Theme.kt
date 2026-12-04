package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PurpleLightEADD,
    onPrimary = PurpleDark2100,
    primaryContainer = Purple6750,
    onPrimaryContainer = Color.White,
    secondary = Amber600,
    background = Color(0xFF141218),
    surface = Color(0xFF1D1B20),
    onBackground = Color(0xFFE6E0E9),
    onSurface = Color(0xFFE6E0E9),
    surfaceVariant = Color(0xFF49454F),
    onSurfaceVariant = Color(0xFFCAC4D0)
)

private val LightColorScheme = lightColorScheme(
    primary = Purple6750,
    onPrimary = Color.White,
    primaryContainer = PurpleLightEADD,
    onPrimaryContainer = PurpleDark2100,
    secondary = Amber600,
    secondaryContainer = Amber100,
    background = BackgroundFDF8,
    surface = Color.White,
    onBackground = OnSurface1C1B,
    onSurface = OnSurface1C1B,
    surfaceVariant = SurfaceF3ED,
    onSurfaceVariant = OnSurfaceVariant4945
)

@Composable
fun BuildYouTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

