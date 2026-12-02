package com.example.livelens.ui.settings
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.livelens.ui.theme.*
import com.example.livelens.ui.components.*

import androidx.compose.runtime.saveable.rememberSaveable
@Composable fun SettingsScreen(){
 var mode by rememberSaveable{mutableStateOf("智能混合")}
 ScreenColumn{
  PageHeading("我的","LiveLens · AI 视觉助手")
  InfoCard{Text("AI 引擎模式",style=MaterialTheme.typography.titleLarge);listOf("离线极速","智能混合","云端精准").forEach{m->Row(Modifier.fillMaxWidth().clickable{mode=m},verticalAlignment=Alignment.CenterVertically){RadioButton(selected=mode==m,onClick={mode=m});Text(m)}};Text("当前仅为界面设置，模型尚未接入。",color=LensMuted)}
  InfoCard{Text("关于 LiveLens",style=MaterialTheme.typography.titleLarge);Text("版本 0.1 · 前端原型");Text("白蓝主题 · 七大功能 · 端云混合架构",color=LensMuted)}
 }
}
