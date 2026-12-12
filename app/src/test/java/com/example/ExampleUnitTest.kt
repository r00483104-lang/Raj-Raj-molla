package com.example

import com.example.model.HijriCalculationMode
import com.example.util.HijriCalendarEngine
import com.example.util.PrayerTimesEngine
import java.util.GregorianCalendar
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun hijri_conversion_and_offset_work_consistently() {
        val cal = GregorianCalendar(2026, 2, 20) // March 20, 2026
        val base = HijriCalendarEngine.gregorianToHijri(cal, HijriCalculationMode.UMM_AL_QURA, 0)
        val plusOne = HijriCalendarEngine.gregorianToHijri(cal, HijriCalculationMode.UMM_AL_QURA, 1)
        val regional = HijriCalendarEngine.gregorianToHijri(cal, HijriCalculationMode.REGIONAL_SIGHTING, 0)

        assertTrue(base.year >= 1447)
        assertTrue(base.month in 1..12)
        assertTrue(base.day in 1..30)
        assertTrue(plusOne.day != base.day || plusOne.month != base.month)
        assertTrue(regional.day != base.day || regional.month != base.month)
    }

    @Test
    fun qibla_bearing_from_delhi_points_west_southwest() {
        val bearing = PrayerTimesEngine.calculateQiblaBearing(28.6139, 77.2090)
        // Delhi to Makkah is ~266 degrees
        assertTrue(bearing in 260.0..272.0)
    }

    @Test
    fun prayer_times_calculate_valid_strings() {
        val result = PrayerTimesEngine.calculatePrayerTimes(21.3891, 39.8579, "Asia/Riyadh")
        assertTrue(result.fajr.endsWith("AM"))
        assertTrue(result.maghrib.endsWith("PM"))
        assertEquals(6, listOf(result.fajr, result.sunrise, result.dhuhr, result.asr, result.maghrib, result.isha).size)
    }
}
