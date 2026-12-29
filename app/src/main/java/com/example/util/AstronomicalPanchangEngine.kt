package com.example.util

import java.util.Calendar
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.sin

/**
 * 100% offline astronomical ephemeris engine based on Jean Meeus ("Astronomical Algorithms")
 * and the Chitrapaksha / Lahiri Ayanamsa for Vedic Sidereal Panchang computation.
 *
 * Computes accurate Sun & Moon sidereal longitudes, Tithi, Nakshatra, Yoga, Karana,
 * Amanta/Purnimanta lunar months (with Adhika Maas detection), Sun/Moon Rashis,
 * Vikram Samvat, Shaka Samvat, Kaliyuga Samvat, Samvatsara, Ayana, and Ritu.
 */
object AstronomicalPanchangEngine {

    private const val DEG2RAD = Math.PI / 180.0
    private const val J2000_JD = 2451545.0

    val IST_TIME_ZONE: TimeZone = TimeZone.getTimeZone("Asia/Kolkata")

    fun istCalendar(timeMillis: Long = System.currentTimeMillis()): Calendar =
        Calendar.getInstance(IST_TIME_ZONE).apply {
            this.timeInMillis = timeMillis
        }

    @Volatile
    private var cachedMinuteKey: Long = Long.MIN_VALUE

    @Volatile
    private var cachedSnapshot: Snapshot? = null

    // Major periodic longitude terms for the Moon (Meeus Ch. 47, Table 47.A)
    // Columns: D, M, M', F, coefficient in 1e-6 degrees
    private val lunarLonTerms = arrayOf(
        intArrayOf(0, 0, 1, 0, 6288774),
        intArrayOf(2, 0, -1, 0, 1274027),
        intArrayOf(2, 0, 0, 0, 658314),
        intArrayOf(0, 0, 2, 0, 213618),
        intArrayOf(0, 1, 0, 0, -185116),
        intArrayOf(0, 0, 0, 2, -114332),
        intArrayOf(2, 0, -2, 0, 58793),
        intArrayOf(2, -1, -1, 0, 57066),
        intArrayOf(2, 0, 1, 0, 53322),
        intArrayOf(2, -1, 0, 0, 45758),
        intArrayOf(0, 1, -1, 0, -40923),
        intArrayOf(1, 0, 0, 0, -34720),
        intArrayOf(0, 1, 1, 0, -30383),
        intArrayOf(2, 0, 0, -2, 15327),
        intArrayOf(0, 0, 1, 2, -12528),
        intArrayOf(0, 0, 1, -2, 10980),
        intArrayOf(4, 0, -1, 0, 10675),
        intArrayOf(0, 0, 3, 0, 10034),
        intArrayOf(4, 0, -2, 0, 8548),
        intArrayOf(2, 1, -1, 0, -7888),
        intArrayOf(2, 1, 0, 0, -6766),
        intArrayOf(1, 0, -1, 0, -5163),
        intArrayOf(1, 1, 0, 0, 4987),
        intArrayOf(2, -1, 1, 0, 4036),
        intArrayOf(2, 0, 2, 0, 3994),
        intArrayOf(4, 0, 0, 0, 3861),
        intArrayOf(2, 0, -3, 0, 3665),
        intArrayOf(0, 1, -2, 0, -2689),
        intArrayOf(2, 0, -1, 2, -2602),
        intArrayOf(2, -1, -2, 0, 2390),
        intArrayOf(1, 0, 1, 0, -2348),
        intArrayOf(2, -2, 0, 0, 2236),
        intArrayOf(0, 1, 2, 0, -2120),
        intArrayOf(0, 2, 0, 0, -2069),
        intArrayOf(2, -2, -1, 0, 2048),
        intArrayOf(2, 0, 1, -2, -1773),
        intArrayOf(2, 0, 0, 2, -1595),
        intArrayOf(4, -1, -1, 0, 1215),
        intArrayOf(0, 0, 2, 2, -1110),
        intArrayOf(3, 0, -1, 0, -892)
    )

