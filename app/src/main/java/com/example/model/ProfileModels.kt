package com.example.model

import com.example.util.TransliterationScript

enum class TilakStyle(val label: String, val howToApply: String) {
    SMARTA_TRIPUNDRA_BINDU(
        label = "स्मार्त त्रिपुण्ड्र व बिन्दु",
        howToApply = "मस्तक पर भस्म या चंदन की तीन आड़ी रेखाएँ (त्रिपुण्ड्र) और मध्य में कुमकुम/अक्षत का बिन्दु धारण करें।"
    ),
    SHAIVA_TRIPUNDRA(
        label = "शैव त्रिपुण्ड्र (भस्म / चंदन)",
        howToApply = "अनामिका, मध्यमा और अंगुष्ठ की सहायता से मस्तक पर भस्म या श्वेत चंदन की तीन आड़ी रेखाएँ लगाएं।"
    ),
    VAISHNAVA_URDHVAPUNDRA(
        label = "वैष्णव ऊर्ध्वपुण्ड्र (गोपीचंदन / श्री)",
        howToApply = "नासिका के मूल से ललाट के ऊपर तक गोपीचंदन की दो खड़ी रेखाएँ तथा मध्य में लाल श्री (रोली) का तिलक लगाएं।"
    ),
    SHAKTA_KUMKUM_BINDU(
        label = "शाक्त रक्तचंदन / कुमकुम बिन्दु",
        howToApply = "दोनों भौंहों के मध्य आज्ञाचक्र पर शुद्ध कुमकुम या रक्तचंदन का गोल बिन्दु लगाएं।"
    ),
    SANT_SHWETA_TILAK(
        label = "संत श्वेत चंदन तिलक",
        howToApply = "ललाट के मध्य श्वेत चंदन की सौम्य व सात्त्विक खड़ी या बिंदुरूप तिलक रेखा लगाएं।"
    ),
    JAIN_KESAR_CHANDAN(
        label = "जैन केसर / चंदन तिलक",
        howToApply = "ललाट के मध्य शुद्ध केसर एवं चंदन का सौम्य तिलक धारण कर अष्टप्रकारी सात्त्विक आराधना करें।"
    ),
    SIKH_KESARI_NISHAN(
        label = "सिख व नानकपंथी सम्मान (केसरी / निशान)",
        howToApply = "केश व दस्तार की मर्यादा सहित 'इक ओंकार सतनाम' का ध्यान करें (नानकपंथी परंपरा में सात्त्विक श्वेत चंदन व केसरी स्मरण)।"
    )
}

