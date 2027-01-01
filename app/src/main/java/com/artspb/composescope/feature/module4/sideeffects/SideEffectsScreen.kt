package com.artspb.composescope.feature.module4.sideeffects

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.CounterRef
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SideEffectsScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m4 = strings.m4

    var isMounted by remember { mutableStateOf(true) }
    var userId by remember { mutableIntStateOf(1) }
    var recompTrigger by remember { mutableIntStateOf(0) }

    val seqRef = remember { CounterRef(0) }
    val events = remember { mutableStateListOf<SideEffectLogEntry>() }
    val clickScope = rememberCoroutineScope()

    val logEvent: (SideEffectEventType, String) -> Unit = remember {
        { type, detail ->
            seqRef.value++
            events.add(0, SideEffectLogEntry(seqRef.value, type, detail))
            if (events.size > 40) {
                events.removeAt(events.lastIndex)
            }
        }
    }

    val liveCode = remember(userId, isMounted) {
        SideEffectsCodeGen.generate(userId = userId, isMounted = isMounted)
    }

    // Наблюдаемый узел вынесен отдельно от ленты событий, чтобы добавление логов не вызывало его рекомпозицию!
    if (isMounted) {
        ObservedSideEffectNode(
            userId = userId,
            recompTrigger = recompTrigger,
            onEvent = logEvent
        )
    }

    LabScaffold(
        title = m4.fxTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            events.clear()
            seqRef.value = 0
            userId = 1
            recompTrigger = 0
            isMounted = true
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m4.fxTheory,
        trySteps = m4.fxTrySteps,
        previewContent = {
            val statusBadge = if (isMounted) {
                "${m4.fxActiveBadge} · ${m4.fxKeyLabel(userId)}"
            } else {
                m4.fxDisposedBadge
            }

            PreviewStageBox(
                height = 240.dp,
                badge = statusBadge
            ) {
                if (events.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = m4.fxEmptyLog,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(top = 24.dp, bottom = 6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(items = events, key = { it.seq }) { entry ->
                            TimelineEventRow(entry)
                        }
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m4.fxControlsTitle) {
                LabeledSwitch(
                    label = m4.fxMountToggle,
                    checked = isMounted,
                    onCheckedChange = { isMounted = it }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { userId = (userId % 5) + 1 },
                        enabled = isMounted,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m4.fxChangeKey, style = MaterialTheme.typography.labelMedium)
                    }
                    FilledTonalButton(
                        onClick = { recompTrigger++ },
                        enabled = isMounted,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m4.fxTriggerRecomp, style = MaterialTheme.typography.labelMedium)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            clickScope.launch {
                                logEvent(SideEffectEventType.COROUTINE_SCOPE, "launch { work() }")
                                delay(350)
                                logEvent(SideEffectEventType.COROUTINE_SCOPE, "work() finished")
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m4.fxLaunchClickCoroutine, style = MaterialTheme.typography.labelMedium)
                    }
                    OutlinedButton(
                        onClick = { events.clear() }
                    ) {
                        Text(m4.fxClearLog, style = MaterialTheme.typography.labelMedium)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = m4.fxKeyLabel(userId),
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = m4.fxRecompLabel(recompTrigger),
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    )
}

@Composable
private fun ObservedSideEffectNode(
    userId: Int,
    recompTrigger: Int,
    onEvent: (SideEffectEventType, String) -> Unit
) {
    LaunchedEffect(userId) {
        onEvent(SideEffectEventType.LAUNCHED_START, "start(userId=#$userId)")
        try {
            delay(800)
            onEvent(SideEffectEventType.LAUNCHED_START, "loaded(userId=#$userId)")
        } catch (ce: CancellationException) {
            onEvent(SideEffectEventType.LAUNCHED_CANCEL, "cancelled(userId=#$userId)")
            throw ce
        }
    }

    DisposableEffect(userId) {
        onEvent(SideEffectEventType.DISPOSABLE_START, "attach(userId=#$userId)")
        onDispose {
            onEvent(SideEffectEventType.ON_DISPOSE, "onDispose(userId=#$userId)")
        }
    }

    SideEffect {
        onEvent(SideEffectEventType.SIDE_EFFECT, "committed(recomp=$recompTrigger)")
    }
}

@Composable
private fun TimelineEventRow(entry: SideEffectLogEntry) {
    val badgeColor = when (entry.type) {
        SideEffectEventType.LAUNCHED_START -> Color(0xFF2563EB)
        SideEffectEventType.LAUNCHED_CANCEL -> Color(0xFFDC2626)
        SideEffectEventType.DISPOSABLE_START -> Color(0xFF7C3AED)
        SideEffectEventType.ON_DISPOSE -> Color(0xFFE11D48)
        SideEffectEventType.SIDE_EFFECT -> Color(0xFFD97706)
        SideEffectEventType.COROUTINE_SCOPE -> Color(0xFF0D9488)
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "#${entry.seq}",
                fontFamily = FontFamily.Monospace,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.width(8.dp))
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = badgeColor.copy(alpha = 0.16f)
            ) {
                Text(
                    text = entry.type.tag,
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = badgeColor,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = entry.detail,
                fontFamily = FontFamily.Monospace,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
