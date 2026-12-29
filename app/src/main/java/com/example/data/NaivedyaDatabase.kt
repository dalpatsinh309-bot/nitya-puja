package com.example.data

import com.example.model.UserProfile
import com.example.util.DevanagariTransliterator
import com.example.util.TransliterationScript

enum class BhogCategory(val labelHindi: String) {
    SEASONAL_FRUITS("ऋतुफलम् (मौसमी फल)"),
    TRADITIONAL_BHOG("पारंपरिक भोग एवं भोजन")
}

data class DeityOfferingOption(
    val id: String,
    val labelHindi: String,
    val sanskritDative: String,
    val isFromProfile: Boolean = false
)

data class BhogItemPreset(
    val id: String,
    val category: BhogCategory,
    val labelHindi: String,
    val sanskritTerm: String,
    val englishLabel: String
)

data class GeneratedNaivedyaOffering(
    val deityDisplay: String,
    val bhogDisplay: String,
    val sanskritDevanagari: String,
    val transliteratedText: String,
    val scriptUsed: TransliterationScript,
    val scripturalReference: String,
    val leafReminder: String,
    val speechText: String
)

/**
 * Single source of truth for the Dynamic Naivedya (Bhog) Arpan Module.
 * Keeps the core universal Vedic/Puranic Naivedya shloka fixed while dynamically
 * injecting the selected or custom Deity Name and Seasonal Bhog/Fruit item.
 */
object NaivedyaDatabase {

    const val SCRIPTURAL_REFERENCE: String = "पद्म पुराण एवं नित्य कर्म पूजा प्रकाश (नैवेद्य समर्पण विधि)"

    const val DEFAULT_LEAF_REMINDER: String =
        "अर्पण नियम: श्री विष्णु, राम, कृष्ण एवं हनुमान जी के भोग में तुलसी दल अवश्य रखें; भगवान शिव एवं माँ शक्ति के भोग पर बिल्वपत्र अथवा शुद्ध जल अर्पित करें।"

    val bhogPresets: List<BhogItemPreset> = listOf(
        // Seasonal Fruits (ऋतुफलम्)
        BhogItemPreset("fruit_rituphal", BhogCategory.SEASONAL_FRUITS, "ऋतुफल (मौसमी फल)", "ऋतुफलम्", "Seasonal Fruit"),
        BhogItemPreset("fruit_mango", BhogCategory.SEASONAL_FRUITS, "आम", "आम्रफलम्", "Mango"),
        BhogItemPreset("fruit_banana", BhogCategory.SEASONAL_FRUITS, "केला", "कदलीफलम्", "Banana"),
        BhogItemPreset("fruit_apple", BhogCategory.SEASONAL_FRUITS, "सेब", "सेवफलम्", "Apple"),
        BhogItemPreset("fruit_pomegranate", BhogCategory.SEASONAL_FRUITS, "अनार", "दाडिमफलम्", "Pomegranate"),
        BhogItemPreset("fruit_guava", BhogCategory.SEASONAL_FRUITS, "अमरूद", "अमरूदफलम्", "Guava"),
        BhogItemPreset("fruit_coconut", BhogCategory.SEASONAL_FRUITS, "नारियल", "नारिकेलम्", "Coconut"),
        // Traditional Bhog
        BhogItemPreset("bhog_mishri_makhana", BhogCategory.TRADITIONAL_BHOG, "मिश्री-मखाना", "मिश्री-मखाना-नैवेद्यम्", "Mishri-Makhana"),
        BhogItemPreset("bhog_gud_chana", BhogCategory.TRADITIONAL_BHOG, "गुड़-चना", "गुड़-चना-नैवेद्यम्", "Gud-Chana"),
        BhogItemPreset("bhog_kheer", BhogCategory.TRADITIONAL_BHOG, "खीर", "पायसम्", "Kheer"),
        BhogItemPreset("bhog_panchamrit", BhogCategory.TRADITIONAL_BHOG, "पंचामृत", "पंचामृतम्", "Panchamrit"),
        BhogItemPreset("bhog_ladoo_modak", BhogCategory.TRADITIONAL_BHOG, "मोदक / लड्डू / मिठाई", "मोदकम् / मिष्ठान्नम्", "Modak / Sweets"),
        BhogItemPreset("bhog_milk_water", BhogCategory.TRADITIONAL_BHOG, "शुद्ध दूध / जल", "दुग्धम् / जलम्", "Milk / Water"),
        BhogItemPreset("bhog_sattvic_meal", BhogCategory.TRADITIONAL_BHOG, "घर का सात्विक भोजन", "सात्विक भोजनम्", "Sattvic Meal")
    )

