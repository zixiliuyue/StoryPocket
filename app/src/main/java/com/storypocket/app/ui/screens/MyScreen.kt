package com.storypocket.app.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Books
import com.storypocket.app.data.RecordingUtils
import kotlinx.coroutines.launch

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

/** 我的：收藏、最近读过、阅读统计、书签、星星贴纸、连续阅读天数、爸爸妈妈讲的故事录音。 */
@Composable
fun MyScreen(
    store: AppStore,
    onOpenBook: (String) -> Unit,
    onOpenBookAt: (String, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snapshot by store.snapshot.collectAsState(initial = null)
    val favorites = snapshot?.favorites ?: emptySet()
    val recentIds = snapshot?.recentIds ?: emptyList()
    val progress = snapshot?.progress ?: emptyMap()
    val todayMinutes = snapshot?.todayMinutes ?: 0
    val bookmarkSet = snapshot?.bookmarks ?: emptySet()
    val starSet = snapshot?.stars ?: emptySet()
    val streakDays = snapshot?.streakDays ?: 0
    val importedJson = snapshot?.importedJson ?: "[]"

    val importedBooks = remember(importedJson) { Books.parseImported(importedJson) }
    val favoriteBooks = remember(favorites, importedBooks) {
        favorites.mapNotNull { Books.byId(it, importedBooks) }
    }
    val recentBooks = remember(recentIds, importedBooks) {
        recentIds.mapNotNull { Books.byId(it, importedBooks) }
    }
    // 读完本数与星星集合保持同源，防止重新翻回第 1 页重读时读完计数回退
    val validStars = remember(starSet, importedBooks) {
        starSet.filter { Books.byId(it, importedBooks) != null }
    }
    val bookmarks = remember(bookmarkSet, importedBooks) {
        bookmarkSet.mapNotNull { entry ->
            val sep = entry.lastIndexOf(':')
            if (sep <= 0 || sep >= entry.length - 1) null
            else {
                val id = entry.substring(0, sep)
                val page = entry.substring(sep + 1).toIntOrNull() ?: return@mapNotNull null
                val book = Books.byId(id, importedBooks) ?: return@mapNotNull null
                if (page !in book.pages.indices) return@mapNotNull null
                book to page
            }
        }
    }
    val unlockedStickers = ALL_STICKERS.filter { it.needStars <= validStars.size }
    val lockedStickers = ALL_STICKERS.filter { it.needStars > validStars.size }

    // 儿童端可直接收听家长在家长中心录好的故事
    val recordings = remember { RecordingUtils.listRecordings(context) }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var playingName by remember { mutableStateOf<String?>(null) }
    var playError by remember { mutableStateOf<String?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            runCatching { player?.release() }
            player = null
        }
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
                    Text("收藏 ${favoriteBooks.size} 本 · 最近读过 ${recentBooks.size} 本 · 读完 ${validStars.size} 本")
                    Text("⭐ ${validStars.size} 颗星星 · 🔥 已连续阅读 $streakDays 天", fontWeight = FontWeight.Bold)
                    Text("全部内容已内置，离线可用", color = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("🏅 我的贴纸（${unlockedStickers.size}/${ALL_STICKERS.size}）", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (unlockedStickers.isEmpty()) {
                Text("读完一本就能得一颗星星，集星星解锁贴纸哦。")
            } else {
                Text(unlockedStickers.joinToString("  ") { "${it.emoji}${it.name}" }, fontSize = 15.sp)
            }
            if (lockedStickers.isNotEmpty()) {
                Text(
                    lockedStickers.joinToString("  ") { "🔒${it.name}（${it.needStars}⭐）" },
                    fontSize = 13.sp
                )
            }
            if (recordings.isNotEmpty()) {
                Spacer(Modifier.height(16.dp))
                Text("🎙️ 爸爸妈妈讲的故事", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                if (playError != null) {
                    Text(playError.orEmpty(), fontSize = 13.sp, color = MaterialTheme.colorScheme.error)
                }
                Spacer(Modifier.height(6.dp))
            }
        }
        items(recordings, key = { it.file.absolutePath }) { item ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(item.displayTitle, fontWeight = FontWeight.Bold)
                        if (item.timeLabel.isNotEmpty()) {
                            Text(item.timeLabel, fontSize = 12.sp)
                        }
                    }
                    if (playingName == item.file.name) {
                        Button(onClick = {
                            runCatching { player?.stop() }
                            runCatching { player?.release() }
                            player = null
                            playingName = null
                        }) { Text("停止") }
                    } else {
                        Button(onClick = {
                            playError = null
                            runCatching { player?.release() }
                            player = null
                            playingName = item.file.name
                            RecordingUtils.playAsync(
                                file = item.file,
                                onStart = { mp -> player = mp },
                                onFinished = {
                                    playingName = null
                                    player = null
                                },
                                onError = { msg ->
                                    playingName = null
                                    player = null
                                    playError = msg
                                }
                            )
                        }) { Text("听故事") }
                    }
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text("🔖 我的书签", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            if (bookmarks.isEmpty()) {
                Text("在阅读器里长按图片，就能把那一页加进书签。")
            }
            Spacer(Modifier.height(8.dp))
        }
        items(bookmarks, key = { "${it.first.id}:${it.second}" }) { (book, page) ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenBookAt(book.id, page) }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("${book.emoji} ${book.titleZh}", fontWeight = FontWeight.Bold)
                        Text("第 ${page + 1} 页 · 点一下直接跳过去", fontSize = 13.sp)
                    }
                    OutlinedButton(onClick = {
                        scope.launch { store.toggleBookmark(book.id, page) }
                    }) { Text("移除") }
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
        items(favoriteBooks, key = { "fav:${it.id}" }) { book ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    .clickable { onOpenBook(book.id) }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("${book.emoji} ${book.titleZh}", fontWeight = FontWeight.Bold)
                        Text(book.titleEn, fontSize = 13.sp)
                    }
                    OutlinedButton(onClick = {
                        scope.launch { store.toggleFavorite(book.id) }
                    }) { Text("取消收藏") }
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
        items(recentBooks, key = { "rec:${it.id}" }) { book ->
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
