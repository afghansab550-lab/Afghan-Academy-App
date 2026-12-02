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
fun FruitsVegetablesScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
) {
  val lang = uiState.settings.language
  var showFruits by remember { mutableStateOf(true) }
  val itemsList = remember(showFruits) { CurriculumWorldAndVocab.produce.filter { it.isFruit == showFruits } }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.fruitsAndVegTitle(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      FilterChip(
        selected = showFruits,
        onClick = { showFruits = true; soundManager.playTapSound() },
        label = { Text(AppStrings.t(lang, "مېوې (۱۰)", "Fruits (10)"), fontWeight = FontWeight.Bold) },
      )
      FilterChip(
        selected = !showFruits,
        onClick = { showFruits = false; soundManager.playTapSound() },
        label = { Text(AppStrings.t(lang, "سابه (۸)", "Vegetables (8)"), fontWeight = FontWeight.Bold) },
      )
    }

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      items(itemsList) { item ->
        val accent = Color(item.accentColor)
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = accent.copy(alpha = 0.22f),
          onClick = {
            if (!soundManager.speakEnglish(item.nameEn)) soundManager.playTapSound()
          },
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
              modifier = Modifier.size(72.dp).clip(CircleShape).background(accent.copy(alpha = 0.14f)),
              contentAlignment = Alignment.Center,
            ) {
              CartoonIllustration(key = item.illustrationKey, size = 54.dp)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = if (lang == AppLanguage.PASHTO) "${item.namePs} • ${item.nameEn}" else "${item.nameEn} • ${item.namePs}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
              )
              Text(
                text = "[${item.pronunciation}]",
                style = MaterialTheme.typography.labelLarge,
                color = accent,
              )
              Spacer(Modifier.height(4.dp))
              Text(
                text = if (lang == AppLanguage.PASHTO) item.factPs else item.factEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            SpeakerActionButton(
              label = "",
              onClick = {
                if (!soundManager.speakEnglish(item.nameEn)) soundManager.playTapSound()
              },
              accentColor = accent,
            )
          }
        }
      }

      item {
        Button(
          onClick = { onCompleteLesson(if (showFruits) "fruits_all" else "vegetables_all") },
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
