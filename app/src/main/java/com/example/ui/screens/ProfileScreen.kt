package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AppLanguage
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.components.ChildAvatarBadge
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademySkyBlue
import com.example.viewmodel.AcademyUiState

@Composable
fun ProfileScreen(
  uiState: AcademyUiState,
  onBack: () -> Unit,
  onSaveProfile: (name: String, avatarIdx: Int) -> Unit,
  onOpenSettings: () -> Unit,
  onOpenAbout: () -> Unit,
) {
  val lang = uiState.settings.language
  var nameInput by remember(uiState.settings.childName) { mutableStateOf(uiState.settings.childName) }
  var avatarIdx by remember(uiState.settings.avatarIndex) { mutableIntStateOf(uiState.settings.avatarIndex) }
  var savedNotice by remember { mutableStateOf(false) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.navProfile(lang),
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
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            ChildAvatarBadge(avatarIndex = avatarIdx, sizeDp = 96)
            Spacer(Modifier.height(10.dp))
            Text(
              text = uiState.settings.childName,
              style = MaterialTheme.typography.headlineMedium,
              fontWeight = FontWeight.ExtraBold,
            )
            Surface(shape = RoundedCornerShape(50), color = AcademySkyBlue.copy(alpha = 0.14f)) {
              Text(
                text =
                  if (lang == AppLanguage.PASHTO) "${uiState.settings.ageGroup.labelPs} (${uiState.settings.ageGroup.rangeLabelPs})"
                  else "${uiState.settings.ageGroup.labelEn} (${uiState.settings.ageGroup.rangeLabelEn})",
                style = MaterialTheme.typography.labelLarge,
                color = AcademySkyBlue,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
              )
            }
          }
        }
      }

      item {
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Text(
            text = AppStrings.t(lang, "انځور وټاکئ", "Choose Avatar"),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Spacer(Modifier.height(10.dp))
          LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(6) { idx ->
              val selected = idx == avatarIdx
              Box(
                modifier =
                  Modifier.clip(CircleShape)
                    .border(
                      width = if (selected) 3.dp else 1.dp,
                      color = if (selected) AcademySkyBlue else MaterialTheme.colorScheme.outlineVariant,
                      shape = CircleShape,
                    )
                    .clickable {
                      avatarIdx = idx
                      savedNotice = false
                    }
                    .padding(3.dp)
              ) {
                ChildAvatarBadge(avatarIndex = idx, sizeDp = 62)
              }
            }
          }

          Spacer(Modifier.height(14.dp))
          OutlinedTextField(
            value = nameInput,
            onValueChange = {
              nameInput = it
              savedNotice = false
            },
            label = { Text(AppStrings.t(lang, "د ماشوم نوم", "Learner Name")) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
          )
          Spacer(Modifier.height(12.dp))
          Button(
            onClick = {
              onSaveProfile(nameInput, avatarIdx)
              savedNotice = true
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.Check, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(AppStrings.t(lang, "ثبتول", "Save Profile"), fontWeight = FontWeight.Bold)
          }
          if (savedNotice) {
            Spacer(Modifier.height(6.dp))
            Text(
              text = AppStrings.t(lang, "پېژندپاڼه ثبت شوه!", "Profile saved!"),
              color = AcademyGreen,
              style = MaterialTheme.typography.labelLarge,
            )
          }
        }
      }

      item {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedButton(
            onClick = onOpenSettings,
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.Settings, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.navSettings(lang), fontWeight = FontWeight.Bold)
          }
          OutlinedButton(
            onClick = onOpenAbout,
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.Info, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.navAbout(lang), fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}
