package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.data.CurriculumWorldAndVocab
import com.example.model.AppLanguage
import com.example.model.GameId
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.StarCounterPill
import com.example.ui.theme.AcademyPurple
import com.example.ui.theme.AcademySkyBlue
import com.example.ui.theme.AcademyYellow
import com.example.viewmodel.AcademyUiState

@Composable
fun GamesHubScreen(
  uiState: AcademyUiState,
  onOpenGame: (GameId) -> Unit,
) {
  val lang = uiState.settings.language
  val games = CurriculumWorldAndVocab.games

  LazyColumn(
    modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = AppStrings.educationalGames(lang),
          style = MaterialTheme.typography.headlineLarge,
          fontWeight = FontWeight.ExtraBold,
        )
        StarCounterPill(stars = uiState.totalStars)
      }
    }

    item {
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(132.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.horizontalGradient(listOf(AcademyPurple, AcademySkyBlue)))
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_games_banner),
          contentDescription = null,
          contentScale = ContentScale.Crop,
          alpha = 0.35f,
          modifier = Modifier.matchParentSize(),
        )
        Column(
          modifier = Modifier.fillMaxSize().padding(18.dp),
          verticalArrangement = Arrangement.Center,
        ) {
          Text(
            text = AppStrings.t(lang, "۱۲ په زړه پورې لوبې!", "12 Fun Learning Games!"),
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
          )
          Spacer(Modifier.height(4.dp))
          Text(
            text = AppStrings.t(lang, "لوبې وکړئ، کچې خلاصې کړئ او ستوري وګټئ", "Play, level up, and earn bonus stars!"),
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFFFFF59D),
          )
        }
      }
    }

    items(games) { game ->
      val saved = uiState.gameProgress.firstOrNull { it.gameId == game.gameId.id }
      val accent = Color(game.accentColor)
      CandyCard(
        modifier = Modifier.fillMaxWidth().testTag("game_card_${game.gameId.id}"),
        containerColor = MaterialTheme.colorScheme.surface,
        bevelColor = accent.copy(alpha = 0.24f),
        onClick = { onOpenGame(game.gameId) },
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Box(
            modifier = Modifier.size(64.dp).clip(CircleShape).background(accent.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center,
          ) {
            CartoonIllustration(key = game.illustrationKey, size = 48.dp)
          }
          Spacer(Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (lang == AppLanguage.PASHTO) game.titlePs else game.titleEn,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
            )
            Text(
              text = if (lang == AppLanguage.PASHTO) game.descriptionPs else game.descriptionEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (saved != null) {
              Spacer(Modifier.height(6.dp))
              Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(50), color = accent.copy(alpha = 0.14f)) {
                  Text(
                    text = "${AppStrings.level(lang, saved.highestLevel)} • ${AppStrings.scoreLabel(lang)}: ${saved.bestScore}",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                  )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                  Icon(Icons.Filled.Star, contentDescription = null, tint = AcademyYellow, modifier = Modifier.size(16.dp))
                  Text(" ${saved.starsEarned}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
              }
            }
          }
          Spacer(Modifier.width(8.dp))
          Button(
            onClick = { onOpenGame(game.gameId) },
            colors = ButtonDefaults.buttonColors(containerColor = accent),
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
          ) {
            Icon(Icons.Filled.PlayArrow, contentDescription = AppStrings.play(lang), tint = Color.White)
          }
        }
      }
    }
  }
}
