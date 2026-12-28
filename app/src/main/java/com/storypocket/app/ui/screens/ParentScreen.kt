package com.storypocket.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.core.content.ContextCompat
import com.storypocket.app.BuildConfig
import com.storypocket.app.data.AgeGroup
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Book
import com.storypocket.app.data.Books
import com.storypocket.app.data.ImageUtils
import com.storypocket.app.data.Page
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.RecordingItem
import com.storypocket.app.data.RecordingUtils
import com.storypocket.app.data.Theme
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.tts.StoryTts
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

/**
 * 家长中心：算术题解锁后才能改设置。
 * 每日阅读上限、睡前模式、朗读语音（可试听）、家长录音、导入自己的绘本、存储信息。
 *
 * 录音只在家长点“开始录音”时才申请 RECORD_AUDIO 权限；录音以 MPEG_4/AAC 保存在应用私有目录，
 * 不上传、不分享。导入绘本时进行分辨率采样压缩与 EXIF 方向纠正。
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentScreen(
    store: AppStore,
    tts: StoryTts,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var unlocked by remember { mutableStateOf(false) }
    // 采用两位数加法门槛，降低 6-9 岁大童直接心算通过的概率
    var a by remember { mutableIntStateOf(Random.nextInt(12, 49)) }
    var b by remember { mutableIntStateOf(Random.nextInt(13, 39)) }
    var answer by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    val snapshot by store.snapshot.collectAsState(initial = null)
    val dailyLimit = snapshot?.dailyLimitMin ?: 0
    val bedtimeMode = snapshot?.bedtimeMode ?: false
    val nightMode = snapshot?.nightMode ?: false
    val voiceId = snapshot?.voiceId ?: VoicePreset.DEFAULT.id
    val todayMinutes = snapshot?.todayMinutes ?: 0
    val importedBooks = remember(snapshot?.importedJson) {
        Books.parseImported(snapshot?.importedJson ?: "[]")
    }

    // ---- 家长录音 ----
    var recorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var activeRecordFile by remember { mutableStateOf<File?>(null) }
    var isRecording by remember { mutableStateOf(false) }
    var recordingTitle by remember { mutableStateOf("") }
    var recordMsg by remember { mutableStateOf("") }
    var recordings by remember { mutableStateOf<List<RecordingItem>>(emptyList()) }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var playingName by remember { mutableStateOf<String?>(null) }

    fun refreshRecordings() {
        recordings = RecordingUtils.listRecordings(context)
    }

    fun startRecording() {
        val dir = File(context.filesDir, "recordings").apply { mkdirs() }
        val title = recordingTitle.ifBlank { "给宝贝的故事" }
        val safeTitle = title.replace(Regex("[^\\u4e00-\\u9fa5a-zA-Z0-9]"), "")
            .take(20).ifBlank { "story" }
        val file = File(dir, "rec_${safeTitle}_${System.currentTimeMillis()}.m4a")
        try {
            val rec = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(96_000)
                setAudioSamplingRate(44_100)
                setOutputFile(file.absolutePath)
                prepare()
                start()
            }
            recorder = rec
            activeRecordFile = file
            isRecording = true
            recordMsg = "正在录音：$title，讲完点“停止”。"
        } catch (e: Exception) {
            recordMsg = "录音失败：${e.message}"
            file.delete()
            activeRecordFile = null
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            // 授权后直接开始录音，减少家长多点一次的操作摩擦
            startRecording()
        } else {
            recordMsg = "没有录音权限，录不了音。可以在系统设置里打开。"
        }
    }

    fun onTapStartRecord() {
        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            return
        }
        startRecording()
    }

    fun stopRecording() {
        val ok = runCatching { recorder?.stop() }.isSuccess
        runCatching { recorder?.release() }
        recorder = null
        isRecording = false
        if (!ok) {
            // 录音时间过短或异常中断时清理坏文件，避免留下 0 字节文件
            activeRecordFile?.delete()
            recordMsg = "录音时间太短或已中断，请再试一次。"
        } else {
            recordMsg = "录音已保存，儿童端“我的”和下面列表都能播放。"
            recordingTitle = ""
        }
        activeRecordFile = null
        refreshRecordings()
    }

    // ---- 导入自己的绘本 ----
    var importTitle by remember { mutableStateOf("") }
    var importAge by remember { mutableStateOf(AgeGroup.AGE_4_6) }
    var importTheme by remember { mutableStateOf(Theme.FRIENDSHIP) }
    var importMsg by remember { mutableStateOf("") }

    val pickImagesLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        if (uris.isEmpty()) return@rememberLauncherForActivityResult
        val title = importTitle.ifBlank { "我的绘本" }
        val bookId = "my-${System.currentTimeMillis()}"
        scope.launch {
            val (pages, failedCount) = withContext(Dispatchers.IO) {
                val dir = File(context.filesDir, "my_books/$bookId").apply { mkdirs() }
                val builtPages = mutableListOf<Page>()
                var failed = 0
                uris.forEachIndexed { index, uri ->
                    val dest = File(dir, "page${index + 1}.jpg")
                    val res = ImageUtils.importImage(context, uri, dest)
                    if (res.isSuccess) {
                        val pageNo = builtPages.size + 1
                        builtPages += Page(
                            textZh = "$title 第 $pageNo 页",
                            textEn = "$title, page $pageNo",
                            emoji = "🖼️",
                            imageUri = res.getOrNull()
                        )
                    } else {
                        failed++
                    }
                }
                builtPages to failed
            }
            if (pages.isEmpty()) {
                File(context.filesDir, "my_books/$bookId").deleteRecursively()
                importMsg = "导入失败：所选图片无法读取或格式不支持。"
                return@launch
            }
            val newBook = Book(
                id = bookId,
                titleZh = title,
                titleEn = title,
                ageGroup = importAge,
                themes = setOf(importTheme),
                emoji = "📖",
                color = 0xFFFFE3EC,
                pages = pages
            )
            store.updateImportedBooks { it + newBook }
            importMsg = if (failedCount > 0) {
                "已导入《$title》（成功 ${pages.size} 页，${failedCount} 张图片读取失败已跳过）。"
            } else {
                "已导入《$title》，共 ${pages.size} 页，可在书架「我的绘本」筛选查看。"
            }
            importTitle = ""
        }
    }

    DisposableEffect(Unit) {
        refreshRecordings()
        onDispose {
            // 切换底部 Tab 时若仍在录音，先 stop() 落盘再释放，防止留下损坏的未封尾文件
            if (isRecording) {
                val stopped = runCatching { recorder?.stop() }.isSuccess
                if (!stopped) activeRecordFile?.delete()
            }
            runCatching { recorder?.release() }
            recorder = null
            runCatching { player?.release() }
            player = null
            tts.stop()
        }
    }

    if (!unlocked) {
        Column(
            modifier = modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🔒 家长中心", fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(16.dp))
            Text("请家长先算一道题，才能进入设置：")
            Spacer(Modifier.height(12.dp))
            Text("$a + $b = ?", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = answer,
                onValueChange = { answer = it.filter { ch -> ch.isDigit() } },
                label = { Text("答案") },
                singleLine = true
            )
            if (error.isNotEmpty()) {
                Spacer(Modifier.height(6.dp))
                Text(error, color = MaterialTheme.colorScheme.error)
            }
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                if (answer.toIntOrNull() == a + b) {
                    unlocked = true
                    error = ""
                } else {
                    error = "算错啦，再试一次"
                    a = Random.nextInt(12, 49)
                    b = Random.nextInt(13, 39)
                    answer = ""
                }
            }) { Text("进入家长中心") }
            Spacer(Modifier.height(8.dp))
            Text("孩子看不到这里的设置，放心。", fontSize = 13.sp)
        }
        return
    }

    LazyColumn(modifier = modifier.fillMaxSize().padding(16.dp)) {
        item {
            Text("🔒 家长中心", fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))

            Text("每日阅读时长", fontWeight = FontWeight.Bold)
            Text("今天已读 $todayMinutes 分钟", fontSize = 13.sp)
            listOf(0 to "不限", 15 to "15 分钟", 30 to "30 分钟", 45 to "45 分钟").forEach { (minutes, label) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = dailyLimit == minutes,
                        onClick = { scope.launch { store.setDailyLimitMin(minutes) } }
                    )
                    Text(label)
                }
            }
            Text(
                "到时会在阅读器里温柔提醒：休息一下眼睛吧。",
                fontSize = 13.sp
            )
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("🌙 睡前模式", fontWeight = FontWeight.Bold)
                    Text("画面变暗变暖，朗读自动切为睡前轻声", fontSize = 13.sp)
                }
                Switch(
                    checked = bedtimeMode,
                    onCheckedChange = { scope.launch { store.setBedtimeMode(it) } }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("夜间模式", fontWeight = FontWeight.Bold)
                    Text("全应用使用深色护眼背景", fontSize = 13.sp)
                }
                Switch(
                    checked = nightMode,
                    onCheckedChange = { scope.launch { store.setNightMode(it) } }
                )
            }
            Spacer(Modifier.height(16.dp))

            Text("🔊 朗读语音（点一下试听）", fontWeight = FontWeight.Bold)
        }
        items(VoicePreset.entries, key = { it.id }) { preset ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = voiceId == preset.id,
                        onClick = { scope.launch { store.setVoiceId(preset.id) } }
                    )
                    Column(Modifier.weight(1f)) {
                        Text("${preset.labelZh} · ${preset.labelEn}", fontWeight = FontWeight.Bold)
                        Text("语调 ${preset.pitch} · 语速 ${preset.rate}", fontSize = 12.sp)
                    }
                    Button(onClick = {
                        tts.speak(
                            "你好，我是故事口袋，很高兴给你讲故事。",
                            ReadLanguage.CHINESE,
                            preset
                        )
                    }) { Text("试听") }
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))

            // ---- 家长录音 ----
            Text("🎙️ 家长录音", fontWeight = FontWeight.Bold)
            Text("录下爸爸妈妈讲故事的声音，存在手机里不上传，孩子在「我的」里可直接收听。", fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = recordingTitle,
                onValueChange = { recordingTitle = it },
                label = { Text("录音名字（例如：妈妈讲小兔子）") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row {
                Button(
                    onClick = { if (isRecording) stopRecording() else onTapStartRecord() }
                ) {
                    Text(if (isRecording) "⏹ 停止录音" else "🔴 开始录音")
                }
            }
            if (recordMsg.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(recordMsg, fontSize = 13.sp)
            }
            Spacer(Modifier.height(8.dp))
            if (recordings.isEmpty()) {
                Text("还没有录音。", fontSize = 13.sp)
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
                                    recordMsg = "播放失败：$msg"
                                }
                            )
                        }) { Text("播放") }
                    }
                    Spacer(Modifier.width(8.dp))
                    OutlinedButton(onClick = {
                        if (playingName == item.file.name) {
                            runCatching { player?.release() }
                            player = null
                            playingName = null
                        }
                        item.file.delete()
                        refreshRecordings()
                    }) { Text("删除") }
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))

            // ---- 导入自己的绘本 ----
            Text("📖 导入自己的绘本", fontWeight = FontWeight.Bold)
            Text("从相册里选几张图片，自动压缩纠偏后存在手机私有目录，离线能读。", fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = importTitle,
                onValueChange = { importTitle = it },
                label = { Text("绘本名字（例如：我们家的周末）") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Text("适用年龄", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(AgeGroup.entries) { age ->
                    FilterChip(
                        selected = importAge == age,
                        onClick = { importAge = age },
                        label = { Text(age.labelZh) }
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text("所属主题", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(Theme.entries) { theme ->
                    FilterChip(
                        selected = importTheme == theme,
                        onClick = { importTheme = theme },
                        label = { Text(theme.labelZh) }
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Button(onClick = { pickImagesLauncher.launch("image/*") }) {
                Text("从相册选图片做绘本")
            }
            if (importMsg.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(importMsg, fontSize = 13.sp)
            }
            Spacer(Modifier.height(8.dp))
            if (importedBooks.isNotEmpty()) {
                Text("我的绘本（${importedBooks.size} 本）", fontWeight = FontWeight.Bold)
            }
        }
        items(importedBooks, key = { it.id }) { book ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${book.emoji} ${book.titleZh} · ${book.pages.size} 页",
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(onClick = {
                        scope.launch {
                            store.updateImportedBooks { list -> list.filterNot { it.id == book.id } }
                            store.cleanupBookData(book.id)
                            withContext(Dispatchers.IO) {
                                File(context.filesDir, "my_books/${book.id}").deleteRecursively()
                            }
                        }
                    }) { Text("删除") }
                }
            }
        }
        item {
            Spacer(Modifier.height(16.dp))
            Text("💾 存储信息", fontWeight = FontWeight.Bold)
            Text("内置绘本：${Books.ALL_BOOKS.size} 本，共 ${Books.ALL_BOOKS.sumOf { it.pages.size }} 页")
            Text("我的绘本：${importedBooks.size} 本 · 家长录音：${recordings.size} 条")
            Text("朗读音频：系统自带 TextToSpeech，不下载、不占额外空间")
            Text("应用版本：${BuildConfig.VERSION_NAME} · 完全离线，无账号、无广告")
            Spacer(Modifier.height(16.dp))
            Button(onClick = { unlocked = false }) { Text("锁定家长中心") }
        }
    }
}
