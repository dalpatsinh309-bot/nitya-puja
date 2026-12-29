package com.example.data

import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.Upaveda
import com.example.model.UserProfile
import com.example.model.VarnaCategory
import com.example.model.Veda
import com.example.util.PanchangCalculator

data class SamajEntry(
    val id: String,
    val groupTitle: String,
    val samajName: String,
    val surnames: List<String>,
    val varnaCategory: VarnaCategory,
    val defaultVamsa: String,
    val recommendedSampradaya: Sampradaya,
    val suggestedGotras: List<RishiGotra>,
    val recommendedVeda: Veda,
    val recommendedUpaveda: Upaveda,
    val recommendedGuru: String,
    val recommendedIshta: String,
    val recommendedKuladevata: String,
    val recommendedKuladevi: String,
    val recommendedGramDevata: String,
    val greeting: String = "",
    val specialRuleNote: String = "",
    val recommendedPeetha: com.example.model.SmartaPeetha? = null,
    val originalFounder: String = "",
    val notableDescendants: String = "",
    val historyClarityNote: String = ""
) {
    val searchText: String
        get() = "$groupTitle $samajName ${surnames.joinToString(" ")} ${varnaCategory.label} $defaultVamsa $recommendedKuladevata $recommendedKuladevi $recommendedGramDevata $recommendedGuru $originalFounder $notableDescendants"
}

data class RegionalDeityCatalog(
    val stateName: String,
    val kuladevis: List<String>,
    val kuladevatasAndGurus: List<String>,
    val gramDevatas: List<String>
)

object SamajDatabase {

