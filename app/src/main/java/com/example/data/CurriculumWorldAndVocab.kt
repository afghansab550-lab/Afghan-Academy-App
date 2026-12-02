package com.example.data

import com.example.model.AchievementDefinition
import com.example.model.AgeGroup
import com.example.model.AnimalItem
import com.example.model.ColorItem
import com.example.model.GameId
import com.example.model.GameInfo
import com.example.model.ProduceItem
import com.example.model.VocabCategory
import com.example.model.VocabCategoryId
import com.example.model.VocabWord

object CurriculumWorldAndVocab {
  val colors: List<ColorItem> =
    listOf(
      ColorItem("c_red", "Red", "سور", "Soor", 0xFFE53935, "Apple", "مڼه", "apple"),
      ColorItem("c_blue", "Blue", "آبي", "Aa-bee", 0xFF1E88E5, "Sky", "اسمان", "cloud"),
      ColorItem("c_green", "Green", "شین", "Sheen", 0xFF43A047, "Leaf", "پاڼه", "leaf"),
      ColorItem("c_yellow", "Yellow", "ژېړ", "Zher", 0xFFFDD835, "Sun", "لمر", "sun"),
      ColorItem("c_black", "Black", "تور", "Tor", 0xFF212121, "Night Sky", "شپه", "moon"),
      ColorItem("c_white", "White", "سپین", "Speen", 0xFFF5F5F5, "Snow", "واوره", "snow"),
      ColorItem("c_orange", "Orange", "نارنجي", "Naa-ran-ji", 0xFFFB8C00, "Orange Fruit", "نارنج", "orange"),
      ColorItem("c_purple", "Purple", "بنفش", "Ba-nafsh", 0xFF8E24AA, "Grapes", "انګور", "grapes"),
      ColorItem("c_pink", "Pink", "ګلابي", "Gu-laa-bee", 0xFFEC407A, "Flower", "ګل", "flower"),
      ColorItem("c_brown", "Brown", "نسواري", "Nas-waa-ri", 0xFF795548, "Tree Trunk", "ونه", "tree"),
    )

  val animals: List<AnimalItem> =
    listOf(
      AnimalItem("a_lion", "Lion", "زمری", "Zma-ray", "Roar!", "غرېدل!", "Strong golden cat called the king of animals.", "ځواکمن ژېړ حیوان چې د ځنګل پاچا بلل کېږي.", "lion"),
      AnimalItem("a_elephant", "Elephant", "فیل", "Feel", "Trumpet!", "شپېلۍ غږ!", "Gentle giant with a long trunk and big ears.", "مهربان لوی حیوان چې اوږد خرطوم لري.", "elephant"),
      AnimalItem("a_cat", "Cat", "پيشو", "Pee-sho", "Meow!", "میاو!", "Soft playful pet that loves naps.", "پسته او خوږه پيشو چې لوبې خوښوي.", "cat"),
      AnimalItem("a_dog", "Dog", "سپی", "Spay", "Woof!", "غپ غپ!", "Friendly, loyal animal that loves running.", "وفادار او مهربان حیوان.", "dog"),
      AnimalItem("a_cow", "Cow", "غوا", "Ghwa", "Moo!", "موو!", "Farm animal that gives us fresh milk.", "د کروندې حیوان چې موږ ته تازه شیدې راکوي.", "cow"),
      AnimalItem("a_horse", "Horse", "آس", "Aas", "Neigh!", "شیهه!", "Fast and noble runner.", "تېز منډه وهونکی او هوښیار حیوان.", "horse"),
      AnimalItem("a_sheep", "Sheep", "پسه", "Psa", "Baa!", "بې بې!", "Fluffy farm animal that gives soft wool.", "پوست وړین حیوان چې موږ ته وړۍ راکوي.", "sheep"),
      AnimalItem("a_goat", "Goat", "وزه", "Wza", "Maa!", "مې مې!", "Cheerful climber that loves green leaves.", "چالاک حیوان چې شنې پاڼې خوري.", "goat"),
      AnimalItem("a_camel", "Camel", "اوښ", "Osh", "Grumble!", "غږ کوي!", "Strong desert traveler that saves water.", "صبرناک حیوان چې په دښتو کې سفر کوي.", "camel"),
      AnimalItem("a_rabbit", "Rabbit", "سوی", "Soy", "Squeak!", "نرم غږ!", "Cute hopper with two long ears.", "کوچنی سپین یا خړ حیوان چې اوږده غوږونه لري.", "rabbit"),
      AnimalItem("a_monkey", "Monkey", "بیزو", "Bee-zo", "Ooh ooh!", "او او!", "Playful tree climber that loves bananas.", "شوخ حیوان چې په ونو خېژي او کیلې خوښوي.", "monkey"),
      AnimalItem("a_bird", "Bird", "مرغه", "Mar-gha", "Tweet!", "چغ چغ!", "Has wings and sings cheerful songs in the sky.", "وزرونه لري او په هوا کې الوتنه کوي.", "bird"),
      AnimalItem("a_fish", "Fish", "کب", "Kab", "Splash!", "د اوبو غږ!", "Swims gracefully in rivers and oceans.", "په سیندونو او سمندرونو کې ژوند کوي.", "fish"),
      AnimalItem("a_tiger", "Tiger", "پړانګ", "Prang", "Grrr!", "غرېدل!", "Big orange cat with dark stripes.", "تېز خط لرونکی پړانګ.", "tiger"),
      AnimalItem("a_bear", "Bear", "ایږ", "Yizh", "Growl!", "غور غور!", "Big furry forest animal that loves honey.", "لوی ځنګلي حیوان چې شات خوښوي.", "bear"),
    )

