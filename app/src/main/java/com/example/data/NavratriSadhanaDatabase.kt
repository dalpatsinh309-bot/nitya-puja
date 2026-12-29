package com.example.data

import com.example.util.AstronomicalPanchangEngine
import java.util.Calendar

enum class NavratriType(
    val id: String,
    val title: String,
    val shortChipLabel: String,
    val categoryLabel: String,
    val monthPakshaLabel: String,
    val amantaMonthIndex: Int, // 0=Chaitra, 3=Ashadha, 6=Ashwin, 10=Magha
    val isGupta: Boolean,
    val introduction: String
) {
    CHAITRA(
        id = "chaitra",
        title = "चैत्र नवरात्रि (वासंतिक प्रकट नवरात्रि)",
        shortChipLabel = "चैत्र (प्रकट)",
        categoryLabel = "प्रकट नवरात्रि · नवदुर्गा साधना",
        monthPakshaLabel = "चैत्र मास, शुक्ल पक्ष (प्रतिपदा से नवमी)",
        amantaMonthIndex = 0,
        isGupta = false,
        introduction = "सनातन नववर्ष (विक्रम संवत) के प्रथम दिन से प्रारंभ होने वाली वासंतिक प्रकट नवरात्रि आत्म-शुद्धि, नई ऊर्जा और धर्म-मर्यादा के संकल्प का महापर्व है। इसका समापन प्रभु श्रीराम प्राकट्य (रामनवमी) के साथ होता है।"
    ),
    SHARADIYA(
        id = "sharadiya",
        title = "शारदीय नवरात्रि (महानवरात्रि प्रकट)",
        shortChipLabel = "शारदीय (प्रकट)",
        categoryLabel = "प्रकट नवरात्रि · नवदुर्गा साधना",
        monthPakshaLabel = "आश्विन मास, शुक्ल पक्ष (प्रतिपदा से नवमी)",
        amantaMonthIndex = 6,
        isGupta = false,
        introduction = "शरद ऋतु की इस महानवरात्रि में आदिशक्ति माँ दुर्गा के नौ रूपों की सामूहिक व पारिवारिक आराधना की जाती है। यह असत्य पर सत्य की विजय (विजयादशमी) और शक्ति संचय का प्रमुख लोकपर्व है।"
    ),
    ASHADHA_GUPTA(
        id = "ashadha_gupta",
        title = "आषाढ़ गुप्त नवरात्रि",
        shortChipLabel = "आषाढ़ (गुप्त)",
        categoryLabel = "गुप्त नवरात्रि · दस महाविद्या साधना",
        monthPakshaLabel = "आषाढ़ मास, शुक्ल पक्ष (प्रतिपदा से नवमी)",
        amantaMonthIndex = 3,
        isGupta = true,
        introduction = "वर्षा ऋतु के आगमन पर आषाढ़ शुक्ल पक्ष में साधक एकांत, संयम व गोपनीय भाव से दस महाविद्याओं (काली से कमला तक) की उच्च आध्यात्मिक व रक्षात्मक साधना करते हैं।"
    ),
    MAGHA_GUPTA(
        id = "magha_gupta",
        title = "माघ गुप्त नवरात्रि",
        shortChipLabel = "माघ (गुप्त)",
        categoryLabel = "गुप्त नवरात्रि · दस महाविद्या साधना",
        monthPakshaLabel = "माघ मास, शुक्ल पक्ष (प्रतिपदा से नवमी)",
        amantaMonthIndex = 10,
        isGupta = true,
        introduction = "शिशिर ऋतु के पावन माघ मास में गुप्त रूप से की जाने वाली दस महाविद्याओं की आराधना साधक को मानसिक बल, संकट निवारण, आत्मज्ञान और भगवती की विशेष कृपा प्रदान करती है।"
    )
}

data class NavratriVidhiStep(
    val id: String,
    val title: String,
    val shortSummary: String,
    val detailedSteps: String,
    val mantra: String
) {
    val speechText: String
        get() = "$title. $shortSummary $detailedSteps मुख्य मंत्र: $mantra"
}

