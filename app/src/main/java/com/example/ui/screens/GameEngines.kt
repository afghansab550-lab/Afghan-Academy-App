package com.example.ui.screens

import com.example.data.CurriculumEnglishAndMath
import com.example.data.CurriculumPashtoAlphabet
import com.example.data.CurriculumWorldAndVocab
import com.example.model.GameId

data class ChoiceQuestionRound(
  val promptPs: String,
  val promptEn: String,
  val visualText: String? = null,
  val illustrationKey: String? = null,
  val countObjectKey: String? = null,
  val countObjectTotal: Int = 0,
  val options: List<ChoiceOption>,
  val correctIndex: Int,
)

data class ChoiceOption(
  val labelPs: String,
  val labelEn: String,
  val colorHex: Long? = null,
)

data class MatchPairItem(
  val pairId: String,
  val leftText: String,
  val rightText: String,
)

data class MemoryCardData(
  val uid: Int,
  val pairId: String,
  val illustrationKey: String,
  val label: String,
)

object GameContentGenerator {

  fun generateChoiceRounds(gameId: GameId, level: Int, count: Int = 5): List<ChoiceQuestionRound> {
    val rounds = mutableListOf<ChoiceQuestionRound>()
    repeat(count) { step ->
      rounds += when (gameId) {
        GameId.COLOR_RECOGNITION -> buildColorRound(level, step)
        GameId.ANIMAL_ID -> buildAnimalRound(level, step)
        GameId.FIND_LETTER -> buildFindLetterRound(level, step)
        GameId.MISSING_LETTER -> buildMissingLetterRound(level, step)
        GameId.COUNT_OBJECTS -> buildCountRound(level, step)
        GameId.SIMPLE_MATH -> buildMathRound(level, step)
        GameId.PICTURE_RECOGNITION -> buildPictureRound(level, step)
        GameId.ENGLISH_CHALLENGE -> buildEnglishChallengeRound(level, step)
        else -> buildPictureRound(level, step)
      }
    }
    return rounds
  }

  fun generateMatchPairs(gameId: GameId, level: Int): List<MatchPairItem> {
    val pairCount = (3 + level).coerceIn(4, 6)
    return when (gameId) {
      GameId.ALPHABET_MATCH -> {
        CurriculumPashtoAlphabet.letters.shuffled().take(pairCount).map {
          MatchPairItem(it.id, it.letter, it.exampleWordPs)
        }
      }
      GameId.NUMBER_MATCH -> {
        val maxN = if (level == 1) 10 else if (level == 2) 20 else 50
        (1..maxN).shuffled().take(pairCount).map { n ->
          MatchPairItem("num_$n", n.toString(), "${CurriculumEnglishAndMath.pashtoNumberWord(n)} / ${CurriculumEnglishAndMath.englishNumberWord(n)}")
        }
      }
      else -> { // WORD_MATCH
        CurriculumWorldAndVocab.vocabWords.shuffled().take(pairCount).map { w ->
          MatchPairItem(w.id, w.wordEn, w.wordPs)
        }
      }
    }
  }

  fun generateMemoryDeck(level: Int): List<MemoryCardData> {
    val pairCount = when (level) {
      1 -> 3
      2 -> 4
      else -> 6
    }
    val chosen = CurriculumWorldAndVocab.animals.shuffled().take(pairCount)
    val cards = mutableListOf<MemoryCardData>()
    var uid = 0
    chosen.forEach { animal ->
      cards += MemoryCardData(uid++, animal.id, animal.illustrationKey, animal.namePs)
      cards += MemoryCardData(uid++, animal.id, animal.illustrationKey, animal.nameEn)
    }
    return cards.shuffled()
  }

  private fun buildColorRound(level: Int, step: Int): ChoiceQuestionRound {
    val pool = CurriculumWorldAndVocab.colors
    val target = pool[(level * 3 + step) % pool.size]
    val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
    val opts = (listOf(target) + distractors).shuffled()
    return ChoiceQuestionRound(
      promptPs = "کوم رنګ «${target.namePs}» دی؟",
      promptEn = "Tap the color ${target.nameEn}!",
      options = opts.map { ChoiceOption(it.namePs, it.nameEn, it.colorHex) },
      correctIndex = opts.indexOfFirst { it.id == target.id },
    )
  }

  private fun buildAnimalRound(level: Int, step: Int): ChoiceQuestionRound {
    val pool = CurriculumWorldAndVocab.animals
    val target = pool[(level * 4 + step) % pool.size]
    val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
    val opts = (listOf(target) + distractors).shuffled()
    return ChoiceQuestionRound(
      promptPs = "دا کوم حیوان دی؟ (${target.soundPs})",
      promptEn = "Which animal makes the sound '${target.soundEn}'?",
      illustrationKey = target.illustrationKey,
      options = opts.map { ChoiceOption(it.namePs, it.nameEn) },
      correctIndex = opts.indexOfFirst { it.id == target.id },
    )
  }

