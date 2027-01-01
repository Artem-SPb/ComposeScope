package com.artspb.composescope.feature.module1.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.AppStrings
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlin.math.roundToInt

@Composable
fun ButtonGalleryScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    var state by remember { mutableStateOf(ButtonGalleryState()) }
    val liveCode = remember(state) { ButtonGalleryCodeGen.generate(state) }

    LabScaffold(
        title = strings.btnTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = ButtonGalleryState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = strings.btnTheory,
        trySteps = strings.btnTrySteps,
        previewContent = {
            val (accentBg, accentFg) = resolveAccentColors(state.accent)
            val customShape = resolveShape(state.shape)
            val paddingValues = PaddingValues(
                horizontal = state.horizontalPaddingDp.dp,
                vertical = 10.dp
            )
            val onClick = { state = state.copy(clicks = state.clicks + 1) }

            PreviewStageBox(
                height = 195.dp,
                badge = strings.btnClicksBadge(state.clicks)
            ) {
                when (state.variant) {
                    ButtonVariant.FILLED -> Button(
                        onClick = onClick,
                        enabled = state.enabled,
                        shape = customShape ?: ButtonDefaults.shape,
                        contentPadding = paddingValues,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accentBg,
                            contentColor = accentFg
                        )
                    ) {
                        ButtonLabelContent(state.showIcon, strings.btnSampleLabel)
                    }

                    ButtonVariant.TONAL -> FilledTonalButton(
                        onClick = onClick,
                        enabled = state.enabled,
                        shape = customShape ?: ButtonDefaults.filledTonalShape,
                        contentPadding = paddingValues,
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = accentBg.copy(alpha = 0.18f),
                            contentColor = accentBg
                        )
                    ) {
                        ButtonLabelContent(state.showIcon, strings.btnSampleLabel)
                    }

                    ButtonVariant.ELEVATED -> ElevatedButton(
                        onClick = onClick,
                        enabled = state.enabled,
                        shape = customShape ?: ButtonDefaults.elevatedShape,
                        contentPadding = paddingValues,
                        colors = ButtonDefaults.elevatedButtonColors(
                            contentColor = accentBg
                        )
                    ) {
                        ButtonLabelContent(state.showIcon, strings.btnSampleLabel)
                    }

                    ButtonVariant.OUTLINED -> OutlinedButton(
                        onClick = onClick,
                        enabled = state.enabled,
                        shape = customShape ?: ButtonDefaults.outlinedShape,
                        contentPadding = paddingValues,
                        border = BorderStroke(
                            1.2.dp,
                            if (state.enabled) accentBg else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        ),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = accentBg)
                    ) {
                        ButtonLabelContent(state.showIcon, strings.btnSampleLabel)
                    }

                    ButtonVariant.TEXT -> TextButton(
                        onClick = onClick,
                        enabled = state.enabled,
                        shape = customShape ?: ButtonDefaults.textShape,
                        contentPadding = paddingValues,
                        colors = ButtonDefaults.textButtonColors(contentColor = accentBg)
                    ) {
                        ButtonLabelContent(state.showIcon, strings.btnSampleLabel)
                    }

                    ButtonVariant.ICON -> IconButton(
                        onClick = onClick,
                        enabled = state.enabled,
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = accentBg.copy(alpha = 0.15f),
                            contentColor = accentBg
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = strings.btnSampleLabel
                        )
                    }

                    ButtonVariant.FAB -> FloatingActionButton(
                        onClick = onClick,
                        shape = customShape ?: FloatingActionButtonDefaults.shape,
                        containerColor = accentBg,
                        contentColor = accentFg
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = strings.btnSampleLabel
                        )
                    }

                    ButtonVariant.EXTENDED_FAB -> ExtendedFloatingActionButton(
                        onClick = onClick,
                        shape = customShape ?: FloatingActionButtonDefaults.extendedFabShape,
                        containerColor = accentBg,
                        contentColor = accentFg,
                        icon = {
                            if (state.showIcon) {
                                Icon(imageVector = Icons.Rounded.Add, contentDescription = null)
                            }
                        },
                        text = { Text(strings.btnSampleLabel) }
                    )
                }
            }
        },
        controlsContent = {
            InsightBanner(text = buttonHint(state.variant, strings))

            ControlSectionCard(title = strings.btnTypeSection) {
                ChipSelectorGroup(
                    label = strings.btnTypeSection,
                    options = ButtonVariant.entries,
                    selected = state.variant,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(variant = it) }
                )
            }

            ControlSectionCard(title = "Style & Behavior") {
                val isFab = state.variant == ButtonVariant.FAB || state.variant == ButtonVariant.EXTENDED_FAB
                if (!isFab) {
                    LabeledSwitch(
                        label = strings.btnEnabled,
                        checked = state.enabled,
                        onCheckedChange = { state = state.copy(enabled = it) }
                    )
                }
                if (state.variant != ButtonVariant.ICON && state.variant != ButtonVariant.FAB) {
                    LabeledSwitch(
                        label = strings.btnShowIcon,
                        checked = state.showIcon,
                        onCheckedChange = { state = state.copy(showIcon = it) }
                    )
                }
                if (state.variant != ButtonVariant.ICON) {
                    ChipSelectorGroup(
                        label = strings.btnShapeSection,
                        options = ButtonShapeOption.entries,
                        selected = state.shape,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(shape = it) }
                    )
                }
                ChipSelectorGroup(
                    label = strings.btnColorSchemeSection,
                    options = ButtonAccentOption.entries,
                    selected = state.accent,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(accent = it) }
                )
                if (!isFab && state.variant != ButtonVariant.ICON) {
                    LabeledSlider(
                        label = strings.btnHorizontalPadding,
                        valueText = "${state.horizontalPaddingDp}.dp",
                        value = state.horizontalPaddingDp.toFloat(),
                        onValueChange = { state = state.copy(horizontalPaddingDp = it.roundToInt()) },
                        valueRange = 8f..44f
                    )
                }
            }
        }
    )
}

