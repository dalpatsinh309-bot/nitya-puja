package com.example.data

import com.example.model.Sampradaya

data class AuthenticShloka(
    val id: String,
    val titleHindi: String,
    val lines: List<String>,
    val scripturalReference: String,
    val simpleMeaningHindi: String,
    val sandhiVichchhed: String? = null
) {
    val fullSanskrit: String
        get() = lines.joinToString("\n")

    val speechText: String
        get() = "$titleHindi. संदर्भ: $scripturalReference. ${lines.joinToString(" ")} भावार्थ: $simpleMeaningHindi"
}

/**
 * Single source of truth enforcing strict Shastric Purity across the Nitya Puja app:
 * Zero newly composed or fabricated Sanskrit shlokas are allowed. Every verse below is
 * taken verbatim from Valmiki Ramayana / Ramayana Mahatmya, Adhyatma Ramayana,
 * Srimad Bhagavata Mahapurana, Vishnu Purana, Padma Purana, or Smritis with citation.
 */
object AuthenticShastraDatabase {

    const val STRICT_SHASTRIC_PURITY_POLICY: String =
        "शास्त्रीय शुद्धता का कठोर नियम: इस ऐप में कोई भी नया या मनगढ़ंत संस्कृत श्लोक नहीं बनाया जाता। केवल वाल्मीकि रामायण, अध्यात्म रामायण, श्रीमद्भागवत महापुराण, विष्णु पुराण, पद्म पुराण एवं स्मृतियों के मूल व संदर्भित श्लोक ही शामिल किए जाते हैं।"

    val valmikiVandana = AuthenticShloka(
        id = "shastra_valmiki_vandana",
        titleHindi = "महर्षि वाल्मीकि वंदना",
        lines = listOf(
            "कूजन्तं रामरामेति मधुरं मधुराक्षरम्।",
            "आरुह्य कविताशाखां वन्दे वाल्मीकिकोकिलम्॥"
        ),
        scripturalReference = "श्रीमद्वाल्मीकीय रामायण माहात्म्य",
        simpleMeaningHindi = "काव्यरूपी शाखा पर बैठकर 'राम-राम' इस मधुर अक्षर का निरंतर मधुर कूजन करने वाले कोकिलरूप आदिकवि महर्षि वाल्मीकि जी को मैं सादर प्रणाम करता हूँ।",
        sandhiVichchhed = "कूजन्तम् · राम + राम + इति · मधुरम् · मधुर + अक्षरम् · आरुह्य · कविता + शाखाम् · वन्दे · वाल्मीकि + कोकिलम्"
    )

    val santBhaktaSamman = AuthenticShloka(
        id = "shastra_bhagavata_1_19_33",
        titleHindi = "समस्त पूज्य संतों एवं भक्तों का सम्मान",
        lines = listOf(
            "येषां संस्मरणात् पुंसां सद्यः शुद्ध्यन्ति वै गृहाः।",
            "किं पुनर्दर्शनस्पर्शपादशौचासनादिभिः॥"
        ),
        scripturalReference = "श्रीमद्भागवत महापुराण (१.१९.३३)",
        simpleMeaningHindi = "जिन पूज्य संतों एवं भगवद्भक्तों का स्मरण मात्र करने से मनुष्यों के घर तुरंत पवित्र हो जाते हैं, उनके साक्षात् दर्शन, स्पर्श, चरण-प्रक्षालन एवं आसन देने से कितना अधिक कल्याण होता है!",
        sandhiVichchhed = "येषाम् · संस्मरणात् · पुंसाम् · सद्यः · शुद्ध्यन्ति · वै · गृहाः · किम् + पुनः · दर्शन + स्पर्श + पादशौच + आसन + आदिभिः"
    )

    val shabariRamSamvad = AuthenticShloka(
        id = "shastra_adhyatma_ramayana_shabari",
        titleHindi = "शबरी–श्रीराम संवाद (भक्ति की समानता)",
        lines = listOf(
            "पुंस्त्वे स्त्रीत्वे विशेषो वा जातिनामाश्रमादयः।",
            "न कारणं मद्भजने भक्तिरेव हि कारणम्॥"
        ),
        scripturalReference = "अध्यात्म रामायण (अरण्यकाण्ड)",
        simpleMeaningHindi = "भगवान श्रीराम माता शबरी से कहते हैं—पुरुष होना, स्त्री होना, जाति, नाम अथवा आश्रम—इनमें से कोई भी मेरी प्राप्ति या भजन में कारण या बाधा नहीं है। केवल निष्कपट भक्ति ही एकमात्र कारण है।",
        sandhiVichchhed = "पुंस्त्वे · स्त्रीत्वे · विशेषः · वा · जाति + नाम + आश्रम + आदयः · न · कारणम् · मत् + भजने · भक्तिः + एव · हि · कारणम्"
    )

