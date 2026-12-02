package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.AppStrings
import com.example.model.AgeGroup
import com.example.model.AppLanguage
import com.example.ui.components.AcademySubTopBar
import com.example.ui.components.CandyCard
import com.example.ui.theme.AcademyGreen
import com.example.ui.theme.AcademyOrange
import com.example.ui.theme.AcademyRed
import com.example.viewmodel.AcademyUiState

@Composable
fun SettingsScreen(
  uiState: AcademyUiState,
  onBack: () -> Unit,
  onSetLanguage: (AppLanguage) -> Unit,
  onSetSoundEnabled: (Boolean) -> Unit,
  onSetMusicEnabled: (Boolean) -> Unit,
  onSetVolume: (Float) -> Unit,
  onSetDarkMode: (Boolean) -> Unit,
  onSetAgeGroup: (AgeGroup) -> Unit,
  onSetDailyGoal: (Int) -> Unit,
  onResetProgress: () -> Unit,
  onOpenAbout: () -> Unit,
) {
  val settings = uiState.settings
  val lang = settings.language

  var parentUnlocked by remember { mutableStateOf(false) }
  var showParentGateDialog by remember { mutableStateOf(false) }
  var gateA by remember { mutableIntStateOf(7) }
  var gateB by remember { mutableIntStateOf(5) }
  var gateAnswer by remember { mutableStateOf("") }
  var gateError by remember { mutableStateOf(false) }

  var showResetConfirm by remember { mutableStateOf(false) }
  var showPrivacyDialog by remember { mutableStateOf(false) }

  Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
    AcademySubTopBar(
      title = AppStrings.navSettings(lang),
      language = lang,
      starsCount = uiState.totalStars,
      onBack = onBack,
    )

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      // Language Card
      item {
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          Text(
            text = AppStrings.languageSetting(lang),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Spacer(Modifier.height(10.dp))
          Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            FilterChip(
              selected = lang == AppLanguage.PASHTO,
              onClick = { onSetLanguage(AppLanguage.PASHTO) },
              label = { Text("پښتو (RTL)", fontWeight = FontWeight.Bold) },
              modifier = Modifier.testTag("settings_lang_ps"),
            )
            FilterChip(
              selected = lang == AppLanguage.ENGLISH,
              onClick = { onSetLanguage(AppLanguage.ENGLISH) },
              label = { Text("English (LTR)", fontWeight = FontWeight.Bold) },
              modifier = Modifier.testTag("settings_lang_en"),
            )
          }
        }
      }

      // Audio & Theme Card
      item {
        CandyCard(modifier = Modifier.fillMaxWidth(), containerColor = MaterialTheme.colorScheme.surface) {
          SettingSwitchRow(
            title = AppStrings.soundEffects(lang),
            checked = settings.soundEnabled,
            onCheckedChange = onSetSoundEnabled,
          )
          Spacer(Modifier.height(8.dp))
          SettingSwitchRow(
            title = AppStrings.backgroundMusic(lang),
            checked = settings.musicEnabled,
            onCheckedChange = onSetMusicEnabled,
          )
          Spacer(Modifier.height(10.dp))
          Text(
            text = "${AppStrings.masterVolume(lang)}: ${(settings.masterVolume * 100).toInt()}%",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Slider(
            value = settings.masterVolume,
            onValueChange = onSetVolume,
          )
          Spacer(Modifier.height(8.dp))
          SettingSwitchRow(
            title = if (settings.darkMode) AppStrings.darkMode(lang) else AppStrings.lightMode(lang),
            checked = settings.darkMode,
            onCheckedChange = onSetDarkMode,
          )
        }
      }

      // Parent Controls Section (gated behind simple math verification)
      item {
        CandyCard(
          modifier = Modifier.fillMaxWidth(),
          containerColor = MaterialTheme.colorScheme.surface,
          bevelColor = AcademyOrange.copy(alpha = 0.25f),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = if (parentUnlocked) Icons.Filled.LockOpen else Icons.Filled.Lock,
                contentDescription = null,
                tint = if (parentUnlocked) AcademyGreen else AcademyOrange,
              )
              Spacer(Modifier.width(8.dp))
              Text(
                text = AppStrings.parentControls(lang),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
              )
            }
            if (!parentUnlocked) {
              Button(
                onClick = {
                  gateA = (4..9).random()
                  gateB = (3..8).random()
                  gateAnswer = ""
                  gateError = false
                  showParentGateDialog = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = AcademyOrange),
                modifier = Modifier.testTag("unlock_parent_button"),
              ) {
                Text(AppStrings.t(lang, "پرانیستل", "Unlock"))
              }
            }
          }

          if (parentUnlocked) {
            Spacer(Modifier.height(14.dp))
            Text(
              text = AppStrings.t(lang, "د ماشوم عمر کچه", "Child Age Group"),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              AgeGroup.entries.forEach { group ->
                FilterChip(
                  selected = settings.ageGroup == group,
                  onClick = { onSetAgeGroup(group) },
                  label = { Text(if (lang == AppLanguage.PASHTO) group.rangeLabelPs else group.rangeLabelEn) },
                )
              }
            }

            Spacer(Modifier.height(12.dp))
            Text(
              text = AppStrings.t(lang, "ورځنی هدف (دقیقې)", "Daily Learning Time Goal"),
              style = MaterialTheme.typography.titleMedium,
              fontWeight = FontWeight.Bold,
            )
            Spacer(Modifier.height(6.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              listOf(10, 15, 20, 30).forEach { mins ->
                FilterChip(
                  selected = settings.dailyGoalMinutes == mins,
                  onClick = { onSetDailyGoal(mins) },
                  label = { Text("$mins min") },
                )
              }
            }

            Spacer(Modifier.height(14.dp))
            Button(
              onClick = { showResetConfirm = true },
              colors = ButtonDefaults.buttonColors(containerColor = AcademyRed),
              modifier = Modifier.fillMaxWidth().height(48.dp).testTag("reset_progress_button"),
              shape = RoundedCornerShape(14.dp),
            ) {
              Icon(Icons.Filled.DeleteForever, contentDescription = null)
              Spacer(Modifier.width(8.dp))
              Text(AppStrings.resetProgress(lang), fontWeight = FontWeight.Bold)
            }
          } else {
            Spacer(Modifier.height(6.dp))
            Text(
              text = AppStrings.t(lang, "د عمر کچې، ورځني وخت او پرمختګ پاکولو لپاره د والدینو تایید اړین دی.", "Unlock to manage child age group, daily time goal, or reset progress."),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }

      // Privacy & About Buttons
      item {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
          OutlinedButton(
            onClick = { showPrivacyDialog = true },
            modifier = Modifier.weight(1f).height(52.dp),
            shape = RoundedCornerShape(16.dp),
          ) {
            Icon(Icons.Filled.PrivacyTip, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(AppStrings.t(lang, "محرمیت", "Privacy"), fontWeight = FontWeight.Bold)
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

  if (showParentGateDialog) {
    AlertDialog(
      onDismissRequest = { showParentGateDialog = false },
      title = { Text(AppStrings.parentGateTitle(lang), fontWeight = FontWeight.Bold) },
      text = {
        Column {
          Text(AppStrings.parentGatePrompt(lang, gateA, gateB))
          Spacer(Modifier.height(10.dp))
          OutlinedTextField(
            value = gateAnswer,
            onValueChange = {
              gateAnswer = it
              gateError = false
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = gateError,
          )
          if (gateError) {
            Text(
              text = AppStrings.t(lang, "مهرباني وکړئ سم ځواب ولیکئ.", "Please enter the correct sum."),
              color = AcademyRed,
              style = MaterialTheme.typography.bodySmall,
            )
          }
        }
      },
      confirmButton = {
        Button(
          onClick = {
            if (gateAnswer.trim().toIntOrNull() == gateA + gateB) {
              parentUnlocked = true
              showParentGateDialog = false
            } else {
              gateError = true
            }
          }
        ) {
          Text(AppStrings.confirm(lang))
        }
      },
      dismissButton = {
        TextButton(onClick = { showParentGateDialog = false }) {
          Text(AppStrings.cancel(lang))
        }
      },
    )
  }

  if (showResetConfirm) {
    AlertDialog(
      onDismissRequest = { showResetConfirm = false },
      title = { Text(AppStrings.resetProgress(lang), fontWeight = FontWeight.Bold, color = AcademyRed) },
      text = { Text(AppStrings.resetConfirmMsg(lang)) },
      confirmButton = {
        Button(
          colors = ButtonDefaults.buttonColors(containerColor = AcademyRed),
          onClick = {
            onResetProgress()
            showResetConfirm = false
          },
        ) {
          Text(AppStrings.confirm(lang))
        }
      },
      dismissButton = {
        TextButton(onClick = { showResetConfirm = false }) {
          Text(AppStrings.cancel(lang))
        }
      },
    )
  }

  if (showPrivacyDialog) {
    AlertDialog(
      onDismissRequest = { showPrivacyDialog = false },
      title = { Text(AppStrings.privacyInfoTitle(lang), fontWeight = FontWeight.Bold) },
      text = { Text(AppStrings.privacyInfoBody(lang)) },
      confirmButton = {
        Button(onClick = { showPrivacyDialog = false }) {
          Text(AppStrings.close(lang))
        }
      },
    )
  }
}

@Composable
private fun SettingSwitchRow(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Switch(checked = checked, onCheckedChange = onCheckedChange)
  }
}
