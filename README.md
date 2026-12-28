# StoryPocket / 故事口袋 — 离线儿童绘本 Android App

把故事装进口袋，随时随地都能读。

完全离线：无联网权限、无账号、无广告。内置绘本，中英文朗读用系统 TextToSpeech（zh-CN / en-US），语音为 pitch / rate 预设。

## 打开方式

1. 用 Android Studio（Hedgehog 及以上，JDK 17）打开本目录 `story-pocket-android/`。
2. 首次打开等待 Gradle 同步完成（需要联网下载依赖，App 本身运行时不联网）。
3. 连接 Android 7.0+（API 26+）真机或启动模拟器，点 Run。

## 构建 / 打 APK

推荐用 Android Studio 打开后点 Run / Build → Build Bundle(s) / APK(s)。

命令行（需先有 Gradle，可在 Android Studio 里生成 wrapper，或用已装的 Gradle）：

```bash
./gradlew assembleDebug          # 生成 app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease        # 发布包（需先在 app/build.gradle.kts 配好签名）
./gradlew testDebugUnitTest      # 单元测试
```

如本机无 Android SDK：Android Studio → Settings → Appearance & Behavior →
System Settings → Android SDK，安装 API 34（Android 14）+ SDK Platform-Tools。

## 功能

- 书架：年龄筛选 0-3 / 4-6 / 6-9 岁、主题筛选、按书名搜索（中英文）、“接着读”卡片
- 阅读器：大图 + 大字、左右滑动 / 上一页下一页翻页、字号调节、夜间模式、
  中文 / English 双语切换、朗读（TextToSpeech，翻页或退出时自动停止）
- 我的：收藏（小星星）、最近读过、阅读统计
- 家长中心：简单算术题解锁、每日阅读时长上限 15 / 30 / 45 分钟（到时温柔提醒）、
  睡前模式、朗读语音选择、存储信息
- 朗读语音（离线 TTS 预设）：轻柔活泼 Gentle & Lively（默认）、温暖姐姐 Warm Sister、
  温柔哥哥 Gentle Brother、睡前轻声 Bedtime Soft；所选语音和语言会保存
- 持久化：收藏、阅读进度（书 + 页）、最近读过、设置均用 DataStore 保存

## 绘本库

12 本内置绘本，数据在 `app/src/main/java/com/storypocket/app/data/Books.kt`，
每本 4–6 页，每页都有中文和英文。加新书只需在 `Books.kt` 的 `ALL_BOOKS`
里追加一个 `Book(...)`，无需改其他代码；中英文朗读会自动跟随新书的文本。

## 推到 GitLab

仓库地址由使用者创建空仓库后提供，本项目不含任何远端地址或凭据。

```bash
cd story-pocket-android
git remote add origin <你的 GitLab 仓库地址>
git push -u origin main
```

> 注意：不要把 `local.properties`（含 SDK 路径）或签名密钥提交进仓库，
> `.gitignore` 已排除它们。
