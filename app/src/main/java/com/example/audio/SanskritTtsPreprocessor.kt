package com.example.audio

/**
 * Background phonetic & prosody preprocessor for Sanskrit shlokas and mantras.
 *
 * IMPORTANT: Original Devanagari shlokas displayed in the UI are never modified.
 * This processor only transforms the text sent to Android Text-to-Speech (TTS)
 * so mantras are chanted with authentic visarga sounds, calm pada pauses,
 * smooth samasa breaking, and natural rhythm instead of robotic spelling.
 */
object SanskritTtsPreprocessor {

    data class ChantingSegment(
        val text: String,
        val pauseAfterMs: Long
    )

    const val CHANT_SPEECH_RATE = 0.80f
    const val CHANT_PITCH = 0.94f
    const val PAUSE_HALF_VERSE_MS = 280L  // Single danda (।) / line break
    const val PAUSE_FULL_VERSE_MS = 580L  // Double danda (॥) / end of shloka

    // High-frequency long devotional compound words (समास) broken gently at natural word stems
    private val samasaSplits: List<Pair<String, String>> = listOf(
        "सर्वमङ्गलमाङ्गल्ये" to "सर्व मङ्गल माङ्गल्ये",
        "सर्वमंगलमांगल्ये" to "सर्व मंगल मांगल्ये",
        "सर्वार्थसाधिके" to "सर्वार्थ साधिके",
        "निर्विघ्नं कुरु मे देव" to "निर्विघ्नं कुरु मे देव",
        "वक्रतुण्डमहाकाय" to "वक्रतुण्ड महाकाय",
        "वक्रतुंडमहाकाय" to "वक्रतुंड महाकाय",
        "सूर्यकोटीसमप्रभ" to "सूर्य कोटी समप्रभ",
        "सूर्यकोटिसमप्रभ" to "सूर्य कोटि समप्रभ",
        "सर्वकार्येषु" to "सर्व कार्येषु",
        "सर्वविघ्नविनाशनाय" to "सर्व विघ्न विनाशनाय",
        "सच्चिदानन्दरूपाय" to "सच्चिदानन्द रूपाय",
        "विश्वोत्पत्यादिहेतवे" to "विश्वोत्पत्यादि हेतवे",
        "तापत्रयविनाशाय" to "तापत्रय विनाशाय",
        "गुरुर्ब्रह्मा" to "गुरुर् ब्रह्मा",
        "गुरुर्विष्णुः" to "गुरुर् विष्णुः",
        "गुरुर्देवो" to "गुरुर् देवो",
        "गुरुर्साक्षात्" to "गुरुर् साक्षात्",
        "गुरुः साक्षात्" to "गुरुः साक्षात्",
        "ब्रह्मात्मैक्यस्वरूपिणे" to "ब्रह्मात्मैक्य स्वरूपिणे",
        "शङ्कराचार्यवर्यं" to "शङ्कराचार्य वर्यं",
        "तत्सवितुर्वरेण्यं" to "तत् सवितुर् वरेण्यं",
        "तत्सवितुर्वरेण्यम्" to "तत् सवितुर् वरेण्यम्",
        "पाताललोकनिवासिनः" to "पाताल लोक निवासिनः",
        "त्रिभुवननाथाय" to "त्रिभुवन नाथाय",
        "जगद्गुरवे" to "जगद् गुरवे",
        "अखण्डमण्डलाकारं" to "अखण्ड मण्डलाकारं",
        "अखंडमंडलाकारं" to "अखंड मंडलाकारं",
        "व्याप्तं येन चराचरं" to "व्याप्तं येन चराचरं",
        "तत्पदं दर्शितं येन" to "तत्पदं दर्शितं येन",
        "दक्षाध्वरविनाशिने" to "दक्षाध्वर विनाशिने",
        "भवानीशङ्करौ" to "भवानी शङ्करौ",
        "त्वमेव माता च पिता त्वमेव" to "त्वमेव माता, च पिता त्वमेव",
        "कल्याणकारिणे" to "कल्याण कारिणे",
        "सूर्यवंशतिलकाय" to "सूर्यवंश तिलकाय",
        "चक्रवर्तिसम्राजे" to "चक्रवर्ति सम्राजे",
        "पीताम्बरासिद्धपीठ" to "पीताम्बरा सिद्धपीठ",
        "एकलिङ्गनाथाय" to "एकलिङ्ग नाथाय",
        "अपवित्रः पवित्रो वा" to "अपवित्रः, पवित्रो वा",
        "सर्वावस्थां गतोऽपि वा" to "सर्वावस्थां, गतोऽपि वा",
        "पुण्डरीकाक्षं" to "पुण्डरी काक्षं",
        "यज्ञोपवीतं" to "यज्ञोप वीतं",
        "परमात्मने" to "परम् आत्मने",
        "महाकालीमहालक्ष्मीमहासरस्वती" to "महाकाली महालक्ष्मी महासरस्वती",
        "भयनाशिनी" to "भय नाशिनी",
        "रक्षाकरिणी" to "रक्षा करिणी",
        "सिद्धिबुद्धिप्रदायिन्यै" to "सिद्धि बुद्धि प्रदायिन्यै",
        "करचरणकृतं" to "कर चरण कृतं",
        "वाक्कायजं" to "वाक् कायजं",
        "कर्मजं" to "कर्म जं",
        "श्रवणनयनजं" to "श्रवण नयनजं",
        "मङ्गलाचरणम्" to "मङ्गला चरणम्",
        "गुह्यातिगुह्यगोप्ता" to "गुह्याति गुह्य गोप्ता",
        "श्रीमद्भगवतो" to "श्रीमद् भगवतो",
        "विष्णोराज्ञया" to "विष्णोर् आज्ञया",
        "श्रीश्वेतवाराहकल्पे" to "श्री श्वेत वाराह कल्पे",
        "वैवस्वतमन्वन्तरे" to "वैवस्वत मन्वन्तरे",
        "अष्टाविंशतितमे" to "अष्टाविंशति तमे",
        "कलिप्रथमचरणे" to "कलि प्रथम चरणे",
        "आर्यावर्तैकदेशान्तर्गते" to "आर्यावर्त एकदेश अन्तर्गते",
        "चन्द्रनिवासे" to "चन्द्र निवासे",
        "गोत्रोत्पन्नः" to "गोत्र उत्पन्नः",
        "धर्मरक्षार्थं" to "धर्म रक्षार्थं",
        "यथोपलब्ध" to "यथा उपलब्ध",
        "तुलसीदेव्यै" to "तुलसी देव्यै",
        "विष्णुभक्तिप्रदे" to "विष्णु भक्ति प्रदे",
        "धनसंपदः" to "धन संपदः",
        "शत्रुबुद्धिविनाशाय" to "शत्रु बुद्धि विनाशाय",
        "दीपज्योतिर्नमोऽस्तु" to "दीप ज्योतिर् नमोस्तु",
        "स्वधायिभ्यः" to "स्वधायि भ्यः",
        "अक्षन्नमीमदन्त" to "अक्षन् अमीमदन्त",
        "ह्यवप्रिया" to "ह्यव प्रिया",
        "वनस्पतिरसोद्भूतो" to "वनस्पति रस उद्भूतो",
        "प्रतिगृह्यताम्" to "प्रति गृह्यताम्",
        "गरुडध्वजः" to "गरुड ध्वजः",
        "पद्मनाभस्तु" to "पद्मनाभः तु",
        "सर्वविघ्नप्रणाशन" to "सर्व विघ्न प्रणाशन",
        "जन्मान्तरकृतानि" to "जन्मान्तर कृतानि",
        "प्रदक्षिणपदे" to "प्रदक्षिण पदे",
        "मनसेन्द्रियैर्वा" to "मनसा इन्द्रियैर् वा",
        "बुद्ध्यात्मना" to "बुद्ध्या आत्मना",
        "नारायणायेति" to "नारायणाय इति",
        "सर्वभूतेभ्यः" to "सर्व भूतेभ्यः",
        "कश्चिद्दुःखभाग्भवेत्" to "कश्चित् दुःख भाक् भवेत्",
        "आयुर्आरोग्यमैश्वर्यं" to "आयुर् आरोग्यम् ऐश्वर्यं",
        "यज्ञपूजाफलप्रद" to "यज्ञ पूजा फल प्रद",
        "गृहाणास्मत्कृतं" to "गृहाण अस्मत् कृतं",
        "त्वत्प्रसादान्महेश्वर" to "त्वत् प्रसादात् महेश्वर",
        "श्रीसद्गुरुचरणकमलेभ्यः" to "श्री सद्गुरु चरण कमलेभ्यः",
        "श्रीइष्टदेवता-कुलदेवता-पितृदेवताभ्यः" to "श्री इष्ट देवता, कुल देवता, पितृ देवताभ्यः",
        "श्रीब्रह्मार्पणमस्तु" to "श्री ब्रह्म अर्पणम् अस्तु",
        "उत्तरापोशनं" to "उत्तरा पोशनं",
        "हस्तप्रक्षालनं" to "हस्त प्रक्षालनं",
        "मुखप्रक्षालनं" to "मुख प्रक्षालनं",
        "चरणकमलेभ्यो" to "चरण कमलेभ्यो",
        "कदलीगर्भसम्भूतं" to "कदली गर्भ सम्भूतं",
        "आरार्तिकमहं" to "आरार्तिकम् अहं",
        "चन्द्रादित्यौ" to "चन्द्र आदित्यौ",
        "धरणिर्विद्युदग्निस्तथैव" to "धरणिर् विद्युत् अग्निः तथा एव",
        "सर्वज्योतींषि" to "सर्व ज्योतींषि",
        "भुजगेन्द्रहारम्" to "भुजग इन्द्र हारम्",
        "हृदयारविन्दे" to "हृदय अरविन्दे",
        "मयोभुवस्ता" to "मयो भुवः ता",
        "भाजयतेह" to "भाजयत इह",
        "उशतीरिव" to "उशतीः इव",
        "शीतलीकरणार्थं" to "शीतली करणार्थं",
        "यज्ञमयजन्त" to "यज्ञम् अयजन्त",
        "मन्त्रपुष्पाञ्जलिं" to "मन्त्र पुष्पाञ्जलिं",
        "बन्धुश्च" to "बन्धुः च",
        "ज्योतिर्गमय" to "ज्योतिर् गमय",
        "मृत्योर्मा" to "मृत्योर् मा",
        "परिपालयन्तां" to "परिपाल यन्तां",
        "गोब्राह्मणेभ्यः" to "गो ब्राह्मणेभ्यः",
        "शुभमस्तु" to "शुभम् अस्तु",
        "सस्यशालिनी" to "सस्य शालिनी",
        "क्षोभरहितो" to "क्षोभ रहितो",
        "देशोऽयं" to "देशो अयं"
    )

