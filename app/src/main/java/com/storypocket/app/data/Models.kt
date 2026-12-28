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
 * 统一的 emoji 中英文词典，避免 pageLabelZh / pageLabelEn 维护两份映射而漏配。
 * 覆盖 Books.kt 全部内置绘本页与封面插画，新增插画图标时只需在此表补充一项。
 */
private val EMOJI_LABELS: Map<String, Pair<String, String>> = mapOf(
    "⏰" to ("闹钟" to "Alarm Clock"),
    "☀️" to ("太阳" to "Sun"),
    "☁️" to ("云朵" to "Cloud"),
    "☔" to ("雨伞" to "Umbrella"),
    "⚠️" to ("小心" to "Warning"),
    "⚽" to ("小球" to "Ball"),
    "⛰️" to ("大山" to "Mountain"),
    "⛸️" to ("滑冰" to "Skating"),
    "✂️" to ("剪刀" to "Scissors"),
    "✅" to ("打勾" to "Check"),
    "✋" to ("手掌" to "Hand"),
    "✏️" to ("铅笔" to "Pencil"),
    "✨" to ("星星" to "Sparkle"),
    "❄️" to ("雪花" to "Snowflake"),
    "❓" to ("问号" to "Question"),
    "❤️" to ("爱心" to "Heart"),
    "➗" to ("除法" to "Division"),
    "⬛" to ("正方形" to "Square"),
    "⭐" to ("星星" to "Star"),
    "⭕" to ("圆形" to "Circle"),
    "🌇" to ("夕阳" to "Sunset"),
    "🌈" to ("彩虹" to "Rainbow"),
    "🌊" to ("海浪" to "Wave"),
    "🌋" to ("火山" to "Volcano"),
    "🌌" to ("星空" to "Night Sky"),
    "🌍" to ("地球" to "Earth"),
    "🌑" to ("黑夜" to "Dark Night"),
    "🌕" to ("满月" to "Full Moon"),
    "🌙" to ("月亮" to "Moon"),
    "🌟" to ("星星" to "Star"),
    "🌧️" to ("下雨" to "Rain"),
    "🌨️" to ("下雪" to "Snow"),
    "🌩️" to ("雷电" to "Thundercloud"),
    "🌫️" to ("烟雾" to "Smoke"),
    "🌬️" to ("大风" to "Wind"),
    "🌰" to ("种子" to "Seed"),
    "🌱" to ("嫩芽" to "Sprout"),
    "🌲" to ("松树" to "Pine Tree"),
    "🌳" to ("大树" to "Tree"),
    "🌸" to ("花朵" to "Blossom"),
    "🌻" to ("向日葵" to "Sunflower"),
    "🌼" to ("小花" to "Flower"),
    "🍕" to ("披萨" to "Pizza"),
    "🍙" to ("粽子" to "Rice Dumpling"),
    "🍪" to ("饼干" to "Biscuit"),
    "🍬" to ("糖果" to "Candy"),
    "🍯" to ("蜂蜜" to "Honey"),
    "🍰" to ("蛋糕" to "Cake"),
    "🍲" to ("美食" to "Dinner"),
    "🎀" to ("蝴蝶结" to "Ribbon"),
    "🎆" to ("烟花" to "Fireworks"),
    "🎈" to ("气球" to "Balloon"),
    "🎉" to ("庆祝" to "Celebration"),
    "🎒" to ("书包" to "Backpack"),
    "🎣" to ("鱼竿" to "Fishing Pole"),
    "🎤" to ("麦克风" to "Microphone"),
    "🎨" to ("画画" to "Painting"),
    "🎵" to ("音符" to "Music Note"),
    "🎶" to ("音乐" to "Music"),
    "🎺" to ("小号" to "Trumpet"),
    "🏁" to ("终点旗" to "Checkered Flag"),
    "🏃" to ("奔跑" to "Running"),
    "🏆" to ("奖杯" to "Trophy"),
    "🏔️" to ("雪山" to "Snowy Mountain"),
    "🏘️" to ("小镇" to "Town"),
    "🏠" to ("小房子" to "House"),
    "🏡" to ("院子" to "Home"),
    "🏥" to ("医院" to "Hospital"),
    "🏫" to ("学校" to "School"),
    "🏮" to ("灯笼" to "Lantern"),
    "🏰" to ("城堡" to "Castle"),
    "🐇" to ("小兔子" to "Rabbit"),
    "🐈" to ("猫咪" to "Cat"),
    "🐉" to ("龙" to "Dragon"),
    "🐙" to ("章鱼" to "Octopus"),
    "🐝" to ("小蜜蜂" to "Bee"),
    "🐟" to ("小鱼" to "Fish"),
    "🐠" to ("热带鱼" to "Clownfish"),
    "🐢" to ("小乌龟" to "Turtle"),
    "🐦" to ("小鸟" to "Bird"),
    "🐧" to ("小企鹅" to "Penguin"),
    "🐰" to ("小兔子" to "Little Rabbit"),
    "🐱" to ("小猫" to "Kitten"),
    "🐶" to ("小狗" to "Puppy"),
    "🐻" to ("小熊" to "Little Bear"),
    "🐾" to ("小爪印" to "Paw Print"),
    "🐿️" to ("小松鼠" to "Squirrel"),
    "👀" to ("眼睛" to "Eyes"),
    "👆" to ("指一指" to "Finger"),
    "👋" to ("挥挥手" to "Wave Hand"),
    "👍" to ("大拇指" to "Thumbs Up"),
    "👏" to ("鼓掌" to "Clap"),
    "👑" to ("王冠" to "Crown"),
    "👕" to ("衣服" to "Shirt"),
    "👢" to ("靴子" to "Boots"),
    "👦" to ("男孩" to "Boy"),
    "👨" to ("叔叔" to "Man"),
    "👩" to ("阿姨" to "Woman"),
    "👩‍⚕️" to ("医生" to "Doctor"),
    "👩‍🏫" to ("老师" to "Teacher"),
    "👴" to ("爷爷" to "Grandpa"),
    "👵" to ("奶奶" to "Grandma"),
    "👾" to ("怪兽" to "Monster"),
    "💃" to ("跳舞" to "Dance"),
    "💊" to ("药片" to "Medicine"),
    "💐" to ("鲜花" to "Bouquet"),
    "💙" to ("蓝心" to "Blue Heart"),
    "💛" to ("黄心" to "Warm Heart"),
    "💡" to ("灯光" to "Light"),
    "💤" to ("睡觉" to "Sleep"),
    "💥" to ("爆发" to "Boom"),
    "💦" to ("水花" to "Splash"),
    "💧" to ("水滴" to "Water Drop"),
    "💨" to ("风" to "Gust"),
    "💪" to ("加油" to "Strong"),
    "💫" to ("闪星" to "Shooting Star"),
    "💬" to ("说话" to "Speech"),
    "📎" to ("回形针" to "Paper Clip"),
    "📖" to ("绘本" to "Book"),
    "📚" to ("书本" to "Books"),
    "📜" to ("古卷" to "Scroll"),
    "📞" to ("电话" to "Telephone"),
    "📢" to ("喊话" to "Loudspeaker"),
    "📣" to ("喇叭" to "Megaphone"),
    "📦" to ("包裹" to "Parcel"),
    "📸" to ("相机" to "Camera"),
    "🔄" to ("循环" to "Cycle"),
    "🔍" to ("放大镜" to "Magnifier"),
    "🔔" to ("铃铛" to "Bell"),
    "🔢" to ("数字" to "Numbers"),
    "🔥" to ("火焰" to "Fire"),
    "🔧" to ("扳手" to "Wrench"),
    "🔪" to ("切刀" to "Knife"),
    "🔭" to ("望远镜" to "Telescope"),
    "🔴" to ("红灯" to "Red Light"),
    "🔺" to ("三角形" to "Triangle"),
    "🖐️" to ("五指" to "Five Fingers"),
    "🖼️" to ("图画" to "Picture"),
    "🗺️" to ("地图" to "Map"),
    "😁" to ("大笑" to "Big Smile"),
    "😄" to ("开心" to "Happy"),
    "😅" to ("害羞笑" to "Shy Smile"),
    "😊" to ("微笑" to "Smile"),
    "😋" to ("美味" to "Yummy"),
    "😌" to ("安心" to "Relieved"),
    "😔" to ("失落" to "Sad"),
    "😟" to ("担心" to "Worried"),
    "😢" to ("流泪" to "Crying"),
    "😤" to ("生气" to "Angry"),
    "😮" to ("惊讶" to "Surprised"),
    "😴" to ("睡着" to "Sleeping"),
    "😽" to ("打哈欠" to "Sleepy Cat"),
    "😿" to ("哭泣" to "Crying Cat"),
    "🙅" to ("拒绝" to "Say No"),
    "🚀" to ("火箭" to "Rocket"),
    "🚂" to ("小火车" to "Train"),
    "🚉" to ("车站" to "Station"),
    "🚗" to ("小汽车" to "Car"),
    "🚣" to ("划船" to "Rowing"),
    "🚦" to ("红绿灯" to "Traffic Light"),
    "🚩" to ("旗子" to "Flag"),
    "🚶" to ("散步" to "Walking"),
    "🛏️" to ("小床" to "Bed"),
    "🛡️" to ("盾牌" to "Shield"),
    "🛶" to ("独木舟" to "Canoe"),
    "🟢" to ("绿灯" to "Green Light"),
    "🟦" to ("长方形" to "Rectangle"),
    "🤒" to ("发烧" to "Fever"),
    "🤔" to ("思考" to "Thinking"),
    "🤗" to ("拥抱" to "Hug"),
    "🤙" to ("拉钩" to "Pinky Promise"),
    "🤝" to ("握手" to "Handshake"),
    "🤫" to ("小秘密" to "Secret"),
    "🥁" to ("架子鼓" to "Drum"),
    "🥄" to ("勺子" to "Spoon"),
    "🥖" to ("面包" to "Bread"),
    "🥟" to ("包子" to "Steamed Bun"),
    "🥢" to ("筷子" to "Chopsticks"),
    "🥮" to ("月饼" to "Mooncake"),
    "🥾" to ("雨靴" to "Rain Boots"),
    "🦉" to ("猫头鹰" to "Owl"),
    "🦊" to ("小狐狸" to "Little Fox"),
    "🦋" to ("蝴蝶" to "Butterfly"),
    "🦓" to ("斑马" to "Zebra"),
    "🦭" to ("小海豹" to "Seal"),
    "🦷" to ("牙齿" to "Tooth"),
    "🧑‍🚒" to ("消防员" to "Firefighter"),
    "🧠" to ("聪明脑袋" to "Brain"),
    "🧣" to ("毛巾" to "Towel"),
    "🧦" to ("袜子" to "Sock"),
    "🧧" to ("红包" to "Red Envelope"),
    "🧮" to ("算盘" to "Abacus"),
    "🧱" to ("积木" to "Blocks"),
    "🧲" to ("磁铁" to "Magnet"),
    "🧸" to ("泰迪熊" to "Teddy Bear"),
    "🧹" to ("扫把" to "Broom"),
    "🧺" to ("篮子" to "Basket"),
    "🪁" to ("风筝" to "Kite"),
    "🪐" to ("土星" to "Saturn"),
    "🪞" to ("镜子" to "Mirror"),
    "🩺" to ("听诊器" to "Stethoscope"),
    "🪥" to ("牙刷" to "Toothbrush"),
    "🪨" to ("岩石" to "Rock"),
    "🪸" to ("珊瑚" to "Coral"),
    "🪽" to ("翅膀" to "Wing"),
    "🫧" to ("泡泡" to "Bubbles")
)

