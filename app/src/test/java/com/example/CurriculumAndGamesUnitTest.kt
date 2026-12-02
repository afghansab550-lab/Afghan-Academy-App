package com.example

import com.example.data.AppStrings
import com.example.data.CurriculumEnglishAndMath
import com.example.data.CurriculumPashtoAlphabet
import com.example.data.CurriculumQuizzes
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AgeGroup
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.model.QuizCategoryId
import com.example.model.VocabCategoryId
import com.example.ui.screens.GameContentGenerator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumAndGamesUnitTest {

  @Test
  fun curriculumDatasetsAreCompleteAndValid() {
    assertEquals(44, CurriculumPashtoAlphabet.letters.size)
    assertEquals(26, CurriculumEnglishAndMath.englishLetters.size)
    assertEquals(100, CurriculumEnglishAndMath.numbers1To100.size)
    assertEquals(10, CurriculumWorldAndVocab.colors.size)
    assertEquals(15, CurriculumWorldAndVocab.animals.size)
    assertEquals(10, CurriculumWorldAndVocab.produce.count { it.isFruit })
    assertEquals(8, CurriculumWorldAndVocab.produce.count { !it.isFruit })
    assertEquals(VocabCategoryId.entries.size, CurriculumWorldAndVocab.vocabCategories.size)
    assertEquals(13, CurriculumWorldAndVocab.vocabCategories.size)
    assertEquals(12, CurriculumWorldAndVocab.games.size)
    QuizCategoryId.entries.forEach { cat ->
      assertTrue(CurriculumQuizzes.questionsFor(cat, AgeGroup.AGES_9_12).isNotEmpty())
    }
  }

  @Test
  fun all12GameEnginesProducePlayableContent() {
    GameId.entries.forEach { gameId ->
      when (gameId) {
        GameId.ALPHABET_MATCH, GameId.NUMBER_MATCH, GameId.WORD_MATCH -> {
          val pairs = GameContentGenerator.generateMatchPairs(gameId, level = 1)
          assertTrue(pairs.size >= 4)
        }
        GameId.MEMORY_CARDS -> {
          val deck = GameContentGenerator.generateMemoryDeck(level = 1)
          assertEquals(6, deck.size)
        }
        else -> {
          val rounds = GameContentGenerator.generateChoiceRounds(gameId, level = 1, count = 5)
          assertEquals(5, rounds.size)
          rounds.forEach { round ->
            assertEquals(4, round.options.size)
            assertTrue(round.correctIndex in 0..3)
          }
        }
      }
    }
  }

  @Test
  fun bilingualStringsAndDeveloperCreditArePresent() {
    assertEquals("افغان اکاډمي ته ښه راغلاست!", AppStrings.welcomeMessage(AppLanguage.PASHTO))
    assertEquals("Welcome to Afghan Academy!", AppStrings.welcomeMessage(AppLanguage.ENGLISH))
    assertEquals("ضیاء احمد افغان", AppStrings.developerName(AppLanguage.PASHTO))
    assertEquals("Zia Ahmad Afghan", AppStrings.developerName(AppLanguage.ENGLISH))
  }

  @Test
  fun bilingualNumbersMapCorrectlyFrom1To100() {
    assertEquals("One", CurriculumEnglishAndMath.englishNumberWord(1))
    assertEquals("یو", CurriculumEnglishAndMath.pashtoNumberWord(1))
    assertEquals("Twenty-five", CurriculumEnglishAndMath.englishNumberWord(25))
    assertEquals("One Hundred", CurriculumEnglishAndMath.englishNumberWord(100))
    assertEquals("سل", CurriculumEnglishAndMath.pashtoNumberWord(100))
  }
}
