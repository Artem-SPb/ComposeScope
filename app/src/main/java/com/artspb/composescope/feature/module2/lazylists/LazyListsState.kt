package com.artspb.composescope.feature.module2.lazylists

import androidx.compose.runtime.Immutable

enum class LazyContainerType(val label: String) {
    COLUMN("LazyColumn"),
    ROW("LazyRow"),
    GRID("LazyVerticalGrid")
}

enum class LazyPaddingMode {
    CONTENT_PADDING,
    MODIFIER_PADDING
}

enum class GridCellsMode(val label: String) {
    FIXED("Fixed"),
    ADAPTIVE("Adaptive")
}

@Immutable
data class LazyListsState(
    val container: LazyContainerType = LazyContainerType.COLUMN,
    val paddingMode: LazyPaddingMode = LazyPaddingMode.CONTENT_PADDING,
    val paddingDp: Int = 24,
    val spacingDp: Int = 8,
    val gridMode: GridCellsMode = GridCellsMode.FIXED,
    val gridColumns: Int = 3,
    val gridMinSizeDp: Int = 88,
    val reverseLayout: Boolean = false
)

object LazyListsCodeGen {

    fun generate(state: LazyListsState): String {
        val lines = mutableListOf<String>()
        val isModifierPadding = state.paddingMode == LazyPaddingMode.MODIFIER_PADDING

        when (state.container) {
            LazyContainerType.COLUMN -> {
                lines += "LazyColumn("
                lines += if (isModifierPadding) {
                    "    modifier = Modifier.fillMaxSize().padding(${state.paddingDp}.dp), // Обрезает при скролле!"
                } else {
                    "    modifier = Modifier.fillMaxSize(),"
                }
                if (!isModifierPadding) {
                    lines += "    contentPadding = PaddingValues(${state.paddingDp}.dp),"
                }
                lines += "    verticalArrangement = Arrangement.spacedBy(${state.spacingDp}.dp),"
                if (state.reverseLayout) lines += "    reverseLayout = true,"
                lines += ") {"
                lines += "    items(count = 16, key = { it }) { index ->"
                lines += "        ListItemCard(title = \"Item #\${index + 1}\")"
                lines += "    }"
                lines += "}"
            }

            LazyContainerType.ROW -> {
                lines += "LazyRow("
                lines += if (isModifierPadding) {
                    "    modifier = Modifier.fillMaxWidth().padding(${state.paddingDp}.dp), // Обрезает при скролле!"
                } else {
                    "    modifier = Modifier.fillMaxWidth(),"
                }
                if (!isModifierPadding) {
                    lines += "    contentPadding = PaddingValues(horizontal = ${state.paddingDp}.dp),"
                }
                lines += "    horizontalArrangement = Arrangement.spacedBy(${state.spacingDp}.dp),"
                if (state.reverseLayout) lines += "    reverseLayout = true,"
                lines += ") {"
                lines += "    items(count = 16, key = { it }) { index ->"
                lines += "        HorizontalCard(index = index + 1)"
                lines += "    }"
                lines += "}"
            }

            LazyContainerType.GRID -> {
                val cellsExpr = if (state.gridMode == GridCellsMode.FIXED) {
                    "GridCells.Fixed(${state.gridColumns})"
                } else {
                    "GridCells.Adaptive(minSize = ${state.gridMinSizeDp}.dp)"
                }
                lines += "LazyVerticalGrid("
                lines += "    columns = $cellsExpr,"
                lines += if (isModifierPadding) {
                    "    modifier = Modifier.fillMaxSize().padding(${state.paddingDp}.dp), // Обрезает при скролле!"
                } else {
                    "    modifier = Modifier.fillMaxSize(),"
                }
                if (!isModifierPadding) {
                    lines += "    contentPadding = PaddingValues(${state.paddingDp}.dp),"
                }
                lines += "    verticalArrangement = Arrangement.spacedBy(${state.spacingDp}.dp),"
                lines += "    horizontalArrangement = Arrangement.spacedBy(${state.spacingDp}.dp),"
                if (state.reverseLayout) lines += "    reverseLayout = true,"
                lines += ") {"
                lines += "    items(count = 18, key = { it }) { index ->"
                lines += "        GridTile(index = index + 1)"
                lines += "    }"
                lines += "}"
            }
        }
        return lines.joinToString("\n")
    }
}
