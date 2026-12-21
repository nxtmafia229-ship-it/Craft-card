package com.invitecraft.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

private val Plum = Color(0xFF5942A8)
private val Gold = Color(0xFFC69A45)
private val Paper = Color(0xFFFAF9F7)
private val Ink = Color(0xFF24212B)
private val Muted = Color(0xFF77727E)
private data class Occasion(val title:String,val detail:String,val symbol:String)
private val occasions = listOf(
 Occasion("Wedding","Shaadi, Sangeet & Haldi","💍"), Occasion("Birthday","Milestones & firsts","🎂"),
 Occasion("Anniversary","Celebrate together","🥂"), Occasion("Festival","Diwali, Eid, Holi & more","🪔"),
 Occasion("Engagement","Roka & ring ceremony","💐"), Occasion("Baby Shower","Godh Bharai & naming","🧸"),
 Occasion("Custom Event","Griha Pravesh & more","✨")
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState); setContent { InviteCraftApp() } }
}

@Composable private fun InviteCraftApp() {
 var tab by rememberSaveable { mutableStateOf("Home") }
 var occasion by rememberSaveable { mutableStateOf<String?>(null) }
 var picker by rememberSaveable { mutableStateOf(false) }
 BackHandler(enabled=occasion!=null || tab!="Home" || picker) {
  when { picker -> picker=false; occasion!=null -> occasion=null; else -> tab="Home" }
 }
 MaterialTheme(colorScheme=lightColorScheme(primary=Plum,onPrimary=Color.White,secondary=Gold,background=Paper,onBackground=Ink,surface=Color.White,onSurface=Ink,onSurfaceVariant=Muted)) {
  Scaffold(containerColor=Paper,bottomBar={
   if(occasion==null && !picker) NavigationBar(containerColor=Color.White) {
    listOf("Home","My Designs","Settings").forEach { dest ->
     NavigationBarItem(selected=tab==dest,onClick={tab=dest},icon={Text(if(dest=="Home") "⌂" else if(dest=="My Designs") "▧" else "⚙")},label={Text(dest)})
    }
   }
  }) { padding ->
   when {
    picker -> OccasionPicker(Modifier.padding(padding),{occasion=it;picker=false},{picker=false})
    occasion!=null -> TemplateGallery(occasion!!,{occasion=null})
    tab=="My Designs" -> PlaceholderPage("My Designs","No saved drafts yet. Your invitation cards and exports will appear here.",{tab="Home"},Modifier.padding(padding))
    tab=="Settings" -> PlaceholderPage("Studio Preferences","Default card sizes, greeting languages and paper styles will be configurable here.",{tab="Home"},Modifier.padding(padding))
    else -> HomeScreen(Modifier.padding(padding),{picker=true},{occasion=it})
   }
  }
 }
}