data class NavratriDevi(
    val id: String,
    val dayNumber: Int,           // 1..9 (for Navadurga) or 1..9 with two entries on Day 9 (Das Mahavidya)
    val tithiLabel: String,
    val name: String,
    val subtitle: String,
    val isGuptaMahavidya: Boolean,
    val isSpecialHighlight: Boolean = false,
    val dhyanaShloka: String,
    val mainMantra: String,
    val simpleMeaningHindi: String,
    val sankalpPurposePhrase: String
) {
    val speechText: String
        get() = buildString {
            append("$tithiLabel — $name. ")
            if (subtitle.isNotBlank()) append("$subtitle. ")
            append(if (isGuptaMahavidya) "पौराणिक मंत्र एवं ध्यान: " else "शुद्ध पौराणिक ध्यान श्लोक: ")
            append(dhyanaShloka)
            append(" मुख्य जप मंत्र: ")
            append(mainMantra)
            append(". सरल अर्थ: ")
            append(simpleMeaningHindi)
        }
}

data class LiveNavratriDetection(
    val activeNavratriType: NavratriType?,
    val recommendedType: NavratriType,
    val activeTithiDay: Int, // 1..9 clamped for live highlight
    val isExactNavratriWindow: Boolean,
    val currentTithiLabel: String
)

object NavratriSadhanaDatabase {

    val pujaVidhiSteps: List<NavratriVidhiStep> = listOf(
        NavratriVidhiStep(
            id = "vidhi_ghatsthapana",
            title = "१. घटस्थापना (कलश स्थापना विधि)",
            shortSummary = "प्रतिपदा के शुभ मुहूर्त में स्वच्छ ईशान कोण में मिट्टी की वेदी व मंगल कलश की स्थापना करें।",
            detailedSteps = "मिट्टी के पात्र में सप्तधान्य या जौ बोएँ। उस पर ताँबे या मिट्टी का कलश शुद्ध जल, गंगाजल, सुपारी, हल्दी की गाँठ, दूर्वा व सिक्का डालकर रखें। कलश के मुख पर पाँच या सात आम के पत्ते रखकर लाल चुनरी में लिपटा नारियल (जल वाला) स्थापित करें और सर्वप्रथम श्री गणेश व नवग्रह का आवाहन करें।",
            mantra = "ॐ वरुणाय नमः। कलशस्य मुखे विष्णुः कण्ठे रुद्रः समाश्रितः॥"
        ),
        NavratriVidhiStep(
            id = "vidhi_akhand_jyoti",
            title = "२. अखंड ज्योति प्रज्वलन एवं नियम",
            shortSummary = "माँ दुर्गा के दाहिनी ओर (घी) या बाईं ओर (तिल का तेल) नौ दिन तक अखंड दीप जलाएँ।",
            detailedSteps = "दीपक में कलावा (रक्षासूत्र) की लंबी बत्ती डालें ताकि वह पूरे नौ दिन बिना बुझे प्रज्वलित रहे। प्रतिदिन समय पर घी/तेल व सुरक्षा हेतु काँच की चिमनी का ध्यान रखें। यदि भूलवश दीप शांत हो जाए तो क्षमा प्रार्थना कर पुनः प्रज्वलित कर दें — श्रद्धा और भाव ही सर्वप्रधान है।",
            mantra = "शुभं करोति कल्याणमारोग्यं धनसम्पदा। शत्रुबुद्धिविनाशाय दीपज्योतिर्नमोऽस्तु ते॥"
        ),
        NavratriVidhiStep(
            id = "vidhi_kanya_pujan",
            title = "३. कन्या पूजन (कुमारिका पूजन)",
            shortSummary = "अष्टमी या नवमी को २ से १० वर्ष तक की नौ कन्याओं और एक बटुक (बालक) का आदरपूर्वक पूजन करें।",
            detailedSteps = "कन्याओं को स्वच्छ आसन पर बैठाकर उनके चरण धोएँ, कुमकुम-अक्षत से तिलक करें, कलावा बाँधें और सात्त्विक हलवा-पूरी-चना का भोजन कराएँ। अंत में यथाशक्ति फल, वस्त्र या दक्षिणा देकर चरण स्पर्श कर आशीर्वाद लें। कन्याओं को साक्षात माँ आदिशक्ति का स्वरूप माना जाता है।",
            mantra = "ॐ कुमार्यै नमः। या देवी सर्वभूतेषु मातृरूपेण संस्थिता नमस्तस्यै नमो नमः॥"
        ),
        NavratriVidhiStep(
            id = "vidhi_havan",
            title = "४. हवन एवं पूर्णाहुति विधि",
            shortSummary = "नवमी (या अष्टमी) पर देवी के नाम व नवार्ण मंत्र से १०८ आहुतियाँ देकर सात्त्विक पूर्णाहुति करें।",
            detailedSteps = "आम की समिधा, शुद्ध गोघृत, काले तिल, जौ, गुग्गल, लौंग के जोड़े व हवन सामग्री मिलाएँ। गणेश जी, नवग्रह और कुलदेवता की आहुति के बाद 'ॐ ऐं ह्रीं क्लीं चामुण्डायै विच्चे स्वाहा' से आहुति दें। अंत में सूखे नारियल/गोला से पूर्णाहुति करें, आरती करें और परिवार की शांति-समृद्धि व क्षमा प्रार्थना करें।",
            mantra = "ॐ ऐं ह्रीं क्लीं चामुण्डायै विच्चे स्वाहा॥"
        )
    )

