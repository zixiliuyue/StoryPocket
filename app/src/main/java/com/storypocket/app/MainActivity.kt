package com.storypocket.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.storypocket.app.data.AppStore
import com.storypocket.app.tts.StoryTts
import com.storypocket.app.ui.screens.BookshelfScreen
import com.storypocket.app.ui.screens.MyScreen
import com.storypocket.app.ui.screens.ParentScreen
import com.storypocket.app.ui.screens.ReaderScreen
import com.storypocket.app.ui.theme.StoryPocketTheme

/**
 * 入口：底部导航 书架 / 我的 / 家长中心；阅读器为全屏子页面。
 * 夜间模式与睡前模式共用深色主题，并联动系统状态栏与导航栏图标亮暗。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as StoryPocketApp
        val store = app.store
        val tts = app.storyTts
        setContent {
            val snapshot by store.snapshot.collectAsState(initial = null)
            // 等首帧配置就绪再渲染主树，避免深色主题冷启动闪白屏
            val state = snapshot ?: return@setContent
            val darkTheme = state.nightMode || state.bedtimeMode

            LaunchedEffect(darkTheme) {
                val barStyle = if (darkTheme) {
                    SystemBarStyle.dark(Color.TRANSPARENT)
                } else {
                    SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                }
                enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
            }

            StoryPocketTheme(darkTheme = darkTheme) {
                StoryPocketNav(store, tts)
            }
        }
    }

    override fun onDestroy() {
        (application as StoryPocketApp).storyTts.stop()
        super.onDestroy()
    }
}

private sealed class Tab(val route: String, val label: String, val icon: String) {
    data object Shelf : Tab("shelf", "书架", "📖")
    data object My : Tab("my", "我的", "⭐")
    data object Parent : Tab("parent", "家长", "🔒")
}

@Composable
private fun StoryPocketNav(store: AppStore, tts: StoryTts) {
    val navController = rememberNavController()
    val tabs = listOf(Tab.Shelf, Tab.My, Tab.Parent)
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route
    val showBottomBar = tabs.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Text(tab.icon) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Tab.Shelf.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Tab.Shelf.route) {
                BookshelfScreen(
                    store = store,
                    onOpenBook = { id -> navController.navigate("reader/$id") }
                )
            }
            composable(Tab.My.route) {
                MyScreen(
                    store = store,
                    onOpenBook = { id -> navController.navigate("reader/$id") },
                    onOpenBookAt = { id, page -> navController.navigate("reader/$id?page=$page") }
                )
            }
            composable(Tab.Parent.route) {
                ParentScreen(store = store, tts = tts)
            }
            composable(
                route = "reader/{bookId}?page={page}",
                arguments = listOf(
                    navArgument("bookId") { type = NavType.StringType },
                    navArgument("page") { type = NavType.IntType; defaultValue = -1 }
                )
            ) { entry ->
                val bookId = entry.arguments?.getString("bookId") ?: return@composable
                val startPage = entry.arguments?.getInt("page") ?: -1
                ReaderScreen(
                    bookId = bookId,
                    store = store,
                    tts = tts,
                    onBack = { navController.popBackStack() },
                    startPage = startPage
                )
            }
        }
    }
}
