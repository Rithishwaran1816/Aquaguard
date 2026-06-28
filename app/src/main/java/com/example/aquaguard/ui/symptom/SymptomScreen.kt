package com.example.aquaguard.ui.symptom

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.components.GlassTextField
import com.example.aquaguard.ui.theme.GradientCyan
import com.example.aquaguard.ui.theme.GradientTeal

import androidx.compose.material3.CircularProgressIndicator
import com.example.aquaguard.viewmodel.SymptomViewModel
import com.example.aquaguard.viewmodel.SymptomState

@Composable
fun SymptomScreen(
    viewModel: SymptomViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val symptomsList = listOf(
        "Fever", "Cough", "Headache", "Vomiting",
        "Diarrhea", "Fatigue", "Body Pain", "Breathing Problems"
    )

    // Multi-selection set
    val selectedSymptoms = remember { mutableStateListOf<String>() }
    
    // Severity slider state (1 to 10)
    var severity by remember { mutableStateOf(5f) }
    
    // Inputs
    var duration by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    val symptomState by viewModel.symptomState.collectAsState()

    LaunchedEffect(symptomState) {
        if (symptomState is SymptomState.Success) {
            // Clear fields
            selectedSymptoms.clear()
            severity = 5f
            duration = ""
            notes = ""
            viewModel.resetState()
            onNavigateBack()
        }
    }

    AnimatedBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Log Symptoms",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 20.dp)
            )

            if (symptomState is SymptomState.Error) {
                Text(
                    text = (symptomState as SymptomState.Error).message,
                    color = Color(0xFFFF5252),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                // Section 1: Symptom Selector Title
                item {
                    Text(
                        text = "Select all symptoms you are experiencing:",
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Section 2: Grid of selectable symptoms (2 columns)
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        for (i in symptomsList.indices step 2) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                for (j in 0..1) {
                                    if (i + j < symptomsList.size) {
                                        val symptom = symptomsList[i + j]
                                        val isSelected = selectedSymptoms.contains(symptom)
                                        
                                        // Custom clickable chip
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(54.dp)
                                                .clip(RoundedCornerShape(16.dp))
                                                .background(
                                                    if (isSelected) Color.Cyan.copy(alpha = 0.22f) 
                                                    else Color.White.copy(alpha = 0.12f)
                                                )
                                                .border(
                                                    width = 1.dp,
                                                    color = if (isSelected) Color.Cyan else Color.White.copy(alpha = 0.2f),
                                                    shape = RoundedCornerShape(16.dp)
                                                )
                                                .clickable {
                                                    if (isSelected) {
                                                        selectedSymptoms.remove(symptom)
                                                    } else {
                                                        selectedSymptoms.add(symptom)
                                                    }
                                                }
                                                .padding(horizontal = 12.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = symptom,
                                                color = if (isSelected) Color.Cyan else Color.White,
                                                fontSize = 14.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    } else {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }

                // Section 3: Severity Slider Card
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Symptom Severity",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${severity.toInt()} / 10",
                                    color = Color.Cyan,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(8.dp))
                            
                            Slider(
                                value = severity,
                                onValueChange = { severity = it },
                                valueRange = 1f..10f,
                                steps = 8,
                                colors = SliderDefaults.colors(
                                    thumbColor = Color.Cyan,
                                    activeTrackColor = Color.Cyan.copy(alpha = 0.8f),
                                    inactiveTrackColor = Color.White.copy(alpha = 0.2f),
                                    activeTickColor = Color.Transparent,
                                    inactiveTickColor = Color.Transparent
                                ),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Section 4: Duration & Custom Notes
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "Duration & Notes",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            GlassTextField(
                                value = duration,
                                onValueChange = { duration = it },
                                placeholder = "Duration (e.g. 2 days, 5 hours)",
                                modifier = Modifier.fillMaxWidth()
                            )

                            GlassTextField(
                                value = notes,
                                onValueChange = { notes = it },
                                placeholder = "Any additional notes or warning signs...",
                                singleLine = false,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(100.dp)
                            )
                        }
                    }
                }

                // Section 5: Submit Button
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    if (symptomState is SymptomState.Loading) {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = Color.White)
                        }
                    } else {
                        GlassButton(
                            text = "Submit Symptom Log",
                            onClick = {
                                if (selectedSymptoms.isNotEmpty()) {
                                    viewModel.reportSymptom(
                                        symptoms = selectedSymptoms.joinToString(", "),
                                        severity = severity.toInt(),
                                        duration = duration,
                                        notes = notes
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