    val navadurgaList: List<NavratriDevi> = listOf(
        NavratriDevi(
            id = "navadurga_1_shailaputri",
            dayNumber = 1,
            tithiLabel = "प्रतिपदा (दिन १)",
            name = "माँ शैलपुत्री",
            subtitle = "पर्वतराज हिमालय की पुत्री · मूलाधार चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "वन्दे वाञ्छितलाभाय चन्द्रार्धकृतशेखराम्। वृषारूढां शूलधरां शैलपुत्रीं यशस्विनीम्॥",
            mainMantra = "ॐ देवी शैलपुत्र्यै नमः",
            simpleMeaningHindi = "मनोवांछित फल देने वाली, मस्तक पर अर्धचन्द्र धारण करने वाली, नंदी (वृषभ) पर सवार व त्रिशूल धारिणी यशस्विनी माँ शैलपुत्री को मैं प्रणाम करता हूँ।",
            sankalpPurposePhrase = "नवरात्रि-प्रथमदिवसे माँ-शैलपुत्री-आराधनार्थं स्थिरता-शक्ति-प्राप्तये"
        ),
        NavratriDevi(
            id = "navadurga_2_brahmacharini",
            dayNumber = 2,
            tithiLabel = "द्वितीया (दिन २)",
            name = "माँ ब्रह्मचारिणी",
            subtitle = "तप एवं संयम की स्वरूपा · स्वाधिष्ठान चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "दधाना करपद्माभ्यामक्षमालाकमण्डलू। देवी प्रसीदतु मयि ब्रह्मचारिण्यनुत्तमा॥",
            mainMantra = "ॐ देवी ब्रह्मचारिण्यै नमः",
            simpleMeaningHindi = "अपने कमल समान हाथों में जपमाला और कमण्डलु धारण करने वाली परम श्रेष्ठ तपस्विनी माँ ब्रह्मचारिणी मुझ पर प्रसन्न हों।",
            sankalpPurposePhrase = "नवरात्रि-द्वितीयदिवसे माँ-ब्रह्मचारिणी-कृपया तप-संयम-सद्बुद्धि-प्राप्तये"
        ),
        NavratriDevi(
            id = "navadurga_3_chandraghanta",
            dayNumber = 3,
            tithiLabel = "तृतीया (दिन ३)",
            name = "माँ चन्द्रघण्टा",
            subtitle = "शान्ति, साहस व दिव्य ध्वनि की देवी · मणिपुर चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "पिण्डजप्रवरारूढा चण्डकोपास्त्रकैर्युता। प्रसादं तनुते मह्यं चन्द्रघण्टेति विश्रुता॥",
            mainMantra = "ॐ देवी चन्द्रघण्टायै नमः",
            simpleMeaningHindi = "सिंह पर सवार, मस्तक पर घण्टे के आकार के अर्धचन्द्र वाली तथा समस्त भय दूर करने वाली माँ चन्द्रघण्टा मुझे निर्भयता व अनुग्रह प्रदान करें।",
            sankalpPurposePhrase = "नवरात्रि-तृतीयदिवसे माँ-चन्द्रघण्टा-कृपया निर्भयता-पराक्रम-शान्त्यर्थम्"
        ),
        NavratriDevi(
            id = "navadurga_4_kushmanda",
            dayNumber = 4,
            tithiLabel = "चतुर्थी (दिन ४)",
            name = "माँ कूष्माण्डा",
            subtitle = "सृष्टि की आदि-ऊर्जा व तेज की देवी · अनाहत चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "सुरासम्पूर्णकलशं रुधिराप्लुतमेव च। दधाना हस्तपद्माभ्यां कूष्माण्डा शुभदास्तु मे॥",
            mainMantra = "ॐ देवी कूष्माण्डायै नमः",
            simpleMeaningHindi = "अपनी मंद मुस्कान से ब्रह्माण्ड की रचना करने वाली और हाथों में कलश धारण करने वाली माँ कूष्माण्डा हमारे लिए मंगलकारी व आरोग्यदायी हों।",
            sankalpPurposePhrase = "नवरात्रि-चतुर्थदिवसे माँ-कूष्माण्डा-कृपया आयु-यश-आरोग्य-प्राप्तये"
        ),
        NavratriDevi(
            id = "navadurga_5_skandamata",
            dayNumber = 5,
            tithiLabel = "पञ्चमी (दिन ५)",
            name = "माँ स्कन्दमाता",
            subtitle = "भगवान कार्तिकेय (स्कन्द) की माता · विशुद्ध चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "सिंहासनगता नित्यं पद्माश्रितकरद्वया। शुभदास्तु सदा देवी स्कन्दमाता यशस्विनी॥",
            mainMantra = "ॐ देवी स्कन्दमातायै नमः",
            simpleMeaningHindi = "सिंह के आसन पर विराजमान, हाथों में कमल धारण करने वाली वात्सल्यमयी यशस्विनी माँ स्कन्दमाता हमारे परिवार पर सदा कृपा बरसाएँ।",
            sankalpPurposePhrase = "नवरात्रि-पञ्चमदिवसे माँ-स्कन्दमाता-कृपया संतान-वात्सल्य-मङ्गलार्थम्"
        ),
        NavratriDevi(
            id = "navadurga_6_katyayani",
            dayNumber = 6,
            tithiLabel = "षष्ठी (दिन ६)",
            name = "माँ कात्यायनी",
            subtitle = "महर्षि कात्यायन की पुत्री · आज्ञा चक्र की अधिष्ठात्री",
            isGuptaMahavidya = false,
            dhyanaShloka = "चन्द्रहासोज्ज्वलकरा शार्दूलवरवाहना। कात्यायनी शुभं दद्याद् देवी दानवघातिनी॥",
            mainMantra = "ॐ देवी कात्यायन्यै नमः",
            simpleMeaningHindi = "हाथ में चमकती तलवार धारण करने वाली, सिंहवाहिनी तथा समस्त बाधाओं का नाश करने वाली माँ कात्यायनी हमें शुभ फल प्रदान करें।",
            sankalpPurposePhrase = "नवरात्रि-षष्ठदिवसे माँ-कात्यायनी-कृपया बाधा-निवारण-धर्म-सिध्यर्थम्"
        ),
        NavratriDevi(
            id = "navadurga_7_kalaratri",
            dayNumber = 7,
            tithiLabel = "सप्तमी (दिन ७)",
            name = "माँ कालरात्रि",
            subtitle = "शुभंकरी व दुष्ट-विनाशिनी · सहस्रार चक्र की रक्षिका",
            isGuptaMahavidya = false,
            dhyanaShloka = "एकवेणी जपाकर्णपूरा नग्ना खरास्थिता। लम्बोष्ठी कर्णिकाकर्णी तैलाभ्यक्तशरीरिणी॥",
            mainMantra = "ॐ देवी कालरात्र्यै नमः",
            simpleMeaningHindi = "रात्रि के घोर अन्धकार व समस्त भय, ग्रह-बाधा एवं नकारात्मक शक्तियों का अंत कर भक्तों को सदा शुभ फल देने वाली माँ कालरात्रि को नमन है।",
            sankalpPurposePhrase = "नवरात्रि-सप्तमदिवसे माँ-कालरात्रि-कृपया सर्व-भय-संकट-निवारणार्थम्"
        ),
        NavratriDevi(
            id = "navadurga_8_mahagauri",
            dayNumber = 8,
            tithiLabel = "अष्टमी (दिन ८)",
            name = "माँ महागौरी",
            subtitle = "महाष्टमी विशेष · परम सौम्यता, पवित्रता व शांति की देवी",
            isGuptaMahavidya = false,
            isSpecialHighlight = true,
            dhyanaShloka = "श्वेते वृषे समारूढा श्वेताम्बरधरा शुचिः। महागौरी शुभं दद्यान्महादेवप्रमोददा॥",
            mainMantra = "ॐ देवी महागौर्यै नमः",
            simpleMeaningHindi = "श्वेत वृषभ पर आरूढ़, उज्ज्वल श्वेत वस्त्र धारिणी तथा भगवान महादेव को आनंद देने वाली माँ महागौरी हमें पवित्रता, सुख और शांति प्रदान करें।",
            sankalpPurposePhrase = "महाष्टमी-पर्वणि माँ-महागौरी-कृपया शुद्धि-सुख-शान्ति-सौभाग्यार्थम्"
        ),
        NavratriDevi(
            id = "navadurga_9_siddhidatri",
            dayNumber = 9,
            tithiLabel = "नवमी (दिन ९)",
            name = "माँ सिद्धिदात्री",
            subtitle = "महानवमी विशेष · अष्टसिद्धियों व पूर्ण ज्ञान की दात्री",
            isGuptaMahavidya = false,
            isSpecialHighlight = true,
            dhyanaShloka = "सिद्धगन्धर्वयक्षाद्यैरसुरैरमरैरपि। सेव्यमाना सदा भूयात् सिद्धिदा सिद्धिदायिनी॥",
            mainMantra = "ॐ देवी सिद्धिदात्र्यै नमः",
            simpleMeaningHindi = "सिद्ध, गन्धर्व, यक्ष व देवताओं द्वारा नित्य पूजित, समस्त कार्यों में सफलता व ज्ञान-सिद्धि देने वाली माँ सिद्धिदात्री सदा सहायक रहें।",
            sankalpPurposePhrase = "महानवमी-पर्वणि माँ-सिद्धिदात्री-कृपया सर्वकार्य-सिद्धि-ज्ञान-प्राप्तये"
        )
    )

