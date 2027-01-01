package com.artspb.composescope.feature.module5.canvas

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlin.math.min
import kotlin.math.roundToInt

@Composable
fun CanvasLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m5 = strings.m5
    var state by remember { mutableStateOf(CanvasLabState()) }
    val liveCode = remember(state) { CanvasLabCodeGen.generate(state) }

    LabScaffold(
        title = m5.canvasTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = CanvasLabState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m5.canvasTheory,
        trySteps = m5.canvasTrySteps,
        previewContent = {
            val axisColor = MaterialTheme.colorScheme.outline
            val trackColor = MaterialTheme.colorScheme.outlineVariant

            PreviewStageBox(
                height = 230.dp,
                badge = state.mode.label
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp)
                    ) {
                        val gradientColors = listOf(
                            Color(0xFF1D4ED8),
                            Color(0xFF0D9488),
                            Color(0xFFF59E0B),
                            Color(0xFF1D4ED8)
                        )
                        val brush = when (state.brush) {
                            CanvasBrushOption.LINEAR -> Brush.linearGradient(gradientColors)
                            CanvasBrushOption.RADIAL -> Brush.radialGradient(gradientColors, center = center)
                            CanvasBrushOption.SWEEP -> Brush.sweepGradient(gradientColors, center = center)
                        }
                        val strokePx = state.strokeWidthDp.dp.toPx()
                        val drawStyle = if (state.strokeOnly) {
                            Stroke(width = strokePx, cap = StrokeCap.Round)
                        } else {
                            Fill
                        }

                        when (state.mode) {
                            CanvasDrawMode.SHAPES -> {
                                val boxSize = min(size.width, size.height) * 0.78f
                                val left = (size.width - boxSize) / 2f
                                val top = (size.height - boxSize) / 2f
                                drawRoundRect(
                                    color = Color(0xFF2563EB),
                                    topLeft = Offset(left, top),
                                    size = Size(boxSize, boxSize),
                                    cornerRadius = CornerRadius(22.dp.toPx()),
                                    style = drawStyle
                                )
                                drawCircle(
                                    color = Color(0xFF0D9488),
                                    radius = boxSize * 0.28f,
                                    center = center,
                                    style = drawStyle
                                )
                            }

                            CanvasDrawMode.ARC -> {
                                val diameter = min(size.width, size.height) * 0.78f
                                val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
                                val arcSize = Size(diameter, diameter)
                                drawArc(
                                    color = trackColor.copy(alpha = 0.5f),
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    topLeft = topLeft,
                                    size = arcSize,
                                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                                )
                                drawArc(
                                    brush = brush,
                                    startAngle = -90f,
                                    sweepAngle = state.sweepAngle.toFloat(),
                                    useCenter = !state.strokeOnly,
                                    topLeft = topLeft,
                                    size = arcSize,
                                    style = drawStyle
                                )
                            }

                            CanvasDrawMode.BEZIER_PATH -> {
                                val amp = state.waveAmplitudeDp.dp.toPx()
                                val path = Path().apply {
                                    moveTo(8f, center.y)
                                    cubicTo(
                                        size.width * 0.28f, center.y - amp * 1.4f,
                                        size.width * 0.52f, center.y + amp * 1.4f,
                                        size.width - 8f, center.y
                                    )
                                }
                                drawPath(
                                    path = path,
                                    brush = brush,
                                    style = Stroke(width = strokePx.coerceAtLeast(3f), cap = StrokeCap.Round)
                                )
                            }

                            CanvasDrawMode.GRADIENTS -> {
                                val pad = 12.dp.toPx()
                                drawRoundRect(
                                    brush = brush,
                                    topLeft = Offset(pad, pad),
                                    size = Size(size.width - pad * 2, size.height - pad * 2),
                                    cornerRadius = CornerRadius(24.dp.toPx()),
                                    style = if (state.strokeOnly) Stroke(width = strokePx) else Fill
                                )
                            }
                        }

                        // Координатные оси (0,0) → X, Y
                        if (state.showAxes) {
                            drawLine(axisColor, Offset(0f, 0f), Offset(size.width, 0f), 1.5.dp.toPx())
                            drawLine(axisColor, Offset(0f, 0f), Offset(0f, size.height), 1.5.dp.toPx())
                            drawCircle(Color(0xFFEF4444), radius = 4.dp.toPx(), center = Offset(0f, 0f))
                        }
                    }

                    if (state.showAxes) {
                        Text(
                            text = "(0,0) → X",
                            fontFamily = FontFamily.Monospace,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 18.dp, top = 2.dp)
                        )
                        Text(
                            text = "↓ Y",
                            fontFamily = FontFamily.Monospace,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(start = 18.dp, bottom = 2.dp)
                        )
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m5.canvasModeTitle) {
                ChipSelectorGroup(
                    label = m5.canvasModeTitle,
                    options = CanvasDrawMode.entries,
                    selected = state.mode,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(mode = it) }
                )
                LabeledSwitch(
                    label = m5.canvasShowAxes,
                    checked = state.showAxes,
                    onCheckedChange = { state = state.copy(showAxes = it) }
                )
                if (state.mode != CanvasDrawMode.BEZIER_PATH) {
                    LabeledSwitch(
                        label = m5.canvasStrokeOnly,
                        checked = state.strokeOnly,
                        onCheckedChange = { state = state.copy(strokeOnly = it) }
                    )
                }
                if (state.strokeOnly || state.mode == CanvasDrawMode.BEZIER_PATH) {
                    LabeledSlider(
                        label = m5.canvasStrokeWidth,
                        valueText = "${state.strokeWidthDp}.dp",
                        value = state.strokeWidthDp.toFloat(),
                        onValueChange = { state = state.copy(strokeWidthDp = it.roundToInt()) },
                        valueRange = 2f..24f
                    )
                }
                if (state.mode == CanvasDrawMode.ARC) {
                    LabeledSlider(
                        label = m5.canvasSweepAngle,
                        valueText = "${state.sweepAngle}°",
                        value = state.sweepAngle.toFloat(),
                        onValueChange = { state = state.copy(sweepAngle = it.roundToInt()) },
                        valueRange = 15f..360f
                    )
                }
                if (state.mode == CanvasDrawMode.BEZIER_PATH) {
                    LabeledSlider(
                        label = m5.canvasWaveAmplitude,
                        valueText = "${state.waveAmplitudeDp}.dp",
                        value = state.waveAmplitudeDp.toFloat(),
                        onValueChange = { state = state.copy(waveAmplitudeDp = it.roundToInt()) },
                        valueRange = 8f..72f
                    )
                }
                if (state.mode != CanvasDrawMode.SHAPES) {
                    ChipSelectorGroup(
                        label = m5.canvasBrushType,
                        options = CanvasBrushOption.entries,
                        selected = state.brush,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(brush = it) }
                    )
                }
            }
        }
    )
}
