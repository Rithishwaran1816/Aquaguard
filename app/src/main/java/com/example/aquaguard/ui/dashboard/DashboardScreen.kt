package com.example.aquaguard.ui.dashboard

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseOutQuad
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.CustomIcons
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.theme.GradientCyan
import com.example.aquaguard.ui.theme.GradientTeal

@Composable
fun DashboardScreen(
    onNavigateToSection: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Animating Community Health Score statistic on launch
    val communityHealthScore = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        communityHealthScore.animateTo(
            targetValue = 92f,
            animationSpec = tween(durationMillis = 1800, easing = EaseOutQuad)
        )
    }

    AnimatedBackground(modifier = modifier) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Dashboard",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 20.dp)
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(bottom = 88.dp) // padding for FAB offset
                ) {
                    // 1. Community Health Score (Animated Statistic)
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Community Health Score",
                                        color = Color.White.copy(alpha = 0.65f),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Zone B-12 District",
                                        color = Color.White,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Based on local reports & water purity logs.",
                                        color = Color.White.copy(alpha = 0.8f),
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }
                                
                                // Animated Score badge circle
                                Box(
                                    modifier = Modifier
                                        .size(72.dp)
                                        .shadow(4.dp, CircleShape)
                                        .clip(CircleShape)
                                        .background(
                                            brush = Brush.verticalGradient(
                                                listOf(GradientTeal.copy(alpha = 0.3f), GradientCyan.copy(alpha = 0.3f))
                                            )
                                        )
                                        .border(
                                            width = 1.5.dp,
                                            color = Color.Cyan.copy(alpha = 0.4f),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${communityHealthScore.value.toInt()}",
                                        color = Color.White,
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Black,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }

                    // 2. Water Safety Status & Active Alerts
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Water Safety Status
                            GlassCard(modifier = Modifier.weight(1f)) {
                                Column {
                                    Text(
                                        text = "Water Safety",
                                        color = Color.White.copy(alpha = 0.65f),
                                        fontSize = 13.sp
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "98.2% PURE",
                                        color = Color.Cyan,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Text(
                                        text = "Standard grid",
                                        color = Color.White.copy(alpha = 0.8f),
                                        fontSize = 11.sp
                                    )
                                }
                            }

                            // Active Alerts
                            GlassCard(
                                modifier = Modifier.weight(1f),
                                borderColor = Color(0x66FF5252),
                                glassColor = Color(0x264A0E0E) // slight red tint alert card
                            ) {
                                Column {
                                    Text(
                                        text = "Active Alerts",
                                        color = Color.White.copy(alpha = 0.65f),
                                        fontSize = 13.sp
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "0 ALERTS",
                                        color = Color.Green,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                    Text(
                                        text = "Grid running safe",
                                        color = Color.White.copy(alpha = 0.8f),
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }

                    // 3. Recent Reports
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = "Recent Reports",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )
                                
                                val recentLogs = listOf(
                                    "Hydro-Purity checked at 08:30 AM" to "Safe",
                                    "Zone B Chlorine levels adjustment completed" to "Alert Done",
                                    "Daily hydration targets tracked successfully" to "Healthy"
                                )
                                
                                recentLogs.forEach { (title, tag) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = title,
                                            color = Color.White.copy(alpha = 0.9f),
                                            fontSize = 13.sp,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = tag,
                                            color = if (tag == "Healthy") Color.Green else Color.Cyan,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(start = 8.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(1.dp).fillMaxWidth().background(Color.White.copy(alpha = 0.08f)))
                                }
                            }
                        }
                    }

                    // 4. Nearby Hospitals
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Column {
                                Text(
                                    text = "Nearby Safety Facilities",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(bottom = 12.dp)
                                )
                                
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(text = "City Care Hospital", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        Text(text = "Distance: 1.2 km", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                                    }
                                    Text(text = "Recruiting", color = Color.Green, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(text = "Metro Emergency Desk", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        Text(text = "Distance: 3.4 km", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                                    }
                                    Text(text = "Recruiting", color = Color.Green, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // 5. Floating Action Button (FAB) (Frosted glass overlay circular button)
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 16.dp, end = 16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .shadow(12.dp, CircleShape)
                        .clip(CircleShape)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(GradientTeal, GradientCyan)
                            )
                        )
                        .clickable { onNavigateToSection("chatbot") },
                    contentAlignment = Alignment.Center
                ) {
                    CustomIcons.Chat(modifier = Modifier.size(24.dp), tint = Color.White)
                }
            }
        }
    }
}
