package com.storypocket.app

import android.app.Application
import com.storypocket.app.data.AppStore
import com.storypocket.app.tts.StoryTts

/** Application：持有全应用唯一的 StoryTts 与 AppStore，避免 Activity 重建重复构造。 */
class StoryPocketApp : Application() {
    lateinit var storyTts: StoryTts
        private set

    lateinit var store: AppStore
        private set

    override fun onCreate() {
        super.onCreate()
        store = AppStore(this)
        storyTts = StoryTts(this)
    }
}