@Composable private fun HomeScreen(modifier:Modifier=Modifier,onCreate:()->Unit,onOccasion:(String)->Unit) {
 LazyColumn(modifier=modifier.fillMaxSize(),contentPadding=PaddingValues(20.dp),verticalArrangement=Arrangement.spacedBy(22.dp)) {
  item {
   Row(verticalAlignment=Alignment.CenterVertically) {
    Column(Modifier.weight(1f)) {
     Text("InviteCraft",style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.Bold,color=Ink)
     Text("INDIAN CREATIVE STUDIO",style=MaterialTheme.typography.labelSmall,color=Gold,fontWeight=FontWeight.Bold)
    }
    Surface(shape=RoundedCornerShape(50),color=Color.White) { Text("✦",Modifier.padding(13.dp),color=Plum) }
   }
   Spacer(Modifier.height(8.dp))
   Text("Craft heartfelt invitations for every Indian celebration.",color=Muted,style=MaterialTheme.typography.bodyLarge)
  }
  item {
   Card(shape=RoundedCornerShape(24.dp),colors=CardDefaults.cardColors(containerColor=Color.Transparent),modifier=Modifier.fillMaxWidth()) {
    Column(Modifier.background(Brush.linearGradient(listOf(Color(0xFFEDE8FA),Color(0xFFF8F0DD),Color(0xFFF9ECEF)))).padding(22.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
     Text("NEW SEASON COLLECTION",color=Plum,style=MaterialTheme.typography.labelSmall,fontWeight=FontWeight.Bold)
     Text("Design invitations steeped in warmth & craft",color=Ink,style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
     Text("Thoughtfully tailored layouts for weddings, festivals and family milestones.",color=Muted)
     Button(onClick=onCreate,colors=ButtonDefaults.buttonColors(containerColor=Plum),contentPadding=PaddingValues(horizontal=20.dp,vertical=13.dp)){Text("+  Create Invitation")}
    }
   }
  }
  item { Column(verticalArrangement=Arrangement.spacedBy(4.dp)) {
   Text("Browse by Occasion",style=MaterialTheme.typography.headlineSmall,color=Ink)
   Text("Pick a celebration to explore card styles",color=Muted)
  } }
  items((occasions.size+1)/2) { index ->
   Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
    OccasionTile(occasions[index*2],Modifier.weight(1f)){onOccasion(occasions[index*2].title)}
    if(index*2+1<occasions.size) OccasionTile(occasions[index*2+1],Modifier.weight(1f)){onOccasion(occasions[index*2+1].title)} else Spacer(Modifier.weight(1f))
   }
  }
  item {
   Column(verticalArrangement=Arrangement.spacedBy(12.dp)) {
    Text("Recent Designs",style=MaterialTheme.typography.headlineSmall,color=Ink)
    Card(shape=RoundedCornerShape(20.dp),colors=CardDefaults.cardColors(containerColor=Color.White),modifier=Modifier.fillMaxWidth()) {
     Column(Modifier.fillMaxWidth().padding(22.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(10.dp)) {
      Text("✉",style=MaterialTheme.typography.displaySmall,color=Plum)
      Text("Your studio desk is clear",fontWeight=FontWeight.SemiBold,color=Ink)
      Text("Start with an occasion and create your first invitation in minutes.",color=Muted)
      OutlinedButton(onClick=onCreate){Text("Create Your First Design")}
     }
    }
   }
  }
 }
}

@Composable private fun OccasionTile(item:Occasion,modifier:Modifier=Modifier,onClick:()->Unit) {
 Card(onClick=onClick,modifier=modifier.height(132.dp),shape=RoundedCornerShape(18.dp),colors=CardDefaults.cardColors(containerColor=Color.White),elevation=CardDefaults.cardElevation(1.dp)) {
  Column(Modifier.fillMaxSize().padding(14.dp),verticalArrangement=Arrangement.SpaceBetween) {
   Text(item.symbol,style=MaterialTheme.typography.headlineSmall)
   Column {
    Text(item.title,color=Ink,fontWeight=FontWeight.SemiBold,maxLines=1,overflow=TextOverflow.Ellipsis)
    Text(item.detail,color=Muted,style=MaterialTheme.typography.bodySmall,maxLines=1,overflow=TextOverflow.Ellipsis)
   }
  }
 }
}

@Composable private fun OccasionPicker(modifier:Modifier,onChoose:(String)->Unit,onDismiss:()->Unit) {
 AlertDialog(onDismissRequest=onDismiss,title={Text("Choose an occasion")},text={
  Column(verticalArrangement=Arrangement.spacedBy(2.dp)) {
   occasions.forEach { item -> TextButton(onClick={onChoose(item.title)},modifier=Modifier.fillMaxWidth()) {
    Text("${item.symbol}   ${item.title}",modifier=Modifier.fillMaxWidth(),color=Ink)
   } }
  }
 },confirmButton={TextButton(onClick=onDismiss){Text("Close")}},modifier=modifier)
}

@Composable private fun PlaceholderPage(title:String,body:String,onBack:()->Unit,modifier:Modifier=Modifier) {
 Column(modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.spacedBy(16.dp)) {
  TextButton(onClick=onBack){Text("‹  Back")}
  Text(title,style=MaterialTheme.typography.headlineMedium,color=Ink,fontWeight=FontWeight.Bold)
  Text(body,color=Muted,style=MaterialTheme.typography.bodyLarge)
  if(title=="My Designs") Button(onClick=onBack){Text("Create an invitation")}
 }
}

@Composable private fun TemplateGallery(occasion:String,onBack:()->Unit) {
 var query by rememberSaveable(occasion){mutableStateOf("")}
 var style by rememberSaveable(occasion){mutableStateOf("All")}
 var selected by rememberSaveable(occasion){mutableStateOf<String?>(null)}
 val templates=com.invitecraft.core.InvitationTemplateCatalog.forOccasion(occasion).filter{(style=="All"||it.style==style)&&(query.isBlank()||it.name.contains(query,true))}
 Column(Modifier.fillMaxSize().padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  TextButton(onClick=onBack){Text("‹ Back")}
  Text(occasion+" Invitations",style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold,color=Ink)
  OutlinedTextField(query,{query=it},modifier=Modifier.fillMaxWidth(),singleLine=true,placeholder={Text("Search designs")})
  Row(horizontalArrangement=Arrangement.spacedBy(5.dp)){listOf("All","Traditional","Royal","Floral","Modern","Minimal").forEach{FilterChip(selected=style==it,onClick={style=it},label={Text(it)})}}
  if(selected!=null){
   val item=templates.firstOrNull{it.id==selected}
   if(item!=null){
    Box(Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(Brush.linearGradient(listOf(Color(item.backgroundStart),Color(item.backgroundEnd)))),contentAlignment=Alignment.Center){
     Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(12.dp),modifier=Modifier.padding(24.dp)){
      Text("✦  ✧  ✦",color=Color(item.accent))
      Text(item.headline,color=Color(item.accent),style=MaterialTheme.typography.headlineMedium,fontWeight=FontWeight.Bold,textAlign=TextAlign.Center)
      Box(Modifier.width(90.dp).height(1.dp).background(Color(item.accent)))
      Text(item.subtitle,color=Color.White,textAlign=TextAlign.Center)
      Text("EDITABLE TEXT LAYOUT",color=Color(item.accent),style=MaterialTheme.typography.labelSmall)
     }
    }
    Text(item.name+" • "+item.style+" • "+if(item.isPremium)"Premium" else "Free",color=Muted)
    Button(onClick={},modifier=Modifier.fillMaxWidth()){Text("Use This Template")}
    Text("Event details and editor are the next implementation milestone.",color=Muted)
   }
  }else{
   LazyColumn(verticalArrangement=Arrangement.spacedBy(14.dp),contentPadding=PaddingValues(bottom=24.dp)){
    items(templates){item->
     Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Color.White).clickable{selected=item.id}.padding(10.dp)){
      Box(Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(14.dp)).background(Brush.linearGradient(listOf(Color(item.backgroundStart),Color(item.backgroundEnd)))),contentAlignment=Alignment.Center){
       Column(horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.spacedBy(8.dp),modifier=Modifier.padding(18.dp)){
        Text("✦  ✧  ✦",color=Color(item.accent))
        Text(item.headline,color=Color(item.accent),style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold,textAlign=TextAlign.Center)
        Text(item.subtitle,color=Color.White,textAlign=TextAlign.Center)
       }
       Surface(Modifier.align(Alignment.TopEnd).padding(8.dp),shape=RoundedCornerShape(20.dp),color=if(item.isPremium)Color(0xFF3C284D) else Color.White){
        Text(if(item.isPremium)"PREMIUM" else "FREE",Modifier.padding(horizontal=10.dp,vertical=5.dp),color=if(item.isPremium)Color(0xFFFFD98A) else Plum,style=MaterialTheme.typography.labelSmall)
       }
      }
      Row(Modifier.fillMaxWidth().padding(top=10.dp),verticalAlignment=Alignment.CenterVertically){
       Column(Modifier.weight(1f)){Text(item.name,color=Ink,fontWeight=FontWeight.SemiBold);Text(item.style+" • Editable layout",color=Muted,style=MaterialTheme.typography.bodySmall)}
       Text("Preview ›",color=Plum)
      }
     }
    }
   }
  }
 }
}
