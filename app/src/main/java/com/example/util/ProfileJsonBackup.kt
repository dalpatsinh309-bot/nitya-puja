package com.example.util

import com.example.model.AncestorProfile
import com.example.model.HindiReminderType
import com.example.model.HindiTithiReminder
import com.example.model.UserProfile

data class ProfileBackupPayload(
    val profile: UserProfile,
    val completedPujaDates: Set<String> = emptySet(),
    val hindiTithiReminders: List<HindiTithiReminder> = emptyList()
)

/**
 * 100% offline JSON backup & restore serializer using pure Kotlin.
 * Zero network calls, zero third-party dependencies, and works identically
 * on Android devices and plain JVM unit tests.
 */
object ProfileJsonBackup {

    const val SCHEMA_VERSION = 1

    fun exportToJson(
        profile: UserProfile,
        completedPujaDates: Set<String> = emptySet(),
        hindiTithiReminders: List<HindiTithiReminder> = emptyList()
    ): String = buildString {
        appendLine("{")
        appendLine("  \"schemaVersion\": $SCHEMA_VERSION,")
        appendLine("  \"app\": \"nitya_puja_offline\",")
        appendLine("  \"profile\": {")
        val fields = listOf(
            "fullName" to jsonStr(profile.fullName),
            "parentsNames" to jsonStr(profile.parentsNames),
            "gotraOption" to jsonStr(profile.gotraOption.name),
            "gotra" to jsonStr(profile.gotra),
            "birthDate" to jsonStr(profile.birthDate),
            "birthTime" to jsonStr(profile.birthTime),
            "state" to jsonStr(profile.state),
            "city" to jsonStr(profile.city),
            "smartaPeetha" to jsonStr(profile.smartaPeetha.name),
            "guruName" to jsonStr(profile.guruName),
            "ishtaDev" to jsonStr(profile.ishtaDev),
            "kuladevata" to jsonStr(profile.kuladevata),
            "kuladevi" to jsonStr(profile.kuladevi),
            "sampradaya" to jsonStr(profile.sampradaya.name),
            "veda" to jsonStr(profile.veda.name),
            "upaveda" to jsonStr(profile.upaveda.name),
            "varnaCategory" to jsonStr(profile.varnaCategory.name),
            "varnaVamsa" to jsonStr(profile.varnaVamsa),
            "vanshaType" to jsonStr(profile.vanshaType),
            "khapBranch" to jsonStr(profile.khapBranch),
            "vedaShakha" to jsonStr(profile.vedaShakha),
            "moolAdiPurush" to jsonStr(profile.moolAdiPurush),
            "pratapiVanshaj" to jsonStr(profile.pratapiVanshaj),
            "vanshaHistoryNote" to jsonStr(profile.vanshaHistoryNote),
            "samajName" to jsonStr(profile.samajName),
            "surname" to jsonStr(profile.surname),
            "sthanaDevata" to jsonStr(profile.sthanaDevata),
            "gramDevata" to jsonStr(profile.gramDevata),
            "customPravara" to jsonStr(profile.customPravara),
            "hasYajnopavita" to profile.hasYajnopavita.toString(),
            "vedaUpaveda" to jsonStr(profile.vedaUpaveda.name),
            "businessCategory" to jsonStr(profile.businessCategory.name),
            "isTravelMode" to profile.isTravelMode.toString(),
            "appLanguage" to jsonStr(profile.appLanguage.name),
            "genderMode" to jsonStr(profile.effectiveRelationshipMode.mappedGenderMode.name),
            "relationshipMode" to jsonStr(profile.effectiveRelationshipMode.name),
            "spouseName" to jsonStr(profile.spouseName)
        )
        fields.forEach { (k, v) ->
            appendLine("    \"$k\": $v,")
        }
        append("    \"ancestors\": [")
        val ancList = profile.ancestors.take(7)
        if (ancList.isNotEmpty()) {
            appendLine()
            ancList.forEachIndexed { idx, anc ->
                val comma = if (idx < ancList.lastIndex) "," else ""
                appendLine(
                    "      {\"generationLabel\": ${jsonStr(anc.generationLabel)}, " +
                        "\"relation\": ${jsonStr(anc.relation)}, " +
                        "\"name\": ${jsonStr(anc.name)}}$comma"
                )
            }
            append("    ")
        }
        appendLine("]")
        appendLine("  },")

        val sortedDates = completedPujaDates.sorted()
        append("  \"completedPujaDates\": [")
        append(sortedDates.joinToString(", ") { jsonStr(it) })
        appendLine("],")

        append("  \"hindiTithiReminders\": [")
        if (hindiTithiReminders.isNotEmpty()) {
            appendLine()
            hindiTithiReminders.forEachIndexed { idx, rem ->
                val comma = if (idx < hindiTithiReminders.lastIndex) "," else ""
                appendLine(
                    "    {\"id\": ${jsonStr(rem.id)}, " +
                        "\"name\": ${jsonStr(rem.name)}, " +
                        "\"type\": ${jsonStr(rem.type.name)}, " +
                        "\"lunarMonth\": ${jsonStr(rem.lunarMonth)}, " +
                        "\"paksha\": ${jsonStr(rem.paksha)}, " +
                        "\"tithi\": ${jsonStr(rem.tithi)}, " +
                        "\"note\": ${jsonStr(rem.note)}}$comma"
                )
            }
            append("  ")
        }
        appendLine("]")
        append("}")
    }

