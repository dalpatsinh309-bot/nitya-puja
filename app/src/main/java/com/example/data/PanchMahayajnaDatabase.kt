package com.example.data

import com.example.model.UserProfile

data class GrihasthaRinaItem(
    val id: String,
    val numberDevanagari: String,
    val title: String,
    val briefDescription: String
)

data class PanchaSunaPlace(
    val id: String,
    val numberDevanagari: String,
    val title: String,
    val sanskritName: String,
    val explanation: String
)

data class MahayajnaStep(
    val id: String,
    val numberDevanagari: String,
    val title: String,
    val rinaFulfilled: String,
    val sanskritVerseLines: List<String>,
    val mantraText: String,
    val dailyPracticeVidhi: String,
    val hindiMeaning: String,
    val scriptureReference: String
) {
    val speechText: String
        get() = buildString {
            append(numberDevanagari).append(". ").append(title).append("। ")
            append("ऋण निवारण: ").append(rinaFulfilled).append("। ")
            sanskritVerseLines.forEach { append(it).append(" ") }
            append(mantraText).append("। ")
            append("दैनिक विधि: ").append(dailyPracticeVidhi).append("। ")
            append("सरल अर्थ: ").append(hindiMeaning).append("। ")
            append("संदर्भ: ").append(scriptureReference)
        }
}

object PanchMahayajnaDatabase {

    const val SECTION_TITLE = "गृहस्थ के ५ ऋण एवं दैनिक पंच महायज्ञ विधि"
    const val SECTION_SUBTITLE =
        "मनुस्मृति अध्याय ३ एवं शतपथ ब्राह्मण पर आधारित नित्य गृहस्थ धर्म व पंच-सूना निवारण विधान"
    const val SCRIPTURE_BADGE = "संदर्भ: मनुस्मृति अध्याय ३ (श्लोक ६८–७०) एवं शतपथ ब्राह्मण (काण्ड ११)"

    val coreScriptureLines: List<String> = listOf(
        "पञ्च सूना गृहस्थस्य चुल्ली पेषण्युपस्करः।",
        "कण्डनी चोदकुम्भश्च बध्यते यास्तु वाहयन्॥",
        "तासां क्रमेण सर्वासां निष्कृत्यर्थं महर्षिभिः।",
        "पञ्च कॢप्ता महायज्ञाः प्रत्यहं गृहमेधिनाम्॥",
        "अध्यापनं ब्रह्मयज्ञः पितृयज्ञस्तु तर्पणम्।",
        "होमो दैवो बलिर्भौतो नृयज्ञोऽतिथिपूजनम्॥"
    )

    const val CORE_SCRIPTURE_MEANING =
        "गृहस्थ के घर में पाँच स्थान (चूल्हा, चक्की, झाड़ू, ओखली और जल पात्र) ऐसे होते हैं जहाँ अनजाने में सूक्ष्म जीवों की हिंसा हो सकती है। इनके दोष-निवारण और जन्म से प्राप्त पाँच ऋणों से मुक्ति हेतु महर्षियों ने प्रतिदिन गृहस्थों के लिए पाँच महायज्ञ (ब्रह्मयज्ञ, देवयज्ञ, पितृयज्ञ, भूतयज्ञ एवं नृयज्ञ) का अनिवार्य विधान बताया है।"

