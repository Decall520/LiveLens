package com.example.livelens.ui.vocabulary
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

@Composable fun VocabularyScreen(){
 var reviewed by remember{mutableStateOf(setOf<String>())}
 val words=listOf("airport" to "机场","museum" to "博物馆","intelligence" to "智能")
 ScreenColumn{
  PageHeading("AI 智能生词本","把生活中的每次翻译变成学习")
  InfoCard{Text("示例复习进度",style=MaterialTheme.typography.titleLarge);LinearProgressIndicator(progress={reviewed.size/3f},modifier=Modifier.fillMaxWidth());Text("已复习 "+reviewed.size+" / 3")}
  words.forEach{(en,zh)->InfoCard{Row(verticalAlignment=Alignment.CenterVertically){Column(Modifier.weight(1f)){Text(en,style=MaterialTheme.typography.titleLarge);Text(zh,color=LensMuted)};Checkbox(checked=en in reviewed,onCheckedChange={reviewed=if(it)reviewed+en else reviewed-en})}}}
  DemoNote()
 }
}
