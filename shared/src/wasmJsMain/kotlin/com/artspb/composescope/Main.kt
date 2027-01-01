package com.artspb.composescope

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import kotlinx.browser.document

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val root = document.getElementById("ComposeScopeRoot") ?: document.body ?: return
    val preferencesStore = LocalStoragePreferencesStore()
    val platformServices = WasmPlatformServices()

    // Убираю HTML-заглушку загрузки перед рендером Compose Canvas
    document.getElementById("loading-screen")?.remove()

    ComposeViewport(root) {
        ComposeScopeRoot(
            preferencesStore = preferencesStore,
            platformServices = platformServices
        )
    }
}
