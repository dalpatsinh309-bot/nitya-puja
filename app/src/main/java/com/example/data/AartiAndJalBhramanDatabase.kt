package com.example.data

import com.example.model.UserProfile
import com.example.util.DevanagariTransliterator
import com.example.util.TransliterationScript

data class AartiJalBhramanStep(
    val id: String,
    val badge: String,
    val titleHindi: String,
    val instruction: String,
    val shlokaLines: List<String>,
    val hindiMeaning: String,
    val scripturalReference: String
) {
    fun resolveShlokaLines(profile: UserProfile): List<String> {
        if (id != "aarti_step_d_grahan_pushpanjali") return shlokaLines
        val deityText = listOf(profile.ishtaDev.trim(), profile.kuladevata.trim())
            .filter { it.isNotBlank() }
            .distinct()
            .joinToString("-")
            .ifBlank { "इष्टदेवता-कुलदेवता" }
        return shlokaLines.map { line ->
            line.replace("[Dynamic_Ishta_Kuldevta_Name]", deityText)
        }
    }

    fun buildSpeechText(profile: UserProfile, includeMeaning: Boolean = true): String = buildString {
        append(titleHindi)
        append("। ")
        append(instruction)
        append("॥ ")
        resolveShlokaLines(profile).forEach { line ->
            append(line.trim())
            append(" ")
        }
        if (includeMeaning) {
            append("॥ सरल हिंदी अर्थ: ")
            append(hindiMeaning)
            append("॥")
        }
    }
}

/**
 * Single source of truth for the dedicated Aarti & Achamani Jal Bhraman Vidhi
 * immediately following the Naivedya (Bhog) offering.
 */
object AartiAndJalBhramanDatabase {

    const val SCRIPTURAL_REFERENCE: String =
        "पद्म पुराण (उत्तरखण्ड), स्कन्द पुराण एवं नित्य कर्म पूजा प्रकाश (नीराजन एवं आचमन विधि)"

