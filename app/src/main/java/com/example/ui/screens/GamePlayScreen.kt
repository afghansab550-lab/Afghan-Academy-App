package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.Star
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
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyRed
import com.example.ui.theme.AcademySkyBlue
import com.example.ui.theme.AcademyYellow
import com.example.viewmodel.AcademyUiState
import kotlinx.coroutines.delay

@Composable
fun GamePlayScreen(
  gameId: GameId,
  uiState: AcademyUiState,
  soundManager: SoundManager,
  onBack: () -> Unit,
  onRecordGameResult: (gameId: String, level: Int, score: Int, stars: Int) -> Unit,
) {
  val lang = uiState.settings.language
  val gameInfo = CurriculumWorldAndVocab.games.first { it.gameId == gameId }
  val accent = Color(gameInfo.accentColor)

  var level by remember { mutableIntStateOf(1) }
  var roundSeed by remember { mutableIntStateOf(0) }
  var score by remember { mutableIntStateOf(0) }
  var finished by remember { mutableStateOf(false) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = if (lang == AppLanguage.PASHTO) gameInfo.titlePs else gameInfo.titleEn,
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    // Level & Score Header Bar
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Surface(shape = RoundedCornerShape(50), color = accent.copy(alpha = 0.16f)) {
        Text(
          text = AppStrings.level(lang, level),
          style = MaterialTheme.typography.titleMedium,
          color = accent,
          fontWeight = FontWeight.ExtraBold,
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
        )
      }
      Surface(shape = RoundedCornerShape(50), color = Color(0xFFFFF3C4)) {
        Text(
          text = "${AppStrings.scoreLabel(lang)}: $score",
          style = MaterialTheme.typography.titleMedium,
          color = Color(0xFF7A4E00),
          fontWeight = FontWeight.ExtraBold,
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
        )
      }
    }

    if (finished) {
      GameFinishedCard(
        lang = lang,
        level = level,
        score = score,
        accent = accent,
        onRestart = {
          score = 0
          finished = false
          roundSeed++
        },
        onNextLevel = {
          level++
          score = 0
          finished = false
          roundSeed++
        },
      )
    } else {
      when (gameId) {
        GameId.ALPHABET_MATCH, GameId.NUMBER_MATCH, GameId.WORD_MATCH -> {
          PairMatchingGameBoard(
            gameId = gameId,
            level = level,
            seed = roundSeed,
            lang = lang,
            accent = accent,
            soundManager = soundManager,
            onScoreDelta = { score += it },
            onCompleted = {
              val earnedStars = 3 + level.coerceAtMost(3)
              soundManager.playCelebrationSound()
              onRecordGameResult(gameId.id, level, score, earnedStars)
              finished = true
            },
          )
        }
        GameId.MEMORY_CARDS -> {
          MemoryCardsGameBoard(
            level = level,
            seed = roundSeed,
            lang = lang,
            accent = accent,
            soundManager = soundManager,
            onScoreDelta = { score += it },
            onCompleted = {
              val earnedStars = 3 + level.coerceAtMost(3)
              soundManager.playCelebrationSound()
              onRecordGameResult(gameId.id, level, score, earnedStars)
              finished = true
            },
          )
        }
        else -> {
          ChoiceRoundsGameBoard(
            gameId = gameId,
            level = level,
            seed = roundSeed,
            lang = lang,
            accent = accent,
            soundManager = soundManager,
            onScoreDelta = { score += it },
            onCompleted = { finalScore ->
              val earnedStars = if (finalScore >= 40) 5 else 3
              soundManager.playCelebrationSound()
              onRecordGameResult(gameId.id, level, finalScore, earnedStars)
              finished = true
            },
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChoiceRoundsGameBoard(
  gameId: GameId,
  level: Int,
  seed: Int,
  lang: AppLanguage,
  accent: Color,
  soundManager: SoundManager,
  onScoreDelta: (Int) -> Unit,
  onCompleted: (Int) -> Unit,
) {
  val rounds = remember(gameId, level, seed) { GameContentGenerator.generateChoiceRounds(gameId, level, 5) }
  var currentRoundIdx by remember(rounds) { mutableIntStateOf(0) }
  var selectedOption by remember(currentRoundIdx, rounds) { mutableStateOf<Int?>(null) }
  var isCorrect by remember(currentRoundIdx, rounds) { mutableStateOf<Boolean?>(null) }
  var localScore by remember(rounds) { mutableIntStateOf(0) }

  val round = rounds[currentRoundIdx]

  LaunchedEffect(selectedOption) {
    if (selectedOption != null) {
      delay(950)
      if (currentRoundIdx < rounds.lastIndex) {
        currentRoundIdx++
      } else {
        onCompleted(localScore)
      }
    }
  }

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    Text(
      text = "${currentRoundIdx + 1} / ${rounds.size}",
      style = MaterialTheme.typography.labelLarge,
      color = accent,
    )

    CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
      Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
          text = if (lang == AppLanguage.PASHTO) round.promptPs else round.promptEn,
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.ExtraBold,
          textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(12.dp))

        if (round.illustrationKey != null) {
          CartoonIllustration(key = round.illustrationKey, size = 104.dp)
          Spacer(Modifier.height(8.dp))
        }

        if (round.visualText != null) {
          Text(
            text = round.visualText,
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = accent,
            textAlign = TextAlign.Center,
          )
          Spacer(Modifier.height(8.dp))
        }

        if (round.countObjectKey != null && round.countObjectTotal > 0) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            repeat(round.countObjectTotal) {
              CartoonIllustration(key = round.countObjectKey, size = 44.dp)
            }
          }
          Spacer(Modifier.height(8.dp))
        }
      }
    }

    round.options.forEachIndexed { idx, opt ->
      val chosen = selectedOption == idx
      val right = idx == round.correctIndex
      val bg = when {
        selectedOption == null -> MaterialTheme.colorScheme.surface
        right -> Color(0xFFD7F5DC)
        chosen -> Color(0xFFFFD6D6)
        else -> MaterialTheme.colorScheme.surface
      }

      CandyCard(
        modifier = Modifier.fillMaxWidth().testTag("game_option_$idx"),
        containerColor = bg,
        onClick = {
          if (selectedOption == null) {
            selectedOption = idx
            val ok = idx == round.correctIndex
            isCorrect = ok
            if (ok) {
              localScore += 10
              onScoreDelta(10)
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
          Row(verticalAlignment = Alignment.CenterVertically) {
            if (opt.colorHex != null) {
              Box(
                modifier =
                  Modifier.size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(opt.colorHex))
                    .border(2.dp, Color.Gray.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
              )
              Spacer(Modifier.width(12.dp))
            }
            Text(
              text = if (lang == AppLanguage.PASHTO) opt.labelPs else opt.labelEn,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
          }
          if (selectedOption != null && right) {
            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = AcademyGreen)
          }
        }
      }
    }

    AnimatedVisibility(visible = isCorrect != null) {
      Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (isCorrect == true) Color(0xFFD7F5DC) else Color(0xFFFFEBEE),
      ) {
        Text(
          text = if (isCorrect == true) AppStrings.correctFeedback(lang) else AppStrings.incorrectFeedback(lang),
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = if (isCorrect == true) AcademyGreen else AcademyRed,
          textAlign = TextAlign.Center,
          modifier = Modifier.padding(12.dp),
        )
      }
    }
  }
}

