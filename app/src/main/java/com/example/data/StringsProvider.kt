package com.example.data

import com.example.model.AppLanguage

object AppStrings {
  fun t(lang: AppLanguage, ps: String, en: String): String =
    if (lang == AppLanguage.PASHTO) ps else en

  fun appName(lang: AppLanguage) = t(lang, "افغان اکاډمي", "Afghan Academy")
  fun welcomeMessage(lang: AppLanguage) =
    t(lang, "افغان اکاډمي ته ښه راغلاست!", "Welcome to Afghan Academy!")
  fun tagline(lang: AppLanguage) =
    t(lang, "زده کړه، لوبې او پرمختګ!", "Learn, Play and Grow!")

  // Navigation
  fun navHome(lang: AppLanguage) = t(lang, "کور", "Home")
  fun navLearn(lang: AppLanguage) = t(lang, "زده کړه", "Learn")
  fun navGames(lang: AppLanguage) = t(lang, "لوبې", "Games")
  fun navQuiz(lang: AppLanguage) = t(lang, "ازموینه", "Quiz")
  fun navProgress(lang: AppLanguage) = t(lang, "پرمختګ", "Progress")
  fun navProfile(lang: AppLanguage) = t(lang, "پېژندپاڼه", "Profile")
  fun navSettings(lang: AppLanguage) = t(lang, "تنظیمات", "Settings")
  fun navAbout(lang: AppLanguage) = t(lang, "زموږ په اړه", "About")

  // Common actions
  fun back(lang: AppLanguage) = t(lang, "شاته", "Back")
  fun next(lang: AppLanguage) = t(lang, "بل", "Next")
  fun previous(lang: AppLanguage) = t(lang, "مخکینی", "Previous")
  fun repeat(lang: AppLanguage) = t(lang, "تکرار", "Repeat")
  fun listen(lang: AppLanguage) = t(lang, "اورېدل", "Listen")
  fun play(lang: AppLanguage) = t(lang, "لوبه پیل", "Play")
  fun restart(lang: AppLanguage) = t(lang, "بیا پیل", "Restart")
  fun nextLevel(lang: AppLanguage) = t(lang, "بله کچه", "Next Level")
  fun continueLearning(lang: AppLanguage) = t(lang, "زده کړې ته دوام ورکړئ", "Continue Learning")
  fun startLesson(lang: AppLanguage) = t(lang, "درس پیل کړئ", "Start Lesson")
  fun completed(lang: AppLanguage) = t(lang, "بشپړ شو", "Completed")
  fun markComplete(lang: AppLanguage) = t(lang, "درس بشپړول", "Complete Lesson")
  fun retry(lang: AppLanguage) = t(lang, "بیا هڅه", "Retry")
  fun finish(lang: AppLanguage) = t(lang, "پای", "Finish")
  fun cancel(lang: AppLanguage) = t(lang, "لغوه", "Cancel")
  fun confirm(lang: AppLanguage) = t(lang, "تایید", "Confirm")
  fun close(lang: AppLanguage) = t(lang, "تړل", "Close")
  fun level(lang: AppLanguage, n: Int) = t(lang, "کچه $n", "Level $n")
  fun stars(lang: AppLanguage, count: Int) = t(lang, "$count ستوري", "$count Stars")
  fun scoreLabel(lang: AppLanguage) = t(lang, "نمرې", "Score")

  // Home
  fun dailyGoal(lang: AppLanguage) = t(lang, "ورځنی هدف", "Daily Learning Goal")
  fun dailyChallenge(lang: AppLanguage) = t(lang, "ورځنۍ ننګونه", "Daily Challenge")
  fun dailyChallengeSub(lang: AppLanguage) =
    t(lang, "۵ چټکې پوښتنې حل کړئ او ستوري وګټئ!", "Solve 5 fun questions & earn bonus stars!")
  fun featuredLessons(lang: AppLanguage) = t(lang, "غوره درسونه", "Featured Lessons")
  fun educationalGames(lang: AppLanguage) = t(lang, "زده کوونکې لوبې", "Educational Games")
  fun viewAll(lang: AppLanguage) = t(lang, "ټول وګورئ", "View All")
  fun starsAndRewards(lang: AppLanguage) = t(lang, "ستوري او جایزې", "Stars & Rewards")
  fun learningProgress(lang: AppLanguage) = t(lang, "د زده کړې پرمختګ", "Learning Progress")
  fun minutesToday(lang: AppLanguage, done: Int, goal: Int) =
    t(lang, "$done / $goal دقیقې نن", "$done / $goal min today")