    val fiveRinas: List<GrihasthaRinaItem> = listOf(
        GrihasthaRinaItem(
            id = "rina_dev",
            numberDevanagari = "१",
            title = "देव ऋण",
            briefDescription = "सूर्य, वायु, जल, अग्नि, पृथ्वी आदि प्राकृतिक दैवी शक्तियों के उपकारों का ऋण, जो नित्य देव पूजन व धूप-दीप से चुकता है।"
        ),
        GrihasthaRinaItem(
            id = "rina_rishi",
            numberDevanagari = "२",
            title = "ऋषि ऋण",
            briefDescription = "वेद, शास्त्र, ज्ञान और संस्कार प्रदान करने वाले ऋषियों व गुरुओं का ऋण, जो स्वाध्याय, पाठ व गुरु स्मरण से चुकता है।"
        ),
        GrihasthaRinaItem(
            id = "rina_pitru",
            numberDevanagari = "३",
            title = "पितृ ऋण",
            briefDescription = "जन्म, संस्कार, परंपरा और संरक्षण देने वाले माता-पिता व पूर्वजों का ऋण, जो तर्पण, श्राद्ध, दीपदान व सद्कर्म से चुकता है।"
        ),
        GrihasthaRinaItem(
            id = "rina_bhuta",
            numberDevanagari = "४",
            title = "भूत ऋण",
            briefDescription = "पशु, पक्षी, कीट-पतंग और समूची सृष्टि के जीवों के प्रति दायित्व, जो बलिवैश्वदेव / अन्न-अंश अर्पण से चुकता है।"
        ),
        GrihasthaRinaItem(
            id = "rina_manushya",
            numberDevanagari = "५",
            title = "मनुष्य ऋण",
            briefDescription = "समाज, परिवार, अतिथि और जरूरतमंद मानवों का ऋण, जो अतिथि सत्कार, सेवा व अन्न-जल दान से चुकता है।"
        )
    )

    val panchaSunaPlaces: List<PanchaSunaPlace> = listOf(
        PanchaSunaPlace(
            id = "suna_chulha",
            numberDevanagari = "१",
            title = "चूल्हा",
            sanskritName = "चुल्ली",
            explanation = "अग्नि जलाने व भोजन पकाने के समय अनजाने में सूक्ष्म जीवों की क्षति की संभावना।"
        ),
        PanchaSunaPlace(
            id = "suna_chakki",
            numberDevanagari = "२",
            title = "चक्की",
            sanskritName = "पेषणी",
            explanation = "अन्न पीसने या सिल-बट्टे का उपयोग करते समय अनजाने सूक्ष्म जीव हानि।"
        ),
        PanchaSunaPlace(
            id = "suna_jhadu",
            numberDevanagari = "३",
            title = "झाड़ू",
            sanskritName = "उपस्कर / मार्जनी",
            explanation = "घर की स्वच्छता व बुहारी लगाते समय भूमि पर विचरने वाले सूक्ष्म जीवों का आघात।"
        ),
        PanchaSunaPlace(
            id = "suna_okhli",
            numberDevanagari = "४",
            title = "ओखली",
            sanskritName = "उलूखल / कण्डनी",
            explanation = "धान कूटने या मसाला कूटने के समय अनजाने में होने वाला सूक्ष्म जीव दोष।"
        ),
        PanchaSunaPlace(
            id = "suna_jal_patra",
            numberDevanagari = "५",
            title = "जल पात्र",
            sanskritName = "उदकुम्भ",
            explanation = "पानी भरने, छानने व बर्तन रखने के स्थान पर अनजाने सूक्ष्म जलीय जीवों की क्षति।"
        )
    )

