package com.example.util

import com.example.model.HijriCalculationMode
import com.example.model.HijriDate
import com.example.model.IslamicEvent
import java.util.Calendar
import java.util.GregorianCalendar
import kotlin.math.floor

object HijriCalendarEngine {

    val hijriMonths = listOf(
        "Muharram" to "محرم",
        "Safar" to "صفر",
        "Rabi' al-Awwal" to "ربيع الأول",
        "Rabi' al-Thani" to "ربيع الثاني",
        "Jumada al-Ula" to "جمادى الأولى",
        "Jumada al-Akhirah" to "جمادى الآخرة",
        "Rajab" to "رجب",
        "Sha'ban" to "شعبان",
        "Ramadan" to "رمضان",
        "Shawwal" to "شوال",
        "Dhul Qa'dah" to "ذو القعدة",
        "Dhul Hijjah" to "ذو الحجة"
    )

    val sacredMonths = setOf(1, 7, 11, 12) // Muharram, Rajab, Dhul Qa'dah, Dhul Hijjah

    val keyIslamicEvents = listOf(
        IslamicEvent(1, 1, "Islamic New Year (Hijri)", "Milestone", "Commemorates the blessed Hijrah of Prophet Muhammad ﷺ to Madinah.", false),
        IslamicEvent(1, 9, "Tasu'a", "Recommended Fast", "Recommended to fast alongside Ashura (10th Muharram).", true),
        IslamicEvent(1, 10, "Day of Ashura", "Recommended Fast", "Expiates the minor sins of the previous year (Sahih Muslim).", true),
        IslamicEvent(3, 12, "Seerah Remembrance", "History", "Month of Rabi' al-Awwal — time to study the noble Seerah of the Messenger ﷺ.", false),
        IslamicEvent(7, 1, "Start of Rajab", "Sacred Month", "One of the four Sacred Months (Al-Ashhur al-Hurum).", false),
        IslamicEvent(7, 27, "Al-Isra wal-Mi'raj Commemoration", "History", "Reflecting on the Night Journey and the gift of five daily prayers.", false),
        IslamicEvent(8, 15, "Mid-Sha'ban", "Worship", "Preparing hearts and deeds for the arrival of Ramadan.", false),
        IslamicEvent(9, 1, "Start of Ramadan", "Obligatory Fast", "The month in which the Noble Quran was revealed.", true),
        IslamicEvent(9, 17, "Battle of Badr Milestone", "History", "Day of Criterion (Yawm al-Furqan) in 2 AH.", false),
        IslamicEvent(9, 20, "Conquest of Makkah Milestone", "History", "Peaceful return to Makkah and purification of the Kaaba (8 AH).", false),
        IslamicEvent(9, 27, "Last Ten Nights / Laylat al-Qadr Search", "Worship", "Seek Laylat al-Qadr in the odd nights of the last ten days.", false),
        IslamicEvent(10, 1, "Eid al-Fitr", "Eid Celebration", "Day of gratitude and charity (Zakat al-Fitr). Fasting is prohibited on Eid.", false),
        IslamicEvent(10, 2, "Six Days of Shawwal Begin", "Recommended Fast", "Fasting 6 days in Shawwal after Ramadan equals a lifetime of fasting.", true),
        IslamicEvent(11, 1, "Start of Dhul Qa'dah", "Sacred Month", "One of the four Sacred Months of peace and preparation for Hajj.", false),
        IslamicEvent(12, 1, "First Ten Days of Dhul Hijjah", "Sacred Days", "The most blessed days of the year for righteous deeds and dhikr.", true),
        IslamicEvent(12, 9, "Day of Arafah", "Recommended Fast", "Greatest day of Hajj; fasting for non-pilgrims expiates two years of sins.", true),
        IslamicEvent(12, 10, "Eid al-Adha", "Eid Celebration", "Festival of Sacrifice following the Sunnah of Prophet Ibrahim (AS).", false)
    )

    /**
     * Converts a Gregorian Calendar date to HijriDate using Kuwaiti/Umm-al-Qura aligned
     * tabular conversion plus mode and manual (-1/0/+1) day adjustment.
     */
    fun gregorianToHijri(
        gregorianCal: Calendar,
        mode: HijriCalculationMode,
        manualOffsetDays: Int
    ): HijriDate {
        val modeShift = when (mode) {
            HijriCalculationMode.UMM_AL_QURA -> 0
            HijriCalculationMode.ASTRONOMICAL -> 0
            HijriCalculationMode.REGIONAL_SIGHTING -> -1
        }
        val adjustedCal = (gregorianCal.clone() as Calendar).apply {
            add(Calendar.DAY_OF_MONTH, manualOffsetDays + modeShift)
        }
        val year = adjustedCal.get(Calendar.YEAR)
        val month = adjustedCal.get(Calendar.MONTH) + 1
        val day = adjustedCal.get(Calendar.DAY_OF_MONTH)

        val jd = gregorianToJulianDay(year, month, day)
        return julianDayToHijri(jd)
    }

