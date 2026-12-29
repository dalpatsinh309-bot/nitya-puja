package com.example.data

data class GrahaShantiKathaEntry(
    val id: String,
    val numberDevanagari: String,
    val title: String,
    val scriptureShort: String,
    val grahaTags: List<String>,
    val grahaAndWishSummary: String,
    val idealTiming: String,
    val conciseBenefitDetail: String,
    val citationText: String
) {
    val speechText: String
        get() = buildString {
            append(numberDevanagari).append(". ").append(title).append("। ")
            append("ग्रंथ: ").append(scriptureShort).append("। ")
            append("ग्रह शांति एवं कामना: ").append(grahaAndWishSummary).append("। ")
            append("उपयुक्त समय: ").append(idealTiming).append("। ")
            append(conciseBenefitDetail).append("। ")
            append("शास्त्र संदर्भ: ").append(citationText)
        }
}

object GrahaShantiKathaDatabase {

    const val SECTION_TITLE =
        "ग्रह शांति एवं कामना अनुसार पौराणिक कथा मार्गदर्शिका"

    const val SECTION_SUBTITLE =
        "स्पष्ट तालिका एवं विस्तृत कार्ड रूप में ८ प्रामाणिक कथाओं और पाठों का विवरण, उपयुक्त समय और गीता प्रेस शास्त्र-संदर्भ"

    val grahaFilterOptions: List<String> = listOf(
        "सभी (८)",
        "सूर्य",
        "चंद्र",
        "मंगल",
        "बुध",
        "बृहस्पति",
        "शनि",
        "राहु",
        "केतु"
    )

