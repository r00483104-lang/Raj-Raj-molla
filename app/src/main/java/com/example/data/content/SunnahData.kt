package com.example.data.content

import com.example.model.SunnahCategory
import com.example.model.SunnahItem

object SunnahData {
    val items: List<SunnahItem> = listOf(
        SunnahItem(
            id = "sunnah_waking",
            category = SunnahCategory.DAILY_LIFE,
            title = "Waking Up with Gratitude",
            subtitle = "Starting the morning in remembrance of Allah",
            steps = listOf(
                "Sit up and gently wipe away sleep from the face with your palms.",
                "Recite the morning gratitude supplication praising Allah for restoring life.",
                "Use Miswak or brush teeth, wash hands three times, and prepare for Fajr."
            ),
            duaArabic = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            duaTransliteration = "Alhamdulillahil-ladhi ahyana ba'da ma amatana wa ilayhin-nushur.",
            duaEnglish = "All praise is for Allah who gave us life after causing us to sleep, and unto Him is the resurrection.",
            duaUrdu = "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں موت (نیند) کے بعد زندگی بخشی اور اسی کی طرف لوٹ کر جانا ہے۔",
            practicalBenefit = "Anchors the mind in thankfulness before checking news or screens.",
            hadithReference = "Sahih al-Bukhari 6312"
        ),
        SunnahItem(
            id = "sunnah_sleeping",
            category = SunnahCategory.DAILY_LIFE,
            title = "Sunnah of Peaceful Sleep",
            subtitle = "Wudu, dusting the bed, and Ayat al-Kursi",
            steps = listOf(
                "Perform Wudu as for prayer before lying down.",
                "Dust the bedding gently three times and lie on your right side.",
                "Recite Ayat al-Kursi, the Three Quls (blowing gently into cupped hands and wiping over the body), and SubhanAllah 33x, Alhamdulillah 33x, Allahu Akbar 34x."
            ),
            duaArabic = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا",
            duaTransliteration = "Bismika Allahumma amutu wa ahya.",
            duaEnglish = "In Your name, O Allah, I die and I live.",
            duaUrdu = "اے اللہ! تیرے ہی نام کے ساتھ میں مرتا ہوں (سوتا ہوں) اور زندہ ہوتا ہوں (جاگتا ہوں)۔",
            practicalBenefit = "Brings calm sleep under divine protection and turns rest into worship.",
            hadithReference = "Sahih al-Bukhari 6314, 5017"
        ),
        SunnahItem(
            id = "sunnah_home_enter_leave",
            category = SunnahCategory.DAILY_LIFE,
            title = "Entering & Leaving the Home",
            subtitle = "Inviting peace and Tawakkul at the threshold",
            steps = listOf(
                "When leaving, step out calmly reciting the Dua of reliance on Allah.",
                "When entering, greet your family warmly with 'Assalamu Alaykum' even if the home is empty ('Assalamu alayna wa ala ibadillahis-salihin').",
                "Avoid entering harshly or carrying workplace anger indoors."
            ),
            duaArabic = "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            duaTransliteration = "Bismillahi tawakkaltu 'alallahi wa la hawla wa la quwwata illa billah.",
            duaEnglish = "In the name of Allah, I place my trust in Allah; there is no might nor power except by Allah.",
            duaUrdu = "اللہ کے نام سے، میں نے اللہ پر بھروسہ کیا، اور نیکی کی طاقت اور برائی سے بچنے کی قوت صرف اللہ ہی کی طرف سے ہے۔",
            practicalBenefit = "Protects the home with serenity and shields family life from stress.",
            hadithReference = "Sunan Abi Dawud 5095; Jami' at-Tirmidhi 3426"
        ),
        SunnahItem(
            id = "sunnah_eating_drinking",
            category = SunnahCategory.DAILY_LIFE,
            title = "Etiquette of Eating & Drinking",
            subtitle = "Right hand, Bismillah, moderation, and gratitude",
            steps = listOf(
                "Wash hands before eating and sit humbly.",
                "Say 'Bismillah' aloud before starting and eat with the right hand from what is nearest to you.",
                "Drink water in three calm breaths while seated; never blow into hot food/drink or criticize food.",
                "Leave one-third for food, one-third for water, and one-third for breath, and praise Allah afterward."
            ),
            duaArabic = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنِي هَذَا وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ",
            duaTransliteration = "Alhamdulillahil-ladhi at'amani hadha wa razaqanihi min ghayri hawlin minni wa la quwwah.",
            duaEnglish = "All praise is to Allah who fed me this and provided it for me without any might or power from myself.",
            duaUrdu = "تمام تعریفیں اللہ کے لیے ہیں جس نے مجھے یہ کھلایا اور میری کسی طاقت و قوت کے بغیر مجھے یہ رزق عطا فرمایا۔",
            practicalBenefit = "Promotes mindful digestion, gratitude, and physical well-being.",
            hadithReference = "Sahih al-Bukhari 5376; Jami' at-Tirmidhi 3458"
        ),
        SunnahItem(
            id = "sunnah_dressing_cleanliness",
            category = SunnahCategory.DAILY_LIFE,
            title = "Dressing, Miswak & Personal Cleanliness",
            subtitle = "Starting from the right, modesty, and Fitrah",
            steps = listOf(
                "Wear clean, modest clothing; begin with the right sleeve or right shoe when dressing, and the left when removing.",
                "Practice the Sunnahs of Fitrah: trimming nails, Miswak, keeping hair neat, and wearing pleasant fragrance (especially for Jumu'ah).",
                "Thank Allah for covering and adorning you without arrogance."
            ),
            duaArabic = "الْحَمْدُ لِلَّهِ الَّذِي كَسَانِي هَذَا وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ",
            duaTransliteration = "Alhamdulillahil-ladhi kasani hadha wa razaqanihi min ghayri hawlin minni wa la quwwah.",
            duaEnglish = "Praise be to Allah who has clothed me with this and provided it for me without any power from me.",
            duaUrdu = "تمام تعریفیں اللہ کے لیے ہیں جس نے مجھے یہ لباس پہنایا اور میری کسی طاقت کے بغیر مجھے عطا کیا۔",
            practicalBenefit = "Cultivates dignity, hygiene, and inner humility.",
            hadithReference = "Sahih Muslim 257; Sunan Abi Dawud 4023"
        ),
        SunnahItem(
            id = "sunnah_salam_social",
            category = SunnahCategory.SOCIAL_ADAB,
            title = "Spreading Salam & Visiting the Sick",
            subtitle = "Building warm, compassionate bonds",
            steps = listOf(
                "Greet those you know and those you do not know with a smiling face and clear 'Assalamu Alaykum wa Rahmatullah'.",
                "Visit ailing family or neighbors briefly, offer hopeful words, and pray for their swift healing.",
                "Maintain ties of kinship (Silat ar-Rahim) even with those who grow distant."
            ),
            duaArabic = "لَا بَأْسَ طَهُورٌ إِنْ شَاءَ اللَّهُ",
            duaTransliteration = "La ba'sa tahurun in sha'Allah.",
            duaEnglish = "No harm; it is a purification, if Allah wills.",
            duaUrdu = "کوئی حرج نہیں، ان شاء اللہ یہ بیماری گناہوں سے پاکی کا ذریعہ ہے۔",
            practicalBenefit = "Removes isolation and spreads mercy throughout the community.",
            hadithReference = "Sahih al-Bukhari 3616, 6236"
        ),
        SunnahItem(
            id = "sunnah_travel",
            category = SunnahCategory.SOCIAL_ADAB,
            title = "Sunnah of Traveling Safely",
            subtitle = "Two rak'ahs before departure and Supplication of Travel",
            steps = listOf(
                "Pray two light rak'ahs before setting out, settle debts/trusts, and bid farewell warmly.",
                "Recite the Travel Dua when seated in your vehicle, saying 'Allahu Akbar' three times.",
                "Return home promptly when your purpose is fulfilled and avoid arriving unexpectedly late at night without notice."
            ),
            duaArabic = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ",
            duaTransliteration = "Subhanal-ladhi sakh-khara lana hadha wa ma kunna lahu muqrinin, wa inna ila Rabbina lamunqalibun.",
            duaEnglish = "Glory be to Him who subjected this to us, though we could never have controlled it; and surely to our Lord we shall return.",
            duaUrdu = "پاک ہے وہ ذات جس نے اسے ہمارے تابع کر دیا حالانکہ ہم اسے قابو کرنے والے نہ تھے، اور بے شک ہمیں اپنے رب کی طرف لوٹ کر جانا ہے۔",
            practicalBenefit = "Transforms every journey into a mindful remembrance of Allah's care.",
            hadithReference = "Quran 43:13-14; Sahih Muslim 1342"
        ),
        SunnahItem(
            id = "sunnah_jumuah",
            category = SunnahCategory.SPECIAL_OCCASIONS,
            title = "Jumu'ah (Friday) Sacred Sunnahs",
            subtitle = "The best day on which the sun rises",
            steps = listOf(
                "Take Ghusl (ritual bath), wear your cleanest attire, and apply light perfume.",
                "Recite Surah Al-Kahf between Thursday sunset and Friday sunset.",
                "Arrive early to the Masjid, walk calmly, send abundant Salawat upon Prophet Muhammad ﷺ, and seek the Hour of Acceptance before Maghrib."
            ),
            duaArabic = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ",
            duaTransliteration = "Allahumma salli 'ala Muhammadin wa 'ala ali Muhammad.",
            duaEnglish = "O Allah, send peace and blessings upon Muhammad and upon the family of Muhammad.",
            duaUrdu = "اے اللہ! محمد ﷺ اور آلِ محمد ﷺ پر رحمتیں اور برکتیں نازل فرما۔",
            practicalBenefit = "Illuminates the week between two Fridays and renews spiritual focus.",
            hadithReference = "Sahih al-Bukhari 883; Sunan Abi Dawud 1047"
        ),
        SunnahItem(
            id = "sunnah_ramadan_eid",
            category = SunnahCategory.SPECIAL_OCCASIONS,
            title = "Ramadan, Eid & Sacred Months",
            subtitle = "Suhoor, Iftar with dates, Takbirat, and Eid joy",
            steps = listOf(
                "Partake in Suhoor (pre-dawn meal) even if just a sip of water—there is barakah in it.",
                "Hasten to break the fast at Maghrib with fresh or dry dates and water, then pray Maghrib.",
                "On Eid al-Fitr: eat an odd number of dates before Eid prayer; on Eid al-Adha: delay eating until after the prayer/sacrifice, and recite Takbirat joyfully."
            ),
            duaArabic = "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوقُ وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللَّهُ",
            duaTransliteration = "Dhahabaz-zama'u wabtallatil-'uruqu wa thabatal-ajru in sha'Allah.",
            duaEnglish = "The thirst has gone, the veins are moistened, and the reward is confirmed, if Allah wills.",
            duaUrdu = "پیاس بجھ گئی، رگیں تر ہو گئیں اور ان شاء اللہ اجر ثابت ہو گیا۔",
            practicalBenefit = "Keeps sacred seasons joyful, balanced, and rooted in Prophetic simplicity.",
            hadithReference = "Sunan Abi Dawud 2357; Sahih al-Bukhari 953, 1923"
        )
    )
}
