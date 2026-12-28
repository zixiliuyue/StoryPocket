package com.storypocket.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Books
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.tts.StoryTts
import kotlinx.coroutines.launch

/**
 * 阅读器：大图 + 大字、滑动 / 按钮翻页、字号、夜间模式、
 * 中文 / English 双语切换、朗读。翻页或退出时自动停止朗读。
 */
@Composable
fun ReaderScreen(
    bookId: String,
    store: AppStore,
    tts: StoryTts,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val book = Books.byId(bookId) ?: run {
        Column(modifier.fillMaxSize().padding(16.dp)) {
            Text("找不到这本书")
            Button(onClick = onBack) { Text("返回书架") }
        }
        return
    }
    val scope = rememberCoroutineScope()
    val progress by store.progress.collectAsState(initial = emptyMap())
    val startPage = (progress[bookId] ?: 0).coerceIn(0, book.pages.size - 1)
    val pagerState = rememberPagerState(
        initialPage = startPage,
        pageCount = { book.pages.size }
    )
    val fontScale by store.fontScale.collectAsState(initial = 1.0f)
    val nightMode by store.nightMode.collectAsState(initial = false)
    val bedtimeMode by store.bedtimeMode.collectAsState(initial = false)
    val languageCode by store.readLanguage.collectAsState(initial = ReadLanguage.CHINESE.code)
    val voiceId by store.voiceId.collectAsState(initial = VoicePreset.DEFAULT.id)
    val isEnglish = languageCode == ReadLanguage.ENGLISH.code
    val voice = VoicePreset.fromId(voiceId)
    var isSpeaking by remember { mutableStateOf(false) }
    val dark = nightMode || bedtimeMode

    // 翻页：停掉朗读、保存进度。
    LaunchedEffect(pagerState.currentPage) {
        tts.stop()
        isSpeaking = false
        store.saveProgress(bookId, pagerState.currentPage)
    }
    // 退出阅读器：停掉朗读。
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            isSpeaking = false
        }
    }
    tts.setOnDoneListener { isSpeaking = false }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(if (dark) Color(0xFF2B2530) else Color(0xFFFFF9F0))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = { tts.stop(); onBack() }) { Text("‹ 返回") }
            Text(
                book.title(isEnglish),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = if (dark) Color.White else Color.Black
            )
            IconButton(onClick = {
                scope.launch { store.toggleFavorite(bookId) }
            }) { Text("⭐") }
        }
        Spacer(Modifier.height(8.dp))

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) { pageIndex ->
            val page = book.pages[pageIndex]
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .background(Color(book.color)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(page.emoji, fontSize = 96.sp)
                }
                Spacer(Modifier.height(20.dp))
                Text(
                    text = if (isEnglish) page.textEn else page.textZh,
                    fontSize = (22 * fontScale).sp,
                    lineHeight = (32 * fontScale).sp,
                    color = if (dark) Color.White else Color(0xFF3A2E2E)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = if (isEnglish) page.textZh else page.textEn,
                    fontSize = (15 * fontScale).sp,
                    color = Color.Gray
                )
            }
        }

        Text(
            "第 ${pagerState.currentPage + 1} / ${book.pages.size} 页",
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(8.dp))

        // 朗读 + 语言切换
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    if (isSpeaking) {
                        tts.stop()
                        isSpeaking = false
                    } else {
                        val page = book.pages[pagerState.currentPage]
                        val lang = if (isEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                        val text = if (isEnglish) page.textEn else page.textZh
                        tts.speak(text, lang, voice)
                        isSpeaking = true
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (isSpeaking) "⏸ 停一停" else "▶ 听故事 · ${voice.labelZh}")
            }
            OutlinedButton(onClick = {
                scope.launch {
                    store.setReadLanguage(
                        if (isEnglish) ReadLanguage.CHINESE.code else ReadLanguage.ENGLISH.code
                    )
                    tts.stop()
                    isSpeaking = false
                }
            }) {
                Text(if (isEnglish) "中文" else "English")
            }
        }
        Spacer(Modifier.height(8.dp))

        // 字号 / 夜间 / 翻页
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = { scope.launch { store.setFontScale(fontScale - 0.1f) } }) {
                Text("A-")
            }
            OutlinedButton(onClick = { scope.launch { store.setFontScale(fontScale + 0.1f) } }) {
                Text("A+")
            }
            OutlinedButton(onClick = {
                scope.launch { store.setNightMode(!nightMode) }
            }) {
                Text(if (dark) "☀ 白天" else "🌙 夜间")
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(
                enabled = pagerState.currentPage > 0,
                onClick = {
                    scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                }
            ) { Text("‹ 上一页") }
            OutlinedButton(
                enabled = pagerState.currentPage < book.pages.size - 1,
                onClick = {
                    scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                }
            ) { Text("下一页 ›") }
        }
        Text(
            "提示：左右滑动也可以翻页",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
