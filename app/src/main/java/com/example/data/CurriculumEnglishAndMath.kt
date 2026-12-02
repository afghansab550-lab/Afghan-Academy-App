package com.example.data

import com.example.model.EnglishLetter
import com.example.model.NumberItem

object CurriculumEnglishAndMath {
  val englishLetters: List<EnglishLetter> =
    listOf(
      EnglishLetter("en_a", "A", "a", "ay / æ", "Apple", "مڼه", "A is for Apple — a sweet red fruit.", "A د مڼې (Apple) لپاره دی — یوه خوږه سره مېوه.", "apple"),
      EnglishLetter("en_b", "B", "b", "bee / b", "Ball", "توپ", "B is for Ball — bounce and play!", "B د توپ (Ball) لپاره دی — لوبه پرې وکړه!", "ball"),
      EnglishLetter("en_c", "C", "c", "see / k", "Cat", "پيشو", "C is for Cat — a cute furry friend.", "C د پيشو (Cat) لپاره دی — یو خوږ ملګری.", "cat"),
      EnglishLetter("en_d", "D", "d", "dee / d", "Dog", "سپی", "D is for Dog — loyal and playful.", "D د سپي (Dog) لپاره دی — وفادار حیوان.", "dog"),
      EnglishLetter("en_e", "E", "e", "ee / e", "Elephant", "فیل", "E is for Elephant — gentle giant with a trunk.", "E د فیل (Elephant) لپاره دی — لوی مهربان حیوان.", "elephant"),
      EnglishLetter("en_f", "F", "f", "eff / f", "Fish", "کب", "F is for Fish — swims happily in water.", "F د کب (Fish) لپاره دی — په اوبو کې لامبي.", "fish"),
      EnglishLetter("en_g", "G", "g", "jee / g", "Grapes", "انګور", "G is for Grapes — sweet purple clusters.", "G د انګورو (Grapes) لپاره دی — خوږې دانې.", "grapes"),
      EnglishLetter("en_h", "H", "h", "aitch / h", "Horse", "آس", "H is for Horse — runs fast and strong.", "H د آس (Horse) لپاره دی — تېز منډه وهي.", "horse"),
      EnglishLetter("en_i", "I", "i", "eye / i", "Ice", "یخ", "I is for Ice — cool and sparkling frozen water.", "I د یخ (Ice) لپاره دی — یخې کلکې اوبه.", "snow"),
      EnglishLetter("en_j", "J", "j", "jay / j", "Juice", "جوس", "J is for Juice — fresh fruit drink!", "J د مېوې اوبو (Juice) لپاره دی.", "cup"),
      EnglishLetter("en_k", "K", "k", "kay / k", "Key", "کیلي", "K is for Key — opens a treasure door.", "K د کیلي (Key) لپاره دی — دروازه پرانیزي.", "key"),
      EnglishLetter("en_l", "L", "l", "ell / l", "Lion", "زمری", "L is for Lion — king of the wild.", "L د زمري (Lion) لپاره دی — د ځنګل پاچا.", "lion"),
      EnglishLetter("en_m", "M", "m", "emm / m", "Mango", "آم", "M is for Mango — golden summer fruit.", "M د آم (Mango) لپاره دی — خوږه ژېړه مېوه.", "mango"),
      EnglishLetter("en_n", "N", "n", "enn / n", "Nature", "طبیعت", "N is for Nature — trees, rivers, and skies.", "N د طبیعت (Nature) لپاره دی — ونې او غرونه.", "tree"),
      EnglishLetter("en_o", "O", "o", "oh / o", "Orange", "نارنج", "O is for Orange — bright citrus fruit.", "O د نارنج (Orange) لپاره دی — نارنجي مېوه.", "orange"),
      EnglishLetter("en_p", "P", "p", "pee / p", "Pear", "ناک", "P is for Pear — juicy green fruit.", "P د ناک (Pear) لپاره دی — خوږه شنه مېوه.", "pear"),
      EnglishLetter("en_q", "Q", "q", "kyoo / kw", "Quiet", "ارام", "Q is for Quiet — calm reading time.", "Q د ارام (Quiet) لپاره دی — د مطالعې وخت.", "book"),
      EnglishLetter("en_r", "R", "r", "aar / r", "Rabbit", "سوی", "R is for Rabbit — hops with long ears.", "R د سوي (Rabbit) لپاره دی — اوږده غوږونه لري.", "rabbit"),
      EnglishLetter("en_s", "S", "s", "ess / s", "Sun", "لمر", "S is for Sun — brings warm light each day.", "S د لمر (Sun) لپاره دی — نړۍ روښانه کوي.", "sun"),
      EnglishLetter("en_t", "T", "t", "tee / t", "Tiger", "پړانګ", "T is for Tiger — striped big cat.", "T د پړانګ (Tiger) لپاره دی — خط لرونکی حیوان.", "tiger"),
      EnglishLetter("en_u", "U", "u", "yoo / u", "Umbrella", "چترۍ", "U is for Umbrella — keeps us dry in rain.", "U د چترۍ (Umbrella) لپاره دی — په باران کې کارېږي.", "umbrella"),
      EnglishLetter("en_v", "V", "v", "vee / v", "Vegetable", "سبزي", "V is for Vegetable — healthy food for energy.", "V د سبو (Vegetable) لپاره دی — روغتیايي خواړه.", "carrot"),
      EnglishLetter("en_w", "W", "w", "double-u / w", "Watermelon", "هندواڼه", "W is for Watermelon — fresh and red inside.", "W د هندواڼې (Watermelon) لپاره دی.", "watermelon"),
      EnglishLetter("en_x", "X", "x", "eks / ks", "Xylophone", "زایلوفون", "X is for Xylophone — plays colorful musical notes.", "X د موسیقۍ آلې (Xylophone) لپاره دی.", "drum"),
      EnglishLetter("en_y", "Y", "y", "why / y", "Yellow", "ژېړ", "Y is for Yellow — color of the bright sun.", "Y د ژېړ رنګ (Yellow) لپاره دی.", "star"),
      EnglishLetter("en_z", "Z", "z", "zee / z", "Zebra / Zoo", "ژوبڼ", "Z is for Zoo — home to many friendly animals.", "Z د ژوبڼ (Zoo) لپاره دی — د حیواناتو کور.", "mountain"),
    )