  val produce: List<ProduceItem> =
    listOf(
      // 10 Fruits
      ProduceItem("f_apple", true, "Apple", "مڼه", "Ma-na", "Crunchy and full of vitamins!", "خوږه مڼه د روغتیا لپاره ډېره ګټوره ده!", 0xFFE53935, "apple"),
      ProduceItem("f_banana", true, "Banana", "کیله", "Kee-la", "Gives quick energy for play!", "کیله ماشومانو ته ژر انرژي ورکوي!", 0xFFFDD835, "banana"),
      ProduceItem("f_orange", true, "Orange", "نارنج", "Naa-ranj", "Packed with Vitamin C!", "نارنج د ویټامین سي یوه غوره سرچینه ده!", 0xFFFB8C00, "orange"),
      ProduceItem("f_mango", true, "Mango", "آم", "Aam", "Sweet golden king of summer fruits!", "آم د اوړي خوږه او طلايي مېوه ده!", 0xFFFFB300, "mango"),
      ProduceItem("f_grapes", true, "Grapes", "انګور", "An-goor", "Afghanistan grows world-famous sweet grapes!", "د افغانستان خواږه انګور په نړۍ کې مشهور دي!", 0xFF8E24AA, "grapes"),
      ProduceItem("f_watermelon", true, "Watermelon", "هندواڼه", "Hin-dwaa-na", "Cool and refreshing in hot weather!", "هندواڼه په ګرمۍ کې بدن یخ ساتي!", 0xFF43A047, "watermelon"),
      ProduceItem("f_pomegranate", true, "Pomegranate", "انار", "A-naar", "Ruby seeds bursting with juice — Kandahar's pride!", "انار د کندهار نامتو سره، خوږه مېوه ده!", 0xFFD81B60, "pomegranate"),
      ProduceItem("f_strawberry", true, "Strawberry", "توت فرنګي", "Toot Fa-ran-gi", "Tiny red heart-shaped berry!", "توت فرنګي کوچنۍ سره او خوږه مېوه ده!", 0xFFE53935, "strawberry"),
      ProduceItem("f_peach", true, "Peach", "شفتالو", "Shaf-taa-lu", "Soft, fuzzy, and sweet!", "شفتالو پسته، بوی لرونکې او خوږه مېوه ده!", 0xFFFF8A65, "peach"),
      ProduceItem("f_pear", true, "Pear", "ناک", "Naak", "Juicy bell-shaped fruit!", "ناک اوبلن او خوږ خوند لري!", 0xFF7CB342, "pear"),
      // 8 Vegetables
      ProduceItem("v_potato", false, "Potato", "کچالو", "Ka-chaa-lu", "Grows underground and makes tasty meals!", "کچالو تر خاورې لاندې وده کوي او خوندور دي!", 0xFF8D6E63, "potato"),
      ProduceItem("v_tomato", false, "Tomato", "بانجان رومي / ټماټر", "Tmaa-tar", "Bright red and juicy for salads!", "ټماټر سره او د سلاد لپاره ډېر ښه دي!", 0xFFE53935, "tomato"),
      ProduceItem("v_carrot", false, "Carrot", "ګازره", "Gaa-za-ra", "Crunchy orange root that helps your eyes!", "ګازره د سترګو د روغتیا لپاره ډېره ګټوره ده!", 0xFFFB8C00, "carrot"),
      ProduceItem("v_cucumber", false, "Cucumber", "بادرنګ", "Baad-rang", "Cool, green, and crisp!", "بادرنګ شین او یخ سابه دي!", 0xFF43A047, "cucumber"),
      ProduceItem("v_onion", false, "Onion", "پیاز", "Pi-yaaz", "Adds flavor to delicious dishes!", "پیاز خوړو ته خوند ورکوي!", 0xFFAB47BC, "onion"),
      ProduceItem("v_spinach", false, "Spinach", "پالک", "Paa-lak", "Green leaves that build strong muscles!", "پالک د بدن غړي پیاوړي کوي!", 0xFF2E7D32, "spinach"),
      ProduceItem("v_pepper", false, "Pepper", "مرچ", "March", "Colorful crunch — green, yellow, or red!", "مرچ په شنو، ژېړو او سرو رنګونو کې وي!", 0xFF43A047, "pepper"),
      ProduceItem("v_eggplant", false, "Eggplant", "تور بانجان", "Tor Baan-jaan", "Shiny purple vegetable!", "تور بانجان ځلیدونکی بنفش رنګ لري!", 0xFF6A1B9A, "eggplant"),
    )

