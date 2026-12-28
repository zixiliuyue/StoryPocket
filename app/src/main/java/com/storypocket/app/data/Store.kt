package com.storypocket.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.time.Clock
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "storypocket")

/**
 * 聚合快照：让界面一次订阅全部持久化状态，既能降低多次 collectAsState 带来的重组开销，
 * 也能明确区分“DataStore 首帧尚未加载（null）”和“真实空数据”，防止首帧覆盖旧阅读进度。
 */
data class StoreSnapshot(
    val favorites: Set<String>,
    val recentIds: List<String>,
    val progress: Map<String, Int>,
    val lastBookId: String?,
    val lastPage: Int,
    val fontScale: Float,
    val nightMode: Boolean,
    val bedtimeMode: Boolean,
    val dailyLimitMin: Int,
    val voiceId: String,
    val readLanguage: String,
    val todayMinutes: Int,
    val bookmarks: Set<String>,
    val stars: Set<String>,
    val streakDays: Int,
    val lastReadDate: String?,
    val importedJson: String
)

/**
 * 全部持久化：收藏、阅读进度、最近读过、设置。DataStore，无需账号。
 *
 * 最近读过存为逗号分隔的书 id（最新在前，最多 10 本）；
 * 每本书的进度存为 "bookId:页码"。
 */