  // Learn categories
  fun pashtoAlphabet(lang: AppLanguage) = t(lang, "پښتو الفبا", "Pashto Alphabet")
  fun pashtoAlphabetSub(lang: AppLanguage) = t(lang, "۴۴ توري له مثالونو سره", "44 letters with examples")
  fun englishAlphabet(lang: AppLanguage) = t(lang, "انګلیسي الفبا", "English Alphabet")
  fun englishAlphabetSub(lang: AppLanguage) = t(lang, "له A تر Z پورې", "Letters A to Z")
  fun numbersAndMath(lang: AppLanguage) = t(lang, "شمېرې او ریاضي", "Numbers & Math")
  fun numbersAndMathSub(lang: AppLanguage) = t(lang, "شمېرل، جمع، تفریق، ضرب او وېش", "Counting, +, -, ×, ÷")
  fun colorsTitle(lang: AppLanguage) = t(lang, "رنګونه", "Colors")
  fun colorsSub(lang: AppLanguage) = t(lang, "۱۰ رنګونه له لوبې سره", "10 vibrant colors")
  fun animalsTitle(lang: AppLanguage) = t(lang, "حیوانات", "Animals")
  fun animalsSub(lang: AppLanguage) = t(lang, "۱۵ حیوانات او غږونه", "15 friendly animals")
  fun fruitsAndVegTitle(lang: AppLanguage) = t(lang, "مېوې او سابه", "Fruits & Vegetables")
  fun fruitsAndVegSub(lang: AppLanguage) = t(lang, "۱۸ خوندور نومونه", "18 healthy foods")
  fun everydayEnglishTitle(lang: AppLanguage) = t(lang, "ورځنۍ کلمې او انګلیسي", "Everyday Words & English")
  fun everydayEnglishSub(lang: AppLanguage) = t(lang, "۱۳ ورځنۍ موضوعګانې", "13 practical topics")

  // Audio notice
  fun pashtoTtsUnavailableNotice(lang: AppLanguage) =
    t(
      lang,
      "ستاسو په موبایل کې د پښتو غږ نشته — د تلفظ لارښود لاندې ولولئ!",
      "Pashto device voice unavailable — use the phonetic pronunciation guide below!",
    )

  // Quiz
  fun quizTitle(lang: AppLanguage) = t(lang, "ازموینې او پوښتنې", "Quizzes & Exams")
  fun correctFeedback(lang: AppLanguage) = t(lang, "آفرین! سم ځواب دی!", "Great job! Correct!")
  fun incorrectFeedback(lang: AppLanguage) = t(lang, "بیا هڅه وکړئ، نږدې یاست!", "Nice try! Let's review!")
  fun quizCompleted(lang: AppLanguage) = t(lang, "ازموینه بشپړه شوه!", "Quiz Completed!")

  // Settings & Parent Gate
  fun languageSetting(lang: AppLanguage) = t(lang, "ژبه / Language", "Language / ژبه")
  fun soundEffects(lang: AppLanguage) = t(lang, "د لوبو غږونه", "Sound Effects")
  fun backgroundMusic(lang: AppLanguage) = t(lang, "شالید موسیقي", "Background Music")
  fun masterVolume(lang: AppLanguage) = t(lang, "د غږ کچه", "Master Volume")
  fun darkMode(lang: AppLanguage) = t(lang, "تیاره بڼه", "Dark Mode")
  fun lightMode(lang: AppLanguage) = t(lang, "روښانه بڼه", "Light Mode")
  fun parentControls(lang: AppLanguage) = t(lang, "د والدینو برخه", "Parent Controls")
  fun parentGateTitle(lang: AppLanguage) = t(lang, "د والدینو تایید", "Parent Verification")
  fun parentGatePrompt(lang: AppLanguage, a: Int, b: Int) =
    t(lang, "د ننوتلو لپاره حل کړئ: $a + $b = ?", "Solve to unlock parent controls: $a + $b = ?")
  fun resetProgress(lang: AppLanguage) = t(lang, "پرمختګ پاکول", "Reset Learning Progress")
  fun resetConfirmMsg(lang: AppLanguage) =
    t(
      lang,
      "ایا تاسو ډاډه یاست چې ټول ستوري، درسونه او نمرې پاکې کړئ؟ دا عمل بېرته نه راګرځي.",
      "Are you sure you want to clear all earned stars, completed lessons, and quiz scores? This cannot be undone.",
    )
  fun privacyInfoTitle(lang: AppLanguage) = t(lang, "د محرمیت معلومات", "Privacy Information")
  fun privacyInfoBody(lang: AppLanguage) =
    t(
      lang,
      "افغان اکاډمي ۱۰۰٪ آفلاین کار کوي. هېڅ شخصي معلومات نه راټولوي، حساب ته اړتیا نلري، اعلانات نلري، او د ماشومانو لپاره بشپړ خوندي دی.",
      "Afghan Academy works 100% offline. It collects zero personal data, requires no account or login, shows zero ads, and is completely safe for children.",
    )

  // About
  fun developerLabel(lang: AppLanguage) = t(lang, "جوړوونکی:", "Developer & Creator:")
  fun developerName(lang: AppLanguage) = t(lang, "ضیاء احمد افغان", "Zia Ahmad Afghan")
  fun aboutDescription(lang: AppLanguage) =
    t(
      lang,
      "یوه رنګینه زده کوونکې وسیله ده چې ماشومانو سره د پښتو، انګلیسي، ریاضي او عمومي معلوماتو په زده کړه کې د متقابلو درسونو او لوبو له لارې مرسته کوي.",
      "A colorful educational platform designed to help children learn Pashto, English, mathematics, and general knowledge through interactive lessons and educational games.",
    )
}
