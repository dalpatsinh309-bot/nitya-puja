package com.example.util

import com.example.model.HindiReminderType
import com.example.model.HindiTithiReminder
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

object SadhanaAndReminderUtils {

    private val istZone: TimeZone = TimeZone.getTimeZone("Asia/Kolkata")

    fun todayIstKey(nowMillis: Long = System.currentTimeMillis()): String {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { timeZone = istZone }
        return fmt.format(java.util.Date(nowMillis))
    }

    fun formatDateKey(year: Int, monthZeroBased: Int, dayOfMonth: Int): String =
        String.format(Locale.US, "%04d-%02d-%02d", year, monthZeroBased + 1, dayOfMonth)

    fun istCalendar(nowMillis: Long = System.currentTimeMillis()): Calendar =
        Calendar.getInstance(istZone).apply { timeInMillis = nowMillis }

    fun normalizeLunarMonth(raw: String): String {
        return raw
            .replace(Regex("\\(.*?\\)"), "")
            .replace("मास", "")
            .replace("मासे", "")
            .trim()
    }

    fun normalizePaksha(raw: String): String {
        return when {
            raw.contains("कृष्ण") -> "कृष्ण पक्ष"
            raw.contains("शुक्ल") -> "शुक्ल पक्ष"
            else -> raw.trim()
        }
    }

    fun normalizeTithi(raw: String): String {
        return raw
            .replace("तिथौ", "")
            .replace("तिथि", "")
            .trim()
    }

    fun matchesTodayPanchang(reminder: HindiTithiReminder, panchang: PanchangInfo): Boolean {
        val rMonth = normalizeLunarMonth(reminder.lunarMonth)
        val pMonth = normalizeLunarMonth(panchang.lunarMonth)
        val rPaksha = normalizePaksha(reminder.paksha)
        val pPaksha = normalizePaksha(panchang.paksha)
        val rTithi = normalizeTithi(reminder.tithi)
        val pTithi = normalizeTithi(panchang.tithi)

        if (rMonth.isBlank() || rPaksha.isBlank() || rTithi.isBlank()) return false
        return rMonth == pMonth && rPaksha == pPaksha && rTithi == pTithi
    }

    fun matchingRemindersForPanchang(
        reminders: List<HindiTithiReminder>,
        panchang: PanchangInfo
    ): List<HindiTithiReminder> = reminders.filter { matchesTodayPanchang(it, panchang) }

    fun serializeReminders(reminders: List<HindiTithiReminder>): String =
        reminders.joinToString(separator = "|||") { r ->
            fun clean(s: String) = s.replace(":::", " ").replace("|||", " ").trim()
            listOf(
                clean(r.id),
                clean(r.name),
                r.type.name,
                clean(r.lunarMonth),
                clean(r.paksha),
                clean(r.tithi),
                clean(r.note)
            ).joinToString(":::")
        }

    fun deserializeReminders(raw: String?): List<HindiTithiReminder> {
        if (raw.isNullOrBlank()) return emptyList()
        return raw.split("|||").mapNotNull { chunk ->
            val parts = chunk.split(":::")
            if (parts.size >= 6 && parts[0].isNotBlank() && parts[1].isNotBlank()) {
                val type = runCatching { HindiReminderType.valueOf(parts[2]) }
                    .getOrDefault(HindiReminderType.OTHER)
                HindiTithiReminder(
                    id = parts[0],
                    name = parts[1],
                    type = type,
                    lunarMonth = parts[3],
                    paksha = parts[4],
                    tithi = parts[5],
                    note = parts.getOrElse(6) { "" }
                )
            } else {
                null
            }
        }
    }

    fun countCompletedInMonth(
        completedDates: Set<String>,
        year: Int,
        monthZeroBased: Int
    ): Int {
        val prefix = String.format(Locale.US, "%04d-%02d-", year, monthZeroBased + 1)
        return completedDates.count { it.startsWith(prefix) }
    }

    /**
     * Computes consecutive completed days ending today (or ending yesterday if today is not marked yet).
     */
    fun calculateCurrentStreak(
        completedDates: Set<String>,
        todayKey: String = todayIstKey()
    ): Int {
        if (completedDates.isEmpty()) return 0
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { timeZone = istZone }
        val cal = Calendar.getInstance(istZone)
        val todayDate = runCatching { fmt.parse(todayKey) }.getOrNull() ?: return 0
        cal.time = todayDate

        if (todayKey !in completedDates) {
            cal.add(Calendar.DAY_OF_YEAR, -1)
            val yesterdayKey = fmt.format(cal.time)
            if (yesterdayKey !in completedDates) return 0
        }

        var streak = 0
        while (true) {
            val key = fmt.format(cal.time)
            if (key in completedDates) {
                streak++
                cal.add(Calendar.DAY_OF_YEAR, -1)
            } else {
                break
            }
        }
        return streak
    }

    fun hindiMonthName(monthZeroBased: Int): String = when (monthZeroBased) {
        0 -> "जनवरी"
        1 -> "फ़रवरी"
        2 -> "मार्च"
        3 -> "अप्रैल"
        4 -> "मई"
        5 -> "जून"
        6 -> "जुलाई"
        7 -> "अगस्त"
        8 -> "सितम्बर"
        9 -> "अक्टूबर"
        10 -> "नवम्बर"
        11 -> "दिसम्बर"
        else -> ""
    }
}
