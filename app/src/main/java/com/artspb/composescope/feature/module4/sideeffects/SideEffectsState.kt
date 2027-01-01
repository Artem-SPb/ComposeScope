package com.artspb.composescope.feature.module4.sideeffects

import androidx.compose.runtime.Immutable

enum class SideEffectEventType(val tag: String) {
    LAUNCHED_START("LaunchedEffect"),
    LAUNCHED_CANCEL("Cancelled"),
    DISPOSABLE_START("DisposableEffect"),
    ON_DISPOSE("onDispose"),
    SIDE_EFFECT("SideEffect"),
    COROUTINE_SCOPE("CoroutineScope")
}

@Immutable
data class SideEffectLogEntry(
    val seq: Int,
    val type: SideEffectEventType,
    val detail: String
)

object SideEffectsCodeGen {

    fun generate(userId: Int, isMounted: Boolean): String = buildString {
        appendLine("val scope = rememberCoroutineScope()")
        appendLine("")
        appendLine("if (isMounted) { // сейчас: $isMounted")
        appendLine("    // 1. Запускает корутину при входе и при смене ключа userId (#$userId)")
        appendLine("    LaunchedEffect(userId) {")
        appendLine("        loadProfile(userId) // отменится автоматически при смене ключа или выходе")
        appendLine("    }")
        appendLine("")
        appendLine("    // 2. Подписка + гарантированная очистка в onDispose")
        appendLine("    DisposableEffect(userId) {")
        appendLine("        val listener = subscribe(userId)")
        appendLine("        onDispose { listener.unsubscribe() }")
        appendLine("    }")
        appendLine("")
        appendLine("    // 3. Выполняется после КАЖДОЙ успешной рекомпозиции")
        appendLine("    SideEffect { analytics.sync(userId) }")
        appendLine("}")
        appendLine("")
        appendLine("// 4. Корутины по клику запускаем через rememberCoroutineScope")
        append("Button(onClick = { scope.launch { sendClick() } }) { Text(\"Click\") }")
    }
}
