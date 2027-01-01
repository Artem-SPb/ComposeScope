package com.artspb.composescope.core.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import com.artspb.composescope.feature.module6.interop.AndroidViewState

/**
 * Минимальный набор платформенных возможностей, которые отличаются между Android и Web/Wasm.
 */
interface PlatformServices {
    val isWeb: Boolean get() = false

    fun copyToClipboard(text: String)

    @Composable
    fun SyncSystemBars(useDarkTheme: Boolean) {}

    @Composable
    fun BackHandlerEffect(enabled: Boolean, onBack: () -> Unit) {}

    @Composable
    fun AndroidViewInteropStage(
        state: AndroidViewState,
        onStateChange: (AndroidViewState) -> Unit,
        onFactoryCall: () -> Unit,
        onUpdateCall: () -> Unit
    )
}

private object FallbackPlatformServices : PlatformServices {
    override fun copyToClipboard(text: String) = Unit

    @Composable
    override fun AndroidViewInteropStage(
        state: AndroidViewState,
        onStateChange: (AndroidViewState) -> Unit,
        onFactoryCall: () -> Unit,
        onUpdateCall: () -> Unit
    ) = Unit
}

val LocalPlatformServices = staticCompositionLocalOf<PlatformServices> {
    FallbackPlatformServices
}
