package com.artspb.composescope.core.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.artspb.composescope.domain.model.ThemeMode

private val LightColors = lightColorScheme(
    primary = ScopeBlueLight,
    onPrimary = ScopeOnBlueLight,
    primaryContainer = ScopeBlueContainerLight,
    onPrimaryContainer = ScopeOnBlueContainerLight,
    secondary = ScopeTealLight,
    onSecondary = ScopeOnTealLight,
    secondaryContainer = ScopeTealContainerLight,
    onSecondaryContainer = ScopeOnTealContainerLight,
    tertiary = ScopeAmberLight,
    onTertiary = ScopeOnAmberLight,
    tertiaryContainer = ScopeAmberContainerLight,
    onTertiaryContainer = ScopeOnAmberContainerLight,
    background = ScopeBgLight,
    onBackground = ScopeOnSurfaceLight,
    surface = ScopeSurfaceLight,
    onSurface = ScopeOnSurfaceLight,
    surfaceVariant = ScopeSurfaceVariantLight,
    onSurfaceVariant = ScopeOnSurfaceVariantLight,
    surfaceContainer = ScopeSurfaceContainerLight,
    outline = ScopeOutlineLight,
    outlineVariant = ScopeOutlineVariantLight
)

private val DarkColors = darkColorScheme(
    primary = ScopeBlueDark,
    onPrimary = ScopeOnBlueDark,
    primaryContainer = ScopeBlueContainerDark,
    onPrimaryContainer = ScopeOnBlueContainerDark,
    secondary = ScopeTealDark,
    onSecondary = ScopeOnTealDark,
    secondaryContainer = ScopeTealContainerDark,
    onSecondaryContainer = ScopeOnTealContainerDark,
    tertiary = ScopeAmberDark,
    onTertiary = ScopeOnAmberDark,
    tertiaryContainer = ScopeAmberContainerDark,
    onTertiaryContainer = ScopeOnAmberContainerDark,
    background = ScopeBgDark,
    onBackground = ScopeOnSurfaceDark,
    surface = ScopeSurfaceDark,
    onSurface = ScopeOnSurfaceDark,
    surfaceVariant = ScopeSurfaceVariantDark,
    onSurfaceVariant = ScopeOnSurfaceVariantDark,
    surfaceContainer = ScopeSurfaceContainerDark,
    outline = ScopeOutlineDark,
    outlineVariant = ScopeOutlineVariantDark
)

val ScopeShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun ComposeScopeTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !useDarkTheme
                isAppearanceLightNavigationBars = !useDarkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = if (useDarkTheme) DarkColors else LightColors,
        typography = ScopeTypography,
        shapes = ScopeShapes,
        content = content
    )
}
