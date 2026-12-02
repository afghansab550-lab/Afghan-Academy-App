package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.data.AppStrings
import com.example.model.GameId
import com.example.model.LearnCategoryId
import com.example.model.QuizCategoryId
import com.example.navigation.AboutRoute
import com.example.navigation.AnimalsLessonRoute
import com.example.navigation.BasicWordsRoute
import com.example.navigation.ColorsLessonRoute
import com.example.navigation.EnglishAlphabetRoute
import com.example.navigation.FruitsVegetablesRoute
import com.example.navigation.GamePlayRoute
import com.example.navigation.GamesHubRoute
import com.example.navigation.HomeRoute
import com.example.navigation.LearnHubRoute
import com.example.navigation.NumbersMathRoute
import com.example.navigation.PashtoAlphabetRoute
import com.example.navigation.ProfileRoute
import com.example.navigation.ProgressRoute
import com.example.navigation.QuizHubRoute
import com.example.navigation.QuizPlayRoute
import com.example.navigation.SettingsRoute
import com.example.navigation.SplashRoute
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AnimalsScreen
import com.example.ui.screens.ColorsScreen
import com.example.ui.screens.EnglishAlphabetScreen
import com.example.ui.screens.FruitsVegetablesScreen
import com.example.ui.screens.GamePlayScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnHubScreen
import com.example.ui.screens.NumbersMathScreen
import com.example.ui.screens.PashtoAlphabetScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizHubScreen
import com.example.ui.screens.QuizPlayScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.theme.AfghanAcademyTheme
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val viewModel: MainViewModel = viewModel()
      val uiState by viewModel.uiState.collectAsStateWithLifecycle()
      val lifecycleOwner = LocalLifecycleOwner.current

      DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
          when (event) {
            Lifecycle.Event.ON_RESUME -> viewModel.soundManager.onAppForegrounded()
            Lifecycle.Event.ON_PAUSE -> viewModel.soundManager.onAppBackgrounded()
            else -> Unit
          }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
      }

      val isPashto = uiState.settings.language.code == "ps"
      AfghanAcademyTheme(darkTheme = uiState.settings.darkMode, isPashto = isPashto) {
        AfghanAcademyApp(viewModel = viewModel, uiState = uiState)
      }
    }
  }
}

private data class TopTabItem(
  val route: Any,
  val label: String,
  val icon: ImageVector,
  val tag: String,
)

