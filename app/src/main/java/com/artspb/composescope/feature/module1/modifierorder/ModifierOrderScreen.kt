package com.artspb.composescope.feature.module1.modifierorder

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.AppStrings
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ModifierOrderScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    var state by remember { mutableStateOf(ModifierOrderState()) }
    val liveCode = remember(state) { ModifierOrderCodeGen.generate(state) }
    val insight = remember(state.steps, state.activePreset, strings) {
        computeInsight(state, strings)
    }

    LabScaffold(
        title = strings.modTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = ModifierOrderState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = strings.modTheory,
        trySteps = strings.modTrySteps,
        previewContent = {
            val primaryColor = MaterialTheme.colorScheme.primary
            val bgColor = MaterialTheme.colorScheme.primaryContainer
            val outlineColor = MaterialTheme.colorScheme.tertiary

            // Собираю цепочку Modifier строго в порядке, выбранном пользователем
            val dynamicModifier = state.steps
                .filter { it.enabled }
                .fold(Modifier as Modifier) { acc, step ->
                    val shape = RoundedCornerShape(state.cornerRadiusDp.dp)
                    when (step.type) {
                        ModifierStepType.SIZE -> acc.size(state.sizeDp.dp)
                        ModifierStepType.PADDING -> acc.padding(state.paddingDp.dp)
                        ModifierStepType.CLIP -> acc.clip(shape)
                        ModifierStepType.BACKGROUND -> acc.background(bgColor)
                        ModifierStepType.BORDER -> acc.border(state.borderWidthDp.dp, primaryColor, shape)
                        ModifierStepType.CLICKABLE -> acc.clickable {
                            state = state.copy(clickCount = state.clickCount + 1)
                        }
                    }
                }

            PreviewStageBox(
                height = 230.dp,
                badge = strings.modClicksLabel(state.clickCount)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier.then(
                            if (state.showOuterBounds) {
                                Modifier.drawBehind {
                                    drawRoundRect(
                                        color = outlineColor,
                                        cornerRadius = CornerRadius(4.dp.toPx()),
                                        style = Stroke(
                                            width = 1.5.dp.toPx(),
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                                        )
                                    )
                                }
                            } else {
                                Modifier
                            }
                        )
                    ) {
                        Box(
                            modifier = dynamicModifier,
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "Compose",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = strings.modTapHint,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    if (state.showOuterBounds) {
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "┄ ${strings.modBoundsLegend}",
                            style = MaterialTheme.typography.labelSmall,
                            color = outlineColor
                        )
                    }
                }
            }
        },
        controlsContent = {
            InsightBanner(text = insight)

            // Пресеты-ловушки с явной подсветкой выбранного чипа
            ControlSectionCard(title = strings.modPresetsTitle) {
                val presets = listOf(
                    ModifierPreset.OUTER_PADDING to strings.modPresetOuterPadding,
                    ModifierPreset.INNER_PADDING to strings.modPresetInnerPadding,
                    ModifierPreset.CLIP_BEFORE_BG to strings.modPresetClipBeforeBg,
                    ModifierPreset.BG_BEFORE_CLIP to strings.modPresetBgBeforeClip,
                    ModifierPreset.CLICK_BEFORE_PADDING to strings.modPresetClickBeforePad,
                    ModifierPreset.PADDING_BEFORE_CLICK to strings.modPresetPadBeforeClick
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    presets.forEach { (preset, label) ->
                        val isSelected = state.activePreset == preset
                        FilterChip(
                            selected = isSelected,
                            onClick = { state = state.applyPreset(preset) },
                            label = {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            leadingIcon = if (isSelected) {
                                {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            } else {
                                null
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }

            // Интерактивная цепочка модификаторов
            ControlSectionCard(
                title = strings.modChainTitle,
                subtitle = strings.modChainHint
            ) {
                state.steps.forEachIndexed { index, step ->
                    ModifierChainRow(
                        index = index,
                        total = state.steps.size,
                        step = step,
                        paramSummary = when (step.type) {
                            ModifierStepType.SIZE -> "${state.sizeDp}.dp"
                            ModifierStepType.PADDING -> "${state.paddingDp}.dp"
                            ModifierStepType.CLIP -> "r=${state.cornerRadiusDp}.dp"
                            ModifierStepType.BACKGROUND -> "primaryContainer"
                            ModifierStepType.BORDER -> "${state.borderWidthDp}.dp"
                            ModifierStepType.CLICKABLE -> "{ clicks++ }"
                        },
                        onToggle = { state = state.toggleStep(step.type) },
                        onMoveUp = { state = state.moveStep(index, -1) },
                        onMoveDown = { state = state.moveStep(index, +1) }
                    )
                }
            }

            // Параметры модификаторов
            ControlSectionCard(title = strings.modParamsTitle) {
                LabeledSwitch(
                    label = strings.modShowBounds,
                    checked = state.showOuterBounds,
                    onCheckedChange = { state = state.copy(showOuterBounds = it) }
                )
                LabeledSlider(
                    label = strings.modSize,
                    valueText = "${state.sizeDp}.dp",
                    value = state.sizeDp.toFloat(),
                    onValueChange = { state = state.copy(sizeDp = it.roundToInt()) },
                    valueRange = 100f..190f
                )
                LabeledSlider(
                    label = strings.modPadding,
                    valueText = "${state.paddingDp}.dp",
                    value = state.paddingDp.toFloat(),
                    onValueChange = { state = state.copy(paddingDp = it.roundToInt()) },
                    valueRange = 0f..40f
                )
                LabeledSlider(
                    label = strings.modCornerRadius,
                    valueText = "${state.cornerRadiusDp}.dp",
                    value = state.cornerRadiusDp.toFloat(),
                    onValueChange = { state = state.copy(cornerRadiusDp = it.roundToInt()) },
                    valueRange = 0f..48f
                )
                LabeledSlider(
                    label = strings.modBorderWidth,
                    valueText = "${state.borderWidthDp}.dp",
                    value = state.borderWidthDp.toFloat(),
                    onValueChange = { state = state.copy(borderWidthDp = it.roundToInt()) },
                    valueRange = 1f..8f,
                    steps = 6
                )
            }
        }
    )
}

@Composable
private fun ModifierChainRow(
    index: Int,
    total: Int,
    step: ModifierStep,
    paramSummary: String,
    onToggle: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = if (step.enabled) {
            MaterialTheme.colorScheme.surfaceContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        },
        border = BorderStroke(
            width = 1.dp,
            color = if (step.enabled) {
                MaterialTheme.colorScheme.outlineVariant
            } else {
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = step.enabled, onCheckedChange = { onToggle() })

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${index + 1}. .${step.type.displayName}(...)",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold,
                    color = if (step.enabled) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
                Text(
                    text = paramSummary,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onMoveUp,
                enabled = index > 0,
                modifier = Modifier.size(34.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowUpward,
                    contentDescription = "Up",
                    modifier = Modifier.size(18.dp)
                )
            }
            IconButton(
                onClick = onMoveDown,
                enabled = index < total - 1,
                modifier = Modifier.size(34.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowDownward,
                    contentDescription = "Down",
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

private fun computeInsight(state: ModifierOrderState, strings: AppStrings): String {
    // Если выбран конкретный пресет — сразу объясняю именно его суть
    when (state.activePreset) {
        ModifierPreset.OUTER_PADDING -> return strings.modInsightPaddingBeforeBg
        ModifierPreset.INNER_PADDING -> return strings.modInsightPaddingAfterBg
        ModifierPreset.CLIP_BEFORE_BG -> return strings.modInsightClipBeforeBg
        ModifierPreset.BG_BEFORE_CLIP -> return strings.modInsightBgBeforeClip
        ModifierPreset.CLICK_BEFORE_PADDING -> return strings.modInsightClickBeforePad
        ModifierPreset.PADDING_BEFORE_CLICK -> return strings.modInsightClickAfterPad
        null -> Unit
    }

    val active = state.steps.filter { it.enabled }.map { it.type }
    val padIdx = active.indexOf(ModifierStepType.PADDING)
    val bgIdx = active.indexOf(ModifierStepType.BACKGROUND)
    val clipIdx = active.indexOf(ModifierStepType.CLIP)
    val clickIdx = active.indexOf(ModifierStepType.CLICKABLE)

    return when {
        bgIdx >= 0 && clipIdx >= 0 && bgIdx < clipIdx -> strings.modInsightBgBeforeClip
        clickIdx >= 0 && padIdx >= 0 && clickIdx < padIdx -> strings.modInsightClickBeforePad
        padIdx >= 0 && bgIdx >= 0 && padIdx < bgIdx -> strings.modInsightPaddingBeforeBg
        padIdx >= 0 && bgIdx >= 0 && padIdx > bgIdx -> strings.modInsightPaddingAfterBg
        clickIdx >= 0 && padIdx >= 0 && clickIdx > padIdx -> strings.modInsightClickAfterPad
        else -> strings.modInsightDefault
    }
}
