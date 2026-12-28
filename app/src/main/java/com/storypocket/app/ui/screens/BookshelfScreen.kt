package com.storypocket.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AgeGroup
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Book
import com.storypocket.app.data.Books
import com.storypocket.app.data.Theme
import java.time.LocalDate

/** 绘本风文字基准色（浅色模式下使用暖棕字）。 */
private val InkBrown = Color(0xFF5C3D2E)
private val SoftBrown = Color(0xFF8A6D5B)

/** 把颜色按比例压暗，用来做封面渐变的下半部分。 */
private fun shade(color: Color, factor: Float): Color =
    Color(color.red * factor, color.green * factor, color.blue * factor, color.alpha)

/** 书架：年龄筛选、主题筛选、按书名搜索、“接着读”、“今日一本”、“我的绘本”筛选。 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookshelfScreen(
    store: AppStore,
    onOpenBook: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var ageFilter by remember { mutableStateOf<AgeGroup?>(null) }
    var themeFilter by remember { mutableStateOf<Theme?>(null) }
    var onlyMyBooks by remember { mutableStateOf(false) }

    val snapshot by store.snapshot.collectAsState(initial = null)
    val importedJson = snapshot?.importedJson ?: "[]"
    val importedBooks = remember(importedJson) { Books.parseImported(importedJson) }
    val progress = snapshot?.progress ?: emptyMap()
    val lastBookId = snapshot?.lastBookId
    val lastPage = snapshot?.lastPage ?: 0
    val darkTheme = snapshot?.let { it.nightMode || it.bedtimeMode } == true

    // 若用户删除了全部导入绘本，自动关闭“仅看我的绘本”过滤避免停在空界面
    LaunchedEffect(importedBooks.size) {
        if (importedBooks.isEmpty() && onlyMyBooks) {
            onlyMyBooks = false
        }
    }

    val sourceBooks = remember(query, importedBooks, onlyMyBooks) {
        if (onlyMyBooks) {
            val q = query.trim()
            if (q.isEmpty()) importedBooks
            else importedBooks.filter {
                it.titleZh.contains(q, ignoreCase = true) ||
                    it.titleEn.contains(q, ignoreCase = true)
            }
        } else {
            Books.search(query, importedBooks)
        }
    }
    val filtered = remember(sourceBooks, ageFilter, themeFilter) {
        sourceBooks.filter { book ->
            (ageFilter == null || book.ageGroup == ageFilter) &&
                (themeFilter == null || themeFilter in book.themes)
        }
    }
    val lastBook = lastBookId?.let { Books.byId(it, importedBooks) }
    // 今日一本：使用 toEpochDay() 避免跨年 dayOfYear 跳变重复
    val today = LocalDate.now()
    val dailyPick = Books.ALL_BOOKS[(today.toEpochDay() % Books.ALL_BOOKS.size).toInt()]

    val colorScheme = MaterialTheme.colorScheme
    val shelfBackground = Brush.verticalGradient(
        listOf(
            colorScheme.background,
            colorScheme.primary.copy(alpha = 0.10f),
            colorScheme.background
        )
    )
    val bannerInk = if (darkTheme) colorScheme.onSurface else InkBrown
    val bannerSubInk = if (darkTheme) colorScheme.onSurfaceVariant else SoftBrown

    Box(modifier = modifier.fillMaxSize().background(shelfBackground)) {
        // 将标题、推荐横幅、筛选区放入 LazyVerticalGrid 全宽项中统一滚动，防止小屏手机压缩网格空间
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    Text(
                        "📖 故事口袋",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = colorScheme.onBackground
                    )
                    Text(
                        "把故事装进口袋，随时随地都能读",
                        fontSize = 14.sp,
                        color = colorScheme.onBackground.copy(alpha = 0.65f)
                    )
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = query,
                        onValueChange = { query = it },
                        label = { Text("搜书名：中文 / English") },
                        leadingIcon = { Text("🔍", fontSize = 18.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(24.dp),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = colorScheme.surface,
                            unfocusedContainerColor = colorScheme.surface,
                            focusedIndicatorColor = colorScheme.primary,
                            unfocusedIndicatorColor = colorScheme.outline.copy(alpha = 0.5f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // ---- 今日一本：根据昼夜主题调整渐变底色，保持夜间温和不刺眼 ----
            item(span = { GridItemSpan(maxLineSpan) }) {
                val dailyGradient = if (darkTheme) {
                    listOf(Color(0xFF473A2B), Color(0xFF594432))
                } else {
                    listOf(Color(0xFFFFE9B8), Color(0xFFFFC98A))
                }
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onOpenBook(dailyPick.id) },
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.horizontalGradient(dailyGradient))
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .background(
                                                colorScheme.surface.copy(alpha = 0.85f),
                                                RoundedCornerShape(10.dp)
                                            )
                                            .padding(horizontal = 8.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            "📅 今日一本",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = bannerInk
                                        )
                                    }
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        "${today.monthValue}月${today.dayOfMonth}日",
                                        fontSize = 12.sp,
                                        color = bannerSubInk
                                    )
                                }
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    dailyPick.titleZh,
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = bannerInk,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(dailyPick.titleEn, fontSize = 12.sp, color = bannerSubInk)
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    "${dailyPick.ageGroup.labelZh} · ${dailyPick.themes.joinToString("/") { it.labelZh }} · ${dailyPick.pages.size} 页",
                                    fontSize = 12.sp,
                                    color = bannerSubInk
                                )
                            }
                            Spacer(Modifier.width(12.dp))
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .background(colorScheme.surface.copy(alpha = 0.85f), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(dailyPick.emoji, fontSize = 36.sp)
                            }
                        }
                    }
                }
            }

            // ---- 接着读 ----
            if (lastBook != null) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    val readFraction =
                        ((lastPage + 1).toFloat() / lastBook.pages.size.toFloat()).coerceIn(0f, 1f)
                    val continueGradient = if (darkTheme) {
                        listOf(Color(0xFF47313D), Color(0xFF5A3949))
                    } else {
                        listOf(Color(0xFFFFE3EC), Color(0xFFFFC9DA))
                    }
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onOpenBook(lastBook.id) },
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Brush.horizontalGradient(continueGradient))
                                .padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Box(
                                            modifier = Modifier
                                                .background(
                                                    colorScheme.surface.copy(alpha = 0.85f),
                                                    RoundedCornerShape(10.dp)
                                                )
                                                .padding(horizontal = 8.dp, vertical = 3.dp)
                                        ) {
                                            Text(
                                                "▶ 接着读",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = bannerInk
                                            )
                                        }
                                        Spacer(Modifier.width(8.dp))
                                        Text(
                                            "读到第 ${lastPage + 1} 页 / 共 ${lastBook.pages.size} 页",
                                            fontSize = 12.sp,
                                            color = bannerSubInk
                                        )
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        lastBook.titleZh,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = bannerInk,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    LinearProgressIndicator(
                                        progress = { readFraction },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(8.dp)
                                            .clip(RoundedCornerShape(50)),
                                        color = colorScheme.primary,
                                        trackColor = colorScheme.surface.copy(alpha = 0.7f)
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Box(
                                    modifier = Modifier
                                        .size(72.dp)
                                        .background(colorScheme.surface.copy(alpha = 0.85f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(lastBook.emoji, fontSize = 36.sp)
                                }
                            }
                        }
                    }
                }
            }

            // ---- 筛选区（使用主题 surface 配色，彻底修复夜间模式下白字白底不可读） ----
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    FilterSectionLabel("年龄")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = ageFilter == null && !onlyMyBooks,
                                onClick = { ageFilter = null; onlyMyBooks = false },
                                label = { Text("全部") },
                                shape = RoundedCornerShape(20.dp),
                                colors = bookshelfChipColors()
                            )
                        }
                        if (importedBooks.isNotEmpty()) {
                            item {
                                FilterChip(
                                    selected = onlyMyBooks,
                                    onClick = { onlyMyBooks = !onlyMyBooks },
                                    label = { Text("我的绘本(${importedBooks.size})") },
                                    shape = RoundedCornerShape(20.dp),
                                    colors = bookshelfChipColors()
                                )
                            }
                        }
                        items(AgeGroup.entries) { age ->
                            FilterChip(
                                selected = ageFilter == age,
                                onClick = { ageFilter = if (ageFilter == age) null else age },
                                label = { Text(age.labelZh) },
                                shape = RoundedCornerShape(20.dp),
                                colors = bookshelfChipColors()
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    FilterSectionLabel("主题")
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = themeFilter == null,
                                onClick = { themeFilter = null },
                                label = { Text("全部") },
                                shape = RoundedCornerShape(20.dp),
                                colors = bookshelfChipColors()
                            )
                        }
                        items(Theme.entries) { theme ->
                            FilterChip(
                                selected = themeFilter == theme,
                                onClick = { themeFilter = if (themeFilter == theme) null else theme },
                                label = { Text(theme.labelZh) },
                                shape = RoundedCornerShape(20.dp),
                                colors = bookshelfChipColors()
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "共 ${filtered.size} 本绘本 · 全部离线" +
                            if (importedBooks.isNotEmpty()) " · 其中「我的绘本」${importedBooks.size} 本" else "",
                        fontSize = 13.sp,
                        color = colorScheme.onBackground.copy(alpha = 0.65f)
                    )
                }
            }

            if (filtered.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("📚", fontSize = 48.sp)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "没有找到这本书",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = colorScheme.onBackground
                            )
                            Text(
                                "换个关键词，或者试试别的筛选吧",
                                fontSize = 13.sp,
                                color = colorScheme.onBackground.copy(alpha = 0.65f)
                            )
                        }
                    }
                }
            } else {
                items(filtered, key = { it.id }) { book ->
                    BookCard(book, progress[book.id], darkTheme, onOpenBook)
                }
            }
        }
    }
}

/** 筛选区小标题：彩色圆点 + 加粗文字。 */
@Composable
private fun FilterSectionLabel(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(MaterialTheme.colorScheme.primary, CircleShape)
        )
        Spacer(Modifier.width(6.dp))
        Text(text, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
    Spacer(Modifier.height(6.dp))
}

