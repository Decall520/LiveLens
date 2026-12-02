package com.example.livelens.ui.recognition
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

@Composable fun RecognitionScreen(back:()->Unit){
 var sample by remember{mutableStateOf("水杯")}
 val english=mapOf("水杯" to "cup","电脑" to "computer","猫" to "cat")
 ScreenColumn{
  PageHeading("AI 万物识别","认识眼前的世界",back)
  PreviewPanel("模拟物体识别"){LensIcon("box",Color.White,80.dp);Text(english.getValue(sample),color=Color.White,style=MaterialTheme.typography.headlineLarge)}
  ChoiceRow(english.keys.toList(),sample){sample=it}
  InfoCard{Text(english.getValue(sample),style=MaterialTheme.typography.headlineMedium);Text(sample);Text("物体名称与学习释义 · 示例",color=LensMuted)}
  DemoNote()
 }
}
