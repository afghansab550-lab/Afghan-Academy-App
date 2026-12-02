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
import com.example.data.CurriculumPashtoAlphabet
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.model.QuizCategoryId
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.PronunciationNoticeBanner
import com.example.ui.components.SpeakerActionButton
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.viewmodel.AcademyUiState

@Composable
fun PashtoAlphabetScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
  onOpenGame: (GameId) -> Unit,
  onOpenQuiz: (QuizCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  val letters = CurriculumPashtoAlphabet.letters
  var index by remember { mutableIntStateOf(0) }
  val current = letters[index]

  LaunchedEffect(index) {
    soundManager.playTapSound()
    if (uiState.pashtoTtsAvailable) {
      soundManager.speakPashto("${current.letter}، ${current.exampleWordPs}")
    }
  }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.pashtoAlphabet(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    Column(
      modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      if (!uiState.pashtoTtsAvailable) {
        PronunciationNoticeBanner(text = AppStrings.pashtoTtsUnavailableNotice(lang))
      }

      // Quick jump strip of all 44 Pashto letters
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
                .testTag("pashto_chip_$i"),
            shape = CircleShape,
            color = if (selected) AcademySkyBlue else MaterialTheme.colorScheme.surfaceVariant,
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = item.letter,
                style = MaterialTheme.typography.titleLarge,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }

      // Main big flashcard
      AnimatedContent(targetState = current, label = "pashto_letter_card") { item ->
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = AcademySkyBlue.copy(alpha = 0.25f),
        ) {
          Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
          ) {
            Text(
              text = "${item.orderIndex} / ${letters.size}",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(Modifier.height(8.dp))

            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
              Box(
                modifier =
                  Modifier.size(124.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(AcademySkyBlue.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center,
              ) {
                Text(
                  text = item.letter,
                  fontSize = 72.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = AcademySkyBlue,
                )
              }

              Box(
                modifier =
                  Modifier.size(124.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0xFFFFF8E1)),
                contentAlignment = Alignment.Center,
              ) {
                CartoonIllustration(key = item.illustrationKey, size = 96.dp)
              }
            }

            Spacer(Modifier.height(14.dp))

            Text(
              text = "${item.namePs} (${item.nameEn})",
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(6.dp))
            Text(
              text = "${item.letter} — ${item.exampleWordPs}",
              style = MaterialTheme.typography.displaySmall,
              color = AcademyOrange,
              fontWeight = FontWeight.ExtraBold,
              textAlign = TextAlign.Center,
            )
            Text(
              text = "${item.exampleWordEn} • [${item.examplePronunciation}]",
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            Surface(
              shape = RoundedCornerShape(50),
              color = MaterialTheme.colorScheme.secondaryContainer,
            ) {
              Text(
                text =
                  if (lang == AppLanguage.PASHTO) "تلفظ: ${item.pronunciationGuide}"
                  else "Sound: ${item.pronunciationGuide}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
              )
            }

            Spacer(Modifier.height(16.dp))

            Row(
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              SpeakerActionButton(
                label = AppStrings.listen(lang),
                onClick = {
                  if (!soundManager.speakPashto("${item.letter}، ${item.exampleWordPs}")) {
                    soundManager.playTapSound()
                  }
                },
                accentColor = AcademySkyBlue,
              )
              OutlinedButton(
                onClick = {
                  if (!soundManager.speakPashto("${item.letter}، ${item.exampleWordPs}")) {
                    soundManager.playTapSound()
                  }
                },
                modifier = Modifier.height(48.dp),
              ) {
                Icon(Icons.Filled.Refresh, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(AppStrings.repeat(lang))
              }
            }
          }
        }
      }

      // Navigation controls: Previous, Complete, Next
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        OutlinedButton(
          onClick = { if (index > 0) index-- else index = letters.lastIndex },
          modifier = Modifier.weight(1f).height(52.dp).testTag("pashto_prev_button"),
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
          modifier = Modifier.weight(1.3f).height(52.dp).testTag("pashto_complete_button"),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.CheckCircle, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
        }

        Button(
          onClick = { if (index < letters.lastIndex) index++ else index = 0 },
          modifier = Modifier.weight(1f).height(52.dp).testTag("pashto_next_button"),
          shape = RoundedCornerShape(16.dp),
        ) {
          Text(AppStrings.next(lang), fontWeight = FontWeight.Bold)
        }
      }

      // Related Games & Quiz
      Text(
        text = AppStrings.t(lang, "د تمرین لوبې او ازموینه", "Practice Games & Quiz"),
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
      )
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
          onClick = { onOpenGame(GameId.FIND_LETTER) },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyOrange),
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.SportsEsports, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.t(lang, "توری ومومئ", "Find Letter"), maxLines = 1)
        }
        Button(
          onClick = { onOpenGame(GameId.ALPHABET_MATCH) },
          colors = ButtonDefaults.buttonColors(containerColor = AcademyPurple),
          modifier = Modifier.weight(1f).height(52.dp),
          shape = RoundedCornerShape(16.dp),
        ) {
          Icon(Icons.Filled.SportsEsports, contentDescription = null)
          Spacer(Modifier.width(6.dp))
          Text(AppStrings.t(lang, "یوځای کول", "Matching"), maxLines = 1)
        }
      }
      Button(
        onClick = { onOpenQuiz(QuizCategoryId.PASHTO) },
        colors = ButtonDefaults.buttonColors(containerColor = AcademySkyBlue),
        modifier = Modifier.fillMaxWidth().height(52.dp),
        shape = RoundedCornerShape(16.dp),
      ) {
        Icon(Icons.Filled.Quiz, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(AppStrings.t(lang, "د پښتو الفبا ازموینه", "Take Pashto Alphabet Quiz"), fontWeight = FontWeight.Bold)
      }
      Spacer(Modifier.height(16.dp))
    }
  }
}
