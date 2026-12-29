package com.example.data

import com.example.model.UserProfile

data class SandhyaSamapanStep(
    val id: String,
    val number: Int,
    val stepBadge: String,
    val titleHindi: String,
    val titleShort: String,
    val vastuDirection: String? = null,
    val instruction: String,
    val sanskritLines: List<String>,
    val hindiMeaning: String,
    val scripturalReference: String,
    val isClosingSequence: Boolean = false
) {
    /**
     * Full Devanagari speech text formatted with proper danda pauses (।, ॥)
     * for clear, loud Hindi TTS (hi-IN) recitation of both the Sanskrit shloka
     * and its Hindi meaning.
     */
    fun buildSpeechText(profile: UserProfile): String = buildString {
        append(titleHindi)
        append("। ")
        if (!vastuDirection.isNullOrBlank()) {
            append("वास्तु दिशा: ")
            append(vastuDirection)
            append("। ")
        }
        append(resolveInstruction(profile))
        append("॥ ")
        sanskritLines.forEach { line ->
            append(line.trim())
            append(" ")
        }
        append("॥ सरल हिंदी अर्थ: ")
        append(hindiMeaning)
        append("॥")
    }

    fun resolveInstruction(profile: UserProfile): String {
        val relMode = profile.effectiveRelationshipMode
        return when (id) {
            "sandhya_1_tulsi_deepdaan" -> {
                "$instruction " +
                    "प्रभु श्रीराम, भगवान सूर्यनारायण, कुलदेवता (${profile.kuladevata}), कुलदेवी (${profile.kuladevi}) एवं माता पीताम्बरा आदिशक्ति का सात्त्विक स्मरण करते हुए दीप अर्पित करें।"
            }
            "sandhya_2_pitru_deepdaan" -> {
                val dynamicVerse = PujaContentRepository.buildDynamicPitruVandanaShloka(profile).joinToString(" ")
                val modeLine = when (relMode) {
                    com.example.model.FamilyRelationshipMode.SELF_YAJAMAN ->
                        "स्वयं / यजमान भाव से पितामह, ज्येष्ठतात, पिता, धर्मपत्नी एवं समस्त कुल-पूर्वजों व सती-वीरांगनाओं का स्मरण करें।"
                    com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI ->
                        "धर्मपत्नी / गृहलक्ष्मी भाव से आर्यश्वशुर, ज्येष्ठश्वशुर, श्वशुर, पूज्या सास व सती-वीरांगनाओं का स्मरण करें।"
                    com.example.model.FamilyRelationshipMode.SON ->
                        "पुत्र भाव से प्रपितामह, ज्येष्ठपितामह, पितामह, पूज्या माता एवं सती-वीरांगनाओं का स्मरण करें।"
                    com.example.model.FamilyRelationshipMode.DAUGHTER ->
                        "पुत्री भाव से प्रपितामह, ज्येष्ठपितामह, पितामह, पूज्या माता एवं सती-वीरांगनाओं का स्मरण करें।"
                    com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER ->
                        "छोटे भाई भाव से पितामह, ज्येष्ठतात, पिता, भ्रातृजाया (भाभी) एवं सती-वीरांगनाओं का स्मरण करें।"
                }
                "$instruction $modeLine ($dynamicVerse)"
            }
            "sandhya_4_mukhya_dwar" -> {
                "$instruction " +
                    "आपके मुख्य द्वार की रक्षा हेतु कुलदेवता: ${profile.kuladevata}, " +
                    "कुलदेवी: ${profile.kuladevi} एवं इष्टदेव: ${profile.ishtaDev} का श्रद्धापूर्वक स्मरण करें।"
            }
            "samapan_6_phal_samarpan" -> {
                "$instruction " +
                    "(सद्गुरुदेव: ${profile.effectiveGuruName} | इष्टदेव: ${profile.ishtaDev} | " +
                    "कुलदेवता: ${profile.kuladevata} | कुलदेवी: ${profile.kuladevi} | समस्त पितृगण)"
            }
            else -> instruction
        }
    }

    fun dynamicDeityBadge(profile: UserProfile): String? {
        return when (id) {
            "sandhya_4_mukhya_dwar" ->
                "द्वार रक्षा स्मरण: कुलदेवता ${profile.kuladevata} · कुलदेवी ${profile.kuladevi} · इष्टदेव ${profile.ishtaDev}"
            "samapan_6_phal_samarpan" ->
                "फल समर्पण: गुरुदेव ${profile.effectiveGuruName} · इष्टदेव ${profile.ishtaDev} · कुलदेवता ${profile.kuladevata} · कुलदेवी ${profile.kuladevi} · पितृगण"
            else -> null
        }
    }
}

