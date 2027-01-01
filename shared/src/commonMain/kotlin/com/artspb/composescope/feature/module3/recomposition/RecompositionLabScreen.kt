package com.artspb.composescope.feature.module3.recomposition

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.ui.components.RecompositionTrackedBox
import kotlinx.coroutines.launch

private data class KeyDemoRow(val id: Int, val label: String)

@Composable
fun RecompositionLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m3 = strings.m3

    var state by remember { mutableStateOf(RecompositionLabState()) }
    var resetEpoch by remember { mutableIntStateOf(0) }

    // Стейт для сценария 1 (Scopes)
    val countA = remember { mutableIntStateOf(0) }
    val countB = remember { mutableIntStateOf(0) }

    // Стейт для сценария 2 (LazyColumn key)
    var nextRowId by remember { mutableIntStateOf(5) }
    var rows by remember {
        mutableStateOf(
            listOf(
                KeyDemoRow(1, "Alpha"),
                KeyDemoRow(2, "Beta"),
                KeyDemoRow(3, "Gamma"),
                KeyDemoRow(4, "Delta")
            )
        )
    }

    // Стейт для сценария 3 (derivedStateOf)
    val derivedListState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val liveCode = remember(state) { RecompositionLabCodeGen.generate(state) }

    val insight = when (state.scenario) {
        RecompositionScenario.SCOPE -> if (state.optimized) m3.recInsightScopeGood else m3.recInsightScopeBad
        RecompositionScenario.LAZY_KEY -> if (state.optimized) m3.recInsightKeyGood else m3.recInsightKeyBad
        RecompositionScenario.DERIVED_STATE -> if (state.optimized) m3.recInsightDerivedGood else m3.recInsightDerivedBad
    }

    LabScaffold(
        title = m3.recTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            state = RecompositionLabState()
            countA.intValue = 0
            countB.intValue = 0
            nextRowId = 5
            rows = listOf(
                KeyDemoRow(1, "Alpha"),
                KeyDemoRow(2, "Beta"),
                KeyDemoRow(3, "Gamma"),
                KeyDemoRow(4, "Delta")
            )
            resetEpoch++
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m3.recTheory,
        trySteps = m3.recTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 235.dp,
                badge = if (state.optimized) m3.recGoodModeLabel else m3.recBadModeLabel
            ) {
                key(state.scenario, state.optimized, resetEpoch) {
                    when (state.scenario) {
                        RecompositionScenario.SCOPE -> {
                            if (state.optimized) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    IsolatedCounterBox(
                                        title = "Counter A",
                                        valueProvider = { countA.intValue },
                                        modifier = Modifier.weight(1f)
                                    )
                                    IsolatedCounterBox(
                                        title = "Counter B",
                                        valueProvider = { countB.intValue },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            } else {
                                // Намеренно читаю оба состояния в одном общем скоупе
                                SharedScopeCounters(
                                    a = countA.intValue,
                                    b = countB.intValue
                                )
                            }
                        }

                        RecompositionScenario.LAZY_KEY -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                contentPadding = PaddingValues(top = 18.dp, bottom = 6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (state.optimized) {
                                    items(items = rows, key = { it.id }) { row ->
                                        TrackedListRow(row)
                                    }
                                } else {
                                    items(items = rows) { row ->
                                        TrackedListRow(row)
                                    }
                                }
                            }
                        }

                        RecompositionScenario.DERIVED_STATE -> {
                            Box(modifier = Modifier.fillMaxSize()) {
                                LazyColumn(
                                    state = derivedListState,
                                    modifier = Modifier.fillMaxSize(),
                                    contentPadding = PaddingValues(top = 24.dp, bottom = 44.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    items(count = 20, key = { it }) { idx ->
                                        Surface(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(38.dp),
                                            shape = RoundedCornerShape(10.dp),
                                            color = MaterialTheme.colorScheme.surface,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(horizontal = 12.dp),
                                                contentAlignment = Alignment.CenterStart
                                            ) {
                                                Text(
                                                    text = "Row #${idx + 1} — ${m3.recScrollHint}",
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                        }
                                    }
                                }

                                if (state.optimized) {
                                    DerivedScrollTopOverlay(
                                        listState = derivedListState,
                                        label = m3.recScrollToTop,
                                        onScrollTop = {
                                            scope.launch { derivedListState.animateScrollToItem(0) }
                                        },
                                        modifier = Modifier.align(Alignment.BottomEnd)
                                    )
                                } else {
                                    NaiveScrollTopOverlay(
                                        listState = derivedListState,
                                        label = m3.recScrollToTop,
                                        onScrollTop = {
                                            scope.launch { derivedListState.animateScrollToItem(0) }
                                        },
                                        modifier = Modifier.align(Alignment.BottomEnd)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            InsightBanner(text = insight)

            ControlSectionCard(title = m3.recScenarioTitle) {
                ChipSelectorGroup(
                    label = m3.recScenarioTitle,
                    options = RecompositionScenario.entries,
                    selected = state.scenario,
                    labelProvider = { sc ->
                        when (sc) {
                            RecompositionScenario.SCOPE -> m3.recScenarioScope
                            RecompositionScenario.LAZY_KEY -> m3.recScenarioLazyKey
                            RecompositionScenario.DERIVED_STATE -> m3.recScenarioDerived
                        }
                    },
                    onSelect = { state = state.copy(scenario = it) }
                )

                LabeledSwitch(
                    label = m3.recOptimizedToggle,
                    checked = state.optimized,
                    onCheckedChange = { state = state.copy(optimized = it) }
                )

                when (state.scenario) {
                    RecompositionScenario.SCOPE -> {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = { countA.intValue++ },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(m3.recIncA)
                            }
                            FilledTonalButton(
                                onClick = { countB.intValue++ },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(m3.recIncB)
                            }
                        }
                    }

                    RecompositionScenario.LAZY_KEY -> {
                        Button(
                            onClick = {
                                val id = nextRowId++
                                rows = listOf(KeyDemoRow(id, "New #$id")) + rows
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(m3.recPrependItem)
                        }
                    }

                    RecompositionScenario.DERIVED_STATE -> {
                        Text(
                            text = m3.recScrollHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    )
}

@Composable
private fun SharedScopeCounters(a: Int, b: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        RecompositionTrackedBox(
            modifier = Modifier.weight(1f),
            flashColor = Color(0xFFEF4444)
        ) {
            CounterVisualCard(title = "Counter A", value = a)
        }
        RecompositionTrackedBox(
            modifier = Modifier.weight(1f),
            flashColor = Color(0xFFEF4444)
        ) {
            CounterVisualCard(title = "Counter B", value = b)
        }
    }
}

@Composable
private fun IsolatedCounterBox(
    title: String,
    valueProvider: () -> Int,
    modifier: Modifier = Modifier
) {
    RecompositionTrackedBox(
        modifier = modifier,
        flashColor = Color(0xFF0D9488)
    ) {
        CounterVisualCard(title = title, value = valueProvider())
    }
}

@Composable
private fun CounterVisualCard(title: String, value: Int) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun TrackedListRow(row: KeyDemoRow) {
    RecompositionTrackedBox(modifier = Modifier.fillMaxWidth()) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp),
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${row.label} (id=${row.id})",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun NaiveScrollTopOverlay(
    listState: LazyListState,
    label: String,
    onScrollTop: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Намеренно читаю firstVisibleItemIndex и смещение напрямую в композиции
    val scrollTick = listState.firstVisibleItemScrollOffset
    val showTop = listState.firstVisibleItemIndex > 2 || scrollTick < 0

    RecompositionTrackedBox(
        modifier = modifier.padding(4.dp),
        flashColor = Color(0xFFEF4444)
    ) {
        ScrollBadgePill(visible = showTop, label = label, onClick = onScrollTop)
    }
}

@Composable
private fun DerivedScrollTopOverlay(
    listState: LazyListState,
    label: String,
    onScrollTop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val showTop by remember(listState) {
        derivedStateOf { listState.firstVisibleItemIndex > 2 }
    }

    RecompositionTrackedBox(
        modifier = modifier.padding(4.dp),
        flashColor = Color(0xFF0D9488)
    ) {
        ScrollBadgePill(visible = showTop, label = label, onClick = onScrollTop)
    }
}

@Composable
private fun ScrollBadgePill(
    visible: Boolean,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = { if (visible) onClick() },
        shape = RoundedCornerShape(12.dp),
        color = if (visible) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        modifier = Modifier.padding(end = 36.dp)
    ) {
        Text(
            text = if (visible) label else "idx ≤ 2",
            style = MaterialTheme.typography.labelMedium,
            color = if (visible) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            modifier = Modifier
                .background(Color.Transparent)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
