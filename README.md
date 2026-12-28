# StoryPocket / 故事口袋 — 离线儿童绘本 Android App

把故事装进口袋，随时随地都能读。

完全离线：无联网权限、无账号、无广告。内置绘本，中英文朗读用系统 TextToSpeech（zh-CN / en-US），语音为 pitch / rate 预设。家长录音和导入绘本都存在手机私有目录，不上传。

## 打开方式

1. 用 Android Studio（Hedgehog 及以上，JDK 17）打开本目录 `story-pocket-android/`。
2. 首次打开等待 Gradle 同步完成（需要联网下载依赖，App 本身运行时不联网）。
3. 连接 Android 7.0+（API 26+）真机或启动模拟器，点 Run。

## 构建 / 打 APK

**想直接下载 APK（不用自己编）：** 给 main 分支打一个 tag，例如 `v1.1.0`，GitHub Actions（`.github/workflows/build-apk.yml`）会自动编出 Debug APK，并把它挂到对应版本的 Release 里，从 https://github.com/zixiliuyue/StoryPocket/releases 下载。也可以在仓库 Actions 页手动点 Run workflow 触发，APK 会作为 artifact（storypocket-v1.1.0-apk）出现。

推荐用 Android Studio 打开后点 Run / Build → Build Bundle(s) / APK(s)。

**注意：本仓库目前没有 `gradlew` 脚本**（生成它需要本机装有 Gradle，而生成代码的机器上没有 Gradle / Java / Android SDK）。在 Android Studio 里打开后，点 Tools → 也可以用 Android Studio 自带的 Gradle；或者在本机装好 Gradle 后运行一次 `gradle wrapper` 生成 `gradlew`，再用：

```bash
./gradlew assembleDebug          # 生成 app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease        # 发布包（需先在 app/build.gradle.kts 配好签名）
./gradlew testDebugUnitTest      # 单元测试
```

如本机无 Android SDK：Android Studio → Settings → Appearance & Behavior →
System Settings → Android SDK，安装 API 34（Android 14）+ SDK Platform-Tools。
**首次真机构建尚未验证过**，请在 Android Studio 里先跑一次 Debug。

## 功能

- 书架：年龄筛选 0-3 / 4-6 / 6-9 岁、主题筛选（动物、睡前、勇气、友情、习惯、探索、科普、自然、数学启蒙、情绪管理、安全、节日）、按书名搜索（中英文）、“接着读”卡片、**“今日一本”**（按日期固定，每天换一本）
- 阅读器：大图 + 大字、左右滑动 / 上一页下一页翻页、字号调节、夜间模式、中文 / English 双语切换、朗读（TextToSpeech，翻页或退出时自动停止）、**自动翻页**（默认关闭，每 8 秒翻一页，朗读时暂停）、**长按图片加书签**、**点读热点**（点插画里的小物件，读出它的中英文名字并弹一下）、**每日限时提醒**（到上限弹出提醒，可“再读一会儿”或“休息一下”）
- 我的：收藏（小星星）、最近读过、阅读统计、**书签列表**（点一下直接跳到那一页）、**星星与贴纸**（读完一本得 1 颗星，集星星解锁贴纸）、**连续阅读天数**
- 家长中心：简单算术题解锁、每日阅读时长上限 15 / 30 / 45 分钟、睡前模式、朗读语音选择、**家长录音**（点“开始录音”时才申请录音权限，录音存在手机私有目录，可播放、删除）、**导入自己的绘本**（从相册选图片做成一本，存在手机里，出现在书架「我的绘本」）、存储信息
- 朗读语音（离线 TTS 预设）：轻柔活泼 Gentle & Lively（默认）、温暖姐姐 Warm Sister、温柔哥哥 Gentle Brother、睡前轻声 Bedtime Soft；所选语音和语言会保存
- 持久化：收藏、阅读进度（书 + 页）、最近读过、书签、星星、连续阅读天数、设置、导入的绘本均用 DataStore / 应用私有文件保存

## 绘本库

42 本内置绘本，数据在 `app/src/main/java/com/storypocket/app/data/Books.kt`，
共 219 页，每本 5–6 页，每页都有中文和英文。加新书只需在 `Books.kt` 的 `ALL_BOOKS`
里追加一个 `Book(...)`，无需改其他代码；中英文朗读会自动跟随新书的文本。
主题覆盖：动物、睡前、勇气、友情、习惯、探索、科普、自然、数学启蒙、情绪管理、安全、节日。

## 权限说明

- 不申请 INTERNET 权限。
- `RECORD_AUDIO`：只在家长点“开始录音”时动态申请，平时不用。
- `READ_EXTERNAL_STORAGE`（仅 Android 12 及以下）：系统照片选择器在旧系统上可能需要；Android 13+ 不需要。

## 仓库

GitHub：https://github.com/zixiliuyue/StoryPocket.git（分支 main）

```bash
cd story-pocket-android
git remote add origin https://github.com/zixiliuyue/StoryPocket.git
git push -u origin main
```

> 注意：不要把 `local.properties`（含 SDK 路径）或签名密钥提交进仓库，
> `.gitignore` 已排除它们。家长录音（`recordings/`）和导入绘本图片（`my_books/`）
> 都在手机私有目录，不进仓库。

## 待在真机上验证的事

- 首次在 Android Studio 里 Gradle 同步 + Debug 构建
- 朗读语音在真机上的音质（取决于设备的 TTS 引擎和语音数据）
- 家长录音的录制 / 播放 / 删除
- 从相册导入图片做绘本（各品牌手机的照片选择器表现可能不同）
- 每日限时提醒在真机上的计时表现
