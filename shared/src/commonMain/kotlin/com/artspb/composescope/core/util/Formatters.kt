package com.artspb.composescope.core.util

import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.roundToLong

/**
 * Кроссплатформенное форматирование Float с фиксированным числом знаков после точки
 * (замена JVM-only String.format для Android + Web/Wasm).
 */
fun formatDecimal(value: Float, decimals: Int = 1): String {
    val factor = 10.0.pow(decimals).toLong()
    val scaled = (value.toDouble() * factor).roundToLong()
    val sign = if (scaled < 0) "-" else ""
    val absScaled = abs(scaled)
    val intPart = absScaled / factor
    if (decimals <= 0) return "$sign$intPart"
    val fracPart = (absScaled % factor).toString().padStart(decimals, '0')
    return "$sign$intPart.$fracPart"
}
