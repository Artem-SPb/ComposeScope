package com.artspb.composescope.feature.module3.state

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ScreenRotation
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.launch

@Composable
fun RememberLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m3 = strings.m3

    // Счётчик симулированных поворотов экрана: смена ключа пересоздаёт remember-поддерево
    var rotationEpoch by remember { mutableIntStateOf(0) }
    var incrementSignal by remember { mutableIntStateOf(0) }
    var draftNote by remember { mutableStateOf("Compose") }
    var noteSyncSignal by remember { mutableIntStateOf(0) }

    // Правая карточка использует настоящий rememberSaveable (переживает повороты!)
    var savedCount by rememberSaveable { mutableIntStateOf(0) }
    var savedNote by rememberSaveable { mutableStateOf("Compose") }

    val phoneAngle = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val liveCode = remember(rotationEpoch) { RememberLabCodeGen.generate(rotationEpoch) }

    fun simulateRotation() {
        scope.launch {
            phoneAngle.animateTo(90f, tween(220))
            rotationEpoch++
            phoneAngle.animateTo(0f, tween(240))
        }
    }

    LabScaffold(
        title = m3.remTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            rotationEpoch = 0
            incrementSignal = 0
            savedCount = 0
            savedNote = "Compose"
            draftNote = "Compose"
            noteSyncSignal++
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m3.remTheory,
        trySteps = m3.remTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 220.dp,
                badge = m3.remRotationsBadge(rotationEpoch)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            rotationZ = phoneAngle.value * 0.25f
                            scaleX = 1f - (phoneAngle.value / 90f) * 0.08f
                            scaleY = 1f - (phoneAngle.value / 90f) * 0.08f
                        },
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Левая карточка: обычный remember внутри key(rotationEpoch) — честно сбрасывается!
                    key(rotationEpoch) {
                        var tempCount by remember { mutableIntStateOf(0) }
                        var tempNote by remember { mutableStateOf("") }

                        LaunchedEffect(incrementSignal) {
                            if (incrementSignal > 0) tempCount++
                        }
                        LaunchedEffect(noteSyncSignal) {
                            if (noteSyncSignal > 0) tempNote = draftNote
                        }

                        StateCompareCard(
                            title = "remember",
                            count = tempCount,
                            note = tempNote.ifEmpty { "—" },
                            hint = m3.remLostHint,
                            isSafe = false,
                            onPlusOne = { tempCount++ },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    // Правая карточка: rememberSaveable сохраняет и счётчик, и текст!
                    StateCompareCard(
                        title = "rememberSaveable",
                        count = savedCount,
                        note = savedNote.ifEmpty { "—" },
                        hint = m3.remSavedHint,
                        isSafe = true,
                        onPlusOne = { savedCount++ },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        },
        controlsContent = {
            InsightBanner(
                text = if (rotationEpoch == 0) m3.remInsightInitial else m3.remInsightAfterRotate
            )

            ControlSectionCard(title = m3.remTitle) {
                Button(
                    onClick = { simulateRotation() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ScreenRotation,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(m3.remRotateButton)
                }

                FilledTonalButton(
                    onClick = {
                        incrementSignal++
                        savedCount++
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(m3.remIncrementBoth)
                }

                OutlinedTextField(
                    value = draftNote,
                    onValueChange = { text ->
                        draftNote = text
                        savedNote = text
                        noteSyncSignal++
                    },
                    label = { Text(m3.remTextInputLabel) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    )
}

@Composable
private fun StateCompareCard(
    title: String,
    count: Int,
    note: String,
    hint: String,
    isSafe: Boolean,
    onPlusOne: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = if (isSafe) Color(0xFF0D9488) else Color(0xFFD97706)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = if (isSafe) Icons.Rounded.CheckCircle else Icons.Rounded.WarningAmber,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = title,
                    fontFamily = FontFamily.Monospace,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Text(
                text = count.toString(),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Note: $note",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = hint,
                style = MaterialTheme.typography.labelSmall,
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(2.dp))

            FilledTonalButton(
                onClick = onPlusOne,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("+1", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
