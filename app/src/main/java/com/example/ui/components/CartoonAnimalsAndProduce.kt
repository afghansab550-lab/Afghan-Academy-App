package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawCartoonAnimal(key: String) {
  val cx = size.width / 2f
  val cy = size.height / 2f
  val r = size.minDimension * 0.36f

  when (key) {
    "lion" -> {
      // Fluffy mane petals
      for (i in 0 until 12) {
        val angle = (i * 30.0) * Math.PI / 180.0
        val px = cx + (r * 0.85f * cos(angle)).toFloat()
        val py = cy + (r * 0.85f * sin(angle)).toFloat()
        drawCircle(Color(0xFFE65100), r * 0.35f, Offset(px, py))
      }
      drawCircle(Color(0xFFFFB74D), r * 0.78f, Offset(cx, cy))
      drawCuteFace(cx, cy, r * 0.78f, noseColor = Color(0xFF5D4037))
    }
    "elephant" -> {
      drawCircle(Color(0xFF90A4AE), r * 0.55f, Offset(cx - r * 0.75f, cy - r * 0.1f))
      drawCircle(Color(0xFFF48FB1), r * 0.32f, Offset(cx - r * 0.75f, cy - r * 0.1f))
      drawCircle(Color(0xFF90A4AE), r * 0.55f, Offset(cx + r * 0.75f, cy - r * 0.1f))
      drawCircle(Color(0xFFF48FB1), r * 0.32f, Offset(cx + r * 0.75f, cy - r * 0.1f))
      drawCircle(Color(0xFFB0BEC5), r * 0.78f, Offset(cx, cy))
      // Trunk
      drawRoundRect(
        Color(0xFFB0BEC5),
        Offset(cx - r * 0.16f, cy + r * 0.05f),
        Size(r * 0.32f, r * 0.92f),
        CornerRadius(r * 0.16f),
      )
      drawEyesOnly(cx, cy - r * 0.18f, r * 0.7f)
    }
    "cat" -> {
      drawEarTriangle(cx - r * 0.55f, cy - r * 0.65f, r * 0.45f, Color(0xFFFFA726))
      drawEarTriangle(cx + r * 0.55f, cy - r * 0.65f, r * 0.45f, Color(0xFFFFA726))
      drawCircle(Color(0xFFFFCC80), r * 0.78f, Offset(cx, cy + r * 0.08f))
      drawCuteFace(cx, cy + r * 0.08f, r * 0.78f, noseColor = Color(0xFFEC407A), whiskers = true)
    }
    "dog" -> {
      drawOval(Color(0xFF8D6E63), Offset(cx - r * 1.05f, cy - r * 0.3f), Size(r * 0.45f, r * 0.95f))
      drawOval(Color(0xFF8D6E63), Offset(cx + r * 0.60f, cy - r * 0.3f), Size(r * 0.45f, r * 0.95f))
      drawCircle(Color(0xFFD7CCC8), r * 0.78f, Offset(cx, cy))
      drawCircle(Color(0xFFA1887F), r * 0.32f, Offset(cx - r * 0.28f, cy - r * 0.15f))
      drawCuteFace(cx, cy, r * 0.78f, noseColor = Color(0xFF3E2723))
    }
    "cow" -> {
      drawCircle(Color(0xFF4E342E), r * 0.25f, Offset(cx - r * 0.75f, cy - r * 0.45f))
      drawCircle(Color(0xFF4E342E), r * 0.25f, Offset(cx + r * 0.75f, cy - r * 0.45f))
      drawCircle(Color(0xFFFAFAFA), r * 0.8f, Offset(cx, cy))
      drawCircle(Color(0xFF37474F), r * 0.34f, Offset(cx + r * 0.35f, cy - r * 0.25f))
      drawOval(Color(0xFFF8BBD0), Offset(cx - r * 0.5f, cy + r * 0.05f), Size(r, r * 0.58f))
      drawEyesOnly(cx, cy - r * 0.22f, r * 0.75f)
    }
    "horse" -> {
      drawOval(Color(0xFF8D6E63), Offset(cx - r * 0.55f, cy - r * 0.75f), Size(r * 1.1f, r * 1.5f))
      drawOval(Color(0xFFD7CCC8), Offset(cx - r * 0.4f, cy + r * 0.05f), Size(r * 0.8f, r * 0.68f))
      drawEarTriangle(cx - r * 0.38f, cy - r * 0.82f, r * 0.34f, Color(0xFF6D4C41))
      drawEarTriangle(cx + r * 0.38f, cy - r * 0.82f, r * 0.34f, Color(0xFF6D4C41))
      drawEyesOnly(cx, cy - r * 0.25f, r * 0.72f)
    }
    "sheep" -> {
      for (i in 0 until 8) {
        val a = (i * 45.0) * Math.PI / 180.0
        drawCircle(Color(0xFFF5F5F5), r * 0.42f, Offset(cx + (r * 0.62f * cos(a)).toFloat(), cy + (r * 0.62f * sin(a)).toFloat()))
      }
      drawCircle(Color(0xFFFFE0B2), r * 0.55f, Offset(cx, cy + r * 0.1f))
      drawCuteFace(cx, cy + r * 0.1f, r * 0.55f, noseColor = Color(0xFF8D6E63))
    }
    "goat" -> {
      drawLine(Color(0xFF8D6E63), Offset(cx - r * 0.35f, cy - r * 0.55f), Offset(cx - r * 0.55f, cy - r * 1.0f), strokeWidth = 10f, cap = StrokeCap.Round)
      drawLine(Color(0xFF8D6E63), Offset(cx + r * 0.35f, cy - r * 0.55f), Offset(cx + r * 0.55f, cy - r * 1.0f), strokeWidth = 10f, cap = StrokeCap.Round)
      drawCircle(Color(0xFFECEFF1), r * 0.72f, Offset(cx, cy))
      drawCuteFace(cx, cy, r * 0.72f, noseColor = Color(0xFF546E7A))
    }
    "camel" -> {
      drawOval(Color(0xFFD7A86E), Offset(cx - r * 0.9f, cy - r * 0.2f), Size(r * 1.4f, r * 0.9f))
      drawCircle(Color(0xFFD7A86E), r * 0.45f, Offset(cx - r * 0.15f, cy - r * 0.35f))
      drawRoundRect(Color(0xFFD7A86E), Offset(cx + r * 0.3f, cy - r * 0.8f), Size(r * 0.3f, r * 0.9f), CornerRadius(12f))
      drawCircle(Color(0xFFE6BE8A), r * 0.38f, Offset(cx + r * 0.52f, cy - r * 0.75f))
      drawCircle(Color(0xFF3E2723), r * 0.08f, Offset(cx + r * 0.6f, cy - r * 0.8f))
    }
    "rabbit" -> {
      drawOval(Color(0xFFFAFAFA), Offset(cx - r * 0.48f, cy - r * 1.15f), Size(r * 0.36f, r * 0.95f))
      drawOval(Color(0xFFF8BBD0), Offset(cx - r * 0.40f, cy - r * 1.05f), Size(r * 0.20f, r * 0.75f))
      drawOval(Color(0xFFFAFAFA), Offset(cx + r * 0.12f, cy - r * 1.15f), Size(r * 0.36f, r * 0.95f))
      drawOval(Color(0xFFF8BBD0), Offset(cx + r * 0.20f, cy - r * 1.05f), Size(r * 0.20f, r * 0.75f))
      drawCircle(Color(0xFFFAFAFA), r * 0.72f, Offset(cx, cy + r * 0.18f))
      drawCuteFace(cx, cy + r * 0.18f, r * 0.72f, noseColor = Color(0xFFEC407A), whiskers = true)
    }
    "monkey" -> {
      drawCircle(Color(0xFF8D6E63), r * 0.3f, Offset(cx - r * 0.82f, cy))
      drawCircle(Color(0xFFFFCCBC), r * 0.18f, Offset(cx - r * 0.82f, cy))
      drawCircle(Color(0xFF8D6E63), r * 0.3f, Offset(cx + r * 0.82f, cy))
      drawCircle(Color(0xFFFFCCBC), r * 0.18f, Offset(cx + r * 0.82f, cy))
      drawCircle(Color(0xFF6D4C41), r * 0.78f, Offset(cx, cy))
      drawOval(Color(0xFFFFE0B2), Offset(cx - r * 0.56f, cy - r * 0.38f), Size(r * 1.12f, r * 0.95f))
      drawCuteFace(cx, cy + r * 0.05f, r * 0.65f, noseColor = Color(0xFF5D4037))
    }
    "bird" -> {
      drawCircle(Color(0xFF29B6F6), r * 0.74f, Offset(cx, cy + r * 0.06f))
      drawOval(Color(0xFF0288D1), Offset(cx - r * 0.9f, cy - r * 0.1f), Size(r * 0.65f, r * 0.45f))
      val beak = Path().apply {
        moveTo(cx + r * 0.65f, cy - r * 0.05f)
        lineTo(cx + r * 1.05f, cy + r * 0.08f)
        lineTo(cx + r * 0.65f, cy + r * 0.22f)
        close()
      }
      drawPath(beak, Color(0xFFFFB300))
      drawCircle(Color.White, r * 0.16f, Offset(cx + r * 0.22f, cy - r * 0.18f))
      drawCircle(Color(0xFF1A237E), r * 0.08f, Offset(cx + r * 0.25f, cy - r * 0.18f))
    }
    "fish" -> {
      val tail = Path().apply {
        moveTo(cx - r * 0.55f, cy)
        lineTo(cx - r * 1.05f, cy - r * 0.45f)
        lineTo(cx - r * 1.05f, cy + r * 0.45f)
        close()
      }
      drawPath(tail, Color(0xFFFF7043))
      drawOval(Color(0xFFFFA726), Offset(cx - r * 0.68f, cy - r * 0.5f), Size(r * 1.48f, r))
      drawCircle(Color.White, r * 0.16f, Offset(cx + r * 0.35f, cy - r * 0.12f))
      drawCircle(Color(0xFF212121), r * 0.08f, Offset(cx + r * 0.38f, cy - r * 0.12f))
    }
    "tiger" -> {
      drawEarTriangle(cx - r * 0.55f, cy - r * 0.65f, r * 0.4f, Color(0xFFF57C00))
      drawEarTriangle(cx + r * 0.55f, cy - r * 0.65f, r * 0.4f, Color(0xFFF57C00))
      drawCircle(Color(0xFFFF9800), r * 0.78f, Offset(cx, cy))
      drawLine(Color(0xFF212121), Offset(cx - r * 0.65f, cy - r * 0.2f), Offset(cx - r * 0.38f, cy - r * 0.15f), strokeWidth = 8f, cap = StrokeCap.Round)
      drawLine(Color(0xFF212121), Offset(cx + r * 0.65f, cy - r * 0.2f), Offset(cx + r * 0.38f, cy - r * 0.15f), strokeWidth = 8f, cap = StrokeCap.Round)
      drawCuteFace(cx, cy + r * 0.05f, r * 0.74f, noseColor = Color(0xFF3E2723), whiskers = true)
    }
    "bear" -> {
      drawCircle(Color(0xFF6D4C41), r * 0.3f, Offset(cx - r * 0.6f, cy - r * 0.62f))
      drawCircle(Color(0xFF6D4C41), r * 0.3f, Offset(cx + r * 0.6f, cy - r * 0.62f))
      drawCircle(Color(0xFF8D6E63), r * 0.8f, Offset(cx, cy))
      drawCircle(Color(0xFFD7CCC8), r * 0.36f, Offset(cx, cy + r * 0.22f))
      drawCuteFace(cx, cy, r * 0.76f, noseColor = Color(0xFF3E2723))
    }
    else -> { // deer
      drawLine(Color(0xFF6D4C41), Offset(cx - r * 0.3f, cy - r * 0.55f), Offset(cx - r * 0.5f, cy - r * 1.05f), strokeWidth = 9f, cap = StrokeCap.Round)
      drawLine(Color(0xFF6D4C41), Offset(cx + r * 0.3f, cy - r * 0.55f), Offset(cx + r * 0.5f, cy - r * 1.05f), strokeWidth = 9f, cap = StrokeCap.Round)
      drawCircle(Color(0xFFD79A63), r * 0.72f, Offset(cx, cy + r * 0.1f))
      drawCuteFace(cx, cy + r * 0.1f, r * 0.7f, noseColor = Color(0xFF3E2723))
    }
  }
}