    val allEntries: List<GrahaShantiKathaEntry> = listOf(
        GrahaShantiKathaEntry(
            id = "satyanarayan_katha",
            numberDevanagari = "१",
            title = "श्री सत्यनारायण व्रत कथा",
            scriptureShort = "स्कन्द पुराण - रेवाखण्ड",
            grahaTags = listOf("बृहस्पति", "चंद्र"),
            grahaAndWishSummary = "बृहस्पति व चंद्र शांति, गृह प्रवेश, विवाह व सुख-समृद्धि हेतु",
            idealTiming = "पूर्णिमा, एकादशी व शुभ अवसरों पर",
            conciseBenefitDetail = "सत्य के संकल्प सहित श्रीहरि नारायण की पूजा व सवाया आटे के चूरमे का नैवेद्य अर्पित कर परिवार सहित कथा श्रवण करने से मन की शांति, सद्बुद्धि और गृह-सौभाग्य में वृद्धि होती है।",
            citationText = "स्कन्द पुराण (रेवाखण्ड), श्री सत्यनारायण व्रत कथा, गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "bhagavat_gajendra_moksha",
            numberDevanagari = "२",
            title = "श्रीमद्भागवत कथा एवं गजेन्द्र मोक्ष पाठ",
            scriptureShort = "श्रीमद्भागवत महापुराण",
            grahaTags = listOf("राहु", "केतु"),
            grahaAndWishSummary = "पितृ दोष, राहु-केतु शांति व पूर्वजों की सद्गति हेतु",
            idealTiming = "पितृ पक्ष व शुभ मास में",
            conciseBenefitDetail = "श्रद्धापूर्वक श्रीमद्भागवत सप्ताह श्रवण अथवा अष्टम स्कंध के गजेन्द्र मोक्ष स्तोत्र का नित्य पाठ पूर्वजों की तृप्ति, कठिन संकटों से मुक्ति और आध्यात्मिक शांति के लिए परम फलदायी माना गया है।",
            citationText = "श्रीमद्भागवत महापुराण (अष्टम स्कंध — गजेन्द्र मोक्ष एवं सप्तम दिन कथा परंपरा), गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "shiv_puran_rudrabhishek",
            numberDevanagari = "३",
            title = "श्री शिव महापुराण कथा एवं रुद्राभिषेक",
            scriptureShort = "शिव पुराण व रुद्राष्टाध्यायी",
            grahaTags = listOf("चंद्र", "शनि", "राहु"),
            grahaAndWishSummary = "चंद्र, शनि व राहु शांति तथा आरोग्य हेतु",
            idealTiming = "श्रावण मास, प्रदोष व सोमवार",
            conciseBenefitDetail = "भगवान साम्बसदाशिव पर शुद्ध जल, दूध या गन्ने के रस से रुद्राभिषेक एवं शिव महापुराण श्रवण मानसिक स्थिरता, उत्तम स्वास्थ्य, दीर्घायु और ग्रह-पीड़ा की शांति में सहायक होता है।",
            citationText = "श्री शिव महापुराण एवं शुक्ल यजुर्वेदीय रुद्राष्टाध्यायी, गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "durga_saptashati",
            numberDevanagari = "४",
            title = "श्री दुर्गा सप्तशती पाठ",
            scriptureShort = "मार्कण्डेय पुराण",
            grahaTags = listOf("राहु", "मंगल", "शनि"),
            grahaAndWishSummary = "राहु, मंगल व शनि शांति तथा अभय प्राप्ति हेतु",
            idealTiming = "नवरात्रि, अष्टमी व नवमी",
            conciseBenefitDetail = "कवच, अर्गला, कीलक सहित तेरह अध्यायों का श्रद्धापूर्ण पाठ अथवा क्षमा-प्रार्थना सहित संक्षिप्त नवार्ण-स्तुति जीवन में आत्मविश्वास, अभय, धर्म-बल और पारिवारिक सुरक्षा प्रदान करती है।",
            citationText = "श्रीदुर्गासप्तशती (मार्कण्डेय पुराणान्तर्गत), गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "ramcharitmanas_sunderkand",
            numberDevanagari = "५",
            title = "श्री रामचरितमानस एवं सुंदरकाण्ड पाठ",
            scriptureShort = "श्रीरामचरितमानस",
            grahaTags = listOf("शनि", "मंगल"),
            grahaAndWishSummary = "शनि की साढ़ेसाती/ढैया व मंगल शांति तथा संकट मुक्ति हेतु",
            idealTiming = "मंगलवार, शनिवार, रामनवमी व हनुमान जयंती",
            conciseBenefitDetail = "श्री हनुमान जी एवं प्रभु श्री राम के पावन चरित्र का पाठ संकटों के निवारण, धैर्य, साहस और शनि की साढ़ेसाती/ढैया के समय मानसिक संबल हेतु अत्यंत प्रसिद्ध और सात्त्विक उपाय है।",
            citationText = "गोस्वामी तुलसीदास कृत श्रीरामचरितमानस (सुंदरकाण्ड), गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "harivansh_santan_gopal",
            numberDevanagari = "६",
            title = "श्री हरिवंश पुराण कथा एवं संतान गोपाल पाठ",
            scriptureShort = "महाभारत खिलभाग - हरिवंश पुराण",
            grahaTags = listOf("बृहस्पति"),
            grahaAndWishSummary = "गुरु बल, संतान सुख व वंश वृद्धि हेतु",
            idealTiming = "पुत्रदा एकादशी व जन्माष्टमी",
            conciseBenefitDetail = "शुद्ध सात्त्विक आचरण के साथ बालकृष्ण स्वरूप का ध्यान, श्री हरिवंश पुराण श्रवण और संतान गोपाल स्तोत्र का पाठ गुरु ग्रह की अनुकूलता, वंश-कल्याण और सद्गुणी संतान की कामना हेतु किया जाता है।",
            citationText = "महाभारत खिलभाग (श्री हरिवंश पुराण) एवं संतान गोपाल स्तोत्र, गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "aditya_hridaya_surya",
            numberDevanagari = "७",
            title = "आदित्य हृदय स्तोत्र एवं सूर्य कथा",
            scriptureShort = "वाल्मीकि रामायण व भविष्य पुराण",
            grahaTags = listOf("सूर्य"),
            grahaAndWishSummary = "सूर्य ग्रह शांति, आरोग्य व तेज हेतु",
            idealTiming = "रविवार, मकर संक्रांति व रथ सप्तमी",
            conciseBenefitDetail = "प्रातः सूर्य को तांबे के लोटे से जल अर्घ्य देकर महर्षि अगस्त्य द्वारा प्रभु श्री राम को प्रदत्त आदित्य हृदय स्तोत्र का पाठ करने से तेज, आत्मबल, नेत्र-स्वास्थ्य और कार्यक्षेत्र में सम्मान बढ़ता है।",
            citationText = "श्रीमद्वाल्मीकि रामायण (युद्धकाण्ड, सर्ग १०५) एवं भविष्य पुराण, गीता प्रेस गोरखपुर।"
        ),
        GrahaShantiKathaEntry(
            id = "ganesh_puran_chaturthi",
            numberDevanagari = "८",
            title = "श्री गणेश पुराण एवं चतुर्थी व्रत कथा",
            scriptureShort = "श्री गणेश पुराण",
            grahaTags = listOf("बुध", "केतु"),
            grahaAndWishSummary = "बुध व केतु शांति, विद्या व विघ्न निवारण हेतु",
            idealTiming = "संकष्टी चतुर्थी व बुधवार",
            conciseBenefitDetail = "विघ्नहर्ता श्री गणेश जी को दूर्वा व मोदक अर्पित कर चतुर्थी व्रत कथा व गणेश पुराण का पाठ करने से शिक्षा में एकाग्रता, विवेक, वाणी की मधुरता और कार्यों के विघ्नों की शांति होती है।",
            citationText = "श्री गणेश पुराण एवं संकष्टी चतुर्थी व्रत कथा, गीता प्रेस गोरखपुर।"
        )
    )

    fun getFullSpeechText(): String = buildString {
        append(SECTION_TITLE).append("। ")
        append(SECTION_SUBTITLE).append("। ")
        allEntries.forEach { append(it.speechText).append("। ") }
    }
}
