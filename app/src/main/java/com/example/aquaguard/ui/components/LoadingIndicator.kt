package com.example.aquaguard.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.aquaguard.ui.theme.GradientCyan
import com.example.aquaguard.ui.theme.GradientTeal

@Composable
fun LoadingIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 80.dp
) {
    val infiniteTransition = rememberInfiniteTransition(label = "DropletLoading")

    // Rotation angle
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Rotation"
    )

    // Breathing scale for the drop
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Scale"
    )

    // Wave morphing parameter
    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 3.14159f * 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "WaveOffset"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val width = this.size.width
            val height = this.size.height
            val centerX = width / 2f
            val centerY = height / 2f

            // 1. Draw swirling glass ring
            drawCircle(
                brush = Brush.sweepGradient(
                    colors = listOf(
                        GradientTeal.copy(alpha = 0.05f),
                        GradientCyan.copy(alpha = 0.4f),
                        GradientTeal.copy(alpha = 0.8f),
                        GradientTeal.copy(alpha = 0.05f)
                    )
                ),
                radius = (width / 2f) * 0.9f,
                style = Stroke(width = 4.dp.toPx())
            )

            // 2. Draw outer rotating accent orb
            val orbitRadius = (width / 2f) * 0.9f
            val angleRad = Math.toRadians(rotation.toDouble())
            val orbX = centerX + (orbitRadius * Math.cos(angleRad)).toFloat()
            val orbY = centerY + (orbitRadius * Math.sin(angleRad)).toFloat()

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(GradientTeal, GradientCyan.copy(alpha = 0.1f))
                ),
                radius = 6.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(orbX, orbY)
            )

            // 3. Draw Water Droplet in Center
            val dropletScaleWidth = width * 0.35f * scale
            val dropletScaleHeight = height * 0.45f * scale

            val path = Path().apply {
                // Top point of droplet
                moveTo(centerX, centerY - dropletScaleHeight / 2f)
                
                // Right side bezier curves
                cubicTo(
                    centerX + dropletScaleWidth / 2f, centerY - dropletScaleHeight / 6f,
                    centerX + dropletScaleWidth / 2f, centerY + dropletScaleHeight / 2f,
                    centerX, centerY + dropletScaleHeight / 2f
                )
                
                // Left side bezier curves
                cubicTo(
                    centerX - dropletScaleWidth / 2f, centerY + dropletScaleHeight / 2f,
                    centerX - dropletScaleWidth / 2f, centerY - dropletScaleHeight / 6f,
                    centerX, centerY - dropletScaleHeight / 2f
                )
                close()
            }

            drawPath(
                path = path,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        GradientTeal.copy(alpha = 0.85f),
                        GradientCyan.copy(alpha = 0.5f)
                    ),
                    startY = centerY - dropletScaleHeight / 2f,
                    endY = centerY + dropletScaleHeight / 2f
                )
            )

            // Minor highlights inside droplet
            drawCircle(
                color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.3f),
                radius = dropletScaleWidth * 0.12f,
                center = androidx.compose.ui.geometry.Offset(
                    centerX - dropletScaleWidth * 0.15f,
                    centerY - dropletScaleHeight * 0.1f
                )
            )
        }
    }
}
