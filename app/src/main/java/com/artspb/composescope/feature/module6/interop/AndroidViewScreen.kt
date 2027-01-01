package com.artspb.composescope.feature.module6.interop

import android.widget.RatingBar
import android.widget.SeekBar
import android.widget.TextView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun AndroidViewScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m6 = strings.m6
    var state by remember { mutableStateOf(AndroidViewState()) }
    var factoryCalls by remember(state.widget) { mutableIntStateOf(0) }
    var updateCalls by remember(state.widget) { mutableIntStateOf(0) }

    val liveCode = remember(state) { AndroidViewCodeGen.generate(state) }

    LabScaffold(
        title = m6.interopTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = AndroidViewState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m6.interopTheory,
        trySteps = m6.interopTrySteps,
        previewContent = {
            val textColorArgb = MaterialTheme.colorScheme.onSurface.toArgb()

            PreviewStageBox(
                height = 225.dp,
                badge = state.widget.label
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, start = 8.dp, end = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Счётчики вызовов factory (всегда 1!) vs update (растёт при каждом изменении State)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        InteropCounterPill(m6.interopFactoryCount(factoryCalls), Color(0xFF0D9488))
                        InteropCounterPill(m6.interopUpdateCount(updateCalls), Color(0xFF2563EB))
                    }

                    key(state.widget) {
                        when (state.widget) {
                            InteropWidgetOption.SEEK_BAR -> {
                                AndroidView(
                                    modifier = Modifier.fillMaxWidth(),
                                    factory = { context ->
                                        factoryCalls++
                                        SeekBar(context).apply {
                                            max = 100
                                            progress = state.progress
                                            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                                                override fun onProgressChanged(
                                                    sb: SeekBar?,
                                                    value: Int,
                                                    fromUser: Boolean
                                                ) {
                                                    if (fromUser) {
                                                        state = state.copy(progress = value)
                                                    }
                                                }
                                                override fun onStartTrackingTouch(sb: SeekBar?) = Unit
                                                override fun onStopTrackingTouch(sb: SeekBar?) = Unit
                                            })
                                        }
                                    },
                                    update = { seekBar ->
                                        updateCalls++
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
                                    factory = { context ->
                                        factoryCalls++
                                        RatingBar(context).apply {
                                            numStars = 5
                                            stepSize = 0.5f
                                            rating = state.rating
                                            setOnRatingBarChangeListener { _, value, fromUser ->
                                                if (fromUser) {
                                                    state = state.copy(rating = value)
                                                }
                                            }
                                        }
                                    },
                                    update = { bar ->
                                        updateCalls++
                                        if (bar.rating != state.rating) {
                                            bar.rating = state.rating
                                        }
                                    }
                                )
                                Text(
                                    text = "Compose State: ★ ${String.format(Locale.US, "%.1f", state.rating)} / 5.0",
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
                                        factory = { context ->
                                            factoryCalls++
                                            TextView(context).apply { textSize = 15f }
                                        },
                                        update = { tv ->
                                            updateCalls++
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
        },
        controlsContent = {
            ControlSectionCard(title = m6.interopWidgetTitle) {
                ChipSelectorGroup(
                    label = m6.interopWidgetTitle,
                    options = InteropWidgetOption.entries,
                    selected = state.widget,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(widget = it) }
                )

                when (state.widget) {
                    InteropWidgetOption.SEEK_BAR -> {
                        LabeledSlider(
                            label = m6.interopComposeSliderLabel,
                            valueText = "${state.progress}%",
                            value = state.progress.toFloat(),
                            onValueChange = { state = state.copy(progress = it.roundToInt()) },
                            valueRange = 0f..100f
                        )
                    }

                    InteropWidgetOption.RATING_BAR -> {
                        LabeledSlider(
                            label = m6.interopComposeSliderLabel,
                            valueText = "★ ${String.format(Locale.US, "%.1f", state.rating)}",
                            value = state.rating,
                            onValueChange = { state = state.copy(rating = (it * 2).roundToInt() / 2f) },
                            valueRange = 0f..5f,
                            steps = 9
                        )
                    }

                    InteropWidgetOption.HTML_TEXT_VIEW -> {
                        LabeledSwitch(
                            label = m6.interopHtmlBoldToggle,
                            checked = state.highlightHtml,
                            onCheckedChange = { state = state.copy(highlightHtml = it) }
                        )
                    }
                }
            }
        }
    )
}

@Composable
private fun InteropCounterPill(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.14f)
    ) {
        Text(
            text = text,
            fontFamily = FontFamily.Monospace,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