@Composable
fun AfghanAcademyApp(
  viewModel: MainViewModel,
  uiState: com.example.viewmodel.AcademyUiState,
) {
  val navController = rememberNavController()
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  val lang = uiState.settings.language

  val topTabs =
    listOf(
      TopTabItem(HomeRoute, AppStrings.navHome(lang), Icons.Filled.Home, "nav_home"),
      TopTabItem(LearnHubRoute, AppStrings.navLearn(lang), Icons.Filled.MenuBook, "nav_learn"),
      TopTabItem(GamesHubRoute, AppStrings.navGames(lang), Icons.Filled.SportsEsports, "nav_games"),
      TopTabItem(QuizHubRoute, AppStrings.navQuiz(lang), Icons.Filled.Quiz, "nav_quiz"),
      TopTabItem(ProgressRoute, AppStrings.navProgress(lang), Icons.Filled.BarChart, "nav_progress"),
    )

  val showBottomOrRail =
    currentDestination != null &&
      !currentDestination.hasRoute<SplashRoute>() &&
      topTabs.any { tab -> currentDestination.hasRoute(tab.route::class) }

  fun navigateTopTab(route: Any) {
    viewModel.soundManager.playTapSound()
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  fun openLessonCategory(cat: LearnCategoryId) {
    viewModel.soundManager.playTapSound()
    val dest = when (cat) {
      LearnCategoryId.PASHTO_ALPHABET -> {
        viewModel.setLastLessonId("pashto_alphabet")
        PashtoAlphabetRoute
      }
      LearnCategoryId.ENGLISH_ALPHABET -> {
        viewModel.setLastLessonId("english_alphabet")
        EnglishAlphabetRoute
      }
      LearnCategoryId.NUMBERS_MATH -> {
        viewModel.setLastLessonId("numbers_math")
        NumbersMathRoute
      }
      LearnCategoryId.COLORS -> {
        viewModel.setLastLessonId("colors")
        ColorsLessonRoute
      }
      LearnCategoryId.ANIMALS -> {
        viewModel.setLastLessonId("animals")
        AnimalsLessonRoute
      }
      LearnCategoryId.FRUITS_VEGETABLES -> {
        viewModel.setLastLessonId("fruits_vegetables")
        FruitsVegetablesRoute
      }
      LearnCategoryId.BASIC_WORDS -> {
        viewModel.setLastLessonId("basic_words")
        BasicWordsRoute
      }
    }
    navController.navigate(dest)
  }

  fun continueLesson(lastId: String) {
    val cat = when (lastId) {
      "english_alphabet" -> LearnCategoryId.ENGLISH_ALPHABET
      "numbers_math" -> LearnCategoryId.NUMBERS_MATH
      "colors" -> LearnCategoryId.COLORS
      "animals" -> LearnCategoryId.ANIMALS
      "fruits_vegetables" -> LearnCategoryId.FRUITS_VEGETABLES
      "basic_words" -> LearnCategoryId.BASIC_WORDS
      else -> LearnCategoryId.PASHTO_ALPHABET
    }
    openLessonCategory(cat)
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 600.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      bottomBar = {
        if (showBottomOrRail && !useRail) {
          NavigationBar {
            topTabs.forEach { tab ->
              val selected = currentDestination?.hasRoute(tab.route::class) == true
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopTab(tab.route) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag(tab.tag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (showBottomOrRail && useRail) {
          NavigationRail {
            topTabs.forEach { tab ->
              val selected = currentDestination?.hasRoute(tab.route::class) == true
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopTab(tab.route) },
                icon = { Icon(tab.icon, contentDescription = tab.label) },
                label = { Text(tab.label, maxLines = 1) },
                modifier = Modifier.testTag(tab.tag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = SplashRoute,
          modifier = Modifier.weight(1f).fillMaxSize(),
        ) {
          composable<SplashRoute> {
            SplashScreen(
              onFinished = {
                navController.navigate(HomeRoute) {
                  popUpTo(SplashRoute) { inclusive = true }
                }
              }
            )
          }

          composable<HomeRoute> {
            HomeScreen(
              uiState = uiState,
              onToggleLanguage = { viewModel.toggleLanguage() },
              onContinueLearning = { continueLesson(it) },
              onOpenLessonCategory = { openLessonCategory(it) },
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
              onOpenGamesHub = { navigateTopTab(GamesHubRoute) },
              onOpenDailyChallenge = { navController.navigate(QuizPlayRoute(QuizCategoryId.GENERAL.id, isDailyChallenge = true)) },
              onOpenProgress = { navigateTopTab(ProgressRoute) },
              onOpenProfile = { navController.navigate(ProfileRoute) },
              onOpenSettings = { navController.navigate(SettingsRoute) },
              onOpenAbout = { navController.navigate(AboutRoute) },
            )
          }

          composable<LearnHubRoute> {
            LearnHubScreen(
              uiState = uiState,
              onOpenCategory = { openLessonCategory(it) },
            )
          }

          composable<GamesHubRoute> {
            GamesHubScreen(
              uiState = uiState,
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
            )
          }

          composable<QuizHubRoute> {
            QuizHubScreen(
              uiState = uiState,
              onSelectDifficulty = { viewModel.setAgeGroup(it) },
              onStartQuiz = { cat -> navController.navigate(QuizPlayRoute(cat.id, false)) },
            )
          }

          composable<ProgressRoute> {
            ProgressScreen(uiState = uiState)
          }

          composable<ProfileRoute> {
            ProfileScreen(
              uiState = uiState,
              onBack = { navController.popBackStack() },
              onSaveProfile = { name, avatar -> viewModel.setChildProfile(name, avatar) },
              onOpenSettings = { navController.navigate(SettingsRoute) },
              onOpenAbout = { navController.navigate(AboutRoute) },
            )
          }

          composable<SettingsRoute> {
            SettingsScreen(
              uiState = uiState,
              onBack = { navController.popBackStack() },
              onSetLanguage = { viewModel.setLanguage(it) },
              onSetSoundEnabled = { viewModel.setSoundEnabled(it) },
              onSetMusicEnabled = { viewModel.setMusicEnabled(it) },
              onSetVolume = { viewModel.setMasterVolume(it) },
              onSetDarkMode = { viewModel.setDarkMode(it) },
              onSetAgeGroup = { viewModel.setAgeGroup(it) },
              onSetDailyGoal = { viewModel.setDailyGoalMinutes(it) },
              onResetProgress = { viewModel.resetAllProgress() },
              onOpenAbout = { navController.navigate(AboutRoute) },
            )
          }

          composable<AboutRoute> {
            AboutScreen(
              uiState = uiState,
              onBack = { navController.popBackStack() },
            )
          }

          composable<PashtoAlphabetRoute> {
            PashtoAlphabetScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "pashto_alphabet") },
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
              onOpenQuiz = { navController.navigate(QuizPlayRoute(it.id, false)) },
            )
          }

          composable<EnglishAlphabetRoute> {
            EnglishAlphabetScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "english_alphabet") },
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
              onOpenQuiz = { navController.navigate(QuizPlayRoute(it.id, false)) },
            )
          }

          composable<NumbersMathRoute> {
            NumbersMathScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "numbers_math") },
              onOpenQuiz = { navController.navigate(QuizPlayRoute(it.id, false)) },
            )
          }

          composable<ColorsLessonRoute> {
            ColorsScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "colors") },
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
            )
          }

          composable<AnimalsLessonRoute> {
            AnimalsScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "animals") },
              onOpenGame = { navController.navigate(GamePlayRoute(it.id)) },
            )
          }

          composable<FruitsVegetablesRoute> {
            FruitsVegetablesScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "fruits_vegetables") },
            )
          }

          composable<BasicWordsRoute> {
            VocabularyScreen(
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onCompleteLesson = { id -> viewModel.recordLessonCompleted(id, "basic_words") },
            )
          }

          composable<GamePlayRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<GamePlayRoute>()
            val gameId = GameId.entries.firstOrNull { it.id == args.gameId } ?: GameId.COLOR_RECOGNITION
            GamePlayScreen(
              gameId = gameId,
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onRecordGameResult = { gId, lvl, sc, st -> viewModel.recordGamePlayed(gId, lvl, sc, st) },
            )
          }

          composable<QuizPlayRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<QuizPlayRoute>()
            val cat = QuizCategoryId.entries.firstOrNull { it.id == args.categoryId } ?: QuizCategoryId.PASHTO
            QuizPlayScreen(
              category = cat,
              isDailyChallenge = args.isDailyChallenge,
              uiState = uiState,
              soundManager = viewModel.soundManager,
              onBack = { navController.popBackStack() },
              onRecordQuizResult = { cId, sc, tot -> viewModel.recordQuizResult(cId, uiState.settings.ageGroup, sc, tot) },
              onOpenNextQuiz = { nextCat ->
                navController.navigate(QuizPlayRoute(nextCat.id, false)) {
                  popUpTo<QuizPlayRoute> { inclusive = true }
                }
              },
            )
          }
        }
      }
    }
  }
}