fun DrawScope.drawCartoonProduce(key: String) {
  val cx = size.width / 2f
  val cy = size.height / 2f
  val r = size.minDimension * 0.35f

  when (key) {
    "apple" -> {
      drawLine(Color(0xFF6D4C41), Offset(cx, cy - r * 0.6f), Offset(cx + r * 0.08f, cy - r * 1.05f), strokeWidth = 9f, cap = StrokeCap.Round)
      drawOval(Color(0xFF43A047), Offset(cx + r * 0.05f, cy - r * 1.05f), Size(r * 0.48f, r * 0.25f))
      drawCircle(Color(0xFFE53935), r * 0.76f, Offset(cx, cy + r * 0.08f))
      drawCircle(Color(0xFFFF8A80), r * 0.18f, Offset(cx - r * 0.26f, cy - r * 0.18f))
    }
    "banana" -> {
      drawArc(
        Color(0xFFFDD835),
        startAngle = 20f,
        sweepAngle = 140f,
        useCenter = false,
        topLeft = Offset(cx - r * 0.9f, cy - r * 0.6f),
        size = Size(r * 1.8f, r * 1.3f),
        style = Stroke(width = r * 0.42f, cap = StrokeCap.Round),
      )
    }
    "orange" -> {
      drawCircle(Color(0xFFFB8C00), r * 0.8f, Offset(cx, cy + r * 0.06f))
      drawOval(Color(0xFF43A047), Offset(cx, cy - r * 0.92f), Size(r * 0.45f, r * 0.25f))
      drawCircle(Color(0xFFFFCC80), r * 0.18f, Offset(cx - r * 0.28f, cy - r * 0.2f))
    }
    "mango" -> {
      drawOval(Color(0xFFFFB300), Offset(cx - r * 0.68f, cy - r * 0.55f), Size(r * 1.36f, r * 1.15f))
      drawOval(Color(0xFFE53935), Offset(cx - r * 0.5f, cy - r * 0.35f), Size(r * 0.5f, r * 0.4f))
      drawOval(Color(0xFF43A047), Offset(cx + r * 0.05f, cy - r * 0.75f), Size(r * 0.4f, r * 0.22f))
    }
    "grapes" -> {
      drawLine(Color(0xFF43A047), Offset(cx, cy - r * 0.65f), Offset(cx, cy - r * 1.0f), strokeWidth = 9f, cap = StrokeCap.Round)
      val pts = listOf(
        Offset(cx - r * 0.3f, cy - r * 0.3f),
        Offset(cx + r * 0.3f, cy - r * 0.3f),
        Offset(cx - r * 0.45f, cy + r * 0.1f),
        Offset(cx, cy + r * 0.1f),
        Offset(cx + r * 0.45f, cy + r * 0.1f),
        Offset(cx - r * 0.22f, cy + r * 0.48f),
        Offset(cx + r * 0.22f, cy + r * 0.48f),
        Offset(cx, cy + r * 0.82f),
      )
      pts.forEach { drawCircle(Color(0xFF8E24AA), r * 0.28f, it) }
    }
    "watermelon" -> {
      drawArc(Color(0xFF2E7D32), 0f, 180f, true, Offset(cx - r * 0.9f, cy - r * 0.5f), Size(r * 1.8f, r * 1.4f))
      drawArc(Color(0xFFE53935), 0f, 180f, true, Offset(cx - r * 0.75f, cy - r * 0.38f), Size(r * 1.5f, r * 1.15f))
      drawCircle(Color(0xFF212121), r * 0.06f, Offset(cx - r * 0.25f, cy + r * 0.25f))
      drawCircle(Color(0xFF212121), r * 0.06f, Offset(cx + r * 0.25f, cy + r * 0.25f))
      drawCircle(Color(0xFF212121), r * 0.06f, Offset(cx, cy + r * 0.42f))
    }
    "pomegranate" -> {
      val crown = Path().apply {
        moveTo(cx - r * 0.25f, cy - r * 0.65f)
        lineTo(cx - r * 0.15f, cy - r * 0.95f)
        lineTo(cx, cy - r * 0.75f)
        lineTo(cx + r * 0.15f, cy - r * 0.95f)
        lineTo(cx + r * 0.25f, cy - r * 0.65f)
        close()
      }
      drawPath(crown, Color(0xFFC2185B))
      drawCircle(Color(0xFFD81B60), r * 0.78f, Offset(cx, cy + r * 0.08f))
      drawCircle(Color(0xFFF48FB1), r * 0.18f, Offset(cx - r * 0.28f, cy - r * 0.15f))
    }
    "strawberry" -> {
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.45f, cy - r * 0.85f), Size(r * 0.9f, r * 0.3f))
      drawOval(Color(0xFFE53935), Offset(cx - r * 0.65f, cy - r * 0.62f), Size(r * 1.3f, r * 1.45f))
      drawCircle(Color(0xFFFFF59D), r * 0.05f, Offset(cx - r * 0.22f, cy - r * 0.1f))
      drawCircle(Color(0xFFFFF59D), r * 0.05f, Offset(cx + r * 0.22f, cy - r * 0.1f))
      drawCircle(Color(0xFFFFF59D), r * 0.05f, Offset(cx, cy + r * 0.25f))
    }
    "peach" -> {
      drawCircle(Color(0xFFFF8A65), r * 0.78f, Offset(cx, cy + r * 0.08f))
      drawOval(Color(0xFF43A047), Offset(cx, cy - r * 0.9f), Size(r * 0.42f, r * 0.24f))
    }
    "pear" -> {
      drawCircle(Color(0xFF9CCC65), r * 0.64f, Offset(cx, cy + r * 0.25f))
      drawCircle(Color(0xFF9CCC65), r * 0.46f, Offset(cx, cy - r * 0.3f))
      drawLine(Color(0xFF6D4C41), Offset(cx, cy - r * 0.72f), Offset(cx, cy - r * 1.0f), strokeWidth = 8f, cap = StrokeCap.Round)
    }
    "carrot" -> {
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.25f, cy - r * 1.05f), Size(r * 0.5f, r * 0.45f))
      val body = Path().apply {
        moveTo(cx - r * 0.42f, cy - r * 0.62f)
        lineTo(cx + r * 0.42f, cy - r * 0.62f)
        lineTo(cx, cy + r * 0.92f)
        close()
      }
      drawPath(body, Color(0xFFFB8C00))
    }
    "tomato" -> {
      drawCircle(Color(0xFFE53935), r * 0.78f, Offset(cx, cy + r * 0.08f))
      drawOval(Color(0xFF2E7D32), Offset(cx - r * 0.35f, cy - r * 0.78f), Size(r * 0.7f, r * 0.25f))
    }
    "cucumber" -> {
      drawRoundRect(Color(0xFF43A047), Offset(cx - r * 0.85f, cy - r * 0.32f), Size(r * 1.7f, r * 0.64f), CornerRadius(r * 0.32f))
      drawCircle(Color(0xFF2E7D32), r * 0.08f, Offset(cx - r * 0.3f, cy - r * 0.06f))
      drawCircle(Color(0xFF2E7D32), r * 0.08f, Offset(cx + r * 0.3f, cy + r * 0.08f))
    }
    "potato" -> {
      drawOval(Color(0xFFBCAAA4), Offset(cx - r * 0.82f, cy - r * 0.52f), Size(r * 1.64f, r * 1.04f))
      drawCircle(Color(0xFF8D6E63), r * 0.07f, Offset(cx - r * 0.28f, cy - r * 0.1f))
      drawCircle(Color(0xFF8D6E63), r * 0.07f, Offset(cx + r * 0.32f, cy + r * 0.12f))
    }
    "onion" -> {
      drawCircle(Color(0xFFBA68C8), r * 0.75f, Offset(cx, cy + r * 0.12f))
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.12f, cy - r * 0.95f), Size(r * 0.24f, r * 0.45f))
    }
    "spinach" -> {
      drawOval(Color(0xFF2E7D32), Offset(cx - r * 0.6f, cy - r * 0.65f), Size(r * 0.85f, r * 1.2f))
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.15f, cy - r * 0.55f), Size(r * 0.85f, r * 1.2f))
    }
    "pepper" -> {
      drawRoundRect(Color(0xFF43A047), Offset(cx - r * 0.58f, cy - r * 0.55f), Size(r * 1.16f, r * 1.22f), CornerRadius(r * 0.45f))
      drawLine(Color(0xFF1B5E20), Offset(cx, cy - r * 0.55f), Offset(cx, cy - r * 0.9f), strokeWidth = 10f, cap = StrokeCap.Round)
    }
    "eggplant" -> {
      drawOval(Color(0xFF6A1B9A), Offset(cx - r * 0.48f, cy - r * 0.65f), Size(r * 0.96f, r * 1.45f))
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.35f, cy - r * 0.82f), Size(r * 0.7f, r * 0.3f))
    }
    else -> { // fruit_bowl
      drawArc(Color(0xFF1E88E5), 0f, 180f, true, Offset(cx - r * 0.9f, cy - r * 0.1f), Size(r * 1.8f, r * 1.0f))
      drawCircle(Color(0xFFE53935), r * 0.32f, Offset(cx - r * 0.32f, cy - r * 0.2f))
      drawCircle(Color(0xFFFB8C00), r * 0.32f, Offset(cx + r * 0.28f, cy - r * 0.2f))
      drawCircle(Color(0xFF8E24AA), r * 0.28f, Offset(cx, cy - r * 0.42f))
    }
  }
}

