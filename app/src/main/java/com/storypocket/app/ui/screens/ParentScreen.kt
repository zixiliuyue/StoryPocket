package com.storypocket.app.ui.screens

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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.storypocket.app.data.AppStore
import com.storypocket.app.data.Books
import com.storypocket.app.data.ReadLanguage
import com.storypocket.app.data.VoicePreset
import com.storypocket.app.tts.StoryTts
import kotlinx.coroutines.launch
import kotlin.random.Random

/**
 * 家长中心：简单算术题解锁后才能改设置。
 * 每日阅读上限、睡前模式、朗读语音（可试听）、存储信息。
 */
@Composable
fun ParentScreen(
    store: AppStore,
    tts: StoryTts,
    modifier: Modifier = Modifier
) {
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
            Text("💾 存储信息", fontWeight = FontWeight.Bold)
            Text("内置绘本：${Books.ALL_BOOKS.size} 本，共 ${Books.ALL_BOOKS.sumOf { it.pages.size }} 页")
            Text("朗读音频：系统自带 TextToSpeech，不下载、不占额外空间")
            Text("应用版本：1.0.0 · 完全离线，无账号、无广告")
            Spacer(Modifier.height(16.dp))
            Button(onClick = { unlocked = false }) { Text("锁定家长中心") }
        }
    }
}
