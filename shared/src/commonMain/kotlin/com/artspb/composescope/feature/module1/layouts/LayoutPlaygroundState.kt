package com.artspb.composescope.feature.module1.layouts

import androidx.compose.runtime.Immutable
import com.artspb.composescope.core.util.formatDecimal

enum class LayoutContainerType(val label: String) {
    COLUMN("Column"),
    ROW("Row"),
    BOX("Box")
}

enum class MainArrangementOption(val label: String) {
    START("Start / Top"),
    CENTER("Center"),
    END("End / Bottom"),
    SPACE_BETWEEN("SpaceBetween"),
    SPACE_AROUND("SpaceAround"),
    SPACE_EVENLY("SpaceEvenly"),
    SPACED_BY("spacedBy")
}

enum class CrossAlignmentOption(val label: String) {
    START("Start / Top"),
    CENTER("Center"),
    END("End / Bottom")
}

enum class BoxAlignOption(val codeName: String, val shortLabel: String) {
    TOP_START("Alignment.TopStart", "TopStart"),
    TOP_CENTER("Alignment.TopCenter", "TopCenter"),
    TOP_END("Alignment.TopEnd", "TopEnd"),
    CENTER_START("Alignment.CenterStart", "CenterStart"),
    CENTER("Alignment.Center", "Center"),
    CENTER_END("Alignment.CenterEnd", "CenterEnd"),
    BOTTOM_START("Alignment.BottomStart", "BottomStart"),
    BOTTOM_CENTER("Alignment.BottomCenter", "BottomCenter"),
    BOTTOM_END("Alignment.BottomEnd", "BottomEnd")
}

@Immutable
data class LayoutPlaygroundState(
    val container: LayoutContainerType = LayoutContainerType.COLUMN,
    val showAxes: Boolean = true,
    val arrangement: MainArrangementOption = MainArrangementOption.SPACE_EVENLY,
    val crossAlignment: CrossAlignmentOption = CrossAlignmentOption.CENTER,
    val spacedByDp: Int = 12,
    val itemCount: Int = 3,
    val useWeights: Boolean = false,
    val weight1: Float = 1f,
    val weight2: Float = 2f,
    val boxContentAlignment: BoxAlignOption = BoxAlignOption.CENTER,
    val boxBadgeAlignment: BoxAlignOption = BoxAlignOption.TOP_END,
    val useMatchParentSize: Boolean = true
)

object LayoutPlaygroundCodeGen {

    fun generate(state: LayoutPlaygroundState): String = when (state.container) {
        LayoutContainerType.COLUMN -> generateLinear(state, isColumn = true)
        LayoutContainerType.ROW -> generateLinear(state, isColumn = false)
        LayoutContainerType.BOX -> generateBox(state)
    }

    private fun generateLinear(state: LayoutPlaygroundState, isColumn: Boolean): String {
        val name = if (isColumn) "Column" else "Row"
        val arrangementParam = if (isColumn) "verticalArrangement" else "horizontalArrangement"
        val alignmentParam = if (isColumn) "horizontalAlignment" else "verticalAlignment"

        val arrangementExpr = when (state.arrangement) {
            MainArrangementOption.START -> if (isColumn) "Arrangement.Top" else "Arrangement.Start"
            MainArrangementOption.CENTER -> "Arrangement.Center"
            MainArrangementOption.END -> if (isColumn) "Arrangement.Bottom" else "Arrangement.End"
            MainArrangementOption.SPACE_BETWEEN -> "Arrangement.SpaceBetween"
            MainArrangementOption.SPACE_AROUND -> "Arrangement.SpaceAround"
            MainArrangementOption.SPACE_EVENLY -> "Arrangement.SpaceEvenly"
            MainArrangementOption.SPACED_BY -> "Arrangement.spacedBy(${state.spacedByDp}.dp)"
        }

        val alignmentExpr = when (state.crossAlignment) {
            CrossAlignmentOption.START -> if (isColumn) "Alignment.Start" else "Alignment.Top"
            CrossAlignmentOption.CENTER ->
                if (isColumn) "Alignment.CenterHorizontally" else "Alignment.CenterVertically"
            CrossAlignmentOption.END -> if (isColumn) "Alignment.End" else "Alignment.Bottom"
        }

        val lines = mutableListOf(
            "$name(",
            "    modifier = Modifier.fillMaxSize(),",
            "    $arrangementParam = $arrangementExpr,",
            "    $alignmentParam = $alignmentExpr",
            ") {"
        )

        for (i in 1..state.itemCount) {
            val weightCall = if (state.useWeights && i <= 2) {
                val w = if (i == 1) state.weight1 else state.weight2
                ".weight(${formatDecimal(w, 1)}f)"
            } else {
                ""
            }
            val sizeCall = if (weightCall.isEmpty()) ".size(48.dp)" else ""
            lines += "    ItemChip(\"#$i\", Modifier$sizeCall$weightCall)"
        }
        lines += "}"
        return lines.joinToString("\n")
    }

    private fun generateBox(state: LayoutPlaygroundState): String {
        val lines = mutableListOf(
            "Box(",
            "    modifier = Modifier.size(190.dp),",
            "    contentAlignment = ${state.boxContentAlignment.codeName}",
            ") {"
        )
        if (state.useMatchParentSize) {
            lines += "    // Подстраивается под размер Box, не раздувая его"
            lines += "    Box(Modifier.matchParentSize().background(Color.Teal.copy(0.15f)))"
        }
        lines += "    MainCard(Modifier.size(92.dp))"
        lines += "    Badge(Modifier.align(${state.boxBadgeAlignment.codeName}))"
        lines += "}"
        return lines.joinToString("\n")
    }
}