    @Suppress("UNCHECKED_CAST")
    fun importFromJson(rawJson: String): Result<ProfileBackupPayload> = runCatching {
        val root = MiniJsonParser(rawJson).parse() as? Map<String, Any?>
            ?: throw IllegalArgumentException("अमान्य बैकअप फ़ाइल: JSON ऑब्जेक्ट अपेक्षित है।")
        val p = root["profile"] as? Map<String, Any?>
            ?: throw IllegalArgumentException("अमान्य बैकअप फ़ाइल: 'profile' अनुभाग नहीं मिला।")
        val defaults = UserProfile()

        fun str(map: Map<String, Any?>, key: String, fallback: String): String =
            (map[key] as? String) ?: fallback

        fun bool(map: Map<String, Any?>, key: String, fallback: Boolean): Boolean =
            (map[key] as? Boolean) ?: fallback

        val ancestorsList = mutableListOf<AncestorProfile>()
        val rawAncestors = p["ancestors"] as? List<Any?>
        rawAncestors?.take(7)?.forEachIndexed { i, item ->
            val obj = item as? Map<String, Any?> ?: return@forEachIndexed
            val name = str(obj, "name", "").trim()
            if (name.isNotBlank()) {
                ancestorsList.add(
                    AncestorProfile(
                        generationLabel = str(obj, "generationLabel", "पूर्वज ${i + 1}"),
                        relation = str(obj, "relation", ""),
                        name = name
                    )
                )
            }
        }

        val parsedGender = safeEnum(str(p, "genderMode", ""), defaults.genderMode)
        val fallbackRel = if (parsedGender == com.example.model.ProfileGenderMode.GRIHALAKSHMI_FEMALE) {
            com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI
        } else {
            com.example.model.FamilyRelationshipMode.SELF_YAJAMAN
        }
        val parsedRel = safeEnum(str(p, "relationshipMode", ""), fallbackRel)

        val profile = UserProfile(
            fullName = str(p, "fullName", defaults.fullName),
            parentsNames = str(p, "parentsNames", defaults.parentsNames),
            gotraOption = safeEnum(str(p, "gotraOption", ""), defaults.gotraOption),
            gotra = str(p, "gotra", defaults.gotra),
            birthDate = str(p, "birthDate", defaults.birthDate),
            birthTime = str(p, "birthTime", defaults.birthTime),
            state = str(p, "state", defaults.state),
            city = str(p, "city", defaults.city),
            smartaPeetha = safeEnum(str(p, "smartaPeetha", ""), defaults.smartaPeetha),
            guruName = str(p, "guruName", defaults.guruName),
            ishtaDev = str(p, "ishtaDev", defaults.ishtaDev),
            kuladevata = str(p, "kuladevata", defaults.kuladevata),
            kuladevi = str(p, "kuladevi", defaults.kuladevi),
            sampradaya = safeEnum(str(p, "sampradaya", ""), defaults.sampradaya),
            veda = safeEnum(str(p, "veda", ""), defaults.veda),
            upaveda = safeEnum(str(p, "upaveda", ""), defaults.upaveda),
            varnaCategory = safeEnum(str(p, "varnaCategory", ""), defaults.varnaCategory),
            varnaVamsa = str(p, "varnaVamsa", defaults.varnaVamsa),
            vanshaType = str(p, "vanshaType", defaults.vanshaType),
            khapBranch = str(p, "khapBranch", defaults.khapBranch),
            vedaShakha = str(p, "vedaShakha", defaults.vedaShakha),
            moolAdiPurush = str(p, "moolAdiPurush", defaults.moolAdiPurush),
            pratapiVanshaj = str(p, "pratapiVanshaj", defaults.pratapiVanshaj),
            vanshaHistoryNote = str(p, "vanshaHistoryNote", defaults.vanshaHistoryNote),
            samajName = str(p, "samajName", defaults.samajName),
            surname = str(p, "surname", defaults.surname),
            sthanaDevata = str(p, "sthanaDevata", defaults.sthanaDevata),
            gramDevata = str(p, "gramDevata", defaults.gramDevata),
            customPravara = str(p, "customPravara", defaults.customPravara),
            hasYajnopavita = bool(p, "hasYajnopavita", defaults.hasYajnopavita),
            vedaUpaveda = safeEnum(str(p, "vedaUpaveda", ""), defaults.vedaUpaveda),
            businessCategory = safeEnum(str(p, "businessCategory", ""), defaults.businessCategory),
            isTravelMode = bool(p, "isTravelMode", defaults.isTravelMode),
            appLanguage = safeEnum(str(p, "appLanguage", ""), defaults.appLanguage),
            genderMode = parsedRel.mappedGenderMode,
            relationshipMode = parsedRel,
            spouseName = str(p, "spouseName", defaults.spouseName),
            ancestors = ancestorsList
        )

        val datesSet = mutableSetOf<String>()
        (root["completedPujaDates"] as? List<Any?>)?.forEach { item ->
            val value = (item as? String)?.trim().orEmpty()
            if (value.isNotBlank()) datesSet.add(value)
        }

        val remindersList = mutableListOf<HindiTithiReminder>()
        (root["hindiTithiReminders"] as? List<Any?>)?.forEach { item ->
            val obj = item as? Map<String, Any?> ?: return@forEach
            val id = str(obj, "id", "").trim()
            val name = str(obj, "name", "").trim()
            val month = str(obj, "lunarMonth", "").trim()
            val tithi = str(obj, "tithi", "").trim()
            if (id.isNotBlank() && name.isNotBlank() && month.isNotBlank() && tithi.isNotBlank()) {
                remindersList.add(
                    HindiTithiReminder(
                        id = id,
                        name = name,
                        type = safeEnum(str(obj, "type", ""), HindiReminderType.BIRTHDAY),
                        lunarMonth = month,
                        paksha = str(obj, "paksha", "शुक्ल पक्ष"),
                        tithi = tithi,
                        note = str(obj, "note", "")
                    )
                )
            }
        }

        ProfileBackupPayload(
            profile = profile,
            completedPujaDates = datesSet,
            hindiTithiReminders = remindersList
        )
    }

