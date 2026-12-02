package com.example.livelens.ui.home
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

import androidx.compose.ui.graphics.Brush
import com.example.livelens.navigation.Page

@Composable fun HomeScreen(navigate:(Page)->Unit){
 ScreenColumn{
  Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(12.dp)){
   Box(Modifier.size(48.dp).background(LensBlue,RoundedCornerShape(15.dp)),contentAlignment=Alignment.Center){LensIcon("scan",Color.White,28.dp)}
   Column{Text("LiveLens",style=MaterialTheme.typography.headlineMedium);Text("AI 视觉双语翻译",color=LensMuted)}
  }
  Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text("看见世界，即时理解",style=MaterialTheme.typography.titleMedium);Text("端云混合",color=LensBlue,style=MaterialTheme.typography.labelMedium)}
  Column(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Color(0xFF1859E8),Color(0xFF52A9FF))),RoundedCornerShape(24.dp)).padding(22.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
   LensIcon("scan",Color.White,44.dp)
   Text("AR 实时双语翻译",color=Color.White,style=MaterialTheme.typography.headlineMedium)
   Text("照哪翻哪 · 原文与译文实时对照",color=Color.White)
   Button(onClick={navigate(Page.AR)},colors=ButtonDefaults.buttonColors(containerColor=Color.White,contentColor=LensBlue)){Text("立即开始  ›")}
  }
  Text("探索功能",style=MaterialTheme.typography.titleLarge)
  val pages=listOf(Page.RECOGNITION,Page.QA,Page.CONVERSATION,Page.SCENE,Page.SUBTITLE,Page.VOCABULARY)
  pages.chunked(2).forEach{pair->
   Row(horizontalArrangement=Arrangement.spacedBy(12.dp)){
    pair.forEach{p->
     Card(onClick={navigate(p)},modifier=Modifier.weight(1f).height(126.dp),colors=CardDefaults.cardColors(containerColor=Color.White)){
      Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){
       Box(Modifier.size(40.dp).background(LensPale,RoundedCornerShape(12.dp)),contentAlignment=Alignment.Center){LensIcon(p.glyph)}
       Text(if(p==Page.VOCABULARY)"AI 智能生词本" else p.label,style=MaterialTheme.typography.titleMedium)
      }
     }
    }
   }
  }
  DemoNote()
 }
}
