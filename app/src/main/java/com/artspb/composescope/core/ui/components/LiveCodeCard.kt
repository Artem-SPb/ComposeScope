package com.artspb.composescope.core.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.code.KotlinSyntaxHighlighter
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.theme.CodeBorder
import com.artspb.composescope.core.ui.theme.CodeHeaderBg
import com.artspb.composescope.core.ui.theme.CodeLineNumber
import com.artspb.composescope.core.ui.theme.CodeSurfaceBg
import com.artspb.composescope.core.ui.theme.CodeTextStyle
import kotlinx.coroutines.delay

/**
 * Карточка живого Kotlin-кода с подсветкой синтаксиса, номерами строк и кнопкой Copy.
 */
@Composable
fun LiveCodeCard(
    code: String,
    modifier: Modifier = Modifier,
    title: String? = null
) {
    val strings = LocalStrings.current
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }

    LaunchedEffect(copied) {
        if (copied) {
            delay(1800)
            copied = false
        }
    }

    val highlighted = remember(code) { KotlinSyntaxHighlighter.highlight(code) }
    val lineNumbers = remember(code) {
        val count = code.count { it == '\n' } + 1
        (1..count).joinToString("\n") { it.toString().padStart(2, ' ') }
    }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = CodeSurfaceBg,
        border = BorderStroke(1.dp, CodeBorder)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Заголовок карточки с кнопкой копирования
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CodeHeaderBg)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.Code,
                        contentDescription = null,
                        tint = Color(0xFF38BDF8),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = title ?: strings.liveCodeTitle,
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFFE2E8F0),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                FilledTonalButton(
                    onClick = {
                        copyToClipboard(context, code)
                        copied = true
                    },
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = if (copied) Color(0xFF065F46) else Color(0xFF334155),
                        contentColor = if (copied) Color(0xFFA7F3D0) else Color(0xFFF1F5F9)
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 12.dp,
                        vertical = 4.dp
                    )
                ) {
                    AnimatedContent(targetState = copied, label = "copyState") { isCopied ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isCopied) Icons.Rounded.Check else Icons.Rounded.ContentCopy,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (isCopied) strings.copied else strings.copy,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            // Тело кода с номерами строк и горизонтальным скроллом
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Text(
                    text = lineNumbers,
                    style = CodeTextStyle,
                    color = CodeLineNumber,
                    modifier = Modifier.padding(end = 12.dp)
                )
                SelectionContainer(
                    modifier = Modifier
                        .weight(1f)
                        .horizontalScroll(rememberScrollState())
                ) {
                    Text(
                        text = highlighted,
                        style = CodeTextStyle
                    )
                }
            }
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val manager = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return
    manager.setPrimaryClip(ClipData.newPlainText("ComposeScope Kotlin Code", text))
}