    data class Snapshot(
        val jdUt: Double,
        val siderealSunDeg: Double,
        val siderealMoonDeg: Double,
        val ayanamsaDeg: Double,
        val elongationDeg: Double,
        val tithiNumber: Int,         // 1..30 (1..15 Shukla, 16..30 Krishna)
        val isShuklaPaksha: Boolean,
        val pakshaTithiIndex: Int,    // 0..14
        val nakshatraIndex: Int,      // 0..26
        val yogaIndex: Int,           // 0..26
        val karanaHalfIndex: Int,     // 0..59
        val karanaTableIndex: Int,    // 0..10 (aligned to PanchangCalculator.karanas)
        val sunRashiIndex: Int,       // 0..11
        val moonRashiIndex: Int,      // 0..11
        val amantaMonthIndex: Int,    // 0..11 (0 = Chaitra .. 8 = Margashirsha .. 11 = Phalguna)
        val purnimantaMonthIndex: Int,// 0..11
        val isAdhikaMaas: Boolean,
        val vikramYear: Int,
        val shakaYear: Int,
        val kaliyugaYear: Int,
        val samvatsaraIndex: Int,       // 0..59 (Shaka / South Indian Chandramana)
        val vikramSamvatsaraIndex: Int  // 0..59 (Vikram / North Indian Barhaspatya)
    )

    fun normalizeDeg(deg: Double): Double {
        var r = deg % 360.0
        if (r < 0.0) r += 360.0
        return r
    }

    /**
     * Converts an exact calendar instant into Julian Day (UT).
     */
    fun toJulianDayUt(calendar: Calendar): Double {
        val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
        utc.timeInMillis = calendar.timeInMillis
        var year = utc.get(Calendar.YEAR)
        var month = utc.get(Calendar.MONTH) + 1
        val day = utc.get(Calendar.DAY_OF_MONTH)
        val hourDecimal =
            utc.get(Calendar.HOUR_OF_DAY) +
                utc.get(Calendar.MINUTE) / 60.0 +
                utc.get(Calendar.SECOND) / 3600.0 +
                utc.get(Calendar.MILLISECOND) / 3_600_000.0

        if (month <= 2) {
            year -= 1
            month += 12
        }
        val a = year / 100
        val b = 2 - a + a / 4
        return floor(365.25 * (year + 4716)) +
            floor(30.6001 * (month + 1)) +
            day +
            hourDecimal / 24.0 +
            b - 1524.5
    }

    /**
     * Chitrapaksha / Lahiri Ayanamsa in degrees for Julian Day (UT).
     */
    fun lahiriAyanamsaDeg(jdUt: Double): Double {
        val t = (jdUt - J2000_JD) / 36525.0
        return 23.853056 + 1.3969713 * t + 0.0003086 * t * t
    }

    /**
     * Apparent geocentric tropical longitude of the Sun in degrees (Meeus Ch. 25).
     */
    fun apparentSunTropicalDeg(jdUt: Double): Double {
        val t = (jdUt - J2000_JD) / 36525.0
        val l0 = normalizeDeg(280.46646 + 36000.76983 * t + 0.0003032 * t * t)
        val m = normalizeDeg(357.52911 + 35999.05029 * t - 0.0001537 * t * t)
        val mRad = m * DEG2RAD

        val c = (1.914602 - 0.004817 * t - 0.000014 * t * t) * sin(mRad) +
            (0.019993 - 0.000101 * t) * sin(2.0 * mRad) +
            0.000289 * sin(3.0 * mRad)

        val trueLon = l0 + c
        val omega = (125.04 - 1934.136 * t) * DEG2RAD
        return normalizeDeg(trueLon - 0.00569 - 0.00478 * sin(omega))
    }

