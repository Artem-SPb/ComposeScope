package com.artspb.composescope

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.RatingBar
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import androidx.core.view.WindowCompat
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.platform.PlatformServices
import com.artspb.composescope.core.util.formatDecimal
import com.artspb.composescope.feature.module6.interop.AndroidViewState
import com.artspb.composescope.feature.module6.interop.InteropWidgetOption

/**
 * Нативные Android-реализации платформенных сервисов:
 * ClipboardManager, WindowCompat, системный BackHandler и настоящий AndroidView.
 */
class AndroidPlatformServices(
    private val context: Context
) : PlatformServices {

    override val isWeb: Boolean = false

    override fun copyToClipboard(text: String) {
        val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
        manager.setPrimaryClip(ClipData.newPlainText("ComposeScope Kotlin Code", text))
    }

    @Composable
    override fun SyncSystemBars(useDarkTheme: Boolean) {
        val view = LocalView.current
        if (!view.isInEditMode) {
            SideEffect {
                val window = (view.context as? Activity)?.window ?: return@SideEffect
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !useDarkTheme
                    isAppearanceLightNavigationBars = !useDarkTheme
                }
            }
        }
    }

    @Composable
    override fun BackHandlerEffect(enabled: Boolean, onBack: () -> Unit) {
        BackHandler(enabled = enabled, onBack = onBack)
    }

    @Composable
    override fun AndroidViewInteropStage(
        state: AndroidViewState,
        onStateChange: (AndroidViewState) -> Unit,
        onFactoryCall: () -> Unit,
        onUpdateCall: () -> Unit
    ) {
        val m6 = LocalStrings.current.m6
        val textColorArgb = MaterialTheme.colorScheme.onSurface.toArgb()

        key(state.widget) {
            when (state.widget) {
                InteropWidgetOption.SEEK_BAR -> {
                    AndroidView(
                        modifier = Modifier.fillMaxWidth(),
                        factory = { ctx ->
                            onFactoryCall()
                            SeekBar(ctx).apply {
                                max = 100
                                progress = state.progress
                                setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                                    override fun onProgressChanged(sb: SeekBar?, value: Int, fromUser: Boolean) {
                                        if (fromUser) onStateChange(state.copy(progress = value))
                                    }
                                    override fun onStartTrackingTouch(sb: SeekBar?) = Unit
                                    override fun onStopTrackingTouch(sb: SeekBar?) = Unit
                                })
                            }
                        },
                        update = { seekBar ->
                            onUpdateCall()
                            if (seekBar.progress != state.progress) {
                                seekBar.progress = state.progress
                            }
                        }
                    )
                    LinearProgressIndicator(
                        progress = { state.progress / 100f },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = "${m6.interopSyncHint}: ${state.progress}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                InteropWidgetOption.RATING_BAR -> {
                    AndroidView(
                        factory = { ctx ->
                            onFactoryCall()
                            RatingBar(ctx).apply {
                                numStars = 5
                                stepSize = 0.5f
                                rating = state.rating
                                setOnRatingBarChangeListener { _, value, fromUser ->
                                    if (fromUser) onStateChange(state.copy(rating = value))
                                }
                            }
                        },
                        update = { bar ->
                            onUpdateCall()
                            if (bar.rating != state.rating) {
                                bar.rating = state.rating
                            }
                        }
                    )
                    Text(
                        text = "Compose State: ★ ${formatDecimal(state.rating, 1)} / 5.0",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                InteropWidgetOption.HTML_TEXT_VIEW -> {
                    val htmlSource = if (state.highlightHtml) {
                        "<b>Jetpack Compose</b> + <i>Classic Android TextView</i> via <u>HtmlCompat</u>"
                    } else {
                        "Plain classic Android TextView rendered inside Jetpack Compose"
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        AndroidView(
                            modifier = Modifier.padding(14.dp),
                            factory = { ctx ->
                                onFactoryCall()
                                TextView(ctx).apply { textSize = 15f }
                            },
                            update = { tv ->
                                onUpdateCall()
                                tv.setTextColor(textColorArgb)
                                tv.text = HtmlCompat.fromHtml(
                                    htmlSource,
                                    HtmlCompat.FROM_HTML_MODE_COMPACT
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