/**
 * Single source of truth for:
 * PART 1: Sandhya Puja & Deepdaan Vidhi (4 steps)
 * PART 2: Mandatory Puja Samapan Closing Sequence (6 exact sequential steps for ALL pujas)
 */
object SandhyaAndSamapanDatabase {

    val sandhyaPujaSteps: List<SandhyaSamapanStep> = listOf(
        SandhyaSamapanStep(
            id = "sandhya_1_tulsi_deepdaan",
            number = 1,
            stepBadge = "संध्या १",
            titleHindi = "तुलसी माता पूजन एवं दीपदान",
            titleShort = "तुलसी दीपदान",
            vastuDirection = "तुलसी को उत्तर, उत्तर-पूर्व (ईशान कोण) या पूर्व दिशा में रखें। सायंकाल दीप प्रज्वलित करते समय पूर्व या उत्तर की ओर मुख रखें।",
            instruction = "सायंकाल तुलसी माता के समक्ष शुद्ध घी या तिल के तेल का दीपक प्रज्वलित करें और श्रद्धापूर्वक प्रणाम करते हुए यह मंत्र बोलें:",
            sanskritLines = listOf(
                "वृन्दायै तुलसीदेव्यै प्रियायै केशवस्य च।",
                "विष्णुभक्तिप्रदे देवि सत्यवत्यै नमो नमः॥",
                "शुभं करोति कल्याणमारोग्यं धनसंपदः।",
                "शत्रुबुद्धिविनाशाय दीपज्योतिर्नमोऽस्तु ते॥"
            ),
            hindiMeaning = "भगवान केशव की प्रिय, विष्णु भक्ति देने वाली देवी तुलसी को नमस्कार है। शुभ, कल्याण, आरोग्य और धन देने वाली दीपक की ज्योति को प्रणाम है।",
            scripturalReference = "पद्म पुराण एवं गरुड़ पुराण",
            isClosingSequence = false
        ),
        SandhyaSamapanStep(
            id = "sandhya_2_pitru_deepdaan",
            number = 2,
            stepBadge = "संध्या २",
            titleHindi = "पितृ देव दीपदान (सायंकालीन पितृ दीप)",
            titleShort = "पितृ दीपदान",
            vastuDirection = "प्रदोष काल (सायंकाल) में पितरों के निमित्त दीपक दक्षिण दिशा में रखें और बत्ती का मुख दक्षिण की ओर रहे। तिल या सरसों के तेल का उपयोग करें।",
            instruction = "प्रदोष काल में दक्षिण दिशा की ओर मुख करके पितरों एवं सती-वीरांगनाओं के निमित्त तिल या सरसों के तेल का दीपक प्रज्वलित करें और स्मरण करें:",
            sanskritLines = listOf(
                "ॐ पितृभ्यः स्वधायिभ्यः स्वधा नमः।",
                "पितामहेभ्यः स्वधायिभ्यः स्वधा नमः।",
                "प्रपितामहेभ्यः स्वधायिभ्यः स्वधा नमः।",
                "अक्षन्नमीमदन्त ह्यवप्रिया अधूषत।",
                "धर्ममर्यादारक्षार्थं जौहरव्रतधारिणीः।",
                "सतीवीराङ्गनाः सर्वाः प्रणमामि पुनः पुनः॥"
            ),
            hindiMeaning = "हमारे पिता, पितामह और प्रपितामह (समस्त पितृगण) एवं धर्ममर्यादा रक्षिका पूज्य सती-वीरांगनाएँ इस दीप प्रकाश से तृप्त हों और हमें शुभ आशीर्वाद प्रदान करें।",
            scripturalReference = "पद्म पुराण एवं गरुड़ पुराण",
            isClosingSequence = false
        ),
        SandhyaSamapanStep(
            id = "sandhya_3_dhup_deep_bhraman",
            number = 3,
            stepBadge = "संध्या ३",
            titleHindi = "धूप-दीप भ्रमण (संपूर्ण गृह एवं अष्ट दिशा रक्षा)",
            titleShort = "धूप-दीप भ्रमण",
            vastuDirection = "पूर्व, आग्नेय, दक्षिण, नैऋत्य, पश्चिम, वायव्य, उत्तर एवं ईशान — आठों दिशाओं में क्रमशः धूप-दीप दिखाएं।",
            instruction = "घर के प्रत्येक कक्ष में भ्रमण करते हुए सभी आठों दिशाओं में धूप-दीप दिखाएं और यह मंत्र बोलें:",
            sanskritLines = listOf(
                "वनस्पतिरसोद्भूतो गन्धाढ्यो गन्ध उत्तमः।",
                "आघ्रेयः सर्वदेवानां धूपोऽयं प्रतिगृह्यताम्॥",
                "पूर्वे रक्षतु वाराहः, आग्नेय्यां गरुडध्वजः।",
                "दक्षिणे पद्मनाभस्तु, नैऋत्यां मधुसूदनः॥",
                "पश्चिमे चैव गोविन्दो, वायव्यां तु जनार्दनः।",
                "उत्तरे श्रीपतिः पातु, ऐशान्यां तु महेश्वरः॥"
            ),
            hindiMeaning = "श्रेष्ठ सुगंध वाला यह धूप सभी देवताओं को प्रिय है। पूर्व में वाराह, आग्नेय में गरुडध्वज, दक्षिण में पद्मनाभ, नैऋत्य में मधुसूदन, पश्चिम में गोविंद, वायव्य में जनार्दन, उत्तर में श्रीपति और ईशान कोण में महेश्वर हमारी रक्षा करें।",
            scripturalReference = "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ",
            isClosingSequence = false
        ),
        SandhyaSamapanStep(
            id = "sandhya_4_mukhya_dwar_raksha",
            number = 4,
            stepBadge = "संध्या ४",
            titleHindi = "मुख्य द्वार रक्षा मंत्र एवं द्वारपाल प्रार्थना",
            titleShort = "मुख्य द्वार रक्षा",
            vastuDirection = "घर के मुख्य प्रवेश द्वार के दोनों ओर पवित्र जल का छिड़काव करें।",
            instruction = "मुख्य द्वार के दोनों ओर जल छिड़कें और द्वारपाल देवताओं (श्री गणेश, माता लक्ष्मी, भैरव एवं क्षेत्रपाल) से रक्षा प्रार्थना करें:",
            sanskritLines = listOf(
                "ॐ द्वारपालाय नमः। ॐ क्षेत्रपालाय नमः।",
                "गणाधिप नमस्तुभ्यं सर्वविघ्नप्रणाशन।",
                "रक्ष रक्ष महाबाहो द्वारं मे सर्वदा शुभम्॥",
                "नमो भगवते रुद्राय क्षेत्रपालाय शूलिने।",
                "रक्ष मे सकलं गेहं सपरिवारं नमोऽस्तु ते॥"
            ),
            hindiMeaning = "हे विघ्नहर्ता गणेश और त्रिशूलधारी क्षेत्रपाल भैरव! आप मेरे घर के इस मुख्य द्वार और मेरे पूरे परिवार की सदैव रक्षा करें।",
            scripturalReference = "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ",
            isClosingSequence = false
        )
    ).mapIndexed { index, step ->
        if (index == 3) step.copy(id = "sandhya_4_mukhya_dwar") else step
    }

