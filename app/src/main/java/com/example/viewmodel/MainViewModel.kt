package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundManager
import com.example.model.AgeGroup
import com.example.model.AppLanguage
import com.example.persistence.AcademyRepository
import com.example.persistence.AppDatabase
import com.example.persistence.CompletedLessonEntity
import com.example.persistence.DailyActivityEntity
import com.example.persistence.GameProgressEntity
import com.example.persistence.QuizResultEntity
import com.example.persistence.UnlockedBadgeEntity
import com.example.persistence.UserPreferencesRepository
import com.example.persistence.UserSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AcademyUiState(
  val settings: UserSettings = UserSettings(),
  val completedLessons: List<CompletedLessonEntity> = emptyList(),
  val quizResults: List<QuizResultEntity> = emptyList(),
  val gameProgress: List<GameProgressEntity> = emptyList(),
  val dailyActivity: List<DailyActivityEntity> = emptyList(),
  val unlockedBadges: List<UnlockedBadgeEntity> = emptyList(),
  val pashtoTtsAvailable: Boolean = false,
  val englishTtsAvailable: Boolean = false,
) {
  val totalStars: Int
    get() =
      completedLessons.sumOf { it.starsEarned } +
        quizResults.sumOf { it.starsEarned } +
        gameProgress.sumOf { it.starsEarned }

  val todayMinutes: Int
    get() {
      val today = java.time.LocalDate.now().toString()
      return dailyActivity.firstOrNull { it.dateKey == today }?.minutesLearned ?: 0
    }

  val overallProgressPercent: Int
    get() {
      val targetItems = 14 // 7 lesson categories + 7 milestone games/quizzes
      val achieved =
        (completedLessons.map { it.category }.distinct().size +
          gameProgress.size.coerceAtMost(5) +
          quizResults.map { it.category }.distinct().size.coerceAtMost(2))
      return ((achieved * 100) / targetItems).coerceIn(0, 100)
    }
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
  private val db = AppDatabase.getInstance(application)
  private val prefs = UserPreferencesRepository(application)
  private val repository = AcademyRepository(db.progressDao(), prefs)
  val soundManager = SoundManager(application)

  private val progressFlow =
    combine(
      repository.completedLessonsFlow,
      repository.quizResultsFlow,
      repository.gameProgressFlow,
      repository.dailyActivityFlow,
      repository.unlockedBadgesFlow,
    ) { lessons, quizzes, games, daily, badges ->
      ProgressBundle(lessons, quizzes, games, daily, badges)
    }

  init {
    viewModelScope.launch {
      repository.settingsFlow.collect { settings ->
        soundManager.updateAudioSettings(
          sound = settings.soundEnabled,
          music = settings.musicEnabled,
          volume = settings.masterVolume,
        )
      }
    }
  }

  val uiState: StateFlow<AcademyUiState> =
    combine(
      repository.settingsFlow,
      progressFlow,
      soundManager.pashtoTtsAvailable,
      soundManager.englishTtsAvailable,
    ) { settings, progress, psTts, enTts ->
      AcademyUiState(
        settings = settings,
        completedLessons = progress.lessons,
        quizResults = progress.quizzes,
        gameProgress = progress.games,
        dailyActivity = progress.daily,
        unlockedBadges = progress.badges,
        pashtoTtsAvailable = psTts,
        englishTtsAvailable = enTts,
      )
    }.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5000),
      initialValue = AcademyUiState(),
    )

  fun toggleLanguage() {
    viewModelScope.launch {
      val next =
        if (uiState.value.settings.language == AppLanguage.PASHTO) AppLanguage.ENGLISH
        else AppLanguage.PASHTO
      repository.setLanguage(next)
      soundManager.playTapSound()
    }
  }

  fun setLanguage(language: AppLanguage) {
    viewModelScope.launch {
      repository.setLanguage(language)
      soundManager.playTapSound()
    }
  }

  fun setDarkMode(enabled: Boolean) {
    viewModelScope.launch { repository.setDarkMode(enabled) }
  }

  fun setAgeGroup(ageGroup: AgeGroup) {
    viewModelScope.launch { repository.setAgeGroup(ageGroup) }
  }

  fun setSoundEnabled(enabled: Boolean) {
    viewModelScope.launch { repository.setSoundEnabled(enabled) }
  }

  fun setMusicEnabled(enabled: Boolean) {
    viewModelScope.launch { repository.setMusicEnabled(enabled) }
  }

  fun setMasterVolume(volume: Float) {
    viewModelScope.launch { repository.setMasterVolume(volume) }
  }

  fun setDailyGoalMinutes(minutes: Int) {
    viewModelScope.launch { repository.setDailyGoalMinutes(minutes) }
  }

  fun setChildProfile(name: String, avatarIndex: Int) {
    viewModelScope.launch { repository.setChildProfile(name, avatarIndex) }
  }

  fun setLastLessonId(lessonId: String) {
    viewModelScope.launch { repository.setLastLessonId(lessonId) }
  }

  fun recordLessonCompleted(lessonId: String, category: String, stars: Int = 3) {
    viewModelScope.launch {
      repository.recordLessonCompleted(lessonId, category, stars)
      soundManager.playCelebrationSound()
    }
  }

  fun recordQuizResult(category: String, ageGroup: AgeGroup, score: Int, total: Int) {
    viewModelScope.launch {
      repository.recordQuizResult(category, ageGroup, score, total)
    }
  }

  fun recordGamePlayed(gameId: String, level: Int, score: Int, stars: Int) {
    viewModelScope.launch {
      repository.recordGamePlayed(gameId, level, score, stars)
    }
  }

  fun resetAllProgress() {
    viewModelScope.launch {
      repository.resetAllProgress()
      soundManager.playTapSound()
    }
  }

  override fun onCleared() {
    soundManager.shutdown()
    super.onCleared()
  }

  private data class ProgressBundle(
    val lessons: List<CompletedLessonEntity>,
    val quizzes: List<QuizResultEntity>,
    val games: List<GameProgressEntity>,
    val daily: List<DailyActivityEntity>,
    val badges: List<UnlockedBadgeEntity>,
  )
}
