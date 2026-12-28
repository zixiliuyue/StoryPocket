package com.storypocket.app.data

import android.content.Context
import android.media.MediaPlayer
import java.io.File
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/** 解析后的家长录音条目，向界面屏蔽文件名里的原始时间戳后缀。 */
data class RecordingItem(
    val file: File,
    val displayTitle: String,
    val timeLabel: String
)

/**
 * 家长录音列表扫描、命名解析与安全播放器封装。
 * 家长中心与儿童端“我的”共用同一套逻辑，避免重复写 MediaPlayer 生命周期代码。
 */
object RecordingUtils {

    private val TIME_FORMATTER: DateTimeFormatter =
        DateTimeFormatter.ofPattern("MM-dd HH:mm").withZone(ZoneId.systemDefault())

    /** 列出有效录音文件（过滤 0 字节损坏文件），按录制时间倒序排列。 */
    fun listRecordings(context: Context): List<RecordingItem> {
        val dir = File(context.filesDir, "recordings")
        if (!dir.exists()) return emptyList()
        return dir.listFiles()
            ?.filter { it.isFile && it.length() > 0L }
            ?.sortedByDescending { it.lastModified() }
            ?.map { parseRecordingItem(it) }
            ?: emptyList()
    }

    /** 解析文件名 `rec_<标题>_<时间戳>.(m4a|3gp)`，兼容旧版录音命名。 */
    internal fun parseRecordingItem(file: File): RecordingItem {
        val raw = file.nameWithoutExtension.removePrefix("rec_")
        val lastUnderscore = raw.lastIndexOf('_')
        val millis = if (lastUnderscore >= 0) raw.substring(lastUnderscore + 1).toLongOrNull() else null
        val titlePart = if (millis != null) raw.substring(0, lastUnderscore) else raw
        val displayTitle = titlePart.ifBlank { "给宝贝的故事" }
        val timeMs = millis ?: file.lastModified()
        val timeLabel = if (timeMs > 0L) TIME_FORMATTER.format(Instant.ofEpochMilli(timeMs)) else ""
        return RecordingItem(file = file, displayTitle = displayTitle, timeLabel = timeLabel)
    }

    /** 安全播放录音：改用异步 prepareAsync 并绑定错误监听，避免主线程卡顿或坏文件崩溃。 */
    fun playAsync(
        file: File,
        onStart: (MediaPlayer) -> Unit,
        onFinished: () -> Unit,
        onError: (String) -> Unit
    ) {
        val mp = MediaPlayer()
        try {
            mp.setDataSource(file.absolutePath)
            mp.setOnPreparedListener { player ->
                runCatching {
                    player.start()
                    onStart(player)
                }.onFailure { err ->
                    runCatching { player.release() }
                    onError(err.message ?: "播放启动失败")
                }
            }
            mp.setOnCompletionListener { player ->
                runCatching { player.release() }
                onFinished()
            }
            mp.setOnErrorListener { player, _, _ ->
                runCatching { player.release() }
                onError("音频文件无法播放，可能已损坏")
                true
            }
            mp.prepareAsync()
        } catch (e: Exception) {
            runCatching { mp.release() }
            onError(e.message ?: "无法读取音频文件")
        }
    }
}
