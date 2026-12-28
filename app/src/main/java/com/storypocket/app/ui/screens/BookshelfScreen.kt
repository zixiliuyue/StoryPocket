package com.storypocket.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AgeGroup
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Book
import com.storypocket.app.data.Books
import com.storypocket.app.data.Theme
import java.time.LocalDate

/** 书架：年龄筛选、主题筛选、按书名搜索、“接着读”、“今日一本”。 */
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
    val lastBookId by store.lastBookId.collectAsState(initial = null)
    val lastPage by store.lastPage.collectAsState(initial = 0)
    val progress by store.progress.collectAsState(initial = emptyMap())
    val importedJson by store.importedJson.collectAsState(initial = "[]")
    val importedBooks = remember(importedJson) { Books.parseImported(importedJson) }

    val filtered = Books.search(query, importedBooks).filter { book ->
        (ageFilter == null || book.ageGroup == ageFilter) &&
            (themeFilter == null || book.theme == themeFilter)
    }
    val lastBook = lastBookId?.let { Books.byId(it, importedBooks) }
    // 今日一本：按日期固定，每天换一本，不用家长挑。
    val today = LocalDate.now()
    val dailyPick = Books.ALL_BOOKS[today.dayOfYear % Books.ALL_BOOKS.size]

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            "📖 故事口袋",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text("把故事装进口袋，随时随地都能读", fontSize = 14.sp)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("搜书名：中文 / English") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))

        // 今日一本
        Card(
            modifier = Modifier.fillMaxWidth().clickable { onOpenBook(dailyPick.id) },
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3D6))
        ) {
            Column(Modifier.padding(12.dp)) {
                Text("📅 今日一本 · ${today.monthValue}月${today.dayOfMonth}日", fontWeight = FontWeight.Bold)
                Text("${dailyPick.emoji} ${dailyPick.titleZh} · ${dailyPick.titleEn}")
                Text("${dailyPick.ageGroup.labelZh} · ${dailyPick.theme.labelZh} · ${dailyPick.pages.size} 页", fontSize = 12.sp, color = Color.Gray)
            }
        }
        Spacer(Modifier.height(8.dp))

        // 接着读
        if (lastBook != null) {
            Card(
                modifier = Modifier.fillMaxWidth().clickable { onOpenBook(lastBook.id) },
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE3EC))
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("▶ 接着读", fontWeight = FontWeight.Bold)
                    Text("${lastBook.titleZh} · 读到第 ${lastPage + 1} 页 / 共 ${lastBook.pages.size} 页")
                }
            }
            Spacer(Modifier.height(8.dp))
        }

        Text("年龄", fontWeight = FontWeight.Bold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = ageFilter == null,
                    onClick = { ageFilter = null },
                    label = { Text("全部") }
                )
            }
            items(AgeGroup.entries) { age ->
                FilterChip(
                    selected = ageFilter == age,
                    onClick = { ageFilter = age },
                    label = { Text(age.labelZh) }
                )
            }
        }
        Text("主题", fontWeight = FontWeight.Bold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = themeFilter == null,
                    onClick = { themeFilter = null },
                    label = { Text("全部") }
                )
            }
            items(Theme.entries) { theme ->
                FilterChip(
                    selected = themeFilter == theme,
                    onClick = { themeFilter = theme },
                    label = { Text(theme.labelZh) }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "共 ${filtered.size} 本绘本 · 全部离线" +
                if (importedBooks.isNotEmpty()) " · 其中「我的绘本」${importedBooks.size} 本" else "",
            fontSize = 13.sp
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filtered) { book -> BookCard(book, progress[book.id], onOpenBook) }
        }
    }
}

@Composable
private fun BookCard(
    book: Book,
    page: Int?,
    onOpenBook: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onOpenBook(book.id) }
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .background(Color(book.color)),
                contentAlignment = Alignment.Center
            ) {
                Text(book.emoji, fontSize = 48.sp)
            }
            Column(Modifier.padding(10.dp)) {
                Text(book.titleZh, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(book.titleEn, fontSize = 12.sp, color = Color.Gray)
                Text(
                    "${book.ageGroup.labelZh} · ${book.theme.labelZh} · ${book.pages.size} 页",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                if (page != null && page > 0) {
                    Text("读到第 ${page + 1} 页", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