  val vocabCategories: List<VocabCategory> =
    listOf(
      VocabCategory(VocabCategoryId.FAMILY, "کورنۍ", "Family", 0xFF1E88E5, "family"),
      VocabCategory(VocabCategoryId.HOME, "کور", "Home", 0xFF43A047, "home"),
      VocabCategory(VocabCategoryId.SCHOOL, "ښوونځی", "School", 0xFFFB8C00, "school"),
      VocabCategory(VocabCategoryId.CLASSROOM, "ټولګی", "Classroom", 0xFF8E24AA, "book"),
      VocabCategory(VocabCategoryId.FOOD, "خواړه", "Food", 0xFFE53935, "apple"),
      VocabCategory(VocabCategoryId.CLOTHES, "جامې", "Clothes", 0xFFEC407A, "shirt"),
      VocabCategory(VocabCategoryId.BODY_PARTS, "د بدن غړي", "Body Parts", 0xFF00897B, "heart"),
      VocabCategory(VocabCategoryId.TRANSPORTATION, "ترانسپورت", "Transportation", 0xFF3949AB, "car"),
      VocabCategory(VocabCategoryId.NATURE, "طبیعت", "Nature", 0xFF2E7D32, "mountain"),
      VocabCategory(VocabCategoryId.WEATHER, "هوا", "Weather", 0xFF039BE5, "sun"),
      VocabCategory(VocabCategoryId.DAILY_ACTIVITIES, "ورځني کارونه", "Daily Activities", 0xFFF4511E, "star"),
      VocabCategory(VocabCategoryId.GREETINGS, "سلام او ادب", "Greetings", 0xFF7B1FA2, "smile"),
      VocabCategory(VocabCategoryId.COMMON_PHRASES, "ورځنۍ جملې", "Common English Phrases", 0xFF1565C0, "lamp"),
    )

