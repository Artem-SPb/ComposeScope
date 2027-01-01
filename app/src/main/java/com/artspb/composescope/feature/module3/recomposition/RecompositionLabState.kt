package com.artspb.composescope.feature.module3.recomposition

import androidx.compose.runtime.Immutable

enum class RecompositionScenario {
    SCOPE,
    LAZY_KEY,
    DERIVED_STATE
}

@Immutable
data class RecompositionLabState(
    val scenario: RecompositionScenario = RecompositionScenario.SCOPE,
    val optimized: Boolean = false
)

object RecompositionLabCodeGen {

    fun generate(state: RecompositionLabState): String = when (state.scenario) {
        RecompositionScenario.SCOPE -> if (state.optimized) {
            """
            // ✅ Каждый счётчик изолирован в своей @Composable функции
            Row {
                CounterScopeA(countProvider = { countA })
                CounterScopeB(countProvider = { countB })
            }
            """.trimIndent()
        } else {
            """
            // ❌ Оба значения читаются в общем родителе → клик по A перерисовывает и B!
            Row {
                val a = countA
                val b = countB
                CounterCard("A", a)
                CounterCard("B", b)
            }
            """.trimIndent()
        }

        RecompositionScenario.LAZY_KEY -> if (state.optimized) {
            """
            // ✅ Стабильный key позволяет Compose переиспользовать существующие строки
            LazyColumn {
                items(items = rows, key = { it.id }) { row ->
                    RowItem(row)
                }
            }
            """.trimIndent()
        } else {
            """
            // ❌ Без key Compose привязывает строки к индексам: вставка в начало перерисует ВСЕ!
            LazyColumn {
                items(items = rows) { row ->
                    RowItem(row)
                }
            }
            """.trimIndent()
        }

        RecompositionScenario.DERIVED_STATE -> if (state.optimized) {
            """
            // ✅ derivedStateOf уведомляет UI только при пересечении порога (> 2)
            val showTopButton by remember {
                derivedStateOf { listState.firstVisibleItemIndex > 2 }
            }
            if (showTopButton) ScrollToTopButton()
            """.trimIndent()
        } else {
            """
            // ❌ Чтение firstVisibleItemIndex напрямую вызывает рекомпозицию на каждый шаг скролла!
            val showTopButton = listState.firstVisibleItemIndex > 2
            if (showTopButton) ScrollToTopButton()
            """.trimIndent()
        }
    }
}
