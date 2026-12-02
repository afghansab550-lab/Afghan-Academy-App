package com.example.model

enum class AppLanguage(val code: String, val nativeName: String) {
  PASHTO("ps", "پښتو"),
  ENGLISH("en", "English"),
}

enum class AgeGroup(
  val id: String,
  val labelEn: String,
  val labelPs: String,
  val rangeLabelEn: String,
  val rangeLabelPs: String,
) {
  AGES_3_5(
    id = "ages_3_5",
    labelEn = "Early Explorers",
    labelPs = "کوچني سپړونکي",
    rangeLabelEn = "Ages 3–5",
    rangeLabelPs = "عمر ۳–۵ کاله",
  ),
  AGES_6_8(
    id = "ages_6_8",
    labelEn = "Young Scholars",
    labelPs = "ځوان زده کوونکي",
    rangeLabelEn = "Ages 6–8",
    rangeLabelPs = "عمر ۶–۸ کاله",
  ),
  AGES_9_12(
    id = "ages_9_12",
    labelEn = "Junior Genius",
    labelPs = "پوهان ماشومان",
    rangeLabelEn = "Ages 9–12",
    rangeLabelPs = "عمر ۹–۱۲ کاله",
  ),
}

enum class LearnCategoryId {
  PASHTO_ALPHABET,
  ENGLISH_ALPHABET,
  NUMBERS_MATH,
  COLORS,
  ANIMALS,
  FRUITS_VEGETABLES,
  BASIC_WORDS,
}

enum class QuizCategoryId(val id: String) {
  PASHTO("pashto"),
  ENGLISH("english"),
  MATH("math"),
  ANIMALS("animals"),
  COLORS("colors"),
  GENERAL("general"),
}

enum class GameId(val id: String) {
  ALPHABET_MATCH("alphabet_match"),
  NUMBER_MATCH("number_match"),
  COLOR_RECOGNITION("color_recognition"),
  ANIMAL_ID("animal_id"),
  WORD_MATCH("word_match"),
  FIND_LETTER("find_letter"),
  MISSING_LETTER("missing_letter"),
  COUNT_OBJECTS("count_objects"),
  SIMPLE_MATH("simple_math"),
  MEMORY_CARDS("memory_cards"),
  PICTURE_RECOGNITION("picture_recognition"),
  ENGLISH_CHALLENGE("english_challenge"),
}

data class BilingualText(val ps: String, val en: String) {
  fun get(lang: AppLanguage): String = if (lang == AppLanguage.PASHTO) ps else en
}

data class PashtoLetter(
  val id: String,
  val orderIndex: Int,
  val letter: String,
  val namePs: String,
  val nameEn: String,
  val pronunciationGuide: String,
  val exampleWordPs: String,
  val exampleWordEn: String,
  val examplePronunciation: String,
  val illustrationKey: String,
)

data class EnglishLetter(
  val id: String,
  val uppercase: String,
  val lowercase: String,
  val pronunciation: String,
  val exampleWord: String,
  val exampleWordPs: String,
  val explanationEn: String,
  val explanationPs: String,
  val illustrationKey: String,
)

data class NumberItem(
  val value: Int,
  val englishWord: String,
  val pashtoWord: String,
  val pronunciation: String,
)

data class ColorItem(
  val id: String,
  val nameEn: String,
  val namePs: String,
  val pronunciation: String,
  val colorHex: Long,
  val exampleEn: String,
  val examplePs: String,
  val illustrationKey: String,
)

data class AnimalItem(
  val id: String,
  val nameEn: String,
  val namePs: String,
  val pronunciation: String,
  val soundEn: String,
  val soundPs: String,
  val descriptionEn: String,
  val descriptionPs: String,
  val illustrationKey: String,
)

data class ProduceItem(
  val id: String,
  val isFruit: Boolean,
  val nameEn: String,
  val namePs: String,
  val pronunciation: String,
  val factEn: String,
  val factPs: String,
  val accentColor: Long,
  val illustrationKey: String,
)

enum class VocabCategoryId(val id: String) {
  FAMILY("family"),
  HOME("home"),
  SCHOOL("school"),
  CLASSROOM("classroom"),
  FOOD("food"),
  CLOTHES("clothes"),
  BODY_PARTS("body_parts"),
  TRANSPORTATION("transportation"),
  NATURE("nature"),
  WEATHER("weather"),
  DAILY_ACTIVITIES("daily_activities"),
  GREETINGS("greetings"),
  COMMON_PHRASES("common_phrases"),
}

data class VocabCategory(
  val categoryId: VocabCategoryId,
  val titlePs: String,
  val titleEn: String,
  val accentColor: Long,
  val illustrationKey: String,
)

data class VocabWord(
  val id: String,
  val categoryId: VocabCategoryId,
  val wordEn: String,
  val wordPs: String,
  val pronunciation: String,
  val exampleEn: String,
  val examplePs: String,
  val illustrationKey: String,
)

data class QuizQuestion(
  val id: String,
  val category: QuizCategoryId,
  val minAgeGroup: AgeGroup,
  val promptPs: String,
  val promptEn: String,
  val visualText: String? = null,
  val illustrationKey: String? = null,
  val visualColorHex: Long? = null,
  val optionsPs: List<String>,
  val optionsEn: List<String>,
  val correctIndex: Int,
  val explanationPs: String,
  val explanationEn: String,
)

data class GameInfo(
  val gameId: GameId,
  val titlePs: String,
  val titleEn: String,
  val descriptionPs: String,
  val descriptionEn: String,
  val accentColor: Long,
  val illustrationKey: String,
  val recommendedAge: AgeGroup,
)

data class AchievementDefinition(
  val id: String,
  val titlePs: String,
  val titleEn: String,
  val descriptionPs: String,
  val descriptionEn: String,
  val iconKey: String,
  val accentColor: Long,
)
