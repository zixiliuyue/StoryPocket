package com.storypocket.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** 验证点读热点映射覆盖率与语音预设回退逻辑。 */
class ModelsTest {

    @Test
    fun allBuiltinPageAndCoverEmojis_haveExplicitLabels() {
        val allEmojis = Books.ALL_BOOKS.flatMap { book ->
            listOf(book.emoji) + book.pages.map { it.emoji }
        }.toSet()

        assertTrue(allEmojis.isNotEmpty())
        allEmojis.forEach { emoji ->
            val (zh, en) = labelForEmoji(emoji)
            if (emoji != "🖼️") {
                assertNotEquals("Emoji $emoji fell back to generic zh label", "图画", zh)
                assertNotEquals("Emoji $emoji fell back to generic en label", "Picture", en)
            }
        }
    }

    @Test
    fun hotspotsFor_deduplicatesMatchingEmojis() {
        val book = Books.ALL_BOOKS.first { it.id == "rocket-moon" }
        // 第 1 页插画 emoji 和封面 emoji 都是 🚀，应去重只保留 2 个热点
        val hotspots = hotspotsFor(book.pages.first(), book)
        assertEquals(2, hotspots.size)
        assertEquals(hotspots.size, hotspots.map { it.emoji }.toSet().size)
    }

    @Test
    fun voicePreset_fromIdFallsBackToDefault() {
        assertEquals(VoicePreset.BEDTIME, VoicePreset.fromId("bedtime"))
        assertEquals(VoicePreset.DEFAULT, VoicePreset.fromId(null))
        assertEquals(VoicePreset.DEFAULT, VoicePreset.fromId("unknown-id"))
    }
}
