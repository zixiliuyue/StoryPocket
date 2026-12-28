package com.storypocket.app.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** 验证内置绘本数据完整性、多主题筛选、导入 JSON 编解码兼容与搜索能力。 */
class BooksTest {

    @Test
    fun builtinBooks_haveExpectedCountsAndUniqueIds() {
        assertEquals(42, Books.ALL_BOOKS.size)
        assertEquals(370, Books.ALL_BOOKS.sumOf { it.pages.size })
        assertEquals(Books.ALL_BOOKS.size, Books.ALL_BOOKS.map { it.id }.toSet().size)

        Books.ALL_BOOKS.forEach { book ->
            assertTrue("Book ${book.id} should have 7..9 pages", book.pages.size in 7..9)
            assertTrue("Book ${book.id} should have non-empty themes", book.themes.isNotEmpty())
            book.pages.forEachIndexed { idx, page ->
                assertTrue("${book.id} page $idx zh blank", page.textZh.isNotBlank())
                assertTrue("${book.id} page $idx en blank", page.textEn.isNotBlank())
                assertTrue("${book.id} page $idx emoji blank", page.emoji.isNotBlank())
            }
        }
    }

    @Test
    fun everyDefinedTheme_hasAtLeastOneBuiltinBook() {
        Theme.entries.forEach { theme ->
            val matched = Books.ALL_BOOKS.count { theme in it.themes }
            assertTrue("Theme $theme should match at least 1 book", matched > 0)
        }
    }

    @Test
    fun parseImported_andToJson_roundTripWithMultiThemesAndLegacySingleTheme() {
        val custom = Book(
            id = "my-1001",
            titleZh = "周末去公园",
            titleEn = "Park Weekend",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.NATURE, Theme.ANIMAL),
            emoji = "📖",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("第一页", "Page 1", "🖼️", "/data/user/0/app/files/my_books/my-1001/page1.jpg")
            )
        )
        val json = Books.toJson(listOf(custom))
        val parsed = Books.parseImported(json)
        assertEquals(1, parsed.size)
        assertEquals(setOf(Theme.NATURE, Theme.ANIMAL), parsed[0].themes)
        assertEquals("/data/user/0/app/files/my_books/my-1001/page1.jpg", parsed[0].pages[0].imageUri)

        // 兼容老版本只有单字段 "theme"、没有 "themes" 数组的持久化数据
        val legacyJson = """
            [{"id":"my-legacy","titleZh":"老绘本","titleEn":"Legacy","age":"AGE_0_3","theme":"BEDTIME","emoji":"📖","color":4294959084,"pages":[{"zh":"晚安","en":"Good night","emoji":"🌙"}]}]
        """.trimIndent()
        val legacyParsed = Books.parseImported(legacyJson)
        assertEquals(1, legacyParsed.size)
        assertEquals(setOf(Theme.BEDTIME), legacyParsed[0].themes)
        assertEquals(AgeGroup.AGE_0_3, legacyParsed[0].ageGroup)
    }

    @Test
    fun parseImported_handlesMalformedJsonGracefully() {
        assertTrue(Books.parseImported("not-json").isEmpty())
        assertTrue(Books.parseImported("[]").isEmpty())
    }

    @Test
    fun search_matchesZhAndEnTitlesAndImportedBooks() {
        val imported = listOf(
            Book("my-1", "恐龙历险记", "Dino Adventure", AgeGroup.AGE_4_6, Theme.SCIENCE, "🦕", 0xFFFFE3EC, listOf(Page("a", "b", "🦕")))
        )
        assertEquals(43, Books.search("   ", imported).size)
        assertTrue(Books.search("月亮", imported).any { it.id == "rabbit-moon" })
        assertTrue(Books.search("dino", imported).any { it.id == "my-1" })
        assertNotNull(Books.byId("my-1", imported))
        assertNull(Books.byId("missing-id", imported))
    }
}
