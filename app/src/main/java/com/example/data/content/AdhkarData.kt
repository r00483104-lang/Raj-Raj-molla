package com.example.data.content

import com.example.model.AdhkarItem

object AdhkarData {
    val tasbihPresets: List<Pair<String, String>> = listOf(
        "سُبْحَانَ اللَّهِ" to "SubhanAllah (Glory be to Allah)",
        "الْحَمْدُ لِلَّهِ" to "Alhamdulillah (All praise is for Allah)",
        "اللَّهُ أَكْبَرُ" to "Allahu Akbar (Allah is the Greatest)",
        "أَسْتَغْفِرُ اللَّهَ" to "Astaghfirullah (I seek Allah's forgiveness)",
        "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ" to "Durood Sharif (Peace upon Muhammad ﷺ)"
    )

    val adhkarList: List<AdhkarItem> = listOf(
        AdhkarItem(
            id = "dhikr_morning_sayyid",
            category = "Morning & Evening",
            title = "Sayyid al-Istighfar (Master Supplication)",
            arabic = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ خَلَقْتَنِي وَأَنَا عَبْدُكَ وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ",
            transliteration = "Allahumma Anta Rabbi la ilaha illa Anta, khalaqtani wa ana 'abduka, wa ana 'ala 'ahdika wa wa'dika mastata'tu.",
            translation = "O Allah, You are my Lord; there is none worthy of worship besides You. You created me and I am Your servant, upholding Your covenant as best I can.",
            urduTranslation = "اے اللہ! تو ہی میرا رب ہے، تیرے سوا کوئی معبود نہیں۔ تو نے مجھے پیدا کیا اور میں تیرا بندہ ہوں۔",
            repeatCount = 1,
            reference = "Sahih al-Bukhari 6306"
        ),
        AdhkarItem(
            id = "dhikr_protection",
            category = "Morning & Evening",
            title = "Shield of Bismillah",
            arabic = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            transliteration = "Bismillahil-ladhi la yadurru ma'as-mihi shay'un fil-ardi wa la fis-sama'i wa Huwas-Sami'ul-'Alim.",
            translation = "In the name of Allah, with whose name nothing in the earth or heaven can harm; He is the All-Hearing, All-Knowing.",
            urduTranslation = "اللہ کے نام سے جس کے نام کی برکت سے زمین و آسمان کی کوئی چیز نقصان نہیں پہنچا سکتی۔",
            repeatCount = 3,
            reference = "Sunan Abi Dawud 5088"
        ),
        AdhkarItem(
            id = "dhikr_after_salah",
            category = "After Salah",
            title = "Peace & Istighfar After Prayer",
            arabic = "أَسْتَغْفِرُ اللَّهَ (٣) اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
            transliteration = "Astaghfirullah (3x). Allahumma Antas-Salam wa minkas-salam, tabarakta ya Dhal-Jalali wal-Ikram.",
            translation = "I seek Allah's forgiveness (3x). O Allah, You are Peace and from You comes peace; Blessed are You, Possessor of Majesty and Honor.",
            urduTranslation = "میں اللہ سے بخشش مانگتا ہوں۔ اے اللہ! تو سلامتی والا ہے اور تجھی سے سلامتی ملتی ہے، تو بڑی برکت والا ہے۔",
            repeatCount = 1,
            reference = "Sahih Muslim 591"
        ),
        AdhkarItem(
            id = "dhikr_dua_knowledge",
            category = "Talim & Study",
            title = "Dua for Beneficial Knowledge",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا وَرِزْقًا طَيِّبًا وَعَمَلًا مُتَقَبَّلًا",
            transliteration = "Allahumma inni as'aluka 'ilman nafi'an wa rizqan tayyiban wa 'amalan mutaqabbalan.",
            translation = "O Allah, I ask You for beneficial knowledge, pure provision, and accepted deeds.",
            urduTranslation = "اے اللہ! میں تجھ سے نفع بخش علم، پاکیزہ رزق اور مقبول عمل کا سوال کرتا ہوں۔",
            repeatCount = 1,
            reference = "Sunan Ibn Majah 925"
        )
    )
}
