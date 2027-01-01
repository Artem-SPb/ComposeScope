package com.artspb.composescope.core.code

import com.artspb.composescope.core.ui.theme.CodeAnnotation
import com.artspb.composescope.core.ui.theme.CodeComment
import com.artspb.composescope.core.ui.theme.CodeKeyword
import com.artspb.composescope.core.ui.theme.CodeNumber
import com.artspb.composescope.core.ui.theme.CodeString
import com.artspb.composescope.core.ui.theme.CodeType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class KotlinSyntaxHighlighterTest {

    @Test
    fun preservesOriginalTextAndHighlightsTokens() {
        val sample = """
            @Composable
            fun Demo() {
                // комментарий
                val size = 16.dp
                Text(text = "Hello")
            }
        """.trimIndent()

        val result = KotlinSyntaxHighlighter.highlight(sample)

        assertEquals(sample, result.text)
        val colors = result.spanStyles.map { it.item.color }.toSet()
        assertTrue(CodeAnnotation in colors)
        assertTrue(CodeKeyword in colors)
        assertTrue(CodeComment in colors)
        assertTrue(CodeNumber in colors)
        assertTrue(CodeType in colors)
        assertTrue(CodeString in colors)
    }
}
