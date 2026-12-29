package com.example.data

import com.example.model.UserProfile
import com.example.util.PanchangInfo

enum class MuhuratFavorability(val labelHindi: String) {
    ATYANT_SHUBH("अत्यंत शुभ"),
    SAMANYA("सामान्य"),
    VARJYA("वर्ज्य")
}

data class LiveMuhuratEvaluation(
    val id: String,
    val title: String,
    val status: MuhuratFavorability,
    val reasonHindi: String
)

data class MuhuratSanskarSection(
    val id: String,
    val numberDevanagari: String,
    val title: String,
    val subtitle: String,
    val rules: List<String>,
    val mantraTitle: String,
    val mantraText: String,
    val hindiMeaning: String,
    val citationText: String
) {
    val speechText: String
        get() = buildString {
            append(title).append("। ")
            rules.forEach { append(it).append("। ") }
            append(mantraTitle).append("। ")
            append(mantraText).append("। ")
            append("हिंदी अर्थ: ").append(hindiMeaning).append("। ")
            append("शास्त्र संदर्भ: ").append(citationText)
        }
}

object ShubhMuhuratDatabase {

    const val SECTION_TITLE =
        "शुभ मुहूर्त एवं संस्कार विधि (विवाह, गृह प्रवेश, भूमि पूजन एवं षोडश संस्कार)"

    const val PRIMARY_AUTHORITY_BADGE =
        "प्रामाणिक शास्त्र आधार: मुहूर्त चिन्तामणि एवं निर्णय सिन्धु"

    private val riktaTithis = listOf("चतुर्थी", "नवमी", "चतुर्दशी")
    private val vivahShubhMonths = listOf("माघ", "फाल्गुन", "वैशाख", "ज्येष्ठ", "आषाढ़", "मार्गशीर्ष")
    private val grihaShubhMonths = listOf("माघ", "फाल्गुन", "वैशाख", "ज्येष्ठ", "कार्तिक", "मार्गशीर्ष")

    private val vivahShubhNakshatras = listOf(
        "रोहिणी", "मृगशिरा", "मघा", "उत्तराफाल्गुनी", "हस्त", "स्वाती", "स्वाति",
        "अनुराधा", "मूल", "उत्तराषाढ़ा", "उत्तराभाद्रपद", "रेवती"
    )
    private val grihaShubhNakshatras = listOf(
        "रोहिणी", "मृगशिरा", "उत्तराफाल्गुनी", "चित्रा", "अनुराधा",
        "उत्तराषाढ़ा", "उत्तराभाद्रपद", "रेवती"
    )
    private val bhumiShubhNakshatras = listOf(
        "रोहिणी", "मृगशिरा", "उत्तराफाल्गुनी", "हस्त", "चित्रा", "स्वाती", "स्वाति",
        "अनुराधा", "उत्तराषाढ़ा", "श्रवण", "धनिष्ठा", "उत्तराभाद्रपद", "रेवती"
    )
    private val vahanShubhNakshatras = listOf(
        "पुष्य", "अश्विनी", "हस्त", "पुनर्वसु", "श्रवण", "रेवती",
        "मृगशिरा", "अनुराधा", "चित्रा", "स्वाती", "स्वाति"
    )
    private val balSanskarShubhNakshatras = listOf(
        "अश्विनी", "मृगशिरा", "पुनर्वसु", "पुष्य", "हस्त", "चित्रा",
        "स्वाती", "स्वाति", "श्रवण", "धनिष्ठा", "शतभिषा", "अनुराधा", "रेवती"
    )
    private val panchakNakshatras = listOf(
        "धनिष्ठा", "शतभिषा", "पूर्वभाद्रपद", "पूर्वाभाद्रपद", "उत्तरभाद्रपद", "उत्तराभाद्रपद", "रेवती"
    )
    private val shubhVaras = listOf("सोमवार", "बुधवार", "गुरुवार", "बृहस्पतिवार", "शुक्रवार")
    private val mondayLikeVaras = listOf("सोमवार", "सोमवासरे", "बुधवार", "बुधवासरे", "गुरुवार", "गुरुवासरे", "बृहस्पति", "शुक्रवार", "शुक्रवासरे")

    private fun containsAny(text: String, keywords: List<String>): Boolean =
        keywords.any { text.contains(it) }

