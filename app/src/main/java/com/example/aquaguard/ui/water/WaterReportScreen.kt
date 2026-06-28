package com.example.aquaguard.ui.water

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.components.GlassTextField
import com.example.aquaguard.ui.components.LoadingIndicator
import com.example.aquaguard.viewmodel.WaterViewModel
import com.example.aquaguard.viewmodel.WaterQualityState
import com.example.aquaguard.viewmodel.WaterIntakeViewModel

@Composable
fun WaterReportScreen(
    qualityViewModel: WaterViewModel,
    intakeViewModel: WaterIntakeViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Tab selector state
    var selectedTab by remember { mutableStateOf("safety") } // "safety" or "hydration"

    // --- Tab 1: Water Safety Reporting States ---
    val issuesList = listOf(
        "Dirty Water", "Water Leakage", "Water Discoloration",
        "Bad Smell", "Stagnant Water"
    )
    var selectedIssue by remember { mutableStateOf(issuesList[0]) }
    var description by remember { mutableStateOf("") }
    var safetySeverity by remember { mutableStateOf(5f) } // 1 to 10
    var latitude by remember { mutableStateOf<Double?>(null) }
    var longitude by remember { mutableStateOf<Double?>(null) }
    var mockGpsText by remember { mutableStateOf("Location: Not captured") }
    var mockImageUploaded by remember { mutableStateOf(false) }

    val qualityState by qualityViewModel.state.collectAsState()

    LaunchedEffect(qualityState) {
        if (qualityState is WaterQualityState.Success) {
            qualityViewModel.resetState()
            onNavigateBack()
        }
    }

    // --- Tab 2: Hydration Intake States ---
    val loggedWater = intakeViewModel.totalIntakeMl
    val targetWater = 3000

    AnimatedBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (selectedTab == "safety") "Safety Report" else "Water Intake",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                
                // Circular Back Button
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.1f))
                        .clickable { onNavigateBack() },
                    contentAlignment = Alignment.Center
                ) {
                    Text("<", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Tab Selector Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.08f))
                    .padding(4.dp)
            ) {
                // Safety Tab Button
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (selectedTab == "safety") Color.White.copy(alpha = 0.15f) else Color.Transparent)
                        .clickable { selectedTab = "safety" },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Report Quality Issue",
                        color = if (selectedTab == "safety") Color.Cyan else Color.White.copy(alpha = 0.7f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Hydration Tab Button
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(38.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(if (selectedTab == "hydration") Color.White.copy(alpha = 0.15f) else Color.Transparent)
                        .clickable { selectedTab = "hydration" },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Intake Tracker",
                        color = if (selectedTab == "hydration") Color.Cyan else Color.White.copy(alpha = 0.7f),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (qualityState is WaterQualityState.Error) {
                Text(
                    text = (qualityState as WaterQualityState.Error).message,
                    color = Color(0xFFFF5252),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // Screen Content List
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (selectedTab == "safety") {
                    item {
                        Text(
                            text = "Select issue type:",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Dropdown mock: just list them and tap to select
                    items(issuesList.size) { index ->
                        val issue = issuesList[index]
                        val isSelected = selectedIssue == issue
                        GlassCard(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { selectedIssue = issue }
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = issue,
                                    color = if (isSelected) Color.Cyan else Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                                if (isSelected) {
                                    Text(
                                        text = "Selected",
                                        color = Color.Cyan,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    item {
                        GlassTextField(
                            value = description,
                            onValueChange = { description = it },
                            placeholder = "Describe the issue...",
                            singleLine = false,
                            modifier = Modifier.fillMaxWidth().height(100.dp)
                        )
                    }

                    item {
                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { mockImageUploaded = !mockImageUploaded }
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Draw mock camera vector
                                Canvas(modifier = Modifier.size(36.dp)) {
                                    val w = size.width
                                    val h = size.height
                                    val cameraPath = Path().apply {
                                        moveTo(w * 0.15f, h * 0.35f)
                                        lineTo(w * 0.3f, h * 0.35f)
                                        lineTo(w * 0.35f, h * 0.2f)
                                        lineTo(w * 0.65f, h * 0.2f)
                                        lineTo(w * 0.7f, h * 0.35f)
                                        lineTo(w * 0.85f, h * 0.35f)
                                        lineTo(w * 0.85f, h * 0.8f)
                                        lineTo(w * 0.15f, h * 0.8f)
                                        close()
                                    }
                                    drawPath(
                                        path = cameraPath,
                                        color = Color.White.copy(alpha = 0.7f),
                                        style = Stroke(width = 2.dp.toPx())
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = if (mockImageUploaded) "✓ Photo Attached" else "Upload Incident Photo (Optional)",
                                    color = if (mockImageUploaded) Color.Green else Color.White.copy(alpha = 0.7f),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }

                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = "Incident Location",
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = mockGpsText,
                                    color = Color.White.copy(alpha = 0.8f),
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                GlassButton(
                                    text = "Capture GPS Coordinates",
                                    onClick = { 
                                        latitude = 37.7749
                                        longitude = -122.4194
                                        mockGpsText = "Latitude: $latitude, Longitude: $longitude (Mocked)"
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Urgency Severity",
                                        color = Color.White,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${safetySeverity.toInt()} / 10",
                                        color = Color.Cyan,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Slider(
                                    value = safetySeverity,
                                    onValueChange = { safetySeverity = it },
                                    valueRange = 1f..10f,
                                    steps = 8,
                                    colors = SliderDefaults.colors(
                                        thumbColor = Color.Cyan,
                                        activeTrackColor = Color.Cyan.copy(alpha = 0.8f),
                                        inactiveTrackColor = Color.White.copy(alpha = 0.2f)
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    item {
                        if (qualityState is WaterQualityState.Loading) {
                            CircularProgressIndicator(color = Color.White)
                        } else {
                            GlassButton(
                                text = "Submit Safety Report",
                                onClick = {
                                    qualityViewModel.submitReport(
                                        issueType = selectedIssue,
                                        description = description,
                                        severity = safetySeverity.toInt(),
                                        latitude = latitude,
                                        longitude = longitude
                                    )
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                } else {
                    // Intake Tracker Tab
                    item {
                        GlassCard(modifier = Modifier.size(230.dp)) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                LoadingIndicator(size = 90.dp)
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(
                                    text = "$loggedWater / $targetWater ml",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            GlassButton(
                                text = "+250 ml",
                                onClick = { intakeViewModel.logWater(250) },
                                modifier = Modifier.weight(1f)
                            )
                            GlassButton(
                                text = "+500 ml",
                                onClick = { intakeViewModel.logWater(500) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
