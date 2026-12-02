package com.example.livelens.ui.ar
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

@Composable fun ArScreen(back:()->Unit){
 var mode by remember{mutableStateOf("双语对照")}
 var active by remember{mutableStateOf(true)}
 ScreenColumn{
  PageHeading("AR 实时双语翻译","让译文跟随现实世界",back)
  LanguageBar()
  PreviewPanel("模拟取景画面"){
   LensIcon("scan",Color.White,38.dp)
   listOf("Airport" to "机场","Train Station" to "火车站","City Center" to "市中心").forEach{(en,zh)->
    Column(Modifier.fillMaxWidth().border(1.dp,Color(0xFF7DBEFF),RoundedCornerShape(12.dp)).background(Color(0xFF23568C),RoundedCornerShape(12.dp)).padding(12.dp)){
     if(!active||mode!="原文覆盖")Text(en,color=Color.White,style=MaterialTheme.typography.titleLarge)
     if(active)Text(if(mode=="译文悬浮")"◇ "+zh else zh,color=Color(0xFFC9E4FF),style=MaterialTheme.typography.titleMedium)
    }
   }
  }
  ChoiceRow(listOf("原文覆盖","双语对照","译文悬浮"),mode){mode=it}
  Button(onClick={active=!active},modifier=Modifier.fillMaxWidth()){Text(if(active)"暂停模拟翻译" else "恢复模拟翻译")}
  DemoNote()
 }
}
