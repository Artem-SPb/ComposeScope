package com.artspb.composescope.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings

private enum class LabTab { THEORY, SETTINGS, CODE }

/**
 * Единый каркас экрана лаборатории:
 * 1. Сверху закреплена живая сцена (Preview Stage), всегда на виду.
 * 2. Под сценой — 3 понятные вкладки: «Теория | Настройки | Код».
 *    Для ещё не изученной темы открываю «Теорию», а для изученной — сразу «Настройки».
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabScaffold(
    title: String,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onReset: () -> Unit,
    onToggleCompleted: () -> Unit,
    liveCode: String,
    theory: String? = null,
    trySteps: List<String> = emptyList(),
    previewContent: @Composable () -> Unit,
    controlsContent: @Composable ColumnScope.() -> Unit
) {
    val strings = LocalStrings.current
    val initialTab = if (theory != null && !isCompleted) LabTab.THEORY else LabTab.SETTINGS
    var activeTab by rememberSaveable { mutableStateOf(initialTab) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = strings.back
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onReset) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = strings.reset
                        )
                    }
                    FilterChip(
                        selected = isCompleted,
                        onClick = onToggleCompleted,
                        label = {
                            Text(
                                text = if (isCompleted) strings.completed else strings.markDone,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = if (isCompleted) {
                                    Icons.Rounded.CheckCircle
                                } else {
                                    Icons.Rounded.RadioButtonUnchecked
                                },
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.secondary
                        ),
                        modifier = Modifier.padding(end = 10.dp)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            // Закреплённая живая сцена сверху
            previewContent()

            Spacer(Modifier.height(10.dp))

            // 3 раздельные вкладки: Теория | Настройки | Код
            val tabs = if (theory != null) {
                listOf(
                    LabTab.THEORY to strings.tabTheory,
                    LabTab.SETTINGS to strings.tabSettings,
                    LabTab.CODE to strings.tabCode
                )
            } else {
                listOf(
                    LabTab.SETTINGS to strings.tabSettings,
                    LabTab.CODE to strings.tabCode
                )
            }
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, (tab, label) ->
                    SegmentedButton(
                        selected = activeTab == tab,
                        onClick = { activeTab = tab },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                        label = { Text(label, style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Контент выбранной вкладки
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (activeTab) {
                    LabTab.THEORY -> {
                        if (theory != null) {
                            TheoryGuideCard(
                                theory = theory,
                                trySteps = trySteps,
                                onOpenSettings = { activeTab = LabTab.SETTINGS }
                            )
                        }
                    }
                    LabTab.SETTINGS -> {
                        controlsContent()
                    }
                    LabTab.CODE -> {
                        LiveCodeCard(code = liveCode)
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