    fun buildDeityOptions(profile: UserProfile): List<DeityOfferingOption> {
        val list = mutableListOf<DeityOfferingOption>()
        val seen = mutableSetOf<String>()

        fun addUnique(opt: DeityOfferingOption) {
            val key = opt.sanskritDative.trim()
            if (key.isNotBlank() && seen.add(key)) {
                list.add(opt)
            }
        }

        // Auto-sync from User Profile first
        if (profile.ishtaDev.isNotBlank()) {
            addUnique(
                DeityOfferingOption(
                    id = "profile_ishta",
                    labelHindi = "इष्टदेव: ${profile.ishtaDev}",
                    sanskritDative = toDativeRespectful(profile.ishtaDev),
                    isFromProfile = true
                )
            )
        }
        if (profile.kuladevata.isNotBlank()) {
            addUnique(
                DeityOfferingOption(
                    id = "profile_kuldev",
                    labelHindi = "कुलदेवता: ${profile.kuladevata}",
                    sanskritDative = toDativeRespectful(profile.kuladevata),
                    isFromProfile = true
                )
            )
        }
        if (profile.kuladevi.isNotBlank()) {
            addUnique(
                DeityOfferingOption(
                    id = "profile_kuldevi",
                    labelHindi = "कुलदेवी: ${profile.kuladevi}",
                    sanskritDative = toDativeRespectful(profile.kuladevi),
                    isFromProfile = true
                )
            )
        }
        if (profile.effectiveGuruName.isNotBlank()) {
            addUnique(
                DeityOfferingOption(
                    id = "profile_guru",
                    labelHindi = "गुरुदेव: ${profile.effectiveGuruName}",
                    sanskritDative = toDativeRespectful(profile.effectiveGuruName),
                    isFromProfile = true
                )
            )
        }

        // Standard One-Tap Puja Deities
        addUnique(DeityOfferingOption("std_all_deities", "सभी देवी-देवता (एक साथ)", "सर्वेभ्यो देवेभ्यो"))
        addUnique(DeityOfferingOption("std_ganesha", "श्री गणेश जी", "श्री गणेशाय"))
        addUnique(DeityOfferingOption("std_ekling", "श्री एकलिंगनाथ महादेव", "श्री एकलिंगनाथ महादेवाय"))
        addUnique(DeityOfferingOption("std_pitambara", "श्री माता पीताम्बरा", "श्री माता पीताम्बरायै"))
        addUnique(DeityOfferingOption("std_ramdarbar", "श्री रामदरबार", "श्री रामदरबाराय"))
        addUnique(DeityOfferingOption("std_hanuman", "श्री हनुमान जी", "श्री हनुमते"))
        addUnique(DeityOfferingOption("std_kuldevta", "श्री कुलदेवता / कुलदेवी", "श्री कुलदेवतायै कुलदेवताभ्यो"))
        addUnique(DeityOfferingOption("std_pitri", "समस्त पितृदेवता", "अस्मत्कुलपितृदेवताभ्यो"))

        return list
    }

    private fun toDativeRespectful(rawName: String): String {
        val clean = rawName.trim()
        return if (clean.endsWith("य") || clean.endsWith("यै") || clean.endsWith("ते") || clean.endsWith("भ्यः") || clean.endsWith("भ्यो")) {
            clean
        } else {
            "$clean चरणकमलेभ्यो"
        }
    }

    fun smartLeafReminder(deityText: String): String {
        val lower = deityText.lowercase()
        val isVaishnava = listOf("विष्णु", "राम", "कृष्ण", "हनुम", "नारायण", "विट्ठल", "गोविंद", "बालाजी", "सत्यनारायण", "vishnu", "ram", "krishna", "hanuman")
            .any { lower.contains(it) }
        val isShaivaOrShakti = listOf("शिव", "महादेव", "एकलिंग", "दुर्गा", "माता", "देवी", "पीताम्बर", "काली", "बाणमाता", "shiva", "mahadev", "durga", "mata", "devi")
            .any { lower.contains(it) }

        return when {
            isVaishnava && !isShaivaOrShakti ->
                "तुलसी दल नियम: इस भोग (नैवेद्य) पर पवित्र तुलसी दल अवश्य रखें, तभी श्रीहरि/राम/कृष्ण/हनुमान जी इसे सहर्ष स्वीकार करते हैं।"
            isShaivaOrShakti && !isVaishnava ->
                "बिल्वपत्र एवं जल नियम: भगवान शिव अथवा माँ शक्ति के भोग पर पवित्र बिल्वपत्र अथवा शुद्ध जल अर्पित करें (सामान्यतः शिव/शक्ति पूजा में तुलसी वर्जित है)।"
            else -> DEFAULT_LEAF_REMINDER
        }
    }

    fun buildNaivedyaOffering(
        deityNameInput: String,
        bhogItemInput: String,
        targetScript: TransliterationScript = TransliterationScript.DEVANAGARI
    ): GeneratedNaivedyaOffering {
        val deity = deityNameInput.trim().ifBlank { "सर्वेभ्यो देवेभ्यो" }
        val bhog = bhogItemInput.trim().ifBlank { "ऋतुफलम्" }

        val mantra = buildString {
            appendLine("ॐ प्राणाय स्वाहा। ॐ अपानाय स्वाहा। ॐ व्यानाय स्वाहा। ॐ उदानाय स्वाहा। ॐ समानाय स्वाहा।")
            appendLine("ॐ नैवेद्यं गृह्यतां देव भक्तिं मे ह्यचलां कुरु।")
            appendLine("ईप्सितं मे वरं देहि परत्र च परां गतिम्॥")
            appendLine("ॐ $deity नमः, $bhog नैवेद्यं समर्पयामि।")
            append("मध्ये पानीयं समर्पयामि। उत्तरापोशनं समर्पयामि। हस्तप्रक्षालनं समर्पयामि। मुखप्रक्षालनं समर्पयामि।")
        }

        val transliterated = DevanagariTransliterator.transliterate(mantra, targetScript)
        val reminder = smartLeafReminder(deity)
        val speech = "नैवेद्य भोग अर्पण मंत्र। आराध्य: $deity। भोग सामग्री: $bhog। $mantra॥ $reminder"

        return GeneratedNaivedyaOffering(
            deityDisplay = deity,
            bhogDisplay = bhog,
            sanskritDevanagari = mantra,
            transliteratedText = transliterated,
            scriptUsed = targetScript,
            scripturalReference = SCRIPTURAL_REFERENCE,
            leafReminder = reminder,
            speechText = speech
        )
    }
}