  private fun buildFindLetterRound(level: Int, step: Int): ChoiceQuestionRound {
    val usePashto = (step + level) % 2 == 0
    return if (usePashto) {
      val pool = CurriculumPashtoAlphabet.letters
      val target = pool[(level * 5 + step) % pool.size]
      val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
      val opts = (listOf(target) + distractors).shuffled()
      ChoiceQuestionRound(
        promptPs = "د «${target.exampleWordPs}» توری کوم دی؟",
        promptEn = "Find the Pashto letter for '${target.exampleWordPs}' (${target.exampleWordEn})",
        illustrationKey = target.illustrationKey,
        options = opts.map { ChoiceOption(it.letter, "${it.letter} (${it.nameEn})") },
        correctIndex = opts.indexOfFirst { it.id == target.id },
      )
    } else {
      val pool = CurriculumEnglishAndMath.englishLetters
      val target = pool[(level * 5 + step) % pool.size]
      val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
      val opts = (listOf(target) + distractors).shuffled()
      ChoiceQuestionRound(
        promptPs = "د «${target.exampleWord}» لومړی توری کوم دی؟",
        promptEn = "Find the starting letter for '${target.exampleWord}'!",
        illustrationKey = target.illustrationKey,
        options = opts.map { ChoiceOption(it.uppercase, "${it.uppercase} ${it.lowercase}") },
        correctIndex = opts.indexOfFirst { it.id == target.id },
      )
    }
  }

  private fun buildMissingLetterRound(level: Int, step: Int): ChoiceQuestionRound {
    val pool = CurriculumEnglishAndMath.englishLetters.filter { it.exampleWord.length >= 3 && !it.exampleWord.contains(" ") }
    val target = pool[(level * 3 + step) % pool.size]
    val word = target.exampleWord
    val missingIdx = if (word.length > 3) 1 else 0
    val missingChar = word[missingIdx].uppercaseChar().toString()
    val masked = word.substring(0, missingIdx) + " _ " + word.substring(missingIdx + 1)
    val otherLetters = ('A'..'Z').filter { it.toString() != missingChar }.shuffled().take(3).map { it.toString() }
    val opts = (listOf(missingChar) + otherLetters).shuffled()
    return ChoiceQuestionRound(
      promptPs = "په انګلیسي کلمه کې ورک توری بشپړ کړئ:",
      promptEn = "Complete the missing letter!",
      visualText = masked,
      illustrationKey = target.illustrationKey,
      options = opts.map { ChoiceOption(it, it) },
      correctIndex = opts.indexOf(missingChar),
    )
  }

  private fun buildCountRound(level: Int, step: Int): ChoiceQuestionRound {
    val maxCount = (4 + level * 2).coerceAtMost(10)
    val targetCount = ((step + level * 2) % maxCount) + 1
    val icons = listOf("apple", "star", "pomegranate", "flower", "ball")
    val iconKey = icons[step % icons.size]
    val choices = (listOf(targetCount) + (1..10).filter { it != targetCount }.shuffled().take(3)).shuffled()
    return ChoiceQuestionRound(
      promptPs = "څو دانې وینئ؟ وې شمېرئ!",
      promptEn = "Count how many objects you see!",
      countObjectKey = iconKey,
      countObjectTotal = targetCount,
      options = choices.map { n -> ChoiceOption("$n (${CurriculumEnglishAndMath.pashtoNumberWord(n)})", "$n (${CurriculumEnglishAndMath.englishNumberWord(n)})") },
      correctIndex = choices.indexOf(targetCount),
    )
  }

  private fun buildMathRound(level: Int, step: Int): ChoiceQuestionRound {
    val a = ((step + 2) * level).coerceIn(2, 12)
    val b = (step + 1).coerceIn(1, 9)
    val (expr, ans) = when {
      level == 1 -> "$a + $b = ?" to (a + b)
      level == 2 && step % 2 == 1 -> {
        val big = maxOf(a, b) + 3
        "$big - $b = ?" to (big - b)
      }
      level >= 3 -> {
        val x = (step + 2).coerceAtMost(6)
        val y = (level + 1).coerceAtMost(6)
        "$x × $y = ?" to (x * y)
      }
      else -> "$a + $b = ?" to (a + b)
    }
    val distractors = listOf(ans + 1, (ans - 1).coerceAtLeast(0), ans + 2, ans + 3).distinct().filter { it != ans }.take(3)
    val opts = (listOf(ans) + distractors).shuffled()
    return ChoiceQuestionRound(
      promptPs = "د ریاضي پوښتنه حل کړئ:",
      promptEn = "Solve the math puzzle!",
      visualText = expr,
      options = opts.map { ChoiceOption(it.toString(), it.toString()) },
      correctIndex = opts.indexOf(ans),
    )
  }

  private fun buildPictureRound(level: Int, step: Int): ChoiceQuestionRound {
    val pool = CurriculumWorldAndVocab.produce
    val target = pool[(level * 3 + step) % pool.size]
    val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
    val opts = (listOf(target) + distractors).shuffled()
    return ChoiceQuestionRound(
      promptPs = "دا انځور وپېژنئ:",
      promptEn = "What is shown in this picture?",
      illustrationKey = target.illustrationKey,
      options = opts.map { ChoiceOption(it.namePs, it.nameEn) },
      correctIndex = opts.indexOfFirst { it.id == target.id },
    )
  }

  private fun buildEnglishChallengeRound(level: Int, step: Int): ChoiceQuestionRound {
    val pool = CurriculumWorldAndVocab.vocabWords
    val target = pool[(level * 7 + step) % pool.size]
    val distractors = pool.filter { it.id != target.id }.shuffled().take(3)
    val opts = (listOf(target) + distractors).shuffled()
    return ChoiceQuestionRound(
      promptPs = "د «${target.wordPs}» انګلیسي کلمه کومه ده؟",
      promptEn = "Which Pashto word means '${target.wordEn}'?",
      illustrationKey = target.illustrationKey,
      options = opts.map { ChoiceOption(it.wordEn, it.wordPs) },
      correctIndex = opts.indexOfFirst { it.id == target.id },
    )
  }
}
