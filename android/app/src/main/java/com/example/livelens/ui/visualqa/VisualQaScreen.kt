package com.example.livelens.ui.visualqa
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

@Composable fun VisualQaScreen(back:()->Unit){
 var question by remember{mutableStateOf("")}
 var sent by remember{mutableStateOf("")}
 ScreenColumn{
  PageHeading("AI 视觉问答","对眼前的内容提出问题",back)
  PreviewPanel("模拟图像输入"){LensIcon("scan",Color.White,72.dp);Text("等待接入相机",color=Color.White)}
  if(sent.isNotBlank())InfoCard{Text("你的问题",color=LensBlue);Text(sent);Text("演示：问题已记录，云端 AI 尚未连接。",color=LensMuted)}
  OutlinedTextField(value=question,onValueChange={question=it},label={Text("想了解什么？")},modifier=Modifier.fillMaxWidth())
  Button(onClick={sent=question;question=""},enabled=question.isNotBlank(),modifier=Modifier.fillMaxWidth()){Text("发送问题")}
  DemoNote()
 }
}
