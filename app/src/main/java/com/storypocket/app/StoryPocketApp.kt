package com.storypocket.app

import android.app.Application
import com.storypocket.app.tts.StoryTts

/** Application：持有全应用唯一的 StoryTts，退出时释放。 */
class StoryPocketApp : Application() {
    lateinit var storyTts: StoryTts
        private set

    override fun onCreate() {
        super.onCreate()
        storyTts = StoryTts(this)
    }

    override fun onTerminate() {
        storyTts.shutdown()
        super.onTerminate()
    }
}
