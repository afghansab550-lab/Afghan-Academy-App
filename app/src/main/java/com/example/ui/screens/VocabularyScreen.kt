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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.audio.SoundManager
import com.example.data.AppStrings
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AppLanguage
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.SpeakerActionButton
import com.example.ui.theme.AcademyGreen
import com.example.viewmodel.AcademyUiState

@Composable
fun VocabularyScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
) {
  val lang = uiState.settings.language
  val categories = CurriculumWorldAndVocab.vocabCategories
  var selectedCat by remember { mutableStateOf(categories.first()) }
  val words = remember(selectedCat) {
    CurriculumWorldAndVocab.vocabWords.filter { it.categoryId == selectedCat.categoryId }
  }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.everydayEnglishTitle(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      items(categories) { cat ->
        FilterChip(
          selected = cat.categoryId == selectedCat.categoryId,
          onClick = {
            selectedCat = cat
            soundManager.playTapSound()
          },
          label = {
            Text(
              text = if (lang == AppLanguage.PASHTO) cat.titlePs else cat.titleEn,
              fontWeight = FontWeight.Bold,
            )
          },
        )
      }
    }

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      items(words) { word ->
        val accent = Color(selectedCat.accentColor)
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = accent.copy(alpha = 0.2f),
          onClick = {
            if (!soundManager.speakEnglish("${word.wordEn}. ${word.exampleEn}")) soundManager.playTapSound()
          },
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
              modifier = Modifier.size(64.dp).clip(CircleShape).background(accent.copy(alpha = 0.14f)),
              contentAlignment = Alignment.Center,
            ) {
              CartoonIllustration(key = word.illustrationKey, size = 46.dp)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = word.wordEn,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = accent,
              )
              Text(
                text = "${word.wordPs}  •  [${word.pronunciation}]",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
              Spacer(Modifier.height(6.dp))
              Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                Column(modifier = Modifier.padding(10.dp)) {
                  Text(word.exampleEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                  Text(word.examplePs, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
              }
            }
          }
          Spacer(Modifier.height(10.dp))
          SpeakerActionButton(
            label = AppStrings.listen(lang),
            accentColor = accent,
            onClick = {
              if (!soundManager.speakEnglish("${word.wordEn}. ${word.exampleEn}")) soundManager.playTapSound()
            },
          )
        }
      }

      item {
        Button(
          onClick = { onCompleteLesson("vocab_${selectedCat.categoryId.id}") },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyGreen),
          modifier = Modifier.fillMaxWidth().height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.CheckCircle, contentDescription = null)
          Spacer(Modifier.width(8.dp))
          Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}