    fun evaluateTodayMuhurat(panchang: PanchangInfo): List<LiveMuhuratEvaluation> {
        val tithi = panchang.tithi
        val vara = panchang.vara
        val nakshatra = panchang.nakshatra
        val karana = panchang.karana
        val month = panchang.lunarMonth
        val ayana = panchang.ayana

        val isAmavasya = tithi.contains("अमावस्या")
        val isRikta = containsAny(tithi, riktaTithis)
        val isBhadra = karana.contains("विष्टि") || karana.contains("भद्रा")
        val isPanchak = containsAny(nakshatra, panchakNakshatras)
        val isAdhikMalmas = month.contains("अधिक") || month.contains("पुरुषोत्तम")
        val isShubhVara = containsAny(vara, mondayLikeVaras) || containsAny(vara, shubhVaras)
        val isUttarayana = ayana.contains("उत्तरायण")

        // 1. विवाह
        val vivahEval = when {
            isAdhikMalmas -> LiveMuhuratEvaluation(
                id = "live_vivah",
                title = "विवाह",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "अधिकमास/मलमास ($month) में विवाह संस्कार वर्ज्य है।"
            )
            isAmavasya || isRikta || isBhadra -> LiveMuhuratEvaluation(
                id = "live_vivah",
                title = "विवाह",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "आज $tithi / $karana होने से विवाह हेतु वर्ज्य; शुद्ध लग्न व योग्य आचार्य से पुष्टि करें।"
            )
            containsAny(month, vivahShubhMonths) && containsAny(nakshatra, vivahShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_vivah",
                title = "विवाह",
                status = MuhuratFavorability.ATYANT_SHUBH,
                reasonHindi = "$month, $tithi, $vara एवं $nakshatra विवाह हेतु अत्यंत शुभ हैं (गुरु-शुक्र उदय अवश्य जांचें)।"
            )
            else -> LiveMuhuratEvaluation(
                id = "live_vivah",
                title = "विवाह",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "आज ($tithi, $nakshatra) सामान्य है; विवाह से पूर्व कुंडली मिलान व गुरु-शुक्र अस्त की जांच करें।"
            )
        }

        // 2. गृह प्रवेश
        val grihaEval = when {
            isAdhikMalmas || isAmavasya || isBhadra || isPanchak -> LiveMuhuratEvaluation(
                id = "live_griha_pravesh",
                title = "गृह प्रवेश",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = buildString {
                    if (isAdhikMalmas) append("मलमास ($month) ")
                    if (isAmavasya) append("अमावस्या ")
                    if (isBhadra) append("भद्रा ($karana) ")
                    if (isPanchak) append("पंचक ($nakshatra) ")
                    append("होने से नूतन गृह प्रवेश वर्ज्य माना गया है।")
                }
            )
            isRikta -> LiveMuhuratEvaluation(
                id = "live_griha_pravesh",
                title = "गृह प्रवेश",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "रिक्ता तिथि ($tithi) में गृह प्रवेश से बचना चाहिए।"
            )
            containsAny(month, grihaShubhMonths) && containsAny(nakshatra, grihaShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_griha_pravesh",
                title = "गृह प्रवेश",
                status = MuhuratFavorability.ATYANT_SHUBH,
                reasonHindi = "$month, $vara, $tithi एवं $nakshatra गृह प्रवेश व वास्तु शांति हेतु अत्यंत शुभ हैं।"
            )
            else -> LiveMuhuratEvaluation(
                id = "live_griha_pravesh",
                title = "गृह प्रवेश",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "आज ($tithi, $nakshatra) सामान्य है; स्थिर लग्न व वास्तु पूजन के साथ ही निर्णय लें।"
            )
        }

        // 3. भूमि पूजन
        val bhumiEval = when {
            isAmavasya || isBhadra || isRikta -> LiveMuhuratEvaluation(
                id = "live_bhumi_pujan",
                title = "भूमि पूजन",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "$tithi / $karana होने से नींव खनन एवं भूमि पूजन वर्ज्य है।"
            )
            isPanchak -> LiveMuhuratEvaluation(
                id = "live_bhumi_pujan",
                title = "भूमि पूजन",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "पंचक नक्षत्र ($nakshatra) में निर्माण आरंभ व छत ढलाई से परहेज करें।"
            )
            containsAny(nakshatra, bhumiShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_bhumi_pujan",
                title = "भूमि पूजन",
                status = MuhuratFavorability.ATYANT_SHUBH,
                reasonHindi = "$vara एवं $nakshatra भूमि पूजन हेतु अत्यंत शुभ हैं; शेषनाग विचार कर ईशान कोण से आरंभ करें।"
            )
            else -> LiveMuhuratEvaluation(
                id = "live_bhumi_pujan",
                title = "भूमि पूजन",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "आज ($vara, $nakshatra) सामान्य है; शेषनाग शयन दिशा व स्थानीय पंडित जी से लग्न जांच लें।"
            )
        }

        // 4. वाहन क्रय
        val vahanEval = when {
            isAmavasya || isBhadra -> LiveMuhuratEvaluation(
                id = "live_vahan_kray",
                title = "वाहन क्रय",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "अमावस्या या भद्रा ($karana) में नया वाहन क्रय टालना शुभ रहता है।"
            )
            isRikta -> LiveMuhuratEvaluation(
                id = "live_vahan_kray",
                title = "वाहन क्रय",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "रिक्ता तिथि ($tithi) मध्यम है; संभव हो तो शुभ तिथि व चौघड़िया चुनें।"
            )
            containsAny(nakshatra, vahanShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_vahan_kray",
                title = "वाहन क्रय",
                status = MuhuratFavorability.ATYANT_SHUBH,
                reasonHindi = "$vara एवं $nakshatra वाहन क्रय व व्यापार आरंभ हेतु अत्यंत शुभ हैं।"
            )
            else -> LiveMuhuratEvaluation(
                id = "live_vahan_kray",
                title = "वाहन क्रय",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "आज ($tithi, $nakshatra) सामान्य है; अमृत/शुभ चौघड़िया में वाहन पूजन सहित क्रय करें।"
            )
        }

        // 5. बाल-संस्कार (नामकरण, अन्नप्राशन, मुंडन)
        val sanskarEval = when {
            isAdhikMalmas || isAmavasya || isBhadra || isRikta -> LiveMuhuratEvaluation(
                id = "live_bal_sanskar",
                title = "बाल-संस्कार",
                status = MuhuratFavorability.VARJYA,
                reasonHindi = "आज ($month, $tithi, $karana) नामकरण/अन्नप्राशन/मुंडन हेतु वर्ज्य माना गया है।"
            )
            isUttarayana && containsAny(nakshatra, balSanskarShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_bal_sanskar",
                title = "बाल-संस्कार",
                status = MuhuratFavorability.ATYANT_SHUBH,
                reasonHindi = "उत्तरायण, $vara एवं $nakshatra नामकरण, अन्नप्राशन व मुंडन संस्कार हेतु अत्यंत शुभ हैं।"
            )
            containsAny(nakshatra, balSanskarShubhNakshatras) && isShubhVara -> LiveMuhuratEvaluation(
                id = "live_bal_sanskar",
                title = "बाल-संस्कार",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "$vara व $nakshatra नामकरण/अन्नप्राशन हेतु अनुकूल हैं; मुंडन संस्कार हेतु उत्तरायण श्रेष्ठ है।"
            )
            else -> LiveMuhuratEvaluation(
                id = "live_bal_sanskar",
                title = "बाल-संस्कार",
                status = MuhuratFavorability.SAMANYA,
                reasonHindi = "आज ($tithi, $nakshatra) सामान्य है; बच्चे की राशि अनुसार शुभ नक्षत्र देखकर संस्कार करें।"
            )
        }

        return listOf(vivahEval, grihaEval, bhumiEval, vahanEval, sanskarEval)
    }

