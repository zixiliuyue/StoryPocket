package com.storypocket.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Books

/** 我的：收藏、最近读过、阅读统计。 */
@Composable
fun MyScreen(
    store: AppStore,
    onOpenBook: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val favorites by store.favorites.collectAsState(initial = emptySet())
    val recentIds by store.recentIds.collectAsState(initial = emptyList())
    val progress by store.progress.collectAsState(initial = emptyMap())
    val todayMinutes by store.todayMinutes.collectAsState(initial = 0)

    val favoriteBooks = favorites.mapNotNull { Books.byId(it) }
    val recentBooks = recentIds.mapNotNull { Books.byId(it) }
    val finished = progress.count { (id, page) ->
        val book = Books.byId(id)
        book != null && page >= book.pages.size - 1
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp)
    ) {
        item {
            Text("⭐ 我的", fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("今天读了 $todayMinutes 分钟", fontWeight = FontWeight.Bold)
                    Text("收藏 ${favoriteBooks.size} 本 · 最近读过 ${recentBooks.size} 本 · 读完 $finished 本")
                    Text("全部内容已内置，离线可用", color = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("⭐ 我的收藏", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (favoriteBooks.isEmpty()) {
                Text("还没有收藏，点开一本书，点右上角的小星星就能收藏。")
            }
            Spacer(Modifier.height(8.dp))
        }
        items(favoriteBooks) { book ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenBook(book.id) }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("${book.emoji} ${book.titleZh}", fontWeight = FontWeight.Bold)
                    Text(book.titleEn, fontSize = 13.sp)
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text("🕒 最近读过", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (recentBooks.isEmpty()) {
                Text("还没有读过书，去书架挑一本吧！")
            }
            Spacer(Modifier.height(8.dp))
        }
        items(recentBooks) { book ->
            val page = progress[book.id] ?: 0
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenBook(book.id) }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("${book.emoji} ${book.titleZh}", fontWeight = FontWeight.Bold)
                    Text("读到第 ${page + 1} 页 / 共 ${book.pages.size} 页", fontSize = 13.sp)
                }
            }
        }
    }
}