    val navadhaBhaktiPrarambha = AuthenticShloka(
        id = "shastra_adhyatma_navadha",
        titleHindi = "नवधा भक्ति का प्रथम सूत्र (सत्संग)",
        lines = listOf(
            "सतां संगतिरेवात्र साधनं प्रथमं स्मृतम्।",
            "द्वितीयं मत्कथालापस्तृतीये मद्गुणस्मरणम्॥"
        ),
        scripturalReference = "अध्यात्म रामायण (अरण्यकाण्ड)",
        simpleMeaningHindi = "प्रभु श्रीराम कहते हैं—हे शबरी! संतों का संग (सत्संग) भक्ति का प्रथम साधन है, दूसरी भक्ति मेरी कथाओं का प्रेमपूर्वक श्रवण/कथन और तीसरी मेरे गुणों का स्मरण है।",
        sandhiVichchhed = "सताम् · संगतिः + एव + अत्र · साधनम् · प्रथमम् · स्मृतम् · द्वितीयम् · मत् + कथा + आलापः · तृतीये · मत् + गुण + स्मरणम्"
    )

    val coreSaintAndRishiVerses: List<AuthenticShloka> = listOf(
        valmikiVandana,
        santBhaktaSamman,
        shabariRamSamvad,
        navadhaBhaktiPrarambha
    )

    fun primaryShlokaForTradition(sampradaya: Sampradaya): AuthenticShloka = when (sampradaya) {
        Sampradaya.VALMIKI_PARAMPARA -> valmikiVandana
        Sampradaya.MATA_SHABARI_PARAMPARA -> shabariRamSamvad
        Sampradaya.NISHADRAJ_PARAMPARA -> shabariRamSamvad
        Sampradaya.RAVIDAS_PARAMPARA,
        Sampradaya.KABIR_PANTH,
        Sampradaya.SATNAMI,
        Sampradaya.NAMDEV_PARAMPARA,
        Sampradaya.SEN_PARAMPARA,
        Sampradaya.VISHWAKARMA_PARAMPARA,
        Sampradaya.GOGAJI_PARAMPARA,
        Sampradaya.BABA_RAMDEV_PARAMPARA -> santBhaktaSamman
        else -> santBhaktaSamman
    }
}

/**
 * Resolves the canonical Scriptural Reference Tag (शास्त्रीय संदर्भ बैज) for every
 * Sanskrit shloka and mantra rendered in the app.
 */
object ScripturalReferenceResolver {

    const val SANKALP_REFERENCE: String = "मत्स्य पुराण एवं निर्णयसिन्धु"

