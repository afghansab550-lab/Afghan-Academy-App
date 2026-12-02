package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.SoundManager
import com.example.data.AppStrings
import com.example.data.CurriculumEnglishAndMath
import com.example.model.AgeGroup
import com.example.model.AppLanguage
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NumbersMathScreen(
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onCompleteLesson: (String) -> Unit,
  onOpenQuiz: (QuizCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  val ageGroup = uiState.settings.ageGroup

  val tabs =
    listOf(
      AppStrings.t(lang, "۱–۱۰", "1–10"),
      AppStrings.t(lang, "۱–۲۰", "1–20"),
      AppStrings.t(lang, "۱–۵۰", "1–50"),
      AppStrings.t(lang, "۱–۱۰۰", "1–100"),
      AppStrings.t(lang, "شمېرل", "Counting"),
      AppStrings.t(lang, "جمع (+)", "Add (+)"),
      AppStrings.t(lang, "تفریق (-)", "Subtract (-)"),
      AppStrings.t(lang, "ضرب (×)", "Multiply (×)"),
      AppStrings.t(lang, "وېش (÷)", "Divide (÷)"),
    )
  var selectedTab by remember { mutableIntStateOf(if (ageGroup == AgeGroup.AGES_9_12) 7 else 0) }
  var selectedNumber by remember { mutableIntStateOf(1) }

  // Math Lab interactive operands
  var opA by remember { mutableIntStateOf(2) }
  var opB by remember { mutableIntStateOf(3) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.numbersAndMath(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      itemsIndexed(tabs) { idx, label ->
        FilterChip(
          selected = selectedTab == idx,
          onClick = {
            selectedTab = idx
            soundManager.playTapSound()
          },
          label = { Text(label, fontWeight = FontWeight.Bold) },
        )
      }
    }

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      if (selectedTab in 0..3) {
        val maxVal = when (selectedTab) {
          0 -> 10
          1 -> 20
          2 -> 50
          else -> 100
        }
        val slice = CurriculumEnglishAndMath.numbers1To100.take(maxVal)
        val activeNum = slice.firstOrNull { it.value == selectedNumber } ?: slice.first()

        item {
          CandyCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.surface,
            bevelColor = AcademyOrange.copy(alpha = 0.25f),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth(),
              horizontalAlignment = Alignment.CenterHorizontally,
            ) {
              Text(
                text = activeNum.value.toString(),
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AcademyOrange,
              )
              Text(
                text = "${activeNum.pashtoWord}  •  ${activeNum.englishWord}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
              )
              Spacer(Modifier.height(10.dp))
              if (activeNum.value <= 12) {
                FlowRow(
                  horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                  verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  repeat(activeNum.value) {
                    CartoonIllustration(key = "star", size = 34.dp)
                  }
                }
                Spacer(Modifier.height(10.dp))
              }
              SpeakerActionButton(
                label = AppStrings.listen(lang),
                accentColor = AcademyOrange,
                onClick = {
                  if (!soundManager.speakEnglish("${activeNum.value}, ${activeNum.englishWord}")) {
                    soundManager.playTapSound()
                  }
                },
              )
            }
          }
        }

        item {
          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            slice.forEach { num ->
              val isSel = num.value == activeNum.value
              Surface(
                modifier =
                  Modifier.size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable {
                      selectedNumber = num.value
                      soundManager.speakEnglish(num.englishWord)
                    },
                color = if (isSel) AcademyOrange else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(14.dp),
                tonalElevation = 2.dp,
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Text(
                    text = num.value.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isSel) Color.White else MaterialTheme.colorScheme.onSurface,
                  )
                }
              }
            }
          }
        }
      } else if (selectedTab == 4) {
        // Counting Objects
        item {
          CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
              Text(
                text = AppStrings.t(lang, "مڼې وشمېرئ!", "Count the Apples!"),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold,
              )
              Spacer(Modifier.height(12.dp))
              val countVal = opA.coerceIn(1, 10)
              FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp),
              ) {
                repeat(countVal) {
                  CartoonIllustration(key = "apple", size = 50.dp)
                }
              }
              Spacer(Modifier.height(14.dp))
              Text(
                text = "$countVal — ${CurriculumEnglishAndMath.pashtoNumberWord(countVal)} / ${CurriculumEnglishAndMath.englishNumberWord(countVal)}",
                style = MaterialTheme.typography.titleLarge,
                color = AcademyGreen,
                fontWeight = FontWeight.ExtraBold,
              )
              Spacer(Modifier.height(12.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { if (opA > 1) opA--; soundManager.playTapSound() }) {
                  Icon(Icons.Filled.Remove, contentDescription = "Decrease")
                }
                Button(onClick = { if (opA < 10) opA++; soundManager.playTapSound() }) {
                  Icon(Icons.Filled.Add, contentDescription = "Increase")
                }
              }
            }
          }
        }
      } else {
        // Visual Math Lab (+, -, ×, ÷)
        val safeA = opA.coerceIn(1, 10)
        val safeB = opB.coerceIn(1, 10)
        val (displayA, displayB, symbol, result) =
          when (selectedTab) {
            5 -> Quad(safeA, safeB, "+", safeA + safeB)
            6 -> {
              val big = maxOf(safeA, safeB)
              val small = minOf(safeA, safeB)
              Quad(big, small, "-", big - small)
            }
            7 -> Quad(safeA.coerceAtMost(6), safeB.coerceAtMost(6), "×", safeA.coerceAtMost(6) * safeB.coerceAtMost(6))
            else -> {
              val divisor = safeB.coerceIn(1, 5)
              val quotient = safeA.coerceIn(1, 5)
              Quad(divisor * quotient, divisor, "÷", quotient)
            }
          }

        item {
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
                text = "$displayA $symbol $displayB = $result",
                fontSize = 44.sp,
                fontWeight = FontWeight.ExtraBold,
                color = AcademySkyBlue,
              )
              Spacer(Modifier.height(10.dp))

              // Visual object representation for Addition & Subtraction
              if (selectedTab == 5 || selectedTab == 6) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  FlowRow(maxItemsInEachRow = 5, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(displayA) { CartoonIllustration(key = "pomegranate", size = 28.dp) }
                  }
                  Text(symbol, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = AcademyOrange)
                  FlowRow(maxItemsInEachRow = 5, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    repeat(displayB) { CartoonIllustration(key = "orange", size = 28.dp) }
                  }
                }
                Spacer(Modifier.height(10.dp))
              } else {
                Text(
                  text =
                    if (selectedTab == 7) AppStrings.t(lang, "$displayA ډلې د $displayB ستورو", "$displayA groups of $displayB stars")
                    else AppStrings.t(lang, "$displayA ستوري پر $displayB مساوي وېشل", "$displayA stars shared into $displayB equal groups"),
                  style = MaterialTheme.typography.bodyLarge,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
              ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  Text(AppStrings.t(lang, "لومړۍ شمېره", "First"), style = MaterialTheme.typography.labelLarge)
                  Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    IconButton(onClick = { if (opA > 1) opA--; soundManager.playTapSound() }) {
                      Icon(Icons.Filled.Remove, contentDescription = "Decrease first")
                    }
                    IconButton(onClick = { if (opA < 10) opA++; soundManager.playTapSound() }) {
                      Icon(Icons.Filled.Add, contentDescription = "Increase first")
                    }
                  }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                  Text(AppStrings.t(lang, "دویمه شمېره", "Second"), style = MaterialTheme.typography.labelLarge)
                  Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    IconButton(onClick = { if (opB > 1) opB--; soundManager.playTapSound() }) {
                      Icon(Icons.Filled.Remove, contentDescription = "Decrease second")
                    }
                    IconButton(onClick = { if (opB < 10) opB++; soundManager.playTapSound() }) {
                      Icon(Icons.Filled.Add, contentDescription = "Increase second")
                    }
                  }
                }
              }

              SpeakerActionButton(
                label = AppStrings.listen(lang),
                onClick = {
                  val spokenOp = when (symbol) {
                    "+" -> "plus"
                    "-" -> "minus"
                    "×" -> "times"
                    else -> "divided by"
                  }
                  soundManager.speakEnglish("$displayA $spokenOp $displayB equals $result")
                },
              )
            }
          }
        }
      }

      item {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          Button(
            onClick = { onCompleteLesson("math_tab_$selectedTab") },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyGreen),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.markComplete(lang), fontWeight = FontWeight.Bold)
          }
          Button(
            onClick = { onOpenQuiz(QuizCategoryId.MATH) },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyPurple),
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.Quiz, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.t(lang, "د ریاضي ازموینه", "Math Quiz"), fontWeight = FontWeight.Bold)
          }
        }
        Spacer(Modifier.height(12.dp))
      }
    }
  }
}

private data class Quad(val a: Int, val b: Int, val sym: String, val res: Int)