    /**
     * Apparent geocentric tropical longitude of the Moon in degrees (Meeus Ch. 47).
     */
    fun apparentMoonTropicalDeg(jdUt: Double): Double {
        val t = (jdUt - J2000_JD) / 36525.0
        val t2 = t * t
        val t3 = t2 * t
        val t4 = t3 * t

        val lPrime = normalizeDeg(218.3164477 + 481267.88123421 * t - 0.0015786 * t2 + t3 / 538841.0 - t4 / 65194000.0)
        val d = normalizeDeg(297.8501921 + 445267.1114034 * t - 0.0018819 * t2 + t3 / 545868.0 - t4 / 113065000.0)
        val m = normalizeDeg(357.5291092 + 35999.0502909 * t - 0.0001536 * t2 + t3 / 24490000.0)
        val mPrime = normalizeDeg(134.9633964 + 477198.8675055 * t + 0.0087414 * t2 + t3 / 69699.0 - t4 / 14712000.0)
        val f = normalizeDeg(93.2720950 + 483202.0175233 * t - 0.0036539 * t2 - t3 / 3526000.0 + t4 / 863310000.0)

        val e = 1.0 - 0.002516 * t - 0.0000074 * t2
        var sumL = 0.0
        for (term in lunarLonTerms) {
            val arg = (term[0] * d + term[1] * m + term[2] * mPrime + term[3] * f) * DEG2RAD
            var coeff = term[4].toDouble()
            val absM = abs(term[1])
            if (absM == 1) coeff *= e
            else if (absM == 2) coeff *= e * e
            sumL += coeff * sin(arg)
        }

        // Additional Venus & Jupiter perturbations (Meeus Ch. 47)
        val a1 = normalizeDeg(119.75 + 131.849 * t) * DEG2RAD
        val a2 = normalizeDeg(53.09 + 479264.290 * t) * DEG2RAD
        sumL += 3958.0 * sin(a1) + 1962.0 * sin((lPrime - f) * DEG2RAD) + 318.0 * sin(a2)

        // Nutation in longitude (dominant term)
        val omega = (125.04452 - 1934.136261 * t) * DEG2RAD
        val nutationLon = -0.004778 * sin(omega)

        return normalizeDeg(lPrime + sumL / 1_000_000.0 + nutationLon)
    }

    private fun siderealSunDeg(jdUt: Double): Double =
        normalizeDeg(apparentSunTropicalDeg(jdUt) - lahiriAyanamsaDeg(jdUt))

    private fun siderealMoonDeg(jdUt: Double): Double =
        normalizeDeg(apparentMoonTropicalDeg(jdUt) - lahiriAyanamsaDeg(jdUt))

    private fun signedElongationDeg(jdUt: Double): Double {
        var diff = normalizeDeg(apparentMoonTropicalDeg(jdUt) - apparentSunTropicalDeg(jdUt))
        if (diff > 180.0) diff -= 360.0
        return diff
    }

    /**
     * Finds the exact Julian Day (UT) of the nearest New Moon (Amavasya) to `estimateJd`
     * using Newton iterations on lunar-solar elongation.
     */
    private fun refineNewMoonJd(estimateJd: Double): Double {
        var jd = estimateJd
        repeat(8) {
            val err = signedElongationDeg(jd)
            if (abs(err) < 0.0005) return jd
            // Mean synodic speed of Moon relative to Sun ≈ 12.190749 deg/day
            jd -= err / 12.190749
        }
        return jd
    }

