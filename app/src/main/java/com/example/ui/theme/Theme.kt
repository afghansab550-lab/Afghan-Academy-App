package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val AcademyLightColorScheme =
  lightColorScheme(
    primary = AcademySkyBlue,
    onPrimary = Color.White,
    primaryContainer = AcademyBlueContainer,
    onPrimaryContainer = AcademyOnBlueContainer,
    secondary = AcademyMintGreen,
    onSecondary = Color.White,
    secondaryContainer = AcademyGreenContainer,
    onSecondaryContainer = AcademyOnGreenContainer,
    tertiary = AcademyOrange,
    onTertiary = Color.White,
    tertiaryContainer = AcademyOrangeContainer,
    onTertiaryContainer = Color(0xFF4A1E00),
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    error = AcademyRed,
    onError = Color.White,
  )

private val AcademyDarkColorScheme =
  darkColorScheme(
    primary = Color(0xFF64B5F6),
    onPrimary = Color(0xFF00274D),
    primaryContainer = Color(0xFF193C6E),
    onPrimaryContainer = Color(0xFFD6EAFF),
    secondary = Color(0xFF81C784),
    onSecondary = Color(0xFF06330C),
    secondaryContainer = Color(0xFF1B4D22),
    onSecondaryContainer = Color(0xFFD7F5DC),
    tertiary = Color(0xFFFFB74D),
    onTertiary = Color(0xFF422000),
    tertiaryContainer = Color(0xFF5A3100),
    onTertiaryContainer = Color(0xFFFFE4C4),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    error = Color(0xFFFF8A80),
    onError = Color(0xFF4F0000),
  )

val AcademyShapes =
  Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
  )

@Composable
fun AfghanAcademyTheme(
  darkTheme: Boolean = false,
  isPashto: Boolean = true,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) AcademyDarkColorScheme else AcademyLightColorScheme
  val layoutDirection = if (isPashto) LayoutDirection.Rtl else LayoutDirection.Ltr

  CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = createAppTypography(isPashto = isPashto),
      shapes = AcademyShapes,
      content = content,
    )
  }
}