    fun hijriToGregorian(
        hYear: Int,
        hMonth: Int,
        hDay: Int,
        mode: HijriCalculationMode,
        manualOffsetDays: Int
    ): Calendar {
        val modeShift = when (mode) {
            HijriCalculationMode.UMM_AL_QURA -> 0
            HijriCalculationMode.ASTRONOMICAL -> 0
            HijriCalculationMode.REGIONAL_SIGHTING -> -1
        }
        val jd = hijriToJulianDay(hYear, hMonth, hDay)
        val (gYear, gMonth, gDay) = julianDayToGregorian(jd)
        return GregorianCalendar(gYear, gMonth - 1, gDay).apply {
            add(Calendar.DAY_OF_MONTH, -(manualOffsetDays + modeShift))
        }
    }

    fun daysInHijriMonth(hYear: Int, hMonth: Int): Int {
        // In standard Islamic tabular calendar, odd months have 30 days, even months 29,
        // and 12th month has 30 in a Hijri leap year.
        val isLeap = ((11 * hYear + 14) % 30) < 11
        return if (hMonth % 2 == 1 || (hMonth == 12 && isLeap)) 30 else 29
    }

    fun isAyyamAlBeed(hDay: Int): Boolean = hDay in 13..15

    fun getEventsForHijriDate(hMonth: Int, hDay: Int): List<IslamicEvent> =
        keyIslamicEvents.filter { it.hijriMonth == hMonth && it.hijriDay == hDay }

    private fun gregorianToJulianDay(year: Int, month: Int, day: Int): Int {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0).toInt()
        val b = 2 - a + floor(a / 4.0).toInt()
        return (floor(365.25 * (y + 4716)).toInt() +
            floor(30.6001 * (m + 1)).toInt() +
            day + b - 1524)
    }

    private fun julianDayToGregorian(jd: Int): Triple<Int, Int, Int> {
        val z = jd
        val w = floor((z - 1867216.25) / 36524.25).toInt()
        val x = floor(w / 4.0).toInt()
        val a = z + 1 + w - x
        val b = a + 1524
        val c = floor((b - 122.1) / 365.25).toInt()
        val d = floor(365.25 * c).toInt()
        val e = floor((b - d) / 30.6001).toInt()
        val day = b - d - floor(30.6001 * e).toInt()
        val month = if (e <= 13) e - 1 else e - 13
        val year = if (month > 2) c - 4716 else c - 4715
        return Triple(year, month, day)
    }

    private fun hijriToJulianDay(hYear: Int, hMonth: Int, hDay: Int): Int {
        return hDay +
            floor(29.5 * (hMonth - 1)).toInt() +
            (hYear - 1) * 354 +
            floor((3 + 11 * hYear) / 30.0).toInt() +
            1948439
    }

    private fun julianDayToHijri(jd: Int): HijriDate {
        val l = jd - 1948440 + 10632
        val n = floor((l - 1) / 10631.0).toInt()
        val l1 = l - 10631 * n + 354
        val j = (floor((10985 - l1) / 5316.0).toInt()) * (floor((50 * l1) / 17719.0).toInt()) +
            (floor(l1 / 5670.0).toInt()) * (floor((43 * l1) / 15238.0).toInt())
        val l2 = l1 - (floor((30 - j) / 15.0).toInt()) * (floor((17719 * j) / 50.0).toInt()) -
            (floor(j / 16.0).toInt()) * (floor((15238 * j) / 43.0).toInt()) + 29
        val month = floor((24 * l2) / 709.0).toInt().coerceIn(1, 12)
        val day = (l2 - floor((709 * month) / 24.0).toInt()).coerceIn(1, 30)
        val year = 30 * n + j - 30

        val (enName, arName) = hijriMonths[month - 1]
        return HijriDate(
            year = year,
            month = month,
            day = day,
            monthName = enName,
            monthArabic = arName,
            isSacredMonth = month in sacredMonths
        )
    }
}
