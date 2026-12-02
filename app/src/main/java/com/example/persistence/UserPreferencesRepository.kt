package com.example.persistence

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AgeGroup
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "afghan_academy_prefs")

data class UserSettings(
  val language: AppLanguage = AppLanguage.PASHTO,
  val darkMode: Boolean = false,
  val ageGroup: AgeGroup = AgeGroup.AGES_6_8,
  val soundEnabled: Boolean = true,
  val musicEnabled: Boolean = true,
  val masterVolume: Float = 0.8f,
  val dailyGoalMinutes: Int = 15,
  val childName: String = "پوهان",
  val avatarIndex: Int = 0,
  val lastLessonId: String = "pashto_alphabet",
)

class UserPreferencesRepository(private val context: Context) {
  private object Keys {
    val LANGUAGE = stringPreferencesKey("language")
    val DARK_MODE = booleanPreferencesKey("dark_mode")
    val AGE_GROUP = stringPreferencesKey("age_group")
    val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    val MUSIC_ENABLED = booleanPreferencesKey("music_enabled")
    val MASTER_VOLUME = floatPreferencesKey("master_volume")
    val DAILY_GOAL_MINUTES = intPreferencesKey("daily_goal_minutes")
    val CHILD_NAME = stringPreferencesKey("child_name")
    val AVATAR_INDEX = intPreferencesKey("avatar_index")
    val LAST_LESSON_ID = stringPreferencesKey("last_lesson_id")
  }

  val settingsFlow: Flow<UserSettings> =
    context.dataStore.data.map { prefs ->
      val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.PASHTO.code
      val language = if (langCode == AppLanguage.ENGLISH.code) AppLanguage.ENGLISH else AppLanguage.PASHTO
      val ageId = prefs[Keys.AGE_GROUP] ?: AgeGroup.AGES_6_8.id
      val ageGroup = AgeGroup.entries.firstOrNull { it.id == ageId } ?: AgeGroup.AGES_6_8
      UserSettings(
        language = language,
        darkMode = prefs[Keys.DARK_MODE] ?: false,
        ageGroup = ageGroup,
        soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
        musicEnabled = prefs[Keys.MUSIC_ENABLED] ?: true,
        masterVolume = (prefs[Keys.MASTER_VOLUME] ?: 0.8f).coerceIn(0f, 1f),
        dailyGoalMinutes = prefs[Keys.DAILY_GOAL_MINUTES] ?: 15,
        childName = prefs[Keys.CHILD_NAME] ?: if (language == AppLanguage.PASHTO) "پوهان" else "Learner",
        avatarIndex = (prefs[Keys.AVATAR_INDEX] ?: 0).coerceIn(0, 5),
        lastLessonId = prefs[Keys.LAST_LESSON_ID] ?: "pashto_alphabet",
      )
    }

  suspend fun setLanguage(language: AppLanguage) {
    context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
  }

  suspend fun setDarkMode(enabled: Boolean) {
    context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
  }

  suspend fun setAgeGroup(ageGroup: AgeGroup) {
    context.dataStore.edit { it[Keys.AGE_GROUP] = ageGroup.id }
  }

  suspend fun setSoundEnabled(enabled: Boolean) {
    context.dataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
  }

  suspend fun setMusicEnabled(enabled: Boolean) {
    context.dataStore.edit { it[Keys.MUSIC_ENABLED] = enabled }
  }

  suspend fun setMasterVolume(volume: Float) {
    context.dataStore.edit { it[Keys.MASTER_VOLUME] = volume.coerceIn(0f, 1f) }
  }

  suspend fun setDailyGoalMinutes(minutes: Int) {
    context.dataStore.edit { it[Keys.DAILY_GOAL_MINUTES] = minutes }
  }

  suspend fun setChildProfile(name: String, avatarIndex: Int) {
    context.dataStore.edit {
      it[Keys.CHILD_NAME] = name.trim().ifEmpty { "پوهان" }
      it[Keys.AVATAR_INDEX] = avatarIndex.coerceIn(0, 5)
    }
  }

  suspend fun setLastLessonId(lessonId: String) {
    context.dataStore.edit { it[Keys.LAST_LESSON_ID] = lessonId }
  }
}