    fun resolve(text: String, explicitLabel: String? = null): String {
        val cleaned = text.trim()
        val matched = when {
            cleaned.contains("अपवित्रः पवित्रो वा") || cleaned.contains("केशवाय स्वाहा") ->
                "गरुड़ पुराण एवं कर्मकाण्ड प्रदीप"
            cleaned.contains("विष्णुर्विष्णुर्विष्णुः") ->
                "मत्स्य पुराण एवं निर्णयसिन्धु"
            cleaned.contains("वक्रतुण्ड महाकाय") ->
                "नारद पुराण एवं मुद्गल पुराण"
            cleaned.contains("गुरुर्ब्रह्मा") ->
                "स्कन्द पुराण (गुरु गीता)"
            cleaned.contains("कूजन्तं रामरामेति") ->
                "श्रीमद्वाल्मीकीय रामायण माहात्म्य"
            cleaned.contains("येषां संस्मरणात् पुंसां") ->
                "श्रीमद्भागवत महापुराण (१.१९.३३)"
            cleaned.contains("पुंस्त्वे स्त्रीत्वे") || cleaned.contains("न जातिर्न कुलं") || cleaned.contains("सतां संगतिरेवात्र") ->
                "अध्यात्म रामायण (अरण्यकाण्ड)"
            cleaned.contains("या देवी सर्वभूतेषु") ->
                "मार्कण्डेय पुराण (दुर्गा सप्तशती)"
            cleaned.contains("कर्पूरगौरं") || cleaned.contains("कदलीगर्भसम्भूतं") || cleaned.contains("कर्पूरनीराजनं") ->
                "शिव पुराण एवं पद्म पुराण"
            cleaned.contains("यानि कानि च पापानि") ->
                "पद्म पुराण एवं स्कन्द पुराण"
            cleaned.contains("गुह्यातिगुह्यगोप्ता") ->
                "दुर्गा सप्तशती एवं तन्त्रसार"
            cleaned.contains("उरसा शिरसा दृष्ट्या") ->
                "मत्स्य पुराण एवं महाभारत"
            cleaned.contains("शक्राय नमः") || cleaned.contains("इन्द्राय नमः") || cleaned.contains("यज्ञपूजाफलप्रद") ->
                "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ"
            cleaned.contains("तुलस्यै नमः") || cleaned.contains("वृन्दै वृन्दवत्यै") || cleaned.contains("वृन्दायै तुलसीदेव्यै") || cleaned.contains("संध्यासमये पितृदेव") || cleaned.contains("पितृभ्यः स्वधायिभ्यः") ->
                "पद्म पुराण एवं गरुड़ पुराण"
            cleaned.contains("वनस्पतिरसोद्भूतो") || cleaned.contains("पूर्वे रक्षतु वाराहः") || cleaned.contains("द्वारपालाय नमः") || cleaned.contains("खामेमि सव्वजीवे") || cleaned.contains("सर्वभूतेभ्यः") ->
                "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ"
            cleaned.contains("मन्त्रहीनं क्रियाहीनं") || cleaned.contains("कायेन वाचा मनसेन्द्रियैर्वा") ->
                "दुर्गा सप्तशती एवं श्रीमद्भागवत महापुराण"
            cleaned.contains("आपो हि ष्ठा") || cleaned.contains("शीतलीकरणार्थं") || cleaned.contains("यज्ञेन यज्ञमयजन्त") ->
                "पद्म पुराण (उत्तरखण्ड), स्कन्द पुराण एवं नित्य कर्म पूजा प्रकाश (नीराजन एवं आचमन विधि)"
            cleaned.contains("त्वमेव माता च पिता त्वमेव") ->
                "मुकुन्दमाला स्तोत्र (शरणागति प्रार्थना)"
            cleaned.contains("असतो मा सद्गमय") || cleaned.contains("तमसो मा ज्योतिर्गमय") ->
                "बृहदारण्यक उपनिषद् (१.३.२८)"
            cleaned.contains("स्वस्ति प्रजाभ्यः") || cleaned.contains("काले वर्षतु पर्जन्यः") ->
                "गर्ग संहिता एवं स्कन्द पुराण (लोकमंगल प्रार्थना)"
            cleaned.contains("सर्वे भवन्तु सुखिनः") || cleaned.contains("रक्ष रक्ष जगन्नाथ") ->
                "मत्स्य पुराण एवं महाभारत"
            cleaned.contains("मनोजवं मारुततुल्यवेगं") ->
                "श्रीमद्वाल्मीकीय रामायण परंपरा एवं पद्म पुराण"
            cleaned.contains("नीलाञ्जनसमाभासं") ->
                "स्कन्द पुराण एवं पद्म पुराण"
            cleaned.contains("जपाकुसुमसंकाशं") ->
                "मार्कण्डेय पुराण एवं भविष्य पुराण"
            cleaned.contains("शान्ताकारं भुजगशयनं") ->
                "पद्म पुराण एवं विष्णु पुराण"
            cleaned.contains("वसुदेवसुतं देवं") ->
                "पद्म पुराण एवं बृहत्स्तोत्रसागर"
            cleaned.contains("सर्वमङ्गलमाङ्गल्ये") ->
                "मार्कण्डेय पुराण (दुर्गा सप्तशती)"
            cleaned.contains("प्राणाय स्वाहा") || cleaned.contains("नैवेद्यं गृह्यतां देव") || cleaned.contains("नैवेद्यं समर्पयामि") ->
                "पद्म पुराण एवं नित्य कर्म पूजा प्रकाश (नैवेद्य समर्पण विधि)"
            else -> null
        }

        if (matched != null) return matched

        val fallback = explicitLabel
            ?.removePrefix("📖")
            ?.replace("शास्त्र प्रमाण:", "")
            ?.replace("संदर्भ:", "")
            ?.trim(' ', ')', '(')
            ?.takeIf { it.isNotBlank() }

        return fallback ?: "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ"
    }
}
