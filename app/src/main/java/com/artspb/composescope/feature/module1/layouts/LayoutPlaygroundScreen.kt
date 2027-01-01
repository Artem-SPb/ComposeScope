package com.artspb.composescope.feature.module1.layouts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun LayoutPlaygroundScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    var state by remember { mutableStateOf(LayoutPlaygroundState()) }
    val liveCode = remember(state) { LayoutPlaygroundCodeGen.generate(state) }

    LabScaffold(
        title = strings.layoutTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = LayoutPlaygroundState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = strings.layoutTheory,
        trySteps = strings.layoutTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 235.dp,
                badge = state.container.label
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Сам контейнер
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(22.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .border(
                                width = 1.5.dp,
                                color = MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.7f))
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        when (state.container) {
                            LayoutContainerType.COLUMN -> ColumnPreview(state)
                            LayoutContainerType.ROW -> RowPreview(state)
                            LayoutContainerType.BOX -> BoxPreview(state)
                        }
                    }

                    // Визуальные оси Main / Cross
                    if (state.showAxes) {
                        AxesOverlay(
                            container = state.container,
                            mainLabel = strings.layoutMainAxis,
                            crossLabel = strings.layoutCrossAxis
                        )
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = strings.layoutContainerType) {
                ChipSelectorGroup(
                    label = strings.layoutContainerType,
                    options = LayoutContainerType.entries,
                    selected = state.container,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(container = it) }
                )
                LabeledSwitch(
                    label = strings.layoutShowAxes,
                    checked = state.showAxes,
                    onCheckedChange = { state = state.copy(showAxes = it) }
                )
            }

            if (state.container == LayoutContainerType.BOX) {
                ControlSectionCard(title = "Box Alignment & Layers") {
                    ChipSelectorGroup(
                        label = strings.layoutBoxContentAlign,
                        options = BoxAlignOption.entries,
                        selected = state.boxContentAlignment,
                        labelProvider = { it.shortLabel },
                        onSelect = { state = state.copy(boxContentAlignment = it) }
                    )
                    ChipSelectorGroup(
                        label = strings.layoutBoxBadgeAlign,
                        options = BoxAlignOption.entries,
                        selected = state.boxBadgeAlignment,
                        labelProvider = { it.shortLabel },
                        onSelect = { state = state.copy(boxBadgeAlignment = it) }
                    )
                    LabeledSwitch(
                        label = strings.layoutBoxMatchParent,
                        checked = state.useMatchParentSize,
                        onCheckedChange = { state = state.copy(useMatchParentSize = it) }
                    )
                }
            } else {
                ControlSectionCard(title = "${state.container.label} Parameters") {
                    ChipSelectorGroup(
                        label = strings.layoutArrangement,
                        options = MainArrangementOption.entries,
                        selected = state.arrangement,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(arrangement = it) }
                    )
                    if (state.arrangement == MainArrangementOption.SPACED_BY) {
                        LabeledSlider(
                            label = strings.layoutSpacing,
                            valueText = "${state.spacedByDp}.dp",
                            value = state.spacedByDp.toFloat(),
                            onValueChange = { state = state.copy(spacedByDp = it.roundToInt()) },
                            valueRange = 0f..28f
                        )
                    }
                    ChipSelectorGroup(
                        label = strings.layoutAlignment,
                        options = CrossAlignmentOption.entries,
                        selected = state.crossAlignment,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(crossAlignment = it) }
                    )
                    LabeledSlider(
                        label = strings.layoutItemsCount,
                        valueText = state.itemCount.toString(),
                        value = state.itemCount.toFloat(),
                        onValueChange = { state = state.copy(itemCount = it.roundToInt()) },
                        valueRange = 2f..4f,
                        steps = 1
                    )
                }

                ControlSectionCard(title = "Modifier.weight()") {
                    LabeledSwitch(
                        label = strings.layoutUseWeights,
                        checked = state.useWeights,
                        onCheckedChange = { state = state.copy(useWeights = it) }
                    )
                    if (state.useWeights) {
                        LabeledSlider(
                            label = strings.layoutWeightItem1,
                            valueText = "${String.format(Locale.US, "%.1f", state.weight1)}f",
                            value = state.weight1,
                            onValueChange = { state = state.copy(weight1 = (it * 2).roundToInt() / 2f) },
                            valueRange = 0.5f..3f,
                            steps = 4
                        )
                        LabeledSlider(
                            label = strings.layoutWeightItem2,
                            valueText = "${String.format(Locale.US, "%.1f", state.weight2)}f",
                            value = state.weight2,
                            onValueChange = { state = state.copy(weight2 = (it * 2).roundToInt() / 2f) },
                            valueRange = 0.5f..3f,
                            steps = 4
                        )
                    }
                }
            }
        }
    )
}