    val dasMahavidyaList: List<NavratriDevi> = listOf(
        NavratriDevi(
            id = "mahavidya_1_kali",
            dayNumber = 1,
            tithiLabel = "प्रतिपदा (महाविद्या १)",
            name = "माँ काली (महाकाली)",
            subtitle = "आदि महाविद्या · काल व अहंकार के संहार की शक्ति",
            isGuptaMahavidya = true,
            dhyanaShloka = "ॐ क्रीं क्रीं क्रीं ह्रीं ह्रीं हूं हूं दक्षिणे कालिके क्रीं क्रीं क्रीं ह्रीं ह्रीं हूं हूं स्वाहा॥",
            mainMantra = "ॐ क्रीं कालिकायै नमः",
            simpleMeaningHindi = "समस्त अज्ञान, भय और नकारात्मक ऊर्जा का नाश करने वाली आदिशक्ति माँ महाकाली को मेरा प्रणाम है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-प्रथममहाविद्या-माँ-महाकाली-रक्षा-कृपार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_2_tara",
            dayNumber = 2,
            tithiLabel = "द्वितीया (महाविद्या २)",
            name = "माँ तारा (तारिणी)",
            subtitle = "भवसागर से तारने वाली वाणी व ज्ञान की देवी",
            isGuptaMahavidya = true,
            dhyanaShloka = "ॐ ह्रीं स्त्रीं हूं फट्। प्रत्यलीढपदां घोरां मुण्डमालाविभूषिताम्॥",
            mainMantra = "ॐ ह्रीं स्त्रीं हूं फट्",
            simpleMeaningHindi = "कठिन संकटों और भवसागर से सहज पार उतारकर साधक को विवेक और रक्षा प्रदान करने वाली माँ तारा को नमन है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-द्वितीयमहाविद्या-माँ-तारा-विवेक-रक्षार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_3_tripurasundari",
            dayNumber = 3,
            tithiLabel = "तृतीया (महाविद्या ३)",
            name = "माँ त्रिपुरसुंदरी (षोडशी / ललिता)",
            subtitle = "तीनों लोकों में सर्वश्रेष्ठ सौन्दर्य व श्रीविद्या की अधिष्ठात्री",
            isGuptaMahavidya = true,
            dhyanaShloka = "ॐ ऐं ह्रीं श्रीं त्रिपुरसुन्दर्यै नमः। बालार्कयुततेजसं त्रिनयनां रक्ताम्बरालंकृताम्॥",
            mainMantra = "ॐ ऐं ह्रीं श्रीं त्रिपुरसुन्दर्यै नमः",
            simpleMeaningHindi = "परम सौम्य, श्रीविद्या स्वरूपा तथा जीवन में सौन्दर्य, सामंजस्य और पूर्ण समृद्धि प्रदान करने वाली माँ त्रिपुरसुंदरी को प्रणाम है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-तृतीयमहाविद्या-माँ-त्रिपुरसुंदरी-श्रीविद्या-कृपार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_4_bhuvaneshwari",
            dayNumber = 4,
            tithiLabel = "चतुर्थी (महाविद्या ४)",
            name = "माँ भुवनेश्वरी",
            subtitle = "समस्त भुवनों (ब्रह्माण्ड) की अधीश्वरी एवं पोषक शक्ति",
            isGuptaMahavidya = true,
            dhyanaShloka = "उद्यद्दिनद्युतिमिन्दुकिरीटां तुङ्गकुचां नयनत्रययुक्ताम्। स्मेरमुखीं वरदाङ्कुशपाशाभीतिकरां प्रभजे भुवनेशीम्॥",
            mainMantra = "ॐ ह्रीं भुवनेश्वर्यै नमः",
            simpleMeaningHindi = "समस्त लोकों का पालन करने वाली, चंद्रमुकुट धारिणी और वरदान-अभय देने वाली माँ भुवनेश्वरी को सादर नमन है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-चतुर्थमहाविद्या-माँ-भुवनेश्वरी-ऐश्वर्य-शान्त्यर्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_5_chhinnamasta",
            dayNumber = 5,
            tithiLabel = "पञ्चमी (महाविद्या ५)",
            name = "माँ छिन्नमस्ता",
            subtitle = "अहंकार-त्याग और आत्मजागृति की प्रचंड महाविद्या",
            isGuptaMahavidya = true,
            dhyanaShloka = "ॐ श्रीं ह्रीं क्लीं ऐं वज्रवैरोचनीये हूं हूं फट् स्वाहा॥",
            mainMantra = "ॐ श्रीं ह्रीं क्लीं ऐं वज्रवैरोचनीये हूं हूं फट् स्वाहा",
            simpleMeaningHindi = "सीमित अहंकार से ऊपर उठाकर परम चेतना, प्राण-शक्ति और निर्भय आत्मबल जगाने वाली माँ छिन्नमस्ता को नमन है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-पञ्चममहाविद्या-माँ-छिन्नमस्ता-आत्मबल-जागृतये"
        ),
        NavratriDevi(
            id = "mahavidya_6_tripurabhairavi",
            dayNumber = 6,
            tithiLabel = "षष्ठी (महाविद्या ६)",
            name = "माँ त्रिपुरभैरवी",
            subtitle = "तप, तेज और अनुशासन की महाविद्या",
            isGuptaMahavidya = true,
            dhyanaShloka = "उद्यद्भानुसहस्रकान्तिमरुणक्षौमां शिरोमालिकां। रक्तालिप्तपयोधरां जपवटीं विद्यामभीतिं वरम्॥",
            mainMantra = "ॐ ह्रीं भैरवी क्लों ह्रीं स्वाहा",
            simpleMeaningHindi = "सहस्र सूर्यों के समान तेज वाली, जपमाला धारिणी और साधक को अभय व दृढ़ संकल्प देने वाली माँ त्रिपुरभैरवी को प्रणाम है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-षष्ठमहाविद्या-माँ-त्रिपुरभैरवी-तेज-रक्षार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_7_dhumavati",
            dayNumber = 7,
            tithiLabel = "सप्तमी (महाविद्या ७)",
            name = "माँ धूमावती",
            subtitle = "वैराग्य, धैर्य व दरिद्रता-दुःख निवारिणी महाविद्या",
            isGuptaMahavidya = true,
            dhyanaShloka = "ॐ धूं धूं धूमावती ठः ठः। विवर्णा चञ्चला दुष्टा दीर्घा च मलिनाम्बरा॥",
            mainMantra = "ॐ धूं धूं धूमावत्यै नमः",
            simpleMeaningHindi = "समस्त शोक, दरिद्रता, कलह और कठिन प्रारब्ध बाधाओं को हरने वाली ज्येष्ठा स्वरूपा माँ धूमावती को नमन है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-सप्तममहाविद्या-माँ-धूमावती-दुःख-दरिद्रता-निवारणार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_8_bagalamukhi",
            dayNumber = 8,
            tithiLabel = "अष्टमी विशेष (महाविद्या ८)",
            name = "माता बगलामुखी (पीताम्बरा)",
            subtitle = "अष्टमी विशेष · स्तम्भन शक्ति, वाक्-सिद्धि व अचूक रक्षा कवच",
            isGuptaMahavidya = true,
            isSpecialHighlight = true,
            dhyanaShloka = "ॐ ह्लीं बगलामुखि सर्वदुष्टानां वाचं मुखं पदं स्तम्भय जिह्वां कीलय बुद्धिं विनाशय ह्लीं ॐ स्वाहा॥",
            mainMantra = "ॐ ह्लीं बगलामुखि देव्यै नमः",
            simpleMeaningHindi = "पीताम्बर धारिणी माता बगलामुखी (पीताम्बरा) साधक पर आने वाले समस्त अन्याय, शत्रु-बाधा और नकारात्मक वाणी को शांत कर पूर्ण विजय व सुरक्षा देती हैं।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-अष्टमी-विशेष-माता-बगलामुखी-पीताम्बरा-रक्षा-विजय-प्राप्तये"
        ),
        NavratriDevi(
            id = "mahavidya_9_matangi",
            dayNumber = 9,
            tithiLabel = "नवमी (महाविद्या ९)",
            name = "माँ मातंगी",
            subtitle = "कला, संगीत, वाणी और मधुर ज्ञान की अधिष्ठात्री",
            isGuptaMahavidya = true,
            dhyanaShloka = "श्यामाङ्गीं शशिशेखरां त्रिनयनां रत्नसिंहासनस्थिताम्। वेदैर्बाहुदण्डैरसिखेटकपाशाङ्कुशधरां मातङ्गीं नमामि॥",
            mainMantra = "ॐ ह्रीं ऐं श्रीं नमो भगवति उच्छिष्टचाण्डालि मातङ्गि स्वाहा",
            simpleMeaningHindi = "वाणी की मधुरता, कला, संगीत, गृहस्थ सौहार्द और उच्च ज्ञान प्रदान करने वाली माँ मातंगी को सादर नमन है।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-नवममहाविद्या-माँ-मातंगी-वाणी-विद्या-सौहार्दार्थम्"
        ),
        NavratriDevi(
            id = "mahavidya_10_kamala",
            dayNumber = 9,
            tithiLabel = "नवमी (महाविद्या १०)",
            name = "माँ कमला (कमलात्मिका)",
            subtitle = "सात्त्विक समृद्धि, करुणा व ऐश्वर्य की महाविद्या",
            isGuptaMahavidya = true,
            dhyanaShloka = "कान्त्या काञ्चनसन्निभां हिमगिरिप्रख्यैश्चतुर्भिर्गजैः। हस्तोत्क्षिप्तहिरण्मयामृतघटैरासिच्यमानां श्रियम्॥",
            mainMantra = "ॐ श्रीं ह्रीं श्रीं कमले कमलालये प्रसीद प्रसीद श्रीं ह्रीं श्रीं ॐ महालक्ष्म्यै नमः",
            simpleMeaningHindi = "स्वर्ण के समान दिव्य कांति वाली और कमल पर विराजमान माँ कमलात्मिका (महालक्ष्मी) हमारे घर में सात्त्विक सुख, धन व करुणा का वास करें।",
            sankalpPurposePhrase = "गुप्तनवरात्रि-दशममहाविद्या-माँ-कमलात्मिका-सात्त्विक-लक्ष्मी-कृपार्थम्"
        )
    )

