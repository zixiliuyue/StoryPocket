package com.storypocket.app.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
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
import androidx.core.content.ContextCompat
import com.storypocket.app.data.AgeGroup
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Book
import com.storypocket.app.data.Books
import com.storypocket.app.data.Page
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.Theme
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.tts.StoryTts
import java.io.File
import java.io.FileOutputStream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.random.Random

/**
 * 家长中心：简单算术题解锁后才能改设置。
 * 每日阅读上限、睡前模式、朗读语音（可试听）、家长录音、导入自己的绘本、存储信息。
 *
 * 录音只在家长点“开始录音”时才申请 RECORD_AUDIO 权限；录音保存在应用私有目录，
 * 不上传、不分享。导入绘本用系统照片选择器，不申请额外权限（Android 12 及以下
 * 可能由系统要求存储权限）。
 */
@Suppress("DEPRECATION")
@Composable
fun ParentScreen(
    store: AppStore,
    tts: StoryTts,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var unlocked by remember { mutableStateOf(false) }
    var a by remember { mutableStateOf(Random.nextInt(2, 10)) }
    var b by remember { mutableStateOf(Random.nextInt(2, 10)) }
    var answer by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    val dailyLimit by store.dailyLimitMin.collectAsState(initial = 0)
    val bedtimeMode by store.bedtimeMode.collectAsState(initial = false)
    val nightMode by store.nightMode.collectAsState(initial = false)
    val voiceId by store.voiceId.collectAsState(initial = VoicePreset.DEFAULT.id)
    val todayMinutes by store.todayMinutes.collectAsState(initial = 0)
    val importedJson by store.importedJson.collectAsState(initial = "[]")
    val importedBooks = remember(importedJson) { Books.parseImported(importedJson) }

    // ---- 家长录音 ----
    var recorder by remember { mutableStateOf<MediaRecorder?>(null) }
    var isRecording by remember { mutableStateOf(false) }
    var recordingTitle by remember { mutableStateOf("") }
    var recordMsg by remember { mutableStateOf("") }
    var recordings by remember { mutableStateOf<List<File>>(emptyList()) }
    var player by remember { mutableStateOf<MediaPlayer?>(null) }
    var playingName by remember { mutableStateOf<String?>(null) }

    fun refreshRecordings() {
        val dir = File(context.filesDir, "recordings")
        recordings = dir.listFiles()?.sortedByDescending { it.lastModified() } ?: emptyList()
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (!granted) recordMsg = "没有录音权限，录不了音。可以在系统设置里打开。"
    }

    fun startRecording() {
        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            recordMsg = "请先允许录音权限，再点一次开始录音。"
            return
        }
        val dir = File(context.filesDir, "recordings").apply { mkdirs() }
        val title = recordingTitle.ifBlank { "给宝贝的故事" }
        val safeTitle = title.replace(Regex("[^\\u4e00-\\u9fa5a-zA-Z0-9]"), "")
            .take(20).ifBlank { "story" }
        val file = File(dir, "rec_${safeTitle}_${System.currentTimeMillis()}.3gp")
        try {
            val rec = MediaRecorder().apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
                setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
                setOutputFile(file.absolutePath)
                prepare()
                start()
            }
            recorder = rec
            isRecording = true
            recordMsg = "正在录音：$title，讲完点“停止”。"
        } catch (e: Exception) {
            recordMsg = "录音失败：${e.message}"
            file.delete()
        }
    }

    fun stopRecording() {
        try {
            recorder?.stop()
        } catch (_: Exception) {
        }
        recorder?.release()
        recorder = null
        isRecording = false
        recordMsg = "录音已保存，在下面列表里可以播放。"
        refreshRecordings()
    }

    // ---- 导入自己的绘本 ----
    var importTitle by remember { mutableStateOf("") }
    var importMsg by remember { mutableStateOf("") }

    val pickImagesLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        if (uris.isEmpty()) return@rememberLauncherForActivityResult
        val title = importTitle.ifBlank { "我的绘本" }
        val bookId = "my-${System.currentTimeMillis()}"
        scope.launch {
            val pages = withContext(Dispatchers.IO) {
                val dir = File(context.filesDir, "my_books/$bookId").apply { mkdirs() }
                uris.mapIndexed { index, uri ->
                    val dest = File(dir, "page${index + 1}.jpg")
                    runCatching {
                        context.contentResolver.openInputStream(uri)?.use { input ->
                            FileOutputStream(dest).use { output -> input.copyTo(output) }
                        }
                    }
                    Page(
                        textZh = "$title 第 ${index + 1} 页",
                        textEn = "$title, page ${index + 1}",
                        emoji = "🖼️",
                        imageUri = dest.absolutePath
                    )
                }
            }
            val newBook = Book(
                id = bookId,
                titleZh = title,
                titleEn = title,
                ageGroup = AgeGroup.AGE_4_6,
                theme = Theme.FRIENDSHIP,
                emoji = "📖",
                color = 0xFFFFE3EC,
                pages = pages
            )
            store.setImportedJson(Books.toJson(importedBooks + newBook))
            importMsg = "已导入《$title》，共 ${pages.size} 页，在书架「我的绘本」里能看到。"
            importTitle = ""
        }
    }

    DisposableEffect(Unit) {
        refreshRecordings()
        onDispose {
            try { recorder?.release() } catch (_: Exception) { }
            player?.release()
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
                Text(error, color = androidx.compose.ui.graphics.Color.Red)
            }
            Spacer(Modifier.height(12.dp))
            Button(onClick = {
                if (answer.toIntOrNull() == a + b) {
                    unlocked = true
                } else {
                    error = "算错啦，再试一次"
                    a = Random.nextInt(2, 10)
                    b = Random.nextInt(2, 10)
                    answer = ""
                }
            }) { Text("进入家长中心") }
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
                    Text("画面变暗变暖，朗读声音变轻变慢", fontSize = 13.sp)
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
                    Text("阅读器用深色背景", fontSize = 13.sp)
                }
                Switch(
                    checked = nightMode,
                    onCheckedChange = { scope.launch { store.setNightMode(it) } }
                )
            }
            Spacer(Modifier.height(16.dp))

            Text("🔊 朗读语音（点一下试听）", fontWeight = FontWeight.Bold)
        }
        item {
            VoicePreset.entries.forEach { preset ->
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
            Spacer(Modifier.height(16.dp))

            // ---- 家长录音 ----
            Text("🎙️ 家长录音", fontWeight = FontWeight.Bold)
            Text("录下爸爸妈妈讲故事的声音，存在手机里，不上传。", fontSize = 13.sp)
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
                    onClick = { if (isRecording) stopRecording() else startRecording() }
                ) {
                    Text(if (isRecording) "⏹ 停止录音" else "🔴 开始录音")
                }
            }
            if (recordMsg.isNotEmpty()) {
                Text(recordMsg, fontSize = 13.sp)
            }
            Spacer(Modifier.height(8.dp))
            if (recordings.isEmpty()) {
                Text("还没有录音。", fontSize = 13.sp)
            } else {
                recordings.forEach { file ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                file.nameWithoutExtension.removePrefix("rec_"),
                                modifier = Modifier.weight(1f)
                            )
                            if (playingName == file.name) {
                                Button(onClick = {
                                    player?.stop()
                                    player?.release()
                                    player = null
                                    playingName = null
                                }) { Text("停止") }
                            } else {
                                Button(onClick = {
                                    player?.release()
                                    val mp = MediaPlayer().apply {
                                        setDataSource(file.absolutePath)
                                        prepare()
                                        start()
                                        setOnCompletionListener {
                                            playingName = null
                                            release()
                                            player = null
                                        }
                                    }
                                    player = mp
                                    playingName = file.name
                                }) { Text("播放") }
                            }
                            OutlinedButton(onClick = {
                                if (playingName == file.name) {
                                    player?.release()
                                    player = null
                                    playingName = null
                                }
                                file.delete()
                                refreshRecordings()
                            }) { Text("删除") }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))

            // ---- 导入自己的绘本 ----
            Text("📖 导入自己的绘本", fontWeight = FontWeight.Bold)
            Text("从相册里选几张图片，做成一本自己的绘本，存在手机里，离线能读。", fontSize = 13.sp)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = importTitle,
                onValueChange = { importTitle = it },
                label = { Text("绘本名字（例如：我们家的周末）") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = { pickImagesLauncher.launch("image/*") }) {
                Text("从相册选图片做绘本")
            }
            if (importMsg.isNotEmpty()) {
                Text(importMsg, fontSize = 13.sp)
            }
            Spacer(Modifier.height(8.dp))
            if (importedBooks.isNotEmpty()) {
                Text("我的绘本（${importedBooks.size} 本）", fontWeight = FontWeight.Bold)
                importedBooks.forEach { book ->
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
                                    store.setImportedJson(
                                        Books.toJson(importedBooks.filterNot { it.id == book.id })
                                    )
                                    File(context.filesDir, "my_books/${book.id}").deleteRecursively()
                                }
                            }) { Text("删除") }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Text("💾 存储信息", fontWeight = FontWeight.Bold)
            Text("内置绘本：${Books.ALL_BOOKS.size} 本，共 ${Books.ALL_BOOKS.sumOf { it.pages.size }} 页")
            Text("我的绘本：${importedBooks.size} 本 · 家长录音：${recordings.size} 条")
            Text("朗读音频：系统自带 TextToSpeech，不下载、不占额外空间")
            Text("应用版本：1.1.0 · 完全离线，无账号、无广告")
            Spacer(Modifier.height(16.dp))
            Button(onClick = { unlocked = false }) { Text("锁定家长中心") }
        }
    }
}