  val vocabWords: List<VocabWord> =
    listOf(
      // Family
      VocabWord("w_fam_1", VocabCategoryId.FAMILY, "Mother", "مور", "Moor", "My mother is kind.", "زما مور مهربانه ده.", "family"),
      VocabWord("w_fam_2", VocabCategoryId.FAMILY, "Father", "پلار", "Plaar", "My father reads with me.", "زما پلار زما سره لولي.", "family"),
      VocabWord("w_fam_3", VocabCategoryId.FAMILY, "Brother", "ورور", "Wror", "My brother plays ball.", "زما ورور توپ لوبه کوي.", "ball"),
      VocabWord("w_fam_4", VocabCategoryId.FAMILY, "Sister", "خور", "Khor", "My sister draws flowers.", "زما خور ګلونه انځوروي.", "flower"),
      VocabWord("w_fam_5", VocabCategoryId.FAMILY, "Grandmother", "نیا", "Nyaa", "Grandmother tells stories.", "نیا خوږې کیسې کوي.", "book"),
      // Home
      VocabWord("w_hom_1", VocabCategoryId.HOME, "House", "کور", "Kor", "Our house is clean.", "زموږ کور پاک دی.", "home"),
      VocabWord("w_hom_2", VocabCategoryId.HOME, "Door", "دروازه", "Dar-waa-za", "Please open the door.", "مهرباني وکړئ دروازه پرانیزئ.", "door"),
      VocabWord("w_hom_3", VocabCategoryId.HOME, "Table", "مېز", "Mez", "The book is on the table.", "کتاب پر مېز دی.", "table"),
      VocabWord("w_hom_4", VocabCategoryId.HOME, "Lamp", "څراغ", "Tsaa-ragh", "Turn on the lamp.", "څراغ روښانه کړه.", "lamp"),
      // School
      VocabWord("w_sch_1", VocabCategoryId.SCHOOL, "School", "ښوونځی", "Sho-wan-zay", "I go to school happily.", "زه په خوښۍ ښوونځي ته ځم.", "school"),
      VocabWord("w_sch_2", VocabCategoryId.SCHOOL, "Teacher", "ښوونکی", "Sho-wan-kay", "Our teacher helps us.", "زموږ ښوونکی موږ سره مرسته کوي.", "school"),
      VocabWord("w_sch_3", VocabCategoryId.SCHOOL, "Student", "زده کوونکی", "Zda-ko-wan-kay", "I am a good student.", "زه یو ښه زده کوونکی یم.", "star"),
      VocabWord("w_sch_4", VocabCategoryId.SCHOOL, "Friend", "ملګری", "Mal-ga-ray", "Let us share with a friend.", "راځئ له ملګري سره شریک کړو.", "smile"),
      // Classroom
      VocabWord("w_cls_1", VocabCategoryId.CLASSROOM, "Book", "کتاب", "Ki-taab", "Read a story book.", "د کیسې کتاب ولوله.", "book"),
      VocabWord("w_cls_2", VocabCategoryId.CLASSROOM, "Pen", "قلم", "Qa-lam", "Write neatly with a pen.", "په قلم پاکه لیکنه وکړه.", "pen"),
      VocabWord("w_cls_3", VocabCategoryId.CLASSROOM, "Bag", "بکس", "Baks", "Pack your school bag.", "د ښوونځي بکس دې وتړه.", "basket"),
      VocabWord("w_cls_4", VocabCategoryId.CLASSROOM, "Board", "تخته", "Takh-ta", "Look at the classroom board.", "د ټولګي تختې ته وګوره.", "school"),
      // Food
      VocabWord("w_fod_1", VocabCategoryId.FOOD, "Bread", "ډوډۍ", "Do-dai", "Warm bread tastes great.", "توده ډوډۍ ډېره خوندوره وي.", "cake"),
      VocabWord("w_fod_2", VocabCategoryId.FOOD, "Milk", "شیدې", "Shee-day", "Drink milk every morning.", "هر سهار شیدې وڅښه.", "milk"),
      VocabWord("w_fod_3", VocabCategoryId.FOOD, "Water", "اوبه", "O-ba", "Drink clean water.", "پاکې اوبه وڅښه.", "cup"),
      VocabWord("w_fod_4", VocabCategoryId.FOOD, "Tea", "چائ", "Chai", "Afghan green tea is famous.", "افغاني شین چائ مشهور دی.", "cup"),
      // Clothes
      VocabWord("w_clo_1", VocabCategoryId.CLOTHES, "Shirt", "کمیس", "Ka-mees", "Wear a clean shirt.", "پاک کمیس واغونده.", "shirt"),
      VocabWord("w_clo_2", VocabCategoryId.CLOTHES, "Hat", "خولۍ", "Kho-lai", "Wear your hat in the sun.", "په لمر کې خولۍ په سر کړه.", "shirt"),
      VocabWord("w_clo_3", VocabCategoryId.CLOTHES, "Shoes", "بوټان", "Boo-taan", "Tie your shoes neatly.", "خپل بوټان سم وتړه.", "shirt"),
      // Body parts
      VocabWord("w_bod_1", VocabCategoryId.BODY_PARTS, "Eye", "سترګه", "Star-ga", "We see colors with our eyes.", "موږ په سترګو رنګونه وینو.", "glasses"),
      VocabWord("w_bod_2", VocabCategoryId.BODY_PARTS, "Hand", "لاس", "Laas", "Wash your hands before eating.", "تر خوړو مخکې خپل لاسونه ومینځئ.", "soap"),
      VocabWord("w_bod_3", VocabCategoryId.BODY_PARTS, "Heart", "زړه", "Zra", "A kind heart brings joy.", "مهربان زړه خوښي راوړي.", "heart"),
      VocabWord("w_bod_4", VocabCategoryId.BODY_PARTS, "Ear", "غوږ", "Ghwag", "Listen carefully with your ears.", "په غوږونو په غور واوره.", "smile"),
      // Transportation
      VocabWord("w_trn_1", VocabCategoryId.TRANSPORTATION, "Car", "موټر", "Mo-tar", "The blue car drives safely.", "آبي موټر په احتیاط ځي.", "car"),
      VocabWord("w_trn_2", VocabCategoryId.TRANSPORTATION, "Bus", "بس", "Bas", "Children ride the school bus.", "ماشومان په بس کې ځي.", "car"),
      VocabWord("w_trn_3", VocabCategoryId.TRANSPORTATION, "Bicycle", "بایسکل", "Bai-si-kal", "Riding a bicycle is fun exercise!", "بایسکل چلول ښه ورزش دی!", "car"),
      // Nature
      VocabWord("w_nat_1", VocabCategoryId.NATURE, "Mountain", "غر", "Ghar", "Tall mountains touch the clouds.", "لوړ غرونه وریځو ته رسېږي.", "mountain"),
      VocabWord("w_nat_2", VocabCategoryId.NATURE, "Tree", "ونه", "Wa-na", "Trees give us shade and air.", "ونې موږ ته سیوری او پاکه هوا راکوي.", "tree"),
      VocabWord("w_nat_3", VocabCategoryId.NATURE, "Flower", "ګل", "Gul", "Smell the bright pink flower.", "ګلابي ګل بوی کړه.", "flower"),
      VocabWord("w_nat_4", VocabCategoryId.NATURE, "Moon", "سپوږمۍ", "Spozh-mai", "The moon glows at night.", "سپوږمۍ د شپې ځلېږي.", "moon"),
      // Weather
      VocabWord("w_wea_1", VocabCategoryId.WEATHER, "Sun", "لمر", "Lmar", "Today is sunny and bright.", "نن هوا لمرینه او روښانه ده.", "sun"),
      VocabWord("w_wea_2", VocabCategoryId.WEATHER, "Rain", "باران", "Baa-raan", "Rain helps flowers grow.", "باران له ګلونو سره په وده کې مرسته کوي.", "rain"),
      VocabWord("w_wea_3", VocabCategoryId.WEATHER, "Snow", "واوره", "Waa-wra", "White snow covers the peaks.", "سپینه واوره پر غرونو پرېوځي.", "snow"),
      VocabWord("w_wea_4", VocabCategoryId.WEATHER, "Cloud", "وریځ", "Wredz", "Soft white clouds float above.", "پستې سپینې وریځې په اسمان کې دي.", "cloud"),
      // Daily activities
      VocabWord("w_act_1", VocabCategoryId.DAILY_ACTIVITIES, "Read", "لوستل", "Lwas-tal", "I read every day.", "زه هره ورځ لولم.", "book"),
      VocabWord("w_act_2", VocabCategoryId.DAILY_ACTIVITIES, "Write", "لیکل", "Lee-kal", "I write my letters neatly.", "زه خپل توري پاک لیکم.", "pen"),
      VocabWord("w_act_3", VocabCategoryId.DAILY_ACTIVITIES, "Play", "لوبې کول", "Lo-bay ka-wal", "Let us play and learn!", "راځئ لوبې او زده کړه وکړو!", "ball"),
      VocabWord("w_act_4", VocabCategoryId.DAILY_ACTIVITIES, "Wash", "مینځل", "Meen-dzal", "Wash hands with soap.", "لاسونه په صابون ومینځئ.", "soap"),
      // Greetings
      VocabWord("w_grt_1", VocabCategoryId.GREETINGS, "Hello / Peace be upon you", "سلام علیکم", "Sa-laam Alai-kum", "Hello, my friend!", "سلام علیکم، ملګریه!", "smile"),
      VocabWord("w_grt_2", VocabCategoryId.GREETINGS, "Good morning", "سهار مو پخیر", "Sa-haar mo pa-khair", "Good morning, teacher!", "سهار مو پخیر، ښوونکیه!", "sun"),
      VocabWord("w_grt_3", VocabCategoryId.GREETINGS, "Thank you", "مننه", "Ma-na-na", "Thank you very much!", "ډېره مننه!", "heart"),
      VocabWord("w_grt_4", VocabCategoryId.GREETINGS, "Please", "مهرباني وکړئ", "Mehr-baa-ni wa-krai", "Please help me.", "مهرباني وکړئ ما سره مرسته وکړئ.", "smile"),
      // Common English phrases
      VocabWord("w_phr_1", VocabCategoryId.COMMON_PHRASES, "How are you?", "تاسو څنګه یاست؟", "How aar yoo?", "Hello! How are you today?", "سلام! نن تاسو څنګه یاست؟", "smile"),
      VocabWord("w_phr_2", VocabCategoryId.COMMON_PHRASES, "I am fine, thank you.", "زه ښه یم، مننه.", "Ai am fain, thank yoo", "I am fine, thank you!", "زه ښه یم، مننه!", "star"),
      VocabWord("w_phr_3", VocabCategoryId.COMMON_PHRASES, "What is your name?", "ستاسو نوم څه دی؟", "Wat iz yor neim?", "Hi! What is your name?", "سلام! ستاسو نوم څه دی؟", "family"),
      VocabWord("w_phr_4", VocabCategoryId.COMMON_PHRASES, "Good job!", "آفرین!", "Gud jaab!", "You finished the lesson. Good job!", "تا درس بشپړ کړ. آفرین!", "star"),
    )