    private fun jsonStr(value: String): String = buildString {
        append('"')
        value.forEach { ch ->
            when (ch) {
                '"' -> append("\\\"")
                '\\' -> append("\\\\")
                '\b' -> append("\\b")
                '\u000C' -> append("\\f")
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                else -> {
                    if (ch.code < 0x20) {
                        append("\\u%04x".format(ch.code))
                    } else {
                        append(ch)
                    }
                }
            }
        }
        append('"')
    }

    private inline fun <reified T : Enum<T>> safeEnum(name: String?, default: T): T {
        if (name.isNullOrBlank()) return default
        return runCatching { enumValueOf<T>(name) }.getOrDefault(default)
    }

    private class MiniJsonParser(private val src: String) {
        private var pos = 0

        fun parse(): Any? {
            skipWhitespace()
            val value = parseValue()
            skipWhitespace()
            if (pos != src.length) {
                throw IllegalArgumentException("Unexpected trailing JSON data at index $pos")
            }
            return value
        }

        private fun parseValue(): Any? {
            skipWhitespace()
            if (pos >= src.length) throw IllegalArgumentException("Unexpected end of JSON")
            return when (src[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't' -> parseLiteral("true", true)
                'f' -> parseLiteral("false", false)
                'n' -> parseLiteral("null", null)
                '-', in '0'..'9' -> parseNumber()
                else -> throw IllegalArgumentException("Unexpected character '${src[pos]}' at $pos")
            }
        }

        private fun parseObject(): Map<String, Any?> {
            expect('{')
            val map = linkedMapOf<String, Any?>()
            skipWhitespace()
            if (peek() == '}') {
                pos++
                return map
            }
            while (true) {
                skipWhitespace()
                val key = parseString()
                skipWhitespace()
                expect(':')
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    '}' -> {
                        pos++
                        return map
                    }
                    else -> throw IllegalArgumentException("Expected ',' or '}' in object at $pos")
                }
            }
        }

