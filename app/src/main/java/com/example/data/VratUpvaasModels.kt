package com.example.data

enum class VratCategory(
    val id: String,
    val labelHindi: String,
    val shortLabel: String
) {
    SAPTAHIK(
        id = "saptahik",
        labelHindi = "साप्ताहिक व्रत (७ वार)",
        shortLabel = "साप्ताहिक (७)"
    ),
    EKADASHI(
        id = "ekadashi",
        labelHindi = "एकादशी व्रत (२४ एकादशी)",
        shortLabel = "२४ एकादशी"
    ),
    VARSHIK_TITHI(
        id = "varshik_tithi",
        labelHindi = "वार्षिक एवं तिथि व्रत",
        shortLabel = "वार्षिक व तिथि"
    ),
    REGIONAL_COMMUNITY(
        id = "regional_community",
        labelHindi = "क्षेत्रीय एवं पारिवारिक व्रत",
        shortLabel = "क्षेत्रीय व्रत"
    )
}

enum class FastingType(
    val id: String,
    val labelHindi: String,
    val shortLabel: String,
    val sanskritSankalpaPhrase: String,
    val summaryHindi: String,
    val allowedDiet: List<String>,
    val prohibitedDiet: List<String>,
    val shastriyaNote: String,
    val shastriyaReference: String
) {
    NIRJALA(
        id = "nirjala",
        labelHindi = "निर्जला व्रत",
        shortLabel = "निर्जला",
        sanskritSankalpaPhrase = "अभोजन-अजलाहारपूर्वकं निर्जलाव्रतम्",
        summaryHindi = "सूर्योदय से पारण समय तक अन्न एवं जल दोनों का पूर्ण त्याग।",
        allowedDiet = listOf(
            "पारण समय तक कोई अन्न या जल नहीं (केवल मानसिक व आध्यात्मिक जप)।",
            "आवश्यक होने पर आचमन मात्र के लिए एक बूंद पवित्र जल।"
        ),
        prohibitedDiet = listOf(
            "सभी प्रकार का अन्न, दालें, फल, दूध, चाय, जूस एवं जल।",
            "दिन में शयन, क्रोध, असत्य व कठोर वचन।"
        ),
        shastriyaNote = "निर्जला व्रत केवल उत्तम स्वास्थ्य एवं शरीर सामर्थ्य होने पर ही करें; अस्वस्थ, गर्भवती अथवा वृद्ध श्रद्धालुओं को शास्त्रों में फलाहार या दुग्धाहार की स्पष्ट अनुमति दी गई है।",
        shastriyaReference = "पद्म पुराण एवं स्कन्द पुराण (व्रतखण्ड)"
    ),
    JALAHAR_DUGDHAHAR(
        id = "jalahar_dugdhahar",
        labelHindi = "जलाहार / दुग्धाहार",
        shortLabel = "जलाहार/दूध",
        sanskritSankalpaPhrase = "जलाहार-दुग्धाहारपूर्वकं उपवासव्रतम्",
        summaryHindi = "केवल शुद्ध जल, गाय का दूध अथवा ताज़े फलों का रस।",
        allowedDiet = listOf(
            "शुद्ध जल, नींबू-जल (सेंधा नमक सहित यदि परंपरा हो), नारियल पानी।",
            "गाय का दूध, दही, मट्ठा या ताज़े मौसमी फलों का शुद्ध रस।"
        ),
        prohibitedDiet = listOf(
            "सभी प्रकार का अनाज (गेहूँ, चावल, दालें), तला-भुना भोजन, सामान्य नमक।",
            "प्याज, लहसुन, मसूर, बैंगन एवं तामसिक पेय।"
        ),
        shastriyaNote = "स्वास्थ्य व शरीर क्षमता को ध्यान में रखते हुए जलाहार या दुग्धाहार को शास्त्रसम्मत सात्विक उपवास माना गया है।",
        shastriyaReference = "पद्म पुराण एवं निर्णयसिन्धु"
    ),
    PHALAHAR(
        id = "phalahar",
        labelHindi = "फलाहार व्रत",
        shortLabel = "फलाहार",
        sanskritSankalpaPhrase = "फलाहारपूर्वकं उपवासव्रतम्",
        summaryHindi = "फल, कंद-मूल एवं शुद्ध सात्विक व्रत भोजन (अन्न रहित)।",
        allowedDiet = listOf(
            "मौसमी फल (सेब, केला, पपीता, अनार, अंगूर), सूखे मेवे (बादाम, मखाना, किशमिश)।",
            "कंद-मूल (आलू, शकरकंद, सिंघाड़ा, कूट्टू, समा के चावल परंपरा अनुसार) एवं सेंधा नमक।",
            "गाय का दूध, दही, पनीर एवं शुद्ध देसी घी।"
        ),
        prohibitedDiet = listOf(
            "गेहूँ, चावल, दालें, चना, बेसन, साधारण आयोडीन/समुद्री नमक, हल्दी/राई (एकादशी व विशिष्ट व्रतों में)।",
            "प्याज, लहसुन एवं मांसाहार/मद्यपान।"
        ),
        shastriyaNote = "गृहस्थों एवं दैनिक कार्य करने वाले श्रद्धालुओं हेतु फलाहार व्रत सर्वोत्तम एवं शरीर सामर्थ्य के अनुकूल माना गया है।",
        shastriyaReference = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु"
    ),
    EKBHUKTA(
        id = "ekbhukta",
        labelHindi = "एकभुक्त / एक समय भोजन",
        shortLabel = "एकभुक्त",
        sanskritSankalpaPhrase = "एकभुक्तविधिना (एकवारं भोजनपूर्वकं) व्रतम्",
        summaryHindi = "दिन में केवल एक बार (दोपहर या संध्या में) शुद्ध सात्विक भोजन।",
        allowedDiet = listOf(
            "दिन में निर्धारित एक समय में केवल शुद्ध, सात्विक, बिना लहसुन-प्याज का भोजन।",
            "व्रत देव के अनुसार (जैसे गुरुवार को पीला सात्विक भोजन या शुक्रवार को खटाई-रहित भोजन) ग्रहण करें।"
        ),
        prohibitedDiet = listOf(
            "दिन में बार-बार भोजन या नाश्ता करना।",
            "तामसिक वस्तुएँ (लहसुन, प्याज, अत्यधिक मिर्च-मसाला, बासी भोजन)।"
        ),
        shastriyaNote = "शास्त्रों के अनुसार शारीरिक सामर्थ्य के अभाव में एकभुक्त या नक्त (सूर्यास्त उपरांत एक समय भोजन) पूर्णतः प्रमाणिक एवं फलदायक है।",
        shastriyaReference = "देवीभागवत महापुराण (स्कन्ध ३) एवं निर्णयसिन्धु"
    ),
    AKHAND_NAVRATRI(
        id = "akhand_navratri",
        labelHindi = "अखंड ९ दिवसीय व्रत",
        shortLabel = "अखंड ९ दिन",
        sanskritSankalpaPhrase = "अखंडनवरात्र-उपवासव्रतम्",
        summaryHindi = "प्रतिपदा से नवमी तक निरंतर ९ दिनों का सात्विक उपवास एवं शक्ति साधना।",
        allowedDiet = listOf(
            "नौ दिनों तक फलाहार, दुग्धाहार, मखाना, सिंघाड़ा, कूट्टू, समा चावल एवं सेंधा नमक।",
            "प्रतिदिन प्रातः-सायं घटस्थापना/अखंड ज्योति की देखभाल व दुर्गा सप्तशती/नाम जप।"
        ),
        prohibitedDiet = listOf(
            "सभी प्रकार का सामान्य अनाज, दालें, साधारण नमक, प्याज-लहसुन एवं तामसिक पदार्थ।",
            "क्रोध, कलह, असत्य एवं अपवित्र आचरण।"
        ),
        shastriyaNote = "देवीभागवत महापुराण (स्कन्ध ३) के अनुसार नौ दिन पूर्ण उपवास संभव न हो तो फलाहार, दुग्धाहार या एकभुक्त विधि से नौ दिवसीय अनुष्ठान पूर्ण करना शास्त्रसम्मत है।",
        shastriyaReference = "देवीभागवत महापुराण (स्कन्ध ३) एवं मार्कण्डेय पुराण"
    ),
    PRATHAM_ANTIM_DIVAS(
        id = "pratham_antim_divas",
        labelHindi = "प्रथम एवं अंतिम दिवस व्रत (चढ़ती-उतरती)",
        shortLabel = "चढ़ती-उतरती",
        sanskritSankalpaPhrase = "नवरात्र-प्रथम-अंतिम-दिवस-उपवासव्रतम्",
        summaryHindi = "नवरात्रि या बहुदिवसीय पर्व के केवल प्रथम (प्रतिपदा) व अंतिम (अष्टमी/नवमी) दिन उपवास।",
        allowedDiet = listOf(
            "प्रतिपदा (प्रथम दिवस) एवं अष्टमी/नवमी (अंतिम दिवस) पर फलाहार, दुग्धाहार या एकभुक्त उपवास।",
            "मध्य के दिनों में शुद्ध सात्विक भोजन (लहसुन-प्याज रहित), दीप दर्शन एवं नित्य पाठ।"
        ),
        prohibitedDiet = listOf(
            "प्रथम व अंतिम व्रत दिवस पर अनाज व तामसिक आहार।",
            "संपूर्ण पर्व के दौरान किसी भी दिन प्याज-लहसुन, मद्य-मांस अथवा असत्य भाषण।"
        ),
        shastriyaNote = "देवीभागवत महापुराण (स्कन्ध ३) एवं मार्कण्डेय पुराण में शरीर सामर्थ्य अनुसार एकभुक्त, नक्त, फलाहार एवं 'प्रथम-अंतिम दिवस' (चढ़ती-उतरती) व्रत की स्पष्ट शास्त्रीय मान्यता है।",
        shastriyaReference = "देवीभागवत महापुराण (स्कन्ध ३) एवं मार्कण्डेय पुराण"
    )
}

data class VratEntry(
    val id: String,
    val nameHindi: String,
    val nameEnglish: String,
    val category: VratCategory,
    val deityNameHindi: String,
    val deitySanskrit: String,
    val tithiOrDay: String,
    val dhyanShlokaLines: List<String>,
    val dhyanShlokaRef: String,
    val japaMantra: String,
    val kathaSummaryHindi: String,
    val specificRulesHindi: List<String>,
    val paranaTimingRule: String,
    val paranaSpecialNote: String,
    val scripturalCitation: String,
    val recommendedFastingTypes: List<FastingType> = listOf(
        FastingType.PHALAHAR,
        FastingType.EKBHUKTA,
        FastingType.JALAHAR_DUGDHAHAR,
        FastingType.NIRJALA
    ),
    val communityHint: String? = null
)

data class EkadashiCalendarItem(
    val id: String,
    val number: Int,
    val nameHindi: String,
    val monthAndPaksha: String,
    val specialtyHindi: String
)
