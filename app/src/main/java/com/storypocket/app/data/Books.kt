package com.storypocket.app.data

/**
 * 内置绘本库（12 本，全部离线）。
 *
 * 加新书：只需在这里的 ALL_BOOKS 里追加一个 Book(...)，每页同时写中文和英文，
 * 书架、搜索、阅读器、朗读都会自动跟上，无需改其他代码。
 */
object Books {

    val ALL_BOOKS: List<Book> = listOf(
        Book(
            id = "rabbit-moon",
            titleZh = "小兔子找月亮",
            titleEn = "Little Rabbit Finds the Moon",
            ageGroup = AgeGroup.AGE_0_3,
            theme = Theme.BEDTIME,
            emoji = "🐰",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("晚上，小兔子抬头一看，月亮不见了。", "One night, Little Rabbit looked up and the moon was gone.", "🌙"),
                Page("小兔子跑过草地，问萤火虫：你看见月亮了吗？", "Little Rabbit ran across the grass and asked the firefly, \"Have you seen the moon?\"", "✨"),
                Page("萤火虫提着小灯笼，和小兔子一起去找月亮。", "The firefly picked up a little lantern and went to look for the moon together.", "🏮"),
                Page("原来月亮躲在云朵后面，和小兔子玩捉迷藏呢！", "The moon was hiding behind a cloud, playing hide-and-seek with Little Rabbit!", "☁️"),
                Page("月亮出来了，又圆又亮。小兔子说：晚安，月亮。", "The moon came out, round and bright. Little Rabbit said, \"Good night, Moon.\"", "🌕")
            )
        ),
        Book(
            id = "firefighter-bear",
            titleZh = "森林消防小熊",
            titleEn = "Forest Firefighter Bear",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.COURAGE,
            emoji = "🐻",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("森林里，小熊发现了一点小火苗。", "In the forest, Little Bear found a small flame.", "🔥"),
                Page("小熊不害怕，他摇响了大铃铛：着火啦，快来帮忙！", "Little Bear was not afraid. He rang the big bell: \"Fire! Come and help!\"", "🔔"),
                Page("小鸟衔来水，兔子搬来沙子，大家一起灭火。", "The bird brought water, the rabbit brought sand, and everyone put out the fire together.", "🐦"),
                Page("火灭了，森林又安全了。小熊说：遇到危险，要冷静，还要叫大人。", "The fire was out and the forest was safe again. Little Bear said, \"When there is danger, stay calm and call an adult.\"", "🌲"),
                Page("夕阳下，大家一起吃蜂蜜，小熊是森林里的小英雄。", "At sunset, everyone shared honey together. Little Bear was the forest's little hero.", "🍯")
            )
        ),
        Book(
            id = "penguin-courier",
            titleZh = "企鹅快递特工",
            titleEn = "Penguin Courier",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FRIENDSHIP,
            emoji = "🐧",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("南极的冰面上，企鹅快递员出发了，怀里抱着一个小包裹。", "On the Antarctic ice, the penguin courier set off, holding a small parcel.", "📦"),
                Page("他滑得飞快，越过冰缝，像一阵小旋风。", "He slid so fast and jumped over the ice crack like a little whirlwind.", "⛸️"),
                Page("小海豹在等他，包裹里是一条新鲜的小鱼。", "The baby seal was waiting for him. Inside the parcel was a fresh little fish.", "🐟"),
                Page("小海豹开心地说：谢谢你，企鹅快递员！", "The baby seal said happily, \"Thank you, Penguin Courier!\"", "🦭"),
                Page("企鹅挥挥翅膀：下次还要准时送到！", "The penguin waved his wings: \"Next time, I will be on time again!\"", "👋")
            )
        ),
        Book(
            id = "xiaobai-kitten",
            titleZh = "小白帮小猫找家",
            titleEn = "Xiaobai Helps the Kitten Home",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FRIENDSHIP,
            emoji = "🐱",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("清晨，小白抱着笔记本走过欧洲小镇的石板路。", "In the morning, Xiaobai walked along the stone streets of a small European town, hugging a notebook.", "🏘️"),
                Page("一只小橘猫在哭，它迷路了，找不到家。", "A little orange kitten was crying. It was lost and could not find its home.", "😿"),
                Page("小白打开笔记本里的地图，带着小猫穿过小镇找家。", "Xiaobai opened the map in the notebook and led the kitten through the town to find home.", "🗺️"),
                Page("小猫看见了妈妈，开心地扑进妈妈怀里。", "The kitten saw its mom and jumped happily into her arms.", "🐈"),
                Page("夕阳下，小镇的动物们一起欢呼，小白挥手告别。", "At sunset, all the animals in town cheered together, and Xiaobai waved goodbye.", "🌇")
            )
        ),
        Book(
            id = "fox-umbrella",
            titleZh = "小狐狸的红雨伞",
            titleEn = "Little Fox's Red Umbrella",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FRIENDSHIP,
            emoji = "🦊",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("下雨了，小狐狸撑着一把红雨伞走在林间小路上。", "It was raining. Little Fox walked along the forest path under a red umbrella.", "☔"),
                Page("小松鼠被雨淋湿了，小狐狸说：快到伞下来！", "The little squirrel was getting wet. Little Fox said, \"Come under my umbrella!\"", "🐿️"),
                Page("小鸟、小兔子都来了，红雨伞下挤满了好朋友。", "The bird and the rabbit came too. Soon the red umbrella was full of good friends.", "🐇"),
                Page("雨停了，天边出现了一道彩虹。", "The rain stopped, and a rainbow appeared in the sky.", "🌈"),
                Page("小狐狸说：分享一把伞，就能收获满满的快乐。", "Little Fox said, \"Sharing one umbrella brings so much happiness.\"", "❤️")
            )
        ),
        Book(
            id = "owl-dark",
            titleZh = "不怕黑的小猫头鹰",
            titleEn = "The Little Owl Who Isn't Afraid of the Dark",
            ageGroup = AgeGroup.AGE_0_3,
            theme = Theme.COURAGE,
            emoji = "🦉",
            color = 0xFFE4E0FF,
            pages = listOf(
                Page("天黑了，小猫头鹰有点害怕，不敢飞出去。", "Night came. The little owl was a little scared and did not dare to fly out.", "🌑"),
                Page("妈妈说：黑夜里有星星，还有月亮陪着你。", "Mom said, \"In the dark night there are stars, and the moon is with you.\"", "⭐"),
                Page("小猫头鹰张开翅膀，轻轻飞上夜空。", "The little owl spread its wings and flew gently into the night sky.", "🪽"),
                Page("哇，星星一闪一闪，夜晚原来这么美！", "Wow, the stars twinkled. The night was so beautiful!", "✨"),
                Page("从此，小猫头鹰再也不怕黑了。", "From then on, the little owl was never afraid of the dark again.", "🦉")
            )
        ),
        Book(
            id = "tooth-guardian",
            titleZh = "刷牙小卫士",
            titleEn = "Tooth-Brushing Guardian",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.HABIT,
            emoji = "🪥",
            color = 0xFFDFF8FF,
            pages = listOf(
                Page("晚上，小明要睡觉了，牙刷小卫士说：别忘了刷牙！", "At night, Xiaoming was going to bed. The toothbrush guardian said, \"Don't forget to brush your teeth!\"", "🪥"),
                Page("蛀牙怪兽偷偷跑来，想在牙齿上安家。", "The cavity monster sneaked in, trying to make a home on the teeth.", "👾"),
                Page("小明拿起牙刷，上下左右，认真地刷呀刷。", "Xiaoming picked up the toothbrush and brushed up, down, left and right, carefully.", "🫧"),
                Page("蛀牙怪兽被赶跑了，牙齿变得白白亮亮。", "The cavity monster ran away, and the teeth became white and bright.", "😁"),
                Page("从此，小明每天早晚都刷牙，牙齿一直很健康。", "From then on, Xiaoming brushed his teeth every morning and night, and his teeth stayed healthy.", "🦷")
            )
        ),
        Book(
            id = "octopus-concert",
            titleZh = "章鱼音乐会",
            titleEn = "Octopus Concert",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.EXPLORATION,
            emoji = "🐙",
            color = 0xFFE8DFFF,
            pages = listOf(
                Page("深海里要开一场音乐会，章鱼是今晚的大明星。", "A concert was about to begin in the deep sea, and the octopus was tonight's big star.", "🎶"),
                Page("章鱼用八条触手同时演奏架子鼓、钢琴和吉他。", "The octopus played the drums, the piano and the guitar at the same time with eight arms.", "🥁"),
                Page("海马吹起小号，小鱼们轻轻打着节拍。", "The seahorse blew the trumpet, and the little fish kept the beat softly.", "🎺"),
                Page("水母们一起发光，整个音乐厅变得亮晶晶。", "The jellyfish glowed together, and the whole concert hall sparkled.", "💡"),
                Page("音乐越来越欢快，所有的海洋动物都跟着跳起舞来。", "The music grew happier and happier, and all the sea animals danced along.", "💃"),
                Page("音乐会结束了，大家说：这是最棒的一晚！", "The concert ended. Everyone said, \"This was the best night ever!\"", "🎉")
            )
        ),
        Book(
            id = "rocket-moon",
            titleZh = "小火箭登月记",
            titleEn = "Little Rocket's Moon Trip",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.SCIENCE,
            emoji = "🚀",
            color = 0xFFDCE9FF,
            pages = listOf(
                Page("小火箭站在发射台上，梦想有一天能飞上月亮。", "Little Rocket stood on the launch pad, dreaming of flying to the moon one day.", "🚀"),
                Page("三、二、一，点火！小火箭冲向蓝天。", "Three, two, one, blast off! Little Rocket soared into the blue sky.", "🔥"),
                Page("飞过云层，飞过星星，月亮越来越近了。", "It flew past the clouds and past the stars. The moon came closer and closer.", "🌟"),
                Page("小火箭轻轻落在月亮上，插上了一面小旗子。", "Little Rocket landed gently on the moon and planted a small flag.", "🚩"),
                Page("从月亮上望地球，地球像一颗蓝色的宝石。", "From the moon, Earth looked like a blue jewel.", "🌍"),
                Page("小火箭说：只要努力，梦想真的可以实现。", "Little Rocket said, \"If you try hard, dreams really can come true.\"", "💫")
            )
        ),
        Book(
            id = "turtle-map",
            titleZh = "海龟爷爷的海洋地图",
            titleEn = "Grandpa Turtle's Ocean Map",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.NATURE,
            emoji = "🐢",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("海龟爷爷有一张很旧的海洋地图，上面画满了秘密。", "Grandpa Turtle had a very old ocean map, full of secrets.", "🗺️"),
                Page("小海龟问：爷爷，地图上这个叉叉是什么意思？", "Little Turtle asked, \"Grandpa, what does this X on the map mean?\"", "❓"),
                Page("爷爷说：那是珊瑚花园，是大海最美的地方。", "Grandpa said, \"That is the coral garden, the most beautiful place in the sea.\"", "🪸"),
                Page("他们游过海草森林，穿过蓝色的海流。", "They swam through the seaweed forest and across the blue currents.", "🌊"),
                Page("珊瑚花园里，五颜六色的小鱼在跳舞。", "In the coral garden, colorful little fish were dancing.", "🐠"),
                Page("海龟爷爷说：大海是大家的家，我们要好好爱护它。", "Grandpa Turtle said, \"The sea is everyone's home. We must take good care of it.\"", "💙")
            )
        ),
        Book(
            id = "seed-journey",
            titleZh = "小种子的旅行",
            titleEn = "Little Seed's Big Journey",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.NATURE,
            emoji = "🌱",
            color = 0xFFE6FFD9,
            pages = listOf(
                Page("一颗小种子躺在泥土里，做着一个大大的梦。", "A little seed lay in the soil, dreaming a big dream.", "🌰"),
                Page("春雨落下来，小种子喝饱了水，伸出了小嫩芽。", "The spring rain fell. The little seed drank its fill and pushed out a tiny sprout.", "🌧️"),
                Page("太阳公公照着它，小嫩芽越长越高。", "The sun shone on it, and the little sprout grew taller and taller.", "☀️"),
                Page("秋天到了，小种子长成了一棵大树，还结满了果子。", "Autumn came. The little seed had grown into a big tree, full of fruit.", "🌳"),
                Page("小鸟们飞来吃果子，小种子开心极了。", "The birds flew in to eat the fruit, and the little seed was so happy.", "🐦")
            )
        ),
        Book(
            id = "brave-train",
            titleZh = "小火车勇敢出发",
            titleEn = "Brave Little Train",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.COURAGE,
            emoji = "🚂",
            color = 0xFFFFE9C9,
            pages = listOf(
                Page("小火车第一次独自出门，心里有点紧张。", "It was Little Train's first trip alone, and he felt a little nervous.", "🚂"),
                Page("前面有一座高高的大山，小火车说：我能行！", "Ahead was a tall mountain. Little Train said, \"I can do it!\"", "⛰️"),
                Page("呜呜呜，小火车用力爬呀爬，终于爬上了山顶。", "Chug, chug, chug! Little Train climbed hard and finally reached the top.", "💨"),
                Page("山那边是一片金色的花海，还有彩虹。", "Beyond the mountain was a golden sea of flowers, and a rainbow.", "🌼"),
                Page("小火车开心地笑了：勇敢一点，就能看到更美的风景。", "Little Train smiled happily: \"Be a little braver, and you will see more beautiful views.\"", "🌈")
            )
        )
    )

    fun byId(id: String): Book? = ALL_BOOKS.firstOrNull { it.id == id }

    /** 按书名搜索（中文或英文均可）。 */
    fun search(query: String): List<Book> {
        val q = query.trim()
        if (q.isEmpty()) return ALL_BOOKS
        return ALL_BOOKS.filter {
            it.titleZh.contains(q, ignoreCase = true) ||
                it.titleEn.contains(q, ignoreCase = true)
        }
    }
}