    private val commonCompoundBoundaries = listOf(
        "मङ्गल", "मंगल", "स्वरूप", "विनाश", "प्रदायि", "प्रदान", "निवारण",
        "नारायण", "परमेश्व", "महादेव", "महामाय", "महाकाल", "सद्गुरु", "भगव",
        "साधिके", "कारिण", "वासिनी", "धारिणी", "रक्षणी", "नाशिनी", "समप्रभ",
        "आनन्द", "महेश्व", "चक्रधर", "कल्याण", "अधिपति", "देवता"
    )

    /**
     * Converts Sanskrit visarga (ः) according to the preceding vowel / matra:
     * - इ / ई / ि / ी -> हि (e.g., हरिः -> हरिहि)
     * - उ / ऊ / ु / ू -> हु (e.g., गुरुः -> गुरुहु)
     * - ए / ऐ / े / ै -> हे (e.g., सर्वेः -> सर्वेहे)
     * - ओ / औ / ो / ौ -> हो
     * - अ (inherent) / आ / ा / ऋ / ृ -> ह (e.g., रामः -> रामह, नमः -> नमह)
     */
    fun convertVisarga(text: String): String {
        val sb = StringBuilder(text.length + 16)
        var i = 0
        while (i < text.length) {
            val ch = text[i]
            if (ch == 'ः') {
                val prev = if (i > 0) text[i - 1] else ' '
                val visargaSound = when (prev) {
                    'ि', 'ी', 'इ', 'ई' -> "हि"
                    'ु', 'ू', 'उ', 'ऊ' -> "हु"
                    'े', 'ै', 'ए', 'ऐ' -> "हे"
                    'ो', 'ौ', 'ओ', 'औ' -> "हो"
                    else -> "ह"
                }
                sb.append(visargaSound)
            } else {
                sb.append(ch)
            }
            i++
        }
        return sb.toString()
    }