    val samajEntries: List<SamajEntry> = listOf(
        // 1. संत एवं निर्गुण / सगुण पंथ
        SamajEntry(
            id = "kabir_panth",
            groupTitle = "संत एवं निर्गुण/सगुण पंथ",
            samajName = "कबीर पंथी समाज (कबीर पंथ)",
            surnames = listOf("कबीरपंथी", "दास", "साहेब", "साहू", "मानिकपुरी", "कोसले", "पनिका"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "सद्गुरु कबीर साहेब परंपरा (कबीर वंश)",
            recommendedSampradaya = Sampradaya.KABIR_PANTH,
            suggestedGotras = listOf(RishiGotra.UNKNOWN, RishiGotra.KASHYAPA, RishiGotra.SHANDILYA),
            recommendedVeda = Veda.SAMVEDA,
            recommendedUpaveda = Upaveda.GANDHARVAVEDA,
            recommendedGuru = "सद्गुरु कबीर साहेब एवं श्री धर्मदास साहेब परंपरा महंत जी",
            recommendedIshta = "सद्गुरु कबीर साहेब एवं साहेब सतनाम",
            recommendedKuladevata = "सद्गुरु कबीर साहेब व धर्मदास साहेब",
            recommendedKuladevi = "सत्यनाम भक्ति एवं सात्त्विक शक्ति",
            recommendedGramDevata = "ग्राम क्षेत्रपाल व सत्य साखी स्मरण",
            greeting = "साहेब बंदगी",
            specialRuleNote = "अभिवादन: 'साहेब बंदगी' | श्वेत चंदन तिलक, सात्त्विक आरती (चौंका आरती) एवं बीजक साखी व अहिंसक शाकाहारी पूजा नियम।"
        ),
        SamajEntry(
            id = "satnami_samaj",
            groupTitle = "संत एवं निर्गुण/सगुण पंथ",
            samajName = "सतनामी समाज (सतनाम पंथ)",
            surnames = listOf("सतनामी", "बंजारे", "कोसले", "टंडन", "लहरे", "मिरी", "पाटले", "डहरिया", "सोनवानी", "बघेल", "चेलक"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "सतनाम वंश · गुरु घासीदास बाबा जी परंपरा",
            recommendedSampradaya = Sampradaya.SATNAMI,
            suggestedGotras = listOf(RishiGotra.UNKNOWN, RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "परम पूज्य गुरु घासीदास बाबा जी",
            recommendedIshta = "निराकार सतनाम परब्रह्म एवं गुरु घासीदास बाबा जी",
            recommendedKuladevata = "परम पूज्य गुरु घासीदास बाबा जी (जैतखाम साक्षी)",
            recommendedKuladevi = "माता सफुरा देवी व सत्य-अहिंसा परंपरा",
            recommendedGramDevata = "श्वेत ध्वज (जैतखाम) स्मरण व ग्राम मंगल",
            greeting = "सतनाम",
            specialRuleNote = "अभिवादन: 'सतनाम' | श्वेत ध्वज (जैतखाम) स्मरण, श्वेत तिलक, पंथी/सतनाम भजन एवं पूर्णतः सात्त्विक अहिंसक पूजा नियम (बिना बलि व तामसिक वस्तुओं के)।"
        ),
        SamajEntry(
            id = "jain_shwetambar",
            groupTitle = "जैन परंपरा (Jain Samaj)",
            samajName = "जैन परंपरा — श्वेतांबर (मूर्तिपूजक व तेरापंथी: ओसवाल, पोरवाल, श्रीमाल)",
            surnames = listOf("ओसवाल", "पोरवाल", "श्रीमाल", "तेरापंथी", "मूर्तिपूजक", "नाहटा", "सिंघवी", "कोठारी", "बाफना", "मेहता", "चोपड़ा", "लूनिया", "जैन"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "२४ तीर्थंकर परंपरा · श्वेतांबर जैन समाज",
            recommendedSampradaya = Sampradaya.JAIN_SAMAJ,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.GAUTAM, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "२४ तीर्थंकर भगवान एवं श्वेतांबर आचार्य परंपरा (मूर्तिपूजक / तेरापंथी)",
            recommendedIshta = "२४ तीर्थंकर भगवान (श्री आदिनाथ ऋषभदेव जी, श्री पार्श्वनाथ जी, श्री महावीर स्वामी जी)",
            recommendedKuladevata = "श्री नाकोड़ा भैरव जी एवं श्री घण्टाकर्ण महावीर जी",
            recommendedKuladevi = "माता पद्मावती देवी, माता चक्रेश्वरी देवी, माता अम्बिका देवी व माता सच्चियाय माता जी",
            recommendedGramDevata = "श्री नाकोड़ा भैरव जी व शासन रक्षक क्षेत्रपाल जी",
            greeting = "जय जिनेन्द्र",
            specialRuleNote = "अभिवादन: 'जय जिनेन्द्र' | श्री णमोकार महामंत्र, केसर/चंदन तिलक, अष्टप्रकारी पूजा (जल, चंदन, पुष्प, धूप, दीप, अक्षत, नैवेद्य, फल) एवं पूर्णतः अहिंसक सात्त्विक नियम।",
            originalFounder = "प्रथम तीर्थंकर भगवान श्री आदिनाथ (ऋषभदेव जी) एवं जैन आगम परंपरा",
            notableDescendants = "भगवान श्री पार्श्वनाथ जी, भगवान श्री महावीर स्वामी जी एवं आचार्य भिक्षु / मूर्तिपूजक व तेरापंथी साधु-साध्वी परंपरा"
        ),
        SamajEntry(
            id = "jain_digambar",
            groupTitle = "जैन परंपरा (Jain Samaj)",
            samajName = "जैन परंपरा — दिगंबर (परवार, हुम्मड़, खंडेलवाल, बघेरवाल, अग्रवाल व जायसवाल जैन)",
            surnames = listOf("परवार", "हुम्मड़", "खंडेलवाल", "बघेरवाल", "अग्रवाल जैन", "जायसवाल जैन", "दिगंबर", "पाटनी", "बजाज", "सिंघई", "सरावगी", "जैन"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "२४ तीर्थंकर परंपरा · दिगंबर जैन समाज",
            recommendedSampradaya = Sampradaya.JAIN_SAMAJ,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.GAUTAM, RishiGotra.GARG, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "२४ तीर्थंकर भगवान एवं दिगंबर मुनि-आचार्य परंपरा",
            recommendedIshta = "२४ तीर्थंकर भगवान (श्री आदिनाथ ऋषभदेव जी, श्री पार्श्वनाथ जी, श्री महावीर स्वामी जी)",
            recommendedKuladevata = "श्री घण्टाकर्ण महावीर जी एवं श्री नाकोड़ा भैरव जी",
            recommendedKuladevi = "माता पद्मावती देवी, माता चक्रेश्वरी देवी एवं माता अम्बिका देवी",
            recommendedGramDevata = "शासन रक्षक क्षेत्रपाल जी",
            greeting = "जय जिनेन्द्र",
            specialRuleNote = "अभिवादन: 'जय जिनेन्द्र' | श्री णमोकार महामंत्र, केसर/चंदन तिलक, अष्टप्रकारी पूजा (जल, चंदन, पुष्प, धूप, दीप, अक्षत, नैवेद्य, फल) एवं पूर्णतः अहिंसक सात्त्विक नियम।",
            originalFounder = "प्रथम तीर्थंकर भगवान श्री आदिनाथ (ऋषभदेव जी) एवं दिगंबर श्रमण परंपरा",
            notableDescendants = "भगवान श्री पार्श्वनाथ जी, भगवान श्री महावीर स्वामी जी एवं आचार्य कुन्दकुन्द व आचार्य श्री विद्यासागर जी परंपरा"
        ),
        SamajEntry(
            id = "sikh_jatt_ramgarhia_mazhabi",
            groupTitle = "सिख एवं नानकनाम लेवा परंपरा",
            samajName = "सिख परंपरा — जट्ट सिख, रामगढ़िया, मजहबी व रविदासिया सिख",
            surnames = listOf("जट्ट सिख", "रामगढ़िया", "मजहबी सिख", "रविदासिया सिख", "गिल", "संधू", "सिद्धू", "ढिल्लों", "मान", "विर्क", "ग्रेवाल", "भट्टी", "सिंह", "कौर"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "दस गुरु साहिबान एवं खालसा धर्मरक्षक परंपरा",
            recommendedSampradaya = Sampradaya.SIKH_NANAKPANTHI,
            suggestedGotras = listOf(RishiGotra.UNKNOWN, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "शब्द-गुरु श्री गुरु ग्रंथ साहिब जी एवं दस गुरु साहिबान (श्री गुरु नानक देव जी से श्री गुरु गोबिंद सिंह जी महाराज)",
            recommendedIshta = "अकाल पुरख वाहेगुरु ('इक ओंकार सतनाम') एवं दस गुरु साहिबान",
            recommendedKuladevata = "श्री गुरु नानक देव जी एवं श्री गुरु गोबिंद सिंह जी महाराज",
            recommendedKuladevi = "माता गुजरी जी एवं खालसा धर्मरक्षक मर्यादा",
            recommendedGramDevata = "निशान साहिब स्मरण, सरबत दा भला एवं अरदास",
            greeting = "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह",
            specialRuleNote = "अभिवादन: 'वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह' एवं 'सतनाम श्री वाहेगुरु' | 'इक ओंकार सतनाम...' (मूल मंत्र) एवं यात्रा से पूर्व 'अरदास' व 'चौपाई साहिब' रक्षा पाठ।",
            originalFounder = "जगत गुरु श्री गुरु नानक देव जी एवं खालसा पंथ संस्थापक श्री गुरु गोबिंद सिंह जी महाराज",
            notableDescendants = "दस गुरु साहिबान, पंज प्यारे, बाबा दीप सिंह जी, जस्सा सिंह रामगढ़िया व शहीद धर्मरक्षक परंपरा"
        ),
        SamajEntry(
            id = "sikh_khatri_arora_labana",
            groupTitle = "सिख एवं नानकनाम लेवा परंपरा",
            samajName = "सिख परंपरा — खत्री सिख (बेदी, सोढ़ी, भल्ला, त्रेहन), अरोड़ा व लबाना सिख",
            surnames = listOf("खत्री सिख", "बेदी", "सोढ़ी", "भल्ला", "त्रेहन", "अरोड़ा सिख", "लबाना सिख", "कोहली", "चावला", "अरोड़ा", "बत्रा", "लबाना", "सिंह", "कौर"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "गुरु वंश (बेदी, त्रेहन, भल्ला, सोढ़ी) व खत्री-अरोड़ा-लबाना सिख कुल",
            recommendedSampradaya = Sampradaya.SIKH_NANAKPANTHI,
            suggestedGotras = listOf(RishiGotra.UNKNOWN, RishiGotra.KAUSHIK, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "शब्द-गुरु श्री गुरु ग्रंथ साहिब जी एवं दस गुरु साहिबान",
            recommendedIshta = "अकाल पुरख वाहेगुरु ('इक ओंकार सतनाम') एवं दस गुरु साहिबान",
            recommendedKuladevata = "श्री गुरु ग्रंथ साहिब जी व बाबा माखन शाह लबाणा स्मरण",
            recommendedKuladevi = "माता साहिब कौर जी एवं माता खीवी जी परंपरा",
            recommendedGramDevata = "अरदास, गुरुद्वारा साहिब व सरबत दा भला",
            greeting = "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह",
            specialRuleNote = "अभिवादन: 'वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह' एवं 'सतनाम श्री वाहेगुरु' | मूल मंत्र पाठ एवं यात्रा से पूर्व 'अरदास' व 'चौपाई साहिब' रक्षा पाठ।",
            originalFounder = "श्री गुरु नानक देव जी (बेदी), श्री गुरु अंगद देव जी (त्रेहन), श्री गुरु अमरदास जी (भल्ला) व श्री गुरु रामदास जी (सोढ़ी) परंपरा",
            notableDescendants = "श्री गुरु अर्जुन देव जी से श्री गुरु गोबिंद सिंह जी महाराज, भाई मती दास जी एवं बाबा माखन शाह लबाणा जी"
        ),
        SamajEntry(
            id = "sikh_nanakpanthi_udasin_sindhi",
            groupTitle = "सिख एवं नानकनाम लेवा परंपरा",
            samajName = "नानकनाम लेवा परंपरा — निर्मला, उदासीन एवं सिंधी-नानकपंथी समाज",
            surnames = listOf("निर्मला", "उदासीन", "सिंधी-नानकपंथी", "नानकपंथी", "नानकनाम लेवा", "सिंधी", "आडवाणी", "लालवानी", "मोटवानी", "उदासी"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "नानकनाम लेवा सनातन-उदासीन-निर्मला परंपरा",
            recommendedSampradaya = Sampradaya.SIKH_NANAKPANTHI,
            suggestedGotras = listOf(RishiGotra.UNKNOWN, RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "श्री गुरु नानक देव जी, बाबा श्रीचंद जी (उदासीन) एवं निर्मला संत परंपरा",
            recommendedIshta = "इक ओंकार सतनाम श्री वाहेगुरु एवं शब्द-गुरु श्री गुरु ग्रंथ साहिब जी",
            recommendedKuladevata = "श्री गुरु नानक देव जी, बाबा श्रीचंद जी एवं वरुणावतार श्री झूलेलाल जी",
            recommendedKuladevi = "माता सुलखनी जी एवं माँ हिंगलाज भवानी परंपरा",
            recommendedGramDevata = "अरदास, जपुजी साहिब एवं सरबत दा भला",
            greeting = "सतनाम श्री वाहेगुरु",
            specialRuleNote = "अभिवादन: 'सतनाम श्री वाहेगुरु' व 'वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह' | मूल मंत्र पाठ एवं यात्रा से पूर्व 'अरदास' व 'चौपाई साहिब' रक्षा पाठ।",
            originalFounder = "श्री गुरु नानक देव जी एवं उदासीन-निर्मला व सिंधी-नानकपंथी परंपरा",
            notableDescendants = "बाबा श्रीचंद जी, भाई कन्हैया जी एवं सिंधी-नानकपंथी संत परंपरा"
        ),

        // 2. क्षत्रिय / राजपूत समाज
        SamajEntry(
            id = "rajput_sisodia",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — गोहिल / गहलोत / सिसोदिया",
            surnames = listOf("सिसोदिया", "गहलोत", "गोहिल", "राणावत", "शक्तावत", "चूंडावत", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "सूर्यवंश (गोहिल / गहलोत / सिसोदिया कुल)",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VASISHTHA, RishiGotra.VAISHAMPAYANA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य स्वामी श्री अविमुक्तेश्वरानंद सरस्वती जी महाराज",
            recommendedIshta = "प्रभु श्री राम एवं महाकाल",
            recommendedKuladevata = "श्री एकलिंगनाथ महादेव",
            recommendedKuladevi = "बाणमाता, माता पीताम्बरा एवं महिषासुरमर्दिनी",
            recommendedGramDevata = "श्री खेत्रपाल जी एवं भैरव बाबा",
            originalFounder = "प्रभु श्रीराम के पुत्र महाराज लव एवं मेवाड़ के संस्थापक 'महाराजा गुहादित्य (गुहिल - 566 ईस्वी)'",
            notableDescendants = "मेवाड़ (गहलोत/सिसोदिया शाखा): बाप्पा रावल (कालभोज), महाराणा हम्मीर, महाराणा कुंभा, राणा सांगा एवं महाराणा प्रताप | खेड़गढ़ व सौराष्ट्र (गोहिल राजपूत शाखा): खेड़गढ़ के पूर्वज (महाराज शालिवाहन जी आदि) एवं सौराष्ट्र-भावनगर के संस्थापक 'सेजकजी गोहिल'",
            historyClarityNote = "राजा गुहादित्य (गुहिल) इस सूर्यवंशी कुल के मूल संस्थापक थे, और उन्हीं के वंश में आगे बाप्पा रावल, महाराणा प्रताप तथा सेजकजी गोहिल हुए।"
        ),
        SamajEntry(
            id = "rajput_rathore",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — राठौड़",
            surnames = listOf("राठौड़", "राठौर", "मेड़तिया", "चंपावत", "जोधा", "बीका", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / सूर्यवंशी (मारवाड़ कुल)",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.SHANDILYA, RishiGotra.GAUTAM),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "प्रभु श्रीराम एवं चामुण्डा माता",
            recommendedKuladevata = "श्री सीताराम जी व नागेश्वर महादेव",
            recommendedKuladevi = "माँ नागणेची एवं चामुण्डा माता",
            recommendedGramDevata = "श्री खेत्रपाल जी व पाबूजी महाराज",
            originalFounder = "राष्ट्रकूट सम्राट व राव सीहा जी",
            notableDescendants = "राव जोधा जी, राव बीका जी व वीर दुर्गादास राठौड़"
        ),
        SamajEntry(
            id = "rajput_chauhan",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — चौहान",
            surnames = listOf("चौहान", "हाड़ा", "खींची", "देवड़ा", "सोनगरा", "भदौरिया", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / अग्निवंशी (चौहान कुल)",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.VATSA, RishiGotra.VASISHTHA, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.SAMVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "माँ जगदम्बा एवं भगवान शिव",
            recommendedKuladevata = "श्री महाकालेश्वर व अचलेश्वर महादेव",
            recommendedKuladevi = "माँ आशापुरा एवं शाकम्भरी माता",
            recommendedGramDevata = "श्री गोगाजी / खेत्रपाल जी",
            originalFounder = "सम्राट वासुदेव चौहान",
            notableDescendants = "सम्राट पृथ्वीराज चौहान, राव देवड़ा व राव हाड़ा"
        ),
        SamajEntry(
            id = "rajput_parmar",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — परमार / सोढ़ा / पँवार",
            surnames = listOf("परमार", "पँवार", "पंवार", "मोरी", "सोढ़ा", "सोडा", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / अग्निवंशी (परमार / सोढा कुल)",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.VASISHTHA, RishiGotra.KAUSHIK),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य शैवाचार्य सद्गुरुदेव",
            recommendedIshta = "भगवान श्री महाकालेश्वर",
            recommendedKuladevata = "श्री महाकालेश्वर महादेव",
            recommendedKuladevi = "माँ हरसिद्धि एवं सच्चियाय माता",
            recommendedGramDevata = "श्री कालभैरव व खेत्रपाल जी",
            originalFounder = "सम्राट उपेंद्र परमार",
            notableDescendants = "सम्राट विक्रमादित्य, राजा भोज व राणा सोढा जी"
        ),
        SamajEntry(
            id = "rajput_kachwaha",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — कछवाहा / शेखावत",
            surnames = listOf("कछवाहा", "शेखावत", "नरूका", "राजावत", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / सूर्यवंशी (कछवाहा कुल)",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.MANAVA, RishiGotra.GAUTAM, RishiGotra.VASISHTHA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव",
            recommendedIshta = "गोविन्ददेव जी (प्रभु श्रीराम/श्रीकृष्ण)",
            recommendedKuladevata = "श्री रामचन्द्र जी व सीताराम जी",
            recommendedKuladevi = "माँ जमवाय एवं शीला माता",
            recommendedGramDevata = "श्री भैरव जी व हनुमान जी",
            originalFounder = "महाराज कुश व राजा दुलहराय",
            notableDescendants = "महाराजा मानसिंह, सवाई जयसिंह व महाराव शेखा जी"
        ),
        SamajEntry(
            id = "rajput_solanki",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — सोलंकी (चालुक्य)",
            surnames = listOf("सोलंकी", "बघेल", "वाघेला", "चालुक्य", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / अग्निवंशी (सोलंकी कुल)",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.PARASHAR),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य शैवाचार्य सद्गुरुदेव",
            recommendedIshta = "भगवान श्री सोमनाथ महादेव",
            recommendedKuladevata = "श्री सिद्धेश्वर / सोमनाथ महादेव",
            recommendedKuladevi = "माँ क्षेमंकरी एवं चामुण्डा माता",
            recommendedGramDevata = "श्री खेत्रपाल जी",
            originalFounder = "महाराज मूलराज सोलंकी",
            notableDescendants = "सम्राट भीमदेव, सिद्धराज जयसिंह व कुमारपाल सोलंकी"
        ),
        SamajEntry(
            id = "rajput_tomar",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — तोमर / तंवर",
            surnames = listOf("तोमर", "तंवर", "जंघारा", "पठानिया", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / चंद्रवंशी (पांडव-तोमर कुल)",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.GARG, RishiGotra.ATRI, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य परंपरा सद्गुरु",
            recommendedIshta = "योगेश्वर श्रीकृष्ण एवं माँ योगमाया",
            recommendedKuladevata = "श्री लक्ष्मी नारायण जी",
            recommendedKuladevi = "माँ चिल्लाय / योगमाया / मनसा देवी",
            recommendedGramDevata = "श्री भैरव बाबा व खेत्रपाल जी",
            originalFounder = "पांडव वंश व महाराजा अनंगपाल तोमर",
            notableDescendants = "राजा मानसिंह तोमर (एवं सम्राट अनंगपाल द्वितीय)"
        ),
        SamajEntry(
            id = "rajput_parihar",
            groupTitle = "क्षत्रिय / राजपूत समाज",
            samajName = "क्षत्रिय / राजपूत — परिहार / प्रतिहार",
            surnames = listOf("परिहार", "प्रतिहार", "पड़िहार", "इंदा", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "क्षत्रिय / अग्निवंशी (प्रतिहार कुल)",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.KAUSHIK),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "भगवान लक्ष्मण जी व माता चामुण्डा",
            recommendedKuladevata = "श्री चामुण्डेश्वर महादेव",
            recommendedKuladevi = "माँ चामुण्डा एवं गजनी माता",
            recommendedGramDevata = "श्री खेत्रपाल जी"
        ),

        // 3. ब्राह्मण समाज
        SamajEntry(
            id = "brahmin_kanyakubj",
            groupTitle = "ब्राह्मण समाज",
            samajName = "कान्यकुब्ज ब्राह्मण",
            surnames = listOf("मिश्र", "शुक्ल", "पाण्डेय", "तिवारी", "त्रिपाठी", "दुबे", "द्विवेदी", "अवस्थी", "बाजपेयी", "दीक्षित", "चौबे"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "कान्यकुब्ज ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.SHANDILYA, RishiGotra.KASHYAPA, RishiGotra.GARG, RishiGotra.PARASHAR),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य स्वामी श्री अविमुक्तेश्वरानंद सरस्वती जी महाराज",
            recommendedIshta = "माँ गायत्री एवं श्री रामचंद्र जी",
            recommendedKuladevata = "श्री विश्वनाथ महादेव",
            recommendedKuladevi = "माँ विंध्यवासिनी एवं दुर्गा माता",
            recommendedGramDevata = "श्री डीह बाबा / कालभैरव जी"
        ),
        SamajEntry(
            id = "brahmin_saryuparin",
            groupTitle = "ब्राह्मण समाज",
            samajName = "सरयूपारीण ब्राह्मण",
            surnames = listOf("तिवारी", "पाण्डेय", "मिश्र", "शुक्ल", "उपाध्याय", "ओझा", "द्विवेदी", "चतुर्वेदी", "पाठक"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "सरयूपारीण ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.GARG, RishiGotra.GAUTAM, RishiGotra.SHANDILYA, RishiGotra.VASISHTHA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य परंपरा सद्गुरु",
            recommendedIshta = "मर्यादा पुरुषोत्तम श्रीराम एवं माँ सरयू",
            recommendedKuladevata = "श्री रामेश्वर महादेव",
            recommendedKuladevi = "माँ विंध्यवासिनी एवं शारदा माता",
            recommendedGramDevata = "श्री डीह बाबा व हनुमान जी"
        ),
        SamajEntry(
            id = "brahmin_gaur",
            groupTitle = "ब्राह्मण समाज",
            samajName = "गौड़ / आदि गौड़ ब्राह्मण",
            surnames = listOf("शर्मा", "गौड़", "वशिष्ठ", "कौशिक", "भारद्वाज", "पाराशर", "जोशी", "भट्ट"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "आदि गौड़ ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.KAUSHIK, RishiGotra.VASISHTHA, RishiGotra.PARASHAR),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य परंपरा सद्गुरु",
            recommendedIshta = "भगवान श्री विष्णु व महादेव",
            recommendedKuladevata = "श्री लक्ष्मीनारायण व शिवजी",
            recommendedKuladevi = "माँ महामाया / दुर्गा भवानी",
            recommendedGramDevata = "श्री खेत्रपाल व भैरव बाबा"
        ),
        SamajEntry(
            id = "brahmin_sanadhya",
            groupTitle = "ब्राह्मण समाज",
            samajName = "सनाढ्य ब्राह्मण",
            surnames = listOf("शर्मा", "पाठक", "दीक्षित", "कटारे", "बिरथरे", "पचौरी", "ताम्रकार", "दुबे"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "सनाढ्य ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.GAUTAM, RishiGotra.PARASHAR),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव",
            recommendedIshta = "श्री राधाकृष्ण एवं श्रीराम",
            recommendedKuladevata = "श्री बांकेबिहारी / शिवजी",
            recommendedKuladevi = "माँ पीताम्बरा एवं केलादेवी",
            recommendedGramDevata = "श्री सिद्ध बाबा / भैरव जी"
        ),
        SamajEntry(
            id = "brahmin_maithil",
            groupTitle = "ब्राह्मण समाज",
            samajName = "मैथिल ब्राह्मण",
            surnames = listOf("झा", "मिश्र", "ठाकुर", "पाठक", "चौधरी", "रॉय", "झा-शर्मा"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "मिथिला (मैथिल) ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.SHANDILYA, RishiGotra.KASHYAPA, RishiGotra.PARASHAR),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य गोवर्धन मठ पुरी परंपरा",
            recommendedIshta = "माँ भगवती व बाबा बैद्यनाथ",
            recommendedKuladevata = "श्री वैद्यनाथ महादेव",
            recommendedKuladevi = "माँ उग्रतारा एवं माँ जानकी",
            recommendedGramDevata = "श्री डीहवार बाबा व गोसाँई जी"
        ),
        SamajEntry(
            id = "brahmin_deshastha",
            groupTitle = "ब्राह्मण समाज",
            samajName = "देशस्थ ब्राह्मण",
            surnames = listOf("कुलकर्णी", "देशपांडे", "जोशी", "देशमुख", "इनामदार", "दामले", "आपटे"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "देशस्थ ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.ATRI, RishiGotra.VISHWAMITRA),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "शृंगेरी शारदा पीठ परंपरा सद्गुरु",
            recommendedIshta = "श्री दत्तात्रेय व श्री गणेश जी",
            recommendedKuladevata = "श्री खंडोबा व श्री व्यंकटेश",
            recommendedKuladevi = "माँ तुलजा भवानी एवं कोल्हापुर महालक्ष्मी",
            recommendedGramDevata = "श्री भैरोबा / मारुति राया"
        ),
        SamajEntry(
            id = "brahmin_saraswat",
            groupTitle = "ब्राह्मण समाज",
            samajName = "सारस्वत ब्राह्मण",
            surnames = listOf("शर्मा", "भट्ट", "रैना", "कौल", "कपूर", "कामत", "शेणॉय", "पै"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "सारस्वत ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KAUSHIK, RishiGotra.BHARDWAJ, RishiGotra.ATRI),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य परंपरा सद्गुरु",
            recommendedIshta = "माँ शारदा एवं महादेव",
            recommendedKuladevata = "श्री मंगेश महादेव",
            recommendedKuladevi = "माँ शान्तादुर्गा एवं शारदा माता",
            recommendedGramDevata = "श्री क्षेत्रपाल / कालभैरव जी"
        ),

        // 4. वैश्य समाज
        SamajEntry(
            id = "vaishya_agrawal",
            groupTitle = "वैश्य समाज",
            samajName = "अग्रवाल समाज",
            surnames = listOf("अग्रवाल", "गर्ग", "गोयल", "बंसल", "सिंघल", "मित्तल", "जिंदल", "गुप्ता", "कंसल", "गौतम"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "महाराजा अग्रसेन सूर्यवंशी वैश्य कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.GARG, RishiGotra.GAUTAM, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव",
            recommendedIshta = "माता महालक्ष्मी एवं भगवान श्रीकृष्ण",
            recommendedKuladevata = "महाराजा श्री अग्रसेन जी एवं विष्णु जी",
            recommendedKuladevi = "माँ महालक्ष्मी जी",
            recommendedGramDevata = "श्री सालासर हनुमान व भैरव जी"
        ),
        SamajEntry(
            id = "vaishya_maheshwari",
            groupTitle = "वैश्य समाज",
            samajName = "माहेश्वरी समाज",
            surnames = listOf("माहेश्वरी", "मूंदड़ा", "सोमानी", "बिड़ला", "तोष्नीवाल", "काबरा", "बजाज", "राठी", "तापरिया"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "महेश कृपा माहेश्वरी वैश्य कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.PARASHAR),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "परम पूज्य शैवाचार्य सद्गुरुदेव",
            recommendedIshta = "भगवान श्री महेश एवं माता पार्वती",
            recommendedKuladevata = "भगवान श्री महेश्वर (एकलिंग/अचलेश्वर)",
            recommendedKuladevi = "माँ सच्चियाय / महामाया / अम्बा माता",
            recommendedGramDevata = "श्री खेत्रपाल जी"
        ),
        SamajEntry(
            id = "vaishya_khandelwal",
            groupTitle = "वैश्य समाज",
            samajName = "खंडेलवाल समाज",
            surnames = listOf("खंडेलवाल", "रांवका", "सेठी", "मेहता", "पाटनी", "गुप्ता", "बड़ाया"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "खंडेलवाल वैश्य कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.GAUTAM, RishiGotra.KAUSHIK),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव",
            recommendedIshta = "भगवान श्री गणेश व श्रीकृष्ण",
            recommendedKuladevata = "श्री खाण्डेराव / विष्णु भगवान",
            recommendedKuladevi = "माँ शाकम्भरी व जणाय माता",
            recommendedGramDevata = "श्री भैरव जी"
        ),
        SamajEntry(
            id = "vaishya_oswal",
            groupTitle = "वैश्य समाज",
            samajName = "ओसवाल समाज",
            surnames = listOf("ओसवाल", "जैन", "कोठारी", "चोपड़ा", "नाहटा", "सिंघवी", "बाफना", "लूनिया"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "ओसवाल मारवाड़ कुल",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.GAUTAM),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "अहिंसा व सत्य स्वरूप परमात्मा",
            recommendedKuladevata = "श्री नाकोड़ा भैरव व श्री गणेश जी",
            recommendedKuladevi = "माँ सच्चियाय माता (ओसियां)",
            recommendedGramDevata = "श्री क्षेत्रपाल जी"
        ),
        SamajEntry(
            id = "vaishya_sahu",
            groupTitle = "वैश्य समाज",
            samajName = "साहू समाज (तेली / कर्मा वंश)",
            surnames = listOf("साहू", "साहु", "राठौर-साहू", "मोदी", "तेली", "गुप्ता", "साव"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "भक्त शिरोमणि माता कर्मा देवी कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.SHANDILYA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "माता कर्मा देवी एवं जगन्नाथ पुरी परंपरा",
            recommendedIshta = "भगवान श्री जगन्नाथ व श्रीकृष्ण",
            recommendedKuladevata = "श्री जगन्नाथ महाप्रभु एवं शिवजी",
            recommendedKuladevi = "भक्त माँ कर्मा देवी एवं माँ महामाया",
            recommendedGramDevata = "श्री ठाकुर देव / बजरंगबली जी"
        ),

        // 5. अन्य प्रमुख सनातनी समाज
        SamajEntry(
            id = "samaj_kurmi",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "कुर्मी / पटेल / चंद्राकर समाज",
            surnames = listOf("कुर्मी", "पटेल", "चंद्राकर", "वर्मा", "देशमुख", "सिन्हा", "चौधरी", "नायक"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "सूर्यवंशी कृषक सनातनी कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य परंपरा सद्गुरु",
            recommendedIshta = "भगवान श्री राम एवं शिवजी",
            recommendedKuladevata = "श्री महादेव व कुलदेव ठाकुर देव",
            recommendedKuladevi = "माँ उमिया, माँ महामाया एवं दंतेश्वरी माता",
            recommendedGramDevata = "श्री ठाकुर देव / ग्राम शीतला माता"
        ),
        SamajEntry(
            id = "samaj_yadav",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "यादव / यदुवंशी / राउत समाज",
            surnames = listOf("यादव", "यदुवंशी", "अहीर", "राउत", "ठेठवार", "ग्वाला", "कोसरिया"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "चंद्रवंशी यदुवंश (श्रीकृष्ण कुल)",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.ATRI, RishiGotra.GARG),
            recommendedVeda = Veda.SAMVEDA,
            recommendedUpaveda = Upaveda.GANDHARVAVEDA,
            recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव",
            recommendedIshta = "योगेश्वर भगवान श्रीकृष्ण",
            recommendedKuladevata = "भगवान श्रीकृष्ण एवं बलराम जी",
            recommendedKuladevi = "माँ योगमाया / विंध्यवासिनी माता",
            recommendedGramDevata = "श्री गोवर्धन देव / डीह बाबा"
        ),
        SamajEntry(
            id = "samaj_lodhi",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "लोधी / लोधा समाज",
            surnames = listOf("लोधी", "लोधा", "वर्मा", "ठाकुर", "राजपूत-लोधी", "पटेल"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "चंद्रवंशी / अवंती लोधी कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "भगवान श्री शिव एवं श्रीराम",
            recommendedKuladevata = "श्री महादेव जी",
            recommendedKuladevi = "माँ विंध्यवासिनी एवं नर्मदा माता",
            recommendedGramDevata = "श्री सिद्ध बाबा व हरदौल बाबा"
        ),
        SamajEntry(
            id = "samaj_jat",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "जाट समाज",
            surnames = listOf("जाट", "चौधरी", "मलिक", "बाली", "पूनिया", "सहारन", "जाखड़", "ढिल्लों"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "सूर्यवंशी / शिवगोत्रीय जाट कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VASISHTHA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "भगवान शिव एवं सत्यवादी तेजाजी महाराज",
            recommendedKuladevata = "श्री वीर तेजाजी महाराज एवं शिवजी",
            recommendedKuladevi = "माँ दुर्गा / जीण माता",
            recommendedGramDevata = "श्री भूमिया जी / खेड़ा बाबा"
        ),
        SamajEntry(
            id = "samaj_gurjar",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "गुर्जर समाज",
            surnames = listOf("गुर्जर", "भाटी", "नागर", "कसाना", "तँवर", "चंदीला", "बैंसला"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "सूर्यवंशी / गुर्जर-प्रतिहार कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.GAUTAM),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "सवाई भोज व देवनारायण भगवान परंपरा",
            recommendedIshta = "भगवान श्री देवनारायण (विष्णु अवतार)",
            recommendedKuladevata = "श्री देवनारायण भगवान",
            recommendedKuladevi = "माँ चामुण्डा एवं कैला देवी",
            recommendedGramDevata = "श्री भैरव बाबा व भूमिया जी",
            originalFounder = "मूल प्रतापी सम्राट 'सम्राट मिहिर भोज (गुर्जर-प्रतिहार)' व प्राचीन सनातन क्षत्रिय परंपरा",
            notableDescendants = "सम्राट मिहिर भोज (गुर्जर-प्रतिहार), सम्राट नागभट्ट एवं लोकदेवता 'सवाई भोज / भगवान श्री देवनारायण जी'"
        ),
        SamajEntry(
            id = "samaj_vishwakarma",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "विश्वकर्मा समाज (सुतार / लोहार / शिल्पी)",
            surnames = listOf("विश्वकर्मा", "शर्मा", "सुतार", "लोहार", "मिस्त्री", "पांचाल", "सोनी", "ताम्रकार"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "श्री विश्वकर्मा पंचऋषि कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.SHANDILYA, RishiGotra.GAUTAM),
            recommendedVeda = Veda.ATHARVAVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "भगवान श्री विश्वकर्मा जी एवं पंचर्षि परंपरा",
            recommendedIshta = "सृष्टि शिल्पी भगवान श्री विश्वकर्मा जी",
            recommendedKuladevata = "भगवान श्री विश्वकर्मा जी",
            recommendedKuladevi = "माँ गायत्री एवं माँ अम्बा",
            recommendedGramDevata = "श्री कालभैरव व खेत्रपाल जी"
        ),
        SamajEntry(
            id = "samaj_prajapati",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "प्रजापति / कुम्हार समाज",
            surnames = listOf("प्रजापति", "कुम्हार", "प्रजापत", "वर्मा", "चक्रधारी"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "महाराज दक्ष प्रजापति एवं श्री यादे कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.GAUTAM),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "भगवान शिव एवं भक्त गोरा कुम्हार जी",
            recommendedKuladevata = "श्री महादेव एवं दक्ष प्रजापति",
            recommendedKuladevi = "श्री यादे माता एवं माँ चामुण्डा",
            recommendedGramDevata = "श्री ठाकुर देव / भैरव जी"
        ),
        SamajEntry(
            id = "samaj_gond",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "गोंड / आदिवासी सनातन समाज",
            surnames = listOf("गोंड", "मरकाम", "नेताम", "ध्रुव", "उइके", "टेकाम", "मंडावी", "कोराम", "पोटावी"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "गोंडवाना सनातन व बड़ादेव परंपरा",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "बड़ादेव (शंभु शेक) एवं सनातन सद्गुरु",
            recommendedIshta = "बड़ादेव (सदाशिव) एवं माँ दंतेश्वरी",
            recommendedKuladevata = "श्री बड़ादेव (महादेव) एवं बूढ़ादेव",
            recommendedKuladevi = "माँ दंतेश्वरी एवं माँ महामाया",
            recommendedGramDevata = "श्री ठाकुर देव, दूल्हादेव व खेरमाई माता"
        ),
        SamajEntry(
            id = "samaj_nishad",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "निषाद / केवट / मल्लाह / कश्यप समाज",
            surnames = listOf("निषाद", "केवट", "मल्लाह", "कश्यप", "मांझी", "धीवर", "बिंद", "रायकवार"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "महाराज गुह निषादराज सनातनी कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.SHANDILYA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "महर्षि कश्यप एवं प्रभु श्रीराम सखा निषादराज",
            recommendedIshta = "प्रभु श्रीराम एवं माँ गंगा जी",
            recommendedKuladevata = "निषादराज गुह एवं महर्षि कश्यप जी",
            recommendedKuladevi = "माँ गंगा, माँ नर्मदा एवं विंध्यवासिनी माता",
            recommendedGramDevata = "श्री घाट बाबा / डीह बाबा"
        ),
        SamajEntry(
            id = "samaj_sindhi",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "सिंधी समाज (झूलेलाल व नानक परंपरा)",
            surnames = listOf("आडवाणी", "सिंधी", "लालवानी", "मोटवानी", "हिंदूजा", "रोहरा", "माखिजा", "तुलसियानी", "बत्रा", "छबरिया"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "वरुणदेव श्री झूलेलाल व सिंधु सनातन कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.GAUTAM),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "श्री गुरु नानक देव जी, साईं कंवरराम एवं इष्टदेव श्री झूलेलाल जी",
            recommendedIshta = "भगवान श्री झूलेलाल जी (उडेरोलाल) एवं श्रीराम",
            recommendedKuladevata = "वरुणावतार भगवान श्री झूलेलाल जी",
            recommendedKuladevi = "माँ हिंगलाज भवानी व माता काली",
            recommendedGramDevata = "श्री वरुण जल-स्थान देव व खेड़ा बाबा"
        ),
        SamajEntry(
            id = "samaj_labana",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "लबाना / लबाणा समाज",
            surnames = listOf("लबाना", "नायक", "राठौड़-लबाना", "चौहान-लबाना", "पवार", "बडतिया", "बकरावत", "लबाणा"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "बाबा माखन शाह लबाणा व राठौड़-सूर्यवंश कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VASISHTHA, RishiGotra.VATSA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "बाबा माखन शाह लबाणा जी एवं सद्गुरु परंपरा",
            recommendedIshta = "प्रभु श्रीराम एवं सद्गुरु कृपा",
            recommendedKuladevata = "श्री महादेव व बाबा माखन शाह स्मरण",
            recommendedKuladevi = "माँ दुर्गा, बाणमाता व चामुंडा माता",
            recommendedGramDevata = "श्री खेत्रपाल जी व खेड़ा बाबा"
        ),
        SamajEntry(
            id = "samaj_khatri",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "खत्री समाज (सूर्यवंशी / चंद्रवंशी खत्री)",
            surnames = listOf("कपूर", "खन्ना", "मल्होत्रा", "चोपड़ा", "सेठी", "मेहरा", "बेदी", "सोधी", "कोहली", "तलुवार", "बग्गा", "टंडन"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "सूर्यवंशी / चंद्रवंशी खत्री कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KAUSHIK, RishiGotra.BHARDWAJ, RishiGotra.KASHYAPA, RishiGotra.VASISHTHA),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य एवं सनातन गुरु परंपरा",
            recommendedIshta = "माँ वैष्णो देवी, श्रीराम एवं श्री महादेव",
            recommendedKuladevata = "श्री रघुनाथ जी व श्री शिवजी",
            recommendedKuladevi = "माँ वैष्णो देवी, माँ ज्वाला जी एवं चिंतपूर्णी माता",
            recommendedGramDevata = "श्री सिद्ध बाबा व कालभैरव जी"
        ),
        SamajEntry(
            id = "samaj_ror",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "रोड़ समाज (राजा रुरु / रोड़ सनातन कुल)",
            surnames = listOf("रोड़", "तूर", "कादियान", "बधाल", "खोखर", "मेहला", "कल्याण", "चौहान-रोड़", "लाठर", "सागवाल"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "रोड़ सनातन प्राचीन क्षत्रिय कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VATSA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "भगवान श्री महादेव एवं माता दुर्गा",
            recommendedKuladevata = "श्री कालभैरव एवं महादेव जी",
            recommendedKuladevi = "माँ शाकंभरी, माँ दुर्गा एवं काली माता",
            recommendedGramDevata = "श्री खेड़ा बाबा / दादा खेड़ा व खेत्रपाल जी",
            originalFounder = "प्राचीन क्षत्रिय सम्राट 'राजा रुरु (राजा रोड़)'",
            notableDescendants = "रोड़ सनातन क्षत्रिय वंशज (हरियाणा-उत्तराखंड-महाराष्ट्र परंपरा के वीर पूर्वज)"
        ),
        SamajEntry(
            id = "samaj_maratha",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "मराठा समाज (९६ कुली क्षत्रिय वंश)",
            surnames = listOf("मराठा", "भोसले", "शिंदे", "गायकवाड़", "पवार", "जाधव", "मोरे", "सावंत", "देशमुख", "कदम"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "९६ कुली क्षत्रिय वंश (सूर्यवंश / चंद्रवंश मराठा कुल)",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.KAUSHIK, RishiGotra.BHARDWAJ, RishiGotra.VASISHTHA),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "समर्थ रामदास स्वामी व संत तुकाराम महाराज परंपरा",
            recommendedIshta = "माँ तुलजा भवानी एवं श्री खंडोबा (मल्हारी मार्तण्ड)",
            recommendedKuladevata = "श्री खंडोबा (मल्हारी मार्तण्ड) व श्री महादेव",
            recommendedKuladevi = "माँ तुलजा भवानी एवं कोल्हापुर महालक्ष्मी",
            recommendedGramDevata = "श्री भैरोबा व मारुति राया",
            originalFounder = "९६ कुली क्षत्रिय वंश एवं शहाजी राजे भोसले परंपरा",
            notableDescendants = "हिंदवी स्वराज्य संस्थापक 'छत्रपति शिवाजी महाराज', छत्रपति संभाजी महाराज एवं महादजी शिंदे",
            historyClarityNote = "मराठा समाज ९६ कुली क्षत्रिय वंश एवं छत्रपति शिवाजी महाराज की पावन धर्म-रक्षक परंपरा से जुड़ा है।"
        ),

        // 6. मध्य प्रदेश अंचल (Madhya Pradesh)
        SamajEntry(
            id = "mp_patidar_khati",
            groupTitle = "मध्य प्रदेश अंचल",
            samajName = "मालवी-निमाड़ी पाटीदार व खाती समाज",
            surnames = listOf("पाटीदार", "खाती", "पटेल", "वर्मा", "चौधरी", "धाकड़"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "मालवा-निमाड़ सनातन कृषक कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.GAUTAM),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "परम पूज्य संत सिंगाजी महाराज परंपरा",
            recommendedIshta = "बाबा श्री महाकालेश्वर एवं संत सिंगाजी महाराज",
            recommendedKuladevata = "बाबा श्री महाकालेश्वर व संत सिंगाजी महाराज",
            recommendedKuladevi = "माता हरसिद्धि (उज्जैन) एवं माँ उमिया",
            recommendedGramDevata = "श्री भैरव बाबा व खेड़ापति हनुमान जी"
        ),
        SamajEntry(
            id = "mp_dangi_sondhiya_kirar",
            groupTitle = "मध्य प्रदेश अंचल",
            samajName = "दांगी, सोंधिया, भिलाला व किरार समाज",
            surnames = listOf("दांगी", "सोंधिया", "भिलाला", "किरार", "रघुवंशी", "मीणा", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "मालवा-चंबल-विंध्य सनातन कुल",
            recommendedSampradaya = Sampradaya.SHAKTA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VASISHTHA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "बाबा महाकालेश्वर एवं माँ चामुंडा",
            recommendedKuladevata = "बाबा श्री महाकालेश्वर एवं श्री भैरव जी",
            recommendedKuladevi = "माता चामुंडा (देवास), माता शारदा (मैहर) व माता बिजासन",
            recommendedGramDevata = "श्री खेत्रपाल जी व कालभैरव जी"
        ),
        SamajEntry(
            id = "mp_lodhi_bundela_baghel",
            groupTitle = "मध्य प्रदेश अंचल",
            samajName = "लोधी-बुंदेला-बघेल समाज (बुंदेलखंड व बघेलखंड)",
            surnames = listOf("लोधी", "बुंदेला", "बघेल", "जूदेव", "ठाकुर", "वर्मा", "सिंह"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "बुंदेलखंड-बघेलखंड कुल परंपरा",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.CHANDRAYANA, RishiGotra.VYAGHRAPAD, RishiGotra.KASHYAPA),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "ओरछा श्री रामराजा सरकार परंपरा सद्गुरु",
            recommendedIshta = "ओरछा के श्री रामराजा सरकार एवं माँ पीताम्बरा",
            recommendedKuladevata = "श्री रामराजा सरकार (ओरछा) एवं महामृत्युंजय महादेव",
            recommendedKuladevi = "माता पीताम्बरा (दतिया) एवं माँ विंध्यवासिनी",
            recommendedGramDevata = "श्री हरदौल बाबा व सिद्ध बाबा"
        ),
        SamajEntry(
            id = "mp_gond_korku_baiga",
            groupTitle = "मध्य प्रदेश अंचल",
            samajName = "गोंड-कोरकू-बैगा समाज",
            surnames = listOf("गोंड", "कोरकू", "बैगा", "मरकाम", "धुर्वे", "उइके", "परते", "टेकाम", "कासदेकर"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "गोंडवाना-सतपुड़ा-अमरकंटक सनातन कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "श्री बड़ादेव महादेव एवं सनातन सद्गुरु",
            recommendedIshta = "श्री बड़ादेव महादेव एवं माँ नर्मदा",
            recommendedKuladevata = "श्री बड़ादेव महादेव व बूढ़ादेव",
            recommendedKuladevi = "माँ नर्मदा एवं खेरमाई माता",
            recommendedGramDevata = "श्री ठाकुर देव व दूल्हादेव"
        ),

        // 7. ओडिशा / उत्कल अंचल (Odisha)
        SamajEntry(
            id = "odisha_khandayat",
            groupTitle = "ओडिशा / उत्कल अंचल",
            samajName = "खंडायत क्षत्रिय समाज (ओडिशा)",
            surnames = listOf("खंडायत", "राउतराय", "सामंतराय", "बलियर्सिंह", "स्वाँई", "जेना", "बिस्वाल", "नायक"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "उत्कल खंडायत क्षत्रिय कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.ATRI),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "महाप्रभु श्री जगन्नाथ जी एवं गोवर्धन मठ पुरी परंपरा",
            recommendedIshta = "महाप्रभु श्री जगन्नाथ जी (पुरी) व भगवान लिंगराज",
            recommendedKuladevata = "महाप्रभु श्री जगन्नाथ जी व भगवान लिंगराज महादेव",
            recommendedKuladevi = "माता विरजा देवी (जाजपुर) एवं माँ मंगला",
            recommendedGramDevata = "श्री ग्रामेश्वर महादेव व क्षेत्रपाल जी"
        ),
        SamajEntry(
            id = "odisha_utkal_brahmin",
            groupTitle = "ओडिशा / उत्कल अंचल",
            samajName = "उत्कल ब्राह्मण समाज",
            surnames = listOf("पांडा", "मिश्रा", "त्रिपाठी", "महापात्र", "सत्पथी", "रथ", "दाश", "नंदा", "पंडा"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "उत्कल श्रोत्रिय ब्राह्मण कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.KASHYAPA, RishiGotra.SHANDILYA, RishiGotra.ATRI),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "जगद्गुरु शंकराचार्य स्वामी श्री निश्चलानंद सरस्वती जी महाराज (गोवर्धन पीठ पुरी)",
            recommendedIshta = "महाप्रभु श्री जगन्नाथ जी व भगवान लिंगराज",
            recommendedKuladevata = "महाप्रभु श्री जगन्नाथ जी एवं भगवान लिंगराज",
            recommendedKuladevi = "माता विमला देवी एवं माता विरजा देवी",
            recommendedGramDevata = "श्री क्षेत्रपाल एवं ग्रामेश्वर महादेव",
            recommendedPeetha = com.example.model.SmartaPeetha.PURI
        ),
        SamajEntry(
            id = "odisha_karan_kayastha",
            groupTitle = "ओडिशा / उत्कल अंचल",
            samajName = "करण कायस्थ समाज (ओडिशा)",
            surnames = listOf("पटनायक", "मोहंती", "महंती", "कानूनगो", "दास", "बेहेरा"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "उत्कल करण कायस्थ कुल (चित्रगुप्त वंश)",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "श्री चित्रगुप्त महाराज एवं गोवर्धन पीठ पुरी परंपरा",
            recommendedIshta = "भगवान श्री चित्रगुप्त एवं महाप्रभु श्री जगन्नाथ जी",
            recommendedKuladevata = "श्री चित्रगुप्त जी एवं श्री जगन्नाथ जी",
            recommendedKuladevi = "माँ कटक चण्डी एवं माता विमला देवी",
            recommendedGramDevata = "श्री ग्रामेश्वर महादेव व क्षेत्रपाल जी"
        ),
        SamajEntry(
            id = "odisha_gopal_shabar_santhal",
            groupTitle = "ओडिशा / उत्कल अंचल",
            samajName = "गोपाल यादव व शबर / संथाल समाज (ओडिशा)",
            surnames = listOf("गोपाल", "यादव", "राउत", "बेहेरा", "शबर", "संथाल", "मुर्मू", "सोरेन", "मांझी"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "उत्कल नीलमाधव-समलेश्वरी सनातन कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "नीलमाधव श्री जगन्नाथ जी एवं सद्गुरु परंपरा",
            recommendedIshta = "नीलमाधव श्री जगन्नाथ जी एवं श्रीकृष्ण",
            recommendedKuladevata = "नीलमाधव श्री जगन्नाथ जी",
            recommendedKuladevi = "माता समलेश्वरी (संबलपुर) एवं माँ जाहेरा-भवानी",
            recommendedGramDevata = "श्री ठाकुरानी व ग्राम रक्षक देवता"
        ),

        // 8. दक्षिण भारत अंचल (कर्नाटक, आंध्र-तेलंगाना, तमिलनाडु एवं केरल)
        SamajEntry(
            id = "south_ka_lingayat",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "कर्नाटक — लिंगायत / वीरशैव समाज",
            surnames = listOf("लिंगायत", "वीरशैव", "गौड़ा", "पाटिल", "शेट्टर", "हिरेमठ", "अंगड़ी", "कुलबर्गी"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "जगद्गुरु बसवेश्वर एवं पञ्चाचार्य वीरशैव परंपरा",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.KRISHNA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "महात्मा श्री बसवेश्वर जी एवं पञ्चाचार्य परंपरा",
            recommendedIshta = "इष्टलिंग महादेव एवं श्री बसवेश्वर",
            recommendedKuladevata = "इष्टलिंग महादेव एवं बसवेश्वर स्वामी",
            recommendedKuladevi = "माँ पार्वती एवं अक्कमहादेवी स्मरण",
            recommendedGramDevata = "श्री वीरभद्र स्वामी व ग्राम देवता"
        ),
        SamajEntry(
            id = "south_ka_vokkaliga",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "कर्नाटक — वोक्कालिगा समाज",
            surnames = listOf("वोक्कालिगा", "गौड़ा", "केम्पेगौड़ा", "हेगड़े", "पुट्टन्ना"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "आदिचुंचनगिरि सनातन कृषक कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.KRISHNA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "श्री आदिचुंचनगिरि मठ नाथ परंपरा सद्गुरु",
            recommendedIshta = "श्री कालभैरवनाथ स्वामी एवं माता चामुंडेश्वरी",
            recommendedKuladevata = "श्री कालभैरवनाथ स्वामी (आदिचुंचनगिरि)",
            recommendedKuladevi = "माता चामुंडेश्वरी (मैसूर)",
            recommendedGramDevata = "श्री कालभैरव जी व मरियम्मा माता"
        ),
        SamajEntry(
            id = "south_ka_bunt_kodava_brahmin",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "कर्नाटक — बंट-कोडावा व माध्व/स्मार्त ब्राह्मण",
            surnames = listOf("बंट", "शेट्टी", "राय", "हेगड़े", "कोडावा", "बोपन्ना", "करियप्पा", "राव", "भट", "कामथ", "आचार्य"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "तुलुनाडु-कोडागु एवं शृंगेरी-उडुपी परंपरा",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.VASISHTHA, RishiGotra.ATRI),
            recommendedVeda = Veda.KRISHNA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "शृंगेरी शारदा पीठ एवं उडुपी माध्व आचार्य परंपरा",
            recommendedIshta = "भगवान श्री मंजूनाथ व उडुपी श्री कृष्ण",
            recommendedKuladevata = "भगवान श्री मंजूनाथ (धर्मस्थल) एवं उडुपी श्री कृष्ण",
            recommendedKuladevi = "माता मूकाम्बिका (कोल्लूर) एवं माँ शारदा (शृंगेरी)",
            recommendedGramDevata = "श्री क्षेत्रपाल एवं स्थान दैव",
            recommendedPeetha = com.example.model.SmartaPeetha.SHRINGARI
        ),
        SamajEntry(
            id = "south_ap_ts_reddy_kamma_raju",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "आंध्र-तेलंगाना — रेड्डी, कम्मा, कापू, वेलमा व राजू",
            surnames = listOf("रेड्डी", "कम्मा", "नायडू", "कापू", "वेलमा", "राजू", "वर्मा", "चौधरी", "राव"),
            varnaCategory = VarnaCategory.KSHATRIYA,
            defaultVamsa = "तेलुगु सनातन राजन्य व कृषक कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.VASISHTHA, RishiGotra.ATRI),
            recommendedVeda = Veda.KRISHNA_YAJURVEDA,
            recommendedUpaveda = Upaveda.DHANURVEDA,
            recommendedGuru = "तिरुमला-श्रीशैलम वैदिक सद्गुरु परंपरा",
            recommendedIshta = "भगवान श्री वेंकटेश्वर (तिरुपति बालाजी) व श्रीशैलम मल्लिकार्जुन",
            recommendedKuladevata = "भगवान श्री वेंकटेश्वर बालाजी, मल्लिकार्जुन व नरसिंह स्वामी",
            recommendedKuladevi = "माता कनक दुर्गा (विजयवाड़ा) एवं माता पद्मावती",
            recommendedGramDevata = "श्री आंजनेय स्वामी (हनुमान जी) व ग्राम देवता"
        ),
        SamajEntry(
            id = "south_ap_ts_arya_vaishya",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "आंध्र-तेलंगाना — आर्य वैश्य / कोमती समाज",
            surnames = listOf("कोमती", "आर्य वैश्य", "गुप्ता", "शेट्टी", "चेट्टी", "बालाजी", "राव"),
            varnaCategory = VarnaCategory.VAISHYA,
            defaultVamsa = "माता वासवी कन्यका परमेश्वरी आर्य वैश्य कुल",
            recommendedSampradaya = Sampradaya.VAISHNAVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.BHARDWAJ, RishiGotra.GARG),
            recommendedVeda = Veda.KRISHNA_YAJURVEDA,
            recommendedUpaveda = Upaveda.STHAPATYAVEDA,
            recommendedGuru = "माता वासवी कन्यका परमेश्वरी परंपरा सद्गुरु",
            recommendedIshta = "माता वासवी कन्यका परमेश्वरी एवं श्री वेंकटेश्वर बालाजी",
            recommendedKuladevata = "भगवान श्री वेंकटेश्वर व श्री नगरेश्वर स्वामी",
            recommendedKuladevi = "माता वासवी कन्यका परमेश्वरी एवं माता कनक दुर्गा",
            recommendedGramDevata = "श्री आंजनेय स्वामी व क्षेत्रपाल"
        ),
        SamajEntry(
            id = "south_tn_communities",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "तमिलनाडु — मुदलियार, पिल्लई, चेट्टियार, नाडार, थेवर, वन्नियार व गौंडर",
            surnames = listOf("मुदलियार", "पिल्लई", "चेट्टियार", "नाडार", "थेवर", "वन्नियार", "गौंडर", "मूपनार"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "तमिल शैव-सिद्धांत सनातन कुल",
            recommendedSampradaya = Sampradaya.SHAIVA,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.SHANDILYA, RishiGotra.BHARDWAJ),
            recommendedVeda = Veda.SAMVEDA,
            recommendedUpaveda = Upaveda.GANDHARVAVEDA,
            recommendedGuru = "नायनमार संत एवं तमिल शैव-सिद्धांत गुरु परंपरा",
            recommendedIshta = "भगवान श्री मुरुगन एवं श्री मीनाक्षी-सुंदरेश्वर",
            recommendedKuladevata = "भगवान श्री मुरुगन (कार्तिकेय) व श्री सुंदरेश्वर महादेव",
            recommendedKuladevi = "माता मीनाक्षी एवं माता मरियम्मा / भद्रकाली",
            recommendedGramDevata = "ग्राम रक्षक श्री अय्यनार स्वामी एवं करुप्पा स्वामी"
        ),
        SamajEntry(
            id = "south_tn_iyer_iyengar",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "तमिलनाडु — अय्यर व अय्यंगार ब्राह्मण",
            surnames = listOf("अय्यर", "अय्यंगार", "सुब्रमण्यम", "शास्त्री", "रामास्वामी", "वेंकटरमन", "राघवन"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "कांची स्मार्त व श्रीवैष्णव रामानुज कुल",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.BHARDWAJ, RishiGotra.KASHYAPA, RishiGotra.KAUSHIK, RishiGotra.SHANDILYA),
            recommendedVeda = Veda.SAMVEDA,
            recommendedUpaveda = Upaveda.GANDHARVAVEDA,
            recommendedGuru = "कांची कामकोटि पीठ एवं श्री रामानुजाचार्य परंपरा",
            recommendedIshta = "श्री मीनाक्षी-सुंदरेश्वर, श्री रंगनाथ स्वामी व श्री मुरुगन",
            recommendedKuladevata = "श्री रंगनाथ स्वामी (श्रीरंगम) व सुंदरेश्वर महादेव",
            recommendedKuladevi = "माँ कामाक्षी (कांचीपुरम) एवं श्री मीनाक्षी माता",
            recommendedGramDevata = "ग्राम रक्षक श्री अय्यनार स्वामी",
            recommendedPeetha = com.example.model.SmartaPeetha.SHRINGARI
        ),
        SamajEntry(
            id = "south_kl_nair_ezhava_namboodiri",
            groupTitle = "दक्षिण भारत अंचल",
            samajName = "केरल — नायर, एझावा, मेनन व नंबूदरी ब्राह्मण",
            surnames = listOf("नायर", "एझावा", "मेनन", "नंबूदरी", "नंबूदिरीपाद", "पिल्लै", "पणिक्कर", "कुरुप"),
            varnaCategory = VarnaCategory.BRAHMIN,
            defaultVamsa = "कालड़ी आदि शंकराचार्य एवं केरल सनातन परंपरा",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.VISHWAMITRA, RishiGotra.BHARDWAJ, RishiGotra.ATRI),
            recommendedVeda = Veda.RIGVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "कालड़ी आदि शंकराचार्य एवं श्री नारायण गुरु परंपरा",
            recommendedIshta = "भगवान श्री अय्यप्पा स्वामी, श्री गुरुवायुरप्पन व श्री पद्मनाभस्वामी",
            recommendedKuladevata = "भगवान श्री अय्यप्पा (सबरीमाला), गुरुवायुरप्पन व पद्मनाभस्वामी",
            recommendedKuladevi = "माता भगवती (चोट्टानिक्करा व अट्टुकल भगवती)",
            recommendedGramDevata = "श्री शास्ता (अय्यनार) एवं नागदेव कावु स्थान",
            recommendedPeetha = com.example.model.SmartaPeetha.SHRINGARI
        ),

        SamajEntry(
            id = "samaj_custom",
            groupTitle = "अन्य सनातनी समाज",
            samajName = "अन्य समाज / जाति स्वयं लिखें",
            surnames = listOf("अन्य"),
            varnaCategory = VarnaCategory.SAMANYA_SANATANI,
            defaultVamsa = "सनातन धर्म कुल परंपरा",
            recommendedSampradaya = Sampradaya.SMARTA_SHANKAR,
            suggestedGotras = listOf(RishiGotra.KASHYAPA, RishiGotra.UNKNOWN),
            recommendedVeda = Veda.SHUKLA_YAJURVEDA,
            recommendedUpaveda = Upaveda.AYURVEDA,
            recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान",
            recommendedIshta = "प्रभु श्रीराम / सदाशिव / जगदम्बा",
            recommendedKuladevata = "श्री एकलिंगनाथ महादेव / कुलदेवता",
            recommendedKuladevi = "माँ दुर्गा / कुलदेवी",
            recommendedGramDevata = "श्री ग्राम देवता / क्षेत्रपाल जी"
        )
    )

    val regionalCatalogs: List<RegionalDeityCatalog> = listOf(
        RegionalDeityCatalog(
            stateName = "छत्तीसगढ़",
            kuladevis = listOf(
                "माँ महामाया (रतनपुर)",
                "माँ दंतेश्वरी (दंतेवाड़ा)",
                "माँ बम्लेश्वरी (डोंगरगढ़)",
                "माँ चंद्रहासिनी",
                "माँ पीताम्बरा व बाणमाता",
                "माँ कर्मा देवी"
            ),
            kuladevatasAndGurus = listOf(
                "श्री एकलिंगनाथ महादेव",
                "गुरु घासीदास बाबा जी (गिरौदपुरी)",
                "सद्गुरु कबीर साहेब व धर्मदास साहेब",
                "श्री राजीव लोचन व कुलेश्वर महादेव",
                "श्री बड़ादेव / बूढ़ादेव",
                "श्री कालभैरव व हनुमान जी"
            ),
            gramDevatas = listOf(
                "श्री ठाकुर देव",
                "श्री खेत्रपाल जी",
                "माँ शीतला व खेरमाई",
                "श्री दूल्हादेव व भैरव बाबा"
            )
        ),
        RegionalDeityCatalog(
            stateName = "मध्यप्रदेश",
            kuladevis = listOf(
                "माँ पीताम्बरा (दतिया)",
                "माँ हरसिद्धि (उज्जैन)",
                "माँ शारदा (मैहर)",
                "माँ नर्मदा व बिजासन माता",
                "माँ चामुण्डा (देवास)",
                "माँ विंध्यवासिनी, बाणमाता व महिषासुरमर्दिनी"
            ),
            kuladevatasAndGurus = listOf(
                "बाबा श्री महाकालेश्वर महादेव",
                "श्री रामराजा सरकार (ओरछा)",
                "संत सिंगाजी महाराज",
                "श्री बड़ादेव महादेव व ओंकारेश्वर",
                "श्री एकलिंगनाथ महादेव",
                "श्री कालभैरव व हनुमान जी"
            ),
            gramDevatas = listOf(
                "श्री खेत्रपाल जी",
                "श्री हरदौल बाबा",
                "श्री सिद्ध बाबा / खेड़ापति हनुमान",
                "श्री ठाकुर देव व भैरव बाबा"
            )
        ),
        RegionalDeityCatalog(
            stateName = "ओडिशा (उत्कल)",
            kuladevis = listOf(
                "माता विरजा देवी (जाजपुर)",
                "माता विमला देवी (पुरी)",
                "माता समलेश्वरी (संबलपुर)",
                "माँ कटक चण्डी व मंगला माता"
            ),
            kuladevatasAndGurus = listOf(
                "महाप्रभु श्री जगन्नाथ जी (पुरी)",
                "भगवान श्री लिंगराज महादेव",
                "नीलमाधव महाप्रभु व चित्रगुप्त जी",
                "गोवर्धन पीठ पुरी शंकराचार्य परंपरा"
            ),
            gramDevatas = listOf(
                "श्री ग्रामेश्वर महादेव",
                "श्री ठाकुरानी माता",
                "श्री क्षेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "कर्नाटक",
            kuladevis = listOf(
                "माता चामुंडेश्वरी (मैसूर)",
                "माता मूकाम्बिका (कोल्लूर)",
                "माँ शारदाम्बा (शृंगेरी)",
                "माँ मरियम्मा व दुर्गा परमेश्वरी"
            ),
            kuladevatasAndGurus = listOf(
                "इष्टलिंग महादेव व श्री बसवेश्वर",
                "श्री कालभैरवनाथ (आदिचुंचनगिरि)",
                "भगवान श्री मंजूनाथ (धर्मस्थल)",
                "उडुपी श्री कृष्ण व शृंगेरी शारदा पीठ"
            ),
            gramDevatas = listOf(
                "श्री वीरभद्र स्वामी",
                "श्री कालभैरव व क्षेत्रपाल",
                "श्री ग्राम दैव"
            )
        ),
        RegionalDeityCatalog(
            stateName = "आंध्र-तेलंगाना",
            kuladevis = listOf(
                "माता कनक दुर्गा (विजयवाड़ा)",
                "माता वासवी कन्यका परमेश्वरी",
                "माता पद्मावती व भ्रामराम्बा देवी"
            ),
            kuladevatasAndGurus = listOf(
                "भगवान श्री वेंकटेश्वर (तिरुपति बालाजी)",
                "श्रीशैलम मल्लिकार्जुन स्वामी",
                "भगवान श्री लक्ष्मी नरसिंह स्वामी"
            ),
            gramDevatas = listOf(
                "श्री आंजनेय स्वामी (हनुमान जी)",
                "श्री पोलेरम्मा व ग्राम देवुलु",
                "श्री क्षेत्रपाल"
            )
        ),
        RegionalDeityCatalog(
            stateName = "तमिलनाडु",
            kuladevis = listOf(
                "माता मीनाक्षी (मदुरै)",
                "माता कामाक्षी (कांचीपुरम)",
                "माँ मरियम्मा व भद्रकाली"
            ),
            kuladevatasAndGurus = listOf(
                "भगवान श्री मुरुगन स्वामी",
                "श्री मीनाक्षी-सुंदरेश्वर महादेव",
                "श्री रंगनाथ स्वामी (श्रीरंगम)",
                "कांची कामकोटि व श्री रामानुज परंपरा"
            ),
            gramDevatas = listOf(
                "ग्राम रक्षक श्री अय्यनार स्वामी",
                "श्री करुप्पा स्वामी",
                "श्री ग्राम मुनीस्वरन"
            )
        ),
        RegionalDeityCatalog(
            stateName = "केरल",
            kuladevis = listOf(
                "माता चोट्टानिक्करा भगवती",
                "माता अट्टुकल भगवती",
                "माँ श्री शारदा व मूकम्बिका"
            ),
            kuladevatasAndGurus = listOf(
                "भगवान श्री अय्यप्पा स्वामी (सबरीमाला)",
                "भगवान श्री गुरुवायुरप्पन (श्रीकृष्ण)",
                "भगवान श्री पद्मनाभस्वामी",
                "कालड़ी आदि शंकराचार्य परंपरा"
            ),
            gramDevatas = listOf(
                "श्री शास्ता (अय्यनार)",
                "श्री नागदेव (कावु) स्थान",
                "श्री मुथप्पन देव"
            )
        ),
        RegionalDeityCatalog(
            stateName = "राजस्थान",
            kuladevis = listOf(
                "माँ बाणमाता (चित्तौड़गढ़)",
                "माँ नागणेची (मारवाड़)",
                "माँ करणी माता व तनोट माता",
                "माँ चामुण्डा व आशापुरा माता",
                "माँ जमवाय व शाकम्भरी माता",
                "माँ जीण माता व शीला देवी"
            ),
            kuladevatasAndGurus = listOf(
                "श्री एकलिंगनाथ महादेव (मेवाड़)",
                "श्री श्रीनाथजी व गोविन्ददेव जी",
                "श्री खाटू श्याम जी व सालासर बालाजी",
                "श्री तेजाजी महाराज व रामदेव जी",
                "श्री कालभैरव जी",
                "श्री हनुमान जी"
            ),
            gramDevatas = listOf(
                "श्री खेत्रपाल जी (क्षेत्रपाल)",
                "श्री भूमिया जी",
                "श्री गोगाजी महाराज",
                "श्री झुंझार जी / भैरुंजी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "महाराष्ट्र",
            kuladevis = listOf(
                "माँ तुलजा भवानी",
                "श्री महालक्ष्मी (कोल्हापुर अम्बाबाई)",
                "माँ सप्तशृंगी व रेणुका माता",
                "माँ एकवीरा व जोगेश्वरी माता",
                "माँ शान्तादुर्गा"
            ),
            kuladevatasAndGurus = listOf(
                "श्री खंडोबा (मल्हारी मार्तण्ड)",
                "श्री विठ्ठल-रखुमाई (पंढरपुर)",
                "श्री ज्योतिबा व श्री दत्तात्रेय",
                "श्री महागणपति (अष्टविनायक)",
                "श्री कालभैरव व मारुति राया"
            ),
            gramDevatas = listOf(
                "श्री भैरोबा (ग्रामदैवत)",
                "श्री वेतोबा व मारुति राया",
                "श्री खेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "उत्तर प्रदेश",
            kuladevis = listOf(
                "माँ विंध्यवासिनी (विंध्याचल)",
                "माँ पीताम्बरा व अन्नपूर्णा माता",
                "माँ शाकम्भरी देवी",
                "माँ दुर्गा व काली माता",
                "माँ तुलसी व गायत्री माता"
            ),
            kuladevatasAndGurus = listOf(
                "श्री काशी विश्वनाथ महादेव",
                "प्रभु श्री रामलला (अयोध्या)",
                "श्री बांकेबिहारी व श्रीकृष्ण",
                "सद्गुरु कबीर साहेब (काशी/मगहर)",
                "श्री कालभैरव (काशी कोतवाल)",
                "श्री संकटमोचन हनुमान जी"
            ),
            gramDevatas = listOf(
                "श्री डीह बाबा (ग्राम देवता)",
                "श्री गोरैया बाबा / ब्रह्म बाबा",
                "श्री भैरव बाबा",
                "श्री खेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "बिहार",
            kuladevis = listOf(
                "माँ जानकी (सीता माता)",
                "माँ पटनदेवी व मुंडेश्वरी माता",
                "माँ उग्रतारा व थावे वाली माता",
                "माँ शीतला व छठी मैया"
            ),
            kuladevatasAndGurus = listOf(
                "बाबा श्री वैद्यनाथ / हरिहरनाथ",
                "सद्गुरु कबीर साहेब व धर्मदास साहेब",
                "श्री महावीर हनुमान जी (पटना)",
                "श्री सूर्य देव व कालभैरव जी"
            ),
            gramDevatas = listOf(
                "श्री डीहवार बाबा",
                "श्री गोसाँई जी / ब्रह्म बाबा",
                "श्री खेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "पंजाब / हरियाणा",
            kuladevis = listOf(
                "माता गुजरी जी व माता साहिब कौर स्मरण",
                "माँ चिंतपूर्णी व माता मनसा देवी",
                "माँ नैना देवी व ज्वाला जी"
            ),
            kuladevatasAndGurus = listOf(
                "शब्द-गुरु श्री गुरु ग्रंथ साहिब जी व दस गुरु साहिबान",
                "बाबा माखन शाह लबाणा व बाबा श्रीचंद जी",
                "श्री मुक्तेश्वर महादेव व हनुमान जी"
            ),
            gramDevatas = listOf(
                "निशान साहिब स्मरण व अरदास",
                "श्री खेड़ा बाबा / दादा खेड़ा",
                "श्री खेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "गुजरात",
            kuladevis = listOf(
                "माँ अम्बा (अम्बाजी)",
                "माँ खोडियार व उमिया माता",
                "माँ चामुण्डा (चोटिला)",
                "माँ आशापुरा व बहुचरा माता",
                "माँ महाकाली (पावागढ़)",
                "माता पद्मावती व माता अम्बिका देवी"
            ),
            kuladevatasAndGurus = listOf(
                "श्री सोमनाथ महादेव",
                "श्री द्वारकाधीश भगवान",
                "२४ तीर्थंकर भगवान व श्री घण्टाकर्ण महावीर जी",
                "श्री कष्टभंजन हनुमान जी (सालंगपुर)",
                "श्री कालभैरव जी"
            ),
            gramDevatas = listOf(
                "श्री क्षेत्रपाल दादा (खेत्रपाल)",
                "श्री हनुमंत दादा",
                "श्री भैरव दादा"
            )
        ),
        RegionalDeityCatalog(
            stateName = "पश्चिम बंगाल / त्रिपुरा",
            kuladevis = listOf(
                "माँ काली (कालीघाट / दक्षिणेश्वर)",
                "माँ दुर्गा एवं माँ तारा (तारापीठ)",
                "माँ त्रिपुर सुंदरी (माताबाड़ी)"
            ),
            kuladevatasAndGurus = listOf(
                "श्री चैतन्य महाप्रभु एवं श्री रामकृष्ण परमहंस",
                "श्री जगन्नाथ देव एवं श्री तारकनाथ महादेव",
                "श्री लोकनाथ बाबा एवं श्री लोकपाल देव"
            ),
            gramDevatas = listOf(
                "श्री धर्म ठाकुर एवं शीतला माता",
                "श्री ग्राम रक्षा देव / पंचानन",
                "श्री क्षेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "असम एवं पूर्वोत्तर",
            kuladevis = listOf(
                "माँ कामाख्या देवी (नीलाचल)",
                "माँ ताम्रेश्वरी एवं माँ मालिनी",
                "माँ दुर्गा एवं माँ गोविन्दजी शक्ति स्मरण"
            ),
            kuladevatasAndGurus = listOf(
                "महापुरुष श्रीमन्त शंकरदेव एवं माधवदेव",
                "श्री गोविन्दजी (मणिपुर) एवं श्री उमानंद महादेव",
                "भगवान परशुराम (परशुराम कुंड)"
            ),
            gramDevatas = listOf(
                "श्री नामघर / सत्तरा स्मरण",
                "श्री ग्राम रक्षा देव",
                "श्री क्षेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "हिमाचल / उत्तराखंड / जम्मू-कश्मीर",
            kuladevis = listOf(
                "माँ वैष्णो देवी (कटरा)",
                "माँ ज्वाला जी, नैना देवी व चामुण्डा देवी",
                "माँ नंदा देवी, धारी देवी व क्षीर भवानी"
            ),
            kuladevatasAndGurus = listOf(
                "बाबा केदारनाथ, बद्रीविशाल व रघुनाथ जी",
                "श्री गोलू देवता (न्याय देव) व महासू देवता",
                "श्री अमरनाथ महादेव एवं बाबा बालकनाथ जी"
            ),
            gramDevatas = listOf(
                "श्री गोलू देवता / देव-पालकी स्मरण",
                "श्री क्षेत्रपाल जी एवं भूमि-देवता",
                "श्री नाग देवता एवं ग्राम देव"
            )
        ),
        RegionalDeityCatalog(
            stateName = "झारखंड",
            kuladevis = listOf(
                "माँ छिन्नमस्तिका (रजरप्पा)",
                "माँ देवड़ी व माँ भद्रकाली (इटखोरी)",
                "माँ दुर्गा व माता पार्वती"
            ),
            kuladevatasAndGurus = listOf(
                "बाबा बैद्यनाथ धाम (देवघर)",
                "श्री पहाड़ी बाबा एवं श्री जगन्नाथ स्वामी",
                "धरती आबा बिरसा मुंडा एवं सद्गुरु स्मरण"
            ),
            gramDevatas = listOf(
                "श्री ग्राम ठाकुर / सरना स्थल स्मरण",
                "श्री डीह बाबा",
                "श्री क्षेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "दिल्ली",
            kuladevis = listOf(
                "माँ कालकाजी व माँ झंडेवालान देवी",
                "माँ योगमाया (महरौली)",
                "माँ कात्यायनी (छतरपुर)"
            ),
            kuladevatasAndGurus = listOf(
                "श्री हनुमान जी (कनॉट प्लेस) व नीली छतरी महादेव",
                "श्री अक्षरधाम एवं श्री बिरला मंदिर (लक्ष्मीनारायण)",
                "श्री गौरीशंकर महादेव"
            ),
            gramDevatas = listOf(
                "श्री दादा देव महाराज",
                "श्री भूमिया जी / ग्राम देवता",
                "श्री क्षेत्रपाल जी"
            )
        ),
        RegionalDeityCatalog(
            stateName = "गोवा",
            kuladevis = listOf(
                "माँ शांतादुर्गा एवं माँ महालसा नारायणी",
                "माँ महालक्ष्मी एवं माँ कामाक्षी",
                "माँ भगवती व माँ सप्तकोटेश्वर शक्ति"
            ),
            kuladevatasAndGurus = listOf(
                "श्री मंगेश महादेव",
                "श्री दामोदर देव एवं श्री देवकीकृष्ण",
                "श्री सप्तकोटेश्वर महादेव"
            ),
            gramDevatas = listOf(
                "श्री रवलनाथ एवं श्री बेताल देव",
                "श्री सातेरी देवी",
                "श्री क्षेत्रपाल जी"
            )
        )
    )

    fun searchSamaj(query: String): List<SamajEntry> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return samajEntries
        val lower = trimmed.lowercase()
        return samajEntries.filter { entry ->
            entry.searchText.lowercase().contains(lower)
        }
    }

    fun getCatalogForState(stateName: String): RegionalDeityCatalog {
        val trimmed = stateName.trim()
        val resolvedRegion = com.example.model.IndianRegions.findRegion(trimmed)
        val regionKey = resolvedRegion?.code

        val direct = regionalCatalogs.firstOrNull {
            trimmed.contains(it.stateName, ignoreCase = true) ||
                it.stateName.contains(trimmed, ignoreCase = true)
        }
        if (direct != null) return direct

        val mappedCatalogName = when (regionKey) {
            "WB", "TR" -> "पश्चिम बंगाल / त्रिपुरा"
            "AS", "AR", "MN", "ML", "MZ", "NL", "SK" -> "असम एवं पूर्वोत्तर"
            "HP", "UK", "JK", "LA" -> "हिमाचल / उत्तराखंड / जम्मू-कश्मीर"
            "PB", "HR", "CH" -> "पंजाब / हरियाणा"
            "JH" -> "झारखंड"
            "DL" -> "दिल्ली"
            "GA" -> "गोवा"
            "MP" -> "मध्यप्रदेश"
            "OD", "AN" -> "ओडिशा (उत्कल)"
            "AP", "TS" -> "आंध्र-तेलंगाना"
            "TN", "PY" -> "तमिलनाडु"
            "KL", "LD" -> "केरल"
            "DN", "GJ" -> "गुजरात"
            "MH" -> "महाराष्ट्र"
            "KA" -> "कर्नाटक"
            "RJ" -> "राजस्थान"
            "UP" -> "उत्तर प्रदेश"
            "BR" -> "बिहार"
            "CG" -> "छत्तीसगढ़"
            else -> null
        }

        return mappedCatalogName?.let { target ->
            regionalCatalogs.firstOrNull { it.stateName == target }
        } ?: RegionalDeityCatalog(
            stateName = "अखिल भारतीय सनातन सूची",
            kuladevis = listOf(
                "बाणमाता", "माता पीताम्बरा", "महिषासुरमर्दिनी", "चामुंडा माता",
                "तुलजा भवानी", "विंध्यवासिनी माता", "महामाया माता", "माँ दंतेश्वरी", "माँ कर्मा देवी",
                "माता पद्मावती देवी", "माता चक्रेश्वरी देवी", "माता अम्बिका देवी", "माता सच्चियाय माता जी"
            ),
            kuladevatasAndGurus = listOf(
                "श्री एकलिंगनाथ महादेव", "गुरु घासीदास बाबा जी", "सद्गुरु कबीर साहेब",
                "२४ तीर्थंकर भगवान व श्री नाकोड़ा भैरव जी", "श्री घण्टाकर्ण महावीर जी",
                "शब्द-गुरु श्री गुरु ग्रंथ साहिब जी व दस गुरु साहिबान",
                "धर्मदास साहेब", "खेत्रपाल जी", "श्री कालभैरव जी", "संकटमोचन हनुमान जी"
            ),
            gramDevatas = listOf(
                "श्री खेत्रपाल जी", "श्री ठाकुर देव", "श्री डीह बाबा", "श्री भूमिया जी / ग्राम देवता", "निशान साहिब स्मरण व अरदास"
            )
        )
    }

    fun buildVanshavaliShareText(profile: UserProfile): String {
        val panchang = PanchangCalculator.getTodayPanchang(profile = profile)
        val greeting = when (profile.sampradaya) {
            Sampradaya.VALMIKI_PARAMPARA -> "॥ ॐ श्री वाल्मीकि-गुरवे नमः · जय श्रीराम ॥"
            Sampradaya.RAVIDAS_PARAMPARA -> "॥ ॐ श्री गुरु रविदासाय नमः ॥"
            Sampradaya.VISHWAKARMA_PARAMPARA -> "॥ ॐ श्री विश्वकर्मणे नमः ॥"
            Sampradaya.KABIR_PANTH -> "॥ साहेब बंदगी ॥"
            Sampradaya.SATNAMI -> "॥ सतनाम · जय सतनाम ॥"
            Sampradaya.NAMDEV_PARAMPARA -> "॥ ॐ श्री संत नामदेवाय नमः · जय विठ्ठल ॥"
            Sampradaya.SEN_PARAMPARA -> "॥ ॐ श्री संत सेनाय नमः ॥"
            Sampradaya.NISHADRAJ_PARAMPARA -> "॥ ॐ श्री निषादराज-गुहाय नमः · जय श्रीराम ॥"
            Sampradaya.MATA_SHABARI_PARAMPARA -> "॥ ॐ श्री शबरी-मातायै नमः · जय श्रीराम ॥"
            Sampradaya.GOGAJI_PARAMPARA -> "॥ ॐ श्री गोगादेवाय नमः · जय जाहरवीर ॥"
            Sampradaya.BABA_RAMDEV_PARAMPARA -> "॥ ॐ श्री रामदेव-गुरवे नमः · जय बाबे री ॥"
            Sampradaya.JAIN_SAMAJ -> "॥ जय जिनेन्द्र · णमो अरिहंताणं ॥"
            Sampradaya.SIKH_NANAKPANTHI -> "॥ वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह · सतनाम श्री वाहेगुरु ॥"
            Sampradaya.SHAIVA -> "॥ हर हर महादेव · ॐ नमः शिवाय ॥"
            Sampradaya.VAISHNAVA -> "॥ ॐ नमो भगवते वासुदेवाय · जय श्रीराम ॥"
            Sampradaya.SHAKTA -> "॥ जय माता दी · सर्वमङ्गलमाङ्गल्ये ॥"
            Sampradaya.GANAPATYA -> "॥ श्री गणेशाय नमः ॥"
            else -> "॥ ॐ श्री परमात्मने नमः ॥"
        }

        val ancestorsLines = if (profile.ancestors.isEmpty()) {
            "• ${profile.parentsNames}"
        } else {
            profile.ancestors.joinToString("\n") { "• ${it.generationLabel}: ${it.name}" }
        }

        return buildString {
            appendLine(greeting)
            appendLine("*मेरी पारिवारिक वंशावली एवं दैनिक संकल्प कार्ड*")
            appendLine("────────────────────")
            appendLine("• साधक: *${profile.fullName}*")
            appendLine("• माता-पिता: ${profile.parentsNames}")
            appendLine("• स्थान: ${profile.city}, ${profile.state}")
            appendLine("• (१) वंश व कुल/उपशाखा: ${profile.vanshaType} — ${profile.khapBranch}")
            if (profile.moolAdiPurush.isNotBlank()) {
                appendLine("• मूल संस्थापक / आदि पुरुष: ${profile.moolAdiPurush}")
            }
            if (profile.pratapiVanshaj.isNotBlank()) {
                appendLine("• प्रमुख प्रतापी सम्राट / वंशज: ${profile.pratapiVanshaj}")
            }
            if (profile.vanshaHistoryNote.isNotBlank()) {
                appendLine("• वंश-इतिहास स्पष्टीकरण: ${profile.vanshaHistoryNote}")
            }
            appendLine("• समाज व उपनाम: ${profile.varnaCategory.label} — ${profile.samajName} ${profile.surname}".trim())
            appendLine("• (२) गोत्र व प्रवर: ${profile.effectiveGotra} (${profile.effectivePravara})")
            appendLine("• (३) वेद, उपवेद व शाखा: ${profile.vedaShakha.ifBlank { profile.veda.label }} | ${profile.upaveda.label}")
            appendLine("• (४) संप्रदाय व गुरु परंपरा: ${profile.sampradaya.label} — ${profile.effectiveGuruName}")
            appendLine("• (५) कुलदेवता व कुलदेवी: ${profile.kuladevata} | ${profile.kuladevi}")
            appendLine("• (६) स्थान व ग्राम देवता: ${profile.sthanaDevata} | ${profile.gramDevata}")
            appendLine("• इष्टदेव: ${profile.ishtaDev}")
            appendLine()
            appendLine("*पूज्य पूर्वज वंशावली स्मरण (७ पीढ़ियाँ):*")
            appendLine(ancestorsLines)
            appendLine()
            appendLine("*आज का संक्षिप्त सात्विक संकल्प (${panchang.vikramSamvat}):*")
            appendLine("${panchang.samvatsaraName}, ${panchang.lunarMonth}, ${panchang.paksha}, ${panchang.tithi}, ${panchang.vara} — अद्य ${profile.effectiveGotra}-गोत्रोत्पन्नः ${profile.fullName} सकल परिवारस्य सुख-शान्ति-आरोग्य-धर्मरक्षार्थं पूजा-स्मरणं करिष्ये।")
            appendLine("────────────────────")
            append("— नित्य पूजा एवं वाहन रक्षा ऐप द्वारा प्रेषित")
        }
    }
}
