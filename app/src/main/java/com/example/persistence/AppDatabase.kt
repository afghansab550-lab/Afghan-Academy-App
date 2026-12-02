package com.example.persistence

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "completed_lessons")
data class CompletedLessonEntity(
  @PrimaryKey val lessonId: String,
  val category: String,
  val starsEarned: Int,
  val completedAt: Long,
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
  @PrimaryKey(autoGenerate = true) val id: Int = 0,
  val category: String,
  val ageGroup: String,
  val score: Int,
  val totalQuestions: Int,
  val percentage: Int,
  val starsEarned: Int,
  val timestamp: Long,
)

@Entity(tableName = "game_progress")
data class GameProgressEntity(
  @PrimaryKey val gameId: String,
  val highestLevel: Int,
  val bestScore: Int,
  val starsEarned: Int,
  val timesPlayed: Int,
  val lastPlayedAt: Long,
)

@Entity(tableName = "daily_activity")
data class DailyActivityEntity(
  @PrimaryKey val dateKey: String,
  val lessonsCount: Int,
  val gamesCount: Int,
  val quizzesCount: Int,
  val starsEarned: Int,
  val minutesLearned: Int,
)

@Entity(tableName = "unlocked_badges")
data class UnlockedBadgeEntity(
  @PrimaryKey val badgeId: String,
  val unlockedAt: Long,
)

@Dao
interface ProgressDao {
  @Query("SELECT * FROM completed_lessons ORDER BY completedAt DESC")
  fun getCompletedLessons(): Flow<List<CompletedLessonEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertLesson(lesson: CompletedLessonEntity)

  @Query("SELECT * FROM quiz_results ORDER BY timestamp DESC")
  fun getQuizResults(): Flow<List<QuizResultEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertQuizResult(result: QuizResultEntity)

  @Query("SELECT * FROM game_progress ORDER BY lastPlayedAt DESC")
  fun getGameProgress(): Flow<List<GameProgressEntity>>

  @Query("SELECT * FROM game_progress WHERE gameId = :gameId LIMIT 1")
  suspend fun getGameProgressById(gameId: String): GameProgressEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertGameProgress(game: GameProgressEntity)

  @Query("SELECT * FROM daily_activity ORDER BY dateKey DESC LIMIT 14")
  fun getRecentDailyActivity(): Flow<List<DailyActivityEntity>>

  @Query("SELECT * FROM daily_activity WHERE dateKey = :dateKey LIMIT 1")
  suspend fun getDailyActivityByDate(dateKey: String): DailyActivityEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertDailyActivity(activity: DailyActivityEntity)

  @Query("SELECT * FROM unlocked_badges ORDER BY unlockedAt DESC")
  fun getUnlockedBadges(): Flow<List<UnlockedBadgeEntity>>

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertBadge(badge: UnlockedBadgeEntity)

  @Query("DELETE FROM completed_lessons")
  suspend fun clearLessons()

  @Query("DELETE FROM quiz_results")
  suspend fun clearQuizzes()

  @Query("DELETE FROM game_progress")
  suspend fun clearGames()

  @Query("DELETE FROM daily_activity")
  suspend fun clearDailyActivity()

  @Query("DELETE FROM unlocked_badges")
  suspend fun clearBadges()
}

@Database(
  entities = [
    CompletedLessonEntity::class,
    QuizResultEntity::class,
    GameProgressEntity::class,
    DailyActivityEntity::class,
    UnlockedBadgeEntity::class,
  ],
  version = 1,
  exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
  abstract fun progressDao(): ProgressDao

  companion object {
    @Volatile private var INSTANCE: AppDatabase? = null

    fun getInstance(context: Context): AppDatabase {
      return INSTANCE
        ?: synchronized(this) {
          val instance =
            Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "afghan_academy.db",
              )
              .build()
          INSTANCE = instance
          instance
        }
    }
  }
}
