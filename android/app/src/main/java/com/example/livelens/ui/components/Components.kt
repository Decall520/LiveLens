package com.example.livelens.ui.components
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

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp

@Composable fun LensIcon(glyph:String, color:Color=LensBlue, size:Dp=26.dp) {
 Canvas(Modifier.size(size)) {
  val s=this.size.width; val w=s*.075f
  fun line(x:Float,y:Float,a:Float,b:Float)=drawLine(color,Offset(s*x,s*y),Offset(s*a,s*b),w,StrokeCap.Round)
  fun rect(x:Float,y:Float,a:Float,b:Float)=drawRect(color,Offset(s*x,s*y),Size(s*a,s*b),style=Stroke(w))
  when(glyph){
   "home"->{line(.12f,.45f,.5f,.12f);line(.5f,.12f,.88f,.45f);line(.22f,.4f,.22f,.86f);line(.78f,.4f,.78f,.86f);line(.22f,.86f,.78f,.86f);rect(.43f,.62f,.14f,.24f)}
   "history"->{drawCircle(color,s*.37f,style=Stroke(w));line(.5f,.5f,.5f,.25f);line(.5f,.5f,.68f,.62f)}
   "person","people"->{drawCircle(color,s*.17f,Offset(s*.5f,s*.28f),style=Stroke(w));drawArc(color,180f,180f,false,Offset(s*.17f,s*.52f),Size(s*.66f,s*.55f),style=Stroke(w))}
   "book"->{rect(.12f,.18f,.76f,.65f);line(.5f,.18f,.5f,.83f)}
   "scan"->{for(x in listOf(.12f,.88f)) for(y in listOf(.12f,.88f)){line(x,y,if(x<.5f)x+.22f else x-.22f,y);line(x,y,x,if(y<.5f)y+.22f else y-.22f)};line(.27f,.5f,.73f,.5f)}
   "play"->{rect(.12f,.2f,.76f,.6f);line(.43f,.36f,.65f,.5f);line(.65f,.5f,.43f,.64f);line(.43f,.64f,.43f,.36f)}
   "chat"->{rect(.13f,.16f,.74f,.58f);line(.3f,.74f,.24f,.9f);line(.24f,.9f,.48f,.74f);line(.29f,.4f,.71f,.4f);line(.29f,.55f,.58f,.55f)}
   "layers"->{line(.1f,.35f,.5f,.13f);line(.5f,.13f,.9f,.35f);line(.9f,.35f,.5f,.57f);line(.5f,.57f,.1f,.35f);line(.1f,.52f,.5f,.75f);line(.5f,.75f,.9f,.52f)}
   else->{rect(.18f,.18f,.64f,.64f);line(.18f,.18f,.82f,.82f);line(.82f,.18f,.18f,.82f)}
  }
 }
}
@Composable fun ScreenColumn(content:@Composable ColumnScope.()->Unit) {
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),verticalArrangement=Arrangement.spacedBy(16.dp),content=content)
}
@Composable fun PageHeading(title:String, subtitle:String, back:(()->Unit)?=null) {
 Column(verticalArrangement=Arrangement.spacedBy(5.dp)){
  if(back!=null) TextButton(onClick=back){Text("‹ 返回首页")}
  Text(title,style=MaterialTheme.typography.headlineMedium)
  Text(subtitle,color=LensMuted,style=MaterialTheme.typography.bodyMedium)
 }
}
@Composable fun InfoCard(content:@Composable ColumnScope.()->Unit){
 Card(colors=CardDefaults.cardColors(containerColor=Color.White),shape=RoundedCornerShape(20.dp),modifier=Modifier.fillMaxWidth()){
  Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp),content=content)
 }
}
@Composable fun DemoNote(){Text("UI 演示 · 尚未接入摄像头或 AI",color=LensMuted,style=MaterialTheme.typography.labelMedium)}
@Composable fun ChoiceRow(options:List<String>, selected:String, onSelect:(String)->Unit){
 Row(Modifier.horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(8.dp)){
  options.forEach{ FilterChip(selected=selected==it,onClick={onSelect(it)},label={Text(it)}) }
 }
}
@Composable fun PreviewPanel(title:String, content:@Composable ColumnScope.()->Unit){
 Box(Modifier.fillMaxWidth().background(Color(0xFF17385E),RoundedCornerShape(24.dp)).padding(20.dp)){
  Column(Modifier.fillMaxWidth(),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(16.dp)){
   Text(title,color=Color(0xFFBBD7FF),style=MaterialTheme.typography.labelMedium)
   content()
  }
 }
}
@Composable fun LanguageBar(){
 var english by remember { mutableStateOf(true) }
 Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
  Text(if(english)"English" else "中文",style=MaterialTheme.typography.titleMedium)
  OutlinedButton(onClick={english=!english}){Text("⇄")}
  Text(if(english)"中文" else "English",style=MaterialTheme.typography.titleMedium)
 }
}
