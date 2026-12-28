package com.storypocket.app.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import android.graphics.BitmapFactory
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Books
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.data.hotspotsFor
import com.storypocket.app.tts.StoryTts
import com.storypocket.app.tts.TtsError
import java.time.LocalDate
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 阅读器：大图 + 大字、滑动 / 按钮翻页、字号、夜间模式、
 * 中文 / English 双语切换、朗读、自动翻页、长按书签、点读热点、
 * 每日限时提醒、读完奖励一颗星。翻页或退出时自动停止朗读。
 */
@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ReaderScreen(
    bookId: String,
    store: AppStore,
    tts: StoryTts,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    /** >=0 时直接打开指定页（书签跳转用）；-1 时按保存的进度打开。 */
    startPage: Int = -1
) {
    val importedJson by store.importedJson.collectAsState(initial = "[]")
    val importedBooks = remember(importedJson) { Books.parseImported(importedJson) }
    val book = Books.byId(bookId, importedBooks) ?: run {
        Column(modifier.fillMaxSize().padding(16.dp)) {
            Text("找不到这本书")
            Button(onClick = onBack) { Text("返回书架") }
        }
        return
    }
    val scope = rememberCoroutineScope()
    val progress by store.progress.collectAsState(initial = emptyMap())
    val savedPage = (progress[bookId] ?: 0).coerceIn(0, book.pages.size - 1)
    val initialPage = if (startPage >= 0) startPage.coerceIn(0, book.pages.size - 1) else savedPage
    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { book.pages.size }
    )
    val fontScale by store.fontScale.collectAsState(initial = 1.0f)
    val nightMode by store.nightMode.collectAsState(initial = false)
    val bedtimeMode by store.bedtimeMode.collectAsState(initial = false)
    val languageCode by store.readLanguage.collectAsState(initial = ReadLanguage.CHINESE.code)
    val voiceId by store.voiceId.collectAsState(initial = VoicePreset.DEFAULT.id)
    val dailyLimit by store.dailyLimitMin.collectAsState(initial = 0)
    val todayMinutes by store.todayMinutes.collectAsState(initial = 0)
    val bookmarkSet by store.bookmarks.collectAsState(initial = emptySet())
    val isEnglish = languageCode == ReadLanguage.ENGLISH.code
    val voice = VoicePreset.fromId(voiceId)
    var isSpeaking by remember { mutableStateOf(false) }
    /** 朗读失败的原因：有值时在朗读按钮下方给家长明确提示，不静默无声。 */
    var ttsError by remember { mutableStateOf<TtsError?>(null) }
    var autoTurn by remember { mutableStateOf(false) }
    var bookmarkMsg by remember { mutableStateOf<String?>(null) }
    var tappedHotspot by remember { mutableStateOf<String?>(null) }
    var justEarnedStar by remember { mutableStateOf(false) }
    var limitReached by remember { mutableStateOf(false) }
    var extraMinutes by remember { mutableStateOf(0) }
    val dark = nightMode || bedtimeMode
    val today = LocalDate.now().toString()
    val yesterday = LocalDate.now().minusDays(1).toString()

    // 翻页：停掉朗读、保存进度；读到最后一页奖励一颗星。
    LaunchedEffect(pagerState.currentPage) {
        tts.stop()
        isSpeaking = false
        ttsError = null
        store.saveProgress(bookId, pagerState.currentPage)
        if (pagerState.currentPage == book.pages.size - 1) {
            if (store.awardStar(bookId)) justEarnedStar = true
        }
    }
    // 退出阅读器：停掉朗读。
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            isSpeaking = false
        }
    }
    tts.setOnDoneListener { isSpeaking = false }
    // 朗读失败（语言数据缺失 / 引擎出错）时收到原因，停掉“正在朗读”状态并显示提示。
    tts.setOnErrorListener { error ->
        isSpeaking = false
        ttsError = error
    }

    // 每日限时：每秒计时，每满 1 分钟记进今日时长；到上限就温柔提醒并停掉朗读。
    LaunchedEffect(Unit) {
        var seconds = 0
        while (true) {
            delay(1000)
            seconds++
            if (seconds % 60 == 0) {
                store.addTodayMinutes(1, today)
                store.recordReadingDay(today, yesterday)
            }
        }
    }
    LaunchedEffect(todayMinutes, dailyLimit, extraMinutes) {
        if (dailyLimit > 0 && todayMinutes >= dailyLimit + extraMinutes && !limitReached) {
            tts.stop()
            isSpeaking = false
            autoTurn = false
            limitReached = true
        }
    }

    // 自动翻页：默认关闭；打开后每 8 秒翻一页，朗读时暂停，读完最后一页自动停。
    LaunchedEffect(autoTurn, pagerState.currentPage, isSpeaking) {
        if (autoTurn && !isSpeaking && pagerState.currentPage < book.pages.size - 1) {
            delay(8000)
            if (autoTurn && !isSpeaking) {
                pagerState.animateScrollToPage(pagerState.currentPage + 1)
            }
        }
    }
    // 点读热点弹一下后恢复原样。
    LaunchedEffect(tappedHotspot) {
        if (tappedHotspot != null) {
            delay(500)
            tappedHotspot = null
        }
    }

    if (limitReached) {
        AlertDialog(
            onDismissRequest = { limitReached = false; extraMinutes += 5 },
            title = { Text("休息一下眼睛吧 👀") },
            text = {
                Text("今天已经读了 $todayMinutes 分钟，达到家长设定的 $dailyLimit 分钟啦。去看看远处、喝口水，眼睛休息好了再回来读哦。")
            },
            confirmButton = {
                TextButton(onClick = { limitReached = false; extraMinutes += 5 }) {
                    Text("再读一会儿")
                }
            },
            dismissButton = {
                TextButton(onClick = { tts.stop(); onBack() }) { Text("休息一下") }
            }
        )
    }

    val currentPage = pagerState.currentPage
    val isBookmarked = "$bookId:$currentPage" in bookmarkSet
    val hotspots = hotspotsFor(book.pages[currentPage], book)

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
        if (justEarnedStar) {
            Text(
                "🎉 读完啦！奖励一颗星星 ⭐",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
        if (bookmarkMsg != null) {
            Text(
                bookmarkMsg ?: "",
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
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
                        .background(Color(book.color))
                        .combinedClickable(
                            onClick = {},
                            onLongClick = {
                                scope.launch {
                                    store.toggleBookmark(bookId, pageIndex)
                                    bookmarkMsg =
                                        if ("$bookId:$pageIndex" in bookmarkSet) "🔖 已取消这一页的书签"
                                        else "🔖 已把这一页加进书签"
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // 家长导入的绘本：显示本页照片；内置书显示 emoji 插画。
                    val bitmap = remember(page.imageUri) {
                        page.imageUri?.let { path ->
                            runCatching { BitmapFactory.decodeFile(path) }.getOrNull()
                        }
                    }
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(page.emoji, fontSize = 96.sp)
                    }
                }
                Text(
                    "长按图片可以加书签",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
                Spacer(Modifier.height(12.dp))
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
                Spacer(Modifier.height(12.dp))
                // 点读热点：点一下读出中英文名字，还会弹一下。
                Text("👆 点一点，听听它叫什么", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(hotspots) { hotspot ->
                        val scale by animateFloatAsState(
                            targetValue = if (tappedHotspot == hotspot.emoji) 1.3f else 1f,
                            animationSpec = spring(),
                            label = "hotspot"
                        )
                        OutlinedButton(
                            onClick = {
                                tappedHotspot = hotspot.emoji
                                val text = if (isEnglish) {
                                    "${hotspot.labelEn}, ${hotspot.labelZh}"
                                } else {
                                    "${hotspot.labelZh}, ${hotspot.labelEn}"
                                }
                                val lang = if (isEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                                ttsError = null
                                tts.speak(text, lang, voice)
                            },
                            modifier = Modifier.scale(scale)
                        ) {
                            Text("${hotspot.emoji} ${if (isEnglish) hotspot.labelEn else hotspot.labelZh}")
                        }
                    }
                }
            }
        }

        Text(
            "第 ${currentPage + 1} / ${book.pages.size} 页" +
                if (isBookmarked) " · 🔖 已加书签" else "",
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(8.dp))

        // 朗读 + 语言切换 + 自动翻页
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
                        val page = book.pages[currentPage]
                        val lang = if (isEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                        val text = if (isEnglish) page.textEn else page.textZh
                        ttsError = null
                        // speak() 返回 false 说明朗读没播出来（原因已由
                        // onError 回调写进 ttsError 并显示），不要假装正在朗读。
                        isSpeaking = tts.speak(text, lang, voice)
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
                    ttsError = null
                }
            }) {
                Text(if (isEnglish) "中文" else "English")
            }
            FilterChip(
                selected = autoTurn,
                onClick = { autoTurn = !autoTurn },
                label = { Text(if (autoTurn) "⏯ 自动翻页开" else "⏯ 自动翻页") }
            )
        }
        Spacer(Modifier.height(8.dp))

        // 朗读失败提示（语言数据缺失 / 引擎出错）：告诉家长去哪里装语音，
        // 而不是按钮显示“停一停”却一点声音没有。
        if (ttsError != null) {
            Text(
                text = when (ttsError) {
                    TtsError.CHINESE_DATA_MISSING ->
                        "⚠️ 这台设备没有中文语音数据，读不了中文。请在系统设置里搜索“文字转语音”，安装中文语音后再试。"
                    TtsError.ENGLISH_DATA_MISSING ->
                        "⚠️ 这台设备没有英文语音数据，读不了英文。请在系统设置里搜索“文字转语音”，安装英文语音后再试。"
                    TtsError.ENGINE_INIT_FAILED ->
                        "⚠️ 系统朗读服务启动失败，请检查系统语音设置后，重新打开这本书再试。"
                    TtsError.SPEAK_FAILED ->
                        "⚠️ 朗读失败了，换一页再试试；如果一直不行，请检查系统语音设置。"
                    null -> ""
                },
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(8.dp))
        }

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
                enabled = currentPage > 0,
                onClick = {
                    scope.launch { pagerState.animateScrollToPage(currentPage - 1) }
                }
            ) { Text("‹ 上一页") }
            OutlinedButton(
                enabled = currentPage < book.pages.size - 1,
                onClick = {
                    scope.launch { pagerState.animateScrollToPage(currentPage + 1) }
                }
            ) { Text("下一页 ›") }
        }
        Text(
            "提示：左右滑动也可以翻页 · 今日已读 $todayMinutes 分钟" +
                if (dailyLimit > 0) "（上限 $dailyLimit 分钟）" else "",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
