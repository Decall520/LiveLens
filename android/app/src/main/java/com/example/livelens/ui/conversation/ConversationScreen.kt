package com.example.livelens.ui.conversation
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

@Composable fun ConversationScreen(back:()->Unit){
 var speaker by remember{mutableStateOf("")}
 ScreenColumn{
  PageHeading("实时双人对话翻译","面对面交流 · 双语显示",back)
  LanguageBar()
  InfoCard{Text("对方 · English",color=LensBlue);Text("Could you tell me how to get to the museum?",style=MaterialTheme.typography.titleLarge);Text("请问去博物馆怎么走？")}
  InfoCard{Text("我 · 中文",color=LensBlue);Text("一直向前走，然后左转。",style=MaterialTheme.typography.titleLarge);Text("Go straight, then turn left.")}
  Row(horizontalArrangement=Arrangement.spacedBy(12.dp)){Button(onClick={speaker="对方"},modifier=Modifier.weight(1f)){Text("对方说话")};Button(onClick={speaker="我"},modifier=Modifier.weight(1f)){Text("我说话")}}
  if(speaker.isNotEmpty())Text("已选择："+speaker+"（麦克风未接入）",color=LensMuted)
  DemoNote()
 }
}
