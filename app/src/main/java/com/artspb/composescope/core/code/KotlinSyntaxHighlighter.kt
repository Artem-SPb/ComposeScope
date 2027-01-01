package com.artspb.composescope.core.code

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import com.artspb.composescope.core.ui.theme.CodeAnnotation
import com.artspb.composescope.core.ui.theme.CodeComment
import com.artspb.composescope.core.ui.theme.CodeKeyword
import com.artspb.composescope.core.ui.theme.CodeNumber
import com.artspb.composescope.core.ui.theme.CodeParam
import com.artspb.composescope.core.ui.theme.CodePlain
import com.artspb.composescope.core.ui.theme.CodeString
import com.artspb.composescope.core.ui.theme.CodeType

/**
 * Лёгкий лексер подсветки Kotlin/Compose кода без сторонних зависимостей.
 * Подсвечивает ключевые слова, аннотации, типы/Composable, именованные параметры,
 * строки, числа с единицами (.dp, .sp, f) и комментарии.
 */
object KotlinSyntaxHighlighter {

    private val keywords = setOf(
        "val", "var", "fun", "class", "object", "interface", "data", "enum",
        "if", "else", "when", "for", "while", "return", "true", "false", "null",
        "by", "import", "package", "private", "internal", "override", "in", "is", "as"
    )

    private val keywordStyle = SpanStyle(color = CodeKeyword, fontWeight = FontWeight.SemiBold)
    private val annotationStyle = SpanStyle(color = CodeAnnotation, fontWeight = FontWeight.Medium)
    private val typeStyle = SpanStyle(color = CodeType, fontWeight = FontWeight.Medium)
    private val paramStyle = SpanStyle(color = CodeParam)
    private val stringStyle = SpanStyle(color = CodeString)
    private val numberStyle = SpanStyle(color = CodeNumber)
    private val commentStyle = SpanStyle(color = CodeComment, fontStyle = FontStyle.Italic)
    private val plainStyle = SpanStyle(color = CodePlain)

    fun highlight(code: String): AnnotatedString = buildAnnotatedString {
        var i = 0
        val n = code.length
        while (i < n) {
            val c = code[i]
            when {
                // Однострочный комментарий // ...
                c == '/' && i + 1 < n && code[i + 1] == '/' -> {
                    val end = code.indexOf('\n', i).let { if (it == -1) n else it }
                    withStyle(commentStyle) { append(code.substring(i, end)) }
                    i = end
                }
                // Строковый литерал "..."
                c == '"' -> {
                    var j = i + 1
                    while (j < n) {
                        if (code[j] == '\\' && j + 1 < n) {
                            j += 2
                        } else if (code[j] == '"') {
                            j++
                            break
                        } else {
                            j++
                        }
                    }
                    withStyle(stringStyle) { append(code.substring(i, j)) }
                    i = j
                }
                // Аннотация @Composable и т.п.
                c == '@' && i + 1 < n && code[i + 1].isLetter() -> {
                    var j = i + 1
                    while (j < n && (code[j].isLetterOrDigit() || code[j] == '_')) j++
                    withStyle(annotationStyle) { append(code.substring(i, j)) }
                    i = j
                }
                // Числа (включая 0xFF..., дробные 1.5f и суффиксы .dp / .sp)
                c.isDigit() -> {
                    var j = i
                    if (c == '0' && j + 1 < n && (code[j + 1] == 'x' || code[j + 1] == 'X')) {
                        j += 2
                        while (j < n && (code[j].isDigit() || code[j] in 'a'..'f' || code[j] in 'A'..'F')) j++
                    } else {
                        while (j < n && code[j].isDigit()) j++
                        if (j + 1 < n && code[j] == '.' && code[j + 1].isDigit()) {
                            j++
                            while (j < n && code[j].isDigit()) j++
                        }
                        if (j < n && (code[j] == 'f' || code[j] == 'F' || code[j] == 'L')) {
                            j++
                        }
                    }
                    // Подхватываю Compose-единицы сразу после числа (.dp, .sp, .em)
                    val remaining = code.substring(j)
                    when {
                        remaining.startsWith(".dp") -> j += 3
                        remaining.startsWith(".sp") -> j += 3
                        remaining.startsWith(".em") -> j += 3
                    }
                    withStyle(numberStyle) { append(code.substring(i, j)) }
                    i = j
                }
                // Идентификаторы: ключевые слова, типы/Composable, именованные аргументы
                c.isLetter() || c == '_' -> {
                    var j = i
                    while (j < n && (code[j].isLetterOrDigit() || code[j] == '_')) j++
                    val word = code.substring(i, j)

                    // Проверяю, идёт ли дальше " =" (именованный аргумент Kotlin)
                    var k = j
                    while (k < n && code[k] == ' ') k++
                    val isNamedArg = k < n && code[k] == '=' && (k + 1 >= n || code[k + 1] != '=')

                    val style = when {
                        word in keywords -> keywordStyle
                        word[0].isUpperCase() -> typeStyle
                        isNamedArg -> paramStyle
                        else -> plainStyle
                    }
                    withStyle(style) { append(word) }
                    i = j
                }
                else -> {
                    withStyle(plainStyle) { append(c) }
                    i++
                }
            }
        }
    }
}