    val allDevis: List<NavratriDevi> = navadurgaList + dasMahavidyaList

    fun devisForType(type: NavratriType): List<NavratriDevi> =
        if (type.isGupta) dasMahavidyaList else navadurgaList

    fun findDeviById(id: String?): NavratriDevi? {
        if (id.isNullOrBlank()) return null
        return allDevis.firstOrNull { it.id == id }
    }

    /**
     * Inspects live IST Panchang to detect whether today falls inside one of the 4 Navratris
     * and highlights the corresponding Day 1..9 Devi automatically.
     */
    fun detectLiveNavratriState(
        calendar: Calendar = AstronomicalPanchangEngine.istCalendar()
    ): LiveNavratriDetection {
        val snap = AstronomicalPanchangEngine.compute(calendar)
        val matchedType = if (snap.isShuklaPaksha && snap.tithiNumber in 1..9) {
            NavratriType.entries.firstOrNull { it.amantaMonthIndex == snap.amantaMonthIndex }
        } else {
            null
        }
        val tithiLabelNames = listOf(
            "प्रतिपदा", "द्वितीया", "तृतीया", "चतुर्थी", "पञ्चमी",
            "षष्ठी", "सप्तमी", "अष्टमी", "नवमी", "दशमी",
            "एकादशी", "द्वादशी", "त्रयोदशी", "चतुर्दशी"
        )
        val tithiName = when {
            snap.pakshaTithiIndex < 14 -> tithiLabelNames[snap.pakshaTithiIndex]
            snap.isShuklaPaksha -> "पूर्णिमा"
            else -> "अमावस्या"
        }
        val paksha = if (snap.isShuklaPaksha) "शुक्ल" else "कृष्ण"
        val tithiDay = (snap.pakshaTithiIndex + 1).coerceIn(1, 9)

        val recommended = matchedType ?: when (snap.amantaMonthIndex) {
            0, 1, 2 -> NavratriType.ASHADHA_GUPTA
            3, 4, 5 -> NavratriType.SHARADIYA
            6, 7, 8, 9 -> NavratriType.MAGHA_GUPTA
            else -> NavratriType.CHAITRA
        }

        return LiveNavratriDetection(
            activeNavratriType = matchedType,
            recommendedType = recommended,
            activeTithiDay = tithiDay,
            isExactNavratriWindow = matchedType != null,
            currentTithiLabel = "$paksha $tithiName"
        )
    }
}
