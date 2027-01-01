package com.artspb.composescope.feature.module2.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.util.formatDecimal
import kotlin.math.roundToInt

@Composable
fun ThemeLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m2 = strings.m2
    var state by remember { mutableStateOf(ThemeLabState()) }
    val liveCode = remember(state) { ThemeLabCodeGen.generate(state) }

    LabScaffold(
        title = m2.themeTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = ThemeLabState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m2.themeTheory,
        trySteps = m2.themeTrySteps,
        previewContent = {
            val baseDensity = LocalDensity.current
            val localColorScheme = remember(state.palette, state.darkPreview) {
                buildLocalColorScheme(state.palette, state.darkPreview)
            }
            val localShapes = remember(state.shapePreset) {
                Shapes(
                    small = RoundedCornerShape(state.shapePreset.smallDp.dp),
                    medium = RoundedCornerShape(state.shapePreset.mediumDp.dp),
                    large = RoundedCornerShape(state.shapePreset.largeDp.dp)
                )
            }

            PreviewStageBox(
                height = 230.dp,
                badge = "${state.palette.label} · ${"${formatDecimal(state.fontScale, 2)}x"}"
            ) {
                CompositionLocalProvider(
                    LocalDensity provides Density(baseDensity.density, fontScale = state.fontScale)
                ) {
                    MaterialTheme(
                        colorScheme = localColorScheme,
                        shapes = localShapes
                    ) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(0.94f),
                            shape = MaterialTheme.shapes.large,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            shadowElevation = 2.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = m2.themePreviewCardTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    SmallFloatingActionButton(
                                        onClick = {},
                                        shape = MaterialTheme.shapes.medium,
                                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ) {
                                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                                    }
                                }

                                Text(
                                    text = m2.themePreviewCardBody,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2
                                )

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Button(
                                        onClick = {},
                                        shape = MaterialTheme.shapes.medium
                                    ) {
                                        Text(m2.themePreviewPrimaryBtn)
                                    }
                                    AssistChip(
                                        onClick = {},
                                        shape = MaterialTheme.shapes.small,
                                        label = { Text(m2.themePreviewChip) }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m2.themePalette) {
                ChipSelectorGroup(
                    label = m2.themePalette,
                    options = ThemePaletteOption.entries,
                    selected = state.palette,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(palette = it) }
                )
                LabeledSwitch(
                    label = m2.themeDarkPreview,
                    checked = state.darkPreview,
                    onCheckedChange = { state = state.copy(darkPreview = it) }
                )
            }

            ControlSectionCard(title = "${m2.themeShapeStyle} & ${m2.themeFontScale}") {
                ChipSelectorGroup(
                    label = m2.themeShapeStyle,
                    options = ThemeShapePreset.entries,
                    selected = state.shapePreset,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(shapePreset = it) }
                )
                LabeledSlider(
                    label = m2.themeFontScale,
                    valueText = "${formatDecimal(state.fontScale, 2)}x",
                    value = state.fontScale,
                    onValueChange = {
                        state = state.copy(fontScale = (it * 20).roundToInt() / 20f)
                    },
                    valueRange = 0.85f..1.60f
                )
            }
        }
    )
}

private fun buildLocalColorScheme(palette: ThemePaletteOption, dark: Boolean): ColorScheme =
    when (palette) {
        ThemePaletteOption.OCEAN -> if (dark) {
            darkColorScheme(
                primary = Color(0xFF60A5FA),
                onPrimary = Color(0xFF0A204E),
                primaryContainer = Color(0xFF1E3A8A),
                onPrimaryContainer = Color(0xFFDBEAFE),
                surface = Color(0xFF111827),
                onSurface = Color(0xFFF1F5F9)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF1D4ED8),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFDBEAFE),
                onPrimaryContainer = Color(0xFF1E3A8A)
            )
        }

        ThemePaletteOption.EMERALD -> if (dark) {
            darkColorScheme(
                primary = Color(0xFF34D399),
                onPrimary = Color(0xFF022C22),
                primaryContainer = Color(0xFF065F46),
                onPrimaryContainer = Color(0xFFD1FAE5),
                surface = Color(0xFF0F1F1A),
                onSurface = Color(0xFFECFDF5)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF047857),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFD1FAE5),
                onPrimaryContainer = Color(0xFF064E3B)
            )
        }

        ThemePaletteOption.SUNSET -> if (dark) {
            darkColorScheme(
                primary = Color(0xFFFB923C),
                onPrimary = Color(0xFF431407),
                primaryContainer = Color(0xFF9A3412),
                onPrimaryContainer = Color(0xFFFFEDD5),
                surface = Color(0xFF1F1612),
                onSurface = Color(0xFFFFF7ED)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFFC2410C),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFFFEDD5),
                onPrimaryContainer = Color(0xFF7C2D12)
            )
        }

        ThemePaletteOption.VIOLET -> if (dark) {
            darkColorScheme(
                primary = Color(0xFFA78BFA),
                onPrimary = Color(0xFF2E1065),
                primaryContainer = Color(0xFF5B21B6),
                onPrimaryContainer = Color(0xFFEDE9FE),
                surface = Color(0xFF171326),
                onSurface = Color(0xFFF5F3FF)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF6D28D9),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFEDE9FE),
                onPrimaryContainer = Color(0xFF4C1D95)
            )
        }

        ThemePaletteOption.SLATE -> if (dark) {
            darkColorScheme(
                primary = Color(0xFFCBD5E1),
                onPrimary = Color(0xFF0F172A),
                primaryContainer = Color(0xFF334155),
                onPrimaryContainer = Color(0xFFF8FAFC),
                surface = Color(0xFF111827),
                onSurface = Color(0xFFF8FAFC)
            )
        } else {
            lightColorScheme(
                primary = Color(0xFF334155),
                onPrimary = Color.White,
                primaryContainer = Color(0xFFE2E8F0),
                onPrimaryContainer = Color(0xFF0F172A)
            )
        }
    }
