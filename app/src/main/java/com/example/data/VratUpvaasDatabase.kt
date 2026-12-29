package com.example.data

import com.example.model.UserProfile
import com.example.util.DevanagariTransliterator
import com.example.util.PanchangInfo
import com.example.util.TransliterationScript

data class GeneratedVratSankalpa(
    val sanskritDevanagari: String,
    val transliteratedText: String,
    val scriptUsed: TransliterationScript,
    val scripturalReference: String
)

/**
 * Comprehensive, 100% offline pan-Indian database for Vrat, Upvaas & Parana Vidhi.
 * All Sanskrit shlokas are traditional canonical verses with authentic Purana/Smriti citations.
 */
object VratUpvaasDatabase {

    const val GENERAL_VRAT_CITATION: String = "पद्म पुराण, स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु"
    const val NAVRATRI_VRAT_CITATION: String = "देवीभागवत महापुराण (स्कन्ध ३) एवं मार्कण्डेय पुराण"
    const val EKADASHI_VRAT_CITATION: String = "गरुड़ पुराण एवं नारद पुराण"

    val all24Ekadashis: List<EkadashiCalendarItem> = listOf(
        EkadashiCalendarItem("eka_1_kamada", 1, "कामदा एकादशी", "चैत्र शुक्ल पक्ष", "मनोकामना पूर्ति व पाप नाश हेतु"),
        EkadashiCalendarItem("eka_2_varuthini", 2, "वरूथिनी एकादशी", "वैशाख कृष्ण पक्ष", "सौभाग्य व कल्याण प्रदायिनी"),
        EkadashiCalendarItem("eka_3_mohini", 3, "मोहिनी एकादशी", "वैशाख शुक्ल पक्ष", "मोह-बंधन से मुक्ति व धर्मवृद्धि"),
        EkadashiCalendarItem("eka_4_apara", 4, "अपरा एकादशी", "ज्येष्ठ कृष्ण पक्ष", "अक्षय पुण्य एवं कीर्ति प्रदायिनी"),
        EkadashiCalendarItem("eka_5_nirjala", 5, "निर्जला (भीमसेनी) एकादशी", "ज्येष्ठ शुक्ल पक्ष", "समस्त २४ एकादशियों के पुण्य का फल"),
        EkadashiCalendarItem("eka_6_yogini", 6, "योगिनी एकादशी", "आषाढ़ कृष्ण पक्ष", "आरोग्य, शुद्धि एवं सुख-समृद्धि"),
        EkadashiCalendarItem("eka_7_devshayani", 7, "देवशयनी (आषाढ़ी) एकादशी", "आषाढ़ शुक्ल पक्ष", "चातुर्मास का पावन प्रारंभ"),
        EkadashiCalendarItem("eka_8_kamika", 8, "कामिका एकादशी", "श्रावण कृष्ण पक्ष", "पितृ कृपा व शुद्ध भक्ति प्राप्ति"),
        EkadashiCalendarItem("eka_9_shravana_putrada", 9, "पुत्रदा एकादशी (श्रावण)", "श्रावण शुक्ल पक्ष", "संतान सुख व कुल वृद्धि"),
        EkadashiCalendarItem("eka_10_aja", 10, "अजा एकादशी", "भाद्रपद कृष्ण पक्ष", "संकट निवारण व पूर्व पाप क्षय"),
        EkadashiCalendarItem("eka_11_parivartini", 11, "परिवर्तिनी (पद्मा) एकादशी", "भाद्रपद शुक्ल पक्ष", "भगवान विष्णु का करवट बदलना"),
        EkadashiCalendarItem("eka_12_indira", 12, "इन्दिरा एकादशी", "आश्विन कृष्ण पक्ष", "पितृ पक्ष में पितरों की सद्गति हेतु"),
        EkadashiCalendarItem("eka_13_papankusha", 13, "पापांकुशा एकादशी", "आश्विन शुक्ल पक्ष", "इंद्रिय संयम व पापों पर अंकुश"),
        EkadashiCalendarItem("eka_14_rama", 14, "रमा एकादशी", "कार्तिक कृष्ण पक्ष", "महालक्ष्मी कृपा व दीपावली पूर्व शुद्धि"),
        EkadashiCalendarItem("eka_15_prabodhini", 15, "देवउठनी (प्रबोधिनी) एकादशी", "कार्तिक शुक्ल पक्ष", "चातुर्मास समापन व तुलसी विवाह"),
        EkadashiCalendarItem("eka_16_utpanna", 16, "उत्पन्ना एकादशी", "मार्गशीर्ष कृष्ण पक्ष", "एकादशी माता के प्राकट्य की तिथि"),
        EkadashiCalendarItem("eka_17_mokshada", 17, "मोक्षदा एकादशी", "मार्गशीर्ष शुक्ल पक्ष", "गीता जयंती एवं मोक्ष प्रदायिनी"),
        EkadashiCalendarItem("eka_18_saphala", 18, "सफला एकादशी", "पौष कृष्ण पक्ष", "कार्यों की सफलता व शुभ संकल्प"),
        EkadashiCalendarItem("eka_19_pausha_putrada", 19, "पुत्रदा एकादशी (पौष)", "पौष शुक्ल पक्ष", "कुल कल्याण व सुसंतान प्राप्ति"),
        EkadashiCalendarItem("eka_20_shattila", 20, "षट्तिला एकादशी", "माघ कृष्ण पक्ष", "तिल के ६ प्रयोग व दान का महत्व"),
        EkadashiCalendarItem("eka_21_jaya", 21, "जया एकादशी", "माघ शुक्ल पक्ष", "भय मुक्ति व विजयी जीवन"),
        EkadashiCalendarItem("eka_22_vijaya", 22, "विजया एकादशी", "फाल्गुन कृष्ण पक्ष", "कठिन कार्यों व धर्मयुद्ध में विजय"),
        EkadashiCalendarItem("eka_23_amalaki", 23, "आमलकी एकादशी", "फाल्गुन शुक्ल पक्ष", "आँवला वृक्ष पूजन व आरोग्य"),
        EkadashiCalendarItem("eka_24_papamochani", 24, "पापमोचनी एकादशी", "चैत्र कृष्ण पक्ष", "संवत्सर अंत में दोष निवारण")
    )