@Composable
private fun PairMatchingGameBoard(
  gameId: GameId,
  level: Int,
  seed: Int,
  lang: AppLanguage,
  accent: Color,
  soundManager: SoundManager,
  onScoreDelta: (Int) -> Unit,
  onCompleted: () -> Unit,
) {
  val pairs = remember(gameId, level, seed) { GameContentGenerator.generateMatchPairs(gameId, level) }
  val rightShuffled = remember(pairs) { pairs.shuffled() }
  var selectedLeft by remember(pairs) { mutableStateOf<String?>(null) }
  var matchedIds by remember(pairs) { mutableStateOf(setOf<String>()) }
  var errorMsg by remember(pairs) { mutableStateOf(false) }

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Text(
      text = AppStrings.t(lang, "لومړی کیڼ کارت بیا ښی ورته کارت وټاکئ!", "Tap a left card, then tap its matching partner on the right!"),
      style = MaterialTheme.typography.bodyLarge,
      fontWeight = FontWeight.SemiBold,
    )

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        pairs.forEach { item ->
          val isMatched = item.pairId in matchedIds
          val isSelected = selectedLeft == item.pairId
          CandyCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor =
              when {
                isMatched -> Color(0xFFD7F5DC)
                isSelected -> accent.copy(alpha = 0.22f)
                else -> MaterialTheme.colorScheme.surface
              },
            onClick = {
              if (!isMatched) {
                selectedLeft = item.pairId
                errorMsg = false
                soundManager.playTapSound()
              }
            },
          ) {
            Text(
              text = item.leftText,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              textAlign = TextAlign.Center,
              modifier = Modifier.fillMaxWidth(),
            )
          }
        }
      }

      Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        rightShuffled.forEach { item ->
          val isMatched = item.pairId in matchedIds
          CandyCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = if (isMatched) Color(0xFFD7F5DC) else MaterialTheme.colorScheme.surface,
            onClick = {
              val leftId = selectedLeft
              if (!isMatched && leftId != null) {
                if (leftId == item.pairId) {
                  val updated = matchedIds + item.pairId
                  matchedIds = updated
                  selectedLeft = null
                  errorMsg = false
                  onScoreDelta(10)
                  soundManager.playCorrectSound()
                  if (updated.size == pairs.size) {
                    onCompleted()
                  }
                } else {
                  errorMsg = true
                  soundManager.playIncorrectSound()
                }
              }
            },
          ) {
            Text(
              text = item.rightText,
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
              textAlign = TextAlign.Center,
              modifier = Modifier.fillMaxWidth(),
            )
          }
        }
      }
    }

    if (errorMsg) {
      Text(
        text = AppStrings.incorrectFeedback(lang),
        color = AcademyRed,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MemoryCardsGameBoard(
  level: Int,
  seed: Int,
  lang: AppLanguage,
  accent: Color,
  soundManager: SoundManager,
  onScoreDelta: (Int) -> Unit,
  onCompleted: () -> Unit,
) {
  val deck = remember(level, seed) { GameContentGenerator.generateMemoryDeck(level) }
  var flippedUids by remember(deck) { mutableStateOf(listOf<Int>()) }
  var matchedPairs by remember(deck) { mutableStateOf(setOf<String>()) }

  LaunchedEffect(flippedUids) {
    if (flippedUids.size == 2) {
      val first = deck.first { it.uid == flippedUids[0] }
      val second = deck.first { it.uid == flippedUids[1] }
      if (first.pairId == second.pairId) {
        val nextMatched = matchedPairs + first.pairId
        matchedPairs = nextMatched
        onScoreDelta(15)
        soundManager.playCorrectSound()
        flippedUids = emptyList()
        if (nextMatched.size == deck.size / 2) {
          delay(400)
          onCompleted()
        }
      } else {
        soundManager.playIncorrectSound()
        delay(800)
        flippedUids = emptyList()
      }
    }
  }

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Text(
      text = AppStrings.t(lang, "ورته انځورونه ومومئ!", "Flip cards and find matching pairs!"),
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      deck.forEach { card ->
        val isMatched = card.pairId in matchedPairs
        val isFlipped = card.uid in flippedUids || isMatched
        CandyCard(
          modifier = Modifier.size(width = 104.dp, height = 118.dp),
          containerColor = if (isMatched) Color(0xFFD7F5DC) else if (isFlipped) Color.White else accent,
          onClick = {
            if (!isFlipped && flippedUids.size < 2) {
              soundManager.playTapSound()
              flippedUids = flippedUids + card.uid
            }
          },
        ) {
          Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            if (isFlipped) {
              Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CartoonIllustration(key = card.illustrationKey, size = 54.dp)
                Spacer(Modifier.height(4.dp))
                Text(card.label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, maxLines = 1)
              }
            } else {
              Text("?", fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
            }
          }
        }
      }
    }
  }
}

