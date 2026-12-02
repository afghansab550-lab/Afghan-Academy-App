package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundManager
import com.example.data.AppStrings
import com.example.data.CurriculumEnglishAndMath
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.model.QuizCategoryId
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.SpeakerActionButton
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.viewmodel.AcademyUiState

@Composable
fun EnglishAlphabetScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
  onOpenGame: (GameId) -> Unit,
  onOpenQuiz: (QuizCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  val letters = CurriculumEnglishAndMath.englishLetters
  var index by remember { mutableIntStateOf(0) }
  val current = letters[index]

  LaunchedEffect(index) {
    soundManager.playTapSound()
    soundManager.speakEnglish("${current.uppercase}. ${current.uppercase} is for ${current.exampleWord}")
  }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.englishAlphabet(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    Column(
      modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // A-Z Selector strip
      LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 4.dp),
      ) {
        itemsIndexed(letters) { i, item ->
          val selected = i == index
          Surface(
            modifier =
              Modifier.size(48.dp)
                .clip(CircleShape)
                .clickable { index = i }
                .testTag("en_chip_${item.uppercase}"),
            shape = CircleShape,
            color = if (selected) AcademyGreen else MaterialTheme.colorScheme.surfaceVariant,
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = item.uppercase,
                style = MaterialTheme.typography.titleMedium,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.ExtraBold,
              )
            }
          }
        }
      }

      // Main Card
      AnimatedContent(targetState = current, label = "english_letter_card") { item ->
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = AcademyGreen.copy(alpha = 0.25f),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Text(
              text = "${index + 1} / ${letters.size}",
              style = MaterialTheme.typography.labelLarge,
              color = AcademyGreen,
            )
            Spacer(Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
              Box(
                modifier =
                  Modifier.size(126.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(AcademyGreen.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = "${item.uppercase} ${item.lowercase}",
                  fontSize = 48.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = AcademyGreen,
                )
              }

              Box(
                modifier =
                  Modifier.size(126.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0xFFFFF8E1)),
                contentAlignment = Alignment.Center,
              ) {
                CartoonIllustration(key = item.illustrationKey, size = 96.dp)
              }
            }

            Spacer(Modifier.height(14.dp))

            Text(
              text = "${item.exampleWord} • ${item.exampleWordPs}",
              style = MaterialTheme.typography.headlineMedium,
              color = AcademyOrange,
              fontWeight = FontWeight.ExtraBold,
              textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(4.dp))
            Text(
              text = if (lang == AppLanguage.PASHTO) item.explanationPs else item.explanationEn,
              style = MaterialTheme.typography.bodyLarge,
              color = MaterialTheme.colorScheme.onSurface,
              textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(8.dp))
            Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
              Text(
                text = AppStrings.t(lang, "تلفظ: [${item.pronunciation}]", "Pronunciation: [${item.pronunciation}]"),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
              )
            }

            Spacer(Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              SpeakerActionButton(
                label = AppStrings.listen(lang),
                onClick = {
                  if (!soundManager.speakEnglish("${item.uppercase}. ${item.exampleWord}")) {
                    soundManager.playTapSound()
                  }
                },
                accentColor = AcademyGreen,
              )
              OutlinedButton(
                onClick = { soundManager.playAbcMelody() },
                modifier = Modifier.height(48.dp),
              ) {
                Icon(Icons.Filled.MusicNote, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(AppStrings.t(lang, "د الفبا سندره", "ABC Song"))
              }
            }
          }
        }
      }

      // Previous / Complete / Next
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedButton(
          onClick = { if (index > 0) index-- else index = letters.lastIndex },
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Text(AppStrings.previous(lang), fontWeight = FontWeight.Bold)
        }
        Button(
          onClick = {
            onCompleteLesson(current.id)
            if (index < letters.lastIndex) index++
          },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyGreen),
          modifier = Modifier.weight(1.3f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.CheckCircle, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
        }
        Button(
          onClick = { if (index < letters.lastIndex) index++ else index = 0 },
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Text(AppStrings.next(lang), fontWeight = FontWeight.Bold)
        }
      }

      // Practice exercises & Quiz
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
          onClick = { onOpenGame(GameId.MISSING_LETTER) },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyOrange),
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.SportsEsports, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.t(lang, "ورک توری", "Missing Letter"), maxLines = 1)
        }
        Button(
          onClick = { onOpenGame(GameId.ALPHABET_MATCH) },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyPurple),
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.Refresh, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.t(lang, "توري یوځای", "Letter Match"), maxLines = 1)
        }
      }
      Button(
        onClick = { onOpenQuiz(QuizCategoryId.ENGLISH) },
        colors = ButtonDefaults.buttonColors(containerColor = AcademySkyBlue),
        modifier = Modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(16.dp),
      ) {
        Icon(Icons.Filled.Quiz, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(AppStrings.t(lang, "د انګلیسي الفبا ازموینه", "Take English Alphabet Quiz"), fontWeight = FontWeight.Bold)
      }
      Spacer(Modifier.height(16.dp))
    }
  }
}
