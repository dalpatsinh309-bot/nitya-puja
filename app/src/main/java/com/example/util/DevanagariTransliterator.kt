package com.example.util

/**
 * Target script for offline Devanagari transliteration so devotees across India
 * can read and pronounce authentic Sanskrit shlokas in their own mother script.
 */
enum class TransliterationScript(val labelHindi: String) {
    DEVANAGARI("देवनागरी (मूल संस्कृत)"),
    BENGALI("বাংলা (Bengali)"),
    ASSAMESE("অসমীয়া (Assamese)"),
    GURMUKHI("ਪੰਜਾਬੀ (Gurmukhi)"),
    GUJARATI("ગુજરાતી (Gujarati)"),
    ODIA("ଓଡ଼ିଆ (Odia)"),
    TAMIL("தமிழ் (Tamil)"),
    TELUGU("తెలుగు (Telugu)"),
    KANNADA("ಕನ್ನಡ (Kannada)"),
    MALAYALAM("മലയാളം (Malayalam)"),
    LATIN("English (Phonetic)")
}

/**
 * 100% offline deterministic Unicode transliterator converting Devanagari Sanskrit text
 * into regional Indic scripts (Bengali, Assamese, Gurmukhi, Gujarati, Odia, Tamil,
 * Telugu, Kannada, Malayalam) and phonetic English/Latin.
 *
 * Original Devanagari shloka text is NEVER modified; transliteration is strictly additive.
 */
object DevanagariTransliterator {

    fun transliterate(text: String, script: TransliterationScript): String {
        if (text.isEmpty() || script == TransliterationScript.DEVANAGARI) return text
        return when (script) {
            TransliterationScript.DEVANAGARI -> text
            TransliterationScript.LATIN -> toPhoneticLatin(text)
            TransliterationScript.TAMIL -> toTamil(text)
            TransliterationScript.ASSAMESE -> applyIndicOffset(text, 0x0080, isAssamese = true)
            TransliterationScript.BENGALI -> applyIndicOffset(text, 0x0080, isBengali = true)
            TransliterationScript.GURMUKHI -> toGurmukhi(text)
            TransliterationScript.GUJARATI -> applyIndicOffset(text, 0x0180)
            TransliterationScript.ODIA -> applyIndicOffset(text, 0x0200)
            TransliterationScript.TELUGU -> applyIndicOffset(text, 0x0300)
            TransliterationScript.KANNADA -> applyIndicOffset(text, 0x0380)
            TransliterationScript.MALAYALAM -> applyIndicOffset(text, 0x0400)
        }
    }

