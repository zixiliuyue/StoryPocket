package com.storypocket.app.data

/**
 * 内置绘本库（42 本，共 370 页，全部离线）。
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
            themes = setOf(Theme.BEDTIME, Theme.ANIMAL),
            emoji = "🐰",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("晚上，小兔子抬头一看，月亮不见了。她揉了揉眼睛，又看了一遍，天上只有几颗小星星。", "One night, Little Rabbit looked up, and the moon was gone. She rubbed her eyes and looked again, but only a few little stars were in the sky.", "🌙"),
                Page("小兔子有点着急，她跑过草地，跑过小河边。她大声喊：月亮，你在哪里呀？", "Little Rabbit felt worried. She ran across the grass and along the river, calling loudly, “Moon, where are you?”", "🐇"),
                Page("萤火虫提着小灯笼飞来了。他说：别着急，我陪你一起找月亮。", "The firefly flew over with a little lantern. “Don't worry,” he said. “I will help you look for the moon.”", "✨"),
                Page("他们来到大树下，问猫头鹰：你看见月亮了吗？猫头鹰摇摇头说：我只看见了云朵。", "They came to the big tree and asked the owl, “Have you seen the moon?” The owl shook his head. “I only saw the clouds.”", "🦉"),
                Page("小兔子抬头一看，云朵厚厚的，月亮一定躲在后面。她踮起脚尖，轻轻地说：月亮，快出来吧！", "Little Rabbit looked up. The clouds were thick, so the moon must be hiding behind them. She stood on tiptoe and whispered, “Moon, please come out!”", "☁️"),
                Page("云朵慢慢散开了，月亮露出了一只小眼睛，又露出了一张笑脸。原来月亮在和大家玩捉迷藏呢！", "Slowly the clouds drifted away. The moon peeked out with one little eye, and then showed a smiling face. It had been playing hide-and-seek all along!", "🏮"),
                Page("月亮又圆又亮，把银色的光洒在草地上。小兔子和萤火虫开心地跳起舞来。", "The moon was round and bright, pouring silver light over the grass. Little Rabbit and the firefly danced happily.", "🌕"),
                Page("小兔子爬回温暖的小床，对月亮说：晚安，月亮，明天晚上我们再一起玩。月亮眨了眨眼睛，好像在说晚安。", "Little Rabbit climbed into her warm little bed and said to the moon, “Good night, Moon. Let's play again tomorrow night.” The moon blinked, as if to say good night too.", "😴")
            )
        ),
        Book(
            id = "firefighter-bear",
            titleZh = "森林消防小熊",
            titleEn = "Forest Firefighter Bear",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.COURAGE, Theme.ANIMAL),
            emoji = "🐻",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("森林里，小熊正在采蘑菇，忽然闻到一股焦味。原来是野餐的人走后，留下了一点没熄灭的小火苗。", "In the forest, Little Bear was picking mushrooms when he suddenly smelled something burning. Some picnickers had left behind a small flame that was not put out.", "🔥"),
                Page("小火苗越烧越大，小熊的心怦怦直跳。他想起妈妈的话：遇到危险不要慌，要先告诉大家。", "The little flame grew bigger and bigger, and Little Bear's heart beat fast. He remembered Mom's words: “When there is danger, don't panic. Tell everyone first.”", "😟"),
                Page("小熊跑到大树下，用力摇响了大铃铛。他大声喊：着火啦，着火啦，快来帮忙！", "Little Bear ran to the big tree and rang the big bell hard: “Fire! Fire! Come and help!”", "🔔"),
                Page("小鸟听见了，飞快地衔来清水。小兔子搬来了沙子，小松鼠也抱来了一大堆树叶。", "The bird heard it and quickly brought water. The rabbit brought sand, and the squirrel carried a big pile of leaves.", "🐦"),
                Page("大家排成一排，小鸟洒水，兔子撒沙。小熊用大叶子扑打火苗。", "Everyone lined up in a row. The bird sprinkled water, the rabbit spread sand, and Little Bear patted the flames with big leaves.", "💧"),
                Page("火苗越来越小，终于扑的一声灭了。大家松了一口气，脸上都沾上了黑黑的灰。", "The flames grew smaller and smaller until, with a puff, they went out. Everyone breathed a sigh of relief, their faces smudged with black ash.", "🌲"),
                Page("小熊认真地说：以后大家野餐后，一定要把火完全熄灭。大家都点点头，把这句话记在了心里。", "Little Bear said seriously, “From now on, after a picnic, we must put the fire out completely.” Everyone nodded and kept those words in their hearts.", "🤔"),
                Page("夕阳下，大家一起吃蜂蜜庆祝，小鸟唱起了歌。小熊是森林里的小英雄，大家都为他鼓掌。", "At sunset, everyone shared honey to celebrate, and the bird sang a song. Little Bear was the forest's little hero, and everyone clapped for him.", "🍯"),
                Page("夜里，小熊躺在床上想：遇到危险要冷静，还要叫大人帮忙。明天，他要把灭火的办法告诉更多小伙伴。", "At night, Little Bear lay in bed and thought, “When there is danger, stay calm and call a grown-up.” Tomorrow, he would teach even more friends how to put out a fire.", "🌙")
            )
        ),
        Book(
            id = "penguin-courier",
            titleZh = "企鹅快递特工",
            titleEn = "Penguin Courier",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.FRIENDSHIP, Theme.ANIMAL),
            emoji = "🐧",
            color = 0xFFDFF3FF,
            pages = listOf(
                Page("南极的冰面上，企鹅快递员穿上制服，怀里抱着一个小包裹。今天他要给小海豹送一条新鲜的小鱼。", "On the Antarctic ice, the penguin courier put on his uniform and held a small parcel. Today he had to deliver a fresh little fish to the baby seal.", "📦"),
                Page("他滑得飞快，像一阵小旋风。冰面在脚下闪闪发光。", "He slid so fast, like a little whirlwind. The ice sparkled under his feet.", "⛸️"),
                Page("前面出现了一道宽宽的冰缝。企鹅深吸一口气，用力一跳，稳稳地落在了对岸。", "Ahead was a wide crack in the ice. The penguin took a deep breath, jumped hard, and landed safely on the other side.", "❄️"),
                Page("风越刮越大，雪花打在他的脸上。企鹅把包裹抱得更紧了，心里想：小海豹还在等我呢！", "The wind blew harder and snowflakes hit his face. The penguin hugged the parcel tighter and thought, “The baby seal is still waiting for me!”", "🌨️"),
                Page("终于，他看见了小海豹的家。小海豹正伸长脖子向这边张望。", "At last, he saw the baby seal's home. The baby seal was stretching its neck, looking this way.", "👀"),
                Page("小海豹打开包裹，里面是一条新鲜的小鱼，还带着凉凉的海水味。小海豹开心地跳了起来。", "The baby seal opened the parcel. Inside was a fresh little fish, smelling of the cool sea. The baby seal jumped for joy.", "🐟"),
                Page("小海豹说：谢谢你，企鹅快递员！你是我见过最勇敢的快递员。", "The baby seal said, “Thank you, Penguin Courier! You are the bravest courier I have ever seen.”", "🦭"),
                Page("企鹅挥挥翅膀，笑着说：不客气！下次还要准时送到，这是我的约定。", "The penguin waved his wings and smiled, “You're welcome! Next time, I will be on time again. That's my promise.”", "👋"),
                Page("回家的路上，夕阳把冰面染成了金色。企鹅哼着歌，心里暖暖的：帮助别人，真快乐！", "On the way home, the sunset turned the ice golden. The penguin hummed a song, feeling warm inside: helping others makes me so happy!", "🌇")
            )
        ),
        Book(
            id = "xiaobai-kitten",
            titleZh = "小白帮小猫找家",
            titleEn = "Xiaobai Helps the Kitten Home",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.FRIENDSHIP, Theme.ANIMAL),
            emoji = "🐱",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("清晨，小白抱着笔记本走过欧洲小镇的石板路。露水亮晶晶的。", "In the morning, Xiaobai walked along the stone streets of a small European town, hugging a notebook. The dew sparkled.", "🏘️"),
                Page("忽然，他听见一阵小小的哭声。一只小橘猫蹲在墙角，眼睛红红的，它迷路了，找不到家。", "Suddenly, he heard a tiny cry. A little orange kitten crouched in a corner, its eyes red. It was lost and could not find its home.", "😿"),
                Page("小白蹲下来，轻轻摸摸小猫的头：别哭，我陪你一起找家。小猫点点头，慢慢不哭了。", "Xiaobai crouched down and gently patted the kitten's head. “Don't cry. I'll help you find home.” The kitten nodded and slowly stopped crying.", "😊"),
                Page("小白打开笔记本里的地图，上面画着小镇的每一条小路。他们先去面包店问问，再去喷泉边看看。", "Xiaobai opened the map in the notebook, which showed every little street in the town. First they asked at the bakery, then they looked by the fountain.", "🗺️"),
                Page("面包店的阿姨说：我好像看见一只大猫在花园那边。小白和小猫赶紧向花园跑去。", "The lady at the bakery said, “I think I saw a big cat near the garden.” Xiaobai and the kitten hurried toward the garden.", "🥖"),
                Page("花园里，一只大橘猫正在晒太阳。小猫一眼就认出来了：妈妈！它开心地扑进妈妈怀里。", "In the garden, a big orange cat was sunbathing. The kitten knew her at once: “Mom!” It jumped happily into her arms.", "🐈"),
                Page("猫妈妈感激地说：谢谢你，小白，你是个善良的好孩子。她送给小白一朵小野花。", "The mother cat said gratefully, “Thank you, Xiaobai. You are a kind child.” She gave Xiaobai a little wildflower.", "🌼"),
                Page("夕阳下，小镇的动物们一起欢呼，小鸟唱歌，小狗摇尾巴。小白挥手告别，笔记本里又多了一个温暖的故事。", "At sunset, all the animals in town cheered together. The birds sang and the dog wagged its tail. Xiaobai waved goodbye, and his notebook gained another warm story.", "🌇"),
                Page("回到家，小白把小野花插进瓶子里。他想：帮助别人的人，心里也会开出一朵小花。", "Back home, Xiaobai put the wildflower in a bottle. He thought, “When you help others, a little flower blooms in your heart too.”", "💐")
            )
        ),
        Book(
            id = "fox-umbrella",
            titleZh = "小狐狸的红雨伞",
            titleEn = "Little Fox's Red Umbrella",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.FRIENDSHIP, Theme.ANIMAL),
            emoji = "🦊",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("下雨了，雨点滴答滴答。小狐狸撑着一把红雨伞走在林间小路上。", "It was raining. Raindrops pattered, and Little Fox walked along the forest path under a red umbrella.", "☔"),
                Page("小松鼠被雨淋湿了，尾巴上的毛都贴在了一起。小狐狸说：快到伞下来，别着凉！", "The little squirrel was soaked, its tail fur all stuck together. Little Fox said, “Come under my umbrella, or you'll catch a cold!”", "🐿️"),
                Page("小鸟飞来了，翅膀上挂着水珠，也钻进了伞下。小兔子跳着跑来，耳朵一甩一甩的。", "The bird flew in, water drops on its wings, and ducked under the umbrella. The rabbit hopped over, its ears flopping.", "🐇"),
                Page("红雨伞下挤满了好朋友。大家你看看我，我看看你，都笑了起来。", "The red umbrella was soon full of good friends. They looked at one another and all burst out laughing.", "😄"),
                Page("小狐狸说：伞虽然小，可是大家挤一挤，就都不会淋雨了。分享，就是把温暖分给更多人。", "Little Fox said, “The umbrella is small, but if we squeeze together, nobody gets wet. Sharing means giving warmth to more people.”", "❤️"),
                Page("雨越下越小，云朵慢慢散开。天边出现了一道弯弯的彩虹。", "The rain grew lighter and lighter. The clouds drifted away, and a rainbow arched across the sky.", "🌈"),
                Page("大家一起数彩虹的颜色：红、橙、黄、绿、青、蓝、紫。一共七种！", "Together they counted the colours of the rainbow: red, orange, yellow, green, cyan, blue and purple. Seven in all!", "🌈"),
                Page("小狐狸收起雨伞说：雨停了，我们一起去草地上玩吧！大家欢呼着跑向草地。", "Little Fox folded the umbrella. “The rain has stopped. Let's play on the grass!” Everyone cheered and ran to the meadow.", "🌼"),
                Page("从那以后，林间小路上常常能看到一把红雨伞，伞下总是一群好朋友。小狐狸说：分享一把伞，就能收获满满的快乐。", "From then on, a red umbrella could often be seen on the forest path, always sheltering a group of good friends. Little Fox said, “Sharing one umbrella brings so much happiness.”", "☀️")
            )
        ),
        Book(
            id = "owl-dark",
            titleZh = "不怕黑的小猫头鹰",
            titleEn = "The Little Owl Who Isn't Afraid of the Dark",
            ageGroup = AgeGroup.AGE_0_3,
            themes = setOf(Theme.COURAGE, Theme.ANIMAL),
            emoji = "🦉",
            color = 0xFFE4E0FF,
            pages = listOf(
                Page("天黑了，小猫头鹰站在树洞门口，有点害怕。他不敢飞出去。", "Night came. The little owl stood at the door of the tree hole, a little scared and not daring to fly out.", "🌑"),
                Page("妈妈轻轻抱住他说：别怕。黑夜里有星星，还有月亮陪着你。", "Mom hugged him gently. “Don't be afraid. In the dark night there are stars, and the moon is with you.”", "⭐"),
                Page("小猫头鹰张开翅膀，深吸一口气。他轻轻飞上了夜空。", "The little owl spread its wings and took a deep breath. He flew gently into the night sky.", "🪽"),
                Page("哇，星星一闪一闪，像一颗颗小眼睛在眨呀眨。夜晚原来这么美！", "Wow, the stars twinkled like little eyes blinking. The night was so beautiful!", "✨"),
                Page("他飞过小河，看见水面上有月亮的倒影。它像一面亮亮的镜子。", "He flew over the river and saw the moon's reflection on the water. It looked like a bright mirror.", "🌙"),
                Page("小猫头鹰看见萤火虫提着灯笼，听见小虫子在轻轻唱歌。黑夜一点也不可怕。", "The little owl saw fireflies carrying lanterns and heard little insects singing softly. The dark was not scary at all.", "✨"),
                Page("他飞回树洞，开心地说：妈妈，我看见星星和月亮了！夜晚真美！", "He flew back to the tree hole and said happily, “Mom, I saw the stars and the moon. The night is so beautiful!”", "🦉"),
                Page("从此，小猫头鹰再也不怕黑了。每天晚上，他都会勇敢地飞上夜空，和星星说晚安。", "From then on, the little owl was never afraid of the dark again. Every night, he flew bravely into the sky and said good night to the stars.", "🌟")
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
                Page("晚上，小明要睡觉了，牙刷小卫士跳出来说：别忘了刷牙！不刷牙，蛀牙怪兽会来捣乱的。", "At night, Xiaoming was going to bed. The toothbrush guardian jumped out: “Don't forget to brush your teeth! If you don't, the cavity monster will come and make trouble.”", "🪥"),
                Page("蛀牙怪兽偷偷跑来，躲在牙齿后面，想在牙齿上安家。它小声说：这里又甜又软，真舒服！", "The cavity monster sneaked in and hid behind the teeth, trying to make a home there. It whispered, “It's sweet and soft here. So cosy!”", "👾"),
                Page("小明拿起牙刷，挤上牙膏，上下左右，认真地刷呀刷。牙刷小卫士在一旁喊：左边刷刷，右边刷刷！", "Xiaoming picked up the toothbrush, squeezed on the toothpaste, and brushed up, down, left and right, carefully. The toothbrush guardian cheered, “Brush the left, brush the right!”", "🫧"),
                Page("泡沫越来越多，像一朵朵小白云。蛀牙怪兽吓得直哆嗦，藏也藏不住了。", "More and more foam appeared, like little white clouds. The cavity monster trembled with fear and could not hide any more.", "☁️"),
                Page("小明漱了漱口，又用牙线清理了牙缝。蛀牙怪兽被赶跑了，牙齿变得白白亮亮。", "Xiaoming rinsed his mouth and cleaned between his teeth with floss. The cavity monster ran away, and the teeth became white and bright.", "😁"),
                Page("牙刷小卫士高兴地说：你刷得真干净，牙齿们都笑了！小明照照镜子，也笑了。", "The toothbrush guardian said happily, “You brushed so well. All your teeth are smiling!” Xiaoming looked in the mirror and smiled too.", "🪞"),
                Page("第二天早上，小明一起床就主动去刷牙。妈妈夸他：你长大了，会照顾自己的牙齿了。", "The next morning, Xiaoming brushed his teeth as soon as he got up. Mom praised him: “You've grown up. You can take care of your own teeth now.”", "☀️"),
                Page("小明还教幼儿园的小伙伴怎么刷牙：要刷够两分钟。每个角落都不能放过。", "Xiaoming even taught his kindergarten friends how to brush: “Brush for two whole minutes, and don't miss any corner.”", "👦"),
                Page("从此，小明每天早晚都刷牙，牙齿一直很健康。牙刷小卫士说：坚持下去，你就是最棒的刷牙小卫士！", "From then on, Xiaoming brushed his teeth every morning and night, and his teeth stayed healthy. The toothbrush guardian said, “Keep it up, and you will be the best tooth-brushing guardian!”", "🦷")
            )
        ),
        Book(
            id = "octopus-concert",
            titleZh = "章鱼音乐会",
            titleEn = "Octopus Concert",
            ageGroup = AgeGroup.AGE_6_9,
            themes = setOf(Theme.EXPLORATION, Theme.ANIMAL),
            emoji = "🐙",
            color = 0xFFE8DFFF,
            pages = listOf(
                Page("深海里要开一场音乐会，章鱼是今晚的大明星。他紧张又兴奋，在家里练习了一整天。", "A concert was about to begin in the deep sea, and the octopus was tonight's big star. Nervous and excited, he had practised all day at home.", "🎶"),
                Page("章鱼用八条触手同时演奏架子鼓、钢琴和吉他。鼓声咚咚，琴声叮叮。", "The octopus played the drums, the piano and the guitar at the same time with eight arms. The drums went boom-boom, and the piano went ding-ding.", "🥁"),
                Page("海马吹起小号，小鱼们轻轻打着节拍。珊瑚随着音乐轻轻摇摆。", "The seahorse blew the trumpet, and the little fish kept the beat softly. The corals swayed gently with the music.", "🎺"),
                Page("忽然，章鱼的一条触手缠住了琴弦，音乐停了一下。大家都屏住了呼吸。", "Suddenly, one of the octopus's arms tangled in a guitar string, and the music stopped for a moment. Everyone held their breath.", "😮"),
                Page("章鱼没有慌，他轻轻解开触手。他笑着说：音乐会继续，快乐不能停！", "The octopus did not panic. He gently untangled his arm and smiled, “The show goes on. The fun must not stop!”", "😊"),
                Page("水母们一起发光，整个音乐厅变得亮晶晶。它像装满了小星星。", "The jellyfish glowed together, and the whole concert hall sparkled. It was as if the hall were full of little stars.", "💡"),
                Page("音乐越来越欢快，所有的海洋动物都跟着跳起舞来。连慢吞吞的海龟也扭起了身子。", "The music grew happier and happier, and all the sea animals danced along. Even the slow old turtle wiggled his body.", "💃"),
                Page("音乐会结束了，大家一起鼓掌，掌声像海浪一样一波一波。大家说：这是最棒的一晚！", "The concert ended, and everyone clapped like waves rolling in. Everyone said, “This was the best night ever!”", "🎉"),
                Page("章鱼向大家鞠了一躬：谢谢你们！只要用心练习，每个人都可以成为自己的大明星。", "The octopus bowed to everyone: “Thank you! If you practise with all your heart, anyone can be their own big star.”", "⭐")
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
                Page("小火箭站在发射台上，梦想有一天能飞上月亮。他每天晚上都望着月亮说：等着我，我一定会来！", "Little Rocket stood on the launch pad, dreaming of flying to the moon one day. Every night he looked at the moon and said, “Wait for me. I will come!”", "🚀"),
                Page("科学家们帮他检查身体，加满燃料。他们还给他装上了一面小旗子。", "The scientists checked him over and filled his fuel tank. They also gave him a little flag to carry.", "🔧"),
                Page("三、二、一，点火！小火箭冲向蓝天，尾巴拖着长长的火光。地面上的人们欢呼起来。", "Three, two, one, blast off! Little Rocket soared into the blue sky, a long flame trailing behind him. The people on the ground cheered.", "🔥"),
                Page("飞过云层，飞过星星，地球在身后变得越来越小。月亮却越来越近了。", "He flew past the clouds and past the stars. Earth grew smaller and smaller behind him, and the moon came closer and closer.", "🌟"),
                Page("月亮上坑坑洼洼，没有空气，也没有水。可是月亮的风景却美得让人不想眨眼。", "The moon was full of craters. It had no air and no water, but its view was so beautiful that you did not want to blink.", "🌕"),
                Page("小火箭轻轻落在月亮上，插上了一面小旗子。旗子在没有风的月亮上静静地立着。", "Little Rocket landed gently on the moon and planted the little flag. It stood quietly on the windless moon.", "🚩"),
                Page("从月亮上望地球，地球像一颗蓝色的宝石。上面有白白的云，还有蓝蓝的大海。", "From the moon, Earth looked like a blue jewel. It had white clouds and blue seas.", "🌍"),
                Page("小火箭给地球上的朋友们发回一张照片：看，我到月亮上啦！朋友们都为他欢呼。", "Little Rocket sent a photo back to his friends on Earth: “Look, I made it to the moon!” All his friends cheered for him.", "📸"),
                Page("小火箭说：只要努力，梦想真的可以实现。下一次，我还要飞得更远！", "Little Rocket said, “If you try hard, dreams really can come true. Next time, I will fly even farther!”", "💫")
            )
        ),
        Book(
            id = "turtle-map",
            titleZh = "海龟爷爷的海洋地图",
            titleEn = "Grandpa Turtle's Ocean Map",
            ageGroup = AgeGroup.AGE_6_9,
            themes = setOf(Theme.NATURE, Theme.ANIMAL),
            emoji = "🐢",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("海龟爷爷有一张很旧的海洋地图，上面画满了秘密。边角都卷了起来。", "Grandpa Turtle had a very old ocean map, full of secrets. Its corners were all curled up.", "🗺️"),
                Page("小海龟问：爷爷，地图上这个叉叉是什么意思？爷爷笑着说：那是珊瑚花园，是大海最美的地方。", "Little Turtle asked, “Grandpa, what does this X on the map mean?” Grandpa smiled: “That is the coral garden, the most beautiful place in the sea.”", "❓"),
                Page("第二天一早，他们背上小水壶，一起出发了。小海龟兴奋得直转圈。", "Early the next morning, they packed little water bottles and set off together. Little Turtle was so excited he swam in circles.", "🎒"),
                Page("他们游过海草森林。长长的海草像绿色的窗帘，轻轻拂过他们的背。", "They swam through the seaweed forest. The long seaweed hung like green curtains, brushing gently over their backs.", "🌊"),
                Page("他们穿过蓝色的海流，海流推着他们往前走。他们像坐上了一辆看不见的小火车。", "They crossed the blue currents, which pushed them forward. It felt like riding an invisible little train.", "🚂"),
                Page("路上，他们遇见了迷路的小丑鱼。海龟爷爷拿出地图，帮小丑鱼找到了回家的路。", "On the way, they met a lost clownfish. Grandpa Turtle took out the map and helped the little fish find its way home.", "🐠"),
                Page("终于，他们到了珊瑚花园。五颜六色的小鱼在跳舞，珊瑚像一座座彩色的小城堡。", "At last, they reached the coral garden. Colourful little fish were dancing, and the corals looked like little castles of every colour.", "🪸"),
                Page("海龟爷爷说：大海是大家的家，我们要好好爱护它。不要乱扔垃圾，不要伤害珊瑚。", "Grandpa Turtle said, “The sea is everyone's home. We must take good care of it. Don't litter, and don't hurt the corals.”", "💙"),
                Page("回到家，小海龟把珊瑚花园画进自己的小本子里。他说：长大后，我也要像爷爷一样，守护大海。", "Back home, Little Turtle drew the coral garden in his little notebook. He said, “When I grow up, I want to protect the sea, just like Grandpa.”", "📖")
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
                Page("一颗小种子躺在泥土里，做着一个大大的梦。它梦见：有一天，我要长成一棵大树。", "A little seed lay in the soil, dreaming a big dream: “One day, I will grow into a big tree.”", "🌰"),
                Page("春天来了，春雨落下来，小种子喝饱了水，伸出了一根小嫩芽。它小声说：好舒服呀！", "Spring came. The spring rain fell, and the little seed drank its fill and pushed out a tiny sprout. It whispered, “That feels so nice!”", "🌧️"),
                Page("太阳公公照着它，小嫩芽越长越高。它长出了两片绿绿的小叶子。", "The sun shone on it, and the little sprout grew taller and taller. It grew two little green leaves.", "☀️"),
                Page("夏天，蜜蜂飞来采蜜，蝴蝶在它身边跳舞。小苗一点也不孤单。", "In summer, bees came to gather nectar and butterflies danced around it. The little plant was never lonely.", "🦋"),
                Page("可是有一天，狂风吹来了，小苗被吹得东倒西歪。它咬咬牙，紧紧抓住泥土。", "But one day, a wild wind blew, and the little plant swayed this way and that. It gritted its teeth and held tight to the soil.", "🌬️"),
                Page("风停了，小苗发现自己的根扎得更深了，腰也挺得更直了。原来困难会让它变得更坚强。", "When the wind stopped, the little plant found its roots had grown deeper and its back straighter. Hard times had made it stronger.", "💪"),
                Page("秋天到了，小种子长成了一棵大树，结满了红红的果子。树枝伸向蓝蓝的天。", "Autumn came. The little seed had grown into a big tree, full of red fruit, its branches reaching for the blue sky.", "🌳"),
                Page("小鸟们飞来吃果子，还在树上安了家。小树开心极了：我长大了，还能帮助别人！", "The birds flew in to eat the fruit and built nests in the tree. The little tree was so happy: “I've grown up, and I can help others too!”", "🐦"),
                Page("冬天，果子掉进泥土，变成了新的小种子。大树笑着说：明年春天，又会有新的小苗长出来。", "In winter, the fruits fell into the soil and became new little seeds. The big tree smiled: “Next spring, new little sprouts will grow again.”", "❄️")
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
                Page("小火车第一次独自出门，心里有点紧张，车轮都轻轻发抖。他想：我真的可以吗？", "It was Little Train's first trip alone, and he felt a little nervous. Even his wheels trembled softly. He thought, “Can I really do it?”", "🚂"),
                Page("站长爷爷拍拍他的车头说：别怕，慢慢开。遇到困难就大声喊。", "The station master patted his front and said, “Don't be afraid. Go slowly, and shout loudly if you meet trouble.”", "👴"),
                Page("前面有一座高高的大山，挡住了去路。小火车深吸一口气说：我能行！", "Ahead was a tall mountain blocking the way. Little Train took a deep breath and said, “I can do it!”", "⛰️"),
                Page("呜呜呜，小火车用力爬呀爬，车轮转得飞快。烟囱冒出了一团团白烟。", "Chug, chug, chug! Little Train climbed hard. His wheels spun fast, and his chimney puffed out clouds of white smoke.", "💨"),
                Page("爬到一半，他累得想停下来。可是他想起站长爷爷的话，又鼓起劲继续往上爬。", "Halfway up, he was so tired he wanted to stop. But he remembered the station master's words and found the strength to keep climbing.", "😤"),
                Page("终于，他爬上了山顶！山风轻轻吹着，小火车开心地按响了汽笛：呜——我做到了！", "At last, he reached the top! The mountain breeze blew softly, and Little Train happily sounded his whistle: “Woo — I did it!”", "🎉"),
                Page("山那边是一片金色的花海，还有一道弯弯的彩虹。小火车看得入了迷。", "Beyond the mountain was a golden sea of flowers and a curving rainbow. Little Train gazed at it, lost in wonder.", "🌼"),
                Page("他把花海的照片带回车站，讲给所有的小火车听。小火车们都说：你真勇敢！", "He brought a photo of the flower sea back to the station and told all the little trains about it. They said, “You are so brave!”", "📸"),
                Page("小火车开心地笑了：勇敢一点，就能看到更美的风景。下一次，我还要去更远的地方！", "Little Train smiled happily: “Be a little braver, and you will see more beautiful views. Next time, I will go even farther!”", "🌈")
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
                Page("晚上，月亮变成了一只弯弯的小船，轻轻漂在天上。船边还挂着一盏小灯。", "At night, the moon turned into a little curved boat, floating gently in the sky. A little lamp hung at its side.", "🌙"),
                Page("小星星跳上船说：带我一起去旅行吧！月亮船点点头：上来吧，我们一起去看夜空。", "The little stars jumped aboard and said, “Take us on a trip!” The moon boat nodded: “Hop on. Let's see the night sky together.”", "⭐"),
                Page("月亮船轻轻摇呀摇，摇过云朵，摇过山顶。它还摇过一条亮亮的小河。", "The moon boat rocked gently, past the clouds and over the mountains. It also rocked across a bright little river.", "☁️"),
                Page("小动物们都睡着了，小兔子打着小呼噜。小鸟把头藏进翅膀里。", "All the little animals fell asleep. The rabbit snored softly, and the bird tucked its head under its wing.", "🐰"),
                Page("月亮船也慢了下来，轻轻靠了岸。船上的小星星一个一个闭上了眼睛。", "The moon boat slowed down too and gently came to shore. One by one, the little stars on board closed their eyes.", "😴"),
                Page("月亮船轻声说：晚安，小星星，晚安，小动物们。明天晚上，我们再一起旅行。", "The moon boat whispered, “Good night, little stars. Good night, little animals. Tomorrow night, we will travel again.”", "🌕"),
                Page("晚安，月亮船，明天晚上再见。天上的星星眨了眨眼睛，好像在说：晚安。", "Good night, Moon Boat. See you tomorrow night. The stars in the sky blinked, as if to say good night.", "💤")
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
                Page("下雨了，雨点滴答滴答，小雨穿上黄雨靴，准备出门。他看着镜子里神气的自己，笑了。", "It was raining. Raindrops pattered. Xiaoyu put on yellow rain boots and got ready to go out. He looked at himself in the mirror and smiled.", "🌧️"),
                Page("啪！他踩进一个小水坑，水花溅得老高，像一朵透明的小花。", "Splash! He jumped into a little puddle, and the water flew high like a clear little flower.", "💦"),
                Page("啪啪啪，一个水坑，两个水坑，三个水坑，数都数不过来。小雨笑得咯咯响。", "Splash, splash, splash! One puddle, two puddles, three puddles — too many to count. Xiaoyu giggled.", "👢"),
                Page("小雨又发现了一个大水坑，他后退两步，跑起来。他用力一跳，稳稳地落在水坑外面。", "Then Xiaoyu found a big puddle. He stepped back, ran, jumped hard, and landed safely beyond it.", "😄"),
                Page("玩累了，小雨抬头看看天。雨变小了，云朵后露出了一点点阳光。", "Tired from playing, Xiaoyu looked up. The rain had grown lighter, and a little sunshine peeked from behind the clouds.", "☀️"),
                Page("妈妈笑着说：回家要记得换干鞋子哦，不然脚丫会着凉的。小雨点点头，乖乖脱下雨靴。", "Mom smiled and said, “Remember to change into dry shoes when we get home, or your feet will catch a cold.” Xiaoyu nodded and took off his rain boots.", "🏠"),
                Page("小雨把雨靴放在门口，整整齐齐。他说：知道了，我会照顾好自己。明天雨停了，我们再一起去跳水坑！", "Xiaoyu lined his rain boots neatly by the door. He said, “I know. I can take care of myself, and when the rain stops tomorrow, let's jump in puddles again!”", "😊")
            )
        ),
        Book(
            id = "kitty-sleep",
            titleZh = "小猫的晚安歌",
            titleEn = "Kitty's Goodnight Song",
            ageGroup = AgeGroup.AGE_0_3,
            themes = setOf(Theme.BEDTIME, Theme.ANIMAL),
            emoji = "🐱",
            color = 0xFFFFE3EC,
            pages = listOf(
                Page("天黑了，小猫打了个大大的哈欠，眼睛都快睁不开了。今天玩了一整天，她好累呀。", "Night came. The kitten yawned a big yawn and could hardly keep her eyes open. She had played all day and was so tired.", "😽"),
                Page("妈妈轻轻唱起晚安歌：睡吧，睡吧，我的小宝贝。歌声像软软的云，飘进小猫的耳朵里。", "Mom sang a goodnight song softly: “Sleep, sleep, my little baby.” The song floated into the kitten's ears like a soft cloud.", "🎵"),
                Page("小猫缩成一团，尾巴盖住小鼻子。它只露出一只粉粉的小耳朵。", "The kitten curled into a ball, covering its little nose with its tail. Only one pink little ear showed.", "🛏️"),
                Page("月亮也闭上了眼睛，星星眨着眼守夜。窗外的小虫子不唱歌了。", "The moon closed its eyes too. The stars blinked on watch, and the little insects outside stopped singing.", "🌙"),
                Page("妈妈给小猫盖好小被子，轻轻亲了亲她的额头。她说：晚安，我的小宝贝。", "Mom tucked the little blanket around the kitten and kissed her forehead gently: “Good night, my little baby.”", "💛"),
                Page("小猫梦见了白天玩过的小球。小球在梦里滚呀滚，滚到了一片开满花的草地上。", "The kitten dreamed of the little ball she had played with. In the dream, the ball rolled and rolled onto a meadow full of flowers.", "⚽"),
                Page("晚安，小猫，做个甜甜的梦。明天太阳升起来，我们再一起玩。", "Good night, kitten. Have a sweet dream. When the sun rises tomorrow, we will play together again.", "💤")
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
                Page("奶奶蒸了一笼包子，热气腾腾，香气飘满了整个屋子：一个，两个，三个……一共十个！", "Grandma steamed a basket of buns. The steam rose and the smell filled the whole house: one, two, three… ten in all!", "🧺"),
                Page("小宝数了数，掰着手指头说：我吃两个，爷爷吃三个，奶奶吃两个。还剩几个？", "Xiaobao counted on his fingers: “I eat two, Grandpa eats three, Grandma eats two. How many are left?”", "🤔"),
                Page("他想了想：十减二等于八，八减三等于五。五减二等于三，还剩三个包子！", "He thought it over: “Ten minus two is eight, eight minus three is five, five minus two is three. Three buns are left!”", "🔢"),
                Page("爷爷笑着点头：算得真对！小宝高兴得拍起手来，觉得自己像个小数学家。", "Grandpa nodded with a smile: “Exactly right!” Xiaobao clapped happily. He felt like a little mathematician.", "👏"),
                Page("这时，门外传来了小伙伴的笑声。小宝看着剩下的三个包子，眼睛一亮。", "Just then, laughter came from outside the door. Xiaobao looked at the three buns left, and his eyes lit up.", "😮"),
                Page("小宝把剩下的包子分给邻居的小伙伴，一人一个，刚刚好。小伙伴们说：谢谢你，小宝！", "Xiaobao shared the rest of the buns with the neighbours' children, one each — just right. They said, “Thank you, Xiaobao!”", "🤝"),
                Page("奶奶夸他：会数数，还会分享，真棒！小宝挺起胸膛，心里甜甜的。", "Grandma praised him: “You can count and you can share. Wonderful!” Xiaobao puffed out his chest, feeling sweet inside.", "👵"),
                Page("晚上，小宝躺在床上数星星：一颗，两颗，三颗……数着数着，他想起了今天的包子。", "That night, Xiaobao lay in bed counting stars: one, two, three… As he counted, he thought of today's buns.", "🌟"),
                Page("他笑着进入了梦乡。梦里，包子们排着队，一个一个跳进他的小篮子里。", "He fell asleep smiling. In his dream, the buns lined up and hopped one by one into his little basket.", "💤")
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
                Page("形状小火车开来了，呜呜呜，车厢都是各种各样的形状。小朋友们都跑来围观。", "The shape train arrived — choo-choo! Its carriages were all different shapes, and the children ran over to look.", "🚂"),
                Page("圆形车厢圆滚滚，像个大大的轮子。它又像天上圆圆的月亮。", "The round carriage was chubby, like a big wheel. It looked like the round moon in the sky too.", "⭕"),
                Page("三角形车厢尖尖的，像一座小山。它又像一块香香的奶酪。", "The triangle carriage was pointy, like a little mountain. It looked like a piece of tasty cheese too.", "🔺"),
                Page("正方形车厢方方的，能装好多好多积木。它像一个神奇的大盒子。", "The square carriage was boxy and could hold lots and lots of blocks. It was like a magic big box.", "⬛"),
                Page("长方形车厢长长的，像一座小桥。它稳稳地架在两节车厢之间。", "The rectangle carriage was long, like a little bridge. It rested steadily between two carriages.", "🟦"),
                Page("小火车说：记住形状，搭积木就更厉害啦！小朋友们跟着小火车一起喊：圆形！三角形！正方形！", "Little Train said, “Remember the shapes, and you will be even better at building blocks!” The children shouted along: “Circle, triangle, square!”", "🧱"),
                Page("小火车开过小河，开过花丛。它把形状送到每一个小朋友的家里。", "The little train chugged past the river and through the flowers. It delivered shapes to every child's home.", "🌼"),
                Page("回到车站，小火车把车厢排得整整齐齐。它们像一串彩色的糖葫芦。", "Back at the station, the little train lined up its carriages neatly. They looked like a string of colourful candied fruit.", "🚉"),
                Page("小朋友们说明天还要来坐形状小火车。小火车按响汽笛：呜——明天见，形状小达人们！", "The children said they would come and ride the shape train again tomorrow. The little train blew its whistle: “Choo — see you tomorrow, little shape experts!”", "👋")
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
                Page("伸出小手，数一数：一个手指头，两个手指头，三个手指头……数到十，刚好数完。", "Hold out your hands and count: one finger, two fingers, three fingers… Count to ten, and you are done.", "🖐️"),
                Page("左手五个，右手五个，加起来一共十个！五个加五等于十，你学会了吗？", "Five on the left hand, five on the right. Ten in all! Five plus five is ten. Can you do it?", "✋"),
                Page("十个手指头能做什么？能画画，能搭积木，还能捏出一个小泥人。", "What can ten fingers do? They can draw pictures, build blocks, and pinch out a little clay figure.", "🎨"),
                Page("还能帮妈妈数碗筷：一个碗，一双筷子，两个小勺子。一家人吃饭，一个都不能少。", "They can help Mom count the bowls and chopsticks: one bowl, one pair of chopsticks, two little spoons. Everyone in the family must have a set.", "🥢"),
                Page("十个手指头还能玩游戏：石头剪刀布，还有影子戏。小手一动，墙上就出现了一只小兔子。", "Ten fingers can play games too: rock, paper, scissors, and shadow puppets. Move your little hands, and a rabbit appears on the wall.", "🐇"),
                Page("大拇指最有力，食指会指路，中指最高。无名指戴着戒指，小拇指最爱拉钩钩。", "The thumb is the strongest, the index finger points the way, and the middle finger is the tallest. The ring finger wears the ring, and the little finger loves to make pinky promises.", "👍"),
                Page("拉钩钩，一百年，不许变！小朋友们拉起小拇指，定下了小小的约定。", "“Pinky promise, for a hundred years, no changing!” The children hooked little fingers and made a little promise.", "🤙"),
                Page("睡觉前，妈妈数着小宝的十个手指头：一个，两个……数完十个，小宝就进入了梦乡。", "Before bed, Mom counted Xiaobao's ten fingers: one, two… When she reached ten, Xiaobao had fallen asleep.", "💤"),
                Page("小手真能干，数数真有趣！明天，十个手指头还要帮妈妈做更多的事情呢。", "Little hands are so clever, and counting is so much fun! Tomorrow, ten little fingers will help Mom do even more.", "👏")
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
                Page("今天，小乌云很生气，脸鼓得像个气球。眉毛都拧在了一起。", "Today, the little dark cloud was very angry. Its face puffed up like a balloon, and its eyebrows were all scrunched together.", "😤"),
                Page("它气呼呼地飘来飘去，谁都不想理。它连最喜欢的小鸟也不理了。", "It floated around angrily, not wanting to talk to anyone. It would not even talk to its favourite little bird.", "🌩️"),
                Page("小鸟飞过来问：你怎么了呀？小乌云哼了一声，转过身去，一句话也不说。", "The bird flew over: “What's wrong?” The little cloud huffed and turned away without a word.", "🐦"),
                Page("太阳问：你为什么生气呀？说出来会好一点，心里就不会这么闷了。", "The sun asked, “Why are you angry? Talking about it helps. Your heart won't feel so stuffy.”", "☀️"),
                Page("小乌云小声说：我的雨下错了地方，浇湿了小兔子的野餐……它越说越小声。", "The little cloud said quietly, “My rain fell in the wrong place and soaked the rabbit's picnic…” Its voice grew softer and softer.", "💧"),
                Page("太阳笑了：没关系呀，雨本来就会落到不同的地方。小兔子不会怪你的。", "The sun smiled: “It doesn't matter. Rain falls in different places all the time. The rabbit won't blame you.”", "😊"),
                Page("小乌云想了想，决定去向小兔子道歉。小兔子笑着说：没关系，雨后我们看到了彩虹呀！", "The little cloud thought it over and went to say sorry to the rabbit. The rabbit smiled: “It's okay! After the rain, we saw a rainbow!”", "🐇"),
                Page("小乌云的心一下子亮了，脸上的乌云慢慢散开。它露出了一点点阳光。", "The little cloud's heart lit up at once. The gloom on its face drifted away, and a little sunshine showed through.", "🌈"),
                Page("从此，小乌云生气的时候，都会先说出来。它知道：说出来，心里就亮了。", "From then on, whenever the little cloud felt angry, it spoke up first. It knew: once you say it, your heart feels lighter.", "☀️")
            )
        ),
        Book(
            id = "shy-turtle",
            titleZh = "害羞的小乌龟",
            titleEn = "The Shy Little Turtle",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.EMOTIONS, Theme.ANIMAL),
            emoji = "🐢",
            color = 0xFFDFFFEA,
            pages = listOf(
                Page("小乌龟很害羞，一见到生人就把头缩进壳里。它连小眼睛都不敢露出来。", "The little turtle was very shy. Whenever it met someone new, it pulled its head into its shell and did not even dare show its little eyes.", "🐢"),
                Page("幼儿园开学了，小乌龟躲在妈妈身后。他小声说：妈妈，我不敢进去。", "Kindergarten started. The little turtle hid behind Mom and whispered, “Mom, I don't dare go in.”", "🏫"),
                Page("妈妈蹲下来，轻轻说：没关系，妈妈陪你走到门口。你可以先看看。", "Mom crouched down and said softly, “It's okay. Mom will walk you to the door. You can look first.”", "💛"),
                Page("小兔子走过来说：你好，我叫小兔子，一起玩吧！我带你去看幼儿园的小花园。", "Little Rabbit came over: “Hello, I'm Little Rabbit. Let's play together! I'll show you the kindergarten garden.”", "🐇"),
                Page("小乌龟慢慢探出头，小声说：你好……我叫小乌龟。他的声音像蚊子一样小。", "The little turtle slowly peeked out and whispered, “Hello… I'm Little Turtle.” His voice was as tiny as a mosquito's.", "😊"),
                Page("小兔子一点也不笑他，还拉着他一起堆沙堡、荡秋千。原来打招呼一点也不难。", "Little Rabbit did not laugh at him at all. She took him to build sandcastles and swing together. Saying hello was not hard at all.", "🏰"),
                Page("中午，小乌龟和小兔子一起吃午饭。他们还分给对方一块小饼干。", "At lunch, the little turtle and the little rabbit ate together. They shared a biscuit with each other.", "🍪"),
                Page("放学了，小乌龟跑到妈妈身边。他大声说：妈妈，我交到好朋友啦！", "When school ended, the little turtle ran to Mom and said loudly, “Mom, I made a good friend!”", "🎉"),
                Page("从此，小乌龟再也不怕打招呼了。他知道：先伸出手，朋友就会向你走来。", "From then on, the little turtle was never afraid to say hello again. He knew: reach out first, and friends will come to you.", "🤝")
            )
        ),
        Book(
            id = "sad-bear",
            titleZh = "难过的小熊",
            titleEn = "Sad Little Bear",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.EMOTIONS, Theme.ANIMAL),
            emoji = "🐻",
            color = 0xFFFFDCDC,
            pages = listOf(
                Page("小熊最喜欢的风筝被风吹走了，越飞越高，最后变成了一个小点点。他难过得想哭。", "Little Bear's favourite kite was blown away by the wind. It flew higher and higher until it became a tiny dot. He felt so sad he wanted to cry.", "🪁"),
                Page("妈妈抱抱他说：难过的时候，哭一会儿也没关系。眼泪会把难过带走一点点。", "Mom hugged him and said, “When you are sad, it is okay to cry for a while. Tears carry a little of the sadness away.”", "🤗"),
                Page("小熊哭了一会儿，擦擦眼泪，又吸了吸鼻子。他想：风筝没了，可是我还可以再做一个！", "Little Bear cried for a while, wiped his tears, and sniffled. He thought, “The kite is gone, but I can make another one!”", "😢"),
                Page("他找来彩纸、竹条和绳子，坐在院子里认认真真地做起来。妈妈在一旁帮他扶着竹条。", "He found coloured paper, bamboo sticks and string, and sat in the yard making one carefully. Mom held the bamboo sticks steady for him.", "✂️"),
                Page("做着做着，小熊想起了原来的风筝：新风筝要画一只大大的笑脸。它还要系上长长的尾巴。", "As he worked, Little Bear thought of the old kite: the new one would have a big smiley face. It would have a long tail too.", "🎨"),
                Page("他用彩纸、竹条做了一个更漂亮的大风筝。它比原来的还要大，还要亮。", "He made an even prettier big kite from coloured paper and bamboo sticks. It was bigger and brighter than the old one.", "🪁"),
                Page("风来了，小熊拉着线跑起来。风筝一下子飞上了天，尾巴在风里快乐地跳舞。", "The wind came. Little Bear ran with the string, and the kite flew into the sky, its tail dancing happily in the wind.", "💨"),
                Page("风筝飞得比以前更高。小熊开心地笑了起来：我做的风筝飞起来啦！", "The kite flew even higher than before. Little Bear laughed happily: “The kite I made is flying!”", "😄"),
                Page("从此，小熊知道了：难过的时候可以哭一哭。哭完想想办法，事情总会有新的转机。", "From then on, Little Bear knew: when you are sad, you may cry. After crying, think of a way, and things will always take a new turn.", "🌈")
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
                Page("小乐有一辆最喜欢的小汽车。它红红的，跑得飞快，谁都不让碰。", "Xiaole had a favourite toy car. It was red and super fast, and he let nobody touch it.", "🚗"),
                Page("小伙伴豆豆想玩一会儿，小乐摇摇头：不行，这是我的！豆豆失望地低下了头。", "His friend Doudou wanted to play for a while. Xiaole shook his head: “No, it's mine!” Doudou lowered his head, disappointed.", "🙅"),
                Page("豆豆难过地走了，小乐一个人玩。可是小汽车跑来跑去，他却觉得有点无聊。", "Doudou walked away sadly. Xiaole played alone, but even as the little car zoomed around, he felt a little bored.", "😔"),
                Page("妈妈走过来说：玩具一个人玩是开心，两个人玩会更开心。你想试试吗？", "Mom came over and said, “Playing with a toy alone is fun, but playing together is even more fun. Want to try?”", "💛"),
                Page("小乐想了想，拿起小汽车向豆豆家走去。豆豆正在门口画画，看见小乐，眼睛亮了。", "Xiaole thought it over, picked up the little car, and walked to Doudou's house. Doudou was drawing by the door, and his eyes lit up when he saw Xiaole.", "🚶"),
                Page("小乐把小汽车递给豆豆：我们一起玩吧！你先开，我再开。豆豆高兴地点点头。", "Xiaole handed the car to Doudou: “Let's play together! You drive first, then me.” Doudou nodded happily.", "🤝"),
                Page("两个人一起玩，小汽车跑得更快，笑声也更多了。他们还搭了一个小赛车场。", "Playing together, the little car ran faster and their laughter grew louder. They even built a little racetrack.", "🏁"),
                Page("豆豆也把自己的积木拿出来。他们和小乐一起搭了一座高高的大楼。", "Doudou brought out his blocks too. Together they built a tall, tall tower.", "🧱"),
                Page("从此，小乐和豆豆成了最好的朋友。小乐说：分享不是失去，是收获了更多的快乐。", "From then on, Xiaole and Doudou were best friends. Xiaole said, “Sharing is not losing. It is gaining even more happiness.”", "😄")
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
                Page("公园里，小琪手里攥着一只红气球，紧紧的。红气球在阳光下亮亮的。", "In the park, Xiaoqi held a red balloon tightly in her hand. The red balloon shone in the sunshine.", "🎈"),
                Page("一阵风吹来，气球挣脱了，越飞越高。它飞过了大树，飞向了蓝天！", "A gust of wind blew, and the balloon slipped away, flying higher and higher. It flew past the trees and into the blue sky!", "💨"),
                Page("小琪想哭，可是她想起妈妈的话。她想：遇到事情先别慌，要想一想办法。", "Xiaoqi wanted to cry, but she remembered Mom's words: “Don't panic when something happens. Think of a way.”", "🤔"),
                Page("她深吸一口气，擦擦眼睛，开始想办法。她想：气球飞得太高了，我一个人够不着。", "She took a deep breath, wiped her eyes, and started thinking: “The balloon is too high. I can't reach it alone.”", "😮"),
                Page("她跑去找公园的叔叔，大声说：叔叔，我的气球飞到树上啦！请帮帮我！", "She ran to the park keeper and said loudly, “Sir, my balloon flew into the tree! Please help me!”", "👨"),
                Page("叔叔笑着说：别急，我有办法。他拿来一根长杆子，轻轻一钩，够到了气球的绳子。", "The keeper smiled: “Don't worry, I have a way.” He brought a long pole, hooked it gently, and caught the balloon's string.", "🎣"),
                Page("气球慢慢落下来，小琪一把抓住绳子，开心地跳了起来。她大声说：我的气球回来啦！", "The balloon floated slowly down. Xiaoqi grabbed the string and jumped for joy: “My balloon is back!”", "😄"),
                Page("小琪开心地说：谢谢叔叔！下次我要把绳子系在手腕上，再也不会让它飞走了。", "Xiaoqi said happily, “Thank you! Next time I will tie the string around my wrist so it will never fly away again.”", "🎀"),
                Page("回家的路上，小琪紧紧攥着气球。她想：遇到事情不慌张，找大人帮忙，就能想出办法来。", "On the way home, Xiaoqi held the balloon tight. She thought, “When something happens, don't panic. Ask a grown-up for help, and you will find a way.”", "🌇")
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
                Page("走到路口，小安停下来，先看红绿灯。妈妈说过：过马路，第一步就是停下来看看。", "At the crossing, Xiao'an stopped and looked at the traffic light first. Mom always said, “Before crossing the road, the first step is to stop and look.”", "🚦"),
                Page("红灯亮了，汽车在走，小朋友要等一等。小安站在路边，乖乖地数着：一、二、三……", "The light was red and the cars were moving. Children must wait. Xiao'an stood at the roadside, counting patiently, “One, two, three…”", "🔴"),
                Page("一辆小汽车停下来，司机叔叔向他挥挥手。他好像在说：别急，慢慢等。", "A little car stopped, and the driver waved at him, as if to say, “Don't rush. Wait patiently.”", "🚗"),
                Page("绿灯亮了，小安拉着妈妈的手，走斑马线过马路。他走得稳稳的，一点也不跑。", "The light turned green. Xiao'an held Mom's hand and crossed on the zebra crossing. He walked steadily and did not run at all.", "🟢"),
                Page("走到一半，小安还左右看了看。他确认没有车开过来，才继续往前走。", "Halfway across, Xiao'an looked left and right. He made sure no car was coming, and then kept walking.", "👀"),
                Page("过了马路，小安松了一口气。他回头看看斑马线，像一条白白的长地毯。", "Once across, Xiao'an breathed a sigh of relief. He looked back at the zebra crossing, like a long white carpet.", "😌"),
                Page("小安说：过马路不跑不闹，左右看看再走。拉着大人的手最安全。", "Xiao'an said, “Don't run or play while crossing. Look left and right, then walk, and hold a grown-up's hand — that's the safest way.”", "🤝"),
                Page("第二天，小安还教幼儿园的小伙伴：红灯停，绿灯行。我们走路要走斑马线。", "The next day, Xiao'an taught his kindergarten friends, “Red means stop, green means go, and always use the zebra crossing.”", "🏫"),
                Page("小安说：遵守规则，过马路就很安全！从此，他成了幼儿园里有名的安全小卫士。", "Xiao'an said, “Follow the rules, and crossing the road is safe!” From then on, he was the kindergarten's famous little safety guardian.", "✅")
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
                Page("幼儿园门口，一个陌生叔叔走过来说：小朋友，我带你去买糖果。糖果可甜啦！", "Outside kindergarten, a stranger walked over and said, “Little one, come with me and I'll buy you sweets. They're so yummy.”", "🍬"),
                Page("小豆摇摇头，大声说：妈妈说过，不跟陌生人走！他往后退了一步，离叔叔远了一点。", "Xiaodou shook his head and said loudly, “Mom says never go with strangers!” He stepped back, moving a little farther from the man.", "🙅"),
                Page("叔叔又说：你妈妈让我来接你，快跟我走吧。小豆想了想：妈妈从来没有让不认识的人来接我。", "The man said, “Your mom asked me to pick you up. Come with me.” Xiaodou thought, “Mom never sends someone I don't know to pick me up.”", "🤔"),
                Page("小豆说：那你先告诉我妈妈叫什么？叔叔支支吾吾，答不上来。", "Xiaodou asked, “Then tell me Mom's name first?” The man mumbled and could not answer.", "😮"),
                Page("小豆又问：那你知道我家住在哪里吗？叔叔的脸红了，一句话也说不出来。", "Xiaodou asked again, “Do you know where I live?” The man's face turned red, and he could not say a word.", "🏠"),
                Page("小豆赶紧跑回老师身边，大声说：老师，有个陌生人要带我走！老师马上走了过来。", "Xiaodou quickly ran back to the teacher and shouted, “Teacher, a stranger wants to take me away!” The teacher came over at once.", "🏃"),
                Page("陌生叔叔一看老师来了，转身就走了。老师抱住小豆说：别怕，你做得非常棒！", "When the stranger saw the teacher coming, he turned and left. The teacher hugged Xiaodou: “Don't be afraid. You did brilliantly!”", "👩‍🏫"),
                Page("回到家，小豆把事情告诉了妈妈。妈妈说：记住，遇到陌生人要找大人帮忙，千万不要跟他走。", "Back home, Xiaodou told Mom what had happened. Mom said, “Remember, if a stranger talks to you, find a grown-up. Never go with them.”", "💛"),
                Page("从此，小豆把这句话记在了心里。他还告诉小伙伴们：不认识的人给糖也不能要，不跟陌生人走！", "From then on, Xiaodou kept those words in his heart. He told his friends too: “Never take sweets from someone you don't know, and never go with a stranger!”", "👏")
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
                Page("厨房里突然冒出浓烟，小火苗窜了起来，锅里的油噼啪作响。妈妈不在家，小明一个人有点害怕。", "Suddenly, thick smoke came from the kitchen, and little flames jumped up. The oil in the pan crackled. Mom was not home, and Xiaoming felt a little scared alone.", "💨"),
                Page("小明想起幼儿园的消防演习：遇到火灾不要慌。你要先大声喊人。", "Xiaoming remembered the fire drill at kindergarten: “In a fire, don't panic. Shout loudly for help first.”", "🧠"),
                Page("小明没有慌，他大声喊：着火啦，快跑！邻居的阿姨听见了，赶紧跑了过来。", "Xiaoming did not panic. He shouted loudly, “Fire! Run!” The neighbour heard him and rushed over.", "📢"),
                Page("他弯下腰，用湿毛巾捂住口鼻，沿着墙边往外走。烟在上面，他在下面，呼吸一点也不难受。", "He bent low, covered his nose and mouth with a wet towel, and walked out along the wall. The smoke stayed above him, so breathing was not hard at all.", "🧣"),
                Page("跑到安全的地方，他马上告诉大人。邻居阿姨还帮他拨打了119。", "Once safe, he told a grown-up right away. The neighbour helped him call 119.", "📞"),
                Page("消防员叔叔很快就来了，他们用水枪扑灭了火。他们还检查了厨房。", "The firefighters arrived quickly. They put out the fire with their hoses and checked the kitchen.", "🧑‍🚒"),
                Page("消防员叔叔摸摸小明的头说：遇到火灾不躲藏，快跑出去找大人。你真聪明！", "The firefighter patted Xiaoming's head: “In a fire, don't hide — run out and find a grown-up. Very smart!”", "👍"),
                Page("妈妈回到家，紧紧抱住小明：你真勇敢，妈妈为你骄傲！小明点点头，心里暖暖的。", "When Mom came home, she hugged Xiaoming tight: “You were so brave. Mom is proud of you!” Xiaoming nodded, feeling warm inside.", "🤗"),
                Page("从此，小明记住了：着火不要慌，弯腰捂口鼻，跑到安全处找大人。他还把这些办法画成了一张画，贴在幼儿园里。", "From then on, Xiaoming remembered: don't panic in a fire, bend low and cover your nose and mouth, run to safety and find a grown-up. He even drew these steps in a picture and put it up at kindergarten.", "🖼️")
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
                Page("春节到了，家家户户贴上红红的春联，窗户上还贴着大大的福字。年味满满的。", "Spring Festival is here. Every home puts up red spring couplets, and big Fu characters decorate the windows. The New Year spirit is everywhere.", "🏮"),
                Page("奶奶包饺子，爸爸贴福字，妈妈做年夜饭。小宝也来帮忙，帮奶奶捏饺子边。", "Grandma makes dumplings, Dad puts up the Fu character, and Mom cooks the New Year's Eve dinner. Xiaobao helps too, pinching the edges of the dumplings for Grandma.", "🥟"),
                Page("年夜饭做好了，有鱼，有饺子，还有香香的汤圆。一家人围坐在一起，吃得开开心心。", "The New Year's Eve dinner is ready: fish, dumplings, and sweet tangyuan. The whole family sits together and eats happily.", "🍲"),
                Page("吃完饭，大家一起看烟花。烟花在天上开出一朵朵五颜六色的花，孩子们拍手欢呼。", "After dinner, everyone watches the fireworks. They bloom in the sky like colourful flowers, and the children clap and cheer.", "🎆"),
                Page("爷爷给孩子们发红包：新年快乐，健康长大！孩子们接过红包，开心地说：谢谢爷爷！", "Grandpa gives the children red envelopes: “Happy New Year, grow up healthy!” The children take them and say happily, “Thank you, Grandpa!”", "🧧"),
                Page("晚上，孩子们穿上新衣服，和爸爸妈妈一起守岁。他们听爷爷讲过去的故事。", "At night, the children put on new clothes and stay up with Mom and Dad. They listen to Grandpa's stories from long ago.", "👴"),
                Page("噼里啪啦，鞭炮声里，新的一年开始啦！大家互相拜年：新年好！万事如意！", "Crackle, crackle! In the sound of firecrackers, the new year begins! Everyone greets one another: “Happy New Year, and may all go well!”", "🎉"),
                Page("第二天，小宝和小伙伴们一起放鞭炮、舞龙灯。整个小镇都热热闹闹的。", "The next day, Xiaobao sets off firecrackers and dances with the dragon lantern together with his friends. The whole town is buzzing with joy.", "🐉"),
                Page("春节真美好，一家人在一起，就是最幸福的事。小宝说：明年春节，我还要和全家人一起过！", "Spring Festival is so wonderful. Being together as a family is the happiest thing of all. Xiaobao said, “Next Spring Festival, I want to be with my whole family again!”", "❤️")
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
                Page("中秋节到了，月亮又大又圆，像个大月饼挂在天上。它把院子照得亮亮的。", "Mid-Autumn Festival is here. The moon is big and round, like a giant mooncake hanging in the sky, lighting up the yard.", "🌕"),
                Page("妈妈拿出月饼，有豆沙的，有蛋黄的，还有五仁的。每一种都香香甜甜。", "Mom brought out the mooncakes: red bean, salted egg yolk, and five-nut. Every kind smelled sweet and delicious.", "🥮"),
                Page("爸爸把月饼切成小块，一家人分着吃。小月说：豆沙的最甜，蛋黄的最香！", "Dad cut the mooncakes into small pieces for everyone to share. Xiaoyue said, “The red bean one is the sweetest, and the egg yolk one smells the best!”", "🔪"),
                Page("一家人坐在院子里，一边吃月饼，一边赏月。爷爷讲起了嫦娥奔月的故事。", "The family sat in the yard, eating mooncakes and admiring the moon. Grandpa told the story of Chang'e flying to the moon.", "🏡"),
                Page("小月问：月亮上真的有嫦娥吗？还有一只白白的玉兔吗？妈妈笑着说：那是美丽的传说。", "Xiaoyue asked, “Is Chang'e really on the moon? And is there a white jade rabbit too?” Mom smiled: “That is a beautiful legend.”", "🌙"),
                Page("奶奶说：以前的人看月亮，就会想起远方的家人。所以中秋节要一家人团团圆圆。", "Grandma said, “Long ago, when people looked at the moon, they thought of family far away. That is why Mid-Autumn is a time for family to be together.”", "👵"),
                Page("小月抬头看着月亮，小声说：月亮啊月亮。请你把我的祝福带给远方的亲人。", "Xiaoyue looked up at the moon and whispered, “Moon, please carry my wishes to our family far away.”", "💛"),
                Page("月亮好像听懂了，变得更圆更亮了。一家人笑着举起月饼：中秋快乐！", "The moon seemed to understand and grew rounder and brighter. The family raised their mooncakes with a smile: “Happy Mid-Autumn!”", "😊"),
                Page("月圆人团圆，中秋节真美好。小月说：明年中秋，我还要和全家人一起吃月饼、赏月亮。", "When the moon is full, the family is together. Mid-Autumn is wonderful. Xiaoyue said, “Next Mid-Autumn, I want to eat mooncakes and watch the moon with my whole family again.”", "🥮")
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
                Page("端午节到了，河边要举行龙舟赛。锣鼓声从很远的地方就传了过来。", "Dragon Boat Festival is here. A dragon boat race will be held on the river, and the drums can be heard from far away.", "🚣"),
                Page("红队和绿队的龙舟都准备好了，龙头高高抬起。队员们握紧船桨，个个精神抖擞。", "The red team and the green team were ready. The dragon heads stood high, and the rowers gripped their paddles, full of energy.", "🛶"),
                Page("岸上的人们挤得满满的，小朋友骑在爸爸肩上。他们挥着小旗子，大声喊：加油！", "The riverbank was packed with people. Children sat on their dads' shoulders, waving little flags and shouting, “Go, go!”", "📣"),
                Page("锣一响，龙舟像箭一样冲了出去！船桨一起一落，水花飞溅，鼓声越来越响。", "The gong sounded, and the dragon boats shot forward like arrows! The paddles rose and fell together, water splashed, and the drums beat louder and louder.", "🥁"),
                Page("红队领先了一点，绿队紧紧追着，谁也不肯让谁。河面上，两条龙你追我赶。", "The red team pulled a little ahead, and the green team chased close behind. Neither would give way, and the two dragons raced neck and neck.", "🐉"),
                Page("岸上的人们大声加油：加油！加油！喊声一浪高过一浪，连小鸟都飞来看热闹了。", "People on the bank cheered loudly, “Go, go!” The cheers rose higher and higher, and even the birds flew over to watch.", "👏"),
                Page("最后一刻，红队第一个冲过了终点！队员们举起船桨欢呼，岸上的人们也跟着鼓掌。", "At the last moment, the red team crossed the finish line first! The rowers raised their paddles and cheered, and the crowd clapped along.", "🏆"),
                Page("比赛结束了，大家一起吃粽子。粽子香香甜甜的，有红枣的，有豆沙的，小朋友们吃得满嘴都是糯米。", "The race ended, and everyone ate zongzi together. The sticky rice dumplings were sweet and fragrant — red date, red bean — and the children ate until their mouths were full of sticky rice.", "🍙"),
                Page("爷爷说：端午节是为了纪念屈原，赛龙舟、吃粽子是我们的传统。小朋友们点点头：明年我们还要来看龙舟赛！", "Grandpa said, “Dragon Boat Festival remembers Qu Yuan. Racing dragon boats and eating zongzi are our traditions.” The children nodded: “Next year, we will watch the race again!”", "❤️")
            )
        ),
        Book(
            id = "bee-honey",
            titleZh = "小蜜蜂采蜜",
            titleEn = "Little Bee's Honey",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.NATURE, Theme.ANIMAL),
            emoji = "🐝",
            color = 0xFFFFF3D6,
            pages = listOf(
                Page("清晨，小蜜蜂嗡嗡地飞出蜂巢，去花丛采蜜。太阳刚刚升起，露水还在花瓣上闪闪发光。", "In the morning, the little bee buzzed out of the hive to gather nectar from the flowers. The sun had just risen, and dew still sparkled on the petals.", "🌸"),
                Page("她停在一朵向日葵上，轻轻吸了一口花蜜。她又停在薰衣草上，采了一点点紫色的花粉。", "She landed on a sunflower and sipped the sweet nectar. Then she stopped on the lavender to gather a little purple pollen.", "🌻"),
                Page("采满一篮花蜜，小蜜蜂回到蜂巢，跳起舞来。她告诉伙伴们花在哪里。", "With her basket full, the little bee flew back to the hive and danced. She told her friends where the flowers were.", "💃"),
                Page("蜜蜂们看懂了舞蹈，一起飞出蜂巢，向着花丛飞去。大家分工合作，有的采蜜，有的酿蜜。", "The bees understood the dance and flew out of the hive together toward the flowers. They worked as a team: some gathered nectar, and some made honey.", "🐝"),
                Page("可是有一天，天空下起了大雨，蜜蜂们不能出门。他们只能躲在蜂巢里等雨停。", "But one day, heavy rain fell, and the bees could not go out. They could only hide in the hive and wait for the rain to stop.", "🌧️"),
                Page("雨停了，太阳出来了。蜜蜂们又飞了出去，比以前采得更多了。", "When the rain stopped and the sun came out, the bees flew out again. They gathered even more than before.", "☀️"),
                Page("蜜蜂们一起努力，酿出了香香甜甜的蜂蜜。蜂蜜金黄金黄的，像装满了阳光。", "The bees worked together and made sweet, fragrant honey. It was golden yellow, as if it were full of sunshine.", "🍯"),
                Page("小蜜蜂把蜂蜜送给生病的小松鼠。小松鼠喝了蜂蜜，身体慢慢好了起来。", "Little Bee gave some honey to the sick little squirrel. After drinking it, the squirrel slowly got better.", "🐿️"),
                Page("小蜜蜂说：勤劳的小手，能做出甜甜的生活。帮助别人，生活会更甜！", "Little Bee said, “Hard-working hands make a sweet life. When you help others, life tastes even sweeter!”", "😊")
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
                Page("小雨滴住在大海里，和许多小伙伴一起，在蓝蓝的海水里玩耍。有一天，太阳公公出来了。", "Little Raindrop lived in the sea, playing with many friends in the blue water. One day, the sun came out.", "🌊"),
                Page("太阳一晒，小雨滴觉得身体变轻了，变成了水蒸气。它飘呀飘，飘上了天。", "The sun warmed it, and Little Raindrop felt lighter and lighter. It became water vapour and floated up, up into the sky.", "☀️"),
                Page("水蒸气越聚越多，变成了许多小水珠。它们抱在一起，变成了一朵白白的云。", "More and more vapour gathered into tiny water drops. They hugged one another and became a white cloud.", "☁️"),
                Page("云朵飘呀飘，飘过了高山，飘过了田野。它遇见了冷冷的风，变得越来越重。", "The cloud drifted along, past the mountains and over the fields. It met a cold wind and grew heavier and heavier.", "⛰️"),
                Page("云变重了，小雨滴又落了下来，滴答滴答，下起雨来。它落在一片绿绿的叶子上。", "The cloud grew heavy, and Little Raindrop fell again — pitter-patter, it was raining. It landed on a green leaf.", "🌧️"),
                Page("雨滴顺着叶子滑下来，落进小河里。它和小鱼一起游呀游，游向远方。", "The raindrop slid down the leaf and fell into a river. It swam along with the little fish, heading far away.", "🐟"),
                Page("小河越流越宽，最后流回了大海。小雨滴又见到了大海里的小伙伴们。", "The river grew wider and wider until it flowed back to the sea. Little Raindrop saw its sea friends again.", "🌊"),
                Page("小雨滴开心地说：原来水会旅行！大海、天空、小河，都是它的家！", "Little Raindrop said happily, “So water travels! The sea, the sky and the river are all its home!”", "🔄"),
                Page("第二天，太阳又升起来了，小雨滴向太阳挥挥手。他说：下一次旅行，我还要去看看雪山！", "The next day, the sun rose again. Little Raindrop waved to the sun: “On my next trip, I want to see the snowy mountains!”", "🏔️")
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
                Page("小明有一块神奇的磁铁，像个小侦探，到处找铁朋友。他把磁铁装进口袋，开始了今天的探案。", "Xiaoming had a magic magnet. Like a little detective, it went looking for iron friends everywhere. He put the magnet in his pocket and began today's case.", "🧲"),
                Page("啪！磁铁吸住了铁钉，又吸住了回形针，还吸住了妈妈的发夹。小明高兴地记在本子上。", "Snap! The magnet grabbed a nail, then a paper clip, and then Mom's hair clip. Xiaoming happily wrote it all in his notebook.", "📎"),
                Page("可是木头积木、塑料小鸭，磁铁怎么也吸不起来。小明皱起眉头：这是为什么呢？", "But it could not pick up the wooden blocks or the plastic duck at all. Xiaoming frowned: “Why is that?”", "🧱"),
                Page("他又试了试勺子和钥匙，磁铁一下子就把它们吸住了。再试试橡皮和布娃娃，磁铁一点反应也没有。", "He tried a spoon and a key, and the magnet grabbed them at once. Then he tried an eraser and a cloth doll, and the magnet did nothing at all.", "🥄"),
                Page("小明明白了：磁铁只喜欢铁做的东西。木头、塑料和布都不是它的朋友。", "Xiaoming understood: magnets only like things made of iron. Wood, plastic and cloth are not their friends.", "💡"),
                Page("他又发现，磁铁的两头最厉害，中间却没什么力气。原来磁铁有两极，两极的吸力最强。", "He also found that the two ends of the magnet were the strongest, while the middle was weak. A magnet has two poles, and the poles pull the hardest.", "🔍"),
                Page("小明把两块磁铁放在一起，有时候它们紧紧吸住，有时候却互相推开。这真神奇！", "Xiaoming put two magnets together. Sometimes they stuck tight, and sometimes they pushed each other away. How amazing!", "😮"),
                Page("他举起磁铁说：我是磁铁小侦探，科学真有趣！明天，我还要用磁铁钓一钓水里的铁钉。", "He held up the magnet: “I'm Magnet Detective. Science is so much fun! Tomorrow, I will use the magnet to fish nails out of the water.”", "🎣"),
                Page("晚上，小明把今天的发现画进科学日记里。他想：多问为什么，就能发现更多科学的秘密。", "That night, Xiaoming drew today's discovery in his science diary. He thought, “If I ask more whys, I will find even more secrets of science.”", "📖")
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
                Page("小宝感冒了，鼻子不通气，嗓子也痒痒的。妈妈摸摸他的额头，有点烫，决定带他去看医生。", "Xiaobao caught a cold. His nose was stuffy and his throat itched. Mom felt his forehead — a little hot — and decided to take him to see the doctor.", "🤒"),
                Page("医院里白白的，亮亮的，小宝有点紧张。他紧紧拉住妈妈的手，小声说：妈妈，我害怕。", "The hospital was all white and bright. Xiaobao felt nervous and held Mom's hand tight. He whispered, “Mom, I'm scared.”", "🏥"),
                Page("妈妈蹲下来说：别怕，医生阿姨很温柔。她会先听听你的小胸脯，再看看你的小喉咙。", "Mom crouched down: “Don't be afraid. The doctor is very gentle. She will listen to your little chest first, then look at your throat.”", "💛"),
                Page("医生阿姨笑着说：张开嘴巴，啊——让我看看小喉咙。她用小手电照了照，又用听诊器听了听。", "The doctor smiled: “Open wide — ah — let me look at your throat.” She shone a little torch and listened with her stethoscope.", "👩‍⚕️"),
                Page("原来检查一点也不疼，医生还夸小宝真勇敢，像个小男子汉。小宝不好意思地笑了。", "The check-up did not hurt at all, and the doctor praised Xiaobao for being brave, like a little man. Xiaobao smiled shyly.", "👏"),
                Page("医生给小宝开了药，还叮嘱他：要多喝水，多休息，按时吃药。病很快就会好的。", "The doctor gave Xiaobao some medicine and told him, “Drink lots of water, rest well, take your medicine on time, and you will soon be better.”", "💊"),
                Page("回到家，小宝乖乖吃药，喝了好几杯温水。他还早早睡了一个午觉。", "Back home, Xiaobao took his medicine and drank several cups of warm water. He took an early nap too.", "🏠"),
                Page("第二天，小宝的鼻子通了，嗓子也不痒了。他开心地说：妈妈，我好啦！", "The next day, Xiaobao's nose was clear and his throat no longer itched. He said happily, “Mom, I'm better!”", "😄"),
                Page("小宝说：看医生不可怕，生病了要早点看医生。从此，他再也不怕去医院了。", "Xiaobao said, “Seeing the doctor is not scary. When you are sick, see the doctor early.” From then on, he was never afraid of the hospital again.", "😊")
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
                Page("小雅的房间乱糟糟的，玩具、书本到处都是。连走路的地方都快没有了。", "Xiaoya's room was a mess, with toys and books everywhere. There was hardly any place left to walk.", "🧸"),
                Page("妈妈说：我们一起收拾，玩具回家，书本排队。小雅点点头：好，我来当收拾小队长！", "Mom said, “Let's tidy up together. Toys go home, books line up.” Xiaoya nodded: “Okay, I'll be the tidy-up captain!”", "📚"),
                Page("积木放进盒子，娃娃坐在床头，画笔排排站。书本一本一本放回书架。", "Blocks went into the box, the doll sat on the bed, and the crayons stood in a row. The books went back on the shelf one by one.", "🧺"),
                Page("小雅还发现了一只失踪了很久的小袜子。它躲在床底下，好像在和她玩捉迷藏。", "Xiaoya even found a sock that had been missing for ages. It was hiding under the bed, as if playing hide-and-seek with her.", "🧦"),
                Page("不一会儿，房间变得干干净净，亮亮堂堂。地板亮得能照出影子来。", "Soon the room was clean and bright. The floor was so shiny it showed reflections.", "✨"),
                Page("妈妈夸她：收拾得真棒！小雅开心地说：自己的房间自己收拾，真有成就感！", "Mom praised her: “You tidied up so well!” Xiaoya said happily, “I tidied my own room. What a great feeling!”", "👏"),
                Page("从那以后，小雅每天玩完玩具，都会把它们送回自己的家。书本看完也放回书架。", "From then on, after playing each day, Xiaoya put her toys back in their homes. She returned books to the shelf too.", "🏠"),
                Page("小伙伴来家里玩，都夸她的房间又干净又漂亮。小雅骄傲地说：这是我自己收拾的！", "When friends came to play, they praised her room for being so clean and pretty. Xiaoya said proudly, “I tidied it all by myself!”", "😊"),
                Page("晚上，小雅躺在干干净净的小床上，很快就睡着了。她梦见自己的房间变成了一座整整齐齐的小城堡。", "That night, Xiaoya lay in her clean little bed and fell asleep quickly. She dreamed her room had become a neat little castle.", "🏰")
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
                Page("早上，闹钟叮铃铃响了，小阳伸了个懒腰。他揉揉眼睛，慢慢坐了起来。", "In the morning, the alarm clock rang. Xiaoyang stretched lazily, rubbed his eyes, and slowly sat up.", "⏰"),
                Page("他自己穿衣服、穿鞋子，还把小被子叠得整整齐齐。它像一块小豆腐。", "He dressed himself, put on his shoes, and folded his little blanket neatly. It looked like a small block of tofu.", "👕"),
                Page("刷牙洗脸，吃完早饭，背上小书包。小阳对着镜子说：今天也要加油！", "He brushed his teeth, washed his face, ate breakfast, and put on his little backpack. He said to the mirror, “Let's do our best today!”", "🎒"),
                Page("出门看见太阳公公，小阳大声说：早安，太阳！太阳公公好像也笑着回答：早安，小阳！", "Outside, he saw the sun and shouted, “Good morning, Sun!” The sun seemed to smile back: “Good morning, Xiaoyang!”", "☀️"),
                Page("路上，小阳遇见了小鸟，小鸟叽叽喳喳地叫着。它好像在说：早上好呀！", "On the way, Xiaoyang met a little bird. It chirped away, as if to say, “Good morning!”", "🐦"),
                Page("到了幼儿园，小阳向老师问好：老师，早上好！老师笑着摸摸他的头：早上好，小阳！", "At kindergarten, Xiaoyang greeted his teacher: “Good morning, teacher!” The teacher patted his head with a smile: “Good morning, Xiaoyang!”", "🏫"),
                Page("一整天，小阳都精神满满，画画、搭积木、和小伙伴一起玩游戏。他开心极了。", "All day, Xiaoyang was full of energy. He drew pictures, built blocks, and played games with his friends. He was so happy.", "🎨"),
                Page("放学回家，小阳把幼儿园里学到的新儿歌唱给妈妈听。妈妈鼓起掌来。", "After school, Xiaoyang sang the new song he had learned at kindergarten for Mom. Mom clapped.", "🎵"),
                Page("晚上，小阳洗完澡，换上睡衣，对妈妈说：妈妈，今天我什么都自己做了，我长大啦！妈妈笑着亲亲他：晚安，我的小男子汉。", "At night, after his bath, Xiaoyang put on his pyjamas and told Mom, “Mom, I did everything by myself today. I've grown up!” Mom kissed him with a smile: “Good night, my little man.”", "🌙")
            )
        ),
        Book(
            id = "cat-dog-friends",
            titleZh = "猫和狗做朋友",
            titleEn = "Cat and Dog Become Friends",
            ageGroup = AgeGroup.AGE_4_6,
            themes = setOf(Theme.FRIENDSHIP, Theme.ANIMAL),
            emoji = "🐶",
            color = 0xFFFFE8D6,
            pages = listOf(
                Page("小花猫和小黄狗住在同一个院子里，却总爱吵架。一个说院子是我的，一个说骨头是我的。", "The little cat and the little yellow dog lived in the same yard, but they always quarrelled. One said the yard was hers, and the other said the bone was his.", "🐱"),
                Page("今天，小花猫的球滚进了水沟，越滚越远，够不着了。她急得直转圈。", "Today, the cat's ball rolled into the ditch, farther and farther away. She could not reach it, and she spun around anxiously.", "⚽"),
                Page("小黄狗跑过来，用爪子把球拨了出来。他还把球轻轻推到小花猫面前。", "The little dog ran over and fished the ball out with his paw. Then he gently pushed it in front of the cat.", "🐾"),
                Page("小花猫红着脸说：谢谢你，以前是我不对。小黄狗摇摇尾巴：没关系，我们一起玩吧！", "The cat blushed: “Thank you. I was wrong before.” The little dog wagged his tail: “It's okay — let's play together!”", "😊"),
                Page("从那天起，他们一起玩球，一起追蝴蝶。院子里每天都是笑声。", "From that day on, they played ball together and chased butterflies together. The yard was full of laughter every day.", "🦋"),
                Page("有一天下雨了，小黄狗把自己的小窝让给小花猫。他自己却躲在屋檐下淋雨。", "One rainy day, the little dog gave his kennel to the cat. He sheltered under the eaves in the rain himself.", "🌧️"),
                Page("小花猫看见了，把小黄狗拉进窝里：我们挤一挤，一起就不冷了。小黄狗开心地摇起了尾巴。", "The cat saw him and pulled him into the kennel: “Let's squeeze together. We won't be cold together.” The little dog wagged his tail happily.", "🏠"),
                Page("雨停了，他们一起在草地上晒太阳。小花猫还把自己的小鱼干分给了小黄狗。", "When the rain stopped, they sunbathed together on the grass. The cat shared her dried fish with the little dog.", "☀️"),
                Page("从此，猫和狗成了最好的朋友，一起玩，一起晒太阳，一起长大。他们说：好朋友就是要互相帮助。", "From then on, the cat and the dog were best friends, playing together, sunbathing together, and growing up together. They said, “Good friends help each other.”", "❤️")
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
                Page("天文馆里，小宇得到一张星星地图，上面画满了星座。它还闪着亮亮的光。", "At the planetarium, Xiaoyu got a star map full of constellations. It sparkled with light.", "🔭"),
                Page("北斗七星像一把勺子，挂在北边的天上。爷爷说：古时候的人靠它来认路。", "The Big Dipper looks like a spoon hanging in the northern sky. Grandpa said, “Long ago, people used it to find their way.”", "🥄"),
                Page("猎户座腰间有三颗亮星，像一条闪闪的腰带。猎户座是冬天夜空里最显眼的星座。", "Orion has three bright stars at its waist, like a shining belt. Orion is the brightest constellation in the winter night sky.", "⭐"),
                Page("小宇举起望远镜，看见了土星的光环，还有月亮上的环形山。他激动得叫了起来：我看见啦！", "Through the telescope, Xiaoyu saw Saturn's rings and the craters on the moon. He shouted excitedly, “I can see them!”", "🪐"),
                Page("讲解员阿姨说：天上有八十八个星座。每一个都有自己的故事。", "The guide said, “There are eighty-eight constellations in the sky, and each one has its own story.”", "👩"),
                Page("小宇最喜欢仙后座的故事：那是一位美丽的王后。她的星座像一个大大的字母W。", "Xiaoyu loved the story of Cassiopeia best: a beautiful queen. Her constellation looks like a big letter W.", "👑"),
                Page("回到家，他把星星地图贴在床头。每天晚上睡前都要看一看，再找一找天上的星座。", "Back home, he stuck the star map above his bed. Every night before sleep, he looked at it and searched for the constellations in the sky.", "🛏️"),
                Page("有一天晚上，他真的在天上找到了北斗七星！他兴奋地把爸爸妈妈都叫了起来。", "One night, he really found the Big Dipper in the sky! He excitedly woke Mom and Dad to come and see.", "🌌"),
                Page("星星离我们很远很远，可梦想离我们很近。小宇说：长大后，我要去看真正的星空，还要当一名天文学家！", "The stars are far, far away, but dreams are close. Xiaoyu said, “When I grow up, I want to see the real starry sky, and I want to be an astronomer!”", "💫")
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
                Page("很久很久以前，地底下藏着滚烫的岩浆，像一锅烧开的水。它还在咕嘟咕嘟地冒泡。", "Long, long ago, hot lava hid underground, like a pot of boiling water. It bubbled away.", "🔥"),
                Page("岩浆越积越多，终于冲破了地面，火山爆发了！大地都跟着抖了三抖。", "More and more lava gathered until it burst through the ground. The volcano erupted! The earth shook three times.", "💥"),
                Page("火红的岩浆顺着山坡流下来，冒着白白的烟。天空都被染成了红色。", "Red-hot lava flowed down the slope, puffing white smoke. The sky turned red.", "💨"),
                Page("火山灰飘到很远的地方，像下了一场灰色的雪。它盖住了田野和屋顶。", "Volcanic ash drifted far away, like a grey snowfall. It covered the fields and rooftops.", "🌫️"),
                Page("过了很久，火山慢慢安静下来。岩浆冷下来，变成了黑黑的岩石，新的土地就这样长出来了。", "After a long time, the volcano grew quiet. The lava cooled into black rock, and new land grew that way.", "🪨"),
                Page("新的土地上，先长出了小草，后来长出了小树。它最后变成了一片绿绿的森林。", "On the new land, grass grew first, then little trees. At last it became a green forest.", "🌱"),
                Page("科学家说：火山很危险，也很有趣。它告诉我们地球一直在动，地底下藏着巨大的力量。", "Scientists say volcanoes are dangerous and fascinating. They tell us the Earth is always moving, with huge power hidden underground.", "🌍"),
                Page("小宇合上书，跑到窗边看看脚下的大地。他想：原来脚下的大地，也有自己的脾气呀！", "Xiaoyu closed the book and ran to the window to look at the ground: “So the ground under our feet has a temper of its own!”", "🤔"),
                Page("他把火山的故事讲给小伙伴们听，小伙伴们都惊呆了。小宇说：地球真神奇，我还要了解更多关于它的秘密！", "He told the volcano story to his friends, and they were all amazed. Xiaoyu said, “Earth is amazing. I want to learn even more of its secrets!”", "📖")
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
                Page("爷爷的书桌上放着一把旧算盘，木框亮亮的，珠子圆圆的。它一看就用了很多年。", "On Grandpa's desk sat an old abacus. Its wooden frame was shiny and its beads were round — clearly used for many years.", "🧮"),
                Page("爷爷拨动算盘珠：上珠一颗表示五，下珠一颗表示一。你看，这样拨就是六。", "Grandpa moved the beads: “One bead above means five, one bead below means one. Look — this way makes six.”", "👆"),
                Page("噼里啪啦，算盘珠一响，加法减法都算出来了。小宇看得眼睛都直了。", "Clickety-clack! With the beads moving, additions and subtractions were all worked out. Xiaoyu watched with wide eyes.", "🔢"),
                Page("爷爷说：很久以前没有计算器，人们就是用算盘算账的。算盘算得又快又准。", "Grandpa said, “Long ago there were no calculators. People used abacuses to do sums — fast and exact.”", "📜"),
                Page("爷爷还教小宇一首口诀：三下五除二。小宇跟着念了几遍，很快就记住了。", "Grandpa even taught Xiaoyu a rhyme: “Three down, five divide by two.” Xiaoyu repeated it a few times and soon remembered it.", "🎵"),
                Page("小宇也学着拨算盘，一开始手指总是不听话。他把珠子拨错了好几次。", "Xiaoyu tried the abacus too. At first his fingers would not obey, and he moved the wrong beads several times.", "😅"),
                Page("他没有放弃，练了一遍又一遍，终于算对了三加四等于七！爷爷高兴地鼓起掌来。", "He did not give up. He practised again and again until he worked out that three plus four is seven! Grandpa clapped happily.", "👏"),
                Page("小宇说：原来数学可以这么好玩！算盘一响，我的心里也跟着亮堂起来。", "Xiaoyu said, “Maths can be this much fun! When the abacus clicks, my heart lights up too.”", "😄"),
                Page("算盘是中国的老宝贝，要好好传下去。小宇把算盘小心地放回书桌上：爷爷，明天你再教我新口诀！", "The abacus is an old Chinese treasure. We must pass it on. Xiaoyu placed the abacus carefully back on the desk: “Grandpa, teach me a new rhyme tomorrow!”", "❤️")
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
                Page("周末，妈妈做了一个大大的披萨，香气扑鼻。芝士拉出了长长的丝。", "On the weekend, Mom made a big pizza. It smelled wonderful, and the cheese stretched in long strings.", "🍕"),
                Page("四个人，怎么分？妈妈把披萨切成四块，每人一块，不多也不少。", "Four people — how to share? Mom cut the pizza into four pieces, one for each person — no more, no less.", "🔪"),
                Page("每个人拿到四分之一，四个四分之一就是一个完整的披萨。小宇数了数：果然一个都没少！", "Each person got one quarter. Four quarters make one whole pizza. Xiaoyu counted: “Sure enough, not one piece is missing!”", "➗"),
                Page("爸爸说：如果只有两个人分，每个人就能拿到二分之一。它比四分之一大多了。", "Dad said, “If only two people shared it, each would get one half — much bigger than one quarter.”", "🤔"),
                Page("小宇又切了一块披萨的一半：这是二分之一，也是四分之二！一个东西可以有两种说法，真有趣。", "Xiaoyu cut one piece in half: “This is one half — and also two quarters! One thing can be said in two ways. How interesting!”", "✂️"),
                Page("妈妈又问：如果把披萨切成八块，每人拿两块，那是几分之几？小宇想了想：是八分之二，也是四分之一！", "Mom asked, “If we cut the pizza into eight pieces and each person takes two, what fraction is that?” Xiaoyu thought: “Two eighths — which is also one quarter!”", "🧠"),
                Page("分披萨真好玩，分数原来藏在生活里。它藏在每一块香香的披萨里。", "Sharing pizza is so much fun. Fractions are hiding in everyday life — hiding in every tasty slice of pizza.", "😋"),
                Page("吃完披萨，小宇拿出纸画了一个大圆。他把它分成四份、八份，标上了分数。", "After the pizza, Xiaoyu drew a big circle on paper. He split it into four parts and eight parts, and labelled the fractions.", "✏️"),
                Page("下次分蛋糕，小宇说：我来切，保证公平！妈妈笑着说：我们家的小小数学家，长大啦！", "Next time we share a cake, Xiaoyu said, “I'll cut it — I promise it's fair!” Mom smiled: “Our little mathematician is growing up!”", "🍰")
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
                Page("小雅心里有个小秘密：她很想参加讲故事比赛，可是不敢报名。这个秘密藏了好几天了。", "Xiaoya had a little secret: she really wanted to join the storytelling contest, but she did not dare to sign up. She had kept this secret for days.", "🤫"),
                Page("秘密藏在心里，像一块小石头，沉甸甸的。她吃饭吃不香，睡觉也睡不好。", "The secret sat in her heart like a little stone, heavy and still. She could not eat well and could not sleep well.", "🪨"),
                Page("妈妈看出来了，轻轻问她：宝贝，你最近好像有心事呀。妈妈抱了抱她，等她慢慢说。", "Mom noticed and asked gently, “Sweetie, you seem worried lately.” Mom hugged her and waited for her to speak slowly.", "💛"),
                Page("妈妈说：把害怕说出来，害怕就会变小一点。说出来，妈妈会陪你一起想办法。", "Mom said, “Say your fear out loud, and it will get a little smaller. Tell me, and Mom will think of a way with you.”", "🤗"),
                Page("小雅深吸一口气：妈妈，我想试试讲故事比赛！可是我怕讲不好，大家会笑我。", "Xiaoya took a deep breath: “Mom, I want to try the storytelling contest! But I'm afraid I'll do badly and everyone will laugh at me.”", "🎤"),
                Page("妈妈笑着抱住她：说出来，你已经勇敢了一大步。讲不好也没关系，试一试才知道。", "Mom hugged her with a smile: “Saying it out loud is already a big brave step. It doesn't matter if it doesn't go perfectly. You only know if you try.”", "😊"),
                Page("从那天起，小雅每天练习讲故事。她先讲给妈妈听，再讲给小熊玩偶听。", "From that day on, Xiaoya practised storytelling every day. First she told stories to Mom, then to her teddy bear.", "🧸"),
                Page("比赛那天，小雅站在台上，声音又清楚又响亮。她讲完了，台下响起了热烈的掌声。", "On the day of the contest, Xiaoya stood on the stage, her voice clear and strong. When she finished, warm applause filled the room.", "🌟"),
                Page("小雅得了奖，她捧着奖状说：把心里话勇敢说出来。这样真的会变得更勇敢！", "Xiaoya won a prize. Holding her certificate, she said, “Saying what's in your heart out loud really does make you braver!”", "🏆")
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
                Page("城市的路口站着一位红绿灯爷爷，红、黄、绿三盏灯轮流亮。他像一位认真的老警察。", "At the city crossing stood Grandpa Traffic Light, its red, yellow and green lights taking turns. He was like a serious old policeman.", "🚦"),
                Page("红灯停，绿灯行，黄灯亮了等一等。这是大家的约定，每一个小朋友都要记住。", "“Red means stop, green means go, yellow means wait.” That is everyone's promise, and every child must remember it.", "🤝"),
                Page("有一天，小明赶着上学，看见黄灯还想往前冲。他一边跑，一边想：快迟到啦！", "One day, Xiaoming was rushing to school and wanted to dash across on a yellow light. As he ran, he thought, “I'm going to be late!”", "🏃"),
                Page("红绿灯爷爷摇摇头，好像在说：再急，也要等绿灯。安全比迟到重要。", "Grandpa Traffic Light shook his head, as if to say, “However rushed you are, wait for green. Safety matters more than being late.”", "⚠️"),
                Page("小明停下脚步，等绿灯亮了才走。他还提醒了身边的同学：我们一起等绿灯吧！", "Xiaoming stopped, waited for the green light, and reminded the classmate beside him too: “Let's wait for green together!”", "👍"),
                Page("过了马路，小明跑进学校，刚刚好没有迟到。他开心地想：原来等一等，也来得及。", "After crossing, Xiaoming ran into school — just in time. He thought happily, “Waiting a little still gets me here on time.”", "🏫"),
                Page("从此，小明每天上学都会在路口等绿灯。他还会帮着扶老爷爷过马路。", "From then on, Xiaoming waited for the green light at the crossing every day on his way to school. He even helped grandpas cross the road.", "👴"),
                Page("慢慢地，路口多了一群遵守约定的小卫士。他们排着队过马路，像一支小小的安全队。", "Slowly, the crossing gained a group of little guardians who kept the promise. They crossed in a line, like a little safety team.", "🛡️"),
                Page("红绿灯爷爷看着他们，灯光闪得更亮了。他好像在说：你们都是守约定的好孩子！", "Grandpa Traffic Light watched them, his lights shining brighter, as if to say, “You are all good children who keep the promise!”", "🌟")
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
     * 兼容旧版单字段 "theme" 与新版多主题数组 "themes"，解析失败返回空列表，不崩溃。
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
                val themes = buildSet {
                    val themesArr = obj.optJSONArray("themes")
                    if (themesArr != null) {
                        for (k in 0 until themesArr.length()) {
                            Theme.entries.firstOrNull { it.name == themesArr.optString(k) }?.let(::add)
                        }
                    }
                    val single = obj.optString("theme")
                    if (single.isNotBlank()) {
                        Theme.entries.firstOrNull { it.name == single }?.let(::add)
                    }
                }.ifEmpty { setOf(Theme.FRIENDSHIP) }

                Book(
                    id = obj.optString("id"),
                    titleZh = obj.optString("titleZh"),
                    titleEn = obj.optString("titleEn"),
                    ageGroup = AgeGroup.entries.firstOrNull {
                        it.name == obj.optString("age")
                    } ?: AgeGroup.AGE_4_6,
                    themes = themes,
                    emoji = obj.optString("emoji", "📖"),
                    color = obj.optLong("color", 0xFFFFE3EC),
                    pages = pages
                )
            }.filter { it.id.isNotBlank() && it.titleZh.isNotBlank() }
        } catch (_: Exception) {
            emptyList()
        }
    }

    /** 把导入书列表序列化回 JSON，存进 DataStore（同时保留 theme 与 themes 以便向下兼容）。 */
    fun toJson(books: List<Book>): String {
        val arr = org.json.JSONArray()
        books.forEach { book ->
            val obj = org.json.JSONObject()
            obj.put("id", book.id)
            obj.put("titleZh", book.titleZh)
            obj.put("titleEn", book.titleEn)
            obj.put("age", book.ageGroup.name)
            obj.put("theme", book.theme.name)
            val themesArr = org.json.JSONArray()
            book.themes.forEach { themesArr.put(it.name) }
            obj.put("themes", themesArr)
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
}
