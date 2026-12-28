# StoryPocket / 故事口袋 — 离线儿童绘本 Android App

把故事装进口袋，随时随地都能读。

完全离线：无联网权限、无账号、无广告。内置绘本，中英文朗读用系统 TextToSpeech（zh-CN / en-US），语音为 pitch / rate 预设。家长录音和导入绘本都存在手机私有目录，不上传、不参与系统云备份。

## 打开方式

1. 用 Android Studio（Hedgehog 及以上，JDK 17）打开本目录。
2. 首次打开等待 Gradle 同步完成（需要联网下载依赖，App 本身运行时不联网）。
3. 连接 Android 8.0+（API 26+）真机或启动模拟器，点 Run。

## 构建 / 打 APK

**想直接下载 APK（不用自己编）：** 给 main 分支打一个 tag（例如 `v1.2.0`），GitHub Actions（`.github/workflows/build-apk.yml`）会自动运行单元测试、Lint 并编出 Debug APK，挂到对应版本的 Release 里。

推荐用 Android Studio 打开后点 Run / Build → Build Bundle(s) / APK(s)。

**注意：本仓库默认使用系统安装的 Gradle 8.7（对应 `gradle/wrapper/gradle-wrapper.properties`），也可在本地安装 Gradle 后执行：**

```bash
gradle testDebugUnitTest        # 单元测试
gradle lintDebug                # Lint 检查
gradle assembleDebug            # 生成 app/build/outputs/apk/debug/app-debug.apk
gradle assembleRelease          # 发布包（需先在 app/build.gradle.kts 配好签名）
```

如本机无 Android SDK：Android Studio → Settings → Appearance & Behavior →
System Settings → Android SDK，安装 API 34（Android 14）+ SDK Platform-Tools。

## 功能

- 书架：年龄筛选 0-3 / 4-6 / 6-9 岁、多主题筛选（动物、睡前、勇气、友情、习惯、探索、科普、自然、数学启蒙、情绪管理、安全、节日）、导入书籍「我的绘本」筛选、按书名搜索（中英文）、“接着读”卡片、“今日一本”（按日期固定，每天换一本）
- 阅读器：大图 + 大字、左右滑动 / 上一页下一页翻页、字号调节（支持页内滚动防溢出）、夜间模式、中文 / English 双语切换与界面同步、朗读（TextToSpeech，翻页或退出时自动停止，睡前模式自动切换为睡前轻声）、自动翻页、长按图片加书签、双语点读热点（点击依次用对应语种读出中英文名字）、每日限时提醒（绑定前台生命周期与跨天自动清零）
- 我的：收藏（支持直接取消收藏）、最近读过、阅读统计、书签列表（支持跳转与移除）、星星与贴纸、连续阅读天数、**爸爸妈妈讲的故事录音**（儿童可直接播放）
- 家长中心：算术题解锁、每日阅读时长上限 15 / 30 / 45 分钟、睡前模式、朗读语音选择、**家长录音**（AAC `.m4a` 本地保存，可播放、删除）、**导入自己的绘本**（支持选年龄与主题、自动采样压缩与 EXIF 方向纠正）、存储信息
- 持久化：收藏、阅读进度（书 + 页）、最近读过、书签、星星、连续阅读天数、设置、导入的绘本均用 DataStore / 应用私有文件保存

## 绘本库

42 本内置绘本，数据在 `app/src/main/java/com/storypocket/app/data/Books.kt`，
共 370 页，每本 7–9 页，每页都有中文和英文。加新书只需在 `Books.kt` 的 `ALL_BOOKS`
里追加一个 `Book(...)`，无需改其他代码；中英文朗读会自动跟随新书的文本。

## 权限说明

- 不申请 INTERNET 权限。
- `RECORD_AUDIO`：只在家长点“开始录音”时动态申请，平时不用。
- `READ_EXTERNAL_STORAGE`（仅 Android 12 及以下）：系统照片选择器在旧系统上可能需要；Android 13+ 不需要。