enum class Sampradaya(
    val label: String,
    val tilakStyle: TilakStyle,
    val primaryMantra: String,
    val focusDeityLabel: String,
    val majorFestival: String = "",
    val recommendedGuru: String = "",
    val isGreatSaintTradition: Boolean = false,
    val honorCategory: String = "महान सनातन परंपरा"
) {
    SMARTA_SHANKAR(
        label = "शांकर (स्मार्त) परंपरा",
        tilakStyle = TilakStyle.SMARTA_TRIPUNDRA_BINDU,
        primaryMantra = "ॐ नमः शिवाय / श्रीमन्नारायणाय नमः (पञ्चायतन आराधना)",
        focusDeityLabel = "पञ्चायतन देव (शिव, विष्णु, शक्ति, गणेश, सूर्य)"
    ),
    SHAIVA(
        label = "शैव संप्रदाय",
        tilakStyle = TilakStyle.SHAIVA_TRIPUNDRA,
        primaryMantra = "ॐ नमः शिवाय (पञ्चाक्षरी मंत्र)",
        focusDeityLabel = "भगवान सदाशिव एवं महाकाल",
        recommendedGuru = "परम पूज्य शैवाचार्य सद्गुरुदेव"
    ),
    VAISHNAVA(
        label = "वैष्णव संप्रदाय (पंच संप्रदाय)",
        tilakStyle = TilakStyle.VAISHNAVA_URDHVAPUNDRA,
        primaryMantra = "ॐ नमो भगवते वासुदेवाय / ॐ नमो नारायणाय",
        focusDeityLabel = "श्री हरि विष्णु, श्री राम व श्री कृष्ण",
        recommendedGuru = "परम पूज्य वैष्णवाचार्य सद्गुरुदेव"
    ),
    SHAKTA(
        label = "शाक्त संप्रदाय",
        tilakStyle = TilakStyle.SHAKTA_KUMKUM_BINDU,
        primaryMantra = "ॐ ऐं ह्रीं क्लीं चामुण्डायै विच्चे",
        focusDeityLabel = "आद्याशक्ति जगदम्बा, माता पीताम्बरा व माँ दुर्गा",
        recommendedGuru = "परम पूज्य शाक्त गुरुदेव भगवान"
    ),
    GANAPATYA(
        label = "गाणपत्य संप्रदाय",
        tilakStyle = TilakStyle.SHAKTA_KUMKUM_BINDU,
        primaryMantra = "ॐ गं गणपतये नमः",
        focusDeityLabel = "भगवान श्री गणेश (विघ्नहर्ता)",
        recommendedGuru = "परम पूज्य गाणपत्य आचार्य देव"
    ),
    VALMIKI_PARAMPARA(
        label = "महर्षि वाल्मीकि परंपरा",
        tilakStyle = TilakStyle.VAISHNAVA_URDHVAPUNDRA,
        primaryMantra = "ॐ श्री वाल्मीकि-गुरवे नमः",
        focusDeityLabel = "आदिकवि महर्षि वाल्मीकि जी एवं प्रभु श्री राम",
        majorFestival = "आश्विन पूर्णिमा — महर्षि वाल्मीकि जयंती",
        recommendedGuru = "आदिकवि महर्षि वाल्मीकि जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    RAVIDAS_PARAMPARA(
        label = "संत रविदास परंपरा",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "ॐ श्री गुरु रविदासाय नमः",
        focusDeityLabel = "सद्गुरु संत शिरोमणि रविदास जी महाराज",
        majorFestival = "माघ पूर्णिमा — सद्गुरु रविदास जयंती",
        recommendedGuru = "सद्गुरु संत शिरोमणि रविदास जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    VISHWAKARMA_PARAMPARA(
        label = "भगवान विश्वकर्मा परंपरा",
        tilakStyle = TilakStyle.SMARTA_TRIPUNDRA_BINDU,
        primaryMantra = "ॐ श्री विश्वकर्मणे नमः",
        focusDeityLabel = "आदिशिल्पी भगवान श्री विश्वकर्मा जी महाराज",
        majorFestival = "कन्या संक्रान्ति / भाद्रपद पूर्णिमा — श्री विश्वकर्मा पूजा दिवस",
        recommendedGuru = "आदिशिल्पी भगवान श्री विश्वकर्मा जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    SATNAMI(
        label = "गुरु घासीदास सतनाम पंथ",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "सतनाम साहेब · जय सतनाम (गुरु घासीदास बाबा जी वंदना)",
        focusDeityLabel = "निराकार सतनाम परब्रह्म एवं परम पूज्य गुरु घासीदास बाबा जी",
        majorFestival = "१८ दिसम्बर — गुरु घासीदास जयंती एवं सतनाम दिवस",
        recommendedGuru = "परम पूज्य गुरु घासीदास बाबा जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    KABIR_PANTH(
        label = "संत कबीर पंथ",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "साहेब बंदगी · सद्गुरु कबीर साहेब एवं धर्मदास साहेब",
        focusDeityLabel = "सद्गुरु कबीर साहेब, धर्मदास साहेब एवं साहेब सतनाम",
        majorFestival = "ज्येष्ठ पूर्णिमा — सद्गुरु कबीर साहेब प्रागट्य दिवस",
        recommendedGuru = "सद्गुरु कबीर साहेब महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    NAMDEV_PARAMPARA(
        label = "संत नामदेव जी परंपरा",
        tilakStyle = TilakStyle.VAISHNAVA_URDHVAPUNDRA,
        primaryMantra = "ॐ श्री संत नामदेवाय नमः · जय विठ्ठल",
        focusDeityLabel = "संत शिरोमणि श्री नामदेव जी महाराज एवं श्री विठ्ठल भगवान",
        majorFestival = "कार्तिक शुक्ल एकादशी — संत नामदेव जी जयंती एवं आषाढ़ी एकादशी",
        recommendedGuru = "संत शिरोमणि श्री नामदेव जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    SEN_PARAMPARA(
        label = "संत सेन जी परंपरा",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "ॐ श्री संत सेनाय नमः",
        focusDeityLabel = "भक्त शिरोमणि संत श्री सेन जी महाराज",
        majorFestival = "वैशाख कृष्ण द्वादशी — संत सेन जी जयंती",
        recommendedGuru = "भक्त शिरोमणि संत श्री सेन जी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    NISHADRAJ_PARAMPARA(
        label = "निषादराज गुह्य जी परंपरा",
        tilakStyle = TilakStyle.VAISHNAVA_URDHVAPUNDRA,
        primaryMantra = "ॐ श्री निषादराज-गुहाय नमः · जय श्रीराम",
        focusDeityLabel = "प्रभु श्रीराम के परम सखा महाराज निषादराज गुह्य जी",
        majorFestival = "चैत्र शुक्ल पंचमी — महाराज निषादराज गुह्य जयंती",
        recommendedGuru = "प्रभु श्रीराम सखा महाराज निषादराज गुह्य जी",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    MATA_SHABARI_PARAMPARA(
        label = "माता शबरी जी परंपरा",
        tilakStyle = TilakStyle.SHAKTA_KUMKUM_BINDU,
        primaryMantra = "ॐ श्री शबरी-मातायै नमः · जय श्रीराम",
        focusDeityLabel = "परम भक्त शिरोमणि माता शबरी जी एवं महर्षि मतंग जी",
        majorFestival = "फाल्गुन कृष्ण सप्तमी — माता शबरी जयंती",
        recommendedGuru = "परम भक्त शिरोमणि माता शबरी जी एवं महर्षि मतंग जी",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    GOGAJI_PARAMPARA(
        label = "गोगाजी महाराज परंपरा",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "ॐ श्री गोगादेवाय नमः · जय जाहरवीर",
        focusDeityLabel = "लोक-रक्षक जाहरवीर श्री गोगाजी महाराज",
        majorFestival = "भाद्रपद कृष्ण नवमी — गोगा नवमी",
        recommendedGuru = "लोक-रक्षक जाहरवीर श्री गोगाजी महाराज",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    BABA_RAMDEV_PARAMPARA(
        label = "बाबा रामदेव जी (रुणिचा) परंपरा",
        tilakStyle = TilakStyle.SANT_SHWETA_TILAK,
        primaryMantra = "ॐ श्री रामदेव-गुरवे नमः · जय बाबे री",
        focusDeityLabel = "लोक-देवता श्री बाबा रामदेव जी महाराज (रुणिचा धाम)",
        majorFestival = "भाद्रपद शुक्ल द्वितीया — बाबे री दूज / रामदेवरा मेला",
        recommendedGuru = "श्री बाबा रामदेव जी महाराज (रुणिचा धाम)",
        isGreatSaintTradition = true,
        honorCategory = "महान सनातन संत एवं ऋषि परंपरा"
    ),
    JAIN_SAMAJ(
        label = "जैन परंपरा (श्वेतांबर एवं दिगंबर)",
        tilakStyle = TilakStyle.JAIN_KESAR_CHANDAN,
        primaryMantra = "णमो अरिहंताणं, णमो सिद्धाणं, णमो आयरियाणं, णमो उवज्झायाणं, णमो लोए सव्वसाहूणं",
        focusDeityLabel = "२४ तीर्थंकर भगवान (श्री आदिनाथ ऋषभदेव जी, श्री पार्श्वनाथ जी, श्री महावीर स्वामी जी)",
        recommendedGuru = "२४ तीर्थंकर भगवान एवं जैन आचार्य गुरुदेव"
    ),
    SIKH_NANAKPANTHI(
        label = "सिख एवं नानकनाम लेवा परंपरा",
        tilakStyle = TilakStyle.SIKH_KESARI_NISHAN,
        primaryMantra = "इक ओंकार सतनाम करता पुरखु निरभउ निरवैरु अकाल मूरति अजूनी सैभं गुर प्रसादि॥",
        focusDeityLabel = "शब्द-गुरु श्री गुरु ग्रंथ साहिब जी एवं दस गुरु साहिबान",
        recommendedGuru = "दस गुरु साहिबान एवं शब्द-गुरु श्री गुरु ग्रंथ साहिब जी"
    ),
    OTHER(
        label = "अन्य सनातन परंपरा",
        tilakStyle = TilakStyle.SMARTA_TRIPUNDRA_BINDU,
        primaryMantra = "ॐ नमो भगवते वासुदेवाय",
        focusDeityLabel = "सगुण-निर्गुण परब्रह्म परमेश्वर",
        recommendedGuru = "परम पूज्य सद्गुरुदेव भगवान"
    )
}

enum class SmartaPeetha(
    val peethaName: String,
    val shankaracharyaName: String,
    val traditionalVeda: Veda
) {
    JYOTIRMATH(
        peethaName = "ज्योतिर्मठ (बदरिकाश्रम पीठ - उत्तराम्नाय)",
        shankaracharyaName = "जगद्गुरु शंकराचार्य स्वामी श्री अविमुक्तेश्वरानंद सरस्वती जी महाराज",
        traditionalVeda = Veda.SHUKLA_YAJURVEDA
    ),
    SHRINGARI(
        peethaName = "शृंगेरी शारदा पीठ (दक्षिणाम्नाय)",
        shankaracharyaName = "जगद्गुरु शंकराचार्य स्वामी श्री भारती तीर्थ जी एवं श्री विधुशेखर भारती जी महाराज",
        traditionalVeda = Veda.KRISHNA_YAJURVEDA
    ),
    DWARKA(
        peethaName = "द्वारका शारदा पीठ (पश्चिमाम्नाय)",
        shankaracharyaName = "जगद्गुरु शंकराचार्य स्वामी श्री सदानंद सरस्वती जी महाराज",
        traditionalVeda = Veda.SAMVEDA
    ),
    PURI(
        peethaName = "गोवर्धन मठ पुरी पीठ (पूर्वाम्नाय)",
        shankaracharyaName = "जगद्गुरु शंकराचार्य स्वामी श्री निश्चलानंद सरस्वती जी महाराज",
        traditionalVeda = Veda.RIGVEDA
    )
}

enum class VarnaCategory(val label: String) {
    BRAHMIN("ब्राह्मण"),
    KSHATRIYA("क्षत्रिय"),
    VAISHYA("वैश्य"),
    SHUDRA("शूद्र"),
    SAMANYA_SANATANI("सामान्य सनातनी (सार्वभौमिक)")
}

enum class RishiGotra(val label: String, val pravara: String) {
    KASHYAPA("कश्यप गोत्र", "कश्यप - आवत्सार - नैध्रुव"),
    BHARDWAJ("भारद्वाज गोत्र", "अङ्गिरस - बार्हस्पत्य - भारद्वाज"),
    VASISHTHA("वशिष्ठ गोत्र", "वशिष्ठ - ऐन्द्रप्रमद - आभरद्वसु"),
    VISHWAMITRA("विश्वामित्र गोत्र", "वैश्वामित्र - दैवरात - औदल"),
    GAUTAM("गौतम गोत्र", "अङ्गिरस - आयास्य - गौतम"),
    ATRI("अत्रि गोत्र", "आत्रेय - आर्चनानस - श्यावाश्व"),
    JAMADAGNI("जमदग्नि गोत्र", "भार्गव - च्यावन - आप्नवान - और्व - जामदग्न्य"),
    SHANDILYA("शांडिल्य गोत्र", "कश्यप - असित - देवल"),
    GARG("गर्ग गोत्र", "अङ्गिरस - गार्ग्य - शैन्य"),
    KAUSHIK("कौशिक गोत्र", "वैश्वामित्र - अघमर्षण - कौशिक"),
    PARASHAR("पराशर गोत्र", "वशिष्ठ - शाक्त्य - पाराशर्य"),
    VAISHAMPAYANA("वैशम्पायन गोत्र", "वैशम्पायन - कश्यप - आवत्सार"),
    VATSA("वत्स गोत्र", "भार्गव - च्यावन - आप्नवान - और्व - जामदग्न्य (वत्स)"),
    MARKANDEYA("मार्कंडेय गोत्र", "भार्गव - मार्कंडेय - माण्डूक्य"),
    MANAVA("मानव गोत्र", "कश्यप - मानव - वशिष्ठ"),
    CHANDRAYANA("चंद्रायण गोत्र", "अत्रि - आत्रेय - चंद्रायण"),
    VYAGHRAPAD("व्याघ्रपाद गोत्र", "वशिष्ठ - कौण्डिन्य - व्याघ्रपाद"),
    VAIJAVAPAYANA("वैजवापायन गोत्र", "वैजवापायन (कुल-परंपरा अनुसार प्रवर)"),
    BHRIGU("भृगु गोत्र", "भार्गव - च्यावन - आप्नवान - और्व - जामदग्न्य"),
    AGASTYA("अगस्त्य गोत्र", "अगस्त्य - दार्ढ्यच्युत - इध्मवाह"),
    ANGIRA("अंगिरा गोत्र", "अङ्गिरस - बार्हस्पत्य - भारद्वाज"),
    UPAMANYU("उपमन्यु गोत्र", "वशिष्ठ - ऐन्द्रप्रमद - आभरद्वसु"),
    KATYAYANA("कात्यायन गोत्र", "विश्वामित्र - अत्किल - कात्यायन"),
    KAUNDINYA("कौण्डिन्य गोत्र", "वशिष्ठ - मैत्रावरुण - कौण्डिन्य"),
    GALAVA("गालव गोत्र", "विश्वामित्र - देवरात - औदल"),
    CHYAVANA("च्यवन गोत्र", "भार्गव - च्यावन - आप्नवान"),
    DADHICHI("दधीचि गोत्र", "भार्गव - च्यावन - आप्नवान - दधीचि"),
    PARASHARA_ALT("पाराशर गोत्र", "वशिष्ठ - शाक्त्य - पाराशर्य"),
    MARICHI("मरीचि गोत्र", "मरीचि - कश्यप - आवत्सार"),
    MUDGALA("मुदगल गोत्र", "आङ्गिरस - भार्म्यश्व - मौद्गल्य"),
    SHAUNAKA("शौनक गोत्र", "भार्गव - शौनक - गृत्समद"),
    SAVARNI("सावर्णि गोत्र", "भार्गव - च्यावन - आप्नवान - और्व - सावर्णि"),
    HARITA("हारीत गोत्र", "आङ्गिरस - अम्बरीष - यौवनाश्व"),
    CUSTOM("अन्य गोत्र (स्वयं लिखें)", ""),
    UNKNOWN("गोत्र ज्ञात नहीं (स्वतः कश्यप गोत्र लागू होगा)", "कश्यप - आवत्सार - नैध्रुव")
}

enum class Veda(val label: String) {
    SHUKLA_YAJURVEDA("शुक्ल यजुर्वेद (माध्यन्दिन शाखा)"),
    KRISHNA_YAJURVEDA("कृष्ण यजुर्वेद"),
    RIGVEDA("ऋग्वेद"),
    SAMVEDA("सामवेद"),
    ATHARVAVEDA("अथर्ववेद")
}

enum class Upaveda(val label: String) {
    DHANURVEDA("धनुर्वेद"),
    AYURVEDA("आयुर्वेद"),
    GANDHARVAVEDA("गान्धर्ववेद"),
    STHAPATYAVEDA("स्थापत्यवेद")
}

enum class BusinessCategory(val label: String, val presidingDeities: String) {
    DRIVER_SELF("स्वयं गाड़ी चलाने वाले ड्राइवर", "श्री कालभैरव एवं संकटमोचन हनुमान जी"),
    VEHICLE_OWNER("गाड़ी चलवाने वाले वाहन स्वामी", "भगवान श्री विश्वकर्मा एवं श्री कालभैरव जी"),
    TRANSPORTER("ट्रांसपोर्टर (लॉजिस्टिक्स व्यवसाय)", "माता महालक्ष्मी, कुबेर देव एवं श्री कालभैरव जी"),
    ARTISAN("कारीगर / मिस्त्री / तकनीकी कर्मी", "भगवान श्री विश्वकर्मा जी"),
    TRADER("व्यापारी / दुकानदार / उद्यमी", "माता महालक्ष्मी एवं भगवान गणेश जी"),
    AGRICULTURE("कृषि एवं पशुपालन", "माता अन्नपूर्णा एवं भगवान बलराम जी"),
    STUDENT("विद्यार्थी / शोधार्थी", "माता सरस्वती एवं श्री गणेश जी"),
    MEDICAL("चिकित्सा एवं स्वास्थ्य सेवा", "भगवान धन्वंतरि एवं माता अश्विनी कुमार"),
    SECURITY("सुरक्षा सेवा / रक्षा बल / प्रशासन", "माता दुर्गा एवं मर्यादा पुरुषोत्तम श्रीराम जी"),
    GENERAL("अन्य सामान्य सेवा / गृहस्थ", "इष्टदेवता, कुलदेवता एवं कुलदेवी")
}

enum class VedaUpaveda(val label: String) {
    SHUKLA_YAJURVEDA_DHANURVEDA("शुक्लयजुर्वेदान्तर्गत धनुर्वेद परंपरा"),
    RIGVEDA_AYURVEDA("ऋग्वेदान्तर्गत आयुर्वेद परंपरा"),
    SAMVEDA_GANDHARVAVEDA("सामवेदान्तर्गत गान्धर्ववेद परंपरा"),
    ATHARVAVEDA_STHAPATYAVEDA("अथर्ववेदान्तर्गत स्थापत्यवेद परंपरा"),
    KRISHNA_YAJURVEDA("कृष्णयजुर्वेद परंपरा")
}

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val isScheduledLanguage: Boolean = true,
    val transliterationScript: TransliterationScript = TransliterationScript.DEVANAGARI,
    val ttsLocaleTag: String = "hi-IN"
) {
    // All 22 Eighth Schedule languages of India (Constitution of India)
    ASSAMESE("as", "অসমীয়া (Assamese / असमिया)", true, TransliterationScript.ASSAMESE, "as-IN"),
    BENGALI("bn", "বাংলা (Bengali / बंगाली)", true, TransliterationScript.BENGALI, "bn-IN"),
    BODO("brx", "बड़ो / बर' (Bodo / बोडो)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    DOGRI("doi", "डोगरी (Dogri)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    GUJARATI("gu", "ગુજરાતી (Gujarati / गुजराती)", true, TransliterationScript.GUJARATI, "gu-IN"),
    HINDI("hi", "हिन्दी (Hindi)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    KANNADA("kn", "ಕನ್ನಡ (Kannada / कन्नड़)", true, TransliterationScript.KANNADA, "kn-IN"),
    KASHMIRI("ks", "कॉशुर / کٲشُر (Kashmiri / कश्मीरी)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    KONKANI("kok", "कोंकणी (Konkani)", true, TransliterationScript.DEVANAGARI, "mr-IN"),
    MAITHILI("mai", "मैथिली (Maithili)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    MALAYALAM("ml", "മലയാളം (Malayalam / मलयालम)", true, TransliterationScript.MALAYALAM, "ml-IN"),
    MANIPURI("mni", "ꯃꯩꯇꯩꯂꯣꯟ / মণিপুরী (Manipuri)", true, TransliterationScript.BENGALI, "bn-IN"),
    MARATHI("mr", "मराठी (Marathi)", true, TransliterationScript.DEVANAGARI, "mr-IN"),
    NEPALI("ne", "नेपाली (Nepali)", true, TransliterationScript.DEVANAGARI, "ne-NP"),
    ODIA("or", "ଓଡ଼ିଆ (Odia / उड़िया)", true, TransliterationScript.ODIA, "or-IN"),
    PUNJABI("pa", "ਪੰਜਾਬੀ (Punjabi / पंजाबी)", true, TransliterationScript.GURMUKHI, "pa-IN"),
    SANSKRIT("sa", "संस्कृतम् (Sanskrit)", true, TransliterationScript.DEVANAGARI, "sa-IN"),
    SANTALI("sat", "ᱥᱟᱱᱛᱟᱲᱤ / संताली (Santali)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    SINDHI("sd", "سنڌي / सिन्धी (Sindhi)", true, TransliterationScript.DEVANAGARI, "hi-IN"),
    TAMIL("ta", "தமிழ் (Tamil / तमिल)", true, TransliterationScript.TAMIL, "ta-IN"),
    TELUGU("te", "తెలుగు (Telugu / तेलुगु)", true, TransliterationScript.TELUGU, "te-IN"),
    URDU("ur", "اردو (Urdu / उर्दू)", true, TransliterationScript.LATIN, "ur-IN"),

    // Additional widely spoken Indian & link languages
    ENGLISH("en", "English (अंग्रेज़ी)", false, TransliterationScript.LATIN, "en-IN"),
    BHOJPURI("bho", "भोजपुरी (Bhojpuri)", false, TransliterationScript.DEVANAGARI, "hi-IN"),
    RAJASTHANI("rj", "राजस्थानी / मारवाड़ी (Rajasthani / Marwari)", false, TransliterationScript.DEVANAGARI, "hi-IN"),
    CHHATTISGARHI("cg", "छत्तीसगढ़ी (Chhattisgarhi)", false, TransliterationScript.DEVANAGARI, "hi-IN");

    val shortChipLabel: String
        get() = nativeLabel.substringBefore(" (")

    companion object {
        val scheduledLanguages: List<AppLanguage> = entries.filter { it.isScheduledLanguage }
    }
}

data class AncestorProfile(
    val generationLabel: String, // e.g. "प्रथम पूर्वज (पिता)", "सप्तम पूर्वज"
    val relation: String,
    val name: String
)

enum class ProfileGenderMode(
    val labelHindi: String,
    val shortChipLabel: String,
    val subtitleHindi: String
) {
    YAJAMAN_MALE(
        labelHindi = "यजमान (पुरुष)",
        shortChipLabel = "यजमान (पुरुष)",
        subtitleHindi = "संकल्प में 'गोत्रोत्पन्नः' व 'मम सकल परिवारस्य' एवं पितृ वंदना में 'पितामहं / पितरं' स्वरूप।"
    ),
    GRIHALAKSHMI_FEMALE(
        labelHindi = "गृहलक्ष्मी (धर्मपत्नी / महिला)",
        shortChipLabel = "गृहलक्ष्मी (महिला)",
        subtitleHindi = "संकल्प में 'गोत्रोत्पन्ना' व पति के दीर्घायुष्य-सौभाग्य की कामना एवं पितृ वंदना में 'आर्यश्वशुरं / श्वशुरं' स्वरूप।"
    )
}

enum class FamilyRelationshipMode(
    val labelHindi: String,
    val shortChipLabel: String,
    val subtitleHindi: String,
    val isFemaleGrammatical: Boolean,
    val mappedGenderMode: ProfileGenderMode
) {
    SELF_YAJAMAN(
        labelHindi = "स्वयं / यजमान (पुरुष)",
        shortChipLabel = "स्वयं / यजमान",
        subtitleHindi = "संकल्प: गोत्रोत्पन्नः अहं [नाम] मम सकलपरिवारस्य · पितृ श्लोक: पितामहं / ज्येष्ठतातं / पितरं / धर्मपत्नीम्।",
        isFemaleGrammatical = false,
        mappedGenderMode = ProfileGenderMode.YAJAMAN_MALE
    ),
    DHARMAPATNI_GRIHALAKSHMI(
        labelHindi = "धर्मपत्नी / गृहलक्ष्मी",
        shortChipLabel = "धर्मपत्नी / गृहलक्ष्मी",
        subtitleHindi = "संकल्प: गोत्रोत्पन्ना अहं [पत्नी का नाम] मम पत्युः [पति का नाम] च दीर्घायुष्य-आरोग्य-सौभाग्य-सकलपरिवारस्य · पितृ श्लोक: आर्यश्वशुरं / ज्येष्ठश्वशुरं / श्वशुरं / पूज्याम् सतीम्।",
        isFemaleGrammatical = true,
        mappedGenderMode = ProfileGenderMode.GRIHALAKSHMI_FEMALE
    ),
    SON(
        labelHindi = "पुत्र",
        shortChipLabel = "पुत्र",
        subtitleHindi = "संकल्प: गोत्रोत्पन्नः अहं [पुत्र का नाम] मम पित्रोः सकलपरिवारस्य · पितृ श्लोक: प्रपितामहं / ज्येष्ठपितामहं / पितामहं / पूज्यां मातरम्।",
        isFemaleGrammatical = false,
        mappedGenderMode = ProfileGenderMode.YAJAMAN_MALE
    ),
    DAUGHTER(
        labelHindi = "पुत्री",
        shortChipLabel = "पुत्री",
        subtitleHindi = "संकल्प: गोत्रोत्पन्ना अहं [पुत्री का नाम] मम पित्रोः सकलपरिवारस्य · पितृ श्लोक: प्रपितामहं / ज्येष्ठपितामहं / पितामहं / पूज्यां मातरम्।",
        isFemaleGrammatical = true,
        mappedGenderMode = ProfileGenderMode.GRIHALAKSHMI_FEMALE
    ),
    YOUNGER_BROTHER(
        labelHindi = "भाई (छोटे भाई)",
        shortChipLabel = "भाई (छोटे भाई)",
        subtitleHindi = "संकल्प: गोत्रोत्पन्नः अहं [भाई का नाम] मम ज्येष्ठभ्रातुः सकलपरिवारस्य · पितृ श्लोक: पितामहं / ज्येष्ठतातं / पितरं / भ्रातृजायाम्।",
        isFemaleGrammatical = false,
        mappedGenderMode = ProfileGenderMode.YAJAMAN_MALE
    )
}

data class UserProfile(
    val fullName: String = "",
    val parentsNames: String = "",
    val gotraOption: RishiGotra = RishiGotra.KASHYAPA,
    val gotra: String = "कश्यप गोत्र",
    val birthDate: String = "",
    val birthTime: String = "",
    val state: String = "",
    val city: String = "",
    val smartaPeetha: SmartaPeetha = SmartaPeetha.JYOTIRMATH,
    val guruName: String = "",
    val ishtaDev: String = "इष्टदेवता",
    val kuladevata: String = "कुलदेवता",
    val kuladevi: String = "कुलदेवी",
    val sampradaya: Sampradaya = Sampradaya.SMARTA_SHANKAR,
    val veda: Veda = Veda.SHUKLA_YAJURVEDA,
    val upaveda: Upaveda = Upaveda.DHANURVEDA,
    val varnaCategory: VarnaCategory = VarnaCategory.SAMANYA_SANATANI,
    val varnaVamsa: String = "",
    val vanshaType: String = "",
    val khapBranch: String = "",
    val vedaShakha: String = "",
    val moolAdiPurush: String = "",
    val pratapiVanshaj: String = "",
    val vanshaHistoryNote: String = "",
    val samajName: String = "",
    val surname: String = "",
    val sthanaDevata: String = "श्री स्थान देवता एवं भूमि-देवता",
    val gramDevata: String = "श्री क्षेत्रपाल जी एवं ग्राम देवता",
    val customPravara: String = "",
    val hasYajnopavita: Boolean = true,
    val vedaUpaveda: VedaUpaveda = VedaUpaveda.SHUKLA_YAJURVEDA_DHANURVEDA,
    val businessCategory: BusinessCategory = BusinessCategory.GENERAL,
    val isTravelMode: Boolean = false,
    val appLanguage: AppLanguage = AppLanguage.HINDI,
    val genderMode: ProfileGenderMode = ProfileGenderMode.YAJAMAN_MALE,
    val relationshipMode: FamilyRelationshipMode = if (genderMode == ProfileGenderMode.GRIHALAKSHMI_FEMALE) {
        FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI
    } else {
        FamilyRelationshipMode.SELF_YAJAMAN
    },
    val spouseName: String = "",
    val ancestors: List<AncestorProfile> = emptyList()
) {
    val effectiveRelationshipMode: FamilyRelationshipMode
        get() = when {
            relationshipMode != FamilyRelationshipMode.SELF_YAJAMAN -> relationshipMode
            genderMode == ProfileGenderMode.GRIHALAKSHMI_FEMALE -> FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI
            else -> FamilyRelationshipMode.SELF_YAJAMAN
        }
    val effectiveGotra: String
        get() = when {
            gotraOption == RishiGotra.UNKNOWN -> when (sampradaya) {
                Sampradaya.VALMIKI_PARAMPARA -> "महर्षि वाल्मीकि ऋषि कुल / कश्यप गोत्र"
                Sampradaya.RAVIDAS_PARAMPARA -> "सद्गुरु रविदास संत परंपरा / कश्यप गोत्र"
                Sampradaya.VISHWAKARMA_PARAMPARA -> "श्री विश्वकर्मा ऋषि परंपरा / कश्यप गोत्र"
                Sampradaya.KABIR_PANTH -> "कबीर वंश / कश्यप गोत्र"
                Sampradaya.SATNAMI -> "सतनाम वंश / कश्यप गोत्र"
                Sampradaya.NAMDEV_PARAMPARA -> "संत नामदेव जी परंपरा / कश्यप गोत्र"
                Sampradaya.SEN_PARAMPARA -> "संत सेन जी परंपरा / कश्यप गोत्र"
                Sampradaya.NISHADRAJ_PARAMPARA -> "महाराज निषादराज गुह्य कुल / कश्यप गोत्र"
                Sampradaya.MATA_SHABARI_PARAMPARA -> "माता शबरी एवं मतंग ऋषि कुल / कश्यप गोत्र"
                Sampradaya.GOGAJI_PARAMPARA -> "श्री गोगाजी महाराज परंपरा / कश्यप गोत्र"
                Sampradaya.BABA_RAMDEV_PARAMPARA -> "श्री बाबा रामदेव जी (रुणिचा) परंपरा / कश्यप गोत्र"
                Sampradaya.JAIN_SAMAJ -> "जैन ऋषभ कुल / कश्यप गोत्र"
                Sampradaya.SIKH_NANAKPANTHI -> "नानकनाम लेवा / खालसा पंथ परंपरा"
                else -> RishiGotra.KASHYAPA.label
            }
            gotra.isBlank() -> RishiGotra.KASHYAPA.label
            else -> gotra.trim()
        }

    val effectivePravara: String
        get() = when {
            customPravara.isNotBlank() -> customPravara.trim()
            gotraOption == RishiGotra.UNKNOWN || gotraOption == RishiGotra.CUSTOM -> {
                when (sampradaya) {
                    Sampradaya.VALMIKI_PARAMPARA -> "आदिकवि महर्षि वाल्मीकि एवं कश्यप प्रवर"
                    Sampradaya.VISHWAKARMA_PARAMPARA -> "भगवान श्री विश्वकर्मा एवं कश्यप प्रवर"
                    Sampradaya.MATA_SHABARI_PARAMPARA -> "महर्षि मतंग, माता शबरी भक्ति एवं कश्यप प्रवर"
                    Sampradaya.RAVIDAS_PARAMPARA,
                    Sampradaya.KABIR_PANTH,
                    Sampradaya.SATNAMI,
                    Sampradaya.NAMDEV_PARAMPARA,
                    Sampradaya.SEN_PARAMPARA,
                    Sampradaya.NISHADRAJ_PARAMPARA,
                    Sampradaya.GOGAJI_PARAMPARA,
                    Sampradaya.BABA_RAMDEV_PARAMPARA -> "महान सनातन संत एवं ऋषि परंपरा व कश्यप प्रवर"
                    Sampradaya.JAIN_SAMAJ -> "श्री आदिनाथ ऋषभ परंपरा व कश्यप प्रवर"
                    Sampradaya.SIKH_NANAKPANTHI -> "दस गुरु साहिबान व शब्द-गुरु परंपरा"
                    else -> RishiGotra.KASHYAPA.pravara
                }
            }
            else -> gotraOption.pravara
        }

    val activeTilakStyle: TilakStyle
        get() = sampradaya.tilakStyle

    val effectiveGuruName: String
        get() = if (guruName.isNotBlank() && !guruName.contains("स्वयं लिखें") && !guruName.contains("Custom Input")) {
            guruName
        } else if (sampradaya == Sampradaya.SMARTA_SHANKAR) {
            smartaPeetha.shankaracharyaName
        } else {
            "परम पूज्य सद्गुरुदेव भगवान"
        }
}
