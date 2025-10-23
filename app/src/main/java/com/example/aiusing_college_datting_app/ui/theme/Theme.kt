package com.example.aiusing_college_datting_app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val FuturisticDarkColorScheme = darkColorScheme(
    primary = NeonBlue,
    secondary = NeonPink,
    tertiary = NeonPurple,
    background = DarkBackground,
    surface = DarkBackground,
    onPrimary = NeonYellow,
    onSecondary = NeonGreen,
    onTertiary = NeonYellow,
    onBackground = NeonBlue,
    onSurface = NeonPink
)

private val FuturisticLightColorScheme = lightColorScheme(
    primary = NeonPink,
    secondary = NeonBlue,
    tertiary = NeonPurple,
    background = LightBackground,
    surface = LightBackground,
    onPrimary = NeonPurple,
    onSecondary = NeonGreen,
    onTertiary = NeonYellow,
    onBackground = NeonBlue,
    onSurface = NeonPink
)

@Composable
fun Aiusing_college_datting_appTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) FuturisticDarkColorScheme else FuturisticLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}