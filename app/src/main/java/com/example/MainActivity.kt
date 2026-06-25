package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        LuminaStudioScreen()
      }
    }
  }
}

@Composable
fun LuminaStudioScreen() {
  var selectedTab by remember { mutableStateOf("Color") }
  
  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    topBar = { TopMenuBar() }
  ) { padding ->
    Column(
      modifier = Modifier
        .padding(padding)
        .fillMaxSize()
        .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
      Row(modifier = Modifier.weight(1.3f).fillMaxWidth()) {
        VideoPreviewArea(modifier = Modifier.weight(1.6f).fillMaxHeight())
        Spacer(Modifier.width(16.dp))
        InspectorPanel(
          modifier = Modifier.weight(1f).fillMaxHeight(),
          selectedTab = selectedTab,
          onTabSelected = { selectedTab = it }
        )
      }
      Spacer(Modifier.height(16.dp))
      TimelineArea(modifier = Modifier.weight(1f).fillMaxWidth())
    }
  }
}

// --- TOP MENU ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopMenuBar() {
  TopAppBar(
    title = {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Logo", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(12.dp))
        Text(
          "Lumina Studio", 
          style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
          )
        )
        Spacer(Modifier.width(8.dp))
        Badge(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
          Text("PRO", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
        }
      }
    },
    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
    actions = {
      IconButton(onClick = {}) { Icon(Icons.Rounded.Undo, "Undo", tint = MaterialTheme.colorScheme.onSurfaceVariant) }
      IconButton(onClick = {}) { Icon(Icons.Rounded.Redo, "Redo", tint = MaterialTheme.colorScheme.onSurfaceVariant) }
      Spacer(Modifier.width(16.dp))
      Button(
        onClick = { },
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(horizontal = 24.dp)
      ) {
        Icon(Icons.Rounded.Upload, "Export", modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text("Export")
      }
      Spacer(Modifier.width(8.dp))
    }
  )
}

// --- VIDEO PREVIEW ---
@Composable
fun VideoPreviewArea(modifier: Modifier = Modifier) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(16.dp))
      .background(MaterialTheme.colorScheme.surface)
      .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
  ) {
    // Simulated Video Content
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.linearGradient(
            colors = listOf(Color(0xFF1E1B4B), Color(0xFF0F172A), Color(0xFF020617))
          )
        )
    ) {
      Icon(
        imageVector = Icons.Rounded.PlayCircleFilled,
        contentDescription = "Play",
        modifier = Modifier.align(Alignment.Center).size(64.dp),
        tint = Color.White.copy(alpha = 0.5f)
      )
      
      // Floating Time/Resolution Badge
      Box(
        modifier = Modifier
          .align(Alignment.TopEnd)
          .padding(16.dp)
          .clip(RoundedCornerShape(6.dp))
          .background(Color.Black.copy(alpha = 0.5f))
          .padding(horizontal = 8.dp, vertical = 4.dp)
      ) {
        Text("4K • 60FPS", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
      }
    }
    
    // Playback Controls Hovering at Bottom
    Row(
      modifier = Modifier
        .align(Alignment.BottomCenter)
        .padding(bottom = 16.dp)
        .clip(RoundedCornerShape(24.dp))
        .background(Color.White.copy(alpha = 0.1f)) // Glassmorphism effect
        .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
        .padding(horizontal = 16.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Text("00:01:24:12", color = Color.White, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace, fontSize = 14.sp)
      Spacer(Modifier.width(24.dp))
      Icon(Icons.Rounded.SkipPrevious, "Prev", tint = Color.White, modifier = Modifier.size(24.dp))
      Spacer(Modifier.width(16.dp))
      Icon(Icons.Rounded.PlayArrow, "Play", tint = Color.White, modifier = Modifier.size(28.dp))
      Spacer(Modifier.width(16.dp))
      Icon(Icons.Rounded.SkipNext, "Next", tint = Color.White, modifier = Modifier.size(24.dp))
      Spacer(Modifier.width(24.dp))
      Icon(Icons.Rounded.Fullscreen, "Fullscreen", tint = Color.White, modifier = Modifier.size(20.dp))
    }
  }
}

// --- INSPECTOR PANEL ---
@Composable
fun InspectorPanel(modifier: Modifier = Modifier, selectedTab: String, onTabSelected: (String) -> Unit) {
  Column(
    modifier = modifier
      .clip(RoundedCornerShape(16.dp))
      .background(MaterialTheme.colorScheme.surface)
      .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
      .padding(16.dp)
  ) {
    // Custom Tab Row
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(8.dp))
        .background(Color.White.copy(alpha = 0.03f))
        .padding(4.dp),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      listOf("Color", "Audio", "AI Music").forEach { tab ->
        val isSelected = selectedTab == tab
        Box(
          modifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(6.dp))
            .background(if (isSelected) MaterialTheme.colorScheme.surfaceVariant else Color.Transparent)
            .clickable { onTabSelected(tab) }
            .padding(vertical = 8.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(
            tab,
            color = if (isSelected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            fontSize = 13.sp
          )
        }
      }
    }
    
    Spacer(Modifier.height(16.dp))
    
    // Tab Content
    when (selectedTab) {
      "Color" -> ColorAndLightPanel()
      "Audio" -> AudioLabPanel()
      "AI Music" -> AIMusicPanel()
      else -> ColorAndLightPanel()
    }
  }
}

@Composable
fun ColorAndLightPanel() {
  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Text("Lumina Color Engine", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
      Spacer(Modifier.height(8.dp))
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
        ColorWheelMock("Shadows")
        ColorWheelMock("Midtones")
        ColorWheelMock("Highlights")
      }
    }
    
    item {
      Divider(color = MaterialTheme.colorScheme.outlineVariant)
      Spacer(Modifier.height(16.dp))
      CustomSlider("Exposure", 0.5f)
      CustomSlider("Contrast", 0.7f)
      CustomSlider("Highlights", 0.4f)
      CustomSlider("Shadows", 0.6f)
    }
  }
}

@Composable
fun AudioLabPanel() {
  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Text("AI Intelligence", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.tertiary)
      Spacer(Modifier.height(12.dp))
      
      // Voice Isolation Card
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.1f))
          .border(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
          .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Rounded.GraphicEq, "Voice", tint = MaterialTheme.colorScheme.tertiary)
          Spacer(Modifier.width(12.dp))
          Column {
            Text("Voice Isolation", color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold)
            Text("Separates voice from bg noise", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
        }
        var isIsolated by remember { mutableStateOf(false) }
        Switch(
          checked = isIsolated, 
          onCheckedChange = { isIsolated = it },
          colors = SwitchDefaults.colors(checkedThumbColor = MaterialTheme.colorScheme.tertiary, checkedTrackColor = MaterialTheme.colorScheme.tertiary.copy(0.5f))
        )
      }
    }
    
    item {
      Spacer(Modifier.height(8.dp))
      CustomSlider("Noise Reduction", 0.8f, color = MaterialTheme.colorScheme.secondary)
      
      Spacer(Modifier.height(16.dp))
      Text("Equalizer", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
      Spacer(Modifier.height(8.dp))
      // Mock EQ Visual
      Canvas(modifier = Modifier.fillMaxWidth().height(60.dp).clip(RoundedCornerShape(8.dp)).background(Color.White.copy(0.02f))) {
        val barWidth = 8.dp.toPx()
        val spacing = 4.dp.toPx()
        val bars = (size.width / (barWidth + spacing)).toInt()
        
        for (i in 0 until bars) {
          val height = kotlin.math.sin(i * 0.5f) * size.height * 0.4f + size.height * 0.5f
          drawRoundRect(
            color = Color(0xFF14B8A6).copy(alpha = 0.6f),
            topLeft = Offset(i * (barWidth + spacing), size.height - height.toFloat()),
            size = Size(barWidth, height.toFloat()),
            cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIMusicPanel() {
  var prompt by remember { mutableStateOf("") }
  var isGenerating by remember { mutableStateOf(false) }

  LazyColumn(
    modifier = Modifier.fillMaxSize(),
    verticalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    item {
      Text("AI Studio Composer", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.tertiary)
      Spacer(Modifier.height(12.dp))
      
      // Auto-analyze Context
      Button(
        onClick = { isGenerating = true },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        contentPadding = PaddingValues(16.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Rounded.AutoAwesome, "Auto", tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(20.dp))
          Spacer(Modifier.width(12.dp))
          Column(horizontalAlignment = Alignment.Start) {
            Text("Auto-Score Track", color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold)
            Text("Analyze video to generate music", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
          }
          Spacer(Modifier.weight(1f))
          Icon(Icons.Rounded.ChevronRight, "Go", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
      }
    }
    
    item {
      Spacer(Modifier.height(16.dp))
      Text("Or Describe the Mood", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
      Spacer(Modifier.height(8.dp))
      
      OutlinedTextField(
        value = prompt,
        onValueChange = { prompt = it },
        placeholder = { Text("e.g. Cinematic orchestral intro, rising tension...", fontSize = 13.sp) },
        modifier = Modifier.fillMaxWidth().height(100.dp),
        colors = OutlinedTextFieldDefaults.colors(
          focusedContainerColor = Color.White.copy(0.02f),
          unfocusedContainerColor = Color.White.copy(0.02f),
          focusedBorderColor = MaterialTheme.colorScheme.tertiary,
          unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
        ),
        textStyle = LocalTextStyle.current.copy(fontSize = 13.sp)
      )
      
      Spacer(Modifier.height(12.dp))
      
      Button(
        onClick = { isGenerating = true },
        modifier = Modifier.fillMaxWidth().height(48.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
        shape = RoundedCornerShape(8.dp)
      ) {
        if (isGenerating) {
          CircularProgressIndicator(modifier = Modifier.size(20.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
          Spacer(Modifier.width(8.dp))
          Text("Generating...", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
        } else {
          Icon(Icons.Rounded.MusicNote, "Generate", modifier = Modifier.size(18.dp))
          Spacer(Modifier.width(8.dp))
          Text("Generate Track", fontWeight = FontWeight.Bold)
        }
      }
    }
    
    item {
      Spacer(Modifier.height(16.dp))
      Divider(color = MaterialTheme.colorScheme.outlineVariant)
      Spacer(Modifier.height(16.dp))
      Text("Library", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onBackground)
      Spacer(Modifier.height(8.dp))
      
      // Mock generated track 1
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceVariant), contentAlignment = Alignment.Center) {
          Icon(Icons.Rounded.PlayArrow, "Play", tint = MaterialTheme.colorScheme.onBackground)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text("Cinematic Tension_01", color = MaterialTheme.colorScheme.onBackground, fontSize = 13.sp, fontWeight = FontWeight.Bold)
          Text("0:45 • AI Generated", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
        }
        IconButton(onClick = {}) {
          Icon(Icons.Rounded.AddCircleOutline, "Add to Timeline", tint = MaterialTheme.colorScheme.tertiary)
        }
      }
      
      // Mock generated track 2
      Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surfaceVariant), contentAlignment = Alignment.Center) {
          Icon(Icons.Rounded.PlayArrow, "Play", tint = MaterialTheme.colorScheme.onBackground)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Text("Ambient Opening", color = MaterialTheme.colorScheme.onBackground, fontSize = 13.sp, fontWeight = FontWeight.Bold)
          Text("2:10 • AI Generated", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
        }
        IconButton(onClick = {}) {
          Icon(Icons.Rounded.AddCircleOutline, "Add to Timeline", tint = MaterialTheme.colorScheme.tertiary)
        }
      }
    }
  }
}

@Composable
fun CustomSlider(label: String, initialValue: Float, color: Color = MaterialTheme.colorScheme.primary) {
  var sliderValue by remember { mutableFloatStateOf(initialValue) }
  Column(modifier = Modifier.padding(vertical = 4.dp)) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
      Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
      Text("${(sliderValue * 100).toInt()}", color = MaterialTheme.colorScheme.onBackground, fontSize = 13.sp, fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace)
    }
    Slider(
      value = sliderValue,
      onValueChange = { sliderValue = it },
      colors = SliderDefaults.colors(
        thumbColor = color,
        activeTrackColor = color,
        inactiveTrackColor = MaterialTheme.colorScheme.surfaceVariant
      )
    )
  }
}

@Composable
fun ColorWheelMock(label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Box(
      modifier = Modifier
        .size(64.dp)
        .clip(CircleShape)
        .border(4.dp, MaterialTheme.colorScheme.surfaceVariant, CircleShape)
        .background(Brush.sweepGradient(listOf(Color.Red, Color.Yellow, Color.Green, Color.Cyan, Color.Blue, Color.Magenta, Color.Red)))
    ) {
      Box(modifier = Modifier.align(Alignment.Center).size(20.dp).clip(CircleShape).background(Color.White))
    }
    Spacer(Modifier.height(8.dp))
    Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
  }
}

// --- TIMELINE AREA ---
@Composable
fun TimelineArea(modifier: Modifier = Modifier) {
  val scrollState = rememberScrollState()
  
  Column(
    modifier = modifier
      .clip(RoundedCornerShape(16.dp))
      .background(MaterialTheme.colorScheme.surface)
      .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(16.dp))
  ) {
    // Toolbar above timeline
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Icon(Icons.Rounded.ContentCut, "Cut", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Icon(Icons.Rounded.ContentCopy, "Copy", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Icon(Icons.Rounded.Delete, "Delete", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Box(modifier = Modifier.width(1.dp).height(24.dp).background(MaterialTheme.colorScheme.outlineVariant))
        Icon(Icons.Rounded.Add, "Add Media", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
      }
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Rounded.ZoomOut, "Zoom out", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        CustomSlider("", 0.5f, color = MaterialTheme.colorScheme.onSurfaceVariant) // Need a smaller width version, but mock is ok
        Spacer(Modifier.width(8.dp))
        Icon(Icons.Rounded.ZoomIn, "Zoom in", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
      }
    }
    
    Divider(color = MaterialTheme.colorScheme.outlineVariant)
    
    // Multi-track Timeline Container
    Box(modifier = Modifier.fillMaxSize()) {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .horizontalScroll(scrollState)
      ) {
        // Time Ruler
        Ruler()
        
        Spacer(Modifier.height(8.dp))
        
        // Tracks
        TrackRow(name = "V1", color = MaterialTheme.colorScheme.primary, blocks = listOf(Pair(0, 300), Pair(310, 200)))
        TrackRow(name = "V2", color = Color(0xFFA855F7), blocks = listOf(Pair(150, 150)))
        TrackRow(name = "A1", color = MaterialTheme.colorScheme.secondary, isAudio = true, blocks = listOf(Pair(0, 510)))
        TrackRow(name = "A2", color = MaterialTheme.colorScheme.secondary, isAudio = true, blocks = listOf(Pair(100, 400)))
      }
      
      // Fixed Playhead
      Box(
        modifier = Modifier
          .padding(start = 240.dp) // Fixed at some point
          .width(2.dp)
          .fillMaxHeight()
          .background(MaterialTheme.colorScheme.tertiary)
      ) {
        Icon(
          Icons.Rounded.LocationOn, 
          contentDescription = null, 
          tint = MaterialTheme.colorScheme.tertiary, 
          modifier = Modifier.offset(x = (-11).dp, y = (-8).dp).size(24.dp)
        )
      }
    }
  }
}

@Composable
fun Ruler() {
  Canvas(modifier = Modifier.fillMaxWidth().height(24.dp)) {
    val rulerWidth = 2000.dp.toPx() // Simulated large width
    var x = 0f
    val markPaintColor = Color(0xFF6B7280)
    while (x < rulerWidth) {
      if (x % 100 == 0f) {
        drawLine(markPaintColor, Offset(x, 0f), Offset(x, 20f), strokeWidth = 2f)
      } else {
        drawLine(markPaintColor, Offset(x, 8f), Offset(x, 20f), strokeWidth = 1f)
      }
      x += 20f
    }
  }
}

@Composable
fun TrackRow(name: String, color: Color, isAudio: Boolean = false, blocks: List<Pair<Int, Int>>) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .height(60.dp)
      .padding(vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    // Track Header (Sticky left)
    Box(
      modifier = Modifier
        .width(60.dp)
        .fillMaxHeight()
        .background(MaterialTheme.colorScheme.surfaceVariant)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
        .padding(8.dp),
      contentAlignment = Alignment.CenterStart
    ) {
      Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(if (isAudio) Icons.Rounded.Audiotrack else Icons.Rounded.Movie, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp)
      }
    }
    
    // Track Content Area
    Box(
      modifier = Modifier
        .width(2000.dp)
        .fillMaxHeight()
        .background(Color.White.copy(0.01f))
        .border(0.5.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
      blocks.forEach { (start, width) ->
        Box(
          modifier = Modifier
            .offset(x = start.dp)
            .width(width.dp)
            .fillMaxHeight()
            .clip(RoundedCornerShape(6.dp))
            .background(color.copy(alpha = 0.2f))
            .border(1.dp, color, RoundedCornerShape(6.dp))
            .padding(4.dp)
        ) {
          if (isAudio) {
            AudioWaveformMock(color)
          } else {
            // Video frames mockup
            Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
              repeat((width / 40)) {
                Box(modifier = Modifier.size(30.dp, 20.dp).background(Color.White.copy(0.1f), RoundedCornerShape(4.dp)))
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun AudioWaveformMock(color: Color) {
  Canvas(modifier = Modifier.fillMaxSize()) {
    val path = Path()
    var x = 0f
    path.moveTo(x, size.height / 2)
    while (x < size.width) {
      val h = Math.random().toFloat() * size.height
      path.lineTo(x, (size.height / 2) - h / 2)
      path.lineTo(x, (size.height / 2) + h / 2)
      x += 4f
    }
    drawPath(path, color, style = Stroke(width = 2f, cap = StrokeCap.Round))
  }
}
