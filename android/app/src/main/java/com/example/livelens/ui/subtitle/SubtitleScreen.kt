package com.example.livelens.ui.subtitle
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

@Composable fun SubtitleScreen(back:()->Unit){
 var playing by remember{mutableStateOf(false)}
 var bilingual by remember{mutableStateOf(true)}
 ScreenColumn{
  PageHeading("实时视频双语字幕","视频与现场语音的双语辅助",back)
  PreviewPanel("模拟视频播放器"){
   LensIcon("play",Color.White,76.dp)
   Text("AI is changing the way we learn.",color=Color.White)
   if(bilingual)Text("人工智能正在改变我们的学习方式。",color=Color(0xFFBBD7FF))
   Button(onClick={playing=!playing}){Text(if(playing)"暂停演示" else "播放演示")}
  }
  InfoCard{Row(verticalAlignment=Alignment.CenterVertically){Text("双语字幕",modifier=Modifier.weight(1f));Switch(checked=bilingual,onCheckedChange={bilingual=it})};Text("视频导入与字幕导出将在功能阶段实现。",color=LensMuted)}
  DemoNote()
 }
}
