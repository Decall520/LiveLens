package com.example.livelens.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.livelens.ui.components.*
import com.example.livelens.ui.home.HomeScreen
import com.example.livelens.ui.ar.ArScreen
import com.example.livelens.ui.recognition.RecognitionScreen
import com.example.livelens.ui.visualqa.VisualQaScreen
import com.example.livelens.ui.conversation.ConversationScreen
import com.example.livelens.ui.scene.SceneScreen
import com.example.livelens.ui.subtitle.SubtitleScreen
import com.example.livelens.ui.vocabulary.VocabularyScreen
import com.example.livelens.ui.settings.SettingsScreen
import com.example.livelens.ui.theme.*

enum class Page(val label: String, val glyph: String) {
    HOME("首页", "home"), HISTORY("翻译记录", "history"), VOCABULARY("生词本", "book"), SETTINGS("我的", "person"),
    AR("AR 实时双语翻译", "scan"), RECOGNITION("AI 万物识别", "box"), QA("AI 视觉问答", "chat"),
    CONVERSATION("实时双人对话翻译", "people"), SCENE("AI 场景感知翻译", "layers"), SUBTITLE("实时视频双语字幕", "play")
}

@Composable
fun LiveLensApp() {
    var route by rememberSaveable { mutableStateOf(Page.HOME.name) }
    val page = Page.valueOf(route)
    val navigate: (Page) -> Unit = { route = it.name }
    val tabs = listOf(Page.HOME, Page.HISTORY, Page.VOCABULARY, Page.SETTINGS)
    BackHandler(page != Page.HOME) { navigate(Page.HOME) }
    Scaffold(
        containerColor = LensBackground,
        bottomBar = {
            if (page in tabs) NavigationBar(containerColor = Color.White, tonalElevation = 0.dp) {
                tabs.forEach { tab ->
                    NavigationBarItem(selected = page == tab, onClick = { navigate(tab) },
                        icon = { LensIcon(tab.glyph, if (page == tab) LensBlue else LensMuted, 23.dp) },
                        label = { Text(tab.label, maxLines = 1) },
                        colors = NavigationBarItemDefaults.colors(indicatorColor = LensPale, selectedTextColor = LensBlue, unselectedTextColor = LensMuted))
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (page) {
                Page.HOME -> HomeScreen(navigate)
                Page.HISTORY -> HistoryScreen { navigate(Page.AR) }
                Page.VOCABULARY -> VocabularyScreen()
                Page.SETTINGS -> SettingsScreen()
                Page.AR -> ArScreen { navigate(Page.HOME) }
                Page.RECOGNITION -> RecognitionScreen { navigate(Page.HOME) }
                Page.QA -> VisualQaScreen { navigate(Page.HOME) }
                Page.CONVERSATION -> ConversationScreen { navigate(Page.HOME) }
                Page.SCENE -> SceneScreen { navigate(Page.HOME) }
                Page.SUBTITLE -> SubtitleScreen { navigate(Page.HOME) }
            }
        }
    }
}

@Composable
private fun HistoryScreen(onStart: () -> Unit) {
    ScreenColumn {
        PageHeading("翻译记录", "回顾你探索世界的每一步")
        InfoCard {
            LensIcon("history", LensBlue, 40.dp)
            Text("还没有翻译记录", style = MaterialTheme.typography.titleLarge)
            Text("完成真实翻译后，记录将在这里显示。", color = LensMuted)
            Button(onClick = onStart) { Text("开始视觉翻译") }
        }
    }
}
