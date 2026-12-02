package com.example.persistence

import com.example.model.AgeGroup
import com.example.model.AppLanguage
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class AcademyRepository(
  private val dao: ProgressDao,
  private val prefs: UserPreferencesRepository,
) {
  val settingsFlow: Flow<UserSettings> = prefs.settingsFlow
  val completedLessonsFlow: Flow<List<CompletedLessonEntity>> = dao.getCompletedLessons()
  val quizResultsFlow: Flow<List<QuizResultEntity>> = dao.getQuizResults()
  val gameProgressFlow: Flow<List<GameProgressEntity>> = dao.getGameProgress()
  val dailyActivityFlow: Flow<List<DailyActivityEntity>> = dao.getRecentDailyActivity()
  val unlockedBadgesFlow: Flow<List<UnlockedBadgeEntity>> = dao.getUnlockedBadges()

  fun todayKey(): String = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)

  suspend fun setLanguage(language: AppLanguage) = prefs.setLanguage(language)
  suspend fun setDarkMode(enabled: Boolean) = prefs.setDarkMode(enabled)
  suspend fun setAgeGroup(ageGroup: AgeGroup) = prefs.setAgeGroup(ageGroup)
  suspend fun setSoundEnabled(enabled: Boolean) = prefs.setSoundEnabled(enabled)
  suspend fun setMusicEnabled(enabled: Boolean) = prefs.setMusicEnabled(enabled)
  suspend fun setMasterVolume(volume: Float) = prefs.setMasterVolume(volume)
  suspend fun setDailyGoalMinutes(minutes: Int) = prefs.setDailyGoalMinutes(minutes)
  suspend fun setChildProfile(name: String, avatarIndex: Int) = prefs.setChildProfile(name, avatarIndex)
  suspend fun setLastLessonId(lessonId: String) = prefs.setLastLessonId(lessonId)

  suspend fun recordLessonCompleted(lessonId: String, category: String, stars: Int = 3) {
    val now = System.currentTimeMillis()
    dao.upsertLesson(CompletedLessonEntity(lessonId, category, stars, now))
    updateTodayActivity(lessonsDelta = 1, starsDelta = stars, minutesDelta = 3)
    evaluateBadges()
  }

  suspend fun recordQuizResult(
    category: String,
    ageGroup: AgeGroup,
    score: Int,
    total: Int,
  ) {
    val percentage = if (total > 0) (score * 100) / total else 0
    val stars = when {
      percentage >= 90 -> 5
      percentage >= 70 -> 3
      percentage >= 40 -> 2
      else -> 1
    }
    dao.insertQuizResult(
      QuizResultEntity(
        category = category,
        ageGroup = ageGroup.id,
        score = score,
        totalQuestions = total,
        percentage = percentage,
        starsEarned = stars,
        timestamp = System.currentTimeMillis(),
      )
    )
    updateTodayActivity(quizzesDelta = 1, starsDelta = stars, minutesDelta = 3)
    evaluateBadges()
  }

  suspend fun recordGamePlayed(gameId: String, levelReached: Int, score: Int, starsEarned: Int) {
    val existing = dao.getGameProgressById(gameId)
    val updated =
      GameProgressEntity(
        gameId = gameId,
        highestLevel = maxOf(existing?.highestLevel ?: 1, levelReached),
        bestScore = maxOf(existing?.bestScore ?: 0, score),
        starsEarned = (existing?.starsEarned ?: 0) + starsEarned,
        timesPlayed = (existing?.timesPlayed ?: 0) + 1,
        lastPlayedAt = System.currentTimeMillis(),
      )
    dao.upsertGameProgress(updated)
    updateTodayActivity(gamesDelta = 1, starsDelta = starsEarned, minutesDelta = 2)
    evaluateBadges()
  }

  private suspend fun updateTodayActivity(
    lessonsDelta: Int = 0,
    gamesDelta: Int = 0,
    quizzesDelta: Int = 0,
    starsDelta: Int = 0,
    minutesDelta: Int = 0,
  ) {
    val key = todayKey()
    val current = dao.getDailyActivityByDate(key)
    val updated =
      DailyActivityEntity(
        dateKey = key,
        lessonsCount = (current?.lessonsCount ?: 0) + lessonsDelta,
        gamesCount = (current?.gamesCount ?: 0) + gamesDelta,
        quizzesCount = (current?.quizzesCount ?: 0) + quizzesDelta,
        starsEarned = (current?.starsEarned ?: 0) + starsDelta,
        minutesLearned = (current?.minutesLearned ?: 0) + minutesDelta,
      )
    dao.upsertDailyActivity(updated)
  }

  private suspend fun evaluateBadges() {
    val now = System.currentTimeMillis()
    val lessons = dao.getCompletedLessons().first()
    val games = dao.getGameProgress().first()
    val today = dao.getDailyActivityByDate(todayKey())
    val goalMinutes = prefs.settingsFlow.first().dailyGoalMinutes

    if (lessons.isNotEmpty()) {
      dao.insertBadge(UnlockedBadgeEntity("badge_first_lesson", now))
    }
    if (lessons.any { it.category == "pashto_alphabet" || it.category == "english_alphabet" } &&
      lessons.count { it.category == "pashto_alphabet" || it.category == "english_alphabet" } >= 2
    ) {
      dao.insertBadge(UnlockedBadgeEntity("badge_alphabet_master", now))
    }
    if (lessons.any { it.category == "numbers_math" }) {
      dao.insertBadge(UnlockedBadgeEntity("badge_number_champion", now))
    }
    if (lessons.any { it.category == "basic_words" || it.category == "english_alphabet" }) {
      dao.insertBadge(UnlockedBadgeEntity("badge_english_learner", now))
    }
    if (games.size >= 3) {
      dao.insertBadge(UnlockedBadgeEntity("badge_game_master", now))
    }
    if ((today?.minutesLearned ?: 0) >= goalMinutes) {
      dao.insertBadge(UnlockedBadgeEntity("badge_daily_champion", now))
    }
  }

  suspend fun resetAllProgress() {
    dao.clearLessons()
    dao.clearQuizzes()
    dao.clearGames()
    dao.clearDailyActivity()
    dao.clearBadges()
  }
}