@Composable
private fun GameFinishedCard(
  lang: AppLanguage,
  level: Int,
  score: Int,
  accent: Color,
  onRestart: () -> Unit,
  onNextLevel: () -> Unit,
) {
  Column(
    modifier = Modifier.fillMaxSize().padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
      Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Image(
          painter = painterResource(id = R.drawable.img_rewards_trophy),
          contentDescription = null,
          contentScale = ContentScale.Crop,
          modifier = Modifier.size(140.dp).clip(RoundedCornerShape(24.dp)),
        )
        Spacer(Modifier.height(14.dp))
        Text(
          text = AppStrings.t(lang, "آفرین! کچه $level مو وګټله!", "Awesome! Level $level Complete!"),
          style = MaterialTheme.typography.headlineMedium,
          fontWeight = FontWeight.ExtraBold,
          color = AcademyGreen,
          textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
          repeat(3) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = AcademyYellow, modifier = Modifier.size(30.dp))
          }
        }
        Spacer(Modifier.height(8.dp))
        Text(
          text = "${AppStrings.scoreLabel(lang)}: $score",
          style = MaterialTheme.typography.titleLarge,
          fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(18.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedButton(
            onClick = onRestart,
            modifier = Modifier.weight(1f).height(50.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.Refresh, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.restart(lang))
          }
          Button(
            onClick = onNextLevel,
            colors = ButtonDefaults.buttonColors(containerColor = accent),
            modifier = Modifier.weight(1f).height(50.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Text(AppStrings.nextLevel(lang), fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(6.dp))
            Icon(Icons.Filled.ArrowForward, contentDescription = null)
          }
        }
      }
    }
  }
}