    val allVrats: List<VratEntry> = listOf(
        // ==================== A. SAPTAHIK VRAT (7 DAYS) ====================
        VratEntry(
            id = "saptahik_somwar",
            nameHindi = "सोमवार व्रत (प्रदोष एवं सोलह सोमवार)",
            nameEnglish = "Somwar Vrat (Monday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "भगवान शिव एवं चंद्रदेव",
            deitySanskrit = "श्रीसाम्बसदाशिव-सोमदेव",
            tithiOrDay = "प्रत्येक सोमवार (सोलह सोमवार / प्रदोष विकल्प)",
            dhyanShlokaLines = listOf(
                "कर्पूरगौरं करुणावतारं संसारसारं भुजगेन्द्रहारम्।",
                "सदा बसन्तं हृदयारविन्दे भवं भवानीसहितं नमामि॥"
            ),
            dhyanShlokaRef = "शिव पुराण एवं पद्म पुराण",
            japaMantra = "ॐ नमः शिवाय॥ ॐ सोमाय नमः॥",
            kathaSummaryHindi = "सोमवार व्रत (विशेषकर सोलह सोमवार) में भगवान शिव व माता पार्वती का जलाभिषेक, बिल्वपत्र, भस्म एवं श्वेत पुष्प अर्पण कर मानसिक शांति, सौभाग्य और परिवार के कल्याण की प्रार्थना की जाती है।",
            specificRulesHindi = listOf(
                "प्रातः स्नान कर शिवलिंग पर जल, कच्चा दूध, अक्षत व बिल्वपत्र अर्पित करें।",
                "सफेद वस्त्र धारण करें एवं क्रोध व असत्य से बचें।",
                "सोलह सोमवार करने वाले श्रद्धालु सायंकाल प्रदोष बेला में कथा सुनकर चूरमे का भोग लगाते हैं।"
            ),
            paranaTimingRule = "प्रदोष काल पूजन एवं आरती के उपरांत सायंकाल (एकभुक्त) अथवा मंगलवार प्रातः सूर्योदय के पश्चात।",
            paranaSpecialNote = "भगवान शिव को मीठे दूध व फल का नैवेद्य लगाकर गाय व जरूरतमंद को अर्पित करें।",
            scripturalCitation = "शिव पुराण एवं पद्म पुराण"
        ),
        VratEntry(
            id = "saptahik_mangalwar",
            nameHindi = "मंगलवार व्रत",
            nameEnglish = "Mangalwar Vrat (Tuesday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "श्री हनुमान जी, मंगलदेव एवं माँ दुर्गा",
            deitySanskrit = "श्रीहनुमत्-भौमदेव-दुर्गादेवी",
            tithiOrDay = "प्रत्येक मंगलवार",
            dhyanShlokaLines = listOf(
                "मनोजवं मारुततुल्यवेगं जितेन्द्रियं बुद्धिमतां वरिष्ठम्।",
                "वातात्मजं वानरयूथमुख्यं श्रीरामदूतं शरणं प्रपद्ये॥"
            ),
            dhyanShlokaRef = "श्रीमद्वाल्मीकीय रामायण परंपरा एवं पद्म पुराण",
            japaMantra = "ॐ हं हनुमते नमः॥ ॐ अंगारकाय नमः॥",
            kathaSummaryHindi = "मंगलवार व्रत बल, साहस, निर्भयता, ऋण मुक्ति और संकट निवारण के लिए श्री हनुमान जी, मंगलदेव और माँ दुर्गा की आराधना का पावन व्रत है।",
            specificRulesHindi = listOf(
                "लाल या केसरिया वस्त्र धारण कर हनुमान चालीसा या सुंदरकांड का पाठ करें।",
                "पारंपरिक रूप से इस दिन नमक का त्याग कर मीठा सात्विक भोजन (गुड़-चना/हलवा) लिया जाता है।"
            ),
            paranaTimingRule = "सायंकाल हनुमान आरती के बाद (एकभुक्त में) या बुधवार प्रातः सूर्योदय उपरांत।",
            paranaSpecialNote = "गुड़-चने व बूंदी का भोग लगाकर प्रसाद वितरित करें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "saptahik_budhwar",
            nameHindi = "बुधवार व्रत",
            nameEnglish = "Budhwar Vrat (Wednesday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "श्री गणेश, बुधदेव एवं श्री कृष्ण (विट्ठल)",
            deitySanskrit = "श्रीगणेश-बुधदेव-विट्ठलभगवत्",
            tithiOrDay = "प्रत्येक बुधवार",
            dhyanShlokaLines = listOf(
                "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
            ),
            dhyanShlokaRef = "नारद पुराण एवं मुद्गल पुराण",
            japaMantra = "ॐ गं गणपतये नमः॥ ॐ बुं बुधाय नमः॥",
            kathaSummaryHindi = "बुधवार व्रत बुद्धि, विवेक, वाणी की मधुरता, व्यापार में उन्नति एवं विघ्न नाश के लिए भगवान गणेश, बुधदेव और श्रीकृष्ण (विट्ठल) को समर्पित है।",
            specificRulesHindi = listOf(
                "हरा वस्त्र धारण कर श्री गणेश को दूर्वा एवं मोदक अर्पित करें।",
                "वाणी पर संयम रखें और किसी से कटु वचन न बोलें; हरी मूंग/साग का दान शुभ माना जाता है।"
            ),
            paranaTimingRule = "सायंकाल गणेश वंदना एवं आरती के उपरांत अथवा गुरुवार प्रातः सूर्योदय के बाद।",
            paranaSpecialNote = "मोदक या हरी मूंग के मीठे प्रसाद का भोग लगाएं।",
            scripturalCitation = "नारद पुराण एवं पद्म पुराण"
        ),
        VratEntry(
            id = "saptahik_guruwar",
            nameHindi = "गुरुवार / बृहस्पतिवार व्रत",
            nameEnglish = "Guruwar Vrat (Thursday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "भगवान विष्णु, बृहस्पति देव एवं श्री दत्तात्रेय/गुरु",
            deitySanskrit = "श्रीविष्णु-बृहस्पति-दत्तात्रेय-सद्गुरु",
            tithiOrDay = "प्रत्येक गुरुवार",
            dhyanShlokaLines = listOf(
                "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।",
                "गुरुः साक्षात् परब्रह्म तस्मै श्रीगुरवे नमः॥"
            ),
            dhyanShlokaRef = "स्कन्द पुराण (गुरु गीता)",
            japaMantra = "ॐ बृं बृहस्पतये नमः॥ ॐ नमो भगवते वासुदेवाय॥",
            kathaSummaryHindi = "गुरुवार व्रत ज्ञान, धर्म, सद्बुद्धि, विवाह योग एवं पारिवारिक सुख-समृद्धि के लिए श्रीहरि विष्णु, देवगुरु बृहस्पति, श्री दत्तात्रेय व सद्गुरु को समर्पित है।",
            specificRulesHindi = listOf(
                "पीले वस्त्र धारण करें, केले के वृक्ष की पूजा करें तथा चने की दाल, गुड़ और हल्दी का दान करें।",
                "गुरुवार को बाल धोना या कपड़े धोना परंपरा अनुसार वर्जित माना जाता है।"
            ),
            paranaTimingRule = "सायंकाल कथा एवं आरती के पश्चात (पीला सात्विक एकभुक्त भोजन) अथवा शुक्रवार प्रातः सूर्योदय बाद।",
            paranaSpecialNote = "पीले फल (केला) एवं गुड़-चना का भोग पहले केले के वृक्ष/भगवान को समर्पित करें।",
            scripturalCitation = "स्कन्द पुराण (गुरु गीता) एवं पद्म पुराण"
        ),
        VratEntry(
            id = "saptahik_shukrawar",
            nameHindi = "शुक्रवार व्रत (संतोषी माता, महालक्ष्मी व वैभव लक्ष्मी)",
            nameEnglish = "Shukrawar Vrat (Friday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "संतोषी माता, महालक्ष्मी, वैभव लक्ष्मी व जगदम्बा",
            deitySanskrit = "श्रीमहालक्ष्मी-संतोषीमाता-जगदम्बा",
            tithiOrDay = "प्रत्येक शुक्रवार",
            dhyanShlokaLines = listOf(
                "या देवी सर्वभूतेषु लक्ष्मीरूपेण संस्थिता।",
                "नमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            japaMantra = "ॐ श्रीं ह्रीं श्रीं महालक्ष्म्यै नमः॥",
            kathaSummaryHindi = "शुक्रवार व्रत संतोष, शांति, गृह-लक्ष्मी के संरक्षण एवं समृद्धि के लिए माँ संतोषी, महालक्ष्मी, वैभव लक्ष्मी और जगदम्बा की उपासना का प्रमुख व्रत है।",
            specificRulesHindi = listOf(
                "घर में स्वच्छता व मधुरता बनाए रखें; संतोषी माता व्रत में खट्टी वस्तुओं (नींबू, इमली, अचार) का पूर्ण त्याग रहता है।",
                "सायंकाल घी का दीपक जलाकर श्री सूक्त या लक्ष्मी आरती करें।"
            ),
            paranaTimingRule = "सायंकाल लक्ष्मी आरती के उपरांत (एकभुक्त) अथवा शनिवार प्रातः सूर्योदय के बाद।",
            paranaSpecialNote = "खीर या गुड़-चना का भोग लगाएं और कन्याओं व गाय को प्रसाद दें।",
            scripturalCitation = "मार्कण्डेय पुराण एवं पद्म पुराण"
        ),
        VratEntry(
            id = "saptahik_shaniwar",
            nameHindi = "शनिवार व्रत",
            nameEnglish = "Shaniwar Vrat (Saturday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "श्री शनिदेव, हनुमान जी एवं पीपल पूजन",
            deitySanskrit = "श्रीशनैश्चर-हनुमत्-अश्वत्थदेव",
            tithiOrDay = "प्रत्येक शनिवार",
            dhyanShlokaLines = listOf(
                "नीलाञ्जनसमाभासं रविपुत्रं यमाग्रजम्।",
                "छायामार्तण्डसम्भूतं तं नमामि शनैश्चरम्॥"
            ),
            dhyanShlokaRef = "स्कन्द पुराण एवं पद्म पुराण",
            japaMantra = "ॐ शं शनैश्चराय नमः॥ ॐ हं हनुमते नमः॥",
            kathaSummaryHindi = "शनिवार व्रत कर्मशुद्धि, न्यायप्रियता, साढ़ेसाती/शनि दोष शांति एवं धैर्य के लिए शनिदेव, श्री हनुमान जी व पीपल वृक्ष पूजन को समर्पित है।",
            specificRulesHindi = listOf(
                "पीपल के वृक्ष के नीचे सायंकाल सरसों के तेल का दीपक प्रज्वलित करें।",
                "दीन-दुखियों, श्रमिकों एवं पशु-पक्षियों की सेवा करें; अहंकार से दूर रहें।"
            ),
            paranaTimingRule = "सूर्यास्त उपरांत पीपल दीपदान के बाद (एकभुक्त) या रविवार प्रातः सूर्योदय बाद।",
            paranaSpecialNote = "काले तिल, उड़द या खिचड़ी का दान जरूरतमंद को करें।",
            scripturalCitation = "स्कन्द पुराण एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "saptahik_raviwar",
            nameHindi = "रविवार व्रत",
            nameEnglish = "Raviwar Vrat (Sunday)",
            category = VratCategory.SAPTAHIK,
            deityNameHindi = "सूर्य नारायण देव एवं श्री भैरव जी",
            deitySanskrit = "श्रीसूर्यनारायण-कालभैरवदेव",
            tithiOrDay = "प्रत्येक रविवार",
            dhyanShlokaLines = listOf(
                "जपाकुसुमसंकाशं काश्यपेयं महाद्युतिम्।",
                "तमोऽरिं सर्वपापघ्नं प्रणतोऽस्मि दिवाकरम्॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण एवं भविष्य पुराण",
            japaMantra = "ॐ घृणि सूर्याय नमः॥ ॐ ह्रीं बटुकाय नमः॥",
            kathaSummaryHindi = "रविवार व्रत उत्तम स्वास्थ्य, नेत्र ज्योति, तेज, यश और आत्मविश्वास हेतु प्रत्यक्ष देवता भगवान सूर्य नारायण एवं रक्षक श्री भैरव जी को समर्पित है।",
            specificRulesHindi = listOf(
                "प्रातः तांबे के लोटे से सूर्य को जल, लाल पुष्प व रोली मिलाकर अर्घ्य दें।",
                "पारंपरिक रूप से सूर्यास्त से पूर्व बिना नमक का गेहूँ-गुड़ या फलाहार भोजन लिया जाता है।"
            ),
            paranaTimingRule = "सूर्यास्त से पूर्व सात्विक एकभुक्त (यदि नमक-रहित परंपरा हो) अथवा सोमवार प्रातः सूर्योदय बाद।",
            paranaSpecialNote = "लाल फल, गुड़ या गेहूँ का दान कर सूर्य देव को प्रणाम करें।",
            scripturalCitation = "पद्म पुराण एवं स्कन्द पुराण (व्रतखण्ड)"
        ),

        // ==================== B. EKADASHI VRAT (ALL 24 EKADASHIS) ====================
        VratEntry(
            id = "varshik_ekadashi_master",
            nameHindi = "एकादशी व्रत (सभी २४ एकादशियाँ)",
            nameEnglish = "Ekadashi Vrat (All 24 Ekadashis)",
            category = VratCategory.EKADASHI,
            deityNameHindi = "भगवान श्री विष्णु (नारायण)",
            deitySanskrit = "श्रीलक्ष्मीनारायण-भगवत्",
            tithiOrDay = "प्रत्येक पक्ष की एकादशी तिथि (वर्ष में २४; अधिक मास में २६)",
            dhyanShlokaLines = listOf(
                "शान्ताकारं भुजगशयनं पद्मनाभं सुरेशं",
                "विश्वाधारं गगनसदृशं मेघवर्णं शुभाङ्गम्।",
                "लक्ष्मीकान्तं कमलनयनं योगिभिर्ध्यान्गम्यं",
                "वन्दे विष्णुं भवभयहरं सर्वलोकैकनाथम्॥"
            ),
            dhyanShlokaRef = "पद्म पुराण एवं विष्णु पुराण",
            japaMantra = "ॐ नमो भगवते वासुदेवाय॥",
            kathaSummaryHindi = "गरुड़ पुराण एवं नारद पुराण के अनुसार एकादशी सभी व्रतों में श्रेष्ठ 'व्रतराज' है। इसमें दशमी की रात्रि से सात्विक संयम, एकादशी को उपवास व श्रीहरि कीर्तन, और द्वादशी को हरि वासर समाप्त होने के बाद पारण किया जाता है।",
            specificRulesHindi = listOf(
                "दशमी तिथि की रात्रि को हल्का सात्विक भोजन करें व ब्रह्मचर्य का पालन करें।",
                "एकादशी को चावल व अन्न का पूर्ण त्याग करें; तुलसी के बिना श्रीहरि को भोग न लगाएं (तुलसी पत्र एक दिन पूर्व तोड़ें)।",
                "रात्रि में भजन-कीर्तन व भगवन्नाम स्मरण विशेष पुण्यदायी है।"
            ),
            paranaTimingRule = "द्वादशी तिथि को सूर्योदय के बाद, 'हरि वासर' (द्वादशी का प्रथम चौथाई भाग) समाप्त होने पर ही पारण करें।",
            paranaSpecialNote = "गरुड़ पुराण व नारद पुराण के अनुसार हरि वासर में पारण वर्जित है। पहले भगवान विष्णु को तुलसी दल सहित भोग लगाकर ब्राह्मण/गाय/जरूरतमंद को अन्नदान करें।",
            scripturalCitation = EKADASHI_VRAT_CITATION,
            recommendedFastingTypes = listOf(
                FastingType.NIRJALA,
                FastingType.JALAHAR_DUGDHAHAR,
                FastingType.PHALAHAR
            )
        ),

        // ==================== C. VARSHIK & TITHI VRAT ====================
        VratEntry(
            id = "varshik_pradosh",
            nameHindi = "प्रदोष व्रत (त्रयोदशी)",
            nameEnglish = "Pradosh Vrat (Trayodashi)",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "भगवान शिव एवं माता पार्वती",
            deitySanskrit = "श्रीउमामहेश्वर-प्रदोषदेव",
            tithiOrDay = "प्रत्येक पक्ष की त्रयोदशी तिथि (सूर्यास्त के आस-पास)",
            dhyanShlokaLines = listOf(
                "कर्पूरगौरं करुणावतारं संसारसारं भुजगेन्द्रहारम्।",
                "सदा बसन्तं हृदयारविन्दे भवं भवानीसहितं नमामि॥"
            ),
            dhyanShlokaRef = "शिव पुराण एवं पद्म पुराण",
            japaMantra = "ॐ नमः शिवाय॥",
            kathaSummaryHindi = "प्रदोष काल (सूर्यास्त से लगभग १.५ घंटे पहले व बाद) में भगवान शिव की पूजा से मानसिक शांति, आरोग्य और समस्त दोषों का शमन होता है।",
            specificRulesHindi = listOf(
                "सायंकाल पुनः स्नान कर शुद्ध वस्त्रों में शिव परिवार की पूजा व कथा श्रवण करें।",
                "वार के अनुसार (सोम, भौम, बुध, गुरु, शुक्र, शनि, रवि प्रदोष) विशिष्ट फल प्राप्त होते हैं।"
            ),
            paranaTimingRule = "प्रदोष काल पूजन एवं आरती के उपरांत सात्विक फलाहार अथवा अगले दिन सूर्योदय बाद।",
            paranaSpecialNote = "बिल्वपत्र व पंचामृत अर्पण के पश्चात परिवार सहित प्रसाद ग्रहण करें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं शिव पुराण"
        ),
        VratEntry(
            id = "varshik_shivaratri",
            nameHindi = "मासिक शिवरात्रि एवं महाशिवरात्रि व्रत",
            nameEnglish = "Masik & Maha Shivaratri",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "महादेव शिवशंकर",
            deitySanskrit = "श्रीसाम्बसदाशिव",
            tithiOrDay = "प्रत्येक कृष्ण पक्ष चतुर्दशी एवं फाल्गुन कृष्ण चतुर्दशी",
            dhyanShlokaLines = listOf(
                "कर्पूरगौरं करुणावतारं संसारसारं भुजगेन्द्रहारम्।",
                "सदा बसन्तं हृदयारविन्दे भवं भवानीसहितं नमामि॥"
            ),
            dhyanShlokaRef = "शिव पुराण एवं पद्म पुराण",
            japaMantra = "ॐ नमः शिवाय॥ ॐ त्र्यम्बकं यजामहे सुगन्धिं पुष्टिवर्धनम्। उर्वारुकमिव बन्धनान्मृत्योर्मुक्षीय मामृतात्॥",
            kathaSummaryHindi = "शिवरात्रि शिव और शक्ति के पावन मिलन तथा ध्यान-जागरण की महान रात्रि है। चारों प्रहर में रुद्राभिषेक और रात्रि जागरण अत्यंत फलदायी है।",
            specificRulesHindi = listOf(
                "चार प्रहर में क्रमशः दूध, दही, घी और शहद/जल से शिवलिंग का अभिषेक करें।",
                "बेलपत्र, धतूरा, भस्म व श्वेत पुष्प अर्पित कर रात्रि जागरण करें।"
            ),
            paranaTimingRule = "अगले दिन प्रातः स्नान व शिव पूजन के बाद चतुर्दशी समाप्त होने से पूर्व (निर्णयसिन्धु अनुसार)।",
            paranaSpecialNote = "प्रातः ब्राह्मण/जरूरतमंद को अन्न-फल दान करके व्रत का पारण करें।",
            scripturalCitation = "शिव पुराण एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "varshik_sankashti_vinayaka",
            nameHindi = "संकष्टी एवं विनायक चतुर्थी व्रत",
            nameEnglish = "Sankashti & Vinayaka Chaturthi",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "विघ्नहर्ता श्री गणेश",
            deitySanskrit = "श्रीसिद्धिविनायक-गणपति",
            tithiOrDay = "कृष्ण पक्ष चतुर्थी (संकष्टी) एवं शुक्ल पक्ष चतुर्थी (विनायक)",
            dhyanShlokaLines = listOf(
                "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
            ),
            dhyanShlokaRef = "नारद पुराण एवं मुद्गल पुराण",
            japaMantra = "ॐ गं गणपतये नमः॥",
            kathaSummaryHindi = "संकष्टी चतुर्थी संकटों के निवारण हेतु चंद्रोदय पूजन के साथ और विनायक चतुर्थी मध्याह्न पूजन के साथ कार्यों की सिद्धि हेतु की जाती है।",
            specificRulesHindi = listOf(
                "संकष्टी पर दूर्वा के २१ अंकुर व मोदक अर्पित कर चंद्रोदय पर चंद्रदेव को अर्घ्य दें।",
                "विनायक चतुर्थी पर दोपहर में गणेश जी का ध्यान व अथर्वशीर्ष पाठ करें।"
            ),
            paranaTimingRule = "संकष्टी में चंद्रोदय व अर्घ्य उपरांत सायंकाल; विनायक चतुर्थी में मध्याह्न पूजन बाद (या अगले प्रातः)।",
            paranaSpecialNote = "तिल/मोदक का नैवेद्य लगाकर परिवार में प्रसाद वितरित करें।",
            scripturalCitation = "नारद पुराण एवं मुद्गल पुराण"
        ),
        VratEntry(
            id = "varshik_navratri",
            nameHindi = "नवरात्रि व्रत (चैत्र, शारदीय एवं गुप्त नवरात्रि)",
            nameEnglish = "Navratri Vrat (All 4 Navratris)",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "माँ जगदम्बा नवदुर्गा एवं दस महाविद्या",
            deitySanskrit = "श्रीभगवती-नवदुर्गा-महामाया",
            tithiOrDay = "प्रतिपदा से नवमी (चैत्र, शारदीय, आषाढ़ व माघ नवरात्रि)",
            dhyanShlokaLines = listOf(
                "या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता।",
                "नमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            japaMantra = "ॐ ऐं ह्रीं क्लीं चामुण्डायै विच्चे॥",
            kathaSummaryHindi = "देवीभागवत महापुराण (स्कन्ध ३) एवं मार्कण्डेय पुराण के अनुसार वर्ष की चारों नवरात्रियों में शरीर सामर्थ्य के अनुसार अखंड ९ दिवसीय, फलाहार, एकभुक्त, नक्त अथवा 'प्रथम-अंतिम दिवस' (चढ़ती-उतरती) व्रत पूर्णतः शास्त्रसम्मत है।",
            specificRulesHindi = listOf(
                "घटस्थापना व अखंड ज्योति की पवित्रता बनाए रखें; प्रातः-सायं माँ की आरती करें।",
                "शारीरिक क्षमता अनुसार अखंड ९ दिन, फलाहार, एकभुक्त या प्रथम-अंतिम दिवस (चढ़ती-उतरती) का संकल्प लें।"
            ),
            paranaTimingRule = "अष्टमी/नवमी पर कन्या पूजन व हवन पूर्ण होने के पश्चात (दशमी सूर्योदय बाद अखंड ९ दिन व्रत का पारण)।",
            paranaSpecialNote = "कन्याओं को भोजन, चुनरी व दक्षिणा अर्पित कर हलवा-पूरी-चना भोग के बाद ही पारण करें।",
            scripturalCitation = NAVRATRI_VRAT_CITATION,
            recommendedFastingTypes = listOf(
                FastingType.AKHAND_NAVRATRI,
                FastingType.PRATHAM_ANTIM_DIVAS,
                FastingType.PHALAHAR,
                FastingType.EKBHUKTA,
                FastingType.JALAHAR_DUGDHAHAR
            )
        ),
        VratEntry(
            id = "varshik_purnima_satyanarayan",
            nameHindi = "पूर्णिमा व्रत (श्री सत्यनारायण कथा एवं पूजन)",
            nameEnglish = "Purnima (Satyanarayan) Vrat",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "भगवान श्री सत्यनारायण एवं चंद्रदेव",
            deitySanskrit = "श्रीसत्यनारायण-भगवत्",
            tithiOrDay = "प्रत्येक माह की शुक्ल पूर्णिमा",
            dhyanShlokaLines = listOf(
                "शान्ताकारं भुजगशयनं पद्मनाभं सुरेशं",
                "विश्वाधारं गगनसदृशं मेघवर्णं शुभाङ्गम्।",
                "लक्ष्मीकान्तं कमलनयनं योगिभिर्ध्यान्गम्यं",
                "वन्दे विष्णुं भवभयहरं सर्वलोकैकनाथम्॥"
            ),
            dhyanShlokaRef = "स्कन्द पुराण (रेवाखण्ड) एवं पद्म पुराण",
            japaMantra = "ॐ नमो भगवते वासुदेवाय॥",
            kathaSummaryHindi = "पूर्णिमा पर श्री सत्यनारायण भगवान की कथा, पंचामृत व सवाया आटे के चूरमे का भोग और चंद्रदर्शन से घर में सत्य, सुख व शांति बनी रहती है।",
            specificRulesHindi = listOf(
                "सत्य वचन का पालन करें व संध्या समय परिवार सहित कथा श्रवण करें।",
                "पूर्णिमा पर तीर्थ स्नान, दीपदान व अन्नदान अत्यंत फलदायी है।"
            ),
            paranaTimingRule = "सायंकाल कथा, आरती एवं चंद्रोदय दर्शन उपरांत (एकभुक्त) अथवा प्रतिपदा प्रातः।",
            paranaSpecialNote = "भगवान को तुलसी दल सहित पंचामृत व पंजीरी का भोग लगाकर प्रसाद बांटें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "varshik_amavasya",
            nameHindi = "अमावस्या व्रत (पितृ स्मरण, दान एवं पीपल पूजन)",
            nameEnglish = "Amavasya Vrat",
            category = VratCategory.VARSHIK_TITHI,
            deityNameHindi = "समस्त पितृदेवता एवं श्रीहरि विष्णु",
            deitySanskrit = "अस्मत्कुलपितृदेवता-श्रीविष्णु",
            tithiOrDay = "प्रत्येक माह की कृष्ण अमावस्या (सोमवती/शनि/मौनी/सर्वपितृ विशेष)",
            dhyanShlokaLines = listOf(
                "ॐ पितृभ्यः स्वधायिभ्यः स्वधा नमः।",
                "पितामहेभ्यः स्वधायिभ्यः स्वधा नमः।",
                "प्रपितामहेभ्यः स्वधायिभ्यः स्वधा नमः।"
            ),
            dhyanShlokaRef = "पद्म पुराण एवं गरुड़ पुराण",
            japaMantra = "ॐ पितृदेवताभ्यो नमः॥ ॐ नमो भगवते वासुदेवाय॥",
            kathaSummaryHindi = "अमावस्या पितरों के प्रति कृतज्ञता व्यक्त करने, जल-तिल तर्पण, अन्नदान, गोग्रास एवं पीपल वृक्ष के नीचे संध्या दीपदान की पावन तिथि है।",
            specificRulesHindi = listOf(
                "पवित्र भाव से पितरों का स्मरण करें तथा भोजन का प्रथम भाग गाय, कौआ और कुत्ते के लिए निकालें।",
                "किसी भी प्राणी का अपमान न करें और शांत व सात्विक मन रखें।"
            ),
            paranaTimingRule = "तर्पण, गोग्रास व दान पूर्ण करने के उपरांत दोपहर बाद (एकभुक्त) या प्रतिपदा प्रातः।",
            paranaSpecialNote = "सायंकाल दक्षिण दिशा में पितरों के निमित्त तिल/सरसों के तेल का दीपक जलाएं।",
            scripturalCitation = "गरुड़ पुराण एवं पद्म पुराण"
        ),

        // ==================== D. REGIONAL & COMMUNITY VRATS ====================
        VratEntry(
            id = "reg_karwa_chauth",
            nameHindi = "करवा चौथ व्रत",
            nameEnglish = "Karwa Chauth",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "माँ करवा, शिव-पार्वती, गणेश एवं चंद्रदेव",
            deitySanskrit = "श्रीउमामहेश्वर-गणपति-चंद्रदेव",
            tithiOrDay = "कार्तिक कृष्ण चतुर्थी",
            dhyanShlokaLines = listOf(
                "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
            ),
            dhyanShlokaRef = "नारद पुराण एवं मुद्गल पुराण",
            japaMantra = "ॐ शिवायै नमः॥ ॐ सोमाय नमः॥",
            kathaSummaryHindi = "सुहागिन स्त्रियाँ जीवनसाथी की दीर्घायु, उत्तम स्वास्थ्य व अखंड सौभाग्य के लिए प्रातः सरगी लेकर सूर्योदय से चंद्रोदय तक निर्जला या क्षमतानुसार फलाहार व्रत करती हैं।",
            specificRulesHindi = listOf(
                "सायंकाल करवा चौथ की कथा सुनें और करवे में शुद्ध जल, पुष्प व चावल भरकर पूजन करें।",
                "गर्भवती या अस्वस्थ स्त्रियाँ शास्त्रसम्मत रूप से दुग्धाहार/फलाहार विकल्प चुन सकती हैं।"
            ),
            paranaTimingRule = "चंद्रोदय होने पर छलनी से चंद्र दर्शन व अर्घ्य अर्पण के तुरंत बाद।",
            paranaSpecialNote = "सबसे पहले पति के हाथों से जल ग्रहण कर सात्विक भोजन से पारण करें।",
            scripturalCitation = "पद्म पुराण एवं निर्णयसिन्धु",
            recommendedFastingTypes = listOf(FastingType.NIRJALA, FastingType.JALAHAR_DUGDHAHAR, FastingType.PHALAHAR),
            communityHint = "उत्तर भारत, पंजाब, हरियाणा, राजस्थान, मध्य प्रदेश व छत्तीसगढ़"
        ),
        VratEntry(
            id = "reg_hartalika_teej",
            nameHindi = "हरतालिका तीज व्रत",
            nameEnglish = "Hartalika Teej",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "माता पार्वती एवं भगवान शिव",
            deitySanskrit = "श्रीगौरीशंकर-पार्वतीमहेश्वर",
            tithiOrDay = "भाद्रपद शुक्ल तृतीया",
            dhyanShlokaLines = listOf(
                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            japaMantra = "ॐ उमामहेश्वराभ्यां नमः॥",
            kathaSummaryHindi = "माता पार्वती की कठोर तपस्या की स्मृति में यह व्रत अखंड सौभाग्य और सुयोग्य जीवनसाथी के कल्याण हेतु किया जाता है।",
            specificRulesHindi = listOf(
                "मिट्टी से शिव-पार्वती की प्रतिमा बनाकर षोडशोपचार पूजन व कथा श्रवण करें।",
                "क्षमता अनुसार निर्जला या फलाहार रखकर रात्रि भजन-कीर्तन करें।"
            ),
            paranaTimingRule = "चतुर्थी तिथि को प्रातः सूर्योदय के बाद माँ गौरी व शिव विसर्जन पूजन उपरांत।",
            paranaSpecialNote = "प्रातः स्नान, सुहाग दान व नैवेद्य के बाद पारण करें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु",
            recommendedFastingTypes = listOf(FastingType.NIRJALA, FastingType.PHALAHAR),
            communityHint = "उत्तर प्रदेश, बिहार, झारखंड, मध्य प्रदेश, छत्तीसगढ़ व महाराष्ट्र"
        ),
        VratEntry(
            id = "reg_chhath_puja",
            nameHindi = "छठ महापर्व व्रत (सूर्य षष्ठी)",
            nameEnglish = "Chhath Puja",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "भगवान सूर्य देव एवं छठी मईया (षष्ठी देवी)",
            deitySanskrit = "श्रीसूर्यनारायण-षष्ठीदेवी",
            tithiOrDay = "कार्तिक शुक्ल षष्ठी (४ दिवसीय महापर्व)",
            dhyanShlokaLines = listOf(
                "जपाकुसुमसंकाशं काश्यपेयं महाद्युतिम्।",
                "तमोऽरिं सर्वपापघ्नं प्रणतोऽस्मि दिवाकरम्॥"
            ),
            dhyanShlokaRef = "भविष्य पुराण एवं पद्म पुराण",
            japaMantra = "ॐ घृणि सूर्याय नमः॥ ॐ षष्ठीदेव्यै नमः॥",
            kathaSummaryHindi = "नहाय-खाय, खरना, संध्या अर्घ्य और उषा अर्घ्य के चार दिनों में पवित्रता व प्रकृति-आराधना के साथ सूर्य देव व छठी मईया से संतान व परिवार के आरोग्य की कामना की जाती है।",
            specificRulesHindi = listOf(
                "खरना के उपरांत ३६ घंटे के निर्जला व्रत में अखंड स्वच्छता, सादगी व सात्विकता का विशेष नियम है।",
                "सूप में ठेकुआ, मौसमी फल, गन्ना व नारियल रखकर नदी/घाट या शुद्ध जल में अर्घ्य दें।"
            ),
            paranaTimingRule = "सप्तमी तिथि को उगते सूर्य (उषा अर्घ्य) के बाद।",
            paranaSpecialNote = "अदरक/शर्बत/ठेकुआ प्रसाद ग्रहण कर सभी बड़े-बुजुर्गों का आशीर्वाद लें।",
            scripturalCitation = "पद्म पुराण एवं स्कन्द पुराण (व्रतखण्ड)",
            recommendedFastingTypes = listOf(FastingType.NIRJALA, FastingType.PHALAHAR),
            communityHint = "बिहार, झारखंड, पूर्वांचल (उ.प्र.), छत्तीसगढ़ व समस्त प्रवासी परिवार"
        ),
        VratEntry(
            id = "reg_janmashtami",
            nameHindi = "श्री कृष्ण जन्माष्टमी व्रत",
            nameEnglish = "Janmashtami",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "भगवान श्री कृष्ण (बालगोपाल)",
            deitySanskrit = "श्रीबालकृष्ण-वासुदेव",
            tithiOrDay = "भाद्रपद कृष्ण अष्टमी (रोहिणी नक्षत्र संयोग)",
            dhyanShlokaLines = listOf(
                "वसुदेवसुतं देवं कंसचाणूरमर्दनम्।",
                "देवकीपरमानन्दं कृष्णं वन्दे जगद्गुरुम्॥"
            ),
            dhyanShlokaRef = "पद्म पुराण एवं बृहत्स्तोत्रसागर",
            japaMantra = "ॐ नमो भगवते वासुदेवाय॥",
            kathaSummaryHindi = "श्रीकृष्ण प्राकट्य की पावन तिथि पर दिनभर उपवास, मध्यरात्रि (निशीथ काल) अभिषेक, झूला पूजन व पंचामृत-माखन-मिश्री का भोग अर्पित किया जाता है।",
            specificRulesHindi = listOf(
                "दिनभर फलाहार या दुग्धाहार करें व भगवद्गीता या श्रीमद्भागवत दशम स्कन्ध का पाठ करें।",
                "रात्रि १२ बजे बालगोपाल को पंचामृत से स्नान कराकर पीताम्बर व मोरपंख अर्पित करें।"
            ),
            paranaTimingRule = "निशीथ पूजन उपरांत अथवा नवमी को सूर्योदय के बाद अष्टमी व रोहिणी समाप्त होने पर (परंपरा अनुसार)।",
            paranaSpecialNote = "धनिया पंजीरी, माखन-मिश्री एवं पंचामृत से पारण करें।",
            scripturalCitation = "श्रीमद्भागवत महापुराण एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "reg_ram_navami",
            nameHindi = "श्री रामनवमी व्रत",
            nameEnglish = "Ram Navami",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "मर्यादा पुरुषोत्तम प्रभु श्री राम",
            deitySanskrit = "श्रीसीतारामचन्द्र-भगवत्",
            tithiOrDay = "चैत्र शुक्ल नवमी (मध्याह्न काल)",
            dhyanShlokaLines = listOf(
                "कूजन्तं रामरामेति मधुरं मधुराक्षरम्।",
                "आरुह्य कविताशाखां वन्दे वाल्मीकिकोकिलम्॥"
            ),
            dhyanShlokaRef = "श्रीमद्वाल्मीकीय रामायण माहात्म्य",
            japaMantra = "ॐ श्री रामचन्द्राय नमः॥ श्री राम जय राम जय जय राम॥",
            kathaSummaryHindi = "प्रभु श्रीराम के प्राकट्य उत्सव पर मध्याह्न पूजन, रामचरितमानस/वाल्मीकि रामायण पाठ व कन्या पूजन किया जाता है।",
            specificRulesHindi = listOf(
                "चैत्र नवरात्रि के समापन के साथ मध्याह्न १२ बजे प्रभु श्रीराम का जन्मोत्सव व आरती करें।"
            ),
            paranaTimingRule = "मध्याह्न प्राकट्य आरती के उपरांत अथवा दशमी को सूर्योदय बाद (अखंड नवरात्रि होने पर)।",
            paranaSpecialNote = "पंजीरी, पंचामृत व मीठे फल का भोग लगाकर प्रसाद बांटें।",
            scripturalCitation = "पद्म पुराण एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "reg_hanuman_jayanti",
            nameHindi = "श्री हनुमान जयंती व्रत",
            nameEnglish = "Hanuman Jayanti",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "संकटमोचन श्री हनुमान जी",
            deitySanskrit = "श्रीरामदूत-हनुमत्",
            tithiOrDay = "चैत्र शुक्ल पूर्णिमा (एवं कार्तिक कृष्ण चतुर्दशी परंपरा)",
            dhyanShlokaLines = listOf(
                "मनोजवं मारुततुल्यवेगं जितेन्द्रियं बुद्धिमतां वरिष्ठम्।",
                "वातात्मजं वानरयूथमुख्यं श्रीरामदूतं शरणं प्रपद्ये॥"
            ),
            dhyanShlokaRef = "श्रीमद्वाल्मीकीय रामायण परंपरा एवं पद्म पुराण",
            japaMantra = "ॐ हं हनुमते नमः॥",
            kathaSummaryHindi = "श्री हनुमान जयंती पर सुंदरकांड, हनुमान चालीसा पाठ, सिंदूर-चमेली तेल चोला व श्रीराम नाम संकीर्तन से अभय व बल प्राप्त होता है।",
            specificRulesHindi = listOf(
                "प्रभु श्रीराम का स्मरण अनिवार्य रूप से करें क्योंकि श्रीराम के बिना हनुमान पूजा पूर्ण नहीं मानी जाती।"
            ),
            paranaTimingRule = "सायंकाल आरती के बाद (एकभुक्त/फलाहार) अथवा अगले दिन प्रातः।",
            paranaSpecialNote = "गुड़-चना, केला व बूंदी लड्डू का प्रसाद वितरित करें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु"
        ),
        VratEntry(
            id = "reg_rishi_panchami",
            nameHindi = "ऋषि पंचमी व्रत",
            nameEnglish = "Rishi Panchami",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "सप्तर्षि (कश्यप, अत्रि, भारद्वाज, विश्वामित्र, गौतम, जमदग्नि, वसिष्ठ) एवं अरुन्धती",
            deitySanskrit = "सप्तर्षि-अरुन्धती",
            tithiOrDay = "भाद्रपद शुक्ल पंचमी",
            dhyanShlokaLines = listOf(
                "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।",
                "गुरुः साक्षात् परब्रह्म तस्मै श्रीगुरवे नमः॥"
            ),
            dhyanShlokaRef = "स्कन्द पुराण (गुरु गीता)",
            japaMantra = "ॐ सप्तर्षिभ्यो नमः॥",
            kathaSummaryHindi = "यह व्रत जाने-अनजाने हुए दोषों के प्रायश्चित, आत्मशुद्धि एवं महान वैदिक ऋषियों के प्रति कृतज्ञता हेतु किया जाता है।",
            specificRulesHindi = listOf(
                "हल से जुते हुए अनाज का त्याग कर सामा (तिन्नी/पसई) चावल, कंद-मूल एवं फल ग्रहण किए जाते हैं।",
                "अपामार्ग (चिरचिटा) की दातुन व शुद्ध स्नान का विधान है।"
            ),
            paranaTimingRule = "मध्याह्न सप्तर्षि पूजन के पश्चात सात्विक फलाहार/सामा भोजन अथवा षष्ठी प्रातः।",
            paranaSpecialNote = "ऋषियों का स्मरण कर ब्राह्मण/जरूरतमंद को दक्षिणा व फल दान दें।",
            scripturalCitation = "पद्म पुराण एवं स्कन्द पुराण (व्रतखण्ड)",
            recommendedFastingTypes = listOf(FastingType.PHALAHAR, FastingType.EKBHUKTA)
        ),
        VratEntry(
            id = "reg_jitiya",
            nameHindi = "जीवित्पुत्रिका (जितिया) व्रत",
            nameEnglish = "Jivitputrika (Jitiya)",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "श्री जीमूतवाहन देव एवं श्री गणेश",
            deitySanskrit = "श्रीजीमूतवाहन-भगवत्",
            tithiOrDay = "आश्विन कृष्ण अष्टमी",
            dhyanShlokaLines = listOf(
                "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
            ),
            dhyanShlokaRef = "नारद पुराण एवं मुद्गल पुराण",
            japaMantra = "ॐ जीमूतवाहनाय नमः॥",
            kathaSummaryHindi = "माताएँ अपनी संतान के दीर्घायु, उत्तम स्वास्थ्य और रक्षा के लिए आश्विन कृष्ण अष्टमी पर जीवित्पुत्रिका व्रत व कथा श्रवण करती हैं।",
            specificRulesHindi = listOf(
                "सप्तमी को सात्विक आहार (नहाय-खाय), अष्टमी को उपवास व जीमूतवाहन पूजन तथा नवमी को पारण किया जाता है।",
                "स्वास्थ्य असमर्थ होने पर फलाहार/दुग्धाहार किया जा सकता है।"
            ),
            paranaTimingRule = "नवमी तिथि के सूर्योदय के बाद अष्टमी समाप्त होने पर।",
            paranaSpecialNote = "प्रातः स्नान व पूजन के उपरांत बच्चों को आशीर्वाद देकर पारण करें।",
            scripturalCitation = "पद्म पुराण एवं निर्णयसिन्धु",
            recommendedFastingTypes = listOf(FastingType.NIRJALA, FastingType.JALAHAR_DUGDHAHAR, FastingType.PHALAHAR),
            communityHint = "बिहार, झारखंड, पूर्वी उत्तर प्रदेश, नेपाल तराई एवं छत्तीसगढ़"
        ),
        VratEntry(
            id = "reg_vat_savitri",
            nameHindi = "वट सावित्री व्रत",
            nameEnglish = "Vat Savitri Vrat",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "वट वृक्ष (ब्रह्मा-विष्णु-महेश), सत्यवान व माता सावित्री",
            deitySanskrit = "श्रीसावित्री-त्रिमूर्तये-अक्षयवट",
            tithiOrDay = "ज्येष्ठ कृष्ण अमावस्या (एवं ज्येष्ठ शुक्ल पूर्णिमा परंपरा)",
            dhyanShlokaLines = listOf(
                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            japaMantra = "ॐ सावित्र्यै नमः॥",
            kathaSummaryHindi = "सती सावित्री की अटूट श्रद्धा की स्मृति में वट वृक्ष की पूजा, सूत लपेटकर परिक्रमा और परिवार की दीर्घायु हेतु यह पावन व्रत रखा जाता है।",
            specificRulesHindi = listOf(
                "वट वृक्ष के नीचे जल चढ़ाकर ७ बार परिक्रमा करें व सावित्री-सत्यवान कथा सुनें।",
                "भीगे चने, आम व ऋतुफल का प्रसाद अर्पित करें।"
            ),
            paranaTimingRule = "दोपहर वट पूजन व कथा समाप्ति के बाद फलाहार या अगले दिन सूर्योदय बाद।",
            paranaSpecialNote = "सुहाग सामग्री व अन्न-फल का दान कर बड़े-बुजुर्गों के चरण स्पर्श करें।",
            scripturalCitation = "स्कन्द पुराण (व्रतखण्ड) एवं निर्णयसिन्धु",
            recommendedFastingTypes = listOf(FastingType.PHALAHAR, FastingType.NIRJALA, FastingType.EKBHUKTA),
            communityHint = "संपूर्ण उत्तर, मध्य एवं पश्चिम भारत"
        ),
        VratEntry(
            id = "reg_ahoi_ashtami",
            nameHindi = "अहोई अष्टमी व्रत",
            nameEnglish = "Ahoi Ashtami",
            category = VratCategory.REGIONAL_COMMUNITY,
            deityNameHindi = "माता अहोई भगवती एवं स्याहू माता",
            deitySanskrit = "श्रीअहोई-भगवती",
            tithiOrDay = "कार्तिक कृष्ण अष्टमी",
            dhyanShlokaLines = listOf(
                "या देवी सर्वभूतेषु मातृरूपेण संस्थिता।",
                "नमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥"
            ),
            dhyanShlokaRef = "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            japaMantra = "ॐ अहोई भगवत्यै नमः॥",
            kathaSummaryHindi = "दीपावली से ठीक पहले माताएँ संतान की लंबी आयु, सुरक्षा और सुख-शांति के लिए अहोई माता की पूजा व तारों को अर्घ्य देती हैं।",
            specificRulesHindi = listOf(
                "सायंकाल कथा सुनकर मिट्टी की करवा/लुटिया से तारों को अर्घ्य अर्पित करें।",
                "क्षमता अनुसार निर्जला या फलाहार/दुग्धाहार रखें।"
            ),
            paranaTimingRule = "सायंकाल तारों के दर्शन एवं अर्घ्य अर्पण के पश्चात (या चंद्रोदय बाद परंपरा अनुसार)।",
            paranaSpecialNote = "बायना व फल सास/बुजुर्गों को अर्पित कर पारण करें।",
            scripturalCitation = "पद्म पुराण एवं निर्णयसिन्धु",
            recommendedFastingTypes = listOf(FastingType.NIRJALA, FastingType.JALAHAR_DUGDHAHAR, FastingType.PHALAHAR),
            communityHint = "उत्तर भारत, दिल्ली, हरियाणा, पंजाब, राजस्थान व उत्तर प्रदेश"
        )
    )

    fun vratsForCategory(category: VratCategory): List<VratEntry> =
        allVrats.filter { it.category == category }

    fun generateVratSankalpa(
        profile: UserProfile,
        panchang: PanchangInfo,
        vrat: VratEntry,
        fastingType: FastingType,
        selectedEkadashi: EkadashiCalendarItem? = null
    ): GeneratedVratSankalpa {
        val location = listOf(profile.city.trim(), profile.state.trim())
            .filter { it.isNotBlank() }
            .joinToString(", ")
            .ifBlank { "भारतवर्ष" }
        val userGotra = profile.gotra.trim().ifBlank { "कश्यप" }
        val userName = profile.fullName.trim().ifBlank { "श्रद्धालु" }
        val samvatsara = panchang.samvatsaraName.removeSuffix(" नाम संवत्सर").removeSuffix(" संवत्सर").trim()
        val masaClean = panchang.lunarMonth.removeSuffix(" मास").removeSuffix(" मासे").trim()
        val pakshaClean = panchang.paksha.removeSuffix(" पक्ष").removeSuffix(" पक्षे").trim()
        val tithiClean = panchang.tithi.removeSuffix(" तिथौ").removeSuffix(" तिथि").trim()
        val varaClean = panchang.vara.removeSuffix(" वासरे").removeSuffix(" वार").trim()
        val nakshatraClean = panchang.nakshatra.removeSuffix(" नक्षत्रे").removeSuffix(" नक्षत्र").trim()

        val deityWithContext = if (vrat.category == VratCategory.EKADASHI && selectedEkadashi != null) {
            "${vrat.deitySanskrit} (${selectedEkadashi.nameHindi})"
        } else {
            vrat.deitySanskrit
        }

        val sanskritText = buildString {
            append("ॐ विष्णुर्विष्णुर्विष्णुः। अद्य ब्रह्मणोऽह्नि द्वितीयपरार्धे श्रीश्वेतवाराहकल्पे वैवस्वतमन्वन्तरे अष्टाविंशतितमे कलियुगे कलिप्रथमचरणे जम्बूद्वीपे भारतवर्षे भरतखण्डे आर्यावर्तान्तर्गतैकदेशे ")
            append(location)
            append(" क्षेत्रे, ")
            append(samvatsara)
            append(" नाम संवत्सरे, ")
            append(panchang.ayana)
            append(", ")
            append(panchang.ritu)
            append(", ")
            append(masaClean)
            append(" मासे, ")
            append(pakshaClean)
            append(" पक्षे, ")
            append(tithiClean)
            append(" तिथौ, ")
            append(varaClean)
            append(" वासरे, ")
            append(nakshatraClean)
            append(" नक्षत्रे, ")
            append(userGotra)
            append(" गोत्रोत्पन्नः ")
            append(userName)
            append(" अहं मम आत्मनः श्रुतिस्मृतिपुराणोक्तफलप्राप्त्यर्थं, सकलपरिवारस्य आयुर्आरोग्यैश्वर्याभिवृद्ध्यर्थं, ")
            append(deityWithContext)
            append(" प्रीत्यर्थं ")
            append(fastingType.sanskritSankalpaPhrase)
            append(" अहं करिष्ये।")
        }

        val targetScript = profile.appLanguage.transliterationScript
        val transliterated = DevanagariTransliterator.transliterate(sanskritText, targetScript)

        return GeneratedVratSankalpa(
            sanskritDevanagari = sanskritText,
            transliteratedText = transliterated,
            scriptUsed = targetScript,
            scripturalReference = "मत्स्य पुराण एवं निर्णयसिन्धु · ${vrat.scripturalCitation}"
        )
    }

    fun generateParanaMantra(
        vrat: VratEntry,
        selectedEkadashi: EkadashiCalendarItem? = null
    ): String {
        val label = if (vrat.category == VratCategory.EKADASHI && selectedEkadashi != null) {
            selectedEkadashi.nameHindi
        } else {
            vrat.deityNameHindi
        }
        return "अनेन मया कृतेन $label व्रतेन श्रीसद्गुरु-इष्टदेवता-कुलदेवताः प्रीयन्ताम्। " +
            "प्रमादात् कुर्वतां कर्म प्रच्यवेताध्वरेषु यत्। स्मरणादेव तद्विष्णोः सम्पूर्णं स्यादिति श्रुतिः॥"
    }
}