    val steps: List<AartiJalBhramanStep> = listOf(
        AartiJalBhramanStep(
            id = "aarti_step_a_prajwalan_nirajan",
            badge = "चरण A",
            titleHindi = "दीप प्रज्वलन एवं आरती उतारने का मंत्र (नीराजन)",
            instruction = "घी का दीपक अथवा कर्पूर प्रज्वलित करें और देवताओं के समक्ष घड़ी की सुई की दिशा में (दक्षिणावर्त) घुमाते हुए यह मंत्र बोलें:",
            shlokaLines = listOf(
                "कदलीगर्भसम्भूतं कर्पूरं तु प्रदीपितम्।",
                "आरार्तिकमहं कुर्वे पश्य मे वरदो भव॥",
                "चन्द्रादित्यौ च धरणिर्विद्युदग्निस्तथैव च।",
                "त्वमेव सर्वज्योतींषि आर्तिक्यं प्रतिगृह्यताम्॥"
            ),
            hindiMeaning = "कदली (केले) के गर्भ से उत्पन्न इस प्रज्वलित कर्पूर और घृत दीप से मैं आपकी आरती उतारता हूं, हे प्रभु! मुझ पर कृपा दृष्टि रखें और वरदान दें। चंद्र, सूर्य, पृथ्वी, विद्युत और अग्नि—समस्त ज्योतियों के स्रोत आप ही हैं, मेरी यह आरती स्वीकार करें।",
            scripturalReference = SCRIPTURAL_REFERENCE
        ),
        AartiJalBhramanStep(
            id = "aarti_step_b_karpoor_gauram",
            badge = "चरण B",
            titleHindi = "कर्पूर गौरं (कर्पूर आरती एवं शिव-शक्ति स्तुति)",
            instruction = "घी अथवा कर्पूर दीप की ज्योति के साथ शांत चित्त से शिव-शक्ति स्तुति करें:",
            shlokaLines = listOf(
                "कर्पूरगौरं करुणावतारं संसारसारं भुजगेन्द्रहारम्।",
                "सदा वसन्तं हृदयारविन्दे भवं भवानीसहितं नमामि॥"
            ),
            hindiMeaning = "कर्पूर के समान गौर वर्ण वाले, करुणा के अवतार, संसार के सार और सर्पों का हार धारण करने वाले भगवान शिव को, जो माता भवानी सहित सदैव मेरे हृदय कमल में निवास करते हैं, मैं प्रणाम करता हूं।",
            scripturalReference = SCRIPTURAL_REFERENCE
        ),
        AartiJalBhramanStep(
            id = "aarti_step_c_achamani_jal_bhraman",
            badge = "चरण C",
            titleHindi = "आरती के बाद आचमनी से जल घुमाना (शीतलीकरण विधि)",
            instruction = "आरती पूर्ण होने पर आचमनी (चम्मच) अथवा दाहिनी हथेली में शुद्ध जल लें, आरती के दीपक व देवताओं के चारों ओर ३ बार घड़ी की सुई की दिशा में घुमाएं और अग्नि तत्व की शांति व पूजा फल रक्षा हेतु थाली/भूमि पर छोड़ दें:",
            shlokaLines = listOf(
                "ॐ आपो हि ष्ठा मयोभुवस्ता न ऊर्जे दधातन।",
                "महे रणाय चक्षसे॥",
                "यो वः शिवतमो रसस्तस्य भाजयतेह नः।",
                "उशतीरिव मातरः॥",
                "इदं नीराजनं शीतलीकरणार्थं जलम् समर्पयामि।",
                "रक्ष रक्ष जगन्नाथ मम पूजाफलं सदा॥"
            ),
            hindiMeaning = "हे जीवनदायिनी और कल्याणकारी दिव्य जल! हमें ऊर्जा, शक्ति और शुभ दृष्टि प्रदान करें। जिस प्रकार माताएं अपने बच्चों को प्रेम से पोषित करती हैं, उसी प्रकार आपका यह अत्यंत कल्याणकारी रस हमें प्राप्त हो। इस आरती की अग्नि को शांत करने (शीतलीकरण) और पूजा के फल की रक्षा हेतु मैं यह जल समर्पित करता हूं।",
            scripturalReference = SCRIPTURAL_REFERENCE
        ),
        AartiJalBhramanStep(
            id = "aarti_step_d_grahan_pushpanjali",
            badge = "चरण D",
            titleHindi = "आरती ग्रहण करना एवं मंत्रपुष्पांजलि",
            instruction = "दोनों हथेलियों को आरती की ज्योति के ऊपर रखकर धीरे से नेत्रों और मस्तक से स्पर्श करें (आरती ग्रहण करें), तत्पश्चात देवताओं के श्रीचरणों में पुष्प अर्पित करें:",
            shlokaLines = listOf(
                "ॐ यज्ञेन यज्ञमयजन्त देवास्तानि धर्माणि प्रथमान्यासन्।",
                "ते ह नाकं महिमानः सचन्त यत्र पूर्वे साध्याः सन्ति देवाः॥",
                "ॐ श्री [Dynamic_Ishta_Kuldevta_Name] नमः, मन्त्रपुष्पाञ्जलिं समर्पयामि।"
            ),
            hindiMeaning = "देवगण यज्ञरूप परमेश्वर का यजन करते हैं; वही धर्म सर्वप्रथम हैं। वे महिमाशाली साधक उस दिव्य धाम को प्राप्त होते हैं जहाँ पूर्ववर्ती साध्य देवगण निवास करते हैं। मैं अपने इष्टदेव एवं कुलदेवता को यह मंत्रपुष्पांजलि समर्पित करता हूं।",
            scripturalReference = SCRIPTURAL_REFERENCE
        )
    )

    fun buildFullSpeechText(profile: UserProfile, includeMeaning: Boolean = true): String =
        steps.joinToString(" ॥ ") { it.buildSpeechText(profile, includeMeaning) }

    fun transliterateLines(lines: List<String>, script: TransliterationScript): String =
        DevanagariTransliterator.transliterate(lines.joinToString("\n"), script)
}
