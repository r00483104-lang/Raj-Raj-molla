package com.example.util

import com.example.model.CityLocation
import com.example.model.PrayerTimesResult
import java.util.Calendar
import java.util.TimeZone
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

object PrayerTimesEngine {

    private const val KAABA_LAT = 21.422487
    private const val KAABA_LNG = 39.826206

    val presetCities = listOf(
        CityLocation("makkah", "Makkah Al-Mukarramah", "Saudi Arabia", 21.3891, 39.8579, "Asia/Riyadh"),
        CityLocation("madinah", "Madinah Al-Munawwarah", "Saudi Arabia", 24.5247, 39.5692, "Asia/Riyadh"),
        CityLocation("delhi", "New Delhi", "India", 28.6139, 77.2090, "Asia/Kolkata"),
        CityLocation("mumbai", "Mumbai", "India", 19.0760, 72.8777, "Asia/Kolkata"),
        CityLocation("karachi", "Karachi", "Pakistan", 24.8607, 67.0011, "Asia/Karachi"),
        CityLocation("lahore", "Lahore", "Pakistan", 31.5204, 74.3587, "Asia/Karachi"),
        CityLocation("dhaka", "Dhaka", "Bangladesh", 23.8103, 90.4125, "Asia/Dhaka"),
        CityLocation("istanbul", "Istanbul", "Turkey", 41.0082, 28.9784, "Europe/Istanbul"),
        CityLocation("cairo", "Cairo", "Egypt", 30.0444, 31.2357, "Africa/Cairo"),
        CityLocation("dubai", "Dubai", "UAE", 25.2048, 55.2708, "Asia/Dubai"),
        CityLocation("kualalumpur", "Kuala Lumpur", "Malaysia", 3.1390, 101.6869, "Asia/Kuala_Lumpur"),
        CityLocation("london", "London", "United Kingdom", 51.5072, -0.1276, "Europe/London"),
        CityLocation("newyork", "New York", "USA", 40.7128, -74.0060, "America/New_York")
    )

    fun calculateQiblaBearing(lat: Double, lng: Double): Double {
        val phiK = Math.toRadians(KAABA_LAT)
        val lambdaK = Math.toRadians(KAABA_LNG)
        val phi = Math.toRadians(lat)
        val lambda = Math.toRadians(lng)

        val y = sin(lambdaK - lambda)
        val x = cos(phi) * tan(phiK) - sin(phi) * cos(lambdaK - lambda)
        val bearing = Math.toDegrees(atan2(y, x))
        return (bearing + 360.0) % 360.0
    }

    fun calculatePrayerTimes(
        latitude: Double,
        longitude: Double,
        timeZoneId: String,
        date: Calendar = Calendar.getInstance(),
        hanafiAsr: Boolean = false
    ): PrayerTimesResult {
        val tz = TimeZone.getTimeZone(timeZoneId)
        val tzOffsetHours = tz.getOffset(date.timeInMillis) / 3600000.0

        val year = date.get(Calendar.YEAR)
        val month = date.get(Calendar.MONTH) + 1
        val day = date.get(Calendar.DAY_OF_MONTH)

        val jd = julianDate(year, month, day) - longitude / (15.0 * 24.0)
        val (decl, eqTime) = sunPosition(jd)

        val dhuhrHour = fixHour(12.0 + tzOffsetHours - longitude / 15.0 - eqTime)
        val sunriseHour = sunAngleTime(latitude, decl, dhuhrHour, 0.833, ccw = true)
        val sunsetHour = sunAngleTime(latitude, decl, dhuhrHour, 0.833, ccw = false)
        val fajrHour = sunAngleTime(latitude, decl, dhuhrHour, 18.0, ccw = true)
        val ishaHour = sunAngleTime(latitude, decl, dhuhrHour, 18.0, ccw = false)
        val asrFactor = if (hanafiAsr) 2.0 else 1.0
        val asrHour = asrTime(latitude, decl, dhuhrHour, asrFactor)

        val nowCal = Calendar.getInstance(tz)
        val nowHour = nowCal.get(Calendar.HOUR_OF_DAY) + nowCal.get(Calendar.MINUTE) / 60.0

        val slots = listOf(
            "Fajr" to fajrHour,
            "Sunrise" to sunriseHour,
            "Dhuhr" to dhuhrHour,
            "Asr" to asrHour,
            "Maghrib" to sunsetHour,
            "Isha" to ishaHour
        )
        val nextSlot = slots.firstOrNull { it.second > nowHour } ?: ("Fajr" to fajrHour)

        return PrayerTimesResult(
            fajr = formatHour(fajrHour),
            sunrise = formatHour(sunriseHour),
            dhuhr = formatHour(dhuhrHour),
            asr = formatHour(asrHour),
            maghrib = formatHour(sunsetHour),
            isha = formatHour(ishaHour),
            nextPrayerName = nextSlot.first,
            nextPrayerTime = formatHour(nextSlot.second),
            qiblaBearingDegrees = calculateQiblaBearing(latitude, longitude)
        )
    }

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun sunPosition(jd: Double): Pair<Double, Double> {
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * sinDeg(g) + 0.020 * sinDeg(2 * g))
        val e = 23.439 - 0.00000036 * d
        val ra = atan2Deg(cosDeg(e) * sinDeg(l), cosDeg(l)) / 15.0
        val eqTime = q / 15.0 - fixHour(ra)
        val decl = asinDeg(sinDeg(e) * sinDeg(l))
        return decl to eqTime
    }

    private fun sunAngleTime(lat: Double, decl: Double, dhuhr: Double, angle: Double, ccw: Boolean): Double {
        val num = -sinDeg(angle) - sinDeg(lat) * sinDeg(decl)
        val den = cosDeg(lat) * cosDeg(decl)
        val ratio = (num / den).coerceIn(-0.9999, 0.9999)
        val t = acosDeg(ratio) / 15.0
        return dhuhr + if (ccw) -t else t
    }

    private fun asrTime(lat: Double, decl: Double, dhuhr: Double, factor: Double): Double {
        val angle = -atanDeg(1.0 / (factor + tanDeg(abs(lat - decl))))
        return sunAngleTime(lat, decl, dhuhr, angle, ccw = false)
    }

    private fun formatHour(hour: Double): String {
        val hNorm = fixHour(hour + 0.5 / 60.0)
        val h24 = floor(hNorm).toInt() % 24
        val min = floor((hNorm - floor(hNorm)) * 60.0).toInt().coerceIn(0, 59)
        val amPm = if (h24 < 12) "AM" else "PM"
        val h12 = when {
            h24 == 0 -> 12
            h24 > 12 -> h24 - 12
            else -> h24
        }
        return String.format("%d:%02d %s", h12, min, amPm)
    }

    private fun fixAngle(a: Double): Double = a - 360.0 * floor(a / 360.0)
    private fun fixHour(a: Double): Double = a - 24.0 * floor(a / 24.0)
    private fun sinDeg(d: Double) = sin(d * PI / 180.0)
    private fun cosDeg(d: Double) = cos(d * PI / 180.0)
    private fun tanDeg(d: Double) = tan(d * PI / 180.0)
    private fun asinDeg(x: Double) = asin(x) * 180.0 / PI
    private fun acosDeg(x: Double) = acos(x) * 180.0 / PI
    private fun atanDeg(x: Double) = atan(x) * 180.0 / PI
    private fun atan2Deg(y: Double, x: Double) = atan2(y, x) * 180.0 / PI
}