@Composable
private fun ColumnPreview(state: LayoutPlaygroundState) {
    val arrangement: Arrangement.Vertical = when (state.arrangement) {
        MainArrangementOption.START -> Arrangement.Top
        MainArrangementOption.CENTER -> Arrangement.Center
        MainArrangementOption.END -> Arrangement.Bottom
        MainArrangementOption.SPACE_BETWEEN -> Arrangement.SpaceBetween
        MainArrangementOption.SPACE_AROUND -> Arrangement.SpaceAround
        MainArrangementOption.SPACE_EVENLY -> Arrangement.SpaceEvenly
        MainArrangementOption.SPACED_BY -> Arrangement.spacedBy(state.spacedByDp.dp)
    }
    val alignment: Alignment.Horizontal = when (state.crossAlignment) {
        CrossAlignmentOption.START -> Alignment.Start
        CrossAlignmentOption.CENTER -> Alignment.CenterHorizontally
        CrossAlignmentOption.END -> Alignment.End
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = arrangement,
        horizontalAlignment = alignment
    ) {
        for (i in 1..state.itemCount) {
            val weight = if (state.useWeights && i <= 2) {
                if (i == 1) state.weight1 else state.weight2
            } else null

            val mod = if (weight != null) {
                Modifier
                    .width((64 + i * 16).dp)
                    .weight(weight)
            } else {
                Modifier
                    .width((64 + i * 16).dp)
                    .height(30.dp)
            }
            LayoutDemoItem(index = i, weight = weight, modifier = mod)
        }
    }
}

@Composable
private fun RowPreview(state: LayoutPlaygroundState) {
    val arrangement: Arrangement.Horizontal = when (state.arrangement) {
        MainArrangementOption.START -> Arrangement.Start
        MainArrangementOption.CENTER -> Arrangement.Center
        MainArrangementOption.END -> Arrangement.End
        MainArrangementOption.SPACE_BETWEEN -> Arrangement.SpaceBetween
        MainArrangementOption.SPACE_AROUND -> Arrangement.SpaceAround
        MainArrangementOption.SPACE_EVENLY -> Arrangement.SpaceEvenly
        MainArrangementOption.SPACED_BY -> Arrangement.spacedBy(state.spacedByDp.dp)
    }
    val alignment: Alignment.Vertical = when (state.crossAlignment) {
        CrossAlignmentOption.START -> Alignment.Top
        CrossAlignmentOption.CENTER -> Alignment.CenterVertically
        CrossAlignmentOption.END -> Alignment.Bottom
    }

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = arrangement,
        verticalAlignment = alignment
    ) {
        for (i in 1..state.itemCount) {
            val weight = if (state.useWeights && i <= 2) {
                if (i == 1) state.weight1 else state.weight2
            } else null

            val mod = if (weight != null) {
                Modifier
                    .height((42 + i * 12).dp)
                    .weight(weight)
            } else {
                Modifier
                    .width(48.dp)
                    .height((42 + i * 12).dp)
            }
            LayoutDemoItem(index = i, weight = weight, modifier = mod)
        }
    }
}

@Composable
private fun BoxPreview(state: LayoutPlaygroundState) {
    val strings = LocalStrings.current
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = state.boxContentAlignment.toComposeAlignment()
    ) {
        if (state.useMatchParentSize) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f))
                    .padding(6.dp)
            ) {
                Text(
                    text = "${strings.layoutBoxOverlayLabel} (matchParentSize)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.75f),
                    modifier = Modifier.align(Alignment.BottomStart)
                )
            }
        }

        // Основной блок (выравнивается по contentAlignment родительского Box)
        Surface(
            modifier = Modifier.size(84.dp),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "Main",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Бейдж с собственным Modifier.align()
        Surface(
            modifier = Modifier
                .align(state.boxBadgeAlignment.toComposeAlignment())
                .padding(4.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.tertiary
        ) {
            Text(
                text = "align",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onTertiary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
            )
        }
    }
}

@Composable
private fun LayoutDemoItem(
    index: Int,
    weight: Float?,
    modifier: Modifier = Modifier
) {
    val bg = when (index % 3) {
        1 -> MaterialTheme.colorScheme.primaryContainer
        2 -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.tertiaryContainer
    }
    val fg = when (index % 3) {
        1 -> MaterialTheme.colorScheme.onPrimaryContainer
        2 -> MaterialTheme.colorScheme.onSecondaryContainer
        else -> MaterialTheme.colorScheme.onTertiaryContainer
    }
    val border = when (index % 3) {
        1 -> MaterialTheme.colorScheme.primary
        2 -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.tertiary
    }

    Surface(
        modifier = modifier.padding(2.dp),
        shape = RoundedCornerShape(10.dp),
        color = bg,
        border = BorderStroke(1.5.dp, border)
    ) {
        Box(contentAlignment = Alignment.Center) {
            val label = if (weight != null) {
                "#$index (${String.format(Locale.US, "%.1f", weight)}f)"
            } else {
                "#$index"
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = fg
            )
        }
    }
}

