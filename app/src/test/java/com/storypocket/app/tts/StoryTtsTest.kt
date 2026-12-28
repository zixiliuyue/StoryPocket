package com.storypocket.app.tts

import com.storypocket.app.data.Books
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** 验证 TTS 分句队列切分与会话级 utteranceId 解析的边界行为。 */
class StoryTtsTest {

    @Test
    fun splitSentencesForTts_handlesEllipsisDashesQuotesAndAllBuiltinBooks() {
        val sample = "一个，两个，三个……一共十个！呜——“我做到了！”"
        val chunks = StoryTts.splitSentencesForTts(sample)
        assertEquals(listOf("一个，两个，三个，一共十个！", "呜，我做到了！"), chunks)

        // 全量 42 本 370 页内置中英文均不得拆出空句，也不能漏掉可朗读正文
        Books.ALL_BOOKS.forEach { book ->
            book.pages.forEachIndexed { idx, page ->
                val zhChunks = StoryTts.splitSentencesForTts(page.textZh)
                val enChunks = StoryTts.splitSentencesForTts(page.textEn)
                assertTrue("${book.id} p$idx zh empty", zhChunks.isNotEmpty())
                assertTrue("${book.id} p$idx en empty", enChunks.isNotEmpty())
                zhChunks.forEach { chunk ->
                    assertTrue("${book.id} p$idx zh chunk too long: $chunk", chunk.length <= 80)
                    assertTrue(chunk.any { it.isLetterOrDigit() })
                }
                enChunks.forEach { chunk ->
                    assertTrue("${book.id} p$idx en chunk too long (${chunk.length}): $chunk", chunk.length <= 120)
                    assertTrue(chunk.any { it.isLetterOrDigit() })
                }
            }
        }
    }

    @Test
    fun splitSentencesForTts_handlesBlankAndLongUnpunctuatedClause() {
        assertTrue(StoryTts.splitSentencesForTts("   ").isEmpty())
        val longClause = "这是一个很长很长的故事句子中间有很多逗号用于测试超长句拆分，比如第一段停顿在这里继续说下去，然后第二段停顿在这里也继续说下去，第三段还要继续讲下去直到这里结束。"
        val chunks = StoryTts.splitSentencesForTts(longClause)
        assertTrue("Expected >= 2 chunks for ${longClause.length} chars, got $chunks", chunks.size >= 2)
    }

    @Test
    fun utteranceId_roundTripAndInvalidFormats() {
        val pageId = StoryTts.formatUtteranceId(isPage = true, sessionId = 42L, index = 2)
        assertEquals(ParsedUtterance(isPage = true, sessionId = 42L, index = 2), StoryTts.parseUtteranceId(pageId))

        val hotspotId = StoryTts.formatUtteranceId(isPage = false, sessionId = 99L, index = 0)
        assertNotNull(StoryTts.parseUtteranceId(hotspotId))
        assertEquals(ParsedUtterance(isPage = false, sessionId = 99L, index = 0), StoryTts.parseUtteranceId(hotspotId))

        assertNull(StoryTts.parseUtteranceId(null))
        assertNull(StoryTts.parseUtteranceId("legacy-id"))
        assertNull(StoryTts.parseUtteranceId("unknown:1:0"))
    }
}
