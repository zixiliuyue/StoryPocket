package com.storypocket.app.data

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/** 使用临时目录 DataStore + 可控时钟验证 AppStore 的持久化与跨天边界逻辑。 */
class AppStoreTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private class MutableClock(initialInstant: Instant) : Clock() {
        private var current = initialInstant
        private val zone = ZoneId.of("Asia/Shanghai")
        override fun getZone(): ZoneId = zone
        override fun withZone(zone: ZoneId): Clock = this
        override fun instant(): Instant = current
        fun advanceDays(days: Long) {
            current = current.plusSeconds(days * 86_400L)
        }
    }

    @Test
    fun todayMinutes_resetsAutomaticallyAcrossMidnightBeforeNewWrites() = runTest {
        val clock = MutableClock(Instant.parse("2026-12-28T12:00:00Z"))
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = { tempFolder.newFile("store_day.preferences_pb") }
        )
        val store = AppStore.createForTest(dataStore, clock)

        // 分两次短阅读（35s + 30s），应进位为 1 分钟，并记连续阅读 1 天
        store.addTodaySeconds(35)
        assertEquals(0, store.todayMinutes.first())
        store.addTodaySeconds(30)
        assertEquals(1, store.todayMinutes.first())
        assertEquals(1, store.streakDays.first())

        // 切到次日但尚未发生任何写入：todayMinutes 必须立刻返回 0，不能残留昨日时长
        clock.advanceDays(1)
        assertEquals(0, store.todayMinutes.first())

        // 次日继续读满 1 分钟：连续阅读天数应递增到 2
        store.addTodaySeconds(60)
        assertEquals(1, store.todayMinutes.first())
        assertEquals(2, store.streakDays.first())
    }

    @Test
    fun recordReadingDay_incrementsOnConsecutiveDaysAndResetsAfterGap() = runTest {
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = { tempFolder.newFile("store_streak.preferences_pb") }
        )
        val store = AppStore.createForTest(dataStore)

        val d1 = LocalDate.of(2026, 12, 20)
        val d2 = d1.plusDays(1)
        val d4 = d1.plusDays(3)

        store.recordReadingDay(d1.toString(), d1.minusDays(1).toString())
        assertEquals(1, store.streakDays.first())

        // 同一天重复调用保持幂等
        store.recordReadingDay(d1.toString(), d1.minusDays(1).toString())
        assertEquals(1, store.streakDays.first())

        // 连续第二天阅读递增
        store.recordReadingDay(d2.toString(), d1.toString())
        assertEquals(2, store.streakDays.first())

        // 间断一天后重新从 1 开始
        store.recordReadingDay(d4.toString(), d4.minusDays(1).toString())
        assertEquals(1, store.streakDays.first())
    }

    @Test
    fun toggleBookmark_returnsAccurateStateAndCleanupBookDataRemovesAllTraces() = runTest {
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = { tempFolder.newFile("store_cleanup.preferences_pb") }
        )
        val store = AppStore.createForTest(dataStore)

        store.saveProgress("my-99", 4)
        store.toggleFavorite("my-99")
        store.awardStar("my-99")
        assertTrue(store.toggleBookmark("my-99", 2))
        assertFalse(store.toggleBookmark("my-99", 2))
        assertTrue(store.toggleBookmark("my-99", 3))

        val before = store.snapshot.first()
        assertEquals(4, before.progress["my-99"])
        assertEquals("my-99", before.lastBookId)
        assertTrue("my-99" in before.favorites)
        assertTrue("my-99" in before.stars)
        assertTrue("my-99:3" in before.bookmarks)

        store.cleanupBookData("my-99")

        val after = store.snapshot.first()
        assertNull(after.lastBookId)
        assertFalse("my-99" in after.progress)
        assertFalse("my-99" in after.favorites)
        assertFalse("my-99" in after.stars)
        assertTrue(after.bookmarks.isEmpty())
        assertTrue(after.recentIds.isEmpty())
    }
}
