package com.storypocket.app.data

/** 年龄段，与书架筛选一一对应。 */
enum class AgeGroup(val labelZh: String, val labelEn: String) {
    AGE_0_3("0-3岁", "Ages 0-3"),
    AGE_4_6("4-6岁", "Ages 4-6"),
    AGE_6_9("6-9岁", "Ages 6-9")
}

/** 主题。新增主题只需在这里加一项，书架会自动出现。 */
enum class Theme(val labelZh: String, val labelEn: String) {
    ANIMAL("动物", "Animals"),
    BEDTIME("睡前", "Bedtime"),
    COURAGE("勇气", "Courage"),
    FRIENDSHIP("友情", "Friendship"),
    HABIT("习惯", "Habits"),
    EXPLORATION("探索", "Exploration"),
    SCIENCE("科普", "Science"),
    NATURE("自然", "Nature")
}

/** 绘本的一页。插图用 emoji + 配色占位，方便离线内置、无需图片资源。 */
data class Page(
    val textZh: String,
    val textEn: String,
    /** 每页的插画 emoji，例如 "🌙"。 */
    val emoji: String
)

/** 一本绘本。加新书只需在 Books.kt 的 ALL_BOOKS 里追加一个 Book。 */
data class Book(
    val id: String,
    val titleZh: String,
    val titleEn: String,
    val ageGroup: AgeGroup,
    val theme: Theme,
    /** 书架封面的 emoji。 */
    val emoji: String,
    /** 封面 / 插画区的配色（ARGB）。 */
    val color: Long,
    val pages: List<Page>
) {
    fun title(isEnglish: Boolean): String = if (isEnglish) titleEn else titleZh
}

/** 朗读语言。 */
enum class ReadLanguage(val code: String) {
    CHINESE("zh"),
    ENGLISH("en")
}

/**
 * 朗读语音：全部是系统 TextToSpeech 的离线预设（pitch / rate），
 * 不依赖网络语音服务，换设备也一样可用。
 */
enum class VoicePreset(
    val id: String,
    val labelZh: String,
    val labelEn: String,
    val pitch: Float,
    val rate: Float
) {
    GENTLE("gentle", "轻柔活泼", "Gentle & Lively", 1.25f, 0.95f),
    WARM("warm", "温暖姐姐", "Warm Sister", 1.10f, 0.90f),
    BROTHER("brother", "温柔哥哥", "Gentle Brother", 0.85f, 0.95f),
    BEDTIME("bedtime", "睡前轻声", "Bedtime Soft", 1.00f, 0.75f);

    companion object {
        val DEFAULT = GENTLE
        fun fromId(id: String?): VoicePreset =
            entries.firstOrNull { it.id == id } ?: DEFAULT
    }
}
