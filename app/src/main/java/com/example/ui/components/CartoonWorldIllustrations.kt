package com.example.ui.components

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawWorldObject(key: String) {
  val cx = size.width / 2f
  val cy = size.height / 2f
  val r = size.minDimension * 0.36f

  when (key) {
    "butterfly" -> {
      drawCircle(Color(0xFFAB47BC), r * 0.46f, Offset(cx - r * 0.48f, cy - r * 0.25f))
      drawCircle(Color(0xFFEC407A), r * 0.36f, Offset(cx - r * 0.42f, cy + r * 0.32f))
      drawCircle(Color(0xFFAB47BC), r * 0.46f, Offset(cx + r * 0.48f, cy - r * 0.25f))
      drawCircle(Color(0xFFEC407A), r * 0.36f, Offset(cx + r * 0.42f, cy + r * 0.32f))
      drawRoundRect(Color(0xFF4A148C), Offset(cx - r * 0.1f, cy - r * 0.55f), Size(r * 0.2f, r * 1.15f), CornerRadius(r * 0.1f))
    }
    "ball" -> {
      drawCircle(Color(0xFF2196F3), r * 0.8f, Offset(cx, cy))
      drawArc(Color(0xFFFDD835), -40f, 180f, false, Offset(cx - r * 0.7f, cy - r * 0.7f), Size(r * 1.4f, r * 1.4f), style = Stroke(12f))
      drawCircle(Color.White, r * 0.22f, Offset(cx - r * 0.25f, cy - r * 0.28f))
    }
    "book" -> {
      drawRoundRect(Color(0xFF1E88E5), Offset(cx - r * 0.85f, cy - r * 0.6f), Size(r * 0.82f, r * 1.25f), CornerRadius(14f))
      drawRoundRect(Color(0xFF42A5F5), Offset(cx + r * 0.03f, cy - r * 0.6f), Size(r * 0.82f, r * 1.25f), CornerRadius(14f))
      drawRoundRect(Color.White, Offset(cx - r * 0.72f, cy - r * 0.45f), Size(r * 0.62f, r * 0.95f), CornerRadius(8f))
      drawRoundRect(Color.White, Offset(cx + r * 0.1f, cy - r * 0.45f), Size(r * 0.62f, r * 0.95f), CornerRadius(8f))
    }
    "sun" -> {
      for (i in 0 until 8) {
        val a = (i * 45.0) * Math.PI / 180.0
        drawLine(
          Color(0xFFFFB300),
          Offset(cx + (r * 0.72f * cos(a)).toFloat(), cy + (r * 0.72f * sin(a)).toFloat()),
          Offset(cx + (r * 1.05f * cos(a)).toFloat(), cy + (r * 1.05f * sin(a)).toFloat()),
          strokeWidth = 10f,
          cap = StrokeCap.Round,
        )
      }
      drawCircle(Color(0xFFFDD835), r * 0.62f, Offset(cx, cy))
    }
    "moon" -> {
      drawCircle(Color(0xFFFFD54F), r * 0.76f, Offset(cx, cy))
      drawCircle(Color(0xFF1A237E), r * 0.62f, Offset(cx + r * 0.34f, cy - r * 0.18f))
      drawCircle(Color.White, r * 0.1f, Offset(cx + r * 0.62f, cy - r * 0.55f))
    }
    "star" -> {
      val path = Path()
      for (i in 0 until 10) {
        val angle = (-90.0 + i * 36.0) * Math.PI / 180.0
        val rad = if (i % 2 == 0) r * 0.92f else r * 0.42f
        val px = cx + (rad * cos(angle)).toFloat()
        val py = cy + (rad * sin(angle)).toFloat()
        if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
      }
      path.close()
      drawPath(path, Color(0xFFFFB300))
    }
    "flower" -> {
      val colors = listOf(Color(0xFFEC407A), Color(0xFFAB47BC), Color(0xFFFF7043), Color(0xFF42A5F5), Color(0xFFEC407A))
      for (i in 0 until 5) {
        val a = (i * 72.0 - 90.0) * Math.PI / 180.0
        drawCircle(colors[i], r * 0.38f, Offset(cx + (r * 0.48f * cos(a)).toFloat(), cy + (r * 0.48f * sin(a)).toFloat()))
      }
      drawCircle(Color(0xFFFDD835), r * 0.32f, Offset(cx, cy))
    }
    "tree" -> {
      drawRoundRect(Color(0xFF795548), Offset(cx - r * 0.16f, cy + r * 0.15f), Size(r * 0.32f, r * 0.85f), CornerRadius(8f))
      drawCircle(Color(0xFF2E7D32), r * 0.64f, Offset(cx, cy - r * 0.25f))
      drawCircle(Color(0xFF43A047), r * 0.48f, Offset(cx - r * 0.36f, cy + r * 0.05f))
      drawCircle(Color(0xFF43A047), r * 0.48f, Offset(cx + r * 0.36f, cy + r * 0.05f))
    }
    "mountain" -> {
      val m1 = Path().apply {
        moveTo(cx - r * 1.0f, cy + r * 0.75f)
        lineTo(cx - r * 0.15f, cy - r * 0.78f)
        lineTo(cx + r * 0.65f, cy + r * 0.75f)
        close()
      }
      drawPath(m1, Color(0xFF5C6BC0))
      val snowCap = Path().apply {
        moveTo(cx - r * 0.41f, cy - r * 0.3f)
        lineTo(cx - r * 0.15f, cy - r * 0.78f)
        lineTo(cx + r * 0.1f, cy - r * 0.3f)
        close()
      }
      drawPath(snowCap, Color.White)
      val m2 = Path().apply {
        moveTo(cx - r * 0.1f, cy + r * 0.75f)
        lineTo(cx + r * 0.55f, cy - r * 0.45f)
        lineTo(cx + r * 1.05f, cy + r * 0.75f)
        close()
      }
      drawPath(m2, Color(0xFF3949AB))
    }
    "school", "home" -> {
      val roofColor = if (key == "school") Color(0xFFE53935) else Color(0xFFFB8C00)
      val roof = Path().apply {
        moveTo(cx, cy - r * 0.92f)
        lineTo(cx - r * 0.95f, cy - r * 0.15f)
        lineTo(cx + r * 0.95f, cy - r * 0.15f)
        close()
      }
      drawPath(roof, roofColor)
      drawRoundRect(Color(0xFFFFF8E1), Offset(cx - r * 0.75f, cy - r * 0.15f), Size(r * 1.5f, r * 0.95f), CornerRadius(12f))
      drawRoundRect(Color(0xFF6D4C41), Offset(cx - r * 0.2f, cy + r * 0.22f), Size(r * 0.4f, r * 0.58f), CornerRadius(8f))
      drawCircle(Color(0xFF42A5F5), r * 0.16f, Offset(cx, cy - r * 0.42f))
    }
    "car" -> {
      drawRoundRect(Color(0xFF1E88E5), Offset(cx - r * 0.85f, cy - r * 0.1f), Size(r * 1.7f, r * 0.65f), CornerRadius(24f))
      drawRoundRect(Color(0xFF64B5F6), Offset(cx - r * 0.52f, cy - r * 0.52f), Size(r * 1.04f, r * 0.52f), CornerRadius(20f))
      drawCircle(Color(0xFF263238), r * 0.25f, Offset(cx - r * 0.48f, cy + r * 0.55f))
      drawCircle(Color(0xFF263238), r * 0.25f, Offset(cx + r * 0.48f, cy + r * 0.55f))
      drawCircle(Color(0xFFCFD8DC), r * 0.1f, Offset(cx - r * 0.48f, cy + r * 0.55f))
      drawCircle(Color(0xFFCFD8DC), r * 0.1f, Offset(cx + r * 0.48f, cy + r * 0.55f))
    }
    "cloud", "rain", "snow" -> {
      drawCircle(Color(0xFF90CAF9), r * 0.46f, Offset(cx - r * 0.38f, cy - r * 0.08f))
      drawCircle(Color(0xFFBBDEFB), r * 0.54f, Offset(cx, cy - r * 0.26f))
      drawCircle(Color(0xFF90CAF9), r * 0.44f, Offset(cx + r * 0.42f, cy - r * 0.06f))
      drawRoundRect(Color(0xFFBBDEFB), Offset(cx - r * 0.6f, cy - r * 0.1f), Size(r * 1.2f, r * 0.46f), CornerRadius(20f))
      if (key == "rain") {
        drawLine(Color(0xFF1E88E5), Offset(cx - r * 0.3f, cy + r * 0.48f), Offset(cx - r * 0.4f, cy + r * 0.85f), strokeWidth = 8f, cap = StrokeCap.Round)
        drawLine(Color(0xFF1E88E5), Offset(cx + r * 0.1f, cy + r * 0.48f), Offset(cx, cy + r * 0.85f), strokeWidth = 8f, cap = StrokeCap.Round)
        drawLine(Color(0xFF1E88E5), Offset(cx + r * 0.45f, cy + r * 0.48f), Offset(cx + r * 0.35f, cy + r * 0.85f), strokeWidth = 8f, cap = StrokeCap.Round)
      } else if (key == "snow") {
        drawCircle(Color.White, r * 0.12f, Offset(cx - r * 0.35f, cy + r * 0.65f))
        drawCircle(Color.White, r * 0.12f, Offset(cx + r * 0.05f, cy + r * 0.78f))
        drawCircle(Color.White, r * 0.12f, Offset(cx + r * 0.42f, cy + r * 0.62f))
      }
    }
    "heart" -> {
      drawCircle(Color(0xFFE91E63), r * 0.44f, Offset(cx - r * 0.34f, cy - r * 0.2f))
      drawCircle(Color(0xFFE91E63), r * 0.44f, Offset(cx + r * 0.34f, cy - r * 0.2f))
      val tri = Path().apply {
        moveTo(cx - r * 0.74f, cy - r * 0.02f)
        lineTo(cx + r * 0.74f, cy - r * 0.02f)
        lineTo(cx, cy + r * 0.85f)
        close()
      }
      drawPath(tri, Color(0xFFE91E63))
    }
    "lamp" -> {
      drawCircle(Color(0xFFFFEB3B), r * 0.58f, Offset(cx, cy - r * 0.18f))
      drawRoundRect(Color(0xFF78909C), Offset(cx - r * 0.24f, cy + r * 0.34f), Size(r * 0.48f, r * 0.45f), CornerRadius(10f))
    }
    "pen" -> {
      drawRoundRect(Color(0xFFFFB300), Offset(cx - r * 0.18f, cy - r * 0.78f), Size(r * 0.36f, r * 1.25f), CornerRadius(12f))
      val tip = Path().apply {
        moveTo(cx - r * 0.18f, cy + r * 0.47f)
        lineTo(cx + r * 0.18f, cy + r * 0.47f)
        lineTo(cx, cy + r * 0.9f)
        close()
      }
      drawPath(tip, Color(0xFF37474F))
    }
    "cup", "milk" -> {
      val fill = if (key == "milk") Color(0xFFE3F2FD) else Color(0xFF26A69A)
      drawRoundRect(fill, Offset(cx - r * 0.55f, cy - r * 0.52f), Size(r * 1.1f, r * 1.22f), CornerRadius(18f))
      drawCircle(fill, r * 0.28f, Offset(cx + r * 0.62f, cy + r * 0.05f), style = Stroke(width = 10f))
    }
    "leaf" -> {
      drawOval(Color(0xFF43A047), Offset(cx - r * 0.65f, cy - r * 0.5f), Size(r * 1.3f, r * 0.9f))
      drawLine(Color(0xFFA5D6A7), Offset(cx - r * 0.5f, cy - r * 0.05f), Offset(cx + r * 0.6f, cy - r * 0.05f), strokeWidth = 6f)
    }
    "abacus" -> {
      drawRoundRect(Color(0xFF8D6E63), Offset(cx - r * 0.85f, cy - r * 0.68f), Size(r * 1.7f, r * 1.36f), CornerRadius(14f), style = Stroke(12f))
      drawLine(Color(0xFF5D4037), Offset(cx - r * 0.8f, cy - r * 0.22f), Offset(cx + r * 0.8f, cy - r * 0.22f), strokeWidth = 6f)
      drawLine(Color(0xFF5D4037), Offset(cx - r * 0.8f, cy + r * 0.24f), Offset(cx + r * 0.8f, cy + r * 0.24f), strokeWidth = 6f)
      drawCircle(Color(0xFFE53935), r * 0.18f, Offset(cx - r * 0.35f, cy - r * 0.22f))
      drawCircle(Color(0xFF1E88E5), r * 0.18f, Offset(cx + r * 0.1f, cy - r * 0.22f))
      drawCircle(Color(0xFF43A047), r * 0.18f, Offset(cx - r * 0.2f, cy + r * 0.24f))
      drawCircle(Color(0xFFFFB300), r * 0.18f, Offset(cx + r * 0.35f, cy + r * 0.24f))
    }
    else -> { // smile / family / basket / key / drum / glasses / shirt / door / table / cake / soap / umbrella
      drawCircle(Color(0xFFFFD54F), r * 0.78f, Offset(cx, cy))
      drawCircle(Color(0xFF3E2723), r * 0.11f, Offset(cx - r * 0.28f, cy - r * 0.16f))
      drawCircle(Color(0xFF3E2723), r * 0.11f, Offset(cx + r * 0.28f, cy - r * 0.16f))
      drawArc(Color(0xFF3E2723), 20f, 140f, false, Offset(cx - r * 0.35f, cy - r * 0.08f), Size(r * 0.7f, r * 0.55f), style = Stroke(8f, cap = StrokeCap.Round))
    }
  }
}