@Composable
private fun AxesOverlay(
    container: LayoutContainerType,
    mainLabel: String,
    crossLabel: String
) {
    val mainColor = MaterialTheme.colorScheme.primary
    val crossColor = MaterialTheme.colorScheme.secondary

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 2.dp.toPx()
            val arrow = 6.dp.toPx()
            when (container) {
                LayoutContainerType.COLUMN -> {
                    // Main Axis: вертикальная слева
                    val x = 8.dp.toPx()
                    drawLine(mainColor, Offset(x, 20.dp.toPx()), Offset(x, size.height - 20.dp.toPx()), strokePx)
                    drawLine(mainColor, Offset(x, size.height - 20.dp.toPx()), Offset(x - arrow, size.height - 20.dp.toPx() - arrow), strokePx)
                    drawLine(mainColor, Offset(x, size.height - 20.dp.toPx()), Offset(x + arrow, size.height - 20.dp.toPx() - arrow), strokePx)
                    // Cross Axis: горизонтальная снизу
                    val y = size.height - 8.dp.toPx()
                    drawLine(crossColor, Offset(24.dp.toPx(), y), Offset(size.width - 24.dp.toPx(), y), strokePx)
                    drawLine(crossColor, Offset(size.width - 24.dp.toPx(), y), Offset(size.width - 24.dp.toPx() - arrow, y - arrow), strokePx)
                    drawLine(crossColor, Offset(size.width - 24.dp.toPx(), y), Offset(size.width - 24.dp.toPx() - arrow, y + arrow), strokePx)
                }
                LayoutContainerType.ROW -> {
                    // Main Axis: горизонтальная снизу
                    val y = size.height - 8.dp.toPx()
                    drawLine(mainColor, Offset(24.dp.toPx(), y), Offset(size.width - 24.dp.toPx(), y), strokePx)
                    drawLine(mainColor, Offset(size.width - 24.dp.toPx(), y), Offset(size.width - 24.dp.toPx() - arrow, y - arrow), strokePx)
                    drawLine(mainColor, Offset(size.width - 24.dp.toPx(), y), Offset(size.width - 24.dp.toPx() - arrow, y + arrow), strokePx)
                    // Cross Axis: вертикальная слева
                    val x = 8.dp.toPx()
                    drawLine(crossColor, Offset(x, 20.dp.toPx()), Offset(x, size.height - 20.dp.toPx()), strokePx)
                    drawLine(crossColor, Offset(x, size.height - 20.dp.toPx()), Offset(x - arrow, size.height - 20.dp.toPx() - arrow), strokePx)
                    drawLine(crossColor, Offset(x, size.height - 20.dp.toPx()), Offset(x + arrow, size.height - 20.dp.toPx() - arrow), strokePx)
                }
                LayoutContainerType.BOX -> {
                    // Направляющие 3x3 для Box
                    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 8f))
                    val pad = 22.dp.toPx()
                    val innerW = size.width - pad * 2
                    val innerH = size.height - pad * 2
                    for (k in 1..2) {
                        val vx = pad + innerW * k / 3f
                        drawLine(mainColor.copy(alpha = 0.35f), Offset(vx, pad), Offset(vx, size.height - pad), 1.dp.toPx(), pathEffect = dash)
                        val hy = pad + innerH * k / 3f
                        drawLine(crossColor.copy(alpha = 0.35f), Offset(pad, hy), Offset(size.width - pad, hy), 1.dp.toPx(), pathEffect = dash)
                    }
                }
            }
        }

        if (container != LayoutContainerType.BOX) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 18.dp, top = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AxisLegendPill(text = mainLabel, color = mainColor)
                AxisLegendPill(text = crossLabel, color = crossColor)
            }
        }
    }
}

@Composable
private fun AxisLegendPill(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.14f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

private fun BoxAlignOption.toComposeAlignment(): Alignment = when (this) {
    BoxAlignOption.TOP_START -> Alignment.TopStart
    BoxAlignOption.TOP_CENTER -> Alignment.TopCenter
    BoxAlignOption.TOP_END -> Alignment.TopEnd
    BoxAlignOption.CENTER_START -> Alignment.CenterStart
    BoxAlignOption.CENTER -> Alignment.Center
    BoxAlignOption.CENTER_END -> Alignment.CenterEnd
    BoxAlignOption.BOTTOM_START -> Alignment.BottomStart
    BoxAlignOption.BOTTOM_CENTER -> Alignment.BottomCenter
    BoxAlignOption.BOTTOM_END -> Alignment.BottomEnd
}