  val games: List<GameInfo> =
    listOf(
      GameInfo(GameId.ALPHABET_MATCH, "د الفبا یوځای کول", "Alphabet Matching", "توري له اړونده کلمو سره وتړئ", "Match letters with their example words", 0xFF1E88E5, "book", AgeGroup.AGES_3_5),
      GameInfo(GameId.NUMBER_MATCH, "د شمېرو یوځای کول", "Number Matching", "شمېرې له کلمو سره ونښلوئ", "Match numbers to their bilingual words", 0xFF43A047, "star", AgeGroup.AGES_3_5),
      GameInfo(GameId.COLOR_RECOGNITION, "د رنګونو پېژندنه", "Color Recognition", "سم رنګ په چټکۍ ومومئ", "Spot the matching color splash", 0xFFE53935, "flower", AgeGroup.AGES_3_5),
      GameInfo(GameId.ANIMAL_ID, "د حیواناتو پېژندنه", "Animal Identification", "حیوان له انځور او غږه وپېژنئ", "Identify friendly animals by picture", 0xFFFB8C00, "lion", AgeGroup.AGES_3_5),
      GameInfo(GameId.WORD_MATCH, "د کلمو یوځای کول", "Word Matching", "پښتو او انګلیسي کلمې یوځای کړئ", "Match Pashto and English words", 0xFF8E24AA, "lamp", AgeGroup.AGES_6_8),
      GameInfo(GameId.FIND_LETTER, "سم توری ومومئ", "Find the Correct Letter", "د کلمې لومړی توری غوره کړئ", "Find the matching Pashto or English letter", 0xFF00897B, "apple", AgeGroup.AGES_6_8),
      GameInfo(GameId.MISSING_LETTER, "ورک توری بشپړ کړئ", "Complete the Missing Letter", "په کلمه کې تش ځای ډک کړئ", "Fill in the missing letter to spell words", 0xFF3949AB, "pen", AgeGroup.AGES_6_8),
      GameInfo(GameId.COUNT_OBJECTS, "شیان وشمېرئ", "Count the Objects", "رنګین انځورونه وشمېرئ", "Count colorful objects on screen", 0xFFF4511E, "pomegranate", AgeGroup.AGES_3_5),
      GameInfo(GameId.SIMPLE_MATH, "ساده ریاضي لوبه", "Simple Math Game", "جمع، تفریق او ضرب حل کړئ", "Solve fun visual math puzzles", 0xFF1565C0, "abacus", AgeGroup.AGES_6_8),
      GameInfo(GameId.MEMORY_CARDS, "د حافظې کارتونه", "Memory Card Matching", "ورته کارتونه یاد وساتئ", "Flip cards to find matching pairs", 0xFF7B1FA2, "butterfly", AgeGroup.AGES_6_8),
      GameInfo(GameId.PICTURE_RECOGNITION, "د انځور پېژندنه", "Picture Recognition", "انځور ته وګورئ او نوم یې غوره کړئ", "Look at the cartoon & pick its name", 0xFF2E7D32, "elephant", AgeGroup.AGES_3_5),
      GameInfo(GameId.ENGLISH_CHALLENGE, "د انګلیسي کلمو ننګونه", "English Vocabulary Challenge", "د ورځني انګلیسي پوښتنې حل کړئ", "Test everyday English words & phrases", 0xFFD81B60, "school", AgeGroup.AGES_9_12),
    )

