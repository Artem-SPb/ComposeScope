package com.artspb.composescope.feature.module2.lazylists

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun LazyListsScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m2 = strings.m2
    var state by remember { mutableStateOf(LazyListsState()) }
    val liveCode = remember(state) { LazyListsCodeGen.generate(state) }

    val columnState = rememberLazyListState()
    val rowState = rememberLazyListState()
    val gridState = rememberLazyGridState()
    val scope = rememberCoroutineScope()

    LabScaffold(
        title = m2.lazyTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = LazyListsState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m2.lazyTheory,
        trySteps = m2.lazyTrySteps,
        previewContent = {
            val isModPad = state.paddingMode == LazyPaddingMode.MODIFIER_PADDING
            val dashColor = if (isModPad) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.secondary
            }

            PreviewStageBox(
                height = 230.dp,
                badge = if (isModPad) "Modifier.padding(${state.paddingDp}.dp)" else "contentPadding(${state.paddingDp}.dp)"
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(14.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.5.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
                        // Рисую пунктирную рамку зоны отступа поверх списка, чтобы сразу было видно обрезку!
                        .drawWithContent {
                            drawContent()
                            val padPx = state.paddingDp.dp.toPx()
                            if (padPx > 0f && size.width > padPx * 2 && size.height > padPx * 2) {
                                drawRect(
                                    color = dashColor.copy(alpha = 0.75f),
                                    topLeft = Offset(padPx, padPx),
                                    size = Size(size.width - padPx * 2, size.height - padPx * 2),
                                    style = Stroke(
                                        width = 1.5.dp.toPx(),
                                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                                    )
                                )
                            }
                        }
                ) {
                    val listMod = if (isModPad) {
                        Modifier
                            .fillMaxSize()
                            .padding(state.paddingDp.dp)
                    } else {
                        Modifier.fillMaxSize()
                    }
                    val contentPad = if (isModPad) PaddingValues(0.dp) else PaddingValues(state.paddingDp.dp)

                    when (state.container) {
                        LazyContainerType.COLUMN -> {
                            LazyColumn(
                                state = columnState,
                                modifier = listMod,
                                contentPadding = contentPad,
                                verticalArrangement = Arrangement.spacedBy(state.spacingDp.dp),
                                reverseLayout = state.reverseLayout
                            ) {
                                items(count = 16, key = { it }) { index ->
                                    LazyDemoRowItem(index = index + 1)
                                }
                            }
                        }

                        LazyContainerType.ROW -> {
                            LazyRow(
                                state = rowState,
                                modifier = listMod,
                                contentPadding = contentPad,
                                horizontalArrangement = Arrangement.spacedBy(state.spacingDp.dp),
                                reverseLayout = state.reverseLayout,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                items(count = 16, key = { it }) { index ->
                                    LazyDemoHorizontalCard(index = index + 1)
                                }
                            }
                        }

                        LazyContainerType.GRID -> {
                            val cells = if (state.gridMode == GridCellsMode.FIXED) {
                                GridCells.Fixed(state.gridColumns)
                            } else {
                                GridCells.Adaptive(state.gridMinSizeDp.dp)
                            }
                            LazyVerticalGrid(
                                columns = cells,
                                state = gridState,
                                modifier = listMod,
                                contentPadding = contentPad,
                                verticalArrangement = Arrangement.spacedBy(state.spacingDp.dp),
                                horizontalArrangement = Arrangement.spacedBy(state.spacingDp.dp),
                                reverseLayout = state.reverseLayout
                            ) {
                                items(count = 18, key = { it }) { index ->
                                    LazyDemoGridTile(index = index + 1)
                                }
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            InsightBanner(
                text = if (state.paddingMode == LazyPaddingMode.CONTENT_PADDING) {
                    m2.lazyInsightContentPadding
                } else {
                    m2.lazyInsightModifierPadding
                }
            )

            ControlSectionCard(title = m2.lazyListType) {
                ChipSelectorGroup(
                    label = m2.lazyListType,
                    options = LazyContainerType.entries,
                    selected = state.container,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(container = it) }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            scope.launch {
                                when (state.container) {
                                    LazyContainerType.COLUMN -> columnState.animateScrollToItem(0)
                                    LazyContainerType.ROW -> rowState.animateScrollToItem(0)
                                    LazyContainerType.GRID -> gridState.animateScrollToItem(0)
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m2.lazyScrollTop)
                    }
                    FilledTonalButton(
                        onClick = {
                            scope.launch {
                                when (state.container) {
                                    LazyContainerType.COLUMN -> columnState.animateScrollToItem(15)
                                    LazyContainerType.ROW -> rowState.animateScrollToItem(15)
                                    LazyContainerType.GRID -> gridState.animateScrollToItem(17)
                                }
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m2.lazyScrollBottom)
                    }
                }
            }

            ControlSectionCard(title = m2.lazyPaddingMode) {
                ChipSelectorGroup(
                    label = m2.lazyPaddingMode,
                    options = LazyPaddingMode.entries,
                    selected = state.paddingMode,
                    labelProvider = { mode ->
                        if (mode == LazyPaddingMode.CONTENT_PADDING) {
                            m2.lazyPaddingContent
                        } else {
                            m2.lazyPaddingModifier
                        }
                    },
                    onSelect = { state = state.copy(paddingMode = it) }
                )

                LabeledSlider(
                    label = m2.lazyPaddingDp,
                    valueText = "${state.paddingDp}.dp",
                    value = state.paddingDp.toFloat(),
                    onValueChange = { state = state.copy(paddingDp = it.roundToInt()) },
                    valueRange = 0f..36f
                )

                LabeledSlider(
                    label = m2.lazySpacingDp,
                    valueText = "${state.spacingDp}.dp",
                    value = state.spacingDp.toFloat(),
                    onValueChange = { state = state.copy(spacingDp = it.roundToInt()) },
                    valueRange = 0f..20f
                )

                if (state.container == LazyContainerType.GRID) {
                    ChipSelectorGroup(
                        label = m2.lazyGridMode,
                        options = GridCellsMode.entries,
                        selected = state.gridMode,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(gridMode = it) }
                    )
                    if (state.gridMode == GridCellsMode.FIXED) {
                        LabeledSlider(
                            label = m2.lazyGridColumns,
                            valueText = state.gridColumns.toString(),
                            value = state.gridColumns.toFloat(),
                            onValueChange = { state = state.copy(gridColumns = it.roundToInt()) },
                            valueRange = 2f..4f,
                            steps = 1
                        )
                    } else {
                        LabeledSlider(
                            label = m2.lazyGridMinSize,
                            valueText = "${state.gridMinSizeDp}.dp",
                            value = state.gridMinSizeDp.toFloat(),
                            onValueChange = { state = state.copy(gridMinSizeDp = it.roundToInt()) },
                            valueRange = 56f..140f
                        )
                    }
                }

                LabeledSwitch(
                    label = m2.lazyReverseLayout,
                    checked = state.reverseLayout,
                    onCheckedChange = { state = state.copy(reverseLayout = it) }
                )
            }
        }
    )
}

@Composable
private fun LazyDemoRowItem(index: Int) {
    val containerColor = if (index % 2 == 0) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    val textColor = if (index % 2 == 0) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSecondaryContainer
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        shape = RoundedCornerShape(10.dp),
        color = containerColor,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Item #$index",
                style = MaterialTheme.typography.titleSmall,
                color = textColor
            )
            Text(
                text = "key = $index",
                style = MaterialTheme.typography.labelSmall,
                color = textColor.copy(alpha = 0.75f)
            )
        }
    }
}

@Composable
private fun LazyDemoHorizontalCard(index: Int) {
    Surface(
        modifier = Modifier
            .width(86.dp)
            .fillMaxHeight(0.75f),
        shape = RoundedCornerShape(12.dp),
        color = if (index % 2 == 0) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.tertiaryContainer
        },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "#$index",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "Card",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

@Composable
private fun LazyDemoGridTile(index: Int) {
    Surface(
        modifier = Modifier.height(52.dp),
        shape = RoundedCornerShape(10.dp),
        color = when (index % 3) {
            0 -> MaterialTheme.colorScheme.primaryContainer
            1 -> MaterialTheme.colorScheme.secondaryContainer
            else -> MaterialTheme.colorScheme.tertiaryContainer
        },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "#$index",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
