package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AgeGroup
import com.example.model.AppLanguage
import com.example.model.QuizCategoryId
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.StarCounterPill
import com.example.viewmodel.AcademyUiState

private data class QuizCategoryUi(
  val categoryId: QuizCategoryId,
  val titlePs: String,
  val titleEn: String,
  val subPs: String,
  val subEn: String,
  val color: Color,
  val illustrationKey: String,
)

@Composable
fun QuizHubScreen(
  uiState: AcademyUiState,
  onSelectDifficulty: (AgeGroup) -> Unit,
  onStartQuiz: (QuizCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  var selectedDifficulty by remember(uiState.settings.ageGroup) { mutableStateOf(uiState.settings.ageGroup) }

  val categories =
    listOf(
      QuizCategoryUi(QuizCategoryId.PASHTO, "پښتو ازموینه", "Pashto Quiz", "توري، کلمې او مثالونه", "Pashto letters & words", Color(0xFF1E88E5), "pomegranate"),
      QuizCategoryUi(QuizCategoryId.ENGLISH, "انګلیسي ازموینه", "English Quiz", "توري A–Z او کلمې", "Letters A–Z & everyday words", Color(0xFF43A047), "apple"),
      QuizCategoryUi(QuizCategoryId.MATH, "د ریاضي ازموینه", "Mathematics Quiz", "شمېرې، +، -، ×، ÷", "Numbers & visual math", Color(0xFFFB8C00), "abacus"),
      QuizCategoryUi(QuizCategoryId.ANIMALS, "د حیواناتو ازموینه", "Animals Quiz", "حیوانات او ځانګړتیاوې", "Identify friendly animals", Color(0xFF8E24AA), "lion"),
      QuizCategoryUi(QuizCategoryId.COLORS, "د رنګونو ازموینه", "Colors Quiz", "رنګونه وپېژنئ", "Identify colorful objects", Color(0xFFE53935), "flower"),
      QuizCategoryUi(QuizCategoryId.GENERAL, "عمومي معلومات", "General Knowledge", "روغتیا، طبیعت او نړۍ", "Nature, health & Afghan culture", Color(0xFF00897B), "mountain"),
    )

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
          text = AppStrings.quizTitle(lang),
          style = MaterialTheme.typography.headlineLarge,
          fontWeight = FontWeight.ExtraBold,
        )
        StarCounterPill(stars = uiState.totalStars)
      }
    }

    item {
      Text(
        text = AppStrings.t(lang, "د پوښتنو کچه وټاکئ:", "Select Difficulty Level:"),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
      Spacer(Modifier.height(6.dp))
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(AgeGroup.entries) { group ->
          FilterChip(
            selected = selectedDifficulty == group,
            onClick = {
              selectedDifficulty = group
              onSelectDifficulty(group)
            },
            label = {
              Text(
                text = if (lang == AppLanguage.PASHTO) group.rangeLabelPs else group.rangeLabelEn,
                fontWeight = FontWeight.Bold,
              )
            },
          )
        }
      }
    }

    items(categories) { cat ->
      val latest = uiState.quizResults.firstOrNull { it.category == cat.categoryId.id }
      CandyCard(
        modifier = Modifier.fillMaxWidth().testTag("quiz_cat_${cat.categoryId.id}"),
        containerColor = MaterialTheme.colorScheme.surface,
        bevelColor = cat.color.copy(alpha = 0.24f),
        onClick = { onStartQuiz(cat.categoryId) },
      ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier.size(62.dp).clip(CircleShape).background(cat.color.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center,
          ) {
            CartoonIllustration(key = cat.illustrationKey, size = 46.dp)
          }
          Spacer(Modifier.width(14.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (lang == AppLanguage.PASHTO) cat.titlePs else cat.titleEn,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
            )
            Text(
              text = if (lang == AppLanguage.PASHTO) cat.subPs else cat.subEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (latest != null) {
              Spacer(Modifier.height(4.dp))
              Surface(shape = RoundedCornerShape(50), color = cat.color.copy(alpha = 0.14f)) {
                Text(
                  text = AppStrings.t(lang, "وروستۍ نمرې: ${latest.percentage}%", "Last Score: ${latest.percentage}%"),
                  style = MaterialTheme.typography.labelSmall,
                  color = cat.color,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                )
              }
            }
          }
          Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = cat.color)
        }
      }
    }
  }
}
