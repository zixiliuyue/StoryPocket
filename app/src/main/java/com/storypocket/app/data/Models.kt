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
    NATURE("自然", "Nature"),
    MATH("数学启蒙", "Math"),
    EMOTIONS("情绪管理", "Emotions"),
    SAFETY("安全", "Safety"),
    FESTIVAL("节日", "Festivals")
}

/** 点读热点：插画区里可点的小物件，点一下会用 TTS 读出它的中英文名字并弹一下。 */
data class Hotspot(
    val labelZh: String,
    val labelEn: String,
    val emoji: String
)

/**
 * 按页生成点读热点：本页插画 emoji + 本书封面 emoji + 一个与主题相关的小物件。
 * 所有内置书和导入书都适用，无需在数据里逐页写热点。
 */
fun hotspotsFor(page: Page, book: Book): List<Hotspot> {
    val themeHotspot = when (book.theme) {
        Theme.ANIMAL -> Hotspot("小动物", "Animal", "🐾")
        Theme.BEDTIME -> Hotspot("月亮", "Moon", "🌙")
        Theme.COURAGE -> Hotspot("星星", "Star", "⭐")
        Theme.FRIENDSHIP -> Hotspot("好朋友", "Friend", "🤝")
        Theme.HABIT -> Hotspot("小牙刷", "Toothbrush", "🪥")
        Theme.EXPLORATION -> Hotspot("望远镜", "Telescope", "🔭")
        Theme.SCIENCE -> Hotspot("小实验", "Experiment", "🔬")
        Theme.NATURE -> Hotspot("小叶子", "Leaf", "🍃")
        Theme.MATH -> Hotspot("数字", "Number", "🔢")
        Theme.EMOTIONS -> Hotspot("心情", "Feeling", "💛")
        Theme.SAFETY -> Hotspot("安全", "Safety", "🛡️")
        Theme.FESTIVAL -> Hotspot("节日", "Festival", "🎉")
    }
    val pageHotspot = Hotspot(
        labelZh = pageLabelZh(page.emoji),
        labelEn = pageLabelEn(page.emoji),
        emoji = page.emoji
    )
    val coverHotspot = Hotspot(
        labelZh = book.titleZh,
        labelEn = book.titleEn,
        emoji = book.emoji
    )
    return listOf(pageHotspot, themeHotspot, coverHotspot).distinctBy { it.emoji }
}

private fun pageLabelZh(emoji: String): String = when (emoji) {
    "🌙", "🌕" -> "月亮"
    "✨", "⭐", "🌟", "💫" -> "星星"
    "☁️" -> "云朵"
    "🌈" -> "彩虹"
    "🔥" -> "火焰"
    "🐦" -> "小鸟"
    "🌲", "🌳" -> "大树"
    "🍯" -> "蜂蜜"
    "📦" -> "包裹"
    "🐟" -> "小鱼"
    "🦭" -> "小海豹"
    "🏘️" -> "小镇"
    "🗺️" -> "地图"
    "☔" -> "雨伞"
    "🐿️" -> "小松鼠"
    "🐇" -> "小兔子"
    "🦉" -> "猫头鹰"
    "🪥" -> "牙刷"
    "👾" -> "怪兽"
    "🦷" -> "牙齿"
    "🎶" -> "音乐"
    "🥁" -> "架子鼓"
    "🎺" -> "小号"
    "💡" -> "灯光"
    "💃" -> "跳舞"
    "🚀" -> "火箭"
    "🚩" -> "旗子"
    "🌍" -> "地球"
    "❓" -> "问号"
    "🪸" -> "珊瑚"
    "🌊" -> "海浪"
    "🐠" -> "小鱼"
    "🌰" -> "种子"
    "🌧️" -> "雨"
    "☀️" -> "太阳"
    "🚂" -> "小火车"
    "⛰️" -> "大山"
    "🌼" -> "小花"
    "🖼️" -> "图画"
    else -> "图画"
}

private fun pageLabelEn(emoji: String): String = when (emoji) {
    "🌙", "🌕" -> "Moon"
    "✨", "⭐", "🌟", "💫" -> "Star"
    "☁️" -> "Cloud"
    "🌈" -> "Rainbow"
    "🔥" -> "Fire"
    "🐦" -> "Bird"
    "🌲", "🌳" -> "Tree"
    "🍯" -> "Honey"
    "📦" -> "Parcel"
    "🐟" -> "Fish"
    "🦭" -> "Seal"
    "🏘️" -> "Town"
    "🗺️" -> "Map"
    "☔" -> "Umbrella"
    "🐿️" -> "Squirrel"
    "🐇" -> "Rabbit"
    "🦉" -> "Owl"
    "🪥" -> "Toothbrush"
    "👾" -> "Monster"
    "🦷" -> "Tooth"
    "🎶" -> "Music"
    "🥁" -> "Drum"
    "🎺" -> "Trumpet"
    "💡" -> "Light"
    "💃" -> "Dance"
    "🚀" -> "Rocket"
    "🚩" -> "Flag"
    "🌍" -> "Earth"
    "❓" -> "Question"
    "🪸" -> "Coral"
    "🌊" -> "Wave"
    "🐠" -> "Fish"
    "🌰" -> "Seed"
    "🌧️" -> "Rain"
    "☀️" -> "Sun"
    "🚂" -> "Train"
    "⛰️" -> "Mountain"
    "🌼" -> "Flower"
    "🖼️" -> "Picture"
    else -> "Picture"
}

/** 绘本的一页。插图用 emoji + 配色占位，方便离线内置、无需图片资源。 */
data class Page(
    val textZh: String,
    val textEn: String,
    /** 每页的插画 emoji，例如 "🌙"。 */
    val emoji: String,
    /** 家长导入的绘本：本页图片在本机私有目录的绝对路径；内置书为 null。 */
    val imageUri: String? = null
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