class AppStore private constructor(
    private val dataStore: DataStore<Preferences>,
    private val clock: Clock
) {
    constructor(context: Context, clock: Clock = Clock.systemDefaultZone()) : this(
        dataStore = context.applicationContext.dataStore,
        clock = clock
    )

    companion object {
        /** 测试专用构造入口：允许注入临时目录 DataStore 与可控时钟，不依赖 Android Context。 */
        internal fun createForTest(
            dataStore: DataStore<Preferences>,
            clock: Clock = Clock.systemDefaultZone()
        ): AppStore = AppStore(dataStore, clock)
    }

    private object Keys {
        val FAVORITES = stringSetPreferencesKey("favorites")
        val RECENT = stringPreferencesKey("recent_ids")
        val PROGRESS = stringSetPreferencesKey("progress") // "bookId:page"
        val LAST_BOOK = stringPreferencesKey("last_book_id")
        val LAST_PAGE = intPreferencesKey("last_page")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val NIGHT_MODE = booleanPreferencesKey("night_mode")
        val BEDTIME_MODE = booleanPreferencesKey("bedtime_mode")
        val DAILY_LIMIT_MIN = intPreferencesKey("daily_limit_min") // 0 = 不限
        val VOICE_ID = stringPreferencesKey("voice_id")
        val READ_LANGUAGE = stringPreferencesKey("read_language") // "zh" / "en"
        val TODAY_MINUTES = intPreferencesKey("today_minutes")
        val TODAY_SECONDS = intPreferencesKey("today_seconds")
        val TODAY_DATE = stringPreferencesKey("today_date")
        val BOOKMARKS = stringSetPreferencesKey("bookmarks") // "bookId:page"
        val STARS = stringSetPreferencesKey("stars") // 读完的书 id，一本一颗星
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_READ_DATE = stringPreferencesKey("last_read_date")
        val IMPORTED_JSON = stringPreferencesKey("imported_books_json")
    }

    /** 统一状态快照流：单次监听覆盖全量配置，跨天时今日阅读时长自动按 0 返回。 */
    val snapshot: Flow<StoreSnapshot> = dataStore.data.map { prefs ->
        val today = LocalDate.now(clock).toString()
        val effectiveMinutes =
            if (prefs[Keys.TODAY_DATE] == today) (prefs[Keys.TODAY_MINUTES] ?: 0) else 0
        StoreSnapshot(
            favorites = prefs[Keys.FAVORITES] ?: emptySet(),
            recentIds = prefs[Keys.RECENT]?.split(",")?.filter { it.isNotBlank() } ?: emptyList(),
            progress = parseProgressMap(prefs[Keys.PROGRESS]),
            lastBookId = prefs[Keys.LAST_BOOK],
            lastPage = prefs[Keys.LAST_PAGE] ?: 0,
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            nightMode = prefs[Keys.NIGHT_MODE] ?: false,
            bedtimeMode = prefs[Keys.BEDTIME_MODE] ?: false,
            dailyLimitMin = prefs[Keys.DAILY_LIMIT_MIN] ?: 0,
            voiceId = prefs[Keys.VOICE_ID] ?: VoicePreset.DEFAULT.id,
            readLanguage = prefs[Keys.READ_LANGUAGE] ?: ReadLanguage.CHINESE.code,
            todayMinutes = effectiveMinutes,
            bookmarks = prefs[Keys.BOOKMARKS] ?: emptySet(),
            stars = prefs[Keys.STARS] ?: emptySet(),
            streakDays = prefs[Keys.STREAK_DAYS] ?: 0,
            lastReadDate = prefs[Keys.LAST_READ_DATE],
            importedJson = prefs[Keys.IMPORTED_JSON] ?: "[]"
        )
    }

    val favorites: Flow<Set<String>> = snapshot.map { it.favorites }
    val recentIds: Flow<List<String>> = snapshot.map { it.recentIds }
    val progress: Flow<Map<String, Int>> = snapshot.map { it.progress }
    val lastBookId: Flow<String?> = snapshot.map { it.lastBookId }
    val lastPage: Flow<Int> = snapshot.map { it.lastPage }
    val fontScale: Flow<Float> = snapshot.map { it.fontScale }
    val nightMode: Flow<Boolean> = snapshot.map { it.nightMode }
    val bedtimeMode: Flow<Boolean> = snapshot.map { it.bedtimeMode }
    val dailyLimitMin: Flow<Int> = snapshot.map { it.dailyLimitMin }
    val voiceId: Flow<String> = snapshot.map { it.voiceId }
    val readLanguage: Flow<String> = snapshot.map { it.readLanguage }
    val todayMinutes: Flow<Int> = snapshot.map { it.todayMinutes }
    val bookmarks: Flow<Set<String>> = snapshot.map { it.bookmarks }
    val stars: Flow<Set<String>> = snapshot.map { it.stars }
    val streakDays: Flow<Int> = snapshot.map { it.streakDays }
    val lastReadDate: Flow<String?> = snapshot.map { it.lastReadDate }
    val importedJson: Flow<String> = snapshot.map { it.importedJson }

    private fun parseProgressMap(entries: Set<String>?): Map<String, Int> =
        (entries ?: emptySet()).mapNotNull { entry ->
            val sep = entry.lastIndexOf(':')
            if (sep <= 0 || sep >= entry.length - 1) null
            else {
                val id = entry.substring(0, sep)
                val page = entry.substring(sep + 1).toIntOrNull() ?: 0
                id to page
            }
        }.toMap()

    suspend fun toggleFavorite(bookId: String) {
        dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] =
                if (bookId in current) current - bookId else current + bookId
        }
    }

    /** 打开或翻动一本书时调用：记进度、记最近读过、记“接着读”。 */
    suspend fun saveProgress(bookId: String, page: Int) {
        dataStore.edit { prefs ->
            val current = prefs[Keys.PROGRESS] ?: emptySet()
            val updated = current.filterNot { it.startsWith("$bookId:") }.toSet() + "$bookId:$page"
            prefs[Keys.PROGRESS] = updated
            prefs[Keys.LAST_BOOK] = bookId
            prefs[Keys.LAST_PAGE] = page
            val recent = (listOf(bookId) + (prefs[Keys.RECENT]?.split(",").orEmpty()))
                .filter { it.isNotBlank() }.distinct().take(10)
            prefs[Keys.RECENT] = recent.joinToString(",")
        }
    }

    suspend fun setFontScale(scale: Float) {
        dataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.8f, 1.6f) }
    }

    suspend fun setNightMode(enabled: Boolean) {
        dataStore.edit { it[Keys.NIGHT_MODE] = enabled }
    }

    suspend fun setBedtimeMode(enabled: Boolean) {
        dataStore.edit { it[Keys.BEDTIME_MODE] = enabled }
    }

    suspend fun setDailyLimitMin(minutes: Int) {
        dataStore.edit { it[Keys.DAILY_LIMIT_MIN] = minutes }
    }

    suspend fun setVoiceId(id: String) {
        dataStore.edit { it[Keys.VOICE_ID] = id }
    }

    suspend fun setReadLanguage(code: String) {
        dataStore.edit { it[Keys.READ_LANGUAGE] = code }
    }

    /**
     * 按秒累加今日阅读时长，每满 60 秒进位为分钟并记录连续阅读天数；
     * 跨天自动清零重算，避免短时进出书籍无法累计时长。
     */
    suspend fun addTodaySeconds(
        seconds: Int,
        today: String = LocalDate.now(clock).toString(),
        yesterday: String = LocalDate.now(clock).minusDays(1).toString()
    ) {
        if (seconds <= 0) return
        dataStore.edit { prefs ->
            val sameDay = prefs[Keys.TODAY_DATE] == today
            val prevSeconds = if (sameDay) (prefs[Keys.TODAY_SECONDS] ?: 0) else 0
            val prevMinutes = if (sameDay) (prefs[Keys.TODAY_MINUTES] ?: 0) else 0
            val totalSeconds = prevSeconds + seconds
            val newMinutes = prevMinutes + (totalSeconds / 60)
            prefs[Keys.TODAY_DATE] = today
            prefs[Keys.TODAY_MINUTES] = newMinutes
            prefs[Keys.TODAY_SECONDS] = totalSeconds % 60
            // 一旦当天产生有效分钟数或累计满半分钟，顺带更新连续阅读天数
            if (newMinutes > 0 || totalSeconds >= 30) {
                val last = prefs[Keys.LAST_READ_DATE]
                if (last != today) {
                    prefs[Keys.LAST_READ_DATE] = today
                    prefs[Keys.STREAK_DAYS] =
                        if (last == yesterday) (prefs[Keys.STREAK_DAYS] ?: 0) + 1 else 1
                }
            }
        }
    }

    /** 阅读时长按自然日累计（分钟入口）；跨天自动清零。 */
    suspend fun addTodayMinutes(minutes: Int, today: String = LocalDate.now(clock).toString()) {
        if (minutes <= 0) return
        val todayDate = runCatching { LocalDate.parse(today) }.getOrNull() ?: LocalDate.now(clock)
        addTodaySeconds(minutes * 60, today, todayDate.minusDays(1).toString())
    }

    /** 长按一页：加书签 / 取消书签。返回操作后该页是否处于已加书签状态，避免界面竞态判断出错。 */
    suspend fun toggleBookmark(bookId: String, page: Int): Boolean {
        val entry = "$bookId:$page"
        var bookmarked = false
        dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKS] ?: emptySet()
            if (entry in current) {
                prefs[Keys.BOOKMARKS] = current - entry
                bookmarked = false
            } else {
                prefs[Keys.BOOKMARKS] = current + entry
                bookmarked = true
            }
        }
        return bookmarked
    }

    /** 读完一本的最后一页：奖励一颗星。返回本次是否新得一颗星。 */
    suspend fun awardStar(bookId: String): Boolean {
        var awarded = false
        dataStore.edit { prefs ->
            val current = prefs[Keys.STARS] ?: emptySet()
            if (bookId !in current) {
                prefs[Keys.STARS] = current + bookId
                awarded = true
            }
        }
        return awarded
    }

    /**
     * 今天读过书就记一天：昨天也读过则连续天数 +1，否则从 1 重新开始；
     * 同一天多次调用只记一次。
     */
    suspend fun recordReadingDay(today: String, yesterday: String) {
        dataStore.edit { prefs ->
            val last = prefs[Keys.LAST_READ_DATE]
            if (last == today) return@edit
            prefs[Keys.LAST_READ_DATE] = today
            prefs[Keys.STREAK_DAYS] =
                if (last == yesterday) (prefs[Keys.STREAK_DAYS] ?: 0) + 1 else 1
        }
    }

    suspend fun setImportedJson(json: String) {
        dataStore.edit { it[Keys.IMPORTED_JSON] = json }
    }

    /** 原子性更新已导入绘本列表，避免并发读写时覆盖最新修改。 */
    suspend fun updateImportedBooks(transform: (List<Book>) -> List<Book>) {
        dataStore.edit { prefs ->
            val current = Books.parseImported(prefs[Keys.IMPORTED_JSON] ?: "[]")
            prefs[Keys.IMPORTED_JSON] = Books.toJson(transform(current))
        }
    }

    /** 删除导入绘本时清理其关联的收藏、进度、书签、星星与“接着读”记录，防止统计残留。 */
    suspend fun cleanupBookData(bookId: String) {
        dataStore.edit { prefs ->
            prefs[Keys.FAVORITES] = (prefs[Keys.FAVORITES] ?: emptySet()) - bookId
            prefs[Keys.STARS] = (prefs[Keys.STARS] ?: emptySet()) - bookId
            prefs[Keys.PROGRESS] = (prefs[Keys.PROGRESS] ?: emptySet())
                .filterNot { it.startsWith("$bookId:") }.toSet()
            prefs[Keys.BOOKMARKS] = (prefs[Keys.BOOKMARKS] ?: emptySet())
                .filterNot { it.startsWith("$bookId:") }.toSet()
            val recent = (prefs[Keys.RECENT]?.split(",").orEmpty())
                .filter { it.isNotBlank() && it != bookId }
            prefs[Keys.RECENT] = recent.joinToString(",")
            if (prefs[Keys.LAST_BOOK] == bookId) {
                prefs.remove(Keys.LAST_BOOK)
                prefs.remove(Keys.LAST_PAGE)
            }
        }
    }
}
