package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import com.example.viewmodel.AcademyUiState

@Composable
fun ColorsScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
  onOpenGame: (GameId) -> Unit,
) {
  val lang = uiState.settings.language
  val colors = CurriculumWorldAndVocab.colors
  var selected by remember { mutableStateOf(colors.first()) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.colorsTitle(lang),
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
        val swatchColor = Color(selected.colorHex)
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = swatchColor.copy(alpha = 0.35f),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(
              modifier =
                Modifier.size(92.dp)
                  .clip(RoundedCornerShape(24.dp))
                  .background(swatchColor)
                  .border(3.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
              contentAlignment = Alignment.Center,
            ) {
              CartoonIllustration(key = selected.illustrationKey, size = 56.dp)
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = "${selected.namePs}  •  ${selected.nameEn}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
              )
              Text(
                text = AppStrings.t(lang, "مثال: ${selected.examplePs}", "Example: ${selected.exampleEn}"),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = "[${selected.pronunciation}]",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
              )
              Spacer(Modifier.height(10.dp))
              SpeakerActionButton(
                label = AppStrings.listen(lang),
                onClick = {
                  if (!soundManager.speakEnglish(selected.nameEn)) soundManager.playTapSound()
                },
                accentColor = if (selected.id == "c_white" || selected.id == "c_yellow") AcademyOrange else swatchColor,
              )
            }
          }
        }
      }

      items(colors.chunked(2)) { pair ->
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          pair.forEach { item ->
            val swatch = Color(item.colorHex)
            CandyCard(
              modifier = Modifier.weight(1f),
              containerColor = MaterialTheme.colorScheme.surface,
              onClick = {
                selected = item
                if (!soundManager.speakEnglish(item.nameEn)) soundManager.playTapSound()
              },
            ) {
              Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                  modifier =
                    Modifier.size(44.dp)
                      .clip(CircleShape)
                      .background(swatch)
                      .border(2.dp, Color.LightGray, CircleShape)
                )
                Spacer(Modifier.width(10.dp))
                Column {
                  Text(
                    text = if (lang == AppLanguage.PASHTO) item.namePs else item.nameEn,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                  )
                  Text(
                    text = if (lang == AppLanguage.PASHTO) item.nameEn else item.namePs,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }
        }
      }

      item {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          Button(
            onClick = { onCompleteLesson("colors_all") },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyGreen),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
          }
          Button(
            onClick = { onOpenGame(GameId.COLOR_RECOGNITION) },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyOrange),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.SportsEsports, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.t(lang, "د رنګونو لوبه", "Color Game"), fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}
