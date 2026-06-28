package com.example.aquaguard.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.aquaguard.ui.theme.DeepBlueBackground
import com.example.aquaguard.ui.theme.GradientTeal
import com.example.aquaguard.ui.theme.GradientCyan
import com.example.aquaguard.ui.theme.NeonBlue
import com.example.aquaguard.ui.theme.GradientPurple

@Composable
fun AnimatedBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "BackgroundGlow")

    // Animating offsets for orb 1 (Cyan/Teal)
    val orb1XOffset by infiniteTransition.animateFloat(
        initialValue = 0.1f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(15000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Orb1X"
    )
    val orb1YOffset by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(18000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Orb1Y"
    )

    // Animating offsets for orb 2 (Blue/Purple)
    val orb2XOffset by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 0.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Orb2X"
    )
    val orb2YOffset by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 0.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(14000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Orb2Y"
    )

    // Animating scale/radius of orbs
    val orbScale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(10000, easing = EaseInOutQuad),
            repeatMode = RepeatMode.Reverse
        ),
        label = "OrbScale"
    )

    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw solid dark background base
            drawRect(color = DeepBlueBackground)

            // 2. Draw Orb 1: Cyan/Teal glow
            val center1 = Offset(width * orb1XOffset, height * orb1YOffset)
            val radius1 = (width * 0.45f) * orbScale
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        GradientTeal.copy(alpha = 0.22f),
                        GradientCyan.copy(alpha = 0.10f),
                        Color.Transparent
                    ),
                    center = center1,
                    radius = radius1
                ),
                center = center1,
                radius = radius1
            )

            // 3. Draw Orb 2: Deep Blue/Purple glow
            val center2 = Offset(width * orb2XOffset, height * orb2YOffset)
            val radius2 = (width * 0.55f) * orbScale
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        NeonBlue.copy(alpha = 0.18f),
                        GradientPurple.copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = center2,
                    radius = radius2
                ),
                center = center2,
                radius = radius2
            )

            // 4. Ambient light source from the top-left
            val topLeftCenter = Offset(0f, 0f)
            val topLeftRadius = width * 0.6f
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        GradientTeal.copy(alpha = 0.15f),
                        Color.Transparent
                    ),
                    center = topLeftCenter,
                    radius = topLeftRadius
                ),
                center = topLeftCenter,
                radius = topLeftRadius
            )
        }
        content()
    }
}
