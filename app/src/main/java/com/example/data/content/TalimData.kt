package com.example.data.content

import com.example.model.QuizQuestion
import com.example.model.TalimLesson
import com.example.model.TalimTrack

object TalimData {
    val lessons: List<TalimLesson> = listOf(
        TalimLesson(
            id = "seerah_hijrah",
            track = TalimTrack.SEERAH,
            level = "Beginner",
            durationMinutes = 6,
            title = "The Blessed Hijrah & Arrival in Madinah",
            urduTitle = "ہجرتِ نبوی ﷺ اور مدینہ منورہ میں آمد",
            summary = "How the migration from Makkah to Madinah built a luminous community rooted in faith and brotherhood.",
            contentParagraphs = listOf(
                "After thirteen years of patient dawah in Makkah amidst severe persecution, Allah permitted Prophet Muhammad ﷺ and his Companions to migrate to Yathrib—soon known forever as Madinah al-Munawwarah, the Illuminated City.",
                "Accompanied by his devoted friend Abu Bakr al-Siddiq (RA), the Prophet ﷺ took refuge in the Cave of Thawr, demonstrating meticulous planning paired with absolute trust in Allah: 'Do not grieve; indeed Allah is with us' (Quran 9:40).",
                "Upon reaching Quba, he established the first mosque founded upon piety (Taqwa), and upon entering Madinah, the Ansar welcomed him with boundless joy, reciting 'Tala'al Badru 'Alayna.'"
            ),
            madhhabNote = null,
            keyTakeaways = listOf(
                "Hijrah combines thoughtful preparation (Asbab) with deep reliance on Allah (Tawakkul).",
                "The very first institution built in Madinah was the Mosque—uniting worship and community.",
                "Islamic history dates its calendar from Hijrah, symbolizing sacrifice for truth."
            ),
            urduSummary = "ہجرتِ نبوی ﷺ ہمیں سکھاتی ہے کہ تدبیر اور توکل دونوں ساتھ چلتے ہیں۔ مدینہ منورہ پہنچ کر آپ ﷺ نے سب سے پہلے مسجد کی بنیاد رکھی اور معاشرے کو اخوت و محبت کے رشتے میں پرویا۔",
            referenceCitation = "Quran 9:40; Sahih al-Bukhari (Book of Manaqib al-Ansar)",
            quiz = listOf(
                QuizQuestion(
                    "Who accompanied Prophet Muhammad ﷺ in the Cave of Thawr during the Hijrah?",
                    listOf("Umar ibn al-Khattab (RA)", "Abu Bakr al-Siddiq (RA)", "Ali ibn Abi Talib (RA)"),
                    1,
                    "Abu Bakr al-Siddiq (RA) accompanied the Prophet ﷺ throughout the Hijrah journey."
                ),
                QuizQuestion(
                    "Which mosque was built first upon reaching the outskirts of Madinah?",
                    listOf("Masjid al-Qiblatain", "Masjid Quba", "Masjid al-Ghamamah"),
                    1,
                    "Masjid Quba was the first mosque built in Islam upon arrival from Makkah."
                )
            )
        ),
        TalimLesson(
            id = "seerah_charter_brotherhood",
            track = TalimTrack.SEERAH,
            level = "Intermediate",
            durationMinutes = 7,
            title = "Mu'akhat & The Charter of Madinah",
            urduTitle = "مواخاتِ مدینہ اور میثاقِ مدینہ",
            summary = "How brotherhood between Muhajirun and Ansar and a civic charter forged lasting harmony.",
            contentParagraphs = listOf(
                "Inside Masjid an-Nabawi, the Prophet ﷺ paired each Muhajir (migrant from Makkah) with an Ansari (helper of Madinah) in a sacred bond of brotherhood (Mu'akhat). The Ansar shared their homes, orchards, and livelihoods wholeheartedly.",
                "Simultaneously, the Prophet ﷺ authored Sahifat al-Madinah (The Charter of Madinah)—a pioneering constitutional pact establishing mutual defense, religious freedom, justice, and civic responsibility among all tribes and faiths in Madinah.",
                "Masjid an-Nabawi itself served not only for five daily prayers, but as a school (Suffah), diplomatic hall, and sanctuary for the poor and travelers."
            ),
            madhhabNote = null,
            keyTakeaways = listOf(
                "True faith translates into practical generosity and care for neighbors.",
                "Justice and mutual respect for covenants are foundational Islamic governance principles.",
                "The Ahl al-Suffah turned Masjid an-Nabawi into the first university of Hadith and Quran."
            ),
            urduSummary = "مواخاتِ مدینہ میں انصار و مہاجرین نے ایثار کی بے مثال تاریخ رقم کی، اور میثاقِ مدینہ نے عدل، امن اور باہمی احترام پر مبنی ایک مثالی معاشرے کی بنیاد ڈالی۔",
            referenceCitation = "Seerah Ibn Hisham; Sahih al-Bukhari (Brotherhood of Ansar & Muhajirun)",
            quiz = listOf(
                QuizQuestion(
                    "What was 'Mu'akhat' in early Madinah?",
                    listOf("A trade tax", "Pairing Muhajirun and Ansar as brothers", "A battle formation"),
                    1,
                    "Mu'akhat was the sacred bond of brotherhood established between Muhajirun and Ansar."
                ),
                QuizQuestion(
                    "Who were the Ahl al-Suffah in Masjid an-Nabawi?",
                    listOf("Dedicated students of Quran & Sunnah residing in the mosque", "Makkah merchants", "Roman envoys"),
                    0,
                    "Ahl al-Suffah were pious Companions who lived on the shaded platform of Masjid an-Nabawi to learn directly from the Prophet ﷺ."
                )
            )
        ),
        TalimLesson(
            id = "seerah_sahabah_ahlbayt",
            track = TalimTrack.SEERAH,
            level = "Beginner",
            durationMinutes = 6,
            title = "Luminaries of the Sahabah & Ahl al-Bayt",
            urduTitle = "صحابہ کرام اور اہلِ بیتِ اطہار کی روشن سیرت",
            summary = "Lessons in devotion, courage, and modesty from Khadijah, Abu Bakr, Umar, Ali, and Fatimah (RA).",
            contentParagraphs = listOf(
                "Umm al-Mu'minin Khadijah bint Khuwaylid (RA) comforted the Prophet ﷺ at the dawn of revelation and supported Islam with her wealth and unwavering faith.",
                "The Four Rightly Guided Caliphs—Abu Bakr's truthfulness, Umar's awe-inspiring justice, Uthman's generosity and compilation of the Mushaf, and Ali's wisdom and bravery—exemplify diverse strengths united in sincerity.",
                "Fatimah al-Zahra (RA) and the noble Ahl al-Bayt modeled simplicity, nightly worship, and compassion for the needy, teaching that nobility lies in Taqwa."
            ),
            madhhabNote = null,
            keyTakeaways = listOf(
                "Every believer can serve the Deen according to their unique gifts and character.",
                "Love for both the noble Companions and the Ahl al-Bayt is a hallmark of balanced faith."
            ),
            urduSummary = "حضرت خدیجہؓ کی استقامت، خلفائے راشدین کی دیانت و عدل اور سیدہ فاطمہؓ کی سادگی و عبادت ہمارے لیے روشن مثالیں ہیں۔",
            referenceCitation = "Sahih Muslim (Book of Virtues of the Companions); Riyad al-Salihin",
            quiz = listOf(
                QuizQuestion(
                    "Who was the very first person to believe in the Prophethood of Muhammad ﷺ?",
                    listOf("Khadijah bint Khuwaylid (RA)", "Umar ibn al-Khattab (RA)", "Bilal ibn Rabah (RA)"),
                    0,
                    "Khadijah (RA) immediately believed and comforted the Messenger ﷺ upon the first revelation."
                )
            )
        ),
        TalimLesson(
            id = "aqeedah_tawheed",
            track = TalimTrack.AQEEDAH,
            level = "Beginner",
            durationMinutes = 5,
            title = "Tawheed, Prophethood & The Hereafter",
            urduTitle = "عقیدۂ توحید، رسالت اور آخرت",
            summary = "The bedrock of Islamic Creed: knowing Allah's Oneness, honoring His Messengers, and preparing for Akhirah.",
            contentParagraphs = listOf(
                "Tawheed is the heart of Islam: Allah alone is the Creator and Sustainer (Rububiyyah), Allah alone deserves worship and supplication (Uluhiyyah), and His Names and Attributes are uniquely perfect (Al-Asma wa al-Sifat).",
                "Allah sent Messengers out of mercy to guide humanity—from Adam and Nuh to Ibrahim, Musa, Isa, and the Seal of the Prophets, Muhammad ﷺ. Believing in all of them without distinction is an article of faith.",
                "Belief in the Hereafter (Akhirah) gives every deed eternal meaning: accountability before the Most Merciful encourages integrity in private and hope during hardship."
            ),
            madhhabNote = null,
            keyTakeaways = listOf(
                "La ilaha illallah frees the heart from fear of creation.",
                "All Prophets brought the same core message of worshipping One God.",
                "Awareness of Akhirah nurtures both moral vigilance and serenity."
            ),
            urduSummary = "توحید اسلام کی بنیاد ہے: اللہ تعالیٰ کو اپنی ذات، صفات اور عبادت میں یکتا ماننا، تمام انبیاء پر ایمان لانا اور آخرت کی جواب دہی کو یاد رکھنا۔",
            referenceCitation = "Quran 112:1-4; Hadith Jibril (Sahih Muslim 8)",
            quiz = listOf(
                QuizQuestion(
                    "How many Pillars of Iman (Articles of Faith) did Angel Jibril teach in the famous Hadith?",
                    listOf("Four", "Five", "Six"),
                    2,
                    "The Six Articles of Iman: Allah, Angels, Books, Messengers, Last Day, and Divine Decree (Qadr)."
                )
            )
        ),
        TalimLesson(
            id = "fiqh_taharah_salah",
            track = TalimTrack.FIQH,
            level = "Beginner",
            durationMinutes = 7,
            title = "Purification (Wudu) & Pillars of Salah",
            urduTitle = "طہارت، وضو اور نماز کے فرائض و سنن",
            summary = "Step-by-step guidance on Wudu and Salah with clear notes on scholarly madhhab practices.",
            contentParagraphs = listOf(
                "Purification (Taharah) is half of faith. Before Wudu, renew the intention (Niyyah) in the heart, say 'Bismillah', wash the hands, rinse mouth and nose, wash the face, wash arms up to the elbows, wipe the head, and wash both feet including the ankles.",
                "Salah anchors the believer's day across five appointed times: Fajr, Dhuhr, Asr, Maghrib, and Isha. Standing with Khushu' (humility), reciting Al-Fatihah, performing calm Ruku' and Sujud, and sitting for Tashahhud bring peace to the soul."
            ),
            madhhabNote = "Madhhab Note: In wiping the head (Masah), the Hanafi school requires wiping at least a quarter of the head; Shafi'i requires a portion/few hairs; Maliki and Hanbali prescribe wiping the entire head. Likewise, reciting Al-Fatihah behind an Imam aloud is required in Shafi'i fiqh, whereas Hanafi fiqh considers the Imam's recitation sufficient for the follower. All four Sunni schools uphold valid prayer.",
            keyTakeaways = listOf(
                "Tranquility (Tuma'ninah) in Ruku' and Sujud is essential for a valid prayer.",
                "Respecting authentic scholarly differences preserves brotherhood in the Masjid."
            ),
            urduSummary = "وضو نصف ایمان ہے اور نماز مومن کی معراج۔ وضو کے فرائض اور نماز میں اطمینانِ قلب (تعدیلِ ارکان) کی پابندی نماز کو روحانی سکون بناتی ہے۔",
            referenceCitation = "Quran 5:6; Sahih al-Bukhari (Book of Wudu & Book of Prayer)",
            quiz = listOf(
                QuizQuestion(
                    "Which of the following is obligatory in Wudu according to Quran 5:6?",
                    listOf("Washing face, arms to elbows, wiping head, and washing feet to ankles", "Washing only hands", "Sitting facing north"),
                    0,
                    "Surah Al-Ma'idah (5:6) specifies washing the face, arms up to elbows, wiping the head, and washing the feet to the ankles."
                )
            )
        ),
        TalimLesson(
            id = "fiqh_fasting_zakat_hajj",
            track = TalimTrack.FIQH,
            level = "Intermediate",
            durationMinutes = 8,
            title = "Sawm, Zakat & The Journey of Hajj",
            urduTitle = "روزہ، زکوٰۃ اور حج و عمرہ کے بنیادی احکام",
            summary = "Understanding the spiritual wisdom and practical rulings of Fasting, Charity, and Pilgrimage.",
            contentParagraphs = listOf(
                "Sawm (fasting) in Ramadan trains self-restraint from dawn (Fajr) to sunset (Maghrib) with food, drink, and harsh speech—cultivating Taqwa and empathy for the hungry.",
                "Zakat purifies wealth when savings reach the Nisab threshold and complete one lunar year (Hawl), typically at 2.5% distributed to the eight Quranic categories (Quran 9:60).",
                "Hajj is obligatory once in a lifetime for those physically and financially able. Its essential rites include Ihram, Tawaf around the Kaaba, Sa'i between Safa and Marwah, standing at Arafah on 9th Dhul Hijjah, and Muzdalifah/Mina."
            ),
            madhhabNote = "Madhhab Note: For Zakat on gold/silver jewelry worn regularly, Hanafi fiqh considers it zakatable if above Nisab, while Shafi'i, Maliki, and Hanbali schools generally exempt customary personal jewelry.",
            keyTakeaways = listOf(
                "Zakat is an act of worship and social solidarity—not merely a tax.",
                "Arafah (9th Dhul Hijjah) is the defining pillar of Hajj."
            ),
            urduSummary = "روزہ تقویٰ پیدا کرتا ہے، زکوٰۃ مال کو پاک کر کے معاشرے کے کمزور طبقات کی مدد کرتی ہے، اور حج و عمرہ بندے کو اللہ کے دربار میں عاجزی سکھاتے ہیں۔",
            referenceCitation = "Quran 2:183, 9:60, 3:97; Sahih al-Bukhari",
            quiz = listOf(
                QuizQuestion(
                    "What is the standard Zakat rate on eligible savings held for one lunar year above Nisab?",
                    listOf("1%", "2.5%", "10%"),
                    1,
                    "Standard Zakat on cash, gold, silver, and trade inventory held for one lunar year is 2.5%."
                )
            )
        ),
        TalimLesson(
            id = "akhlaq_adab_character",
            track = TalimTrack.AKHLAQ,
            level = "Beginner",
            durationMinutes = 5,
            title = "Honesty, Parents, Neighbors & Gentle Speech",
            urduTitle = "صدق، والدین کی خدمت، پڑوسیوں کے حقوق اور خوش اخلاقی",
            summary = "Prophetic etiquette in speech, family respect, patience, and humility.",
            contentParagraphs = listOf(
                "The Prophet ﷺ said: 'The heaviest thing placed in the believer's scale on the Day of Resurrection will be good character (Husn al-Khuluq)' (Tirmidhi). Even before Prophethood, Makkah knew him as Al-Sadiq Al-Amin—the Truthful and Trustworthy.",
                "Honoring parents with gentle words ('Say not to them uff' — Quran 17:23), checking on neighbors regardless of background, and speaking kindly or remaining silent elevate daily life into continuous worship.",
                "Patience (Sabr) during trials and gratitude (Shukr) in ease form the twin wings of a serene Muslim heart."
            ),
            madhhabNote = null,
            keyTakeaways = listOf(
                "Good character carries immense weight in the Hereafter.",
                "Kindness to parents and neighbors is directly tied to true Iman.",
                "Silence is wiser than words that wound another heart."
            ),
            urduSummary = "نبی کریم ﷺ نے فرمایا کہ قیامت کے دن میزان میں سب سے وزنی عمل حسنِ اخلاق ہوگا۔ سچائی، والدین کی تعظیم، پڑوسیوں سے حسنِ سلوک اور نرم گفتگو مومن کی پہچان ہیں۔",
            referenceCitation = "Quran 17:23; Jami' at-Tirmidhi 2002; Sahih al-Bukhari 6018",
            quiz = listOf(
                QuizQuestion(
                    "What did the Prophet ﷺ say will be heaviest on the Scale of Deeds on the Day of Resurrection?",
                    listOf("Wealth", "Good character (Husn al-Khuluq)", "Fame"),
                    1,
                    "Good character is the heaviest deed on the believer's Scale (Tirmidhi)."
                )
            )
        )
    )
}
