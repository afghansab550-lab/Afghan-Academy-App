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
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.model.GameId
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.SpeakerActionButton
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyPurple
import com.example.viewmodel.AcademyUiState

@Composable
fun AnimalsScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
  onOpenGame: (GameId) -> Unit,
) {
  val lang = uiState.settings.language
  val animals = CurriculumWorldAndVocab.animals
  var selected by remember { mutableStateOf(animals.first()) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.animalsTitle(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = AcademyPurple.copy(alpha = 0.25f),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
              modifier = Modifier.size(104.dp).clip(RoundedCornerShape(24.dp)).background(Color(0xFFF3E5F5)),
              contentAlignment = Alignment.Center,
            ) {
              CartoonIllustration(key = selected.illustrationKey, size = 86.dp)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "${selected.namePs} • ${selected.nameEn}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
              )
              Spacer(Modifier.height(4.dp))
              Surface(shape = RoundedCornerShape(50), color = AcademyOrange.copy(alpha = 0.16f)) {
                Text(
                  text = if (lang == AppLanguage.PASHTO) "غږ: ${selected.soundPs} (${selected.soundEn})" else "Sound: ${selected.soundEn}",
                  style = MaterialTheme.typography.labelLarge,
                  color = AcademyOrange,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
              Spacer(Modifier.height(6.dp))
              Text(
                text = if (lang == AppLanguage.PASHTO) selected.descriptionPs else selected.descriptionEn,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Spacer(Modifier.height(10.dp))
              SpeakerActionButton(
                label = AppStrings.listen(lang),
                accentColor = AcademyPurple,
                onClick = {
                  if (!soundManager.speakEnglish("${selected.nameEn}. ${selected.soundEn}")) {
                    soundManager.playTapSound()
                  }
                },
              )
            }
          }
        }
      }

      items(animals.chunked(2)) { row ->
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          row.forEach { animal ->
            val isSel = animal.id == selected.id
            CandyCard(
              modifier = Modifier.weight(1f),
              containerColor = if (isSel) AcademyPurple.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface,
              onClick = {
                selected = animal
                if (!soundManager.speakEnglish(animal.nameEn)) soundManager.playTapSound()
              },
            ) {
              Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Box(
                  modifier = Modifier.size(64.dp).clip(CircleShape).background(Color(0xFFFFF8E1)),
                  contentAlignment = Alignment.Center,
                ) {
                  CartoonIllustration(key = animal.illustrationKey, size = 50.dp)
                }
                Spacer(Modifier.height(8.dp))
                Text(
                  text = if (lang == AppLanguage.PASHTO) animal.namePs else animal.nameEn,
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                )
                Text(
                  text = if (lang == AppLanguage.PASHTO) animal.nameEn else animal.namePs,
                  style = MaterialTheme.typography.bodyMedium,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
          if (row.size == 1) Spacer(Modifier.weight(1f))
        }
      }

      item {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          Button(
            onClick = { onCompleteLesson("animals_all") },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyGreen),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
          }
          Button(
            onClick = { onOpenGame(GameId.ANIMAL_ID) },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyOrange),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.SportsEsports, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.t(lang, "د حیواناتو لوبه", "Animal Game"), fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}