    val pujaSamapanSteps: List<SandhyaSamapanStep> = listOf(
        SandhyaSamapanStep(
            id = "samapan_1_atma_parikrama",
            number = 1,
            stepBadge = "समापन १",
            titleHindi = "आत्म-परिक्रमा (प्रदक्षिणा)",
            titleShort = "आत्म-परिक्रमा",
            instruction = "अपने स्थान पर सीधे खड़े होकर घड़ी की सुई की दिशा में (बाएँ से दाएँ) ३ बार घूमकर परिक्रमा करें:",
            sanskritLines = listOf(
                "यानि कानि च पापानि जन्मान्तरकृतानि च।",
                "तानि सर्वाणि नश्यन्तु प्रदक्षिणपदे पदे॥"
            ),
            hindiMeaning = "इस जन्म और पूर्व जन्मों के जो भी पाप हैं, वे परिक्रमा के प्रत्येक कदम के साथ नष्ट हो जाएं।",
            scripturalReference = "पद्म पुराण एवं स्कन्द पुराण",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "samapan_2_kshama_yachana",
            number = 2,
            stepBadge = "समापन २",
            titleHindi = "क्षमा याचना (मन, वाणी एवं कर्म समर्पण)",
            titleShort = "क्षमा याचना",
            instruction = "हाथ जोड़कर मन, वाणी और कर्म से हुई ज्ञात-अज्ञात त्रुटियों के लिए भगवान से क्षमा प्रार्थना करें:",
            sanskritLines = listOf(
                "करचरणकृतं वाक्कायजं कर्मजं वा श्रवणनयनजं वा मानसं वापराधम्।",
                "विहितमविहितं वा सर्वमेतत्क्षमस्व जय जय करुणाब्धे श्रीमहादेव शम्भो॥",
                "अज्ञानाद्वा प्रमादाद्वा यन्न्यूनमधिकं कृतम्।",
                "तत्सर्वं क्षम्यतां देव प्रसीद परमेश्वर॥",
                "मन्त्रहीनं क्रियाहीनं भक्तिहीनं सुरेश्वर।",
                "यत्पूजितं मया देव परिपूर्णं तदस्तु मे॥",
                "कायेन वाचा मनसेन्द्रियैर्वा बुद्ध्यात्मना वा प्रकृतेः स्वभावात्।",
                "करोमि यद्यत्सकलं परस्मै नारायणायेति समर्पयामि॥"
            ),
            hindiMeaning = "हे करुणासागर परमेश्वर! हाथ, पैर, वाणी, शरीर, नेत्र, कान या मन से किए गए ज्ञात-अज्ञात, अज्ञान या प्रमादवश हुए सभी अपराध क्षमा करें। मैं मंत्र, क्रिया और भक्ति से हीन हूं; जो भी कर्म किया है वह सब प्रभु को समर्पित करता हूं।",
            scripturalReference = "दुर्गा सप्तशती, शिवमानस पूजा एवं श्रीमद्भागवत महापुराण",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "samapan_3_sarva_bhuta_kshama",
            number = 3,
            stepBadge = "समापन ३",
            titleHindi = "सर्व भूत क्षमा याचना एवं अहिंसा मैत्री प्रार्थना",
            titleShort = "सर्व भूत क्षमा",
            instruction = "समस्त प्राणियों के प्रति अहिंसा, करुणा और मैत्री भाव रखते हुए क्षमा याचना करें:",
            sanskritLines = listOf(
                "क्षमां याचे समस्तस्य भूतग्रामस्य नित्यशः।",
                "खामेमि सव्वजीवे सव्वे जीवा खमन्तु मे।",
                "मित्ती मे सव्वभूएसु वैरं मज्झ न केणइ॥",
                "अहिंसा परमो धर्मः धर्महिंसा तथैव च॥"
            ),
            hindiMeaning = "मैं समस्त प्राणियों से सदा क्षमा याचना करता हूं और सभी प्राणी मुझे क्षमा करें। मेरी सब जीवों से मित्रता हो, किसी से बैर न रहे। अहिंसा परम धर्म है तथा धर्म की रक्षा भी समान रूप से परम कर्तव्य है।",
            scripturalReference = "महाभारत (अनुशासन पर्व) एवं नित्यकर्म पूजाप्रकाश",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "samapan_4_parivar_raksha",
            number = 4,
            stepBadge = "समापन ४",
            titleHindi = "संपूर्ण परिवार रक्षा मंत्र एवं विश्व कल्याण",
            titleShort = "परिवार रक्षा",
            instruction = "संपूर्ण संसार के कल्याण तथा अपने परिवार की आयु, आरोग्य व ऐश्वर्य हेतु प्रार्थना करें:",
            sanskritLines = listOf(
                "ॐ सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः।",
                "सर्वे भद्राणि पश्यन्तु मा कश्चिद्दुःखभाग्भवेत्॥",
                "रक्ष रक्ष जगन्नाथ मम परिवारं सर्वदा।",
                "आयुर्आरोग्यमैश्वर्यं देहि मे परमेश्वर॥"
            ),
            hindiMeaning = "हे जगन्नाथ! मेरे पूरे परिवार की सदैव रक्षा करें और सभी को सुख, आरोग्य, लंबी आयु व ऐश्वर्य प्रदान करें।",
            scripturalReference = "मत्स्य पुराण एवं महाभारत",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "samapan_5_indra_prarthana",
            number = 5,
            stepBadge = "समापन ५",
            titleHindi = "इंद्र देव प्रार्थना (पूजा फल-रक्षा हेतु)",
            titleShort = "इंद्र प्रार्थना",
            instruction = "देवराज इंद्र से प्रार्थना करें कि पूजा का पुण्य फल सुरक्षित रहे और आपके इष्टदेव व कुलदेवताओं तक पहुँचे:",
            sanskritLines = listOf(
                "प्रमादात् कुर्वतां कर्म प्रच्यवेताध्वरेषु यत्।",
                "स्मरणादेव तद्विष्णोः सम्पूर्णं स्यादिति श्रुतिः॥",
                "ॐ शक्राय नमः। ॐ इन्द्राय नमः, शचीपतये नमः।",
                "देवराज नमस्तुभ्यं यज्ञपूजाफलप्रद।",
                "मया कृतस्य पूजायाः फलं मा हर वासव॥",
                "अनेन पूजनेन मे इष्टदेवताः प्रीयन्ताम्।"
            ),
            hindiMeaning = "कर्म करते समय प्रमादवश जो कमी रह जाए, वह भगवान विष्णु के स्मरण मात्र से पूर्ण हो जाती है। हे देवराज इंद्र (शक्र)! आपको नमस्कार है—मेरे द्वारा की गई पूजा के पुण्य फल को सुरक्षित रख मेरे इष्टदेव व कुलदेवताओं तक पहुंचाएं।",
            scripturalReference = "गरुड़ पुराण, नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "samapan_6_phal_samarpan",
            number = 6,
            stepBadge = "समापन ६",
            titleHindi = "अंतिम फल समर्पण (गुरु, इष्ट, कुलदेव एवं पितृ समर्पण)",
            titleShort = "फल समर्पण",
            instruction = "दाहिने हाथ की हथेली में थोड़ा जल लेकर पूजा के अंत में गुरुदेव, इष्टदेव, कुलदेवता/कुलदेवी एवं पितरों को समर्पित करते हुए पात्र या भूमि पर छोड़ें:",
            sanskritLines = listOf(
                "गुह्यातिगुह्यगोप्ता त्वं गृहाणास्मत्कृतं जपम्।",
                "सिद्धिर्भवतु मे देव त्वत्प्रसादान्महेश्वर॥",
                "अनेन मया कृतेन पूजनेन श्रीसद्गुरुचरणकमलेभ्यः तथा श्रीइष्टदेवता-कुलदेवता-पितृदेवताभ्यः समर्पयामि।",
                "ॐ तत्सत् श्रीब्रह्मार्पणमस्तु।"
            ),
            hindiMeaning = "हे प्रभु! आप अत्यंत गोपनीय रहस्यों के रक्षक हैं, मेरे द्वारा की गई इस पूजा का संपूर्ण पुण्य फल मैं अपने सद्गुरुदेव, इष्टदेव, कुलदेवता और पितरों के चरणों में समर्पित करता हूं।",
            scripturalReference = "दुर्गा सप्तशती एवं तन्त्रसार",
            isClosingSequence = true
        )
    )

