package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.model.LearnCategoryId
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.ChildAvatarBadge
import com.example.ui.components.LanguageSwitchPill
import com.example.ui.components.StarCounterPill
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.ui.theme.AcademyYellow
import com.example.viewmodel.AcademyUiState

@Composable
fun HomeScreen(
  uiState: AcademyUiState,
  onToggleLanguage: () -> Unit,
  onContinueLearning: (String) -> Unit,
  onOpenLessonCategory: (LearnCategoryId) -> Unit,
  onOpenGame: (GameId) -> Unit,
  onOpenGamesHub: () -> Unit,
  onOpenDailyChallenge: () -> Unit,
  onOpenProgress: () -> Unit,
  onOpenProfile: () -> Unit,
  onOpenSettings: () -> Unit,
  onOpenAbout: () -> Unit,
) {
  val lang = uiState.settings.language
  val goalMinutes = uiState.settings.dailyGoalMinutes.coerceAtLeast(5)
  val todayMinutes = uiState.todayMinutes
  val goalProgress = (todayMinutes.toFloat() / goalMinutes.toFloat()).coerceIn(0f, 1f)

  val featuredLessons =
    listOf(
      FeaturedLessonTile(LearnCategoryId.PASHTO_ALPHABET, AppStrings.pashtoAlphabet(lang), AppStrings.pashtoAlphabetSub(lang), Color(0xFF1E88E5), "book"),
      FeaturedLessonTile(LearnCategoryId.ENGLISH_ALPHABET, AppStrings.englishAlphabet(lang), AppStrings.englishAlphabetSub(lang), Color(0xFF43A047), "apple"),
      FeaturedLessonTile(LearnCategoryId.NUMBERS_MATH, AppStrings.numbersAndMath(lang), AppStrings.numbersAndMathSub(lang), Color(0xFFFB8C00), "abacus"),
      FeaturedLessonTile(LearnCategoryId.COLORS, AppStrings.colorsTitle(lang), AppStrings.colorsSub(lang), Color(0xFFE53935), "flower"),
      FeaturedLessonTile(LearnCategoryId.ANIMALS, AppStrings.animalsTitle(lang), AppStrings.animalsSub(lang), Color(0xFF8E24AA), "lion"),
      FeaturedLessonTile(LearnCategoryId.FRUITS_VEGETABLES, AppStrings.fruitsAndVegTitle(lang), AppStrings.fruitsAndVegSub(lang), Color(0xFF00897B), "pomegranate"),
      FeaturedLessonTile(LearnCategoryId.BASIC_WORDS, AppStrings.everydayEnglishTitle(lang), AppStrings.everydayEnglishSub(lang), Color(0xFF3949AB), "school"),
    )

  LazyColumn(
    modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // 1. Top Header with Logo, Profile Avatar, Language Switch, Settings & About
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier =
            Modifier.weight(1f)
              .clip(RoundedCornerShape(16.dp))
              .clickable(onClick = onOpenProfile)
              .padding(4.dp)
              .testTag("home_profile_button"),
        ) {
          ChildAvatarBadge(avatarIndex = uiState.settings.avatarIndex, sizeDp = 48)
          Spacer(Modifier.width(10.dp))
          Column {
            Text(
              text = AppStrings.appName(lang),
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.primary,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Text(
              text = uiState.settings.childName,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              maxLines = 1,
            )
          }
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          LanguageSwitchPill(currentLanguage = lang, onToggle = onToggleLanguage)
          IconButton(
            onClick = onOpenSettings,
            modifier = Modifier.size(48.dp).testTag("home_settings_button"),
          ) {
            Icon(Icons.Filled.Settings, contentDescription = AppStrings.navSettings(lang))
          }
          IconButton(
            onClick = onOpenAbout,
            modifier = Modifier.size(48.dp).testTag("home_about_button"),
          ) {
            Icon(Icons.Filled.Info, contentDescription = AppStrings.navAbout(lang))
          }
        }
      }
    }

    // 2. Hero Banner + Welcome Message + Mascot + Continue Learning
    item {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
              Brush.linearGradient(listOf(AcademySkyBlue, Color(0xFF3949AB), AcademyPurple))
            )
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_hero_academy),
          contentDescription = null,
          contentScale = ContentScale.Crop,
          alpha = 0.25f,
          modifier = Modifier.matchParentSize(),
        )
        Column(modifier = Modifier.padding(20.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Column(modifier = Modifier.weight(1f)) {
              Text(
                text = AppStrings.welcomeMessage(lang),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
              )
              Spacer(Modifier.height(6.dp))
              Text(
                text = AppStrings.tagline(lang),
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFFFFF59D),
              )
            }
            Spacer(Modifier.width(12.dp))
            Surface(
              shape = CircleShape,
              color = Color.White,
              shadowElevation = 6.dp,
              modifier = Modifier.size(76.dp),
            ) {
              Image(
                painter = painterResource(id = R.drawable.img_mascot_scholar),
                contentDescription = "Scholar Owl Mascot",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
              )
            }
          }

          Spacer(Modifier.height(16.dp))

          Button(
            onClick = { onContinueLearning(uiState.settings.lastLessonId) },
            colors = ButtonDefaults.buttonColors(containerColor = AcademyYellow, contentColor = Color(0xFF3E2723)),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("continue_learning_button"),
          ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(
              text = AppStrings.continueLearning(lang),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.ExtraBold,
            )
          }
        }
      }
    }

    // 3. Daily Learning Goal & Stars / Progress Row
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        CandyCard(
          modifier = Modifier.weight(1f).testTag("daily_goal_card"),
          containerColor = MaterialTheme.colorScheme.surface,
          onClick = onOpenProgress,
        ) {
          Text(
            text = AppStrings.dailyGoal(lang),
            style = MaterialTheme.typography.titleMedium,
            color = AcademyGreen,
          )
          Spacer(Modifier.height(6.dp))
          Text(
            text = AppStrings.minutesToday(lang, todayMinutes, goalMinutes),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Spacer(Modifier.height(8.dp))
          LinearProgressIndicator(
            progress = { goalProgress },
            modifier = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(50)),
            color = AcademyGreen,
            trackColor = AcademyGreen.copy(alpha = 0.18f),
          )
        }

        CandyCard(
          modifier = Modifier.weight(1f).testTag("stars_rewards_card"),
          containerColor = Color(0xFFFFF8E1),
          onClick = onOpenProgress,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(
              text = AppStrings.starsAndRewards(lang),
              style = MaterialTheme.typography.titleMedium,
              color = Color(0xFF8D5400),
              modifier = Modifier.weight(1f),
            )
            StarCounterPill(stars = uiState.totalStars)
          }
          Spacer(Modifier.height(8.dp))
          Text(
            text = "${AppStrings.learningProgress(lang)}: ${uiState.overallProgressPercent}%",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF6D4C41),
          )
        }
      }
    }

    // 4. Daily Challenge Card
    item {
      CandyCard(
        modifier = Modifier.fillMaxWidth().testTag("daily_challenge_card"),
        containerColor = Color(0xFFFFE0B2),
        bevelColor = Color(0xFFEF6C00).copy(alpha = 0.35f),
        onClick = onOpenDailyChallenge,
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Surface(
              shape = CircleShape,
              color = AcademyOrange,
              modifier = Modifier.size(52.dp),
            ) {
              Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Bolt, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
              }
            }
            Spacer(Modifier.width(12.dp))
            Column {
              Text(
                text = AppStrings.dailyChallenge(lang),
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF5D2600),
                fontWeight = FontWeight.ExtraBold,
              )
              Text(
                text = AppStrings.dailyChallengeSub(lang),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF793E00),
              )
            }
          }
          Icon(Icons.Filled.Star, contentDescription = null, tint = AcademyOrange, modifier = Modifier.size(28.dp))
        }
      }
    }

    // 5. Featured Lessons Horizontal Carousel
    item {
      SectionHeaderRow(
        title = AppStrings.featuredLessons(lang),
        actionLabel = AppStrings.viewAll(lang),
        onAction = { onOpenLessonCategory(LearnCategoryId.PASHTO_ALPHABET) },
      )
      Spacer(Modifier.height(8.dp))
      LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(featuredLessons) { tile ->
          CandyCard(
            modifier = Modifier.width(164.dp).testTag("home_lesson_${tile.id.name.lowercase()}"),
            containerColor = tile.color,
            bevelColor = Color(0x33000000),
            onClick = { onOpenLessonCategory(tile.id) },
          ) {
            Box(
              modifier = Modifier.size(60.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.92f)),
              contentAlignment = Alignment.Center,
            ) {
              CartoonIllustration(key = tile.iconKey, size = 46.dp)
            }
            Spacer(Modifier.height(10.dp))
            Text(
              text = tile.title,
              style = MaterialTheme.typography.titleMedium,
              color = Color.White,
              fontWeight = FontWeight.Bold,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Text(
              text = tile.subtitle,
              style = MaterialTheme.typography.bodyMedium,
              color = Color.White.copy(alpha = 0.9f),
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
    }

    // 6. Educational Games Strip
    item {
      SectionHeaderRow(
        title = AppStrings.educationalGames(lang),
        actionLabel = AppStrings.viewAll(lang),
        onAction = onOpenGamesHub,
      )
      Spacer(Modifier.height(8.dp))
      LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(CurriculumWorldAndVocab.games.take(6)) { game ->
          CandyCard(
            modifier = Modifier.width(168.dp).testTag("home_game_${game.gameId.id}"),
            containerColor = MaterialTheme.colorScheme.surface,
            onClick = { onOpenGame(game.gameId) },
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Surface(
                shape = CircleShape,
                color = Color(game.accentColor).copy(alpha = 0.16f),
                modifier = Modifier.size(46.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  CartoonIllustration(key = game.illustrationKey, size = 34.dp)
                }
              }
              Spacer(Modifier.width(8.dp))
              Icon(Icons.Filled.SportsEsports, contentDescription = null, tint = Color(game.accentColor))
            }
            Spacer(Modifier.height(10.dp))
            Text(
              text = if (lang == AppLanguage.PASHTO) game.titlePs else game.titleEn,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 2,
              overflow = TextOverflow.Ellipsis,
            )
          }
        }
      }
      Spacer(Modifier.height(12.dp))
    }
  }
}

@Composable
private fun SectionHeaderRow(title: String, actionLabel: String, onAction: () -> Unit) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleLarge,
      fontWeight = FontWeight.ExtraBold,
      color = MaterialTheme.colorScheme.onBackground,
    )
    Text(
      text = actionLabel,
      style = MaterialTheme.typography.labelLarge,
      color = MaterialTheme.colorScheme.primary,
      modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable(onClick = onAction).padding(horizontal = 10.dp, vertical = 6.dp),
    )
  }
}

private data class FeaturedLessonTile(
  val id: LearnCategoryId,
  val title: String,
  val subtitle: String,
  val color: Color,
  val iconKey: String,
)