/** 根据 emoji 获取点读中英文标签；未收录时统一兜底为“图画 / Picture”。 */
fun labelForEmoji(emoji: String): Pair<String, String> =
    EMOJI_LABELS[emoji] ?: ("图画" to "Picture")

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
    val (zh, en) = labelForEmoji(page.emoji)
    val pageHotspot = Hotspot(
        labelZh = zh,
        labelEn = en,
        emoji = page.emoji
    )
    val coverHotspot = Hotspot(
        labelZh = book.titleZh,
        labelEn = book.titleEn,
        emoji = book.emoji
    )
    return listOf(pageHotspot, themeHotspot, coverHotspot).distinctBy { it.emoji }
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
    /** 支持多主题归类，例如动物主角同时属于“动物”与“睡前”。 */
    val themes: Set<Theme>,
    /** 书架封面的 emoji。 */
    val emoji: String,
    /** 封面 / 插画区的配色（ARGB）。 */
    val color: Long,
    val pages: List<Page>
) {
    /** 主主题（兼容只需单主题展示的场景，默认取首个主题）。 */
    val theme: Theme
        get() = themes.firstOrNull() ?: Theme.FRIENDSHIP

    /** 兼容单主题构造写法，便于简洁创建只属于单个主题的绘本。 */
    constructor(
        id: String,
        titleZh: String,
        titleEn: String,
        ageGroup: AgeGroup,
        theme: Theme,
        emoji: String,
        color: Long,
        pages: List<Page>
    ) : this(id, titleZh, titleEn, ageGroup, setOf(theme), emoji, color, pages)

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