    fun getMahayajnaSteps(profile: UserProfile): List<MahayajnaStep> {
        val guruName = profile.effectiveGuruName.ifBlank { "सद्गुरुदेव" }
        val pitruMantra = if (profile.hasYajnopavita) {
            "ॐ पितृभ्यः स्वधायिभ्यः स्वधा नमः। पितामहेभ्यः स्वधायिभ्यः स्वधा नमः। प्रपितामहेभ्यः स्वधायिभ्यः स्वधा नमः॥"
        } else {
            "सरल पौराणिक स्मरण (बिना जनेऊ): श्री गुरुदेव एवं भगवान नारायण के श्रीचरणों को साक्षी मानकर समस्त कुल-पितरों, माता-पिता एवं पूर्वजों को श्रद्धापूर्वक प्रणाम तथा दक्षिण दिशा में दीप अर्पण करता/करती हूँ।"
        }
        val brahmaMantra = if (profile.hasYajnopavita) {
            "ॐ भूर्भुवः स्वः। गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः। तस्मै श्रीगुरवे नमः॥"
        } else {
            "सरल पौराणिक स्वाध्याय स्मरण (बिना जनेऊ): श्री गणेशाय नमः। ॐ नमो भगवते वासुदेवाय नमः। गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः। तस्मै श्रीगुरवे नमः॥"
        }

        return listOf(
            MahayajnaStep(
                id = "mahayajna_1_brahma",
                numberDevanagari = "१",
                title = "ब्रह्मयज्ञ (स्वाध्याय व गुरु स्मरण)",
                rinaFulfilled = "ऋषि ऋण निवारण",
                sanskritVerseLines = listOf(
                    "अध्यापनं ब्रह्मयज्ञः स्वाध्यायः सत्यभाषणम्।",
                    "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः॥"
                ),
                mantraText = brahmaMantra,
                dailyPracticeVidhi = "प्रतिदिन कम से कम ५–१० मिनट किसी सद्ग्रंथ (श्रीमद्भगवद्गीता, श्रीरामचरितमानस, उपनिषद या संतवाणी) का पाठ/स्वाध्याय करें और अपने सद्गुरुदेव ($guruName) व प्राचीन ऋषियों का श्रद्धापूर्वक स्मरण करें। बच्चों को अच्छे संस्कार और ज्ञान सिखाना भी ब्रह्मयज्ञ है।",
                hindiMeaning = "नित्य वेद-शास्त्र का स्वाध्याय, सद्गुरु का वंदन और ज्ञान का विस्तार ही ब्रह्मयज्ञ है, जिससे ऋषि ऋण शांत होता है और बुद्धि सात्त्विक बनी रहती है।",
                scriptureReference = "मनुस्मृति ३.७० एवं शतपथ ब्राह्मण ११.५.६"
            ),
            MahayajnaStep(
                id = "mahayajna_2_deva",
                numberDevanagari = "२",
                title = "देवयज्ञ (नित्य देव पूजन व धूप-दीप)",
                rinaFulfilled = "देव ऋण निवारण",
                sanskritVerseLines = listOf(
                    "शुभं करोति कल्याणमारोग्यं धनसंपदः।",
                    "शत्रुबुद्धिविनाशाय दीपज्योतिर्नमोऽस्तु ते॥"
                ),
                mantraText = "ॐ इष्टदेवतायै नमः। ॐ कुलदेवतायै नमः। ॐ सूर्याय नमः। धूपं दीपं समर्पयामि॥",
                dailyPracticeVidhi = "प्रातः व सायं घर के मंदिर में स्वच्छ भाव से धूप-दीप प्रज्वलित कर कुलदेवता (${profile.kuladevata}), कुलदेवी (${profile.kuladevi}), इष्टदेव (${profile.ishtaDev}) और पंचदेवों का पूजन करें। संभव हो तो घर में सात्त्विक घी या गुग्गुल की आहुति/धूप अर्पित करें।",
                hindiMeaning = "शुद्ध भाव से देवताओं का नित्य पूजन, दीपक और सुगंधित धूप/हवन अर्पण देवयज्ञ है, जिससे वातावरण पवित्र रहता है और देव ऋण से मुक्ति मिलती है।",
                scriptureReference = "मनुस्मृति ३.७० एवं शतपथ ब्राह्मण"
            ),
            MahayajnaStep(
                id = "mahayajna_3_pitru",
                numberDevanagari = "३",
                title = "पितृयज्ञ (तर्पण व सायं पितृ दीपदान)",
                rinaFulfilled = "पितृ ऋण निवारण",
                sanskritVerseLines = listOf(
                    "आयुः प्रजां धनं विद्यां स्वर्गं मोक्षं सुखानि च।",
                    "प्रयच्छन्तु तथा राज्यं पितरः प्रीतिमानसाः॥"
                ),
                mantraText = pitruMantra,
                dailyPracticeVidhi = "प्रातः नित्य पूजा में माता-पिता व पूर्वजों को प्रणाम कर जल-तर्पण का स्मरण करें तथा प्रतिदिन सायंकाल (प्रदोष काल) में घर की दक्षिण दिशा में तिल या सरसों के तेल का एक शुद्ध दीपक पितरों के निमित्त जलाएँ। जीवित माता-पिता की सेवा ही सर्वोत्तम प्रत्यक्ष पितृयज्ञ है।",
                hindiMeaning = "प्रसन्न मन वाले पितृगण संतान को दीर्घायु, संतति, सद्बुद्धि, सुख और कल्याण का आशीर्वाद देते हैं। नित्य स्मरण, तर्पण व सायं दक्षिण दीपदान से पितृ ऋण शांत होता है।",
                scriptureReference = "मनुस्मृति ३.७०, गरुड़ पुराण एवं मत्स्य पुराण"
            ),
            MahayajnaStep(
                id = "mahayajna_4_bhuta",
                numberDevanagari = "४",
                title = "भूतयज्ञ / बलिवैश्वदेव (पशु-पक्षी अन्न अर्पण)",
                rinaFulfilled = "भूत ऋण निवारण",
                sanskritVerseLines = listOf(
                    "वैश्वदेवेन विधिना अन्नं दद्याच्च सर्वदा।",
                    "श्वभ्यश्च पतितेभ्यश्च श्वपचेभ्यश्च वायसेभ्यः॥"
                ),
                mantraText = "ॐ सर्वेभ्यो भूतेभ्यः स्वस्ति। गोभ्यो नमः। काक-श्वान-पिपीलिकादिभ्यः इदमन्नं समर्पयामि॥",
                dailyPracticeVidhi = "घर में भोजन बन जाने पर स्वयं खाने से पहले पहला सात्त्विक अंश (गोग्रास) गाय को, तथा यथाशक्ति अंश कुत्ते, कौए, पक्षियों (छत/आँगन पर अन्न-जल पात्र) और चींटियों (आटा/शक्कर) को प्रेमपूर्वक अर्पित करें। यही पंच-सूना पाप निवारण का सबसे सरल दैनिक उपाय है।",
                hindiMeaning = "स्वयं भोजन करने से पूर्व मूक पशु-पक्षियों और सूक्ष्म जीवों को अन्न-जल देना भूतयज्ञ (बलिवैश्वदेव) है। इससे घर के पाँच स्थानों से होने वाले अनजाने पाप शांत होते हैं।",
                scriptureReference = "मनुस्मृति ३.७०, ३.८४–९२ एवं शतपथ ब्राह्मण"
            ),
            MahayajnaStep(
                id = "mahayajna_5_nriyajna",
                numberDevanagari = "५",
                title = "नृयज्ञ / अतिथियज्ञ (अतिथि व जरूरतमंद सेवा)",
                rinaFulfilled = "मनुष्य ऋण निवारण",
                sanskritVerseLines = listOf(
                    "मातृदेवो भव। पितृदेवो भव। आचार्यदेवो भव। अतिथिदेवो भव॥",
                    "अतिथिर्यस्य भग्नाशो गृहात्प्रतिनिवर्तते। स तस्मै दुष्कृतं दत्त्वा पुण्यमादाय गच्छति॥"
                ),
                mantraText = "ॐ सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः। सर्वे भद्राणि पश्यन्तु मा कश्चिद्दुःखभाग्भवेत्॥",
                dailyPracticeVidhi = "घर पर आए किसी भी अतिथि, बुजुर्ग, पथिक या जरूरतमंद को सर्वप्रथम सम्मानपूर्वक आसन, स्वच्छ जल और मीठे शब्दों के साथ यथाशक्ति सात्त्विक भोजन अर्पित करें। किसी भूखे को अन्न व प्यासे को जल देना साक्षात् नारायण सेवा है।",
                hindiMeaning = "अतिथि को देवता मानकर प्रेम व सम्मान से जल-भोजन देना नृयज्ञ (अतिथियज्ञ) है। जहाँ अतिथि प्रसन्न होकर लौटते हैं, वहाँ पुण्य और गृह-शांति स्वतः बढ़ती है।",
                scriptureReference = "तैत्तिरीय उपनिषद १.११.२ एवं मनुस्मृति ३.७०, ३.१००"
            )
        )
    }

    fun getFullSpeechText(profile: UserProfile): String = buildString {
        append(SECTION_TITLE).append("। ").append(SCRIPTURE_BADGE).append("। ")
        coreScriptureLines.forEach { append(it).append(" ") }
        append(CORE_SCRIPTURE_MEANING).append(" ")
        append("गृहस्थ के पाँच ऋण: ")
        fiveRinas.forEach { append(it.title).append(", ") }
        append("। घर के पाँच पंच-सूना स्थान: ")
        panchaSunaPlaces.forEach { append(it.title).append(", ") }
        append("। अब दैनिक पाँच महायज्ञ विधि सुनें: ")
        getMahayajnaSteps(profile).forEach {
            append(it.speechText).append("। ")
        }
    }
}