    /**
     * Gently breaks very long Sanskrit compound words (समास) with light spaces so Android TTS
     * pronounces them smoothly instead of stalling or spelling individual letters.
     */
    fun splitLongSamasa(text: String): String {
        var working = text
        for ((compound, spaced) in samasaSplits) {
            if (working.contains(compound)) {
                working = working.replace(compound, spaced)
            }
        }

        val tokens = working.split(Regex("\\s+"))
        return tokens.joinToString(" ") { token ->
            val devanagariLen = token.count { it in '\u0900'..'\u097F' }
            if (devanagariLen < 13) {
                token
            } else {
                splitSingleLongToken(token)
            }
        }
    }

    private fun splitSingleLongToken(token: String): String {
        // First try splitting neatly before a known Sanskrit stem boundary inside the word
        for (stem in commonCompoundBoundaries) {
            val idx = token.indexOf(stem, startIndex = 3)
            if (idx in 3..(token.length - 4)) {
                val left = token.substring(0, idx)
                val right = token.substring(idx)
                return "$left $right"
            }
        }
        // Fallback: split once near the middle right after a complete vowel/akshara (never after halant)
        val mid = token.length / 2
        var splitAt = -1
        for (offset in 0..4) {
            for (cand in listOf(mid + offset, mid - offset)) {
                if (cand in 4..(token.length - 4)) {
                    val prev = token[cand - 1]
                    val curr = token[cand]
                    val isCurrBaseConsonant = curr in '\u0915'..'\u0939' || curr in '\u0958'..'\u095F'
                    val isPrevNotHalant = prev != '्'
                    if (isPrevNotHalant && isCurrBaseConsonant) {
                        splitAt = cand
                        break
                    }
                }
            }
            if (splitAt != -1) break
        }
        return if (splitAt != -1) {
            "${token.substring(0, splitAt)} ${token.substring(splitAt)}"
        } else {
            token
        }
    }