    const val CHARAN_17_EXTENSION_TITLE: String =
        "सत्रहवाँ चरण (विस्तार) : शरणागति, ज्ञान-प्रकाश एवं विश्व कल्याण प्रार्थना"

    const val CHARAN_17_EXTENSION_REFERENCE: String =
        "मुकुन्दमाला स्तोत्र, बृहदारण्यक उपनिषद् एवं गर्ग संहिता / स्कन्द पुराण"

    /**
     * Extension prayers appended to the 17th step (Puja Samapan) for both
     * Nitya Puja and Sandhya Puja closing flows.
     */
    val charan17ExtensionSteps: List<SandhyaSamapanStep> = listOf(
        SandhyaSamapanStep(
            id = "charan17_ext_1_tvameva_mata",
            number = 1,
            stepBadge = "विस्तार १",
            titleHindi = "सर्वसमर्पण एवं शरणागति वंदन (त्वमेव माता च पिता त्वमेव)",
            titleShort = "शरणागति वंदन",
            instruction = "दोनों हाथ जोड़कर अत्यंत विनम्र भाव से प्रभु के चरणों में संपूर्ण शरणागति एवं समर्पण प्रार्थना करें:",
            sanskritLines = listOf(
                "त्वमेव माता च पिता त्वमेव,",
                "त्वमेव बन्धुश्च सखा त्वमेव।",
                "त्वमेव विद्या द्रविणं त्वमेव,",
                "त्वमेव सर्वं मम देव देव॥"
            ),
            hindiMeaning = "हे प्रभु! आप ही मेरी माता हैं, आप ही मेरे पिता हैं, आप ही मेरे भाई और सखा हैं। आप ही मेरी विद्या हैं, आप ही मेरा धन हैं, हे देवों के देव! आप ही मेरे सब कुछ हैं।",
            scripturalReference = "मुकुन्दमाला स्तोत्र (शरणागति प्रार्थना)",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "charan17_ext_2_asato_ma",
            number = 2,
            stepBadge = "विस्तार २",
            titleHindi = "असत्य से सत्य एवं अंधकार से प्रकाश की ओर प्रार्थना (असतो मा सद्गमय)",
            titleShort = "ज्ञान-प्रकाश प्रार्थना",
            instruction = "आंखें बंद कर शांत चित्त से अज्ञान के अंधकार से सत्य और ज्ञान-प्रकाश की ओर मार्गदर्शन हेतु प्रार्थना करें:",
            sanskritLines = listOf(
                "ॐ असतो मा सद्गमय।",
                "तमसो मा ज्योतिर्गमय।",
                "मृत्योर्मा अमृतं गमय।",
                "ॐ शान्तिः शान्तिः शान्तिः॥"
            ),
            hindiMeaning = "हे परमात्मा! मुझे असत्य (अज्ञान) से सत्य की ओर ले चलिए, अंधकार से ज्ञान के प्रकाश की ओर ले चलिए, तथा मृत्यु (जन्म-मरण के बंधन) से अमरत्व (मोक्ष) की ओर ले चलिए। त्रिविध तापों की शांति हो।",
            scripturalReference = "बृहदारण्यक उपनिषद् (१.३.२८)",
            isClosingSequence = true
        ),
        SandhyaSamapanStep(
            id = "charan17_ext_3_lokamangal",
            number = 3,
            stepBadge = "विस्तार ३",
            titleHindi = "विश्व कल्याण एवं लोकमंगल प्रार्थना (सर्वे भवन्तु सुखिनः)",
            titleShort = "विश्व कल्याण",
            instruction = "समस्त सृष्टि, मानवता, गौ, प्रकृति एवं राष्ट्र की सुख-शांति व निर्भयता हेतु लोकमंगल प्रार्थना करें:",
            sanskritLines = listOf(
                "ॐ सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः।",
                "सर्वे भद्राणि पश्यन्तु मा कश्चिद्दुःखभाग्भवेत्॥",
                "स्वस्ति प्रजाभ्यः परिपालयन्तां न्यायेन मार्गेण महीं महीशाः।",
                "गोब्राह्मणेभ्यः शुभमस्तु नित्यं लोकाः समस्ताः सुखिनो भवन्तु॥",
                "काले वर्षतु पर्जन्यः पृथिवी सस्यशालिनी।",
                "देशोऽयं क्षोभरहितो ब्राह्मणाः सन्तु निर्भयाः॥",
                "ॐ शान्तिः शान्तिः शान्तिः॥"
            ),
            hindiMeaning = "संसार के सभी प्राणी सुखी रहें, सभी निरोगी रहें, सभी शुभ दर्शन करें और किसी को भी दुःख का भागी न बनना पड़े। न्याय के मार्ग से प्रजा का पालन हो, गौ और धर्मज्ञों का सदैव कल्याण हो, समस्त लोक सुखी रहें। समय पर वर्षा हो, पृथ्वी धन-धान्य से परिपूर्ण रहे और यह देश सभी प्रकार के भय व संकट से मुक्त रहे।",
            scripturalReference = "गर्ग संहिता एवं स्कन्द पुराण (लोकमंगल प्रार्थना)",
            isClosingSequence = true
        )
    )

    val allSequentialSandhyaWithClosing: List<SandhyaSamapanStep> =
        sandhyaPujaSteps + pujaSamapanSteps

    fun buildFullSequenceSpeechText(
        steps: List<SandhyaSamapanStep>,
        profile: UserProfile
    ): String = steps.joinToString(" ॥ ") { it.buildSpeechText(profile) }

    fun buildCharan17FullSpeechText(profile: UserProfile): String =
        buildFullSequenceSpeechText(pujaSamapanSteps + charan17ExtensionSteps, profile)
}
