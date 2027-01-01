package com.artspb.composescope.feature.module6.cheatsheet

import androidx.compose.runtime.Immutable

enum class CheatCategory { ALL, LAYOUT, WIDGETS, LISTS, STYLING }

@Immutable
data class XmlCheatItem(
    val id: String,
    val category: CheatCategory,
    val xmlName: String,
    val composeName: String,
    val summaryRu: String,
    val summaryEn: String,
    val xmlSnippet: String,
    val composeSnippet: String,
    val keywords: List<String>
) {
    fun matches(query: String, categoryFilter: CheatCategory): Boolean {
        if (categoryFilter != CheatCategory.ALL && category != categoryFilter) return false
        if (query.isBlank()) return true
        val q = query.trim().lowercase()
        return xmlName.lowercase().contains(q) ||
            composeName.lowercase().contains(q) ||
            summaryRu.lowercase().contains(q) ||
            summaryEn.lowercase().contains(q) ||
            keywords.any { it.lowercase().contains(q) }
    }
}

object XmlCheatsheetRepository {

    val items: List<XmlCheatItem> = listOf(
        XmlCheatItem(
            id = "linear_layout",
            category = CheatCategory.LAYOUT,
            xmlName = "LinearLayout",
            composeName = "Column / Row",
            summaryRu = "Вертикальный или горизонтальный стек с Arrangement и Alignment.",
            summaryEn = "Vertical or horizontal stack using Arrangement and Alignment.",
            xmlSnippet = "<LinearLayout android:orientation=\"vertical\" ... />",
            composeSnippet = """
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("First")
                    Text("Second")
                }
            """.trimIndent(),
            keywords = listOf("linear", "column", "row", "orientation", "стек")
        ),
        XmlCheatItem(
            id = "frame_layout",
            category = CheatCategory.LAYOUT,
            xmlName = "FrameLayout",
            composeName = "Box",
            summaryRu = "Наложение элементов слоями друг на друга с contentAlignment и align().",
            summaryEn = "Layered stacking with contentAlignment and Modifier.align().",
            xmlSnippet = "<FrameLayout> ... android:layout_gravity=\"top|end\" </FrameLayout>",
            composeSnippet = """
                Box(contentAlignment = Alignment.Center) {
                    Avatar()
                    Badge(Modifier.align(Alignment.TopEnd))
                }
            """.trimIndent(),
            keywords = listOf("frame", "box", "gravity", "overlay", "слои")
        ),
        XmlCheatItem(
            id = "margin_padding",
            category = CheatCategory.LAYOUT,
            xmlName = "margin vs padding",
            composeName = "Modifier.padding() order",
            summaryRu = "В Compose нет margin: padding ДО background — внешний, ПОСЛЕ — внутренний.",
            summaryEn = "No separate margin: padding BEFORE background is outer, AFTER is inner.",
            xmlSnippet = "android:layout_margin=\"12dp\"\nandroid:padding=\"16dp\"",
            composeSnippet = """
                Box(
                    modifier = Modifier
                        .padding(12.dp)        // как margin
                        .background(Color.Blue)
                        .padding(16.dp)        // как padding
                )
            """.trimIndent(),
            keywords = listOf("margin", "padding", "spacing", "отступ")
        ),
        XmlCheatItem(
            id = "visibility_gone",
            category = CheatCategory.LAYOUT,
            xmlName = "visibility=\"gone\"",
            composeName = "if (visible) { ... }",
            summaryRu = "Просто не вызывай Composable в дереве (или используй AnimatedVisibility).",
            summaryEn = "Simply omit the Composable from the tree (or wrap in AnimatedVisibility).",
            xmlSnippet = "view.visibility = if (show) View.VISIBLE else View.GONE",
            composeSnippet = """
                if (isVisible) {
                    BannerCard()
                }
            """.trimIndent(),
            keywords = listOf("gone", "invisible", "visibility", "hide", "скрыть")
        ),
        XmlCheatItem(
            id = "weight",
            category = CheatCategory.LAYOUT,
            xmlName = "android:layout_weight",
            composeName = "Modifier.weight(1f)",
            summaryRu = "Делит оставшееся пространство внутри RowScope и ColumnScope.",
            summaryEn = "Distributes remaining space inside RowScope and ColumnScope.",
            xmlSnippet = "android:layout_width=\"0dp\"\nandroid:layout_weight=\"1\"",
            composeSnippet = """
                Row(Modifier.fillMaxWidth()) {
                    Box(Modifier.weight(1f))
                    Box(Modifier.weight(2f))
                }
            """.trimIndent(),
            keywords = listOf("weight", "0dp", "proportion", "вес")
        ),
        XmlCheatItem(
            id = "recycler_view",
            category = CheatCategory.LISTS,
            xmlName = "RecyclerView + Adapter",
            composeName = "LazyColumn / LazyRow",
            summaryRu = "Больше не нужны Adapter, ViewHolder и DiffUtil — достаточно items(key = ...).",
            summaryEn = "No Adapter, ViewHolder, or DiffUtil boilerplate — just items(key = ...).",
            xmlSnippet = "recyclerView.adapter = MyAdapter()\nrecyclerView.layoutManager = LinearLayoutManager(ctx)",
            composeSnippet = """
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(users, key = { it.id }) { user ->
                        UserRow(user)
                    }
                }
            """.trimIndent(),
            keywords = listOf("recycler", "adapter", "viewholder", "lazy", "список")
        ),
        XmlCheatItem(
            id = "scroll_view",
            category = CheatCategory.LISTS,
            xmlName = "ScrollView",
            composeName = "Modifier.verticalScroll()",
            summaryRu = "Для небольшого фиксированного контента добавь verticalScroll(rememberScrollState()).",
            summaryEn = "For small fixed layouts, attach Modifier.verticalScroll(rememberScrollState()).",
            xmlSnippet = "<ScrollView><LinearLayout ... /></ScrollView>",
            composeSnippet = """
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState())
                ) {
                    FormFields()
                }
            """.trimIndent(),
            keywords = listOf("scroll", "nestedScrollView", "прокрутка")
        ),
        XmlCheatItem(
            id = "text_view",
            category = CheatCategory.WIDGETS,
            xmlName = "TextView",
            composeName = "Text(...)",
            summaryRu = "Типографика из MaterialTheme.typography + TextOverflow.Ellipsis и AnnotatedString.",
            summaryEn = "MaterialTheme.typography styles, TextOverflow.Ellipsis, and AnnotatedString.",
            xmlSnippet = "<TextView android:maxLines=\"2\" android:ellipsize=\"end\" />",
            composeSnippet = """
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            """.trimIndent(),
            keywords = listOf("textview", "ellipsize", "sp", "текст")
        ),
        XmlCheatItem(
            id = "edit_text",
            category = CheatCategory.WIDGETS,
            xmlName = "EditText / TextInputLayout",
            composeName = "OutlinedTextField",
            summaryRu = "Управляемое состояние через value + onValueChange, встроенный label и isError.",
            summaryEn = "State-hoisted via value + onValueChange with built-in label and isError.",
            xmlSnippet = "<TextInputLayout><TextInputEditText ... /></TextInputLayout>",
            composeSnippet = """
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Email") },
                    singleLine = true
                )
            """.trimIndent(),
            keywords = listOf("edittext", "input", "textfield", "ввод")
        ),
        XmlCheatItem(
            id = "image_view",
            category = CheatCategory.WIDGETS,
            xmlName = "ImageView (scaleType)",
            composeName = "Image (ContentScale)",
            summaryRu = "centerCrop → ContentScale.Crop, fitCenter → ContentScale.Fit.",
            summaryEn = "centerCrop maps to ContentScale.Crop; fitCenter maps to ContentScale.Fit.",
            xmlSnippet = "<ImageView android:scaleType=\"centerCrop\" />",
            composeSnippet = """
                Image(
                    painter = painterResource(R.drawable.photo),
                    contentDescription = "Cover",
                    contentScale = ContentScale.Crop
                )
            """.trimIndent(),
            keywords = listOf("imageview", "scaleType", "centerCrop", "картинка")
        ),
        XmlCheatItem(
            id = "shape_drawable",
            category = CheatCategory.STYLING,
            xmlName = "shape.xml (ShapeDrawable)",
            composeName = "clip + background + border",
            summaryRu = "Не нужны отдельные XML-файлы в res/drawable — формы задаются в одну строку.",
            summaryEn = "No separate res/drawable XML files — chain clip, background, and border directly.",
            xmlSnippet = "<shape><corners android:radius=\"16dp\"/><stroke android:width=\"1dp\"/></shape>",
            composeSnippet = """
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
                )
            """.trimIndent(),
            keywords = listOf("shape", "drawable", "corners", "stroke", "рамка")
        ),
        XmlCheatItem(
            id = "selector_ripple",
            category = CheatCategory.STYLING,
            xmlName = "selectableItemBackground",
            composeName = "Modifier.clickable { }",
            summaryRu = "Автоматически добавляет Material ripple; ставь ПОСЛЕ clip(), чтобы ripple был скруглён.",
            summaryEn = "Adds Material ripple automatically; place AFTER clip() to keep rounded ripple bounds.",
            xmlSnippet = "android:foreground=\"?attr/selectableItemBackground\"",
            composeSnippet = """
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSelect() }
                ) { /* content */ }
            """.trimIndent(),
            keywords = listOf("ripple", "selector", "clickable", "click", "клик")
        )
    )
}
