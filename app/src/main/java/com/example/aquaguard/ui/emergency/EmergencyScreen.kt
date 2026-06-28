package com.example.aquaguard.ui.emergency

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassButton
import com.example.aquaguard.ui.components.GlassCard

@Composable
fun EmergencyScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedBackground(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Emergency Desk",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 24.dp)
            )

            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Red glowing emergency glass card
                item {
                    GlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = Color(0xFFFF5252),
                        glassColor = Color(0x3D4A0E0E) // subtle red transparent backing
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "CRITICAL HYDRATION ALERT",
                                color = Color(0xFFFF5252),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            Text(
                                text = "If you or someone else is experiencing severe confusion, extreme dizziness, rapid heartbeat, or loss of consciousness, contact emergency services immediately.",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 14.sp,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                            
                            // High priority dial button
                            GlassButton(
                                text = "CALL EMERGENCY SERVICES (911)",
                                onClick = {},
                                gradientColors = listOf(Color(0xFFFF5252), Color(0xFFFF1744)),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Family Emergency Contacts
                item {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Column {
                            Text(
                                text = "Primary Care Physician",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Dr. Sarah Jenkins",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Text(
                                text = "+1 (555) 123-4567",
                                color = Color.Cyan,
                                fontSize = 14.sp
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "Emergency Contact (ICE)",
                                color = Color.White.copy(alpha = 0.6f),
                                fontSize = 14.sp
                            )
                            Text(
                                text = "John Doe (Brother)",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Text(
                                text = "+1 (555) 987-6543",
                                color = Color.Cyan,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                // Back button
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    GlassButton(
                        text = "Back to Home",
                        onClick = onNavigateBack,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}
