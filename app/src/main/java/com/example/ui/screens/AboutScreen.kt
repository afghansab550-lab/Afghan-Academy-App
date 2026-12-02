package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AppStrings
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademySkyBlue
import com.example.viewmodel.AcademyUiState

@Composable
fun AboutScreen(
  uiState: AcademyUiState,
  onBack: () -> Unit,
) {
  val lang = uiState.settings.language

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.navAbout(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = AcademySkyBlue.copy(alpha = 0.25f),
        ) {
          Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Surface(shape = CircleShape, color = AcademySkyBlue.copy(alpha = 0.14f), modifier = Modifier.size(110.dp)) {
              Image(
                painter = painterResource(id = R.drawable.img_mascot_scholar),
                contentDescription = "Afghan Academy Logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(CircleShape),
              )
            }
            Spacer(Modifier.height(12.dp))
            Text(
              text = "Afghan Academy",
              style = MaterialTheme.typography.headlineLarge,
              fontWeight = FontWeight.ExtraBold,
              color = AcademySkyBlue,
            )
            Text(
              text = "افغان اکاډمي",
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.ExtraBold,
            )
            Spacer(Modifier.height(10.dp))
            Surface(shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.primaryContainer) {
              Text(
                text = "جوړوونکی: ضیاء احمد افغان  •  Zia Ahmad Afghan",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
              )
            }
          }
        }
      }

      item {
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Text(
            text = AppStrings.aboutDescription(lang),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
          )
          Spacer(Modifier.height(10.dp))
          Text(
            text = "A colorful educational platform designed to help children learn Pashto, English, mathematics, and general knowledge through interactive lessons and educational games.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
          )
        }
      }

      item {
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = Color(0xFFD7F5DC),
          bevelColor = AcademyGreen.copy(alpha = 0.3f),
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.VerifiedUser, contentDescription = null, tint = AcademyGreen, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(12.dp))
            Column {
              Text(
                text = AppStrings.t(lang, "۱۰۰٪ آفلاین او د ماشومانو لپاره خوندي", "100% Offline & Child-Safe"),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1B5E20),
              )
              Text(
                text = AppStrings.privacyInfoBody(lang),
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1B5E20),
              )
            }
          }
        }
      }
    }
  }
}
