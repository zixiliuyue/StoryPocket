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

/** 贴纸：读完的书越多，解锁的贴纸越多。 */
private data class Sticker(val emoji: String, val name: String, val needStars: Int)

private val ALL_STICKERS = listOf(
    Sticker("🌟", "新手读者", 1),
    Sticker("📚", "小书虫", 3),
    Sticker("🦉", "夜猫子", 5),
    Sticker("🚀", "太空探险家", 8),
    Sticker("🐙", "音乐家", 12),
    Sticker("🌈", "彩虹收藏家", 20)
)

/** 我的：收藏、最近读过、阅读统计、书签、星星贴纸、连续阅读天数。 */
@Composable
fun MyScreen(
    store: AppStore,
    onOpenBook: (String) -> Unit,
    onOpenBookAt: (String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val favorites by store.favorites.collectAsState(initial = emptySet())
    val recentIds by store.recentIds.collectAsState(initial = emptyList())
    val progress by store.progress.collectAsState(initial = emptyMap())
    val todayMinutes by store.todayMinutes.collectAsState(initial = 0)
    val bookmarkSet by store.bookmarks.collectAsState(initial = emptySet())
    val starSet by store.stars.collectAsState(initial = emptySet())
    val streakDays by store.streakDays.collectAsState(initial = 0)
    val importedJson by store.importedJson.collectAsState(initial = "[]")
    val importedBooks = Books.parseImported(importedJson)

    val favoriteBooks = favorites.mapNotNull { Books.byId(it, importedBooks) }
    val recentBooks = recentIds.mapNotNull { Books.byId(it, importedBooks) }
    val finished = progress.count { (id, page) ->
        val book = Books.byId(id, importedBooks)
        book != null && page >= book.pages.size - 1
    }
    val bookmarks = bookmarkSet.mapNotNull { entry ->
        val parts = entry.split(":")
        if (parts.size != 2) null
        else {
            val page = parts[1].toIntOrNull() ?: return@mapNotNull null
            val book = Books.byId(parts[0], importedBooks) ?: return@mapNotNull null
            book to page
        }
    }
    val unlockedStickers = ALL_STICKERS.filter { it.needStars <= starSet.size }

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
                    Text("⭐ ${starSet.size} 颗星星 · 🔥 已连续阅读 $streakDays 天", fontWeight = FontWeight.Bold)
                    Text("全部内容已内置，离线可用", color = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("🏅 我的贴纸（${unlockedStickers.size}/${ALL_STICKERS.size}）", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (unlockedStickers.isEmpty()) {
                Text("读完一本就能得一颗星星，集星星解锁贴纸哦。")
            } else {
                Text(unlockedStickers.joinToString("  ") { "${it.emoji}${it.name}" }, fontSize = 15.sp)
                Text(
                    ALL_STICKERS.filter { it.needStars > starSet.size }
                        .joinToString("  ") { "🔒${it.name}（${it.needStars}⭐）" },
                    fontSize = 13.sp
                )
            }
            Spacer(Modifier.height(16.dp))
            Text("🔖 我的书签", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (bookmarks.isEmpty()) {
                Text("在阅读器里长按图片，就能把那一页加进书签。")
            }
            Spacer(Modifier.height(8.dp))
        }
        items(bookmarks) { (book, page) ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenBookAt(book.id, page) }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("${book.emoji} ${book.titleZh}", fontWeight = FontWeight.Bold)
                    Text("第 ${page + 1} 页 · 点一下直接跳过去", fontSize = 13.sp)
                }
            }
        }
        item {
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