    /**
     * Normalizes Vedic/Sanskrit symbols so TTS chants smoothly without awkward artifact words.
     */
    fun normalizeSacredSymbols(rawText: String): String {
        return rawText
            // Remove zero-width joiners, Vedic pitch accents, and decorative brackets/bullets
            .replace(Regex("[\\u200C\\u200D\\u0951\\u0952\\u0970\\u0971]"), "")
            .replace("ॐ", "ओम ")
            .replace("ੴ", "इक ओंकार ")
            // Avagraha (ऽ) merges naturally into preceding 'o'/'e' vowel sound (e.g., नमोऽस्तु -> नमोस्तु)
            .replace("ऽ", "")
            // Clean stray markdown/structural symbols never meant to be spoken aloud
            .replace(Regex("[\\[\\](){}<>*•·—–|_]+"), " ")
            // Normalize double/single danda spacing
            .replace("॥", "॥ ")
            .replace("।", "। ")
            .replace("\n", "। ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    /**
     * Transforms original Sanskrit/Hindi display text into rhythmic chanting segments
     * with authentic visarga echo, spaced samasa words, and pada/shloka silence pauses.
     */
    fun buildChantingSegments(rawText: String): List<ChantingSegment> {
        val normalized = normalizeSacredSymbols(rawText)
        if (normalized.isEmpty()) return emptyList()

        val segments = mutableListOf<ChantingSegment>()
        // Split while preserving whether each boundary was ॥ (long pause) or । (short pause)
        val markerRegex = Regex("[।॥]")
        var start = 0
        for (match in markerRegex.findAll(normalized)) {
            val rawChunk = normalized.substring(start, match.range.first).trim()
            val isFullVerse = match.value == "॥"
            val processed = processChunkForTts(rawChunk, isFullVerse)
            if (processed.isNotEmpty()) {
                segments.add(
                    ChantingSegment(
                        text = processed,
                        pauseAfterMs = if (isFullVerse) PAUSE_FULL_VERSE_MS else PAUSE_HALF_VERSE_MS
                    )
                )
            }
            start = match.range.last + 1
        }
        if (start < normalized.length) {
            val tail = normalized.substring(start).trim()
            val processed = processChunkForTts(tail, isFullVerse = true)
            if (processed.isNotEmpty()) {
                segments.add(ChantingSegment(text = processed, pauseAfterMs = 0L))
            }
        }
        return segments
    }

    private fun processChunkForTts(rawChunk: String, isFullVerse: Boolean): String {
        val cleaned = rawChunk.trim(' ', ',', ';', ':', '.', '-')
        if (cleaned.isEmpty()) return ""
        val spaced = splitLongSamasa(cleaned)
        val visargaFixed = convertVisarga(spaced)
        // Add subtle punctuation rhythm cue for the TTS prosody engine
        val suffix = if (isFullVerse) "..." else ","
        return "$visargaFixed$suffix".replace(Regex("\\s+"), " ").trim()
    }

    /**
     * Convenience helper returning just the processed chanting strings (used by tests & callers).
     */
    fun prepareForDisplayComparison(rawText: String): String {
        return buildChantingSegments(rawText).joinToString(" ") { it.text }
    }
}