/** 筛选 chips 配色：跟随当前 MaterialTheme surface / onSurface，保证夜间模式对比度清晰。 */
@Composable
private fun bookshelfChipColors() = FilterChipDefaults.filterChipColors(
    selectedContainerColor = MaterialTheme.colorScheme.primary,
    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
    containerColor = MaterialTheme.colorScheme.surface,
    labelColor = MaterialTheme.colorScheme.onSurface
)

/** 书卡：封面做成“书本”质感——彩色渐变封面 + 书脊暗条 + 年龄徽章 + 白色圆底 emoji。 */
@Composable
private fun BookCard(
    book: Book,
    page: Int?,
    darkTheme: Boolean,
    onOpenBook: (String) -> Unit
) {
    val cover = Color(book.color)
    val colorScheme = MaterialTheme.colorScheme
    val titleColor = if (darkTheme) colorScheme.onSurface else InkBrown
    val subColor = if (darkTheme) colorScheme.onSurfaceVariant else SoftBrown

    Card(
        modifier = Modifier.fillMaxWidth().clickable { onOpenBook(book.id) },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = colorScheme.surface)
    ) {
        Column {
            // ---- 封面 ----
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(136.dp)
                    .background(Brush.verticalGradient(listOf(cover, shade(cover, 0.82f))))
            ) {
                // 书脊：左侧一条淡淡的暗色竖条
                Box(
                    modifier = Modifier
                        .width(10.dp)
                        .fillMaxHeight()
                        .background(Color.Black.copy(alpha = 0.08f))
                )
                // 书脊上的细亮线：必须先 padding 再定宽与上色，才能落在 10dp 书脊右侧边缘
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(start = 10.dp)
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(Color.White.copy(alpha = 0.45f))
                )
                // 年龄徽章
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(Color.White.copy(alpha = 0.9f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        book.ageGroup.labelZh,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkBrown
                    )
                }
                // 封面 emoji：白色圆底托住
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(72.dp)
                        .background(Color.White.copy(alpha = 0.55f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(book.emoji, fontSize = 38.sp)
                }
                // 页数徽章
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .background(Color.Black.copy(alpha = 0.35f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        "${book.pages.size} 页",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
            // ---- 书名区 ----
            Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                Text(
                    book.titleZh,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = titleColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    book.titleEn,
                    fontSize = 12.sp,
                    color = subColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    book.themes.joinToString(" · ") { it.labelZh },
                    fontSize = 12.sp,
                    color = subColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (page != null && page > 0) {
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = {
                            ((page + 1).toFloat() / book.pages.size.toFloat()).coerceIn(0f, 1f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = colorScheme.primary,
                        trackColor = colorScheme.primary.copy(alpha = 0.15f)
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "读到第 ${page + 1} 页",
                        fontSize = 12.sp,
                        color = colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