private fun DrawScope.drawEarTriangle(x: Float, y: Float, sizePx: Float, color: Color) {
  val path = Path().apply {
    moveTo(x, y - sizePx * 0.6f)
    lineTo(x - sizePx * 0.55f, y + sizePx * 0.5f)
    lineTo(x + sizePx * 0.55f, y + sizePx * 0.5f)
    close()
  }
  drawPath(path, color)
}

private fun DrawScope.drawEyesOnly(cx: Float, cy: Float, radius: Float) {
  drawCircle(Color.White, radius * 0.16f, Offset(cx - radius * 0.35f, cy))
  drawCircle(Color.White, radius * 0.16f, Offset(cx + radius * 0.35f, cy))
  drawCircle(Color(0xFF1E293B), radius * 0.08f, Offset(cx - radius * 0.35f, cy))
  drawCircle(Color(0xFF1E293B), radius * 0.08f, Offset(cx + radius * 0.35f, cy))
}

private fun DrawScope.drawCuteFace(
  cx: Float,
  cy: Float,
  radius: Float,
  noseColor: Color,
  whiskers: Boolean = false,
) {
  drawEyesOnly(cx, cy - radius * 0.16f, radius)
  drawCircle(noseColor, radius * 0.13f, Offset(cx, cy + radius * 0.1f))
  drawArc(
    Color(0xFF3E2723),
    startAngle = 20f,
    sweepAngle = 140f,
    useCenter = false,
    topLeft = Offset(cx - radius * 0.25f, cy + radius * 0.12f),
    size = Size(radius * 0.5f, radius * 0.35f),
    style = Stroke(width = 5f, cap = StrokeCap.Round),
  )
  if (whiskers) {
    drawLine(Color(0xFF5D4037), Offset(cx - radius * 0.45f, cy + radius * 0.08f), Offset(cx - radius * 0.9f, cy + radius * 0.02f), strokeWidth = 4f)
    drawLine(Color(0xFF5D4037), Offset(cx + radius * 0.45f, cy + radius * 0.08f), Offset(cx + radius * 0.9f, cy + radius * 0.02f), strokeWidth = 4f)
  }
}

@Composable
fun CartoonIllustration(
  key: String,
  modifier: Modifier = Modifier,
  size: Dp = 96.dp,
) {
  Canvas(modifier = modifier.size(size)) {
    when (key) {
      "lion", "elephant", "cat", "dog", "cow", "horse", "sheep", "goat", "camel",
      "rabbit", "monkey", "bird", "fish", "tiger", "bear", "deer" -> drawCartoonAnimal(key)
      "apple", "banana", "orange", "mango", "grapes", "watermelon", "pomegranate",
      "strawberry", "peach", "pear", "carrot", "tomato", "cucumber", "potato",
      "onion", "spinach", "pepper", "eggplant", "fruit_bowl" -> drawCartoonProduce(key)
      else -> drawWorldObject(key)
    }
  }
}
