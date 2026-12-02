package com.example.livelens.ui.scene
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

@Composable fun SceneScreen(back:()->Unit){
 var scene by remember{mutableStateOf("路牌")}
 val examples=mapOf("路牌" to "Exit → 出口","菜单" to "Grilled salmon → 烤三文鱼","教材" to "Photosynthesis → 光合作用","说明书" to "Power switch → 电源开关","商品" to "Net weight → 净含量")
 ScreenColumn{
  PageHeading("AI 场景感知翻译","根据上下文选择翻译策略",back)
  ChoiceRow(examples.keys.toList(),scene){scene=it}
  PreviewPanel("模拟场景 · "+scene){LensIcon("layers",Color.White,60.dp);Text(examples.getValue(scene),color=Color.White,style=MaterialTheme.typography.titleLarge)}
  InfoCard{Text("场景分析",style=MaterialTheme.typography.titleLarge);Text("当前场景："+scene);Text("示例译文仅用于界面展示，实际自动判断与分析待接入。",color=LensMuted)}
  DemoNote()
 }
}
