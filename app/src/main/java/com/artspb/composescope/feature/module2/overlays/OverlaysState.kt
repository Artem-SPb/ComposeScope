package com.artspb.composescope.feature.module2.overlays

import androidx.compose.runtime.Immutable

enum class ActiveOverlaySnippet(val label: String) {
    SCAFFOLD("Scaffold + Snackbar"),
    DIALOG("AlertDialog"),
    SHEET("ModalBottomSheet")
}

@Immutable
data class OverlaysState(
    val showTopBar: Boolean = true,
    val showBottomBar: Boolean = true,
    val showFab: Boolean = true,
    val snackbarWithAction: Boolean = true,
    val selectedNavIndex: Int = 0,
    val lastSnippet: ActiveOverlaySnippet = ActiveOverlaySnippet.SCAFFOLD,
    val lastEvent: String = "Scaffold ready"
)

object OverlaysCodeGen {

    fun generate(state: OverlaysState): String = when (state.lastSnippet) {
        ActiveOverlaySnippet.SCAFFOLD -> buildString {
            appendLine("val snackbarHostState = remember { SnackbarHostState() }")
            appendLine("val scope = rememberCoroutineScope()")
            appendLine("")
            appendLine("Scaffold(")
            if (state.showTopBar) {
                appendLine("    topBar = { TopAppBar(title = { Text(\"ComposeScope\") }) },")
            }
            if (state.showBottomBar) {
                appendLine("    bottomBar = { NavigationBar { /* items */ } },")
            }
            if (state.showFab) {
                appendLine("    floatingActionButton = {")
                appendLine("        FloatingActionButton(onClick = {")
                appendLine("            scope.launch {")
                if (state.snackbarWithAction) {
                    appendLine("                snackbarHostState.showSnackbar(\"Archived\", actionLabel = \"Undo\")")
                } else {
                    appendLine("                snackbarHostState.showSnackbar(\"Archived\")")
                }
                appendLine("            }")
                appendLine("        }) { Icon(Icons.Rounded.Add, null) }")
                appendLine("    },")
            }
            appendLine("    snackbarHost = { SnackbarHost(snackbarHostState) }")
            appendLine(") { innerPadding ->")
            appendLine("    Content(Modifier.padding(innerPadding))")
            append("}")
        }

        ActiveOverlaySnippet.DIALOG -> buildString {
            appendLine("var showDialog by remember { mutableStateOf(true) }")
            appendLine("if (showDialog) {")
            appendLine("    AlertDialog(")
            appendLine("        onDismissRequest = { showDialog = false },")
            appendLine("        title = { Text(\"Delete draft?\") },")
            appendLine("        text = { Text(\"This action requires explicit confirmation.\") },")
            appendLine("        confirmButton = {")
            appendLine("            TextButton(onClick = { showDialog = false }) { Text(\"Delete\") }")
            appendLine("        },")
            appendLine("        dismissButton = {")
            appendLine("            TextButton(onClick = { showDialog = false }) { Text(\"Cancel\") }")
            appendLine("        }")
            appendLine("    )")
            append("}")
        }

        ActiveOverlaySnippet.SHEET -> buildString {
            appendLine("var showSheet by remember { mutableStateOf(true) }")
            appendLine("if (showSheet) {")
            appendLine("    ModalBottomSheet(")
            appendLine("        onDismissRequest = { showSheet = false }")
            appendLine("    ) {")
            appendLine("        Column(Modifier.padding(20.dp)) {")
            appendLine("            Text(\"ModalBottomSheet\", style = MaterialTheme.typography.titleLarge)")
            appendLine("            Button(onClick = { showSheet = false }) { Text(\"Close\") }")
            appendLine("        }")
            appendLine("    }")
            append("}")
        }
    }
}
