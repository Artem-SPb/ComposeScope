package com.artspb.composescope.feature.module5.canvas

import androidx.compose.runtime.Immutable

enum class CanvasDrawMode(val label: String) {
    SHAPES("Shapes"),
    ARC("Arc / Ring"),
    BEZIER_PATH("Path / Wave"),
    GRADIENTS("Brush Gradients")
}

enum class CanvasBrushOption(val label: String, val codeName: String) {
    LINEAR("Linear", "Brush.linearGradient"),
    RADIAL("Radial", "Brush.radialGradient"),
    SWEEP("Sweep", "Brush.sweepGradient")
}

@Immutable
data class CanvasLabState(
    val mode: CanvasDrawMode = CanvasDrawMode.ARC,
    val showAxes: Boolean = true,
    val strokeOnly: Boolean = true,
    val strokeWidthDp: Int = 12,
    val sweepAngle: Int = 250,
    val waveAmplitudeDp: Int = 36,
    val brush: CanvasBrushOption = CanvasBrushOption.SWEEP
)

object CanvasLabCodeGen {

    fun generate(state: CanvasLabState): String = when (state.mode) {
        CanvasDrawMode.SHAPES -> buildString {
            val styleExpr = if (state.strokeOnly) {
                "Stroke(width = ${state.strokeWidthDp}.dp.toPx())"
            } else {
                "Fill"
            }
            appendLine("Canvas(modifier = Modifier.fillMaxSize()) {")
            appendLine("    drawRoundRect(")
            appendLine("        color = Color(0xFF1D4ED8),")
            appendLine("        cornerRadius = CornerRadius(20.dp.toPx()),")
            appendLine("        style = $styleExpr")
            appendLine("    )")
            appendLine("    drawCircle(")
            appendLine("        color = Color(0xFF0D9488),")
            appendLine("        radius = size.minDimension * 0.25f,")
            appendLine("        style = $styleExpr")
            appendLine("    )")
            append("}")
        }

        CanvasDrawMode.ARC -> buildString {
            appendLine("Canvas(modifier = Modifier.size(160.dp)) {")
            appendLine("    // Фоновое кольцо")
            appendLine("    drawArc(")
            appendLine("        color = Color.LightGray.copy(alpha = 0.35f),")
            appendLine("        startAngle = 0f, sweepAngle = 360f, useCenter = false,")
            appendLine("        style = Stroke(width = ${state.strokeWidthDp}.dp.toPx(), cap = StrokeCap.Round)")
            appendLine("    )")
            appendLine("    // Активная дуга прогресса (0° = 3 часа, -90° = 12 часов)")
            appendLine("    drawArc(")
            appendLine("        brush = ${state.brush.codeName}(listOf(Color(0xFF2563EB), Color(0xFF0D9488))),")
            appendLine("        startAngle = -90f,")
            appendLine("        sweepAngle = ${state.sweepAngle}f,")
            appendLine("        useCenter = ${!state.strokeOnly},")
            if (state.strokeOnly) {
                appendLine("        style = Stroke(width = ${state.strokeWidthDp}.dp.toPx(), cap = StrokeCap.Round)")
            }
            appendLine("    )")
            append("}")
        }

        CanvasDrawMode.BEZIER_PATH -> buildString {
            appendLine("Canvas(modifier = Modifier.fillMaxSize()) {")
            appendLine("    val amp = ${state.waveAmplitudeDp}.dp.toPx()")
            appendLine("    val path = Path().apply {")
            appendLine("        moveTo(0f, center.y)")
            appendLine("        cubicTo(size.width * 0.25f, center.y - amp, size.width * 0.5f, center.y + amp, size.width, center.y)")
            appendLine("    }")
            appendLine("    drawPath(")
            appendLine("        path = path,")
            appendLine("        color = Color(0xFF0D9488),")
            appendLine("        style = Stroke(width = ${state.strokeWidthDp}.dp.toPx(), cap = StrokeCap.Round)")
            appendLine("    )")
            append("}")
        }

        CanvasDrawMode.GRADIENTS -> buildString {
            appendLine("Canvas(modifier = Modifier.fillMaxSize()) {")
            appendLine("    val brush = ${state.brush.codeName}(")
            appendLine("        colors = listOf(Color(0xFF1D4ED8), Color(0xFF0D9488), Color(0xFFF59E0B))")
            appendLine("    )")
            appendLine("    drawRoundRect(")
            appendLine("        brush = brush,")
            appendLine("        cornerRadius = CornerRadius(24.dp.toPx())")
            appendLine("    )")
            append("}")
        }
    }
}
