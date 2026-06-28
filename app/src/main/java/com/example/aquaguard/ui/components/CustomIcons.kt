package com.example.aquaguard.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

object CustomIcons {

    @Composable
    fun Home(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(w * 0.15f, h * 0.85f)
                lineTo(w * 0.15f, h * 0.45f)
                lineTo(w * 0.5f, h * 0.15f)
                lineTo(w * 0.85f, h * 0.45f)
                lineTo(w * 0.85f, h * 0.85f)
                close()

                moveTo(w * 0.4f, h * 0.85f)
                lineTo(w * 0.4f, h * 0.58f)
                lineTo(w * 0.6f, h * 0.58f)
                lineTo(w * 0.6f, h * 0.85f)
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    fun Water(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(w * 0.5f, h * 0.15f)
                cubicTo(
                    w * 0.8f, h * 0.45f,
                    w * 0.85f, h * 0.65f,
                    w * 0.5f, h * 0.9f
                )
                cubicTo(
                    w * 0.15f, h * 0.65f,
                    w * 0.2f, h * 0.45f,
                    w * 0.5f, h * 0.15f
                )
                close()
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    fun Symptom(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                // Heart rate / pulse line
                moveTo(w * 0.1f, h * 0.5f)
                lineTo(w * 0.3f, h * 0.5f)
                lineTo(w * 0.4f, h * 0.2f)
                lineTo(w * 0.55f, h * 0.8f)
                lineTo(w * 0.7f, h * 0.35f)
                lineTo(w * 0.8f, h * 0.5f)
                lineTo(w * 0.9f, h * 0.5f)
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    fun Chat(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(w * 0.15f, h * 0.2f)
                lineTo(w * 0.85f, h * 0.2f)
                lineTo(w * 0.85f, h * 0.7f)
                lineTo(w * 0.45f, h * 0.7f)
                lineTo(w * 0.2f, h * 0.9f)
                lineTo(w * 0.2f, h * 0.7f)
                lineTo(w * 0.15f, h * 0.7f)
                close()
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    fun Emergency(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(w * 0.5f, h * 0.15f)
                lineTo(w * 0.88f, h * 0.85f)
                lineTo(w * 0.12f, h * 0.85f)
                close()
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            // Exclamation point dot inside warning triangle
            drawCircle(
                color = tint,
                radius = 1.dp.toPx(),
                center = Offset(w * 0.5f, h * 0.75f)
            )
            // Line inside warning triangle
            val linePath = Path().apply {
                moveTo(w * 0.5f, h * 0.42f)
                lineTo(w * 0.5f, h * 0.62f)
            }
            drawPath(
                path = linePath,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }

    @Composable
    fun Profile(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            
            // Draw head circle
            drawCircle(
                color = tint,
                radius = w * 0.18f,
                center = Offset(w * 0.5f, h * 0.35f),
                style = Stroke(width = 2.dp.toPx())
            )
            
            // Draw shoulder curve
            val path = Path().apply {
                moveTo(w * 0.15f, h * 0.85f)
                cubicTo(
                    w * 0.2f, h * 0.65f,
                    w * 0.8f, h * 0.65f,
                    w * 0.85f, h * 0.85f
                )
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }

    @Composable
    fun Email(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            val path = Path().apply {
                moveTo(w * 0.1f, h * 0.25f)
                lineTo(w * 0.9f, h * 0.25f)
                lineTo(w * 0.9f, h * 0.75f)
                lineTo(w * 0.1f, h * 0.75f)
                close()

                moveTo(w * 0.1f, h * 0.25f)
                lineTo(w * 0.5f, h * 0.52f)
                lineTo(w * 0.9f, h * 0.25f)
            }
            drawPath(
                path = path,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }

    @Composable
    fun Lock(modifier: Modifier = Modifier, tint: Color) {
        Canvas(modifier = modifier.size(24.dp)) {
            val w = size.width
            val h = size.height
            
            val baseRectPath = Path().apply {
                moveTo(w * 0.2f, h * 0.45f)
                lineTo(w * 0.8f, h * 0.45f)
                lineTo(w * 0.8f, h * 0.85f)
                lineTo(w * 0.2f, h * 0.85f)
                close()
            }
            drawPath(
                path = baseRectPath,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            val shacklePath = Path().apply {
                moveTo(w * 0.35f, h * 0.45f)
                lineTo(w * 0.35f, h * 0.3f)
                cubicTo(
                    w * 0.35f, h * 0.18f,
                    w * 0.65f, h * 0.18f,
                    w * 0.65f, h * 0.3f
                )
                lineTo(w * 0.65f, h * 0.45f)
            }
            drawPath(
                path = shacklePath,
                color = tint,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )
        }
    }
}
