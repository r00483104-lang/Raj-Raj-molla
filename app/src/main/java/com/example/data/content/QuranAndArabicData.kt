package com.example.data.content

import com.example.model.ArabicQaidaLetter
import com.example.model.QuranAyah
import com.example.model.QuranSurah
import com.example.model.QuranicRoot
import com.example.model.TajweedRule
import com.example.model.UrduResource
import com.example.model.WordMeaning

object QuranAndArabicData {

    val surahs: List<QuranSurah> = listOf(
        QuranSurah(
            number = 1,
            arabicName = "سورة الفاتحة",
            englishName = "Al-Fatihah",
            meaning = "The Opening",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 7,
            juzNumber = 1,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "بِسْمِ ٱللَّهِ ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ",
                    indoPakText = "بِسْمِ اللّٰهِ الرَّحْمٰنِ الرَّحِيْمِ",
                    transliteration = "Bismillāhir-Raḥmānir-Raḥīm",
                    englishTranslation = "In the name of Allah, the Entirely Merciful, the Especially Merciful.",
                    urduTranslation = "شروع اللہ کے نام سے جو بڑا مہربان نہایت رحم والا ہے۔",
                    bengaliTranslation = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে শুরু করছি।",
                    tafsirNote = "Every noble action and Surah (save At-Tawbah) opens with Bismillah, grounding the believer in Allah's encompassing mercy (Rahmah).",
                    wordByWord = listOf(
                        WordMeaning("بِسْمِ", "Bismi", "In the name of", "نام سے"),
                        WordMeaning("اللَّهِ", "Allahi", "Allah", "اللہ کے"),
                        WordMeaning("الرَّحْمَٰنِ", "Ar-Rahman", "Most Gracious", "بڑا مہربان"),
                        WordMeaning("الرَّحِيمِ", "Ar-Rahim", "Most Merciful", "نہایت رحم والا")
                    ),
                    audioKey = "001001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "ٱلْحَمْدُ لِلَّهِ رَبِّ ٱلْعَـٰلَمِينَ",
                    indoPakText = "اَلْحَمْدُ لِلّٰهِ رَبِّ الْعٰلَمِيْنَ",
                    transliteration = "Al-ḥamdu lillāhi Rabbil-‘ālamīn",
                    englishTranslation = "[All] praise is [due] to Allah, Lord of the worlds.",
                    urduTranslation = "سب تعریفیں اللہ کے لیے ہیں جو تمام جہانوں کا پالنے والا ہے۔",
                    bengaliTranslation = "সমস্ত প্রশংসা জগতসমূহের প্রতিপালক আল্লাহর জন্য।",
                    tafsirNote = "Hamd unites praise with love and gratitude. Rabb signifies the One who creates, nourishes, and guides all realms of existence.",
                    wordByWord = listOf(
                        WordMeaning("الْحَمْدُ", "Al-hamdu", "All praise", "سب تعریف"),
                        WordMeaning("لِلَّهِ", "Lillahi", "for Allah", "اللہ کے لیے"),
                        WordMeaning("رَبِّ", "Rabbi", "Lord/Sustainer", "پالنے والا"),
                        WordMeaning("الْعَالَمِينَ", "Al-'alamin", "of the worlds", "تمام جہانوں کا")
                    ),
                    audioKey = "001002"
                ),
                QuranAyah(
                    numberInSurah = 3,
                    uthmaniText = "ٱلرَّحْمَـٰنِ ٱلرَّحِيمِ",
                    indoPakText = "الرَّحْمٰنِ الرَّحِيْمِ",
                    transliteration = "Ar-Raḥmānir-Raḥīm",
                    englishTranslation = "The Entirely Merciful, the Especially Merciful.",
                    urduTranslation = "بڑا مہربان نہایت رحم فرمانے والا ہے۔",
                    bengaliTranslation = "পরম করুণাময়, অতি দয়ালু।",
                    tafsirNote = "Reiterates that Allah's Lordship over creation is rooted first and foremost in boundless mercy, inspiring hope rather than despair.",
                    wordByWord = listOf(
                        WordMeaning("الرَّحْمَٰنِ", "Ar-Rahman", "Entirely Merciful", "بڑا مہربان"),
                        WordMeaning("الرَّحِيمِ", "Ar-Rahim", "Especially Merciful", "نہایت رحم والا")
                    ),
                    audioKey = "001003"
                ),
                QuranAyah(
                    numberInSurah = 4,
                    uthmaniText = "مَـٰلِكِ يَوْمِ ٱلدِّينِ",
                    indoPakText = "مٰلِكِ يَوْمِ الدِّيْنِ",
                    transliteration = "Māliki yawmid-dīn",
                    englishTranslation = "Sovereign of the Day of Recompense.",
                    urduTranslation = "بدلے کے دن (قیامت) کا مالک ہے۔",
                    bengaliTranslation = "বিচার দিনের মালিক।",
                    tafsirNote = "Balances hope with accountability: on the Day of Judgment, every earthly authority fades and only Allah's perfect justice remains.",
                    wordByWord = listOf(
                        WordMeaning("مَالِكِ", "Maliki", "Master/Sovereign", "مالک"),
                        WordMeaning("يَوْمِ", "Yawmi", "of the Day", "دن کا"),
                        WordMeaning("الدِّينِ", "Ad-din", "of Judgment", "بدلے/جزا")
                    ),
                    audioKey = "001004"
                ),
                QuranAyah(
                    numberInSurah = 5,
                    uthmaniText = "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ",
                    indoPakText = "اِيَّاكَ نَعْبُدُ وَاِيَّاكَ نَسْتَعِيْنُ",
                    transliteration = "Iyyāka na‘budu wa iyyāka nasta‘īn",
                    englishTranslation = "It is You we worship and You we ask for help.",
                    urduTranslation = "ہم تیری ہی عبادت کرتے ہیں اور تجھی سے مدد مانگتے ہیں۔",
                    bengaliTranslation = "আমরা শুধু তোমারই ইবাদত করি এবং তোমারই সাহায্য চাই।",
                    tafsirNote = "The pivot of Al-Fatihah: sincerity in worship (Ibadah) paired with complete reliance on Allah's aid (Isti'anah).",
                    wordByWord = listOf(
                        WordMeaning("إِيَّاكَ", "Iyyaka", "You alone", "تیری ہی"),
                        WordMeaning("نَعْبُدُ", "Na'budu", "we worship", "ہم عبادت کرتے ہیں"),
                        WordMeaning("وَإِيَّاكَ", "Wa iyyaka", "and You alone", "اور تجھی سے"),
                        WordMeaning("نَسْتَعِينُ", "Nasta'in", "we seek help", "ہم مدد چاہتے ہیں")
                    ),
                    audioKey = "001005"
                ),
                QuranAyah(
                    numberInSurah = 6,
                    uthmaniText = "ٱهْدِنَا ٱلصِّرَٰطَ ٱلْمُسْتَقِيمَ",
                    indoPakText = "اِهْدِنَا الصِّرَاطَ الْمُسْتَقِيْمَ",
                    transliteration = "Ihdinaṣ-ṣirāṭal-mustaqīm",
                    englishTranslation = "Guide us to the straight path.",
                    urduTranslation = "ہمیں سیدھے راستے کی ہدایت عطا فرما۔",
                    bengaliTranslation = "আমাদেরকে সরল পথ দেখাও।",
                    tafsirNote = "The greatest supplication a human can make: constant guidance in belief, clarity, and daily character.",
                    wordByWord = listOf(
                        WordMeaning("اهْدِنَا", "Ihdina", "Guide us", "ہمیں ہدایت دے"),
                        WordMeaning("الصِّرَاطَ", "As-sirata", "to the path", "راستہ"),
                        WordMeaning("الْمُسْتَقِيمَ", "Al-mustaqim", "the straight", "سیدھا")
                    ),
                    audioKey = "001006"
                ),
                QuranAyah(
                    numberInSurah = 7,
                    uthmaniText = "صِرَٰطَ ٱلَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ ٱلْمَغْضُوبِ عَلَيْهِمْ وَلَا ٱلضَّآلِّينَ",
                    indoPakText = "صِرَاطَ الَّذِيْنَ اَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوْبِ عَلَيْهِمْ وَلَا الضَّآلِّيْنَ",
                    transliteration = "Ṣirāṭal-ladhīna an‘amta ‘alayhim ghayril-maghḍūbi ‘alayhim wa laḍ-ḍāllīn",
                    englishTranslation = "The path of those upon whom You have bestowed favor, not of those who have evoked anger or of those who are astray.",
                    urduTranslation = "ان لوگوں کا راستہ جن پر تو نے انعام فرمایا، نہ ان کا جن پر غضب ہوا اور نہ گمراہوں کا۔",
                    bengaliTranslation = "তাদের পথ যাদেরকে তুমি নিয়ামত দিয়েছ, তাদের নয় যারা ক্রোধের শিকার ও পথভ্রষ্ট।",
                    tafsirNote = "Those blessed with favor are the Prophets, truthful ones, martyrs, and the righteous (Quran 4:69).",
                    wordByWord = listOf(
                        WordMeaning("صِرَاطَ", "Sirata", "Path of", "راستہ"),
                        WordMeaning("أَنْعَمْتَ", "An'amta", "You favored", "تو نے انعام کیا"),
                        WordMeaning("عَلَيْهِمْ", "'Alayhim", "upon them", "ان پر")
                    ),
                    audioKey = "001007"
                )
            )
        ),
        QuranSurah(
            number = 94,
            arabicName = "سورة الشرح",
            englishName = "Ash-Sharh",
            meaning = "The Relief",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 8,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "أَلَمْ نَشْرَحْ لَكَ صَدْرَكَ",
                    indoPakText = "اَلَمْ نَشْرَحْ لَكَ صَدْرَكَ",
                    transliteration = "Alam nashraḥ laka ṣadrak",
                    englishTranslation = "Did We not expand for you, [O Muhammad], your breast?",
                    urduTranslation = "کیا ہم نے آپ کا سینہ آپ کے لیے کھول نہیں دیا؟",
                    bengaliTranslation = "আমি কি আপনার বক্ষ প্রশস্ত করে দেইনি?",
                    tafsirNote = "Reminds the Prophet ﷺ—and every weary believer—that Allah fills the heart with light, resilience, and peace.",
                    wordByWord = listOf(
                        WordMeaning("أَلَمْ", "Alam", "Did not", "کیا نہیں"),
                        WordMeaning("نَشْرَحْ", "Nashrah", "We expand", "ہم نے کھولا"),
                        WordMeaning("صَدْرَكَ", "Sadrak", "your chest/heart", "آپ کا سینہ")
                    ),
                    audioKey = "094001"
                ),
                QuranAyah(
                    numberInSurah = 5,
                    uthmaniText = "فَإِنَّ مَعَ ٱلْعُسْرِ يُسْرًا",
                    indoPakText = "فَاِنَّ مَعَ الْعُسْرِ يُسْرًا",
                    transliteration = "Fa inna ma‘al-‘usri yusrā",
                    englishTranslation = "For indeed, with hardship [will be] ease.",
                    urduTranslation = "پس بے شک مشکل کے ساتھ آسانی ہے۔",
                    bengaliTranslation = "অতএব নিশ্চয়ই কষ্টের সাথে স্বস্তি রয়েছে।",
                    tafsirNote = "Notice Allah says 'with' (ma'a) hardship comes ease—not merely after it. One hardship cannot defeat two eases.",
                    wordByWord = listOf(
                        WordMeaning("فَإِنَّ", "Fa inna", "For indeed", "پس بے شک"),
                        WordMeaning("مَعَ", "Ma'a", "with", "ساتھ"),
                        WordMeaning("الْعُسْرِ", "Al-'usri", "the hardship", "مشکل"),
                        WordMeaning("يُسْرًا", "Yusra", "ease", "آسانی")
                    ),
                    audioKey = "094005"
                ),
                QuranAyah(
                    numberInSurah = 6,
                    uthmaniText = "إِنَّ مَعَ ٱلْعُسْرِ يُسْرًا",
                    indoPakText = "اِنَّ مَعَ الْعُسْرِ يُسْرًا",
                    transliteration = "Inna ma‘al-‘usri yusrā",
                    englishTranslation = "Indeed, with hardship [will be] ease.",
                    urduTranslation = "یقیناً مشکل کے ساتھ آسانی ہے۔",
                    bengaliTranslation = "নিশ্চয়ই কষ্টের সাথে স্বস্তি রয়েছে।",
                    tafsirNote = "The repetition confirms a divine promise: ease is woven directly into seasons of trial.",
                    wordByWord = listOf(
                        WordMeaning("إِنَّ", "Inna", "Indeed", "یقیناً"),
                        WordMeaning("الْعُسْرِ", "Al-'usri", "the hardship", "مشکل"),
                        WordMeaning("يُسْرًا", "Yusra", "ease", "آسانی")
                    ),
                    audioKey = "094006"
                )
            )
        ),
        QuranSurah(
            number = 103,
            arabicName = "سورة العصر",
            englishName = "Al-Asr",
            meaning = "The Declining Day",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 3,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "وَٱلْعَصْرِ",
                    indoPakText = "وَالْعَصْرِ",
                    transliteration = "Wal-‘aṣr",
                    englishTranslation = "By time,",
                    urduTranslation = "زمانے کی قسم،",
                    bengaliTranslation = "সময়ের শপথ,",
                    tafsirNote = "Allah swears by Time—the priceless capital of human life.",
                    wordByWord = listOf(
                        WordMeaning("وَالْعَصْرِ", "Wal-'asr", "By time", "زمانے کی قسم")
                    ),
                    audioKey = "103001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "إِنَّ ٱلْإِنسَـٰنَ لَفِى خُسْرٍ",
                    indoPakText = "اِنَّ الْاِنْسَانَ لَفِيْ خُسْرٍ",
                    transliteration = "Innal-insāna lafī khusr",
                    englishTranslation = "Indeed, mankind is in loss,",
                    urduTranslation = "بے شک انسان خسارے میں ہے،",
                    bengaliTranslation = "নিশ্চয়ই মানুষ ক্ষতির মধ্যে রয়েছে,",
                    tafsirNote = "Without purpose, passing moments slip away into regret.",
                    wordByWord = listOf(
                        WordMeaning("الْإِنسَانَ", "Al-insan", "mankind", "انسان"),
                        WordMeaning("خُسْرٍ", "Khusr", "loss", "خسارہ")
                    ),
                    audioKey = "103002"
                ),
                QuranAyah(
                    numberInSurah = 3,
                    uthmaniText = "إِلَّا ٱلَّذِينَ ٱمَنُوا وَعَمِلُوا ٱلصَّـٰلِحَـٰتِ وَتَوَاصَوْا بِٱلْحَقِّ وَتَوَاصَوْا بِٱلصَّبْرِ",
                    indoPakText = "اِلَّا الَّذِيْنَ اٰمَنُوْا وَعَمِلُوا الصّٰلِحٰتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ",
                    transliteration = "Illal-ladhīna āmanū wa ‘amiluṣ-ṣāliḥāti wa tawāṣaw bil-ḥaqqi wa tawāṣaw biṣ-ṣabr",
                    englishTranslation = "Except for those who have believed and done righteous deeds and advised each other to truth and advised each other to patience.",
                    urduTranslation = "سوائے ان لوگوں کے جو ایمان لائے اور نیک عمل کیے اور آپس میں حق کی وصیت کی اور صبر کی تلقین کی۔",
                    bengaliTranslation = "তারা ব্যতীত যারা ঈমান এনেছে, সৎকর্ম করেছে এবং পরস্পরকে সত্য ও ধৈর্যের উপদেশ দিয়েছে।",
                    tafsirNote = "Imam al-Shafi'i noted that if people reflected deeply on this Surah alone, it would suffice them as guidance.",
                    wordByWord = listOf(
                        WordMeaning("آمَنُوا", "Amanu", "believed", "ایمان لائے"),
                        WordMeaning("الصَّالِحَاتِ", "As-salihat", "righteous deeds", "نیک عمل"),
                        WordMeaning("بِالْحَقِّ", "Bil-haqq", "to truth", "حق کی"),
                        WordMeaning("بِالصَّبْرِ", "Bis-sabr", "to patience", "صبر کی")
                    ),
                    audioKey = "103003"
                )
            )
        ),
        QuranSurah(
            number = 108,
            arabicName = "سورة الكوثر",
            englishName = "Al-Kawthar",
            meaning = "The Abundance",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 3,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "إِنَّآ أَعْطَيْنَـٰكَ ٱلْكَوْثَرَ",
                    indoPakText = "اِنَّاۤ اَعْطَيْنٰكَ الْكَوْثَرَ",
                    transliteration = "Innā a‘ṭaynākal-kawthar",
                    englishTranslation = "Indeed, We have granted you, [O Muhammad], al-Kawthar.",
                    urduTranslation = "بے شک ہم نے آپ کو کوثر (کثیر خیر) عطا فرمایا۔",
                    bengaliTranslation = "নিশ্চয়ই আমি আপনাকে কাওসার দান করেছি।",
                    tafsirNote = "Al-Kawthar signifies abundant goodness in this life and the great River of Paradise gifted to the Prophet ﷺ.",
                    wordByWord = listOf(
                        WordMeaning("أَعْطَيْنَاكَ", "A'taynaka", "We granted you", "ہم نے آپ کو عطا کیا"),
                        WordMeaning("الْكَوْثَرَ", "Al-Kawthar", "Abundance / River Kawthar", "حوضِ کوثر / کثیر خیر")
                    ),
                    audioKey = "108001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "فَصَلِّ لِرَبِّكَ وَٱنْحَرْ",
                    indoPakText = "فَصَلِّ لِرَبِّكَ وَانْحَرْ",
                    transliteration = "Faṣalli lirabbika wanḥar",
                    englishTranslation = "So pray to your Lord and sacrifice [to Him alone].",
                    urduTranslation = "پس اپنے رب کے لیے نماز پڑھیں اور قربانی کریں۔",
                    bengaliTranslation = "অতএব আপনার পালনকর্তার উদ্দেশ্যে সালাত আদায় করুন এবং কুরবানী করুন।",
                    tafsirNote = "True gratitude expresses itself through exclusive prayer and selfless sacrifice for Allah.",
                    wordByWord = listOf(
                        WordMeaning("فَصَلِّ", "Fasalli", "So pray", "پس نماز پڑھیں"),
                        WordMeaning("لِرَبِّكَ", "Lirabbika", "to your Lord", "اپنے رب کے لیے"),
                        WordMeaning("وَانْحَرْ", "Wanhar", "and sacrifice", "اور قربانی کریں")
                    ),
                    audioKey = "108002"
                ),
                QuranAyah(
                    numberInSurah = 3,
                    uthmaniText = "إِنَّ شَانِئَكَ هُوَ ٱلْأَبْتَرُ",
                    indoPakText = "اِنَّ شَانِئَكَ هُوَ الْاَبْتَرُ",
                    transliteration = "Inna shāni’aka huwal-abtar",
                    englishTranslation = "Indeed, your enemy is the one cut off.",
                    urduTranslation = "بے شک آپ کا دشمن ہی بے نام و نشان رہے گا۔",
                    bengaliTranslation = "নিশ্চয়ই আপনার প্রতি বিদ্বেষ পোষণকারীই নির্বংশ।",
                    tafsirNote = "The Prophet's ﷺ remembrance is honored across every Adhan worldwide, while his detractors vanished.",
                    wordByWord = listOf(
                        WordMeaning("شَانِئَكَ", "Shani'aka", "your enemy", "آپ کا دشمن"),
                        WordMeaning("الْأَبْتَرُ", "Al-abtar", "cut off", "بے نام و نشان")
                    ),
                    audioKey = "108003"
                )
            )
        ),
        QuranSurah(
            number = 112,
            arabicName = "سورة الإخلاص",
            englishName = "Al-Ikhlas",
            meaning = "The Sincerity",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 4,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "قُلْ هُوَ ٱللَّهُ أَحَدٌ",
                    indoPakText = "قُلْ هُوَ اللّٰهُ اَحَدٌ",
                    transliteration = "Qul huwallāhu aḥad",
                    englishTranslation = "Say, 'He is Allah, [who is] One,'",
                    urduTranslation = "کہہ دیجیے: وہ اللہ ایک ہے،",
                    bengaliTranslation = "বলুন, তিনি আল্লাহ, একক,",
                    tafsirNote = "The Prophet ﷺ taught that Surah Al-Ikhlas equals one-third of the Quran in meaning because it purely defines Tawheed.",
                    wordByWord = listOf(
                        WordMeaning("قُلْ", "Qul", "Say", "کہہ دیجیے"),
                        WordMeaning("هُوَ", "Huwa", "He is", "وہ"),
                        WordMeaning("أَحَدٌ", "Ahad", "One/Unique", "یکتا")
                    ),
                    audioKey = "112001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "ٱللَّهُ ٱلصَّمَدُ",
                    indoPakText = "اَللّٰهُ الصَّمَدُ",
                    transliteration = "Allāhuṣ-Ṣamad",
                    englishTranslation = "Allah, the Eternal Refuge.",
                    urduTranslation = "اللہ بے نیاز ہے۔",
                    bengaliTranslation = "আল্লাহ অমুখাপেক্ষী।",
                    tafsirNote = "As-Samad means the Master upon whom all creation depends while He depends on none.",
                    wordByWord = listOf(
                        WordMeaning("الصَّمَدُ", "As-Samad", "Eternal Refuge", "بے نیاز")
                    ),
                    audioKey = "112002"
                ),
                QuranAyah(
                    numberInSurah = 3,
                    uthmaniText = "لَمْ يَلِدْ وَلَمْ يُولَدْ",
                    indoPakText = "لَمْ يَلِدْ وَلَمْ يُوْلَدْ",
                    transliteration = "Lam yalid wa lam yūlad",
                    englishTranslation = "He neither begets nor is born,",
                    urduTranslation = "نہ اس نے کسی کو جنا اور نہ وہ جنا گیا،",
                    bengaliTranslation = "তিনি কাউকে জন্ম দেননি এবং কেউ তাঁকে জন্ম দেয়নি,",
                    tafsirNote = "Affirms Allah's absolute transcendence above human biological limitations.",
                    wordByWord = listOf(
                        WordMeaning("لَمْ يَلِدْ", "Lam yalid", "He begets not", "نہ جنا"),
                        WordMeaning("وَلَمْ يُولَدْ", "Wa lam yulad", "nor was born", "نہ جنا گیا")
                    ),
                    audioKey = "112003"
                ),
                QuranAyah(
                    numberInSurah = 4,
                    uthmaniText = "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
                    indoPakText = "وَلَمْ يَكُنْ لَّهٗ كُفُوًا اَحَدٌ",
                    transliteration = "Wa lam yakul-lahū kufuwan aḥad",
                    englishTranslation = "Nor is there to Him any equivalent.",
                    urduTranslation = "اور کوئی اس کے برابر نہیں ہے۔",
                    bengaliTranslation = "এবং তাঁর সমতুল্য কেউ নেই।",
                    tafsirNote = "Nothing in the universe resembles the Creator.",
                    wordByWord = listOf(
                        WordMeaning("كُفُوًا", "Kufuwan", "equivalent", "ہم پلہ / برابر"),
                        WordMeaning("أَحَدٌ", "Ahad", "anyone", "کوئی")
                    ),
                    audioKey = "112004"
                )
            )
        ),
        QuranSurah(
            number = 113,
            arabicName = "سورة الفلق",
            englishName = "Al-Falaq",
            meaning = "The Daybreak",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 5,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "قُلْ أَعُوذُ بِرَبِّ ٱلْفَلَقِ",
                    indoPakText = "قُلْ اَعُوْذُ بِرَبِّ الْفَلَقِ",
                    transliteration = "Qul a‘ūdhu birabbil-falaq",
                    englishTranslation = "Say, 'I seek refuge in the Lord of daybreak'",
                    urduTranslation = "کہہ دیجیے: میں صبح کے رب کی پناہ مانگتا ہوں۔",
                    bengaliTranslation = "বলুন, আমি আশ্রয় প্রার্থনা করছি ভোরের পালনকর্তার,",
                    tafsirNote = "Al-Mu'awwidhatayn (Al-Falaq & An-Nas) are daily morning, evening, and bedtime shields.",
                    wordByWord = listOf(
                        WordMeaning("أَعُوذُ", "A'udhu", "I seek refuge", "میں پناہ مانگتا ہوں"),
                        WordMeaning("الْفَلَقِ", "Al-falaq", "daybreak", "صبح")
                    ),
                    audioKey = "113001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "مِن شَرِّ مَا خَلَقَ",
                    indoPakText = "مِنْ شَرِّ مَا خَلَقَ",
                    transliteration = "Min sharri mā khalaq",
                    englishTranslation = "From the evil of that which He created",
                    urduTranslation = "ہر اس چیز کے شر سے جو اس نے پیدا کی۔",
                    bengaliTranslation = "তিনি যা সৃষ্টি করেছেন তার অনিষ্ট থেকে,",
                    tafsirNote = "Seeking refuge in the Creator from every visible and unseen harm.",
                    wordByWord = listOf(
                        WordMeaning("مِن شَرِّ", "Min sharri", "From evil of", "شر سے"),
                        WordMeaning("خَلَقَ", "Khalaq", "He created", "اس نے پیدا کیا")
                    ),
                    audioKey = "113002"
                )
            )
        ),
        QuranSurah(
            number = 114,
            arabicName = "سورة الناس",
            englishName = "An-Nas",
            meaning = "Mankind",
            revelationPlace = "Makkah",
            totalAyahsInMushaf = 6,
            juzNumber = 30,
            ayahs = listOf(
                QuranAyah(
                    numberInSurah = 1,
                    uthmaniText = "قُلْ أَعُوذُ بِرَبِّ ٱلنَّاسِ",
                    indoPakText = "قُلْ اَعُوْذُ بِرَبِّ النَّاسِ",
                    transliteration = "Qul a‘ūdhu birabbin-nās",
                    englishTranslation = "Say, 'I seek refuge in the Lord of mankind,'",
                    urduTranslation = "کہہ دیجیے: میں تمام انسانوں کے رب کی پناہ مانگتا ہوں،",
                    bengaliTranslation = "বলুন, আমি আশ্রয় প্রার্থনা করছি মানুষের পালনকর্তার,",
                    tafsirNote = "Closes the Noble Quran by sheltering the human heart against inner whispers (Waswas).",
                    wordByWord = listOf(
                        WordMeaning("بِرَبِّ", "Birabbi", "In Lord of", "رب کی"),
                        WordMeaning("النَّاسِ", "An-nas", "mankind", "انسانوں کے")
                    ),
                    audioKey = "114001"
                ),
                QuranAyah(
                    numberInSurah = 2,
                    uthmaniText = "مَلِكِ ٱلنَّاسِ",
                    indoPakText = "مَلِكِ النَّاسِ",
                    transliteration = "Malikin-nās",
                    englishTranslation = "The Sovereign of mankind.",
                    urduTranslation = "لوگوں کے بادشاہ کی،",
                    bengaliTranslation = "মানুষের অধিপতির,",
                    tafsirNote = "Remembers Allah's Kingship over all hearts.",
                    wordByWord = listOf(
                        WordMeaning("مَلِكِ", "Maliki", "King/Sovereign", "بادشاہ")
                    ),
                    audioKey = "114002"
                ),
                QuranAyah(
                    numberInSurah = 3,
                    uthmaniText = "إِلَـٰهِ ٱلنَّاسِ",
                    indoPakText = "اِلٰهِ النَّاسِ",
                    transliteration = "Ilāhin-nās",
                    englishTranslation = "The God of mankind,",
                    urduTranslation = "لوگوں کے معبود کی،",
                    bengaliTranslation = "মানুষের ইলাহের,",
                    tafsirNote = "Turning exclusively to the True Deity for spiritual protection.",
                    wordByWord = listOf(
                        WordMeaning("إِلَـٰهِ", "Ilahi", "God of", "معبود")
                    ),
                    audioKey = "114003"
                )
            )
        )
    )

    val qaidaLetters: List<ArabicQaidaLetter> = listOf(
        ArabicQaidaLetter("ا", "Alif", "ā", "Empty throat / open vowel", "اللّٰه", "Allah"),
        ArabicQaidaLetter("ب", "Ba", "b", "Both lips gently pressed", "بِسْمِ", "In the name"),
        ArabicQaidaLetter("ت", "Ta", "t", "Tip of tongue on upper incisors", "تَوْبَة", "Repentance"),
        ArabicQaidaLetter("ث", "Tha", "th", "Tip of tongue lightly between teeth", "ثَوَاب", "Reward"),
        ArabicQaidaLetter("ج", "Jeem", "j", "Middle of tongue against palate", "جَنَّة", "Paradise"),
        ArabicQaidaLetter("ح", "Ha", "ḥ", "Middle of throat (crisp breath)", "حَمْد", "Praise"),
        ArabicQaidaLetter("خ", "Kha", "kh", "Top of throat (heavy)", "خَيْر", "Goodness"),
        ArabicQaidaLetter("د", "Dal", "d", "Tip of tongue at gum line", "دِيْن", "Religion"),
        ArabicQaidaLetter("ذ", "Dhal", "dh", "Tip of tongue softly between teeth", "ذِكْر", "Remembrance"),
        ArabicQaidaLetter("ر", "Ra", "r", "Tip of tongue near upper gums", "رَحْمَة", "Mercy"),
        ArabicQaidaLetter("ز", "Zay", "z", "Tip of tongue behind lower teeth", "زَكَاة", "Zakat"),
        ArabicQaidaLetter("س", "Seen", "s", "Sharp whistle from lower teeth", "سَلَام", "Peace"),
        ArabicQaidaLetter("ش", "Sheen", "sh", "Middle tongue spread", "شُكْر", "Gratitude"),
        ArabicQaidaLetter("ص", "Sad", "ṣ", "Heavy whistle from raised back tongue", "صَبْر", "Patience"),
        ArabicQaidaLetter("ض", "Dad", "ḍ", "Side of tongue against upper molars", "ضُحَى", "Morning light"),
        ArabicQaidaLetter("ط", "Ta (Heavy)", "ṭ", "Heavy tip against upper gum line", "طَيِّب", "Pure"),
        ArabicQaidaLetter("ظ", "Za (Heavy)", "ẓ", "Heavy tongue tip between teeth", "ظِلّ", "Shade"),
        ArabicQaidaLetter("ع", "Ayn", "‘", "Middle throat constriction", "عِلْم", "Knowledge"),
        ArabicQaidaLetter("غ", "Ghayn", "gh", "Upper throat resonance", "غَفُور", "Forgiving"),
        ArabicQaidaLetter("ف", "Fa", "f", "Inner lower lip on upper teeth", "فَجْر", "Dawn"),
        ArabicQaidaLetter("ق", "Qaf", "q", "Deep back of tongue on soft palate", "قُرْآن", "Quran"),
        ArabicQaidaLetter("ك", "Kaf", "k", "Back of tongue slightly forward", "كَرِيم", "Generous"),
        ArabicQaidaLetter("ل", "Lam", "l", "Front edge of tongue on upper gums", "لُطْف", "Kindness"),
        ArabicQaidaLetter("م", "Meem", "m", "Both lips closed", "مَدِينَة", "Madinah"),
        ArabicQaidaLetter("ن", "Noon", "n", "Tip of tongue + nasal resonance", "نُور", "Light"),
        ArabicQaidaLetter("ه", "Ha (Soft)", "h", "Deepest throat", "هُدًى", "Guidance"),
        ArabicQaidaLetter("و", "Waw", "w / ū", "Rounding both lips", "وَحْي", "Revelation"),
        ArabicQaidaLetter("ي", "Ya", "y / ī", "Middle tongue raised", "يَقِين", "Certainty")
    )

    val tajweedRules: List<TajweedRule> = listOf(
        TajweedRule(
            title = "Ghunnah (Nasalization)",
            arabicTerm = "غُنَّة",
            description = "Hold a gentle nasal sound for 2 counts whenever Noon (نّ) or Meem (مّ) carries a Shaddah.",
            exampleArabic = "إِنَّ اللَّهَ",
            exampleNote = "Hold the 'nn' in Inna for two natural beats."
        ),
        TajweedRule(
            title = "Qalqalah (Echoing Bounce)",
            arabicTerm = "قَلْقَلَة",
            description = "Produce a crisp echoing bounce when the letters ق ط ب ج د carry a Sukoon (ْ).",
            exampleArabic = "قُلْ هُوَ اللَّهُ أَحَدْ",
            exampleNote = "Notice the clear gentle release on Dal (د) when pausing on Ahad."
        ),
        TajweedRule(
            title = "Idgham (Merging)",
            arabicTerm = "إِدْغَام",
            description = "Merge Noon Sakinah or Tanween smoothly into the letters ي ر م ل و ن (Yarmalun).",
            exampleArabic = "مِن رَّبِّهِمْ",
            exampleNote = "Noon merges completely into Ra: 'Mir-rabbihim'."
        ),
        TajweedRule(
            title = "Madd (Elongation)",
            arabicTerm = "مَدّ",
            description = "Lengthen vowel sounds naturally (2 counts) or 4–6 counts when followed by Hamzah or Sukoon.",
            exampleArabic = "وَلَا الضَّالِّينَ",
            exampleNote = "Hold the Madd before the doubled Lam for 6 counts."
        )
    )

    val quranicRoots: List<QuranicRoot> = listOf(
        QuranicRoot("ر - ح - م", "Mercy, Tenderness, Compassion", listOf("رَحْمَة (Mercy)", "رَحْمَٰن (Most Gracious)", "رَحِيم (Most Merciful)")),
        QuranicRoot("ع - ل - م", "Knowledge, Awareness, Teaching", listOf("عِلْم (Knowledge)", "عَالَمِين (Worlds)", "عَلِيم (All-Knowing)")),
        QuranicRoot("س - ل - م", "Peace, Wholeness, Submission", listOf("سَلَام (Peace)", "إِسْلَام (Islam)", "مُسْلِم (Muslim)")),
        QuranicRoot("ص - ب - ر", "Patience, Steadfastness", listOf("صَبْر (Patience)", "صَابِرِين (The Patient)")),
        QuranicRoot("هـ - د - ي", "Guidance, Direction, Gift", listOf("هُدًى (Guidance)", "اهْدِنَا (Guide us)", "هَادِي (The Guide)")),
        QuranicRoot("ش - ك - ر", "Gratitude, Appreciation", listOf("شُكْر (Gratitude)", "شَاكِر (Grateful)", "شَكُور (Most Appreciative)"))
    )

    val urduResources: List<UrduResource> = listOf(
        UrduResource(
            id = "urdu_bayan_madinah",
            titleUrdu = "حرمین شریفین کا ادب اور قلبی سکون",
            titleEnglish = "Adab of the Two Holy Sanctuaries & Heart Serenity",
            authorOrSource = "کلاسیکی دینی تعلیمات",
            category = "Urdu Talim / Bayan",
            durationOrPages = "5 min read",
            bodyUrdu = "مکہ مکرمہ اور مدینہ منورہ کی زیارت محض ایک سفر نہیں بلکہ دلوں کی حاضری ہے۔ مسجد الحرام میں خانہ کعبہ کے سامنے عاجزی اور مسجد نبوی ﷺ میں درود و سلام کی کثرت مومن کے قلب کو روشن کر دیتی ہے۔ علماء کرام فرماتے ہیں کہ حرمین میں زبان، نگاہ اور اخلاق کی حفاظت سب سے بڑا ادب ہے۔",
            reflectionEnglish = "Visiting Makkah and Madinah is an inward journey of humility, lowered voices, abundant Salawat, and utmost care for etiquette."
        ),
        UrduResource(
            id = "urdu_book_riyad",
            titleUrdu = "ریاض الصالحین — نیت اور اخلاص کا باب",
            titleEnglish = "Riyad-us-Saliheen — Chapter on Intention & Sincerity",
            authorOrSource = "امام نووی رحمہ اللہ",
            category = "Classical Literature",
            durationOrPages = "6 min read",
            bodyUrdu = "امام نووی رحمہ اللہ نے اپنی مایہ ناز کتاب 'ریاض الصالحین' کا آغاز حدیثِ نیت سے فرمایا: 'اعمال کا دارومدار نیتوں پر ہے'۔ روزمرہ کا کھانا پینا، والدین کی خدمت اور مسکرانا بھی اگر اللہ کی رضا کی نیت سے ہو تو عبادت بن جاتا ہے۔",
            reflectionEnglish = "Imam al-Nawawi opens Riyad-us-Saliheen with 'Actions are by intentions'—even daily routines become worship with sincerity."
        ),
        UrduResource(
            id = "urdu_quran_tadabbur",
            titleUrdu = "قرآن مجید سے روزانہ تعلق اور تدبر",
            titleEnglish = "Daily Connection & Reflection with the Noble Quran",
            authorOrSource = "تفسیر و تدبرِ قرآن",
            category = "Urdu Quran Study",
            durationOrPages = "4 min read",
            bodyUrdu = "قرآن کریم صرف تلاوت کے لیے نہیں بلکہ سمجھ کر عمل کرنے کے لیے نازل ہوا ہے۔ روزانہ چند آیات ترجمہ اور مختصر تفسیر کے ساتھ پڑھنا دل کی سختی کو دور کرتا ہے اور زندگی کے ہر موڑ پر صحیح راہ دکھاتا ہے۔",
            reflectionEnglish = "Reading even a few verses daily with translation and quiet reflection softens the heart and illuminates daily choices."
        )
    )
}