    private fun applyIndicOffset(
        text: String,
        offset: Int,
        isBengali: Boolean = false,
        isAssamese: Boolean = false
    ): String {
        val sb = StringBuilder(text.length)
        for (ch in text) {
            val code = ch.code
            when {
                // Sacred Om symbol
                ch == 'ॐ' -> sb.append(
                    when {
                        isBengali || isAssamese -> "ওঁ"
                        offset == 0x0180 -> "ૐ"
                        offset == 0x0200 -> "ଓଁ"
                        offset == 0x0300 -> "ఓం"
                        offset == 0x0380 -> "ಓಂ"
                        offset == 0x0400 -> "ഓം"
                        else -> "ॐ"
                    }
                )
                // Devanagari digits -> regional digits
                ch in '०'..'९' -> sb.append((code + offset).toChar())
                // Assamese specific र/व adjustments
                isAssamese && ch == 'र' -> sb.append('ৰ')
                isAssamese && ch == 'व' -> sb.append('ৱ')
                // Bengali व maps to ব
                isBengali && ch == 'व' -> sb.append('ব')
                // Bengali/Assamese ऋ/लृ/श/ष/स/ह etc. share Unicode block offset nicely
                ch in 'ँ'..'ः' ||
                    ch in 'अ'..'औ' ||
                    ch in 'क'..'ह' ||
                    ch in 'ा'..'ौ' ||
                    ch == '्' ||
                    ch == 'ऽ' -> {
                    val mapped = mapSpecialIndicOffset(ch, offset, isBengali || isAssamese)
                    sb.append(mapped)
                }
                // Preserve punctuation, dandas, spaces, newlines
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun mapSpecialIndicOffset(ch: Char, offset: Int, isEastIndic: Boolean): Char {
        // Normalize Devanagari short/candra vowels not present in all Indic blocks
        val normalized = when (ch) {
            'ऑ' -> 'ओ'
            'ऍ' -> 'ए'
            'ॉ' -> 'ो'
            'ॅ' -> 'े'
            'ऎ' -> 'ए'
            'ऒ' -> 'ओ'
            'ऩ' -> 'न'
            'ऱ' -> 'र'
            'ऴ' -> 'ळ'
            'ळ' -> if (isEastIndic) 'ल' else 'ळ'
            'क़' -> 'क'
            'ख़' -> 'ख'
            'ग़' -> 'ग'
            'ज़' -> 'ज'
            'ड़' -> 'ड'
            'ढ़' -> 'ढ'
            'फ़' -> 'फ'
            'य़' -> 'य'
            else -> ch
        }
        // Check Bengali/Assamese avagraha & gaps
        if (isEastIndic) {
            return when (normalized) {
                'ऍ', 'ऎ' -> 'এ'
                'ऑ', 'ऒ' -> 'ও'
                'ळ' -> 'ল'
                '्' -> '\u09CD'
                'ऽ' -> '\u09BD'
                'ॆ' -> 'ে'
                'ॊ' -> 'ো'
                else -> {
                    val target = normalized.code + offset
                    if (isValidBengaliCode(target)) target.toChar() else normalized
                }
            }
        }
        if (offset == 0x0180) { // Gujarati
            return when (normalized) {
                'ऎ' -> 'એ'
                'ऒ' -> 'ઓ'
                'ॆ' -> 'ે'
                'ॊ' -> 'ો'
                'ऽ' -> '\u0ABD'
                else -> (normalized.code + offset).toChar()
            }
        }
        if (offset == 0x0200) { // Odia
            return when (normalized) {
                'ऎ' -> 'ଏ'
                'ऒ' -> 'ଓ'
                'ॆ' -> 'େ'
                'ॊ' -> 'ୋ'
                'ऽ' -> '\u0B3D'
                else -> (normalized.code + offset).toChar()
            }
        }
        if (offset == 0x0300) { // Telugu
            return when (normalized) {
                'ऽ' -> '\u0C3D'
                else -> (normalized.code + offset).toChar()
            }
        }
        if (offset == 0x0380) { // Kannada
            return when (normalized) {
                'ऽ' -> '\u0CBD'
                else -> (normalized.code + offset).toChar()
            }
        }
        if (offset == 0x0400) { // Malayalam
            return when (normalized) {
                'ऽ' -> '\u0D3D'
                else -> (normalized.code + offset).toChar()
            }
        }
        return (normalized.code + offset).toChar()
    }

    private fun isValidBengaliCode(code: Int): Boolean =
        code in 0x0981..0x0983 ||
            code in 0x0985..0x098C ||
            code in 0x098F..0x0990 ||
            code in 0x0993..0x09A8 ||
            code in 0x09AA..0x09B0 ||
            code == 0x09B2 ||
            code in 0x09B6..0x09B9 ||
            code in 0x09BC..0x09C4 ||
            code in 0x09C7..0x09C8 ||
            code in 0x09CB..0x09CE ||
            code in 0x09E6..0x09EF

    private fun toGurmukhi(text: String): String {
        val sb = StringBuilder(text.length)
        for (ch in text) {
            when (ch) {
                'ॐ' -> sb.append("ਓਂ")
                'ँ' -> sb.append('ਂ')
                'ं' -> sb.append('ੰ')
                'ः' -> sb.append(':')
                'अ' -> sb.append('ਅ')
                'आ' -> sb.append('ਆ')
                'इ' -> sb.append('ਇ')
                'ई' -> sb.append('ਈ')
                'उ' -> sb.append('ਉ')
                'ऊ' -> sb.append('ਊ')
                'ऋ' -> sb.append("ਰਿ")
                'ए', 'ऎ', 'ऍ' -> sb.append('ਏ')
                'ऐ' -> sb.append('ਐ')
                'ओ', 'ऒ', 'ऑ' -> sb.append('ਓ')
                'औ' -> sb.append('ਔ')
                'ष' -> sb.append('ਸ਼')
                'ऽ' -> Unit
                'ा' -> sb.append('ਾ')
                'ि' -> sb.append('ਿ')
                'ी' -> sb.append('ੀ')
                'ु' -> sb.append('ੁ')
                'ू' -> sb.append('ੂ')
                'ृ' -> sb.append("੍ਰਿ")
                'े', 'ॆ', 'ॅ' -> sb.append('ੇ')
                'ै' -> sb.append('ੈ')
                'ो', 'ॊ', 'ॉ' -> sb.append('ੋ')
                'ौ' -> sb.append('ੌ')
                '्' -> sb.append('੍')
                'क' -> sb.append('ਕ')
                'ख' -> sb.append('ਖ')
                'ग' -> sb.append('ਗ')
                'घ' -> sb.append('ਘ')
                'ङ' -> sb.append('ਙ')
                'च' -> sb.append('ਚ')
                'छ' -> sb.append('ਛ')
                'ज' -> sb.append('ਜ')
                'झ' -> sb.append('ਝ')
                'ञ' -> sb.append('ਞ')
                'ट' -> sb.append('ਟ')
                'ठ' -> sb.append('ਠ')
                'ड' -> sb.append('ਡ')
                'ढ' -> sb.append('ਢ')
                'ण' -> sb.append('ਣ')
                'त' -> sb.append('ਤ')
                'थ' -> sb.append('ਥ')
                'द' -> sb.append('ਦ')
                'ध' -> sb.append('ਧ')
                'न' -> sb.append('ਨ')
                'प' -> sb.append('ਪ')
                'फ' -> sb.append('ਫ')
                'ब' -> sb.append('ਬ')
                'भ' -> sb.append('ਭ')
                'म' -> sb.append('ਮ')
                'य' -> sb.append('ਯ')
                'र' -> sb.append('ਰ')
                'ल' -> sb.append('ਲ')
                'ळ' -> sb.append('ਲ਼')
                'व' -> sb.append('ਵ')
                'श' -> sb.append('ਸ਼')
                'स' -> sb.append('ਸ')
                'ह' -> sb.append('ਹ')
                in '०'..'९' -> sb.append((ch.code + 0x0100).toChar())
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun toTamil(text: String): String {
        val sb = StringBuilder(text.length)
        for (ch in text) {
            when (ch) {
                'ॐ' -> sb.append("ஓம்")
                'अ' -> sb.append('அ')
                'आ' -> sb.append('ஆ')
                'इ' -> sb.append('இ')
                'ई' -> sb.append('ஈ')
                'उ' -> sb.append('உ')
                'ऊ' -> sb.append('ஊ')
                'ऋ' -> sb.append("ரு")
                'ए', 'ऍ' -> sb.append('ஏ')
                'ऎ' -> sb.append('எ')
                'ऐ' -> sb.append('ஐ')
                'ओ', 'ऑ' -> sb.append('ஓ')
                'ऒ' -> sb.append('ஒ')
                'औ' -> sb.append('ஔ')
                'क', 'ख', 'ग', 'घ' -> sb.append('க')
                'ङ' -> sb.append('ங')
                'च', 'छ' -> sb.append('ச')
                'ज', 'झ' -> sb.append('ஜ')
                'ञ' -> sb.append('ஞ')
                'ट', 'ठ', 'ड', 'ढ' -> sb.append('ட')
                'ण' -> sb.append('ண')
                'त', 'थ', 'द', 'ध' -> sb.append('த')
                'न' -> sb.append('ந')
                'प', 'फ', 'ब', 'भ' -> sb.append('ப')
                'म' -> sb.append('ம')
                'य' -> sb.append('ய')
                'र' -> sb.append('ர')
                'ल' -> sb.append('ல')
                'ळ' -> sb.append('ள')
                'व' -> sb.append('வ')
                'श' -> sb.append('ஶ')
                'ष' -> sb.append('ஷ')
                'स' -> sb.append('ஸ')
                'ह' -> sb.append('ஹ')
                'ा' -> sb.append('ா')
                'ि' -> sb.append('ி')
                'ी' -> sb.append('ீ')
                'ु' -> sb.append('ு')
                'ू' -> sb.append('ூ')
                'ृ' -> sb.append("்ரு")
                'े', 'ॅ' -> sb.append('ே')
                'ॆ' -> sb.append('ெ')
                'ै' -> sb.append('ை')
                'ो', 'ॉ' -> sb.append('ோ')
                'ॊ' -> sb.append('ொ')
                'ौ' -> sb.append('ௌ')
                '्' -> sb.append('்')
                'ं', 'ँ' -> sb.append("ம்")
                'ः' -> sb.append('ஃ')
                'ऽ' -> Unit
                in '०'..'९' -> sb.append((ch.code + 0x0280).toChar())
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    private fun toPhoneticLatin(text: String): String {
        val sb = StringBuilder(text.length * 2)
        val vowels = mapOf(
            'अ' to "a", 'आ' to "ā", 'इ' to "i", 'ई' to "ī", 'उ' to "u", 'ऊ' to "ū",
            'ऋ' to "ṛ", 'ॠ' to "ṝ", 'ए' to "e", 'ऎ' to "e", 'ऍ' to "ae", 'ऐ' to "ai",
            'ओ' to "o", 'ऒ' to "o", 'ऑ' to "au", 'औ' to "au"
        )
        val matras = mapOf(
            'ा' to "ā", 'ि' to "i", 'ी' to "ī", 'ु' to "u", 'ू' to "ū",
            'ृ' to "ṛ", 'ॄ' to "ṝ", 'े' to "e", 'ॆ' to "e", 'ॅ' to "ae", 'ै' to "ai",
            'ो' to "o", 'ॊ' to "o", 'ॉ' to "au", 'ौ' to "au"
        )
        val consonants = mapOf(
            'क' to "k", 'ख' to "kh", 'ग' to "g", 'घ' to "gh", 'ङ' to "ṅ",
            'च' to "c", 'छ' to "ch", 'ज' to "j", 'झ' to "jh", 'ञ' to "ñ",
            'ट' to "ṭ", 'ठ' to "ṭh", 'ड' to "ḍ", 'ढ' to "ḍh", 'ण' to "ṇ",
            'त' to "t", 'थ' to "th", 'द' to "d", 'ध' to "dh", 'न' to "n",
            'प' to "p", 'फ' to "ph", 'ब' to "b", 'भ' to "bh", 'म' to "m",
            'य' to "y", 'र' to "r", 'ल' to "l", 'ळ' to "ḷ", 'व' to "v",
            'श' to "ś", 'ष' to "ṣ", 'स' to "s", 'ह' to "h",
            'क़' to "q", 'ख़' to "kh", 'ग़' to "gh", 'ज़' to "z", 'ड़' to "ṛ", 'ढ़' to "ṛh", 'फ़' to "f"
        )

        var i = 0
        while (i < text.length) {
            val ch = text[i]
            val next = text.getOrNull(i + 1)
            when {
                ch == 'ॐ' -> sb.append("Om")
                ch == '।' || ch == '॥' -> sb.append(if (ch == '।') " | " else " || ")
                ch == 'ऽ' -> sb.append('\'')
                ch == 'ं' -> sb.append("ṁ")
                ch == 'ँ' -> sb.append("ṃ")
                ch == 'ः' -> sb.append("ḥ")
                ch in '०'..'९' -> sb.append(('0' + (ch - '०')))
                ch in vowels -> sb.append(vowels[ch])
                ch in consonants -> {
                    sb.append(consonants[ch])
                    when {
                        next == '्' -> i++ // suppress inherent 'a'
                        next != null && next in matras -> {
                            sb.append(matras[next])
                            i++
                        }
                        else -> sb.append('a')
                    }
                }
                ch in matras -> sb.append(matras[ch])
                ch == '्' -> Unit
                else -> sb.append(ch)
            }
            i++
        }
        return sb.toString()
            .replace("  ", " ")
            .trim()
    }
}
