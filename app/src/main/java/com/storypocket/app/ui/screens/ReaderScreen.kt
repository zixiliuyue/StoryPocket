package com.storypocket.app.ui.screens

import android.graphics.Bitmap
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Book
import com.storypocket.app.data.Books
import com.storypocket.app.data.ImageUtils
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.StoreSnapshot
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.data.hotspotsFor
import com.storypocket.app.tts.StoryTts
import com.storypocket.app.tts.TtsError
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * 阅读器入口：先等待 DataStore 首帧快照就绪后再进入正文渲染，
 * 彻底避免首帧空进度把“接着读”重置回第 1 页或导入书闪现“找不到这本书”。
 */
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
    val snapshot by store.snapshot.collectAsState(initial = null)
    val state = snapshot
    if (state == null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    val importedBooks = remember(state.importedJson) { Books.parseImported(state.importedJson) }
    val book = Books.byId(bookId, importedBooks)
    if (book == null || book.pages.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("找不到这本书", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Button(onClick = onBack) { Text("返回书架") }
        }
        return
    }

    val savedPage = (state.progress[bookId] ?: 0).coerceIn(0, book.pages.size - 1)
    val initialPage = if (startPage >= 0) startPage.coerceIn(0, book.pages.size - 1) else savedPage

    ReaderContent(
        book = book,
        initialPage = initialPage,
        state = state,
        store = store,
        tts = tts,
        onBack = onBack,
        modifier = modifier
    )
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
private fun ReaderContent(
    book: Book,
    initialPage: Int,
    state: StoreSnapshot,
    store: AppStore,
    tts: StoryTts,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    val view = LocalView.current
    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { book.pages.size }
    )
    val isEnglish = state.readLanguage == ReadLanguage.ENGLISH.code
    // 睡前模式下自动使用“睡前轻声”，兑现家长中心“声音变轻变慢”的说明
    val voice = if (state.bedtimeMode) VoicePreset.BEDTIME else VoicePreset.fromId(state.voiceId)
    val dark = state.nightMode || state.bedtimeMode
    val isFavorite = book.id in state.favorites

    var isSpeaking by remember { mutableStateOf(false) }
    /** 朗读失败的原因及引擎诊断信息：有值时明确展示，方便排查设备 TTS 引擎异常。 */
    var ttsError by remember { mutableStateOf<TtsError?>(null) }
    var ttsErrorDetail by remember { mutableStateOf<String?>(null) }
    var autoTurn by remember { mutableStateOf(false) }
    /** 自动翻页连读衔接标记：当前页读完后自动翻到下一页并继续朗读。 */
    var autoSpeakNextPage by remember { mutableStateOf(false) }
    var bookmarkMsg by remember { mutableStateOf<String?>(null) }
    var tappedHotspot by remember { mutableStateOf<String?>(null) }
    var justEarnedStar by remember { mutableStateOf(false) }
    var limitReached by remember { mutableStateOf(false) }
    var extraMinutes by remember { mutableIntStateOf(0) }

    val latestAutoTurn by rememberUpdatedState(autoTurn)
    val latestLimitReached by rememberUpdatedState(limitReached)
    val latestIsEnglish by rememberUpdatedState(isEnglish)
    val latestVoice by rememberUpdatedState(voice)

    // 正在朗读或自动翻页期间保持屏幕常亮，避免息屏触发系统后台省电中断跨进程 TTS 合成
    DisposableEffect(view, isSpeaking, autoTurn) {
        view.keepScreenOn = isSpeaking || autoTurn
        onDispose {
            view.keepScreenOn = false
        }
    }

    // 只在 settledPage 真正变化后保存进度、奖励星星，并在自动连读衔接时自动续读下一页
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.settledPage }
            .distinctUntilChanged()
            .collect { settled ->
                val shouldContinueSpeak = autoSpeakNextPage && latestAutoTurn && !latestLimitReached
                autoSpeakNextPage = false
                tts.stop()
                isSpeaking = false
                ttsError = null
                ttsErrorDetail = null
                store.saveProgress(book.id, settled)
                if (settled == book.pages.size - 1) {
                    if (store.awardStar(book.id)) justEarnedStar = true
                }
                if (shouldContinueSpeak) {
                    val page = book.pages[settled]
                    val lang = if (latestIsEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                    val text = if (latestIsEnglish) page.textEn else page.textZh
                    isSpeaking = tts.speak(text, lang, latestVoice)
                }
            }
    }

    // 在 DisposableEffect 中统一注册并清理单例 StoryTts 的回调，避免内存泄露或重复注册
    DisposableEffect(tts) {
        tts.setOnDoneListener { isPage ->
            if (isPage) {
                isSpeaking = false
                if (latestAutoTurn && !latestLimitReached && pagerState.currentPage < book.pages.size - 1) {
                    autoSpeakNextPage = true
                }
            }
        }
        tts.setOnInterruptedListener {
            isSpeaking = false
            autoSpeakNextPage = false
        }
        tts.setOnErrorListener { error, detail ->
            isSpeaking = false
            autoSpeakNextPage = false
            ttsError = error
            ttsErrorDetail = detail
        }
        onDispose {
            tts.setOnDoneListener(null)
            tts.setOnInterruptedListener(null)
            tts.setOnErrorListener(null)
            tts.stop()
            isSpeaking = false
            autoSpeakNextPage = false
        }
    }

    // 当前页读完且开启自动翻页时，稍作停顿后翻向下一页并由 settledPage 接续朗读
    LaunchedEffect(autoSpeakNextPage) {
        if (autoSpeakNextPage) {
            delay(700)
            if (autoSpeakNextPage && latestAutoTurn && !latestLimitReached && pagerState.currentPage < book.pages.size - 1) {
                pagerState.animateScrollToPage(pagerState.currentPage + 1)
            } else {
                autoSpeakNextPage = false
            }
        }
    }

    // 每日限时：绑定 RESUMED 生命周期，切后台自动暂停；每 5 秒落盘并在退出时冲刷尾数
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(lifecycleOwner) {
        var bufferedSeconds = 0
        try {
            lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                while (true) {
                    delay(1000)
                    bufferedSeconds++
                    if (bufferedSeconds >= 5) {
                        store.addTodaySeconds(bufferedSeconds)
                        bufferedSeconds = 0
                    }
                }
            }
        } finally {
            if (bufferedSeconds > 0) {
                withContext(NonCancellable) {
                    store.addTodaySeconds(bufferedSeconds)
                }
            }
        }
    }

    LaunchedEffect(state.todayMinutes, state.dailyLimitMin, extraMinutes) {
        if (state.dailyLimitMin > 0 &&
            state.todayMinutes >= state.dailyLimitMin + extraMinutes &&
            !limitReached
        ) {
            autoSpeakNextPage = false
            tts.stop()
            isSpeaking = false
            autoTurn = false
            limitReached = true
        }
    }

    // 静默自动翻页：未在朗读且非连读衔接态时，每 8 秒翻一页，读完最后一页自动停
    LaunchedEffect(autoTurn, pagerState.currentPage, isSpeaking, autoSpeakNextPage, limitReached) {
        if (autoTurn && !isSpeaking && !autoSpeakNextPage && !limitReached && pagerState.currentPage < book.pages.size - 1) {
            delay(8000)
            if (autoTurn && !isSpeaking && !autoSpeakNextPage && !limitReached) {
                pagerState.animateScrollToPage(pagerState.currentPage + 1)
            }
        }
    }

    LaunchedEffect(tappedHotspot) {
        if (tappedHotspot != null) {
            delay(500)
            tappedHotspot = null
        }
    }

    // 书签反馈提示 2 秒后自动收起，避免长期占住顶部版面
    LaunchedEffect(bookmarkMsg) {
        if (bookmarkMsg != null) {
            delay(2000)
            bookmarkMsg = null
        }
    }

    if (limitReached) {
        AlertDialog(
            onDismissRequest = { limitReached = false; extraMinutes += 5 },
            title = {
                Text(if (isEnglish) "Time for an Eye Break 👀" else "休息一下眼睛吧 👀")
            },
            text = {
                Text(
                    if (isEnglish) {
                        "You've read ${state.todayMinutes} min today (daily goal: ${state.dailyLimitMin} min). Look far away and have some water!"
                    } else {
                        "今天已经读了 ${state.todayMinutes} 分钟，达到家长设定的 ${state.dailyLimitMin} 分钟啦。去看看远处、喝口水，眼睛休息好了再回来读哦。"
                    }
                )
            },
            confirmButton = {
                TextButton(onClick = { limitReached = false; extraMinutes += 5 }) {
                    Text(if (isEnglish) "5 More Min" else "再读一会儿")
                }
            },
            dismissButton = {
                TextButton(onClick = { tts.stop(); onBack() }) {
                    Text(if (isEnglish) "Take a Break" else "休息一下")
                }
            }
        )
    }

    val currentPage = pagerState.currentPage
    val isBookmarked = "${book.id}:$currentPage" in state.bookmarks
    val hotspots = remember(book.id, currentPage) {
        hotspotsFor(book.pages[currentPage], book)
    }
    val primaryTextColor = if (dark) Color(0xFFF5EFE6) else Color(0xFF3A2E2E)
    val secondaryTextColor = if (dark) Color(0xFFCBBFD1) else Color(0xFF7A6356)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(if (dark) Color(0xFF2B2530) else Color(0xFFFFF9F0))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // ---- 顶部导航栏：书名限制单行并允许自适应宽度，避免挤压按钮 ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { autoSpeakNextPage = false; tts.stop(); onBack() },
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(if (isEnglish) "‹ Back" else "‹ 返回")
            }
            Text(
                text = book.title(isEnglish),
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = primaryTextColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 10.dp)
            )
            IconButton(
                onClick = { scope.launch { store.toggleFavorite(book.id) } }
            ) {
                Text(
                    text = if (isFavorite) "⭐" else "☆",
                    fontSize = 22.sp,
                    color = if (isFavorite) MaterialTheme.colorScheme.primary else secondaryTextColor
                )
            }
        }

        if (justEarnedStar) {
            Text(
                text = if (isEnglish) "🎉 Finished! +1 Star ⭐" else "🎉 读完啦！奖励一颗星星 ⭐",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
        if (bookmarkMsg != null) {
            Text(
                text = bookmarkMsg.orEmpty(),
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
        Spacer(Modifier.height(6.dp))

        // ---- 阅读翻页区：支持内部纵向滚动，防止大字号时截断 ----
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { pageIndex ->
            val page = book.pages[pageIndex]
            val bitmap by produceState<Bitmap?>(initialValue = null, page.imageUri) {
                value = page.imageUri?.let { path ->
                    withContext(Dispatchers.IO) { ImageUtils.decodeSampledBitmap(path) }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(book.color))
                        .combinedClickable(
                            onClick = {},
                            onLongClick = {
                                scope.launch {
                                    val added = store.toggleBookmark(book.id, pageIndex)
                                    bookmarkMsg = when {
                                        isEnglish && added -> "🔖 Bookmarked this page"
                                        isEnglish && !added -> "🔖 Removed bookmark"
                                        added -> "🔖 已把这一页加进书签"
                                        else -> "🔖 已取消这一页的书签"
                                    }
                                }
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap!!.asImageBitmap(),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Text(page.emoji, fontSize = 96.sp)
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = if (isEnglish) "Long-press picture to bookmark" else "长按图片可以加书签",
                    fontSize = 12.sp,
                    color = secondaryTextColor
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = if (isEnglish) page.textEn else page.textZh,
                    fontSize = (22 * state.fontScale).sp,
                    lineHeight = (32 * state.fontScale).sp,
                    color = primaryTextColor,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = if (isEnglish) page.textZh else page.textEn,
                    fontSize = (15 * state.fontScale).sp,
                    lineHeight = (22 * state.fontScale).sp,
                    color = secondaryTextColor,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(12.dp))
                // 点读热点：先读主语言再用第二语种引擎接续播报，避免单语种引擎混读乱音
                Text(
                    text = if (isEnglish) "👆 Tap to hear the word" else "👆 点一点，听听它叫什么",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryTextColor
                )
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(hotspots, key = { it.emoji }) { hotspot ->
                        val scale by animateFloatAsState(
                            targetValue = if (tappedHotspot == hotspot.emoji) 1.25f else 1f,
                            animationSpec = spring(),
                            label = "hotspot"
                        )
                        OutlinedButton(
                            onClick = {
                                tappedHotspot = hotspot.emoji
                                autoSpeakNextPage = false
                                isSpeaking = false
                                ttsError = null
                                ttsErrorDetail = null
                                val primaryText = if (isEnglish) hotspot.labelEn else hotspot.labelZh
                                val secondaryText = if (isEnglish) hotspot.labelZh else hotspot.labelEn
                                val primaryLang = if (isEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                                val secondaryLang = if (isEnglish) ReadLanguage.CHINESE else ReadLanguage.ENGLISH
                                tts.speakBilingual(
                                    primaryText = primaryText,
                                    primaryLanguage = primaryLang,
                                    secondaryText = secondaryText,
                                    secondaryLanguage = secondaryLang,
                                    voice = voice
                                )
                            },
                            modifier = Modifier.scale(scale)
                        ) {
                            Text("${hotspot.emoji} ${if (isEnglish) hotspot.labelEn else hotspot.labelZh}")
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
            }
        }

        // ---- 页码状态 ----
        Text(
            text = if (isEnglish) {
                "Page ${currentPage + 1} / ${book.pages.size}" +
                    if (isBookmarked) " · 🔖 Bookmarked" else ""
            } else {
                "第 ${currentPage + 1} / ${book.pages.size} 页" +
                    if (isBookmarked) " · 🔖 已加书签" else ""
            },
            color = primaryTextColor,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(8.dp))

        // ---- 朗读 + 语言切换 + 自动翻页（支持连读下一页） ----
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Button(
                onClick = {
                    if (isSpeaking || autoSpeakNextPage) {
                        autoSpeakNextPage = false
                        tts.stop()
                        isSpeaking = false
                    } else {
                        val page = book.pages[currentPage]
                        val lang = if (isEnglish) ReadLanguage.ENGLISH else ReadLanguage.CHINESE
                        val text = if (isEnglish) page.textEn else page.textZh
                        ttsError = null
                        ttsErrorDetail = null
                        isSpeaking = tts.speak(text, lang, voice)
                    }
                },
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
            ) {
                val voiceLabel = if (isEnglish) voice.labelEn else voice.labelZh
                Text(
                    if (isSpeaking || autoSpeakNextPage) {
                        if (isEnglish) "⏸ Pause" else "⏸ 停一停"
                    } else {
                        if (isEnglish) "▶ Listen · $voiceLabel" else "▶ 听故事 · $voiceLabel"
                    }
                )
            }
            OutlinedButton(
                onClick = {
                    scope.launch {
                        autoSpeakNextPage = false
                        store.setReadLanguage(
                            if (isEnglish) ReadLanguage.CHINESE.code else ReadLanguage.ENGLISH.code
                        )
                        tts.stop()
                        isSpeaking = false
                        ttsError = null
                        ttsErrorDetail = null
                    }
                },
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Text(if (isEnglish) "中文" else "English")
            }
            FilterChip(
                selected = autoTurn,
                onClick = {
                    autoTurn = !autoTurn
                    if (!autoTurn) autoSpeakNextPage = false
                },
                label = {
                    Text(
                        if (isEnglish) {
                            if (autoTurn) "⏯ Auto On" else "⏯ Auto"
                        } else {
                            if (autoTurn) "⏯ 自动连读开" else "⏯ 自动翻页"
                        }
                    )
                }
            )
        }
        Spacer(Modifier.height(6.dp))

        if (ttsError != null) {
            Text(
                text = when (ttsError) {
                    TtsError.CHINESE_DATA_MISSING ->
                        if (isEnglish) "⚠️ Chinese TTS voice data is missing on this device."
                        else "⚠️ 这台设备没有中文语音数据，读不了中文。请在系统设置里搜索“文字转语音”，安装离线中文语音后再试。"
                    TtsError.ENGLISH_DATA_MISSING ->
                        if (isEnglish) "⚠️ English TTS voice data is missing on this device. Install offline English voice in system TTS settings."
                        else "⚠️ 这台设备没有英文语音数据，读不了英文。请在系统设置里搜索“文字转语音”，安装离线英文语音后再试。"
                    TtsError.ENGINE_INIT_FAILED ->
                        if (isEnglish) "⚠️ Text-to-speech service failed to start."
                        else "⚠️ 系统朗读服务启动失败，请检查系统语音设置后，重新打开这本书再试。"
                    TtsError.SPEAK_FAILED ->
                        if (isEnglish) "⚠️ Speech failed. Please switch to an offline voice in system TTS settings."
                        else "⚠️ 朗读被系统语音引擎中断了。建议在系统“文字转语音”设置里切换为离线语音包。"
                    null -> ""
                },
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            if (!ttsErrorDetail.isNullOrBlank()) {
                Text(
                    text = ttsErrorDetail.orEmpty(),
                    fontSize = 11.sp,
                    color = secondaryTextColor,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
            Spacer(Modifier.height(6.dp))
        }

        // ---- 字号 / 夜间 / 翻页（紧凑间距防止窄屏按键换行） ----
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = { scope.launch { store.setFontScale(state.fontScale - 0.1f) } },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) { Text("A-") }
            OutlinedButton(
                onClick = { scope.launch { store.setFontScale(state.fontScale + 0.1f) } },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) { Text("A+") }
            OutlinedButton(
                onClick = { scope.launch { store.setNightMode(!state.nightMode) } },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Text(
                    if (isEnglish) {
                        if (dark) "☀ Day" else "🌙 Night"
                    } else {
                        if (dark) "☀ 白天" else "🌙 夜间"
                    }
                )
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(
                enabled = currentPage > 0,
                onClick = {
                    autoSpeakNextPage = false
                    scope.launch { pagerState.animateScrollToPage(currentPage - 1) }
                },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) { Text(if (isEnglish) "‹ Prev" else "‹ 上一页") }
            OutlinedButton(
                enabled = currentPage < book.pages.size - 1,
                onClick = {
                    autoSpeakNextPage = false
                    scope.launch { pagerState.animateScrollToPage(currentPage + 1) }
                },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
            ) { Text(if (isEnglish) "Next ›" else "下一页 ›") }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = if (isEnglish) {
                "Swipe left or right to turn pages · Today: ${state.todayMinutes} min" +
                    if (state.dailyLimitMin > 0) " (limit ${state.dailyLimitMin} min)" else ""
            } else {
                "提示：左右滑动也可以翻页 · 今日已读 ${state.todayMinutes} 分钟" +
                    if (state.dailyLimitMin > 0) "（上限 ${state.dailyLimitMin} 分钟）" else ""
            },
            fontSize = 12.sp,
            color = secondaryTextColor,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}
