package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AppLanguage
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.StarCounterPill
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.ui.theme.AcademyYellow
import com.example.viewmodel.AcademyUiState

@Composable
fun ProgressScreen(uiState: AcademyUiState) {
  val lang = uiState.settings.language
  val unlockedIds = uiState.unlockedBadges.map { it.badgeId }.toSet()
  val avgQuiz =
    if (uiState.quizResults.isEmpty()) 0
    else uiState.quizResults.sumOf { it.percentage } / uiState.quizResults.size

  LazyColumn(
    modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = AppStrings.learningProgress(lang),
          style = MaterialTheme.typography.headlineLarge,
          fontWeight = FontWeight.ExtraBold,
        )
        StarCounterPill(stars = uiState.totalStars)
      }
    }

    // Overall Completion + Trophy Banner
    item {
      CandyCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color(0xFFFFF8E1),
        bevelColor = AcademyYellow.copy(alpha = 0.35f),
      ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
          Image(
            painter = painterResource(id = R.drawable.img_rewards_trophy),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.size(86.dp).clip(RoundedCornerShape(20.dp)),
          )
          Spacer(Modifier.width(14.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = AppStrings.t(lang, "ټول پرمختګ: ${uiState.overallProgressPercent}%", "Overall Progress: ${uiState.overallProgressPercent}%"),
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              color = Color(0xFF5D3A00),
            )
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
              progress = { uiState.overallProgressPercent / 100f },
              modifier = Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(50)),
              color = AcademyOrange,
              trackColor = AcademyOrange.copy(alpha = 0.2f),
            )
            Spacer(Modifier.height(6.dp))
            Text(
              text = if (lang == AppLanguage.PASHTO) "${uiState.settings.ageGroup.labelPs} (${uiState.settings.ageGroup.rangeLabelPs})" else "${uiState.settings.ageGroup.labelEn} (${uiState.settings.ageGroup.rangeLabelEn})",
              style = MaterialTheme.typography.bodyMedium,
              color = Color(0xFF795548),
            )
          }
        }
      }
    }

    // Metrics Grid
    item {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        MetricBox(
          modifier = Modifier.weight(1f),
          icon = Icons.Filled.MenuBook,
          color = AcademySkyBlue,
          value = uiState.completedLessons.size.toString(),
          label = AppStrings.t(lang, "درسونه", "Lessons"),
        )
        MetricBox(
          modifier = Modifier.weight(1f),
          icon = Icons.Filled.SportsEsports,
          color = AcademyPurple,
          value = uiState.gameProgress.sumOf { it.timesPlayed }.toString(),
          label = AppStrings.t(lang, "لوبې", "Games"),
        )
        MetricBox(
          modifier = Modifier.weight(1f),
          icon = Icons.Filled.EmojiEvents,
          color = AcademyGreen,
          value = "$avgQuiz%",
          label = AppStrings.t(lang, "ازموینې", "Quiz Avg"),
        )
      }
    }

    // Daily Activity Chart
    item {
      CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
        Text(
          text = AppStrings.t(lang, "ورځنی فعالیت (ستوري)", "Daily Activity (Stars Earned)"),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(12.dp))
        val bars = uiState.dailyActivity.take(7).reversed()
        if (bars.isEmpty()) {
          Text(
            text = AppStrings.t(lang, "نن خپل لومړی درس یا لوبه پیل کړئ ترڅو چارټ دلته ووینئ!", "Complete a lesson or game today to see your daily activity chart!"),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        } else {
          val maxStars = (bars.maxOfOrNull { it.starsEarned } ?: 5).coerceAtLeast(5)
          Canvas(modifier = Modifier.fillMaxWidth().height(110.dp)) {
            val barWidth = size.width / (bars.size * 2f)
            bars.forEachIndexed { idx, day ->
              val ratio = day.starsEarned.toFloat() / maxStars.toFloat()
              val barH = (size.height - 16f) * ratio.coerceAtLeast(0.08f)
              val x = (idx * 2 + 0.5f) * barWidth
              drawRoundRect(
                color = AcademySkyBlue,
                topLeft = Offset(x, size.height - barH),
                size = Size(barWidth, barH),
                cornerRadius = CornerRadius(12f, 12f),
              )
            }
          }
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            bars.forEach { day ->
              Text(
                text = day.dateKey.takeLast(5),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    }

    // Achievements & Badges
    item {
      Text(
        text = AppStrings.t(lang, "نښانونه او لاسته راوړنې", "Badges & Achievements"),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.ExtraBold,
      )
    }

    items(CurriculumWorldAndVocab.achievements) { badge ->
      val unlocked = badge.id in unlockedIds
      val accent = Color(badge.accentColor)
      CandyCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = if (unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
      ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
          Box(
            modifier = Modifier.size(56.dp).clip(CircleShape).background(if (unlocked) accent.copy(alpha = 0.16f) else Color.Gray.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center,
          ) {
            if (unlocked) {
              CartoonIllustration(key = badge.iconKey, size = 40.dp)
            } else {
              Icon(Icons.Filled.Lock, contentDescription = null, tint = Color.Gray)
            }
          }
          Spacer(Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (lang == AppLanguage.PASHTO) badge.titlePs else badge.titleEn,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Text(
              text = if (lang == AppLanguage.PASHTO) badge.descriptionPs else badge.descriptionEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          if (unlocked) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = AcademyYellow)
          }
        }
      }
    }

    // Recent Quiz History
    if (uiState.quizResults.isNotEmpty()) {
      item {
        Text(
          text = AppStrings.t(lang, "وروستۍ ازموینې", "Recent Quiz Scores"),
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.ExtraBold,
        )
      }
      items(uiState.quizResults.take(5)) { res ->
        Surface(
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(16.dp),
          color = MaterialTheme.colorScheme.surface,
          tonalElevation = 2.dp,
        ) {
          Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(res.category.uppercase(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${res.score}/${res.totalQuestions} (${res.percentage}%)", style = MaterialTheme.typography.titleMedium, color = AcademyGreen, fontWeight = FontWeight.ExtraBold)
          }
        }
      }
    }
  }
}

@Composable
private fun MetricBox(
  modifier: Modifier,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  color: Color,
  value: String,
  label: String,
) {
  CandyCard(modifier = modifier, containerColor = MaterialTheme.colorScheme.surface) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
      Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(28.dp))
      Spacer(Modifier.height(4.dp))
      Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = color)
      Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
  }
}
