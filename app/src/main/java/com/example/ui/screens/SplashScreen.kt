package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.AcademyBlue
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.ui.theme.AcademySunYellow
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
  val logoScale = remember { Animatable(0.6f) }
  val infinite = rememberInfiniteTransition(label = "splash_pulse")
  val floatScale by
    infinite.animateFloat(
      initialValue = 0.96f,
      targetValue = 1.04f,
      animationSpec = infiniteRepeatable(tween(1100, easing = FastOutSlowInEasing), RepeatMode.Reverse),
      label = "float_scale",
    )

  LaunchedEffect(Unit) {
    logoScale.animateTo(1f, animationSpec = tween(700, easing = FastOutSlowInEasing))
    delay(1600)
    onFinished()
  }

  Box(
    modifier =
      Modifier.fillMaxSize()
        .background(
          Brush.verticalGradient(
            listOf(AcademyBlue, AcademySkyBlue, AcademyPurple)
          )
        )
        .padding(24.dp),
    contentAlignment = Alignment.Center,
  ) {
    Column(
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.Center,
    ) {
      Surface(
        modifier = Modifier.size(160.dp).scale(logoScale.value * floatScale),
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 12.dp,
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_mascot_scholar),
          contentDescription = "Afghan Academy Mascot",
          contentScale = ContentScale.Crop,
          modifier = Modifier.fillMaxSize().clip(CircleShape),
        )
      }

      Spacer(Modifier.height(28.dp))

      Text(
        text = "AFGHAN ACADEMY",
        style = MaterialTheme.typography.displaySmall,
        color = Color.White,
        fontWeight = FontWeight.ExtraBold,
        textAlign = TextAlign.Center,
      )

      Spacer(Modifier.height(6.dp))

      Text(
        text = "افغان اکاډمي",
        style = MaterialTheme.typography.displayLarge,
        color = AcademySunYellow,
        fontWeight = FontWeight.ExtraBold,
        textAlign = TextAlign.Center,
      )

      Spacer(Modifier.height(16.dp))

      Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.18f),
      ) {
        Text(
          text = "Created by Zia Ahmad Afghan",
          style = MaterialTheme.typography.titleMedium,
          color = Color.White,
          modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        )
      }

      Spacer(Modifier.height(36.dp))

      LinearProgressIndicator(
        modifier = Modifier.size(width = 180.dp, height = 8.dp).clip(RoundedCornerShape(50)),
        color = AcademySunYellow,
        trackColor = Color.White.copy(alpha = 0.25f),
      )
    }
  }
}
