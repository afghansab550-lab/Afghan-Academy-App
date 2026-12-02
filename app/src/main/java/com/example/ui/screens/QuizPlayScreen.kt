package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.SoundManager
import com.example.data.AppStrings
import com.example.data.CurriculumQuizzes
import com.example.model.AppLanguage
import com.example.model.QuizCategoryId
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyRed
import com.example.ui.theme.AcademySkyBlue
import com.example.viewmodel.AcademyUiState

@Composable
fun QuizPlayScreen(
  category: QuizCategoryId,
  isDailyChallenge: Boolean,
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onRecordQuizResult: (categoryId: String, score: Int, total: Int) -> Unit,
  onOpenNextQuiz: (QuizCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  val ageGroup = uiState.settings.ageGroup

  var attemptSeed by remember { mutableIntStateOf(0) }
  val questions = remember(category, isDailyChallenge, ageGroup, attemptSeed) {
    if (isDailyChallenge) {
      CurriculumQuizzes.allQuestions.shuffled().take(5)
    } else {
      CurriculumQuizzes.questionsFor(category, ageGroup)
    }
  }

  var qIndex by remember(questions) { mutableIntStateOf(0) }
  var selectedOpt by remember(qIndex, questions) { mutableStateOf<Int?>(null) }
  var correctCount by remember(questions) { mutableIntStateOf(0) }
  var finished by remember(questions) { mutableStateOf(false) }

  val title =
    if (isDailyChallenge) AppStrings.dailyChallenge(lang)
    else when (category) {
      QuizCategoryId.PASHTO -> AppStrings.t(lang, "پښتو ازموینه", "Pashto Quiz")
      QuizCategoryId.ENGLISH -> AppStrings.t(lang, "انګلیسي ازموینه", "English Quiz")
      QuizCategoryId.MATH -> AppStrings.t(lang, "ریاضي ازموینه", "Math Quiz")
      QuizCategoryId.ANIMALS -> AppStrings.t(lang, "حیواناتو ازموینه", "Animals Quiz")
      QuizCategoryId.COLORS -> AppStrings.t(lang, "رنګونو ازموینه", "Colors Quiz")
      QuizCategoryId.GENERAL -> AppStrings.t(lang, "عمومي معلومات", "General Quiz")
    }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = title,
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    if (finished) {
      val total = questions.size.coerceAtLeast(1)
      val percentage = (correctCount * 100) / total
      val allCategories = QuizCategoryId.entries
      val nextCat = allCategories[(allCategories.indexOf(category) + 1) % allCategories.size]

      Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Image(
              painter = painterResource(id = R.drawable.img_rewards_trophy),
              contentDescription = null,
              contentScale = ContentScale.Crop,
              modifier = Modifier.size(136.dp).clip(RoundedCornerShape(24.dp)),
            )
            Spacer(Modifier.height(14.dp))
            Text(
              text = AppStrings.quizCompleted(lang),
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.ExtraBold,
              color = AcademyGreen,
            )
            Spacer(Modifier.height(6.dp))
            Text(
              text = "$percentage%  ($correctCount / $total)",
              fontSize = 34.sp,
              fontWeight = FontWeight.ExtraBold,
              color = AcademySkyBlue,
            )
            Spacer(Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              OutlinedButton(
                onClick = { attemptSeed++ },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp),
              ) {
                Icon(Icons.Filled.Refresh, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(AppStrings.retry(lang))
              }
              Button(
                onClick = { onOpenNextQuiz(nextCat) },
                modifier = Modifier.weight(1f).height(50.dp),
                shape = RoundedCornerShape(16.dp),
              ) {
                Text(AppStrings.t(lang, "بله ازموینه", "Next Quiz"), fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(6.dp))
                Icon(Icons.Filled.ArrowForward, contentDescription = null)
              }
            }
          }
        }
      }
    } else {
      val q = questions[qIndex]
      val progress = (qIndex + 1).toFloat() / questions.size.toFloat()

      Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        LinearProgressIndicator(
          progress = { progress },
          modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50)),
        )
        Text(
          text = "${qIndex + 1} / ${questions.size}",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )

        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text(
              text = if (lang == AppLanguage.PASHTO) q.promptPs else q.promptEn,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            if (q.illustrationKey != null) {
              CartoonIllustration(key = q.illustrationKey, size = 96.dp)
            }
            if (q.visualText != null) {
              Text(
                text = q.visualText,
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AcademySkyBlue,
              )
            }
            if (q.visualColorHex != null) {
              Box(
                modifier =
                  Modifier.size(88.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color(q.visualColorHex))
                    .border(3.dp, Color.LightGray, RoundedCornerShape(22.dp))
              )
            }
          }
        }

        val options = if (lang == AppLanguage.PASHTO) q.optionsPs else q.optionsEn
        options.forEachIndexed { idx, optLabel ->
          val isChosen = selectedOpt == idx
          val isCorrect = idx == q.correctIndex
          val bg = when {
            selectedOpt == null -> MaterialTheme.colorScheme.surface
            isCorrect -> Color(0xFFD7F5DC)
            isChosen -> Color(0xFFFFD6D6)
            else -> MaterialTheme.colorScheme.surface
          }
          CandyCard(
            modifier = Modifier.fillMaxWidth().testTag("quiz_option_$idx"),
            containerColor = bg,
            onClick = {
              if (selectedOpt == null) {
                selectedOpt = idx
                if (isCorrect) {
                  correctCount++
                  soundManager.playCorrectSound()
                } else {
                  soundManager.playIncorrectSound()
                }
              }
            },
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(
                text = optLabel,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
              )
              if (selectedOpt != null && isCorrect) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = AcademyGreen)
              }
            }
          }
        }

        AnimatedVisibility(visible = selectedOpt != null) {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            val isRight = selectedOpt == q.correctIndex
            Surface(
              modifier = Modifier.fillMaxWidth(),
              shape = RoundedCornerShape(16.dp),
              color = if (isRight) Color(0xFFD7F5DC) else Color(0xFFFFEBEE),
            ) {
              Column(modifier = Modifier.padding(14.dp)) {
                Text(
                  text = if (isRight) AppStrings.correctFeedback(lang) else AppStrings.incorrectFeedback(lang),
                  style = MaterialTheme.typography.titleMedium,
                  fontWeight = FontWeight.Bold,
                  color = if (isRight) AcademyGreen else AcademyRed,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                  text = if (lang == AppLanguage.PASHTO) q.explanationPs else q.explanationEn,
                  style = MaterialTheme.typography.bodyMedium,
                )
              }
            }
            Button(
              onClick = {
                if (qIndex < questions.lastIndex) {
                  qIndex++
                } else {
                  soundManager.playCelebrationSound()
                  onRecordQuizResult(
                    if (isDailyChallenge) "daily_challenge" else category.id,
                    correctCount,
                    questions.size,
                  )
                  finished = true
                }
              },
              modifier = Modifier.fillMaxWidth().height(52.dp).testTag("quiz_next_button"),
              shape = RoundedCornerShape(16.dp),
            ) {
              Text(
                text = if (qIndex < questions.lastIndex) AppStrings.next(lang) else AppStrings.finish(lang),
                fontWeight = FontWeight.Bold,
              )
            }
          }
        }
      }
    }
  }
}
