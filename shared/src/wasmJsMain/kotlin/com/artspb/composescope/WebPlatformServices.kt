package com.artspb.composescope

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.platform.PlatformServices
import com.artspb.composescope.core.util.formatDecimal
import com.artspb.composescope.data.PreferencesStore
import com.artspb.composescope.data.UserPreferences
import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.domain.model.ThemeMode
import com.artspb.composescope.feature.module6.interop.AndroidViewState
import com.artspb.composescope.feature.module6.interop.InteropWidgetOption
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.roundToInt

/**
 * Хранилище настроек и прогресса в браузерном localStorage для Web/Wasm версии.
 */
class LocalStoragePreferencesStore : PreferencesStore {
    private val keyLang = "composescope_lang"
    private val keyTheme = "composescope_theme"
    private val keyDone = "composescope_done"

    private val state = MutableStateFlow(loadInitial())
    override val userPreferences: Flow<UserPreferences> = state.asStateFlow()

    private fun loadInitial(): UserPreferences {
        val lang = AppLanguage.fromCode(window.localStorage.getItem(keyLang))
        val theme = ThemeMode.fromKey(window.localStorage.getItem(keyTheme))
        val doneRaw = window.localStorage.getItem(keyDone).orEmpty()
        val doneSet = doneRaw.split(",").filter { it.isNotBlank() }.toSet()
        return UserPreferences(language = lang, themeMode = theme, completedLabIds = doneSet)
    }

    override suspend fun setLanguage(language: AppLanguage) {
        window.localStorage.setItem(keyLang, language.code)
        state.update { it.copy(language = language) }
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        window.localStorage.setItem(keyTheme, mode.key)
        state.update { it.copy(themeMode = mode) }
    }

    override suspend fun toggleLabCompleted(labId: String) {
        state.update { current ->
            val updated = if (labId in current.completedLabIds) {
                current.completedLabIds - labId
            } else {
                current.completedLabIds + labId
            }
            window.localStorage.setItem(keyDone, updated.joinToString(","))
            current.copy(completedLabIds = updated)
        }
    }
}

/**
 * Web/Wasm реализация платформенных сервисов:
 * браузерный Clipboard API, фон страницы и интерактивная симуляция AndroidView.
 */
class WasmPlatformServices : PlatformServices {
    override val isWeb: Boolean = true

    @OptIn(ExperimentalWasmJsInterop::class)
    override fun copyToClipboard(text: String) {
        runCatching {
            window.navigator.clipboard.writeText(text)
        }
    }

    @Composable
    override fun SyncSystemBars(useDarkTheme: Boolean) {
        SideEffect {
            document.body?.style?.backgroundColor = if (useDarkTheme) "#0B1120" else "#F8FAFC"
        }
    }

    @Composable
    override fun AndroidViewInteropStage(
        state: AndroidViewState,
        onStateChange: (AndroidViewState) -> Unit,
        onFactoryCall: () -> Unit,
        onUpdateCall: () -> Unit
    ) {
        val m6 = LocalStrings.current.m6

        // Честно показываю жизненный цикл: factory вызывается 1 раз на виджет, update — при каждом изменении State
        LaunchedEffect(state.widget) {
            onFactoryCall()
        }
        LaunchedEffect(state.widget, state.progress, state.rating, state.highlightHtml) {
            onUpdateCall()
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (state.widget) {
                InteropWidgetOption.SEEK_BAR -> {
                    Slider(
                        value = state.progress.toFloat(),
                        onValueChange = { onStateChange(state.copy(progress = it.roundToInt())) },
                        valueRange = 0f..100f,
                        modifier = Modifier.fillMaxWidth()
                    )
                    LinearProgressIndicator(
                        progress = { state.progress / 100f },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "${m6.interopSyncHint}: ${state.progress}% (Web simulation)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                InteropWidgetOption.RATING_BAR -> {
                    Row(horizontalArrangement = Arrangement.Center) {
                        for (star in 1..5) {
                            IconButton(onClick = { onStateChange(state.copy(rating = star.toFloat())) }) {
                                Icon(
                                    imageVector = if (star <= state.rating) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                                    contentDescription = null,
                                    tint = Color(0xFFF59E0B)
                                )
                            }
                        }
                    }
                    Text(
                        text = "Compose State: ★ ${formatDecimal(state.rating, 1)} / 5.0 (Web simulation)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                InteropWidgetOption.HTML_TEXT_VIEW -> {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        val styled = buildAnnotatedString {
                            if (state.highlightHtml) {
                                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append("Jetpack Compose") }
                                append(" + ")
                                withStyle(SpanStyle(fontStyle = FontStyle.Italic)) { append("Classic Android TextView") }
                                append(" via ")
                                withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("HtmlCompat") }
                            } else {
                                append("Plain classic Android TextView rendered inside Jetpack Compose")
                            }
                        }
                        Text(
                            text = styled,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }
    }
}
