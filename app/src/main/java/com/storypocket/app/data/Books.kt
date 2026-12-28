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
        ),
        // ---- 新增 30 本（4-9 岁为主）：科普、数学启蒙、情绪管理、安全、节日 ----
        Book(
            id = "moon-boat",
            titleZh = "月亮船",
            titleEn = "Moon Boat",
            ageGroup = AgeGroup.AGE_0_3,
            theme = Theme.BEDTIME,
            emoji = "🌙",
            color = 0xFFE4E0FF,
            pages = listOf(
                Page("晚上，月亮变成了一只弯弯的小船，漂在天上。", "At night, the moon turned into a little curved boat, floating in the sky.", "🌙"),
                Page("小星星跳上船说：带我一起去旅行吧！", "The little stars jumped aboard and said, \"Take us on a trip!\"", "⭐"),
                Page("月亮船轻轻摇呀摇，摇过云朵，摇过山顶。", "The moon boat rocked gently, past the clouds and over the mountains.", "☁️"),
                Page("小动物们都睡着了，月亮船也慢慢靠了岸。", "All the little animals fell asleep, and the moon boat slowly came to shore.", "😴"),
                Page("晚安，月亮船，明天晚上再见。", "Good night, Moon Boat. See you tomorrow night.", "🌕")
            )
        ),
        Book(
            id = "rain-boots",
            titleZh = "雨靴跳水坑",
            titleEn = "Rain Boots and Puddles",
            ageGroup = AgeGroup.AGE_0_3,
            theme = Theme.HABIT,
            emoji = "🥾",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("下雨了，小雨穿上黄雨靴，准备出门。", "It was raining. Xiaoyu put on yellow rain boots and got ready to go out.", "🌧️"),
                Page("啪！他踩进一个小水坑，水花溅得老高。", "Splash! He jumped into a little puddle, and the water flew high.", "💦"),
                Page("啪啪啪，一个水坑，两个水坑，数都数不过来。", "Splash, splash, splash! One puddle, two puddles — too many to count.", "👢"),
                Page("妈妈笑着说：回家要记得换干鞋子哦。", "Mom smiled and said, \"Remember to change into dry shoes when we get home.\"", "🏠"),
                Page("小雨点点头：知道了，我会照顾好自己。", "Xiaoyu nodded: \"I know. I can take care of myself.\"", "😊")
            )
        ),
        Book(
            id = "kitty-sleep",
            titleZh = "小猫的晚安歌",
            titleEn = "Kitty's Goodnight Song",
            ageGroup = AgeGroup.AGE_0_3,
            theme = Theme.BEDTIME,
            emoji = "🐱",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("天黑了，小猫打了个大大的哈欠。", "Night came. The kitten yawned a big yawn.", "😽"),
                Page("妈妈轻轻唱起晚安歌：睡吧，睡吧，我的小宝贝。", "Mom sang a goodnight song softly: \"Sleep, sleep, my little baby.\"", "🎵"),
                Page("小猫缩成一团，尾巴盖住小鼻子。", "The kitten curled into a ball, covering its little nose with its tail.", "🛏️"),
                Page("月亮也闭上了眼睛，星星眨着眼守夜。", "The moon closed its eyes too, and the stars blinked on watch.", "🌙"),
                Page("晚安，小猫，做个甜甜的梦。", "Good night, kitten. Have a sweet dream.", "💤")
            )
        ),
        Book(
            id = "counting-buns",
            titleZh = "数包子",
            titleEn = "Counting Buns",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.MATH,
            emoji = "🥟",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("奶奶蒸了一笼包子：一个，两个，三个……一共十个！", "Grandma steamed a basket of buns: one, two, three… ten in all!", "🧺"),
                Page("小宝数了数：我吃两个，爷爷吃三个，还剩几个？", "Xiaobao counted: \"I eat two, Grandpa eats three. How many are left?\"", "🤔"),
                Page("十减二减三等于五，还剩五个包子。", "Ten minus two minus three is five. Five buns are left.", "🔢"),
                Page("小宝把剩下的包子分给邻居的小伙伴。", "Xiaobao shared the rest of the buns with the neighbours' children.", "🤝"),
                Page("奶奶夸他：会数数，还会分享，真棒！", "Grandma praised him: \"You can count and you can share. Wonderful!\"", "👏")
            )
        ),
        Book(
            id = "shape-train",
            titleZh = "形状小火车",
            titleEn = "Shape Train",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.MATH,
            emoji = "🔺",
            color = 0xFFDCE9FF,
            pages = listOf(
                Page("形状小火车开来了，车厢都是各种各样的形状。", "The shape train arrived. Its carriages were all different shapes.", "🚂"),
                Page("圆形车厢圆滚滚，像个大大的轮子。", "The round carriage was chubby, like a big wheel.", "⭕"),
                Page("三角形车厢尖尖的，像一座小山。", "The triangle carriage was pointy, like a little mountain.", "🔺"),
                Page("正方形车厢方方的，能装好多好多积木。", "The square carriage was boxy and could hold lots and lots of blocks.", "⬛"),
                Page("小火车说：记住形状，搭积木就更厉害啦！", "Little Train said, \"Remember the shapes, and you will be even better at building blocks!\"", "🧱")
            )
        ),
        Book(
            id = "ten-fingers",
            titleZh = "十个手指头",
            titleEn = "Ten Little Fingers",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.MATH,
            emoji = "🖐️",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("伸出小手，数一数：一个手指头，两个手指头……", "Hold out your hands and count: one finger, two fingers…", "🖐️"),
                Page("左手五个，右手五个，加起来一共十个！", "Five on the left hand, five on the right. Ten in all!", "✋"),
                Page("十个手指头能做什么？能画画，能搭积木。", "What can ten fingers do? They can draw pictures and build blocks.", "🎨"),
                Page("还能帮妈妈数碗筷：一个碗，一双筷子。", "They can help Mom count the bowls and chopsticks: one bowl, one pair of chopsticks.", "🥢"),
                Page("小手真能干，数数真有趣！", "Little hands are so clever, and counting is so much fun!", "👏")
            )
        ),
        Book(
            id = "angry-cloud",
            titleZh = "生气的小乌云",
            titleEn = "The Angry Little Cloud",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.EMOTIONS,
            emoji = "🌩️",
            color = 0xFFE4E0FF,
            pages = listOf(
                Page("今天，小乌云很生气，脸鼓得像个气球。", "Today, the little dark cloud was very angry. Its face puffed up like a balloon.", "😤"),
                Page("它气呼呼地飘来飘去，谁都不想理。", "It floated around angrily, not wanting to talk to anyone.", "🌩️"),
                Page("太阳问：你为什么生气呀？说出来会好一点。", "The sun asked, \"Why are you angry? Talking about it helps.\"", "☀️"),
                Page("小乌云小声说：我的雨下错了地方……", "The little cloud said quietly, \"My rain fell in the wrong place…\"", "💧"),
                Page("太阳笑了：没关系，下次再试试。说出来，心里就亮了。", "The sun smiled: \"It is okay. Try again next time. Once you say it, your heart feels lighter.\"", "🌈")
            )
        ),
        Book(
            id = "shy-turtle",
            titleZh = "害羞的小乌龟",
            titleEn = "The Shy Little Turtle",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.EMOTIONS,
            emoji = "🐢",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("小乌龟很害羞，一见到生人就把头缩进壳里。", "The little turtle was very shy. Whenever it met someone new, it pulled its head into its shell.", "🐢"),
                Page("幼儿园开学了，小乌龟躲在妈妈身后不敢进去。", "Kindergarten started. The little turtle hid behind Mom, too scared to go in.", "🏫"),
                Page("小兔子走过来说：你好，我叫小兔子，一起玩吧！", "Little Rabbit came over: \"Hello, I'm Little Rabbit. Let's play together!\"", "🐇"),
                Page("小乌龟慢慢探出头，小声说：你好……我叫小乌龟。", "The little turtle slowly peeked out and whispered, \"Hello… I'm Little Turtle.\"", "😊"),
                Page("原来打招呼一点也不难，小乌龟交到了第一个好朋友。", "Saying hello was not hard at all. The little turtle made its very first friend.", "🤝")
            )
        ),
        Book(
            id = "sad-bear",
            titleZh = "难过的小熊",
            titleEn = "Sad Little Bear",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.EMOTIONS,
            emoji = "🐻",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("小熊最喜欢的风筝被风吹走了，他难过得想哭。", "Little Bear's favourite kite was blown away by the wind, and he felt so sad he wanted to cry.", "🪁"),
                Page("妈妈抱抱他说：难过的时候，哭一会儿也没关系。", "Mom hugged him and said, \"When you are sad, it is okay to cry for a while.\"", "🤗"),
                Page("哭完了，小熊擦擦眼泪：我还可以再做一个风筝！", "After crying, Little Bear wiped his tears: \"I can make another kite!\"", "✂️"),
                Page("他用彩纸、竹条做了一个更漂亮的大风筝。", "He made an even prettier big kite from coloured paper and bamboo sticks.", "🎨"),
                Page("风筝飞上天，小熊又开心地笑了起来。", "The kite flew into the sky, and Little Bear laughed happily again.", "😄")
            )
        ),
        Book(
            id = "share-toys",
            titleZh = "分享玩具",
            titleEn = "Sharing Toys",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FRIENDSHIP,
            emoji = "🧸",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("小乐有一辆最喜欢的小汽车，谁都不让碰。", "Xiaole had a favourite toy car that he let nobody touch.", "🚗"),
                Page("小伙伴豆豆想玩一会儿，小乐摇摇头：不行，这是我的！", "His friend Doudou wanted to play for a while. Xiaole shook his head: \"No, it's mine!\"", "🙅"),
                Page("豆豆难过地走了，小乐一个人玩，觉得有点无聊。", "Doudou walked away sadly. Xiaole played alone and felt a little bored.", "😔"),
                Page("第二天，小乐把小汽车递给豆豆：我们一起玩吧！", "The next day, Xiaole handed the car to Doudou: \"Let's play together!\"", "🤝"),
                Page("两个人一起玩，小汽车跑得更快，笑声也更多了。", "Playing together, the little car ran faster and their laughter grew louder.", "😄")
            )
        ),
        Book(
            id = "lost-balloon",
            titleZh = "飞走的气球",
            titleEn = "The Runaway Balloon",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.COURAGE,
            emoji = "🎈",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("公园里，小琪手里攥着一只红气球，紧紧的。", "In the park, Xiaoqi held a red balloon tightly in her hand.", "🎈"),
                Page("一阵风吹来，气球挣脱了，越飞越高！", "A gust of wind blew, and the balloon slipped away, flying higher and higher!", "💨"),
                Page("小琪想哭，可是她想起妈妈的话：遇到事情先别慌。", "Xiaoqi wanted to cry, but she remembered Mom's words: \"Don't panic when something happens.\"", "🤔"),
                Page("她跑去找公园的叔叔，叔叔用长杆子帮她够到了气球。", "She ran to the park keeper, who used a long pole to reach the balloon for her.", "👨"),
                Page("小琪开心地说：谢谢！下次我要把绳子系在手腕上。", "Xiaoqi said happily, \"Thank you! Next time I will tie the string around my wrist.\"", "😊")
            )
        ),
        Book(
            id = "zebra-crossing",
            titleZh = "斑马线排队",
            titleEn = "Waiting at the Zebra Crossing",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.SAFETY,
            emoji = "🦓",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("走到路口，小安停下来，先看红绿灯。", "At the crossing, Xiao'an stopped and looked at the traffic light first.", "🚦"),
                Page("红灯亮了，汽车在走，小朋友要等一等。", "The light was red and the cars were moving. Children must wait.", "🔴"),
                Page("绿灯亮了，小安拉着妈妈的手，走斑马线过马路。", "The light turned green. Xiao'an held Mom's hand and crossed on the zebra crossing.", "🟢"),
                Page("过马路不跑不闹，左右看看再走。", "Don't run or play while crossing. Look left and right, then walk.", "👀"),
                Page("小安说：遵守规则，过马路就很安全！", "Xiao'an said, \"Follow the rules, and crossing the road is safe!\"", "✅")
            )
        ),
        Book(
            id = "no-strangers",
            titleZh = "不跟陌生人走",
            titleEn = "Don't Go with Strangers",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.SAFETY,
            emoji = "🛡️",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("幼儿园门口，一个陌生叔叔说：我带你去买糖果。", "Outside kindergarten, a stranger said, \"Come with me and I'll buy you sweets.\"", "🍬"),
                Page("小豆摇摇头：妈妈说过，不跟陌生人走。", "Xiaodou shook his head: \"Mom says never go with strangers.\"", "🙅"),
                Page("叔叔又说：你妈妈让我来接你。小豆说：那你先告诉我妈妈叫什么？", "The man said, \"Your mom asked me to pick you up.\" Xiaodou asked, \"Then tell me Mom's name first?\"", "🤔"),
                Page("叔叔答不上来，小豆赶紧跑回老师身边。", "The man could not answer. Xiaodou quickly ran back to the teacher.", "🏃"),
                Page("老师夸他：真棒！记住，遇到陌生人要找大人帮忙。", "The teacher praised him: \"Well done! Remember, if a stranger talks to you, find a grown-up.\"", "👏")
            )
        ),
        Book(
            id = "fire-drill",
            titleZh = "着火了怎么办",
            titleEn = "What to Do in a Fire",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.SAFETY,
            emoji = "🔥",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("厨房里突然冒出浓烟，小火苗窜了起来。", "Suddenly, thick smoke came from the kitchen, and little flames jumped up.", "💨"),
                Page("小明没有慌，他大声喊：着火啦，快跑！", "Xiaoming did not panic. He shouted loudly, \"Fire! Run!\"", "📢"),
                Page("他弯下腰，用湿毛巾捂住口鼻，沿着墙边往外走。", "He bent low, covered his nose and mouth with a wet towel, and walked out along the wall.", "🧣"),
                Page("跑到安全的地方，他马上告诉大人，还拨打了119。", "Once safe, he told a grown-up right away and called 119.", "📞"),
                Page("消防员叔叔说：遇到火灾不躲藏，快跑出去找大人，真聪明！", "The firefighter said, \"In a fire, don't hide — run out and find a grown-up. Very smart!\"", "🧑‍🚒")
            )
        ),
        Book(
            id = "spring-festival",
            titleZh = "春节大团圆",
            titleEn = "Spring Festival Reunion",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FESTIVAL,
            emoji = "🧧",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("春节到了，家家户户贴上红红的春联。", "Spring Festival is here. Every home puts up red spring couplets.", "🏮"),
                Page("奶奶包饺子，爸爸贴福字，妈妈做年夜饭。", "Grandma makes dumplings, Dad puts up the Fu character, and Mom cooks the New Year's Eve dinner.", "🥟"),
                Page("一家人围坐在一起，吃团圆饭，看烟花。", "The whole family sits together for the reunion dinner and watches the fireworks.", "🎆"),
                Page("爷爷给孩子们发红包：新年快乐，健康长大！", "Grandpa gives the children red envelopes: \"Happy New Year, grow up healthy!\"", "🧧"),
                Page("噼里啪啦，鞭炮声里，新的一年开始啦！", "Crackle, crackle! In the sound of firecrackers, the new year begins!", "🎉")
            )
        ),
        Book(
            id = "mooncakes",
            titleZh = "中秋月饼",
            titleEn = "Mooncakes for Mid-Autumn",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FESTIVAL,
            emoji = "🥮",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("中秋节到了，月亮又大又圆，像个大月饼。", "Mid-Autumn Festival is here. The moon is big and round, like a giant mooncake.", "🌕"),
                Page("妈妈拿出月饼，有豆沙的，有蛋黄的，还有五仁的。", "Mom brought out the mooncakes: red bean, salted egg yolk, and five-nut.", "🥮"),
                Page("一家人坐在院子里，一边吃月饼，一边赏月。", "The family sat in the yard, eating mooncakes and admiring the moon.", "🏡"),
                Page("小月问：月亮上真的有嫦娥吗？妈妈笑着说：那是美丽的传说。", "Xiaoyue asked, \"Is Chang'e really on the moon?\" Mom smiled: \"That is a beautiful legend.\"", "🌙"),
                Page("月圆人团圆，中秋节真美好。", "When the moon is full, the family is together. Mid-Autumn is wonderful.", "💛")
            )
        ),
        Book(
            id = "dragon-boat",
            titleZh = "龙舟赛",
            titleEn = "Dragon Boat Race",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FESTIVAL,
            emoji = "🐉",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("端午节到了，河边要举行龙舟赛。", "Dragon Boat Festival is here. A dragon boat race will be held on the river.", "🚣"),
                Page("红队和绿队的龙舟都准备好了，队员们握紧船桨。", "The red team and the green team were ready, gripping their paddles.", "🛶"),
                Page("锣一响，龙舟像箭一样冲了出去！", "The gong sounded, and the dragon boats shot forward like arrows!", "🥁"),
                Page("岸上的人们大声加油：加油！加油！", "People on the bank cheered loudly, \"Go, go!\"", "📣"),
                Page("比赛结束了，大家一起吃粽子，庆祝端午节。", "The race ended, and everyone ate zongzi together to celebrate the festival.", "🍙")
            )
        ),
        Book(
            id = "bee-honey",
            titleZh = "小蜜蜂采蜜",
            titleEn = "Little Bee's Honey",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.NATURE,
            emoji = "🐝",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("清晨，小蜜蜂嗡嗡地飞出蜂巢，去花丛采蜜。", "In the morning, the little bee buzzed out of the hive to gather nectar from the flowers.", "🌸"),
                Page("她停在一朵向日葵上，轻轻吸了一口花蜜。", "She landed on a sunflower and sipped the sweet nectar.", "🌻"),
                Page("采满一篮花蜜，小蜜蜂跳起舞，告诉伙伴们花在哪里。", "With her basket full, the little bee danced to tell her friends where the flowers were.", "💃"),
                Page("蜜蜂们一起努力，酿出了香香甜甜的蜂蜜。", "The bees worked together and made sweet, fragrant honey.", "🍯"),
                Page("小蜜蜂说：勤劳的小手，能做出甜甜的生活。", "Little Bee said, \"Hard-working hands make a sweet life.\"", "😊")
            )
        ),
        Book(
            id = "rain-cycle",
            titleZh = "雨滴的旅行",
            titleEn = "A Raindrop's Journey",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.SCIENCE,
            emoji = "💧",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("小雨滴住在大海里，太阳一晒，它变成了水蒸气，飘上了天。", "Little Raindrop lived in the sea. The sun warmed it, and it became water vapour and floated into the sky.", "☀️"),
                Page("水蒸气越聚越多，变成了一朵白白的云。", "More and more vapour gathered and became a white cloud.", "☁️"),
                Page("云变重了，小雨滴又落了下来，滴答滴答，下起雨来。", "The cloud grew heavy, and Little Raindrop fell again — pitter-patter, it was raining.", "🌧️"),
                Page("雨滴落在小河里，又流回了大海。", "The raindrop landed in a river and flowed back to the sea.", "🌊"),
                Page("原来水会旅行：大海、天空、小河，都是它的家。", "So water travels: the sea, the sky and the river are all its home.", "🔄")
            )
        ),
        Book(
            id = "magnet-detective",
            titleZh = "磁铁小侦探",
            titleEn = "Magnet Detective",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.SCIENCE,
            emoji = "🧲",
            color = 0xFFDCE9FF,
            pages = listOf(
                Page("小明有一块神奇的磁铁，像个小侦探，到处找铁朋友。", "Xiaoming had a magic magnet. Like a little detective, it went looking for iron friends everywhere.", "🧲"),
                Page("啪！磁铁吸住了铁钉，又吸住了回形针。", "Snap! The magnet grabbed a nail, then a paper clip.", "📎"),
                Page("可是木头积木、塑料小鸭，磁铁怎么也吸不起来。", "But it could not pick up the wooden blocks or the plastic duck at all.", "🧱"),
                Page("小明明白了：磁铁只喜欢铁做的东西。", "Xiaoming understood: magnets only like things made of iron.", "💡"),
                Page("他举起磁铁说：我是磁铁小侦探，科学真有趣！", "He held up the magnet: \"I'm Magnet Detective. Science is so much fun!\"", "🔍")
            )
        ),
        Book(
            id = "doctor-visit",
            titleZh = "看医生不害怕",
            titleEn = "A Visit to the Doctor",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.HABIT,
            emoji = "🩺",
            color = 0xFFDFF8FF,
            pages = listOf(
                Page("小宝感冒了，妈妈带他去看医生。", "Xiaobao caught a cold, and Mom took him to see the doctor.", "🤒"),
                Page("医院里白白的，小宝有点紧张，紧紧拉住妈妈的手。", "The hospital was all white. Xiaobao felt nervous and held Mom's hand tight.", "🏥"),
                Page("医生阿姨笑着说：张开嘴巴，啊——让我看看小喉咙。", "The doctor smiled: \"Open wide — ah — let me look at your throat.\"", "👩‍⚕️"),
                Page("原来检查一点也不疼，医生还夸小宝真勇敢。", "The check-up did not hurt at all, and the doctor praised Xiaobao for being brave.", "👏"),
                Page("小宝说：看医生不可怕，生病了要早点看医生。", "Xiaobao said, \"Seeing the doctor is not scary. When you are sick, see the doctor early.\"", "😊")
            )
        ),
        Book(
            id = "tidy-room",
            titleZh = "收拾房间",
            titleEn = "Tidy Up My Room",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.HABIT,
            emoji = "🧹",
            color = 0xFFFFE9C9,
            pages = listOf(
                Page("小雅的房间乱糟糟的，玩具、书本到处都是。", "Xiaoya's room was a mess, with toys and books everywhere.", "🧸"),
                Page("妈妈说：我们一起收拾，玩具回家，书本排队。", "Mom said, \"Let's tidy up together. Toys go home, books line up.\"", "📚"),
                Page("积木放进盒子，娃娃坐在床头，画笔排排站。", "Blocks went into the box, the doll sat on the bed, and the crayons stood in a row.", "🧺"),
                Page("不一会儿，房间变得干干净净，亮亮堂堂。", "Soon the room was clean and bright.", "✨"),
                Page("小雅开心地说：自己的房间自己收拾，真有成就感！", "Xiaoya said happily, \"I tidied my own room. What a great feeling!\"", "😄")
            )
        ),
        Book(
            id = "good-morning",
            titleZh = "早安太阳",
            titleEn = "Good Morning, Sun",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.HABIT,
            emoji = "☀️",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("早上，闹钟叮铃铃响了，小阳伸了个懒腰。", "In the morning, the alarm clock rang. Xiaoyang stretched lazily.", "⏰"),
                Page("他自己穿衣服、穿鞋子，叠好小被子。", "He dressed himself, put on his shoes, and folded his little blanket.", "👕"),
                Page("刷牙洗脸，吃完早饭，背上小书包。", "He brushed his teeth, washed his face, ate breakfast, and put on his little backpack.", "🎒"),
                Page("出门看见太阳公公，小阳大声说：早安，太阳！", "Outside, he saw the sun and shouted, \"Good morning, Sun!\"", "☀️"),
                Page("新的一天开始了，小阳精神满满去上学。", "A new day began, and Xiaoyang went to school full of energy.", "🏫")
            )
        ),
        Book(
            id = "cat-dog-friends",
            titleZh = "猫和狗做朋友",
            titleEn = "Cat and Dog Become Friends",
            ageGroup = AgeGroup.AGE_4_6,
            theme = Theme.FRIENDSHIP,
            emoji = "🐶",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("小花猫和小黄狗住在同一个院子里，却总爱吵架。", "The little cat and the little yellow dog lived in the same yard, but they always quarrelled.", "🐱"),
                Page("今天，小花猫的球滚进了水沟，够不着了。", "Today, the cat's ball rolled into the ditch, and she could not reach it.", "⚽"),
                Page("小黄狗跑过来，用爪子把球拨了出来。", "The little dog ran over and fished the ball out with his paw.", "🐾"),
                Page("小花猫红着脸说：谢谢你，以前是我不对。", "The cat blushed: \"Thank you. I was wrong before.\"", "😊"),
                Page("从此，猫和狗成了最好的朋友，一起玩，一起晒太阳。", "From then on, the cat and the dog were best friends, playing together and sunbathing together.", "☀️")
            )
        ),
        Book(
            id = "star-map",
            titleZh = "星星地图",
            titleEn = "Star Map",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.SCIENCE,
            emoji = "🗺️",
            color = 0xFFE4E0FF,
            pages = listOf(
                Page("天文馆里，小宇得到一张星星地图，上面画满了星座。", "At the planetarium, Xiaoyu got a star map full of constellations.", "🔭"),
                Page("北斗七星像一把勺子，挂在北边的天上。", "The Big Dipper looks like a spoon hanging in the northern sky.", "🥄"),
                Page("猎户座腰间有三颗亮星，像一条闪闪的腰带。", "Orion has three bright stars at its waist, like a shining belt.", "⭐"),
                Page("小宇举起望远镜，看见了土星的光环，还有月亮上的环形山。", "Through the telescope, Xiaoyu saw Saturn's rings and the craters on the moon.", "🪐"),
                Page("他把星星地图贴在床头：长大后，我要去看真正的星空。", "He stuck the star map above his bed: \"When I grow up, I want to see the real starry sky.\"", "💫"),
                Page("星星离我们很远很远，可梦想离我们很近。", "The stars are far, far away, but dreams are close.", "🌌")
            )
        ),
        Book(
            id = "volcano",
            titleZh = "火山大爆发",
            titleEn = "The Volcano",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.SCIENCE,
            emoji = "🌋",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("很久很久以前，地底下藏着滚烫的岩浆，像一锅烧开的水。", "Long, long ago, hot lava hid underground, like a pot of boiling water.", "🔥"),
                Page("岩浆越积越多，终于冲破了地面，火山爆发了！", "More and more lava gathered until it burst through the ground. The volcano erupted!", "💥"),
                Page("火红的岩浆顺着山坡流下来，冒着白白的烟。", "Red-hot lava flowed down the slope, puffing white smoke.", "💨"),
                Page("岩浆冷下来，变成了黑黑的岩石，新的土地就这样长出来了。", "The lava cooled into black rock, and new land grew that way.", "🪨"),
                Page("科学家说：火山很危险，也很有趣，它告诉我们地球一直在动。", "Scientists say volcanoes are dangerous and fascinating. They tell us the Earth is always moving.", "🌍"),
                Page("小宇合上书：原来脚下的大地，也有自己的脾气呀！", "Xiaoyu closed the book: \"So the ground under our feet has a temper of its own!\"", "🤔")
            )
        ),
        Book(
            id = "abacus",
            titleZh = "算盘的故事",
            titleEn = "The Story of the Abacus",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.MATH,
            emoji = "🧮",
            color = 0xFFFFE9C9,
            pages = listOf(
                Page("爷爷的书桌上放着一把旧算盘，珠子亮亮的。", "On Grandpa's desk sat an old abacus, its beads shining.", "🧮"),
                Page("爷爷拨动算盘珠：上珠一颗表示五，下珠一颗表示一。", "Grandpa moved the beads: \"One bead above means five, one bead below means one.\"", "👆"),
                Page("噼里啪啦，算盘珠一响，加法减法都算出来了。", "Clickety-clack! With the beads moving, additions and subtractions were all worked out.", "🔢"),
                Page("爷爷说：很久以前没有计算器，人们就是用算盘算账的。", "Grandpa said, \"Long ago there were no calculators. People used abacuses to do sums.\"", "📜"),
                Page("小宇也学着拨算盘：原来数学可以这么好玩！", "Xiaoyu tried the abacus too: \"Maths can be this much fun!\"", "😄"),
                Page("算盘是中国的老宝贝，要好好传下去。", "The abacus is an old Chinese treasure. We must pass it on.", "❤️")
            )
        ),
        Book(
            id = "fractions-pizza",
            titleZh = "分披萨",
            titleEn = "Sharing Pizza Fractions",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.MATH,
            emoji = "🍕",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("周末，妈妈做了一个大大的披萨，香气扑鼻。", "On the weekend, Mom made a big pizza. It smelled wonderful.", "🍕"),
                Page("四个人，怎么分？妈妈把披萨切成四块，每人一块。", "Four people — how to share? Mom cut the pizza into four pieces, one for each person.", "🔪"),
                Page("每个人拿到四分之一，四个四分之一就是一个完整的披萨。", "Each person got one quarter. Four quarters make one whole pizza.", "➗"),
                Page("小宇又切了一块披萨的一半：这是二分之一，也是四分之二！", "Xiaoyu cut one piece in half: \"This is one half — and also two quarters!\"", "🤔"),
                Page("分披萨真好玩，分数原来藏在生活里。", "Sharing pizza is so much fun. Fractions are hiding in everyday life.", "😋"),
                Page("下次分蛋糕，小宇说：我来切，保证公平！", "Next time we share a cake, Xiaoyu said, \"I'll cut it — I promise it's fair!\"", "🍰")
            )
        ),
        Book(
            id = "brave-words",
            titleZh = "勇敢说出来",
            titleEn = "Say It Bravely",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.EMOTIONS,
            emoji = "💬",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("小雅心里有个小秘密：她很想参加讲故事比赛，可是不敢报名。", "Xiaoya had a little secret: she really wanted to join the storytelling contest, but she did not dare to sign up.", "🤫"),
                Page("秘密藏在心里，像一块小石头，沉甸甸的。", "The secret sat in her heart like a little stone, heavy and still.", "🪨"),
                Page("妈妈看出来了：把害怕说出来，害怕就会变小一点。", "Mom noticed: \"Say your fear out loud, and it will get a little smaller.\"", "💛"),
                Page("小雅深吸一口气：妈妈，我想试试讲故事比赛！", "Xiaoya took a deep breath: \"Mom, I want to try the storytelling contest!\"", "🎤"),
                Page("妈妈笑着抱住她：说出来，你已经勇敢了一大步。", "Mom hugged her with a smile: \"Saying it out loud is already a big brave step.\"", "🤗"),
                Page("比赛那天，小雅站在台上，声音又清楚又响亮。", "On the day of the contest, Xiaoya stood on the stage, her voice clear and strong.", "🌟")
            )
        ),
        Book(
            id = "traffic-light",
            titleZh = "红绿灯的约定",
            titleEn = "The Traffic Light Promise",
            ageGroup = AgeGroup.AGE_6_9,
            theme = Theme.SAFETY,
            emoji = "🚦",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("城市的路口站着一位红绿灯爷爷，红、黄、绿三盏灯轮流亮。", "At the city crossing stood Grandpa Traffic Light, its red, yellow and green lights taking turns.", "🚦"),
                Page("红灯停，绿灯行，黄灯亮了等一等——这是大家的约定。", "\"Red means stop, green means go, yellow means wait\" — that is everyone's promise.", "🤝"),
                Page("有一天，小明赶着上学，看见黄灯还想往前冲。", "One day, Xiaoming was rushing to school and wanted to dash across on a yellow light.", "🏃"),
                Page("红绿灯爷爷摇摇头：再急，也要等绿灯，安全比迟到重要。", "Grandpa Traffic Light shook his head: \"However rushed you are, wait for green. Safety matters more than being late.\"", "⚠️"),
                Page("小明停下脚步，等绿灯亮了才走，还提醒了身边的同学。", "Xiaoming stopped, waited for the green light, and reminded the classmate beside him too.", "👍"),
                Page("从此，路口多了一群遵守约定的小卫士。", "From then on, the crossing had a group of little guardians who kept the promise.", "🛡️")
            )
        )
    )

    fun byId(id: String): Book? = ALL_BOOKS.firstOrNull { it.id == id }

    /** 内置书 + 家长导入的书一起找（阅读器、我的、书架共用）。 */
    fun byId(id: String, imported: List<Book>): Book? =
        byId(id) ?: imported.firstOrNull { it.id == id }

    /** 全部书：内置 + 导入。 */
    fun allBooks(imported: List<Book>): List<Book> = ALL_BOOKS + imported

    /** 按书名搜索（中文或英文均可），含导入书。 */
    fun search(query: String, imported: List<Book>): List<Book> {
        val q = query.trim()
        if (q.isEmpty()) return allBooks(imported)
        return allBooks(imported).filter {
            it.titleZh.contains(q, ignoreCase = true) ||
                it.titleEn.contains(q, ignoreCase = true)
        }
    }

    /**
     * 解析家长导入的绘本 JSON（DataStore 里存的字符串）。
     * 格式：[{"id","titleZh","titleEn","age","theme","emoji","color","pages":[{"zh","en","emoji"}]}]
     * 解析失败返回空列表，不崩溃。
     */
    fun parseImported(json: String): List<Book> {
        return try {
            val arr = org.json.JSONArray(json)
            (0 until arr.length()).mapNotNull { i ->
                val obj = arr.getJSONObject(i)
                val pagesArr = obj.optJSONArray("pages") ?: return@mapNotNull null
                val pages = (0 until pagesArr.length()).map { j ->
                    val p = pagesArr.getJSONObject(j)
                    Page(
                        textZh = p.optString("zh"),
                        textEn = p.optString("en"),
                        emoji = p.optString("emoji", "🖼️"),
                        imageUri = p.optString("image").takeIf { it.isNotBlank() }
                    )
                }
                if (pages.isEmpty()) return@mapNotNull null
                Book(
                    id = obj.optString("id"),
                    titleZh = obj.optString("titleZh"),
                    titleEn = obj.optString("titleEn"),
                    ageGroup = AgeGroup.entries.firstOrNull {
                        it.name == obj.optString("age")
                    } ?: AgeGroup.AGE_4_6,
                    theme = Theme.entries.firstOrNull {
                        it.name == obj.optString("theme")
                    } ?: Theme.FRIENDSHIP,
                    emoji = obj.optString("emoji", "📖"),
                    color = obj.optLong("color", 0xFFFFE3EC),
                    pages = pages
                )
            }.filter { it.id.isNotBlank() && it.titleZh.isNotBlank() }
        } catch (_: Exception) {
            emptyList()
        }
    }

    /** 把导入书列表序列化回 JSON，存进 DataStore。 */
    fun toJson(books: List<Book>): String {
        val arr = org.json.JSONArray()
        books.forEach { book ->
            val obj = org.json.JSONObject()
            obj.put("id", book.id)
            obj.put("titleZh", book.titleZh)
            obj.put("titleEn", book.titleEn)
            obj.put("age", book.ageGroup.name)
            obj.put("theme", book.theme.name)
            obj.put("emoji", book.emoji)
            obj.put("color", book.color)
            val pagesArr = org.json.JSONArray()
            book.pages.forEach { page ->
                val p = org.json.JSONObject()
                p.put("zh", page.textZh)
                p.put("en", page.textEn)
                p.put("emoji", page.emoji)
                page.imageUri?.let { p.put("image", it) }
                pagesArr.put(p)
            }
            obj.put("pages", pagesArr)
            arr.put(obj)
        }
        return arr.toString()
    }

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
