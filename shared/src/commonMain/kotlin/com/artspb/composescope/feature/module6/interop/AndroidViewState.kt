package com.artspb.composescope.feature.module6.interop

import androidx.compose.runtime.Immutable
import com.artspb.composescope.core.util.formatDecimal

enum class InteropWidgetOption(val label: String) {
    SEEK_BAR("SeekBar"),
    RATING_BAR("RatingBar"),
    HTML_TEXT_VIEW("TextView (HTML)")
}

@Immutable
data class AndroidViewState(
    val widget: InteropWidgetOption = InteropWidgetOption.SEEK_BAR,
    val progress: Int = 55,
    val rating: Float = 3.5f,
    val highlightHtml: Boolean = true
)

object AndroidViewCodeGen {

    fun generate(state: AndroidViewState): String = when (state.widget) {
        InteropWidgetOption.SEEK_BAR -> """
            var progress by remember { mutableIntStateOf(${state.progress}) }

            AndroidView(
                factory = { context ->
                    // Вызывается 1 раз при создании View
                    SeekBar(context).apply {
                        max = 100
                        setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                            override fun onProgressChanged(sb: SeekBar?, value: Int, fromUser: Boolean) {
                                if (fromUser) progress = value
                            }
                            override fun onStartTrackingTouch(sb: SeekBar?) = Unit
                            override fun onStopTrackingTouch(sb: SeekBar?) = Unit
                        })
                    }
                },
                update = { seekBar ->
                    // Вызывается при каждом изменении Compose State
                    if (seekBar.progress != progress) seekBar.progress = progress
                }
            )
        """.trimIndent()

        InteropWidgetOption.RATING_BAR -> """
            var rating by remember { mutableFloatStateOf(${formatDecimal(state.rating, 1)}f) }

            AndroidView(
                factory = { context ->
                    RatingBar(context).apply {
                        numStars = 5
                        stepSize = 0.5f
                        setOnRatingBarChangeListener { _, value, fromUser ->
                            if (fromUser) rating = value
                        }
                    }
                },
                update = { bar ->
                    if (bar.rating != rating) bar.rating = rating
                }
            )
        """.trimIndent()

        InteropWidgetOption.HTML_TEXT_VIEW -> """
            val html = ${if (state.highlightHtml) "\"<b>Compose</b> + <i>Classic Android View</i> via HtmlCompat\"" else "\"Plain TextView rendered inside Jetpack Compose\""}

            AndroidView(
                factory = { context -> TextView(context) },
                update = { textView ->
                    textView.text = HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_COMPACT)
                }
            )
        """.trimIndent()
    }
}