  private val enOnes = listOf("", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen")
  private val enTens = listOf("", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety")

  private val psOnes = listOf("", "یو", "دوه", "درې", "څلور", "پنځه", "شپږ", "اووه", "اته", "نهه", "لس", "يوولس", "دولس", "ديارلس", "څوارلس", "پنځلس", "شپاړس", "اوولس", "اتلس", "نونس")
  private val psTens = listOf("", "", "شل", "دېرش", "څلوېښت", "پنځوس", "شپېته", "اويا", "اتيا", "نوي")

  fun englishNumberWord(n: Int): String = when {
    n == 0 -> "Zero"
    n in 1..19 -> enOnes[n]
    n in 20..99 -> {
      val t = n / 10
      val o = n % 10
      if (o == 0) enTens[t] else "${enTens[t]}-${enOnes[o].lowercase()}"
    }
    n == 100 -> "One Hundred"
    else -> n.toString()
  }

  fun pashtoNumberWord(n: Int): String = when {
    n == 0 -> "صفر"
    n in 1..19 -> psOnes[n]
    n in 20..99 -> {
      val t = n / 10
      val o = n % 10
      if (o == 0) psTens[t] else "${psOnes[o]} او ${psTens[t]}"
    }
    n == 100 -> "سل"
    else -> n.toString()
  }

  val numbers1To100: List<NumberItem> =
    (1..100).map { n ->
      NumberItem(
        value = n,
        englishWord = englishNumberWord(n),
        pashtoWord = pashtoNumberWord(n),
        pronunciation = "${englishNumberWord(n)} / ${pashtoNumberWord(n)}",
      )
    }
}
