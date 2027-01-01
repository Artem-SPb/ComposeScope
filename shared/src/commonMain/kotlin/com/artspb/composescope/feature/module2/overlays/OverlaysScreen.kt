package com.artspb.composescope.feature.module2.overlays

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverlaysScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m2 = strings.m2
    var state by remember { mutableStateOf(OverlaysState()) }
    var showDialog by remember { mutableStateOf(false) }
    var showSheet by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val liveCode = remember(state) { OverlaysCodeGen.generate(state) }

    fun triggerSnackbar() {
        state = state.copy(lastSnippet = ActiveOverlaySnippet.SCAFFOLD, lastEvent = "Snackbar shown")
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            val result = snackbarHostState.showSnackbar(
                message = m2.overlaySnackbarMsg,
                actionLabel = if (state.snackbarWithAction) m2.overlaySnackbarAction else null
            )
            if (result == SnackbarResult.ActionPerformed) {
                state = state.copy(lastEvent = m2.overlaySnackbarUndone)
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                state = state.copy(lastEvent = "Dialog dismissed")
            },
            title = { Text(m2.overlayDialogTitle) },
            text = { Text(m2.overlayDialogBody) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        state = state.copy(lastEvent = "Dialog confirmed")
                    }
                ) {
                    Text(m2.overlayDialogConfirm)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        state = state.copy(lastEvent = "Dialog canceled")
                    }
                ) {
                    Text(m2.overlayDialogDismiss)
                }
            }
        )
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = {
                showSheet = false
                state = state.copy(lastEvent = "BottomSheet dismissed")
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = m2.overlaySheetTitle,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = m2.overlaySheetBody,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = {
                        showSheet = false
                        state = state.copy(lastEvent = "BottomSheet closed")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(m2.overlaySheetClose)
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }

    LabScaffold(
        title = m2.overlayTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = OverlaysState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m2.overlayTheory,
        trySteps = m2.overlayTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 240.dp,
                badge = m2.overlayLastEvent(state.lastEvent)
            ) {
                // Мини-экран со встроенным Scaffold прямо внутри сцены
                Surface(
                    modifier = Modifier
                        .fillMaxWidth(0.88f)
                        .height(210.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Scaffold(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(16.dp)),
                        topBar = {
                            if (state.showTopBar) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(36.dp)
                                        .background(MaterialTheme.colorScheme.primaryContainer)
                                        .padding(horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "TopAppBar",
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }
                        },
                        bottomBar = {
                            if (state.showBottomBar) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(40.dp)
                                        .background(MaterialTheme.colorScheme.surfaceContainer),
                                    horizontalArrangement = Arrangement.SpaceEvenly,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val navIcons = listOf(
                                        Icons.Rounded.Home,
                                        Icons.Rounded.Explore,
                                        Icons.Rounded.Notifications
                                    )
                                    navIcons.forEachIndexed { idx, icon ->
                                        val active = state.selectedNavIndex == idx
                                        Surface(
                                            onClick = { state = state.copy(selectedNavIndex = idx) },
                                            shape = RoundedCornerShape(10.dp),
                                            color = if (active) {
                                                MaterialTheme.colorScheme.secondaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.surfaceContainer
                                            }
                                        ) {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = null,
                                                tint = if (active) {
                                                    MaterialTheme.colorScheme.onSecondaryContainer
                                                } else {
                                                    MaterialTheme.colorScheme.onSurfaceVariant
                                                },
                                                modifier = Modifier
                                                    .padding(horizontal = 14.dp, vertical = 4.dp)
                                                    .size(18.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        },
                        floatingActionButton = {
                            if (state.showFab) {
                                SmallFloatingActionButton(
                                    onClick = { triggerSnackbar() }
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = null)
                                }
                            }
                        },
                        snackbarHost = { SnackbarHost(snackbarHostState) }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Content (innerPadding)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m2.overlayTriggerTitle) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilledTonalButton(
                        onClick = { triggerSnackbar() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m2.overlayShowSnackbar, style = MaterialTheme.typography.labelMedium)
                    }
                    FilledTonalButton(
                        onClick = {
                            state = state.copy(lastSnippet = ActiveOverlaySnippet.DIALOG)
                            showDialog = true
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m2.overlayShowDialog, style = MaterialTheme.typography.labelMedium)
                    }
                    FilledTonalButton(
                        onClick = {
                            state = state.copy(lastSnippet = ActiveOverlaySnippet.SHEET)
                            showSheet = true
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(m2.overlayShowSheet, style = MaterialTheme.typography.labelMedium)
                    }
                }
                LabeledSwitch(
                    label = m2.overlaySnackbarWithAction,
                    checked = state.snackbarWithAction,
                    onCheckedChange = { state = state.copy(snackbarWithAction = it) }
                )
            }

            ControlSectionCard(title = m2.overlayScaffoldSlots) {
                LabeledSwitch(
                    label = m2.overlayShowTopBar,
                    checked = state.showTopBar,
                    onCheckedChange = {
                        state = state.copy(showTopBar = it, lastSnippet = ActiveOverlaySnippet.SCAFFOLD)
                    }
                )
                LabeledSwitch(
                    label = m2.overlayShowBottomBar,
                    checked = state.showBottomBar,
                    onCheckedChange = {
                        state = state.copy(showBottomBar = it, lastSnippet = ActiveOverlaySnippet.SCAFFOLD)
                    }
                )
                LabeledSwitch(
                    label = m2.overlayShowFab,
                    checked = state.showFab,
                    onCheckedChange = {
                        state = state.copy(showFab = it, lastSnippet = ActiveOverlaySnippet.SCAFFOLD)
                    }
                )
            }
        }
    )
}
