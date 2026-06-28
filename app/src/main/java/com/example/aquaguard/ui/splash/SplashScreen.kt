package com.example.aquaguard.ui.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aquaguard.ui.components.AnimatedBackground
import com.example.aquaguard.ui.components.GlassCard
import com.example.aquaguard.ui.theme.GradientCyan
import com.example.aquaguard.ui.theme.GradientTeal
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Fade-in animation controller
    val contentAlpha = remember { Animatable(0f) }

    // Start fade-in on launch, and navigate after exactly 3 seconds
    LaunchedEffect(Unit) {
        contentAlpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1200, easing = EaseInOutCubic)
        )
        delay(1800) // 1200ms fade + 1800ms delay = 3.0 seconds total splash screen duration
        onSplashFinished()
    }

    // Breathing scale transition for the logo
    val infiniteTransition = rememberInfiniteTransition(label = "SplashLogoBreath")
    val dropletScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "LogoScale"
    )

    // Wave shifting animation inside the logo
    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = Math.PI.toFloat() * 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "WaveOffset"
    )

    AnimatedBackground(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            // Glassmorphism Card Container
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .wrapContentHeight()
                    .alpha(contentAlpha.value)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Animated premium water droplet logo
                    Box(
                        modifier = Modifier
                            .size(150.dp)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = size.width
                            val h = size.height
                            val centerX = w / 2f
                            val centerY = h / 2f
                            
                            val baseWidth = w * 0.42f * dropletScale
                            val baseHeight = h * 0.55f * dropletScale

                            // 1. Draw outer glowing outline
                            val outlinePath = Path().apply {
                                moveTo(centerX, centerY - baseHeight / 2f)
                                cubicTo(
                                    centerX + baseWidth / 2f, centerY - baseHeight / 6f,
                                    centerX + baseWidth / 2f, centerY + baseHeight / 2f,
                                    centerX, centerY + baseHeight / 2f
                                )
                                cubicTo(
                                    centerX - baseWidth / 2f, centerY + baseHeight / 2f,
                                    centerX - baseWidth / 2f, centerY - baseHeight / 6f,
                                    centerX, centerY - baseHeight / 2f
                                )
                                close()
                            }

                            drawPath(
                                path = outlinePath,
                                brush = Brush.linearGradient(
                                    colors = listOf(GradientTeal, Color.Transparent, GradientCyan)
                                ),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.dp.toPx())
                            )

                            // 2. Draw animated wave filled inside droplet shape
                            val wavePath = Path().apply {
                                moveTo(centerX, centerY - baseHeight / 2f)
                                // Top half follows droplet boundary
                                cubicTo(
                                    centerX + baseWidth / 2f, centerY - baseHeight / 6f,
                                    centerX + baseWidth / 2f, centerY + baseHeight / 2f,
                                    centerX, centerY + baseHeight / 2f
                                )
                                
                                // Wave cut-through line bottom-to-top
                                val waveHeightRatio = 0.2f // Water fill level (starts low and fills up)
                                val waveAmplitude = 6.dp.toPx()
                                
                                // Draw sinusoidal sloshing wave across the droplet
                                val steps = 40
                                for (i in steps downTo 0) {
                                    val t = i.toFloat() / steps.toFloat()
                                    val x = centerX - baseWidth / 2f + baseWidth * t
                                    val yOffset = Math.sin((t * Math.PI * 2f) + waveOffset).toFloat() * waveAmplitude
                                    val y = centerY + baseHeight * (0.1f - waveHeightRatio) + yOffset
                                    lineTo(x, y)
                                }
                                close()
                            }

                            drawPath(
                                path = wavePath,
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        GradientTeal.copy(alpha = 0.85f),
                                        GradientCyan.copy(alpha = 0.4f)
                                    )
                                )
                            )

                            // 3. Highlight reflection dot
                            drawCircle(
                                color = Color.White.copy(alpha = 0.4f),
                                radius = baseWidth * 0.12f,
                                center = Offset(centerX - baseWidth * 0.18f, centerY - baseHeight * 0.1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // AquaGuard title
                    Text(
                        text = "AquaGuard",
                        color = Color.White,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.5.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Description text
                    Text(
                        text = "Secure Hydration & Health Assistant",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
