package com.artspb.composescope.feature.module6.cheatsheet

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.i18n.StringsRu
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.PreviewStageBox

@Composable
fun XmlCheatsheetScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m6 = strings.m6
    val isRussian = strings === StringsRu

    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(CheatCategory.ALL) }
    var selectedId by remember { mutableStateOf(XmlCheatsheetRepository.items.first().id) }

    val filtered = remember(query, category) {
        XmlCheatsheetRepository.items.filter { it.matches(query, category) }
    }
    val selected = remember(selectedId, filtered) {
        filtered.firstOrNull { it.id == selectedId }
            ?: filtered.firstOrNull()
            ?: XmlCheatsheetRepository.items.first()
    }

    LabScaffold(
        title = m6.xmlTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            query = ""
            category = CheatCategory.ALL
            selectedId = XmlCheatsheetRepository.items.first().id
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = selected.composeSnippet,
        theory = m6.xmlTheory,
        trySteps = m6.xmlTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 220.dp,
                badge = "${selected.xmlName} → ${selected.composeName}"
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Блок «Было в XML»
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = "${m6.xmlOldLabel}: ${selected.xmlName}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFD97706),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = selected.xmlSnippet,
                                fontFamily = FontFamily.Monospace,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    // Блок «Стало в Compose»
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = "${m6.xmlNewLabel}: ${selected.composeName}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isRussian) selected.summaryRu else selected.summaryEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                maxLines = 3
                            )
                        }
                    }
                }
            }
        },
        controlsContent = {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                placeholder = { Text(m6.xmlSearchPlaceholder, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Rounded.Close, contentDescription = null)
                        }
                    }
                }
            )

            ChipSelectorGroup(
                label = m6.xmlTitle,
                options = CheatCategory.entries,
                selected = category,
                labelProvider = { cat ->
                    when (cat) {
                        CheatCategory.ALL -> m6.xmlCategoryAll
                        CheatCategory.LAYOUT -> m6.xmlCategoryLayout
                        CheatCategory.WIDGETS -> m6.xmlCategoryWidgets
                        CheatCategory.LISTS -> m6.xmlCategoryLists
                        CheatCategory.STYLING -> m6.xmlCategoryStyling
                    }
                },
                onSelect = { category = it }
            )

            if (filtered.isEmpty()) {
                ControlSectionCard(title = m6.xmlNoMatches) {}
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    filtered.forEach { item ->
                        val active = item.id == selected.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { selectedId = item.id },
                            shape = RoundedCornerShape(14.dp),
                            color = if (active) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                width = if (active) 1.5.dp else 1.dp,
                                color = if (active) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                }
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = item.xmlName,
                                        fontFamily = FontFamily.Monospace,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = item.composeName,
                                        fontFamily = FontFamily.Monospace,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = if (isRussian) item.summaryRu else item.summaryEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    )
}
