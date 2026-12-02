package com.example.navigation

import kotlinx.serialization.Serializable

@Serializable object SplashRoute
@Serializable object HomeRoute
@Serializable object LearnHubRoute
@Serializable object GamesHubRoute
@Serializable object QuizHubRoute
@Serializable object ProgressRoute
@Serializable object ProfileRoute
@Serializable object SettingsRoute
@Serializable object AboutRoute

@Serializable object PashtoAlphabetRoute
@Serializable object EnglishAlphabetRoute
@Serializable object NumbersMathRoute
@Serializable object ColorsLessonRoute
@Serializable object AnimalsLessonRoute
@Serializable object FruitsVegetablesRoute
@Serializable object BasicWordsRoute

@Serializable data class GamePlayRoute(val gameId: String)
@Serializable data class QuizPlayRoute(val categoryId: String, val isDailyChallenge: Boolean = false)
