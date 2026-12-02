package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.ui.theme.AcademyYellow

/**
 * Playful 3D-style toy card with tactile bottom bevel lip and spring press bounce.
 */
@Composable
fun CandyCard(
  modifier: Modifier = Modifier,
  containerColor: Color = MaterialTheme.colorScheme.surface,
  bevelColor: Color = Color(0x22000000),
  onClick: (() -> Unit)? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  val interactionSource = remember { MutableInteractionSource() }
  val isPressed by interactionSource.collectIsPressedAsState()
  val scale by
    animateFloatAsState(
      targetValue = if (isPressed && onClick != null) 0.96f else 1f,
      animationSpec = spring(dampingRatio = 0.6f, stiffness = 450f),
      label = "card_scale",
    )

  val shape = RoundedCornerShape(24.dp)
  Box(
    modifier =
      modifier
        .scale(scale)
        .clip(shape)
        .background(bevelColor)
        .padding(bottom = 5.dp)
        .clip(shape)
        .background(containerColor)
        .then(
          if (onClick != null) {
            Modifier.clickable(
              interactionSource = interactionSource,
              indication = null,
              onClick = onClick,
            )
          } else Modifier
        )
  ) {
    Column(modifier = Modifier.padding(16.dp), content = content)
  }
}

@Composable
fun AcademySubTopBar(
  title: String,
  language: AppLanguage,
  starsCount: Int,
  onBack: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
      IconButton(
        onClick = onBack,
        modifier =
          Modifier.minimumInteractiveComponentSize()
            .size(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .testTag("back_button"),
      ) {
        Icon(
          imageVector = Icons.AutoMirrored.Filled.ArrowBack,
          contentDescription = AppStrings.back(language),
          tint = MaterialTheme.colorScheme.onSurface,
        )
      }
      Spacer(Modifier.width(12.dp))
      Text(
        text = title,
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
    StarCounterPill(stars = starsCount)
  }
}

@Composable
fun StarCounterPill(stars: Int, modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(50),
    color = Color(0xFFFFF3C4),
    tonalElevation = 2.dp,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Icon(
        imageVector = Icons.Filled.Star,
        contentDescription = null,
        tint = AcademyYellow,
        modifier = Modifier.size(20.dp),
      )
      Spacer(Modifier.width(4.dp))
      Text(
        text = stars.toString(),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = Color(0xFF7A4E00),
      )
    }
  }
}

@Composable
fun SpeakerActionButton(
  label: String,
  onClick: () -> Unit,
  accentColor: Color = MaterialTheme.colorScheme.primary,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier.minimumInteractiveComponentSize().clip(RoundedCornerShape(50)).clickable(onClick = onClick),
    shape = RoundedCornerShape(50),
    color = accentColor,
    shadowElevation = 3.dp,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.Center,
    ) {
      Icon(
        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
        contentDescription = label,
        tint = Color.White,
        modifier = Modifier.size(22.dp),
      )
      Spacer(Modifier.width(8.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = Color.White,
      )
    }
  }
}

@Composable
fun LanguageSwitchPill(
  currentLanguage: AppLanguage,
  onToggle: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier =
      modifier
        .minimumInteractiveComponentSize()
        .clip(RoundedCornerShape(50))
        .border(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), RoundedCornerShape(50))
        .clickable(onClick = onToggle)
        .testTag("language_switch_button"),
    shape = RoundedCornerShape(50),
    color = MaterialTheme.colorScheme.surface,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = if (currentLanguage == AppLanguage.PASHTO) "پښتو / EN" else "EN / پښتو",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold,
      )
    }
  }
}

@Composable
fun ChildAvatarBadge(
  avatarIndex: Int,
  modifier: Modifier = Modifier,
  sizeDp: Int = 56,
) {
  val keys = listOf("lion", "rabbit", "bird", "cat", "panda_bear".let { "bear" }, "elephant")
  val bgs = listOf(Color(0xFFFFECB3), Color(0xFFF8BBD0), Color(0xFFB3E5FC), Color(0xFFFFCCBC), Color(0xFFD7CCC8), Color(0xFFC8E6C9))
  val safeIdx = avatarIndex.coerceIn(0, keys.lastIndex)
  Box(
    modifier =
      modifier
        .size(sizeDp.dp)
        .clip(CircleShape)
        .background(bgs[safeIdx])
        .border(2.dp, Color.White, CircleShape),
    contentAlignment = Alignment.Center,
  ) {
    CartoonIllustration(key = keys[safeIdx], size = (sizeDp * 0.78f).dp)
  }
}

@Composable
fun PronunciationNoticeBanner(text: String, modifier: Modifier = Modifier) {
  Surface(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(16.dp),
    color = MaterialTheme.colorScheme.tertiaryContainer,
  ) {
    Text(
      text = text,
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onTertiaryContainer,
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
    )
  }
}
