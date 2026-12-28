package com.storypocket.app.data

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** 验证家长录音文件名解析对新旧格式的兼容性。 */
class RecordingUtilsTest {

    @Test
    fun parseRecordingItem_stripsPrefixAndEpochMillis() {
        val item = RecordingUtils.parseRecordingItem(File("rec_妈妈讲小兔子_1735368000000.m4a"))
        assertEquals("妈妈讲小兔子", item.displayTitle)
        assertTrue(item.timeLabel.matches(Regex("\\d{2}-\\d{2} \\d{2}:\\d{2}")))
    }

    @Test
    fun parseRecordingItem_handlesLegacy3gpAndBlankTitle() {
        val legacy = RecordingUtils.parseRecordingItem(File("rec_story_1735368000000.3gp"))
        assertEquals("story", legacy.displayTitle)

        val fallback = RecordingUtils.parseRecordingItem(File("rec__1735368000000.m4a"))
        assertEquals("给宝贝的故事", fallback.displayTitle)
    }
}