    /**
     * Computes a complete sidereal Vedic Panchang snapshot for any instant,
     * aligned to Indian Standard Time (IST / Asia/Kolkata).
     */
    fun compute(calendar: Calendar = istCalendar()): Snapshot {
        val minuteKey = calendar.timeInMillis / 60_000L
        val existing = cachedSnapshot
        if (existing != null && cachedMinuteKey == minuteKey) {
            return existing
        }

        val istCal = istCalendar(calendar.timeInMillis)
        val jdUt = toJulianDayUt(istCal)
        val ayanamsa = lahiriAyanamsaDeg(jdUt)
        val sunSid = normalizeDeg(apparentSunTropicalDeg(jdUt) - ayanamsa)
        val moonSid = normalizeDeg(apparentMoonTropicalDeg(jdUt) - ayanamsa)
        val elongation = normalizeDeg(moonSid - sunSid)

        val tithiNumber = (floor(elongation / 12.0).toInt() + 1).coerceIn(1, 30)
        val isShukla = tithiNumber <= 15
        val pakshaTithiIndex = if (isShukla) tithiNumber - 1 else tithiNumber - 16

        val nakshatraIndex = floor(moonSid / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val yogaIndex = floor(normalizeDeg(sunSid + moonSid) / (360.0 / 27.0)).toInt().coerceIn(0, 26)

        val karanaHalfIndex = floor(elongation / 6.0).toInt().coerceIn(0, 59)
        val karanaTableIndex = when (karanaHalfIndex) {
            0 -> 10  // किंस्तुघ्न
            57 -> 7  // शकुनि
            58 -> 8  // चतुष्पाद्
            59 -> 9  // नाग
            else -> (karanaHalfIndex - 1) % 7 // 0..6: बव, बालव, कौलव, तैतिल, गर, वणिज, विष्टि
        }

        val sunRashiIndex = floor(sunSid / 30.0).toInt().coerceIn(0, 11)
        val moonRashiIndex = floor(moonSid / 30.0).toInt().coerceIn(0, 11)

        // Exact lunar month (Amanta & Purnimanta) via enclosing New Moons
        val daysSinceNewMoon = elongation / 12.190749
        val prevNewMoonJd = refineNewMoonJd(jdUt - daysSinceNewMoon).let {
            if (it > jdUt) refineNewMoonJd(it - 29.530589) else it
        }
        val nextNewMoonJd = refineNewMoonJd(prevNewMoonJd + 29.530589)

        val sunRashiPrevNm = floor(siderealSunDeg(prevNewMoonJd) / 30.0).toInt().coerceIn(0, 11)
        val sunRashiNextNm = floor(siderealSunDeg(nextNewMoonJd) / 30.0).toInt().coerceIn(0, 11)

        val isAdhikaMaas = sunRashiPrevNm == sunRashiNextNm
        val amantaMonthIndex = (sunRashiPrevNm + 1) % 12
        val purnimantaMonthIndex = if (isShukla) amantaMonthIndex else (amantaMonthIndex + 1) % 12

        // Year calculation aligned to Chaitra Shukla Pratipada (Amanta month 0 = Chaitra) in IST
        val gregYear = istCal.get(Calendar.YEAR)
        val gregMonth = istCal.get(Calendar.MONTH) // 0=Jan..11=Dec
        val isBeforeChaitraNewYear = gregMonth <= Calendar.MARCH && amantaMonthIndex >= 9
        val vikramYear = if (isBeforeChaitraNewYear) gregYear + 56 else gregYear + 57
        val shakaYear = if (isBeforeChaitraNewYear) gregYear - 79 else gregYear - 78
        val kaliyugaYear = gregYear + 3102

        // Prabhavadi 60-year Samvatsara cycle:
        // - Shaka/South Indian reckoning (Shaka 1948 = पराभव, index 39)
        // - Vikram/North Indian reckoning (Vikram 2083 = सिद्धार्थी, index 52)
        val samvatsaraIndex = ((shakaYear + 11) % 60 + 60) % 60
        val vikramSamvatsaraIndex = ((vikramYear + 9) % 60 + 60) % 60

        val result = Snapshot(
            jdUt = jdUt,
            siderealSunDeg = sunSid,
            siderealMoonDeg = moonSid,
            ayanamsaDeg = ayanamsa,
            elongationDeg = elongation,
            tithiNumber = tithiNumber,
            isShuklaPaksha = isShukla,
            pakshaTithiIndex = pakshaTithiIndex,
            nakshatraIndex = nakshatraIndex,
            yogaIndex = yogaIndex,
            karanaHalfIndex = karanaHalfIndex,
            karanaTableIndex = karanaTableIndex,
            sunRashiIndex = sunRashiIndex,
            moonRashiIndex = moonRashiIndex,
            amantaMonthIndex = amantaMonthIndex,
            purnimantaMonthIndex = purnimantaMonthIndex,
            isAdhikaMaas = isAdhikaMaas,
            vikramYear = vikramYear,
            shakaYear = shakaYear,
            kaliyugaYear = kaliyugaYear,
            samvatsaraIndex = samvatsaraIndex,
            vikramSamvatsaraIndex = vikramSamvatsaraIndex
        )
        cachedMinuteKey = minuteKey
        cachedSnapshot = result
        return result
    }
}