        private fun parseArray(): List<Any?> {
            expect('[')
            val list = mutableListOf<Any?>()
            skipWhitespace()
            if (peek() == ']') {
                pos++
                return list
            }
            while (true) {
                list.add(parseValue())
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    ']' -> {
                        pos++
                        return list
                    }
                    else -> throw IllegalArgumentException("Expected ',' or ']' in array at $pos")
                }
            }
        }

        private fun parseString(): String {
            expect('"')
            val sb = StringBuilder()
            while (pos < src.length) {
                val ch = src[pos++]
                if (ch == '"') return sb.toString()
                if (ch == '\\') {
                    if (pos >= src.length) throw IllegalArgumentException("Incomplete escape sequence")
                    when (val esc = src[pos++]) {
                        '"', '\\', '/' -> sb.append(esc)
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'u' -> {
                            if (pos + 4 > src.length) throw IllegalArgumentException("Incomplete unicode escape")
                            val hex = src.substring(pos, pos + 4)
                            sb.append(hex.toInt(16).toChar())
                            pos += 4
                        }
                        else -> throw IllegalArgumentException("Invalid escape '\\$esc'")
                    }
                } else {
                    sb.append(ch)
                }
            }
            throw IllegalArgumentException("Unterminated string in JSON")
        }

        private fun parseLiteral(literal: String, result: Any?): Any? {
            if (!src.startsWith(literal, pos)) {
                throw IllegalArgumentException("Expected '$literal' at $pos")
            }
            pos += literal.length
            return result
        }

        private fun parseNumber(): Double {
            val start = pos
            if (peek() == '-') pos++
            while (pos < src.length && src[pos] in '0'..'9') pos++
            if (pos < src.length && src[pos] == '.') {
                pos++
                while (pos < src.length && src[pos] in '0'..'9') pos++
            }
            if (pos < src.length && (src[pos] == 'e' || src[pos] == 'E')) {
                pos++
                if (pos < src.length && (src[pos] == '+' || src[pos] == '-')) pos++
                while (pos < src.length && src[pos] in '0'..'9') pos++
            }
            return src.substring(start, pos).toDouble()
        }

        private fun skipWhitespace() {
            while (pos < src.length && src[pos].isWhitespace()) pos++
        }

        private fun peek(): Char = if (pos < src.length) src[pos] else '\u0000'

        private fun expect(ch: Char) {
            if (pos >= src.length || src[pos] != ch) {
                throw IllegalArgumentException("Expected '$ch' at $pos")
            }
            pos++
        }
    }
}