  val achievements: List<AchievementDefinition> =
    listOf(
      AchievementDefinition("badge_first_lesson", "لومړی درس بشپړ شو", "First Lesson Completed", "خپل لومړی درس مو بشپړ کړ!", "Completed your very first lesson!", "star", 0xFFFFB300),
      AchievementDefinition("badge_alphabet_master", "د الفبا استاد", "Alphabet Master", "په الفبا کې ۵ درسونه بشپړ کړئ", "Practice both Pashto & English alphabets!", "book", 0xFF1E88E5),
      AchievementDefinition("badge_number_champion", "د شمېرو اتل", "Number Champion", "د شمېرو او ریاضي درسونه بشپړ کړئ", "Complete Numbers & Math challenges!", "abacus", 0xFF43A047),
      AchievementDefinition("badge_english_learner", "د انګلیسي زده کوونکی", "English Learner", "د ورځنیو کلمو درسونه بشپړ کړئ", "Explore everyday English vocabulary!", "school", 0xFF8E24AA),
      AchievementDefinition("badge_game_master", "د لوبو اتل", "Game Master", "لږ تر لږه ۳ بېلابېلې لوبې وګټئ", "Win at least 3 different educational games!", "butterfly", 0xFFFB8C00),
      AchievementDefinition("badge_daily_champion", "د ورځې اتل", "Daily Learning Champion", "د نن ورځې ټول ستوري وګټئ", "Stay active and complete today's goal!", "sun", 0xFFD81B60),
    )
}
