package com.artspb.composescope.feature.module6.challenges

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.code.KotlinSyntaxHighlighter
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.i18n.StringsRu
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.ui.theme.CodeBorder
import com.artspb.composescope.core.ui.theme.CodeSurfaceBg
import com.artspb.composescope.core.ui.theme.CodeTextStyle

@Composable
fun FixComposeScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m6 = strings.m6
    val isRussian = strings === StringsRu
    val challenges = FixComposeRepository.challenges

    var index by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var solvedIds by remember { mutableStateOf(setOf<String>()) }

    val challenge = challenges[index]
    val isSolved = challenge.id in solvedIds
    val isCorrectNow = selectedOption == challenge.correctIndex
    val liveCode = if (isSolved) {
        "// ${m6.chalFixedCodeLabel}\n${challenge.fixedCode}"
    } else {
        "// ${m6.chalBrokenCodeLabel}\n${challenge.brokenCode}"
    }

    LabScaffold(
        title = m6.chalTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            index = 0
            selectedOption = null
            solvedIds = emptySet()
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m6.chalTheory,
        trySteps = m6.chalTrySteps,
        previewContent = {
            val highlightedSnippet = remember(challenge.id, isSolved) {
                KotlinSyntaxHighlighter.highlight(if (isSolved) challenge.fixedCode else challenge.brokenCode)
            }

            PreviewStageBox(
                height = 235.dp,
                badge = m6.chalProgressBadge(solvedIds.size, challenges.size)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${m6.chalQuestionOf(index + 1, challenges.size)} · ${if (isRussian) challenge.symptomRu else challenge.symptomEn}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = CodeSurfaceBg,
                        border = BorderStroke(
                            width = 1.5.dp,
                            color = if (isSolved) Color(0xFF0D9488) else CodeBorder
                        )
                    ) {
                        Text(
                            text = highlightedSnippet,
                            style = CodeTextStyle,
                            modifier = Modifier
                                .horizontalScroll(rememberScrollState())
                                .padding(10.dp)
                        )
                    }
                }
            }
        },
        controlsContent = {
            if (solvedIds.size == challenges.size) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(Modifier.width(10.dp))
                        Text(
                            text = m6.chalAllSolvedBanner,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            ControlSectionCard(title = m6.chalChooseFix) {
                val options = if (isRussian) challenge.optionsRu else challenge.optionsEn
                options.forEachIndexed { optIdx, text ->
                    val picked = selectedOption == optIdx
                    val correct = optIdx == challenge.correctIndex
                    val borderColor = when {
                        picked && correct -> Color(0xFF0D9488)
                        picked && !correct -> Color(0xFFDC2626)
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    val bgColor = when {
                        picked && correct -> Color(0xFF0D9488).copy(alpha = 0.14f)
                        picked && !correct -> Color(0xFFDC2626).copy(alpha = 0.12f)
                        else -> MaterialTheme.colorScheme.surfaceContainer
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                selectedOption = optIdx
                                if (optIdx == challenge.correctIndex) {
                                    solvedIds = solvedIds + challenge.id
                                }
                            },
                        shape = RoundedCornerShape(12.dp),
                        color = bgColor,
                        border = BorderStroke(1.5.dp, borderColor)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = when {
                                    picked && correct -> Icons.Rounded.CheckCircle
                                    picked && !correct -> Icons.Rounded.Cancel
                                    else -> Icons.Rounded.RadioButtonUnchecked
                                },
                                contentDescription = null,
                                tint = when {
                                    picked && correct -> Color(0xFF0D9488)
                                    picked && !correct -> Color(0xFFDC2626)
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                },
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                if (selectedOption != null) {
                    val feedbackColor = if (isCorrectNow) Color(0xFF0D9488) else Color(0xFFDC2626)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = feedbackColor.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, feedbackColor.copy(alpha = 0.45f))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (isCorrectNow) m6.chalCorrectTitle else m6.chalWrongTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = feedbackColor
                            )
                            if (isCorrectNow) {
                                Text(
                                    text = if (isRussian) challenge.explanationRu else challenge.explanationEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = {
                            if (index > 0) {
                                index--
                                selectedOption = null
                            }
                        },
                        enabled = index > 0,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m6.chalPrevButton)
                    }
                    Button(
                        onClick = {
                            if (index < challenges.lastIndex) {
                                index++
                                selectedOption = null
                            }
                        },
                        enabled = index < challenges.lastIndex,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m6.chalNextButton)
                    }
                }
            }
        }
    )
}