    fun getMuhuratSections(profile: UserProfile = UserProfile()): List<MuhuratSanskarSection> {
        val hasJaneu = profile.hasYajnopavita
        return listOf(
            MuhuratSanskarSection(
                id = "vivah_muhurat",
                numberDevanagari = "१",
                title = "विवाह मुहूर्त एवं संक्षिप्त पूजन विधि",
                subtitle = "शुभ मास, नक्षत्र, गुरु-शुक्र अस्त व मलमास निषेध तथा गणेश-गौरी पूजन मंत्र",
                rules = listOf(
                    "शुभ मास: माघ, फाल्गुन, वैशाख, ज्येष्ठ, आषाढ़ (देवशयनी एकादशी पूर्व) एवं मार्गशीर्ष।",
                    "शुभ नक्षत्र: रोहिणी, मृगशिरा, मघा, उत्तराफाल्गुनी, हस्त, स्वाती, अनुराधा, मूल, उत्तराषाढ़ा, उत्तराभाद्रपद और रेवती।",
                    "निषेध नियम: गुरु अस्त, शुक्र अस्त, मलमास (अधिकमास / खरमास), भद्रा एवं रिक्ता तिथियों (४, ९, १४) तथा चातुर्मास में विवाह वर्ज्य है।",
                    "संक्षिप्त विधि: प्रथम पूज्य श्री गणेश व माता गौरी का स्मरण, शुभ संकल्प, मण्डप पूजन और कुलदेवता-कुलदेवी एवं पितृ आशीर्वाद अनिवार्य रूप से लें।"
                ),
                mantraTitle = "विवाह संकल्प एवं गणेश-गौरी पूजन मंत्र",
                mantraText = "गजाननं भूतगणादिसेवितं कपित्थजम्बूफलचारुभक्षणम्।\n" +
                    "उमासुतं शोकविनाशकारकं नमामि विघ्नेश्वरपादपङ्कजम्॥\n\n" +
                    "हे गौरि शङ्करार्धाङ्गि यथा त्वं शङ्करप्रिया।\n" +
                    "तथा मां कुरु कल्याणि कान्तकान्तां सुदुर्लभाम्॥\n\n" +
                    "संकल्प: श्रीमद्भगवतो महापुरुषस्य विष्णोराज्ञया, अस्मिन् शुभदिने धर्म-अर्थ-काम-सिद्धि-गृहस्थ-कल्याणार्थं श्री गणेश-गौरी-पूजनपूर्वकं विवाह-संस्कारं करिष्ये॥",
                hindiMeaning = "विघ्नहर्ता श्री गणेश के चरणों में प्रणाम कर, माता गौरी से प्रार्थना करते हैं कि जैसे वे भगवान शंकर की अर्द्धांगिनी व परम प्रिया हैं, वैसे ही नवदम्पति का दाम्पत्य जीवन प्रेम, धर्म, सौभाग्य और मंगलमय हो।",
                citationText = "मुहूर्त चिन्तामणि (विवाह प्रकरण) एवं निर्णय सिन्धु (परिच्छेद ३), गीता प्रेस परंपरा।"
            ),
            MuhuratSanskarSection(
                id = "griha_pravesh",
                numberDevanagari = "२",
                title = "गृह प्रवेश मुहूर्त एवं वास्तु शांति",
                subtitle = "शुभ मास, भद्रा व पंचक त्याग नियम तथा मुख्य द्वार कलश व गौ-पूजन मंत्र",
                rules = listOf(
                    "शुभ मास: माघ, फाल्गुन, वैशाख, ज्येष्ठ, कार्तिक एवं मार्गशीर्ष (अपूर्व/नूतन गृह प्रवेश हेतु)।",
                    "शुभ नक्षत्र व वार: रोहिणी, मृगशिरा, उत्तराफाल्गुनी, चित्रा, अनुराधा, उत्तराषाढ़ा, उत्तराभाद्रपद, रेवती एवं सोम, बुध, गुरु, शुक्र वार।",
                    "त्याग नियम: भद्रा (विष्टि करण), पंचक (धनिष्ठा के उत्तरार्ध से रेवती तक), अमावस्या, ग्रहण काल और रिक्ता तिथियाँ गृह प्रवेश में पूर्णतः वर्ज्य हैं।",
                    "संक्षिप्त विधि: मुख्य द्वार पर आम के पत्तों का तोरण, स्वस्तिक चिह्न, जल से भरा मंगल कलश, प्रथम गौ-माता पूजन तथा दाहिने पैर से प्रवेश कर दूध उबालने की सात्त्विक परंपरा निभाएँ।"
                ),
                mantraTitle = "मुख्य द्वार मंगल कलश एवं गौ-पूजन मंत्र",
                mantraText = "कलशस्य मुखे विष्णुः कण्ठे रुद्रः समाश्रितः।\n" +
                    "मूले त्वस्य स्थितो ब्रह्मा मध्ये मातृगणाः स्मृताः॥\n\n" +
                    "गौ पूजन एवं वास्तु शांति प्रार्थना:\n" +
                    "सर्वदेवमये देवि सर्वदेवैरलङ्कृते।\n" +
                    "मातर्ममाभिलषितं सफलं कुरु नन्दिनि॥\n" +
                    "ॐ श्री वास्तुपुरुषाय नमः। ॐ श्री कुलदेवताभ्यो नमः॥",
                hindiMeaning = "मंगल कलश के मुख में विष्णु, कंठ में रुद्र, मूल में ब्रह्मा और मध्य में समस्त मातृगण निवास करते हैं। समस्त देवताओं से अलंकृत हे नन्दिनी गौमाता! हमारे नए घर में सुख, शांति, समृद्धि और शुभता का वास हो।",
                citationText = "मुहूर्त चिन्तामणि (गृहप्रवेश प्रकरण) एवं निर्णय सिन्धु (वास्तुशांति विधि)।"
            ),
            MuhuratSanskarSection(
                id = "bhumi_pujan",
                numberDevanagari = "३",
                title = "भूमि पूजन (नींव खनन) मुहूर्त एवं विधि",
                subtitle = "शेषनाग शयन विचार, ईशान कोण से नींव आरंभ नियम एवं पृथ्वी-शेषनाग मंत्र",
                rules = listOf(
                    "ईशान कोण नियम: नींव खनन व भूमि पूजन सदैव भूखंड के ईशान कोण (उत्तर-पूर्व दिशा) से आरंभ करें; सर्वप्रथम भूमि को प्रणाम कर शिला/ईंट स्थापन करें।",
                    "शेषनाग शयन विचार: मुहूर्त चिन्तामणि अनुसार सूर्य की संक्रान्ति स्थिति के अनुसार शेषनाग (अनन्त) के मुख व पीठ की दिशा देखकर ही खनन दिशा तय की जाती है, ताकि शेषनाग को कष्ट न हो।",
                    "शुभ नक्षत्र व निषेध: रोहिणी, मृगशिरा, उत्तराफाल्गुनी, हस्त, चित्रा, स्वाती, अनुराधा, उत्तराषाढ़ा, श्रवण व रेवती शुभ हैं। अमावस्या, भद्रा, पंचक व रिक्ता तिथियाँ वर्ज्य हैं।"
                ),
                mantraTitle = "पृथ्वी एवं शेषनाग पूजन मंत्र",
                mantraText = (if (hasJaneu) {
                    "ॐ मही द्यौः पृथिवी च न इमं यज्ञं मिमिक्षताम्।\n" +
                        "पिपृतां नो भरीमभिः॥ (ऋग्वेद १.२२.१३)\n\n"
                } else {
                    "मही द्यौः पृथिवी च न इमं यज्ञं मिमिक्षताम्।\n" +
                        "पिपृतां नो भरीमभिः॥\n\n"
                }) +
                    "पृथ्वी एवं शेषनाग (अनन्त) नमन:\n" +
                    "समुद्रवसने देवि पर्वतस्तनमण्डले।\n" +
                    "विष्णुपत्नि नमस्तुभ्यं पादस्पर्शं क्षमस्व मे॥\n" +
                    "नमोऽस्त्वनन्ताय सहस्रमूर्तये सहस्रपादाक्षिशिरोरुबाहवे।\n" +
                    "ॐ श्री भूम्यै नमः। ॐ श्री शेषनागाय नमः॥",
                hindiMeaning = "अति विस्तृत आकाश और पृथ्वी हमारे इस शुभ कार्य को अपने पोषणकारी रसों से परिपूर्ण और सफल करें। समुद्र रूपी वस्त्र और पर्वतों को धारण करने वाली हे भूमि देवी, खनन व चरण-स्पर्श को क्षमा करें तथा सहस्र फनों वाले भगवान शेषनाग हमारे निर्माण की स्थिर रक्षा करें।",
                citationText = "मुहूर्त चिन्तामणि (वास्तु/भूमि प्रकरण), निर्णय सिन्धु एवं ऋग्वेद (मण्डल १, सूक्त २२, मंत्र १३)।"
            ),
            MuhuratSanskarSection(
                id = "vahan_vyapar_muhurat",
                numberDevanagari = "४",
                title = "नया वाहन क्रय एवं व्यापार आरंभ मुहूर्त",
                subtitle = "शुभ नक्षत्र (पुष्य, अश्विनी, हस्त आदि), स्वस्तिक तिलक व वाहन पूजन मंत्र",
                rules = listOf(
                    "शुभ नक्षत्र: पुष्य, अश्विनी, हस्त, पुनर्वसु, श्रवण, रेवती, मृगशिरा, अनुराधा, चित्रा एवं स्वाती।",
                    "शुभ वार व विचार: सोमवार, बुधवार, गुरुवार व शुक्रवार विशेष शुभ हैं; अमावस्या व भद्रा का त्याग करें।",
                    "वाहन पूजन व स्वस्तिक विधि: नए वाहन को स्वच्छ कर रोली/कुमकुम से स्वस्तिक अंकित करें, मौली (रक्षा सूत्र) बाँधें, पुष्पमाला चढ़ाएँ और नींबू-मिश्री अथवा मीठा भोग अर्पित कर यात्रा सुरक्षा की प्रार्थना करें।"
                ),
                mantraTitle = "वाहन पूजन एवं स्वस्तिक तिलक मंत्र",
                mantraText = (if (hasJaneu) {
                    "ॐ स्वस्ति न इन्द्रो वृद्धश्रवाः स्वस्ति नः पूषा विश्ववेदाः।\n" +
                        "स्वस्ति नस्तार्क्ष्यो अरिष्टनेमिः स्वस्ति नो बृहस्पतिर्दधातु॥\n\n"
                } else {
                    "स्वस्ति श्री गणेशाय नमः। स्वस्ति श्री विश्वकर्मणे नमः।\n\n"
                }) +
                    "वाहन व कर्मक्षेत्र रक्षा प्रार्थना:\n" +
                    "ॐ श्री कालभैरवाय नमः। ॐ श्री विश्वकर्मणे नमः।\n" +
                    "गच्छतस्तस्य वाहनस्य रक्षां कुरु सर्वदा।\n" +
                    "निरापदं सदा यात्रा मङ्गलमस्तु सर्वतः॥",
                hindiMeaning = "प्रथम पूज्य श्री गणेश, आदिशिल्पी भगवान विश्वकर्मा और दिशा-रक्षक श्री कालभैरव जी की कृपा से इस नए वाहन/व्यापार पर स्वस्तिक एवं मंगल तिलक सदैव शुभता, लाभ और प्रत्येक यात्रा में पूर्ण सुरक्षा प्रदान करे।",
                citationText = "मुहूर्त चिन्तामणि (यात्रा व क्रय-विक्रय प्रकरण) एवं निर्णय सिन्धु।"
            ),
            MuhuratSanskarSection(
                id = "bal_sanskar_muhurat",
                numberDevanagari = "५",
                title = "बच्चों के प्रमुख संस्कार मुहूर्त (नामकरण, अन्नप्राशन एवं मुंडन/चूड़ाकर्म)",
                subtitle = "११वें/१२वें दिन नामकरण, ६ठे/८वें मास में अन्नप्राशन एवं १ले/३रे/५वें वर्ष में मुंडन",
                rules = listOf(
                    "नामकरण संस्कार: जन्म के ११वें या १२वें दिन (सूतक शुद्धि उपरांत) शुभ वार (सोम, बुध, गुरु, शुक्र) व शुभ नक्षत्र में करें।",
                    "अन्नप्राशन संस्कार: बालक के ६ठे या ८वें मास (सम मास) में तथा बालिका के ५वें, ७वें (या परंपरा अनुसार ६ठे/८वें) मास में शुक्ल पक्ष व शुभ नक्षत्र में प्रथम खीर/सात्त्विक अन्न चखाएँ।",
                    "मुंडन (चूड़ाकर्म) संस्कार: जन्म के १ले, ३रे या ५वें (विषम) वर्ष में उत्तरायण सूर्य और शुभ नक्षत्रों (अश्विनी, मृगशिरा, पुनर्वसु, पुष्य, हस्त, चित्रा, स्वाती, श्रवण, धनिष्ठा, शतभिषा) में संपन्न करें।"
                ),
                mantraTitle = "शिशु दीर्घायु एवं संस्कार आशीर्वाद मंत्र",
                mantraText = "दीर्घायुर्भव कल्याणं सौभाग्यं विद्यां बुद्धिं च लभताम्।\n" +
                    "शुभं भवतु ते नित्यं धर्मशीलः सुखी भव॥\n\n" +
                    "आयुष्मान् भव सौभाग्यं बलमारोग्यमेव च।\n" +
                    "कुलकीर्तिकरो नित्यं सद्बुद्धिः वर्धतां सदा॥\n\n" +
                    "श्री गणेशाय नमः। कुलदेवताभ्यो नमः। कुलदेव्यै नमः॥",
                hindiMeaning = "हे बालक/बालिका! तुम दीर्घायु, स्वस्थ, बलवान, विद्यावान और सद्बुद्धि से युक्त बनो। श्री गणेश, कुलदेवता और कुलदेवी के आशीर्वाद से तुम्हारा जीवन सदैव धर्ममय, मंगलमय और कुल का मान बढ़ाने वाला हो।",
                citationText = "मुहूर्त चिन्तामणि (संस्कार प्रकरण), निर्णय सिन्धु एवं पारस्कर गृह्यसूत्र।"
            )
        )
    }
}
