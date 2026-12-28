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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "storypocket")

/**
 * 全部持久化：收藏、阅读进度、最近读过、设置。DataStore，无需账号。
 *
 * 最近读过存为逗号分隔的书 id（最新在前，最多 10 本）；
 * 每本书的进度存为 "bookId:页码"。
 */
class AppStore(private val context: Context) {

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
        val TODAY_DATE = stringPreferencesKey("today_date")
    }

    val favorites: Flow<Set<String>> =
        context.dataStore.data.map { it[Keys.FAVORITES] ?: emptySet() }

    val recentIds: Flow<List<String>> =
        context.dataStore.data.map {
            it[Keys.RECENT]?.split(",")?.filter { id -> id.isNotBlank() } ?: emptyList()
        }

    val progress: Flow<Map<String, Int>> =
        context.dataStore.data.map {
            (it[Keys.PROGRESS] ?: emptySet()).mapNotNull { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) parts[0] to (parts[1].toIntOrNull() ?: 0) else null
            }.toMap()
        }

    val lastBookId: Flow<String?> =
        context.dataStore.data.map { it[Keys.LAST_BOOK] }

    val lastPage: Flow<Int> =
        context.dataStore.data.map { it[Keys.LAST_PAGE] ?: 0 }

    val fontScale: Flow<Float> =
        context.dataStore.data.map { it[Keys.FONT_SCALE] ?: 1.0f }

    val nightMode: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.NIGHT_MODE] ?: false }

    val bedtimeMode: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.BEDTIME_MODE] ?: false }

    val dailyLimitMin: Flow<Int> =
        context.dataStore.data.map { it[Keys.DAILY_LIMIT_MIN] ?: 0 }

    val voiceId: Flow<String> =
        context.dataStore.data.map { it[Keys.VOICE_ID] ?: VoicePreset.DEFAULT.id }

    val readLanguage: Flow<String> =
        context.dataStore.data.map { it[Keys.READ_LANGUAGE] ?: ReadLanguage.CHINESE.code }

    val todayMinutes: Flow<Int> =
        context.dataStore.data.map { it[Keys.TODAY_MINUTES] ?: 0 }

    suspend fun toggleFavorite(bookId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] =
                if (bookId in current) current - bookId else current + bookId
        }
    }

    /** 打开一本书时调用：记进度、记最近读过、记“接着读”。 */
    suspend fun saveProgress(bookId: String, page: Int) {
        context.dataStore.edit { prefs ->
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
        context.dataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.8f, 1.6f) }
    }

    suspend fun setNightMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NIGHT_MODE] = enabled }
    }

    suspend fun setBedtimeMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.BEDTIME_MODE] = enabled }
    }

    suspend fun setDailyLimitMin(minutes: Int) {
        context.dataStore.edit { it[Keys.DAILY_LIMIT_MIN] = minutes }
    }

    suspend fun setVoiceId(id: String) {
        context.dataStore.edit { it[Keys.VOICE_ID] = id }
    }

    suspend fun setReadLanguage(code: String) {
        context.dataStore.edit { it[Keys.READ_LANGUAGE] = code }
    }

    /** 阅读时长按自然日累计；跨天自动清零。 */
    suspend fun addTodayMinutes(minutes: Int, today: String) {
        context.dataStore.edit { prefs ->
            if (prefs[Keys.TODAY_DATE] != today) {
                prefs[Keys.TODAY_DATE] = today
                prefs[Keys.TODAY_MINUTES] = minutes
            } else {
                prefs[Keys.TODAY_MINUTES] = (prefs[Keys.TODAY_MINUTES] ?: 0) + minutes
            }
        }
    }
}