@Composable
private fun ButtonLabelContent(showIcon: Boolean, label: String) {
    if (showIcon) {
        Icon(
            imageVector = Icons.Rounded.Bolt,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
    }
    Text(label)
}

@Composable
private fun resolveAccentColors(accent: ButtonAccentOption): Pair<Color, Color> = when (accent) {
    ButtonAccentOption.PRIMARY -> MaterialTheme.colorScheme.primary to MaterialTheme.colorScheme.onPrimary
    ButtonAccentOption.SECONDARY -> MaterialTheme.colorScheme.secondary to MaterialTheme.colorScheme.onSecondary
    ButtonAccentOption.TERTIARY -> MaterialTheme.colorScheme.tertiary to MaterialTheme.colorScheme.onTertiary
    ButtonAccentOption.ERROR -> MaterialTheme.colorScheme.error to MaterialTheme.colorScheme.onError
}

private fun resolveShape(option: ButtonShapeOption): Shape? = when (option) {
    ButtonShapeOption.DEFAULT -> null
    ButtonShapeOption.ROUNDED_12 -> RoundedCornerShape(12.dp)
    ButtonShapeOption.ROUNDED_4 -> RoundedCornerShape(4.dp)
    ButtonShapeOption.CUT_12 -> CutCornerShape(12.dp)
}

private fun buttonHint(variant: ButtonVariant, strings: AppStrings): String = when (variant) {
    ButtonVariant.FILLED -> strings.btnHintFilled
    ButtonVariant.TONAL -> strings.btnHintTonal
    ButtonVariant.ELEVATED -> strings.btnHintElevated
    ButtonVariant.OUTLINED -> strings.btnHintOutlined
    ButtonVariant.TEXT -> strings.btnHintText
    ButtonVariant.ICON -> strings.btnHintIcon
    ButtonVariant.FAB -> strings.btnHintFab
    ButtonVariant.EXTENDED_FAB -> strings.btnHintExtendedFab
}
