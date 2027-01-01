package com.artspb.composescope.feature.module2.theme

import androidx.compose.runtime.Immutable
import com.artspb.composescope.core.util.formatDecimal

enum class ThemePaletteOption(val label: String, val primaryHex: String) {
    OCEAN("Ocean", "0xFF1D4ED8"),
    EMERALD("Emerald", "0xFF047857"),
    SUNSET("Sunset", "0xFFC2410C"),
    VIOLET("Violet", "0xFF6D28D9"),
    SLATE("Monochrome", "0xFF334155")
}

enum class ThemeShapePreset(val label: String, val smallDp: Int, val mediumDp: Int, val largeDp: Int) {
    SHARP("Sharp", 2, 4, 6),
    DEFAULT("Default", 8, 14, 20),
    PILL("Rounded / Pill", 16, 24, 28)
}

@Immutable
data class ThemeLabState(
    val palette: ThemePaletteOption = ThemePaletteOption.OCEAN,
    val darkPreview: Boolean = false,
    val shapePreset: ThemeShapePreset = ThemeShapePreset.DEFAULT,
    val fontScale: Float = 1.0f
)

object ThemeLabCodeGen {

    fun generate(state: ThemeLabState): String {
        val schemeFn = if (state.darkPreview) "darkColorScheme" else "lightColorScheme"
        val scaleStr = formatDecimal(state.fontScale, 2)
        return buildString {
            appendLine("val customColors = $schemeFn(")
            appendLine("    primary = Color(${state.palette.primaryHex})")
            appendLine(")")
            appendLine("val customShapes = Shapes(")
            appendLine("    small = RoundedCornerShape(${state.shapePreset.smallDp}.dp),")
            appendLine("    medium = RoundedCornerShape(${state.shapePreset.mediumDp}.dp),")
            appendLine("    large = RoundedCornerShape(${state.shapePreset.largeDp}.dp)")
            appendLine(")")
            appendLine("")
            appendLine("val density = LocalDensity.current")
            appendLine("CompositionLocalProvider(")
            appendLine("    LocalDensity provides Density(density.density, fontScale = ${scaleStr}f)")
            appendLine(") {")
            appendLine("    MaterialTheme(colorScheme = customColors, shapes = customShapes) {")
            appendLine("        PreviewCard()")
            appendLine("    }")
            append("}")
        }
    }
}
