package com.example.ui.screens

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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.model.LearnCategoryId
import com.example.ui.components.CandyCard
import com.example.ui.components.CartoonIllustration
import com.example.ui.components.StarCounterPill
import com.example.viewmodel.AcademyUiState

private data class LearnCategoryUi(
  val id: LearnCategoryId,
  val dbKey: String,
  val titlePs: String,
  val titleEn: String,
  val subPs: String,
  val subEn: String,
  val ageHintPs: String,
  val ageHintEn: String,
  val color: Color,
  val illustrationKey: String,
)

@Composable
fun LearnHubScreen(
  uiState: AcademyUiState,
  onOpenCategory: (LearnCategoryId) -> Unit,
) {
  val lang = uiState.settings.language
  val ageGroup = uiState.settings.ageGroup

  val categories =
    listOf(
      LearnCategoryUi(LearnCategoryId.PASHTO_ALPHABET, "pashto_alphabet", "پښتو الفبا", "Pashto Alphabet", "۴۴ توري، مثالونه او لوبې", "All 44 Pashto letters with examples", "د ټولو عمرونو لپاره", "All Ages", Color(0xFF1E88E5), "book"),
      LearnCategoryUi(LearnCategoryId.ENGLISH_ALPHABET, "english_alphabet", "انګلیسي الفبا", "English Alphabet", "له A تر Z توري او سندره", "Letters A–Z, phonics & ABC song", "د ټولو عمرونو لپاره", "All Ages", Color(0xFF43A047), "apple"),
      LearnCategoryUi(LearnCategoryId.NUMBERS_MATH, "numbers_math", "شمېرې او ریاضي", "Numbers & Math", "۱–۱۰۰، شمېرل، +، -، ×، ÷", "1–100, visual counting & math ops", "د عمر کچه: ${ageGroup.rangeLabelPs}", ageGroup.rangeLabelEn, Color(0xFFFB8C00), "abacus"),
      LearnCategoryUi(LearnCategoryId.COLORS, "colors", "رنګونه", "Colors", "۱۰ رنګونه او پېژندنې لوبه", "10 bright colors & recognition", "عمر ۳–۸ کاله", "Ages 3–8", Color(0xFFE53935), "flower"),
      LearnCategoryUi(LearnCategoryId.ANIMALS, "animals", "حیوانات", "Animals", "۱۵ حیوانات، انځور او غږ", "15 animals with sounds & facts", "عمر ۳–۱۲ کاله", "Ages 3–12", Color(0xFF8E24AA), "lion"),
      LearnCategoryUi(LearnCategoryId.FRUITS_VEGETABLES, "fruits_vegetables", "مېوې او سابه", "Fruits & Vegetables", "۱۰ مېوې او ۸ سابه", "10 fruits & 8 healthy vegetables", "عمر ۳–۱۲ کاله", "Ages 3–12", Color(0xFF00897B), "pomegranate"),
      LearnCategoryUi(LearnCategoryId.BASIC_WORDS, "basic_words", "ورځنۍ کلمې او انګلیسي", "Everyday Words & English", "۱۳ موضوعګانې او خبرې اترې", "13 categories & daily conversation", "عمر ۶–۱۲ کاله", "Ages 6–12", Color(0xFF3949AB), "school"),
    )

  LazyColumn(
    modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column {
          Text(
            text = AppStrings.navLearn(lang),
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = if (lang == AppLanguage.PASHTO) "${ageGroup.labelPs} (${ageGroup.rangeLabelPs})" else "${ageGroup.labelEn} (${ageGroup.rangeLabelEn})",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
          )
        }
        StarCounterPill(stars = uiState.totalStars)
      }
    }

    items(categories) { cat ->
      val doneCount = uiState.completedLessons.count { it.category == cat.dbKey }
      CandyCard(
        modifier = Modifier.fillMaxWidth().testTag("learn_cat_${cat.dbKey}"),
        containerColor = MaterialTheme.colorScheme.surface,
        bevelColor = cat.color.copy(alpha = 0.25f),
        onClick = { onOpenCategory(cat.id) },
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Box(
            modifier = Modifier.size(66.dp).clip(CircleShape).background(cat.color.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center,
          ) {
            CartoonIllustration(key = cat.illustrationKey, size = 48.dp)
          }
          Spacer(Modifier.width(14.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = if (lang == AppLanguage.PASHTO) cat.titlePs else cat.titleEn,
              style = MaterialTheme.typography.titleLarge,
              fontWeight = FontWeight.ExtraBold,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(Modifier.height(2.dp))
            Text(
              text = if (lang == AppLanguage.PASHTO) cat.subPs else cat.subEn,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              Surface(shape = RoundedCornerShape(50), color = cat.color.copy(alpha = 0.14f)) {
                Text(
                  text = if (lang == AppLanguage.PASHTO) cat.ageHintPs else cat.ageHintEn,
                  style = MaterialTheme.typography.labelSmall,
                  color = cat.color,
                  modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                )
              }
              if (doneCount > 0) {
                Surface(shape = RoundedCornerShape(50), color = Color(0xFFD7F5DC)) {
                  Text(
                    text = "✓ $doneCount",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF1B5E20),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                  )
                }
              }
            }
          }
          Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = cat.color,
          )
        }
      }
    }
  }
}
