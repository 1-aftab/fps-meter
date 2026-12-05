package com.rdevzph.fpsmeter.ui.theme

import com.rdevzph.fpsmeter.R

import android.content.Context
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

enum class AppThemeMode(val titleRes: Int) {
    SYSTEM(R.string.theme_follow_system),
    DARK(R.string.theme_dark),
    LIGHT(R.string.theme_light)
}

data class AppThemeSettings(
    val themeMode: AppThemeMode = AppThemeMode.SYSTEM,
    val amoledDark: Boolean = false,
    val dynamicColor: Boolean = true
) {
    companion object {
        private const val PREFS_NAME = "app_theme_prefs"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_AMOLED_DARK = "amoled_dark"
        private const val KEY_DYNAMIC_COLOR = "dynamic_color"

        fun load(context: Context): AppThemeSettings {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val modeName = prefs.getString(KEY_THEME_MODE, AppThemeMode.SYSTEM.name) ?: AppThemeMode.SYSTEM.name
            val mode = try { AppThemeMode.valueOf(modeName) } catch (e: Exception) { AppThemeMode.SYSTEM }
            val amoled = prefs.getBoolean(KEY_AMOLED_DARK, false)
            val dynamic = prefs.getBoolean(KEY_DYNAMIC_COLOR, true)
            return AppThemeSettings(mode, amoled, dynamic)
        }

        fun save(context: Context, settings: AppThemeSettings) {
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().apply {
                putString(KEY_THEME_MODE, settings.themeMode.name)
                putBoolean(KEY_AMOLED_DARK, settings.amoledDark)
                putBoolean(KEY_DYNAMIC_COLOR, settings.dynamicColor)
                apply()
            }
        }
    }
}

private val DarkColors = darkColorScheme(
    primary = Color(0xFFC9C9C9),
    onPrimary = Color(0xFF222222),
    primaryContainer = Color(0xFF303030),
    onPrimaryContainer = Color(0xFFD4D4D4),
    secondary = Color(0xFFC1C1C1),
    onSecondary = Color(0xFF2C2C2C),
    secondaryContainer = Color(0xFF434343),
    onSecondaryContainer = Color(0xFFDDDDDD),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE1E1E1),
    surface = Color(0xFF181818),
    onSurface = Color(0xFFE1E1E1),
    surfaceVariant = Color(0xFF454545),
    onSurfaceVariant = Color(0xFFC4C4C4),
    error = Color(0xFFC9C9C9),
    errorContainer = Color(0xFF2D2D2D),
    onErrorContainer = Color(0xFFE5E5E5),
)

private val AmoledDarkColors = darkColorScheme(
    primary = Color(0xFFC9C9C9),
    onPrimary = Color(0xFF222222),
    primaryContainer = Color(0xFF282828),
    onPrimaryContainer = Color(0xFFD4D4D4),
    secondary = Color(0xFFC1C1C1),
    onSecondary = Color(0xFF2C2C2C),
    secondaryContainer = Color(0xFF242424),
    onSecondaryContainer = Color(0xFFDDDDDD),
    background = Color(0xFF000000),
    onBackground = Color(0xFFEEEEEE),
    surface = Color(0xFF000000),
    onSurface = Color(0xFFEEEEEE),
    surfaceVariant = Color(0xFF141414),
    onSurfaceVariant = Color(0xFFC5C5C5),
    surfaceContainer = Color(0xFF0A0A0A),
    surfaceContainerHigh = Color(0xFF121212),
    surfaceContainerHighest = Color(0xFF1A1A1A),
    error = Color(0xFFC9C9C9),
    errorContainer = Color(0xFF2D2D2D),
    onErrorContainer = Color(0xFFE5E5E5),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF4B4B4B),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD4D4D4),
    onPrimaryContainer = Color(0xFF141414),
    secondary = Color(0xFF5F5F5F),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDDDDDD),
    onSecondaryContainer = Color(0xFF181818),
    background = Color(0xFFF8F8F8),
    onBackground = Color(0xFF1B1B1B),
    surface = Color(0xFFF8F8F8),
    onSurface = Color(0xFF1B1B1B),
    error = Color(0xFF4A4A4A),
    errorContainer = Color(0xFFE5E5E5),
    onErrorContainer = Color(0xFF141414),
)

@Composable
fun FpsMeterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit
) {
    // A fixed neutral palette keeps the app monochrome regardless of wallpaper.
    val colorScheme = when {
        isAmoled -> AmoledDarkColors
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
