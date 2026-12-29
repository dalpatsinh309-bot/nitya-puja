package com.example.util

import com.example.model.AppLanguage

/**
 * Core localized UI labels and guiding motto ("धारणात् धर्म इत्याहुः") across
 * all 22 Eighth Schedule Indian languages + English, Bhojpuri, Rajasthani/Marwari,
 * and Chhattisgarhi — 100% offline.
 */
data class LocalizedStrings(
    val appTitle: String,
    val mottoTitle: String,
    val mottoBody: String,
    val languageButtonLabel: String,
    val tabPuja: String,
    val tabPanchang: String,
    val tabTravel: String,
    val tabJapa: String,
    val tabProfile: String,
    val pujaModeHeader: String,
    val modeDetailedLabel: String,
    val modeSimpleLabel: String,
    val modeTravelLabel: String,
    val modeManasLabel: String,
    val heroTitle: String,
    val heroSubtitle: String,
    val progressLabel: String,
    val startCta: String,
    val continueCta: String,
    val completedAllCta: String,
    val allStepsChip: String,
    val vahanShortcutTitle: String,
    val vahanShortcutSubtitle: String,
    val balSanskarTitle: String,
    val pitruMaryadaTitle: String,
    val showMeaningLabel: String,
    val hideMeaningLabel: String,
    val transliterationHeader: String,
    val meaningLabel: String,
    val listenMeaningLabel: String,
    val listenShlokaLabel: String,
    val stopAudioLabel: String,
    val prevStepLabel: String,
    val completeNextLabel: String,
    val finishPujaLabel: String,
    val mantraHeader: String,
    val nonJudgmentalNote: String
)

object LocalizedUiStrings {

    private val defaultHindi = LocalizedStrings(
        appTitle = "नित्य पूजा एवं वाहन रक्षा",
        mottoTitle = "धारणात् धर्म इत्याहुः",
        mottoBody = "धर्म किसी पर थोपा नहीं जाता, बल्कि अपनी कुल-परंपरा, श्रद्धा और मातृभाषा के अनुसार सहजता से धारण किया जाता है।",
        languageButtonLabel = "भाषा / Language",
        tabPuja = "नित्य पूजा",
        tabPanchang = "पंचांग व संकल्प",
        tabTravel = "यात्रा मोड",
        tabJapa = "जप माला",
        tabProfile = "प्रोफ़ाइल",
        pujaModeHeader = "अपनी सुविधा से पूजा विधि चुनें (कोई बाध्यता नहीं)",
        modeDetailedLabel = "विस्तृत षोडशोपचार (१७)",
        modeSimpleLabel = "सरल पंचोपचार (५)",
        modeTravelLabel = "वाहन एवं यात्रा रक्षा",
        modeManasLabel = "मानस पूजा (सूतक / अस्वस्थता)",
        heroTitle = "नित्य पूजा एवं रक्षा विधि",
        heroSubtitle = "पूर्णतः ऑफ़लाइन · सहज, सात्त्विक एवं कुल-परंपरा अनुसार",
        progressLabel = "आज की पूजा प्रगति",
        startCta = "पूजा प्रारंभ करें",
        continueCta = "जारी रखें",
        completedAllCta = "आज की पूजा पूर्ण",
        allStepsChip = "सभी चरण",
        vahanShortcutTitle = "वाहन एवं व्यवसाय रक्षा विधि",
        vahanShortcutSubtitle = "वाहन प्रारंभ करने से पूर्व तुरंत मंत्र सुनें व पढ़ें",
        balSanskarTitle = "बाल संस्कार व कुल-कथा",
        pitruMaryadaTitle = "पितृ मर्यादा व शुद्धि",
        showMeaningLabel = "सरल अर्थ व संधि-विच्छेद देखें",
        hideMeaningLabel = "संधि-विच्छेद व अर्थ छुपाएं",
        transliterationHeader = "अपनी लिपि में उच्चारण:",
        meaningLabel = "सरल अर्थ (भावार्थ)",
        listenMeaningLabel = "अर्थ सुनें",
        listenShlokaLabel = "श्लोक सुनें",
        stopAudioLabel = "रोकें",
        prevStepLabel = "पिछला",
        completeNextLabel = "पूर्ण व अगला",
        finishPujaLabel = "पूजा पूर्ण करें",
        mantraHeader = "मंत्र",
        nonJudgmentalNote = "आपकी कुल-परंपरा के अनुसार जनेऊ/उपवस्त्र, तिलक और संकल्प स्वतः अनुकूलित हैं — भक्ति में भाव ही प्रधान है।"
    )

    private val english = defaultHindi.copy(
        appTitle = "Nitya Puja & Protection",
        mottoTitle = "Dhāraṇāt Dharma Ityāhuḥ",
        mottoBody = "Dharma is never forced upon anyone; it is lovingly embraced according to one's family tradition, devotion, and mother tongue.",
        languageButtonLabel = "Language / भाषा",
        tabPuja = "Daily Puja",
        tabPanchang = "Panchang",
        tabTravel = "Travel",
        tabJapa = "Japa Mala",
        tabProfile = "Profile",
        pujaModeHeader = "Choose your worship style freely (no rigid rules)",
        modeDetailedLabel = "Detailed (17 Steps)",
        modeSimpleLabel = "Simple 5-Step",
        modeTravelLabel = "Travel & Vehicle",
        modeManasLabel = "Manas Puja (Mental)",
        heroTitle = "Daily Puja & Protection",
        heroSubtitle = "100% Offline · Gentle, authentic & family-adapted",
        progressLabel = "Today's progress",
        startCta = "Begin Puja",
        continueCta = "Continue",
        completedAllCta = "Completed Today",
        allStepsChip = "All Steps",
        vahanShortcutTitle = "Vehicle & Travel Protection",
        vahanShortcutSubtitle = "Read and hear safety chants before every journey",
        balSanskarTitle = "Bal Sanskar & Roots",
        pitruMaryadaTitle = "Ancestral Customs",
        showMeaningLabel = "View Simple Meaning & Breakdown",
        hideMeaningLabel = "Hide Meaning & Breakdown",
        transliterationHeader = "Read in Phonetic Script:",
        meaningLabel = "Simple Meaning",
        listenMeaningLabel = "Listen Meaning",
        listenShlokaLabel = "Listen Shloka",
        stopAudioLabel = "Stop",
        prevStepLabel = "Previous",
        completeNextLabel = "Done & Next",
        finishPujaLabel = "Finish Puja",
        mantraHeader = "Mantra",
        nonJudgmentalNote = "Janeu/Upavastra, Tilak, and Sankalpa adapt gently to your family tradition—sincere devotion matters most."
    )

    private val sanskrit = defaultHindi.copy(
        appTitle = "नित्यपूजा एवं वाहनरक्षा",
        mottoTitle = "धारणात् धर्म इत्याहुः",
        mottoBody = "धर्मः कस्मिन्नपि न बलात् आरोप्यते, अपितु स्वकुलपरम्परया, श्रद्धया, मातृभाषया च सहजेन धार्यते।",
        languageButtonLabel = "भाषा / Language",
        tabPuja = "नित्यपूजा",
        tabPanchang = "पञ्चाङ्गम्",
        tabTravel = "यात्रारक्षा",
        tabJapa = "जपमाला",
        tabProfile = "परिचयः",
        pujaModeHeader = "स्वसुविधानुसारेण पूजाविधिं चिनुत (न कापि बाध्यता)",
        modeDetailedLabel = "विस्तृत षोडशोपचार (१७)",
        modeSimpleLabel = "सरल पञ्चोपचार (५)",
        modeTravelLabel = "वाहन-यात्रारक्षा",
        modeManasLabel = "मानसपूजा",
        heroTitle = "नित्यपूजा एवं रक्षाविधिः",
        heroSubtitle = "पूर्णतः अन्तःसञ्चितम् · सात्त्विकं एवं कुलपरम्परानुसारम्",
        progressLabel = "अद्यतन पूजाप्रगतिः",
        startCta = "पूजाम् आरभत",
        continueCta = "अग्रसरत",
        completedAllCta = "अद्य पूजा पूर्णा",
        allStepsChip = "सर्वे चरणाः",
        showMeaningLabel = "सरलार्थः सन्धिविच्छेदश्च",
        hideMeaningLabel = "अर्थं गोपयत",
        transliterationHeader = "मूल देवनागरी उच्चारणम्:",
        meaningLabel = "सरलार्थः (भावार्थः)",
        listenMeaningLabel = "अर्थं शृणुत",
        listenShlokaLabel = "श्लोकं शृणुत",
        stopAudioLabel = "विरमत",
        prevStepLabel = "पूर्वः",
        completeNextLabel = "पूर्णं च अग्रिमः",
        finishPujaLabel = "समाप्तम्",
        mantraHeader = "मन्त्रः"
    )

    private val marathi = defaultHindi.copy(
        appTitle = "नित्य पूजा व वाहन रक्षा",
        mottoTitle = "धारणात् धर्म इत्याहुः",
        mottoBody = "धर्म कोणावरही लादला जात नाही; आपल्या कुलपरंपरा, श्रद्धा आणि मातृभाषेनुसार तो सहजतेने धारण केला जातो.",
        tabPuja = "नित्य पूजा",
        tabPanchang = "पंचांग व संकल्प",
        tabTravel = "यात्रा मोड",
        tabJapa = "जप माळ",
        tabProfile = "प्रोफाईल",
        pujaModeHeader = "सोयीनुसार पूजा पद्धत निवडा (कोणतीही सक्ती नाही)",
        modeDetailedLabel = "विस्तृत (१७ टप्पे)",
        modeSimpleLabel = "सरळ पंचोपचार (५)",
        modeTravelLabel = "वाहन व यात्रा रक्षा",
        modeManasLabel = "मानस पूजा",
        progressLabel = "आजची पूजा प्रगती",
        startCta = "पूजा सुरू करा",
        continueCta = "पुढे सुरू ठेवा",
        completedAllCta = "आजची पूजा पूर्ण",
        showMeaningLabel = "सोपा अर्थ व संधी-विग्रह पहा",
        hideMeaningLabel = "अर्थ लपवा",
        meaningLabel = "सोपा भावार्थ",
        listenMeaningLabel = "अर्थ ऐका",
        listenShlokaLabel = "श्लोक ऐका",
        stopAudioLabel = "थांबवा",
        prevStepLabel = "मागील",
        completeNextLabel = "पूर्ण व पुढील"
    )

    private val gujarati = defaultHindi.copy(
        appTitle = "નિત્ય પૂજા અને વાહન રક્ષા",
        mottoTitle = "ધારણાત્ ધર્મ ઇત્યાહુઃ",
        mottoBody = "ધર્મ કોઈના પર થોપાતો નથી; પરંતુ પોતાની કુળ-પરંપરા, શ્રદ્ધા અને માતૃભાષા અનુસાર સહજ રીતે ધારણ કરવામાં આવે છે.",
        tabPuja = "નિત્ય પૂજા",
        tabPanchang = "પંચાંગ",
        tabTravel = "યાત્રા રક્ષા",
        tabJapa = "જપ માળા",
        tabProfile = "પ્રોફાઇલ",
        pujaModeHeader = "તમારી અનુકૂળતા મુજબ પૂજા વિધિ પસંદ કરો",
        modeDetailedLabel = "વિસ્તૃત (૧૭ ચરણ)",
        modeSimpleLabel = "સરળ પંચોપચાર (૫)",
        modeTravelLabel = "વાહન અને યાત્રા રક્ષા",
        modeManasLabel = "માનસ પૂજા",
        heroTitle = "નિત્ય પૂજા અને રક્ષા વિધિ",
        progressLabel = "આજની પૂજા પ્રગતિ",
        startCta = "પૂજા શરૂ કરો",
        continueCta = "ચાલુ રાખો",
        completedAllCta = "આજની પૂજા પૂર્ણ",
        allStepsChip = "બધા ચરણ",
        showMeaningLabel = "સરળ અર્થ અને સંધિ-વિચ્છેદ જુઓ",
        hideMeaningLabel = "અર્થ છુપાવો",
        transliterationHeader = "ગુજરાતી લિપિમાં ઉચ્ચારણ:",
        meaningLabel = "સરળ ભાવર્થ",
        listenMeaningLabel = "અર્થ સાંભળો",
        listenShlokaLabel = "શ્લોક સાંભળો",
        stopAudioLabel = "રોકો",
        prevStepLabel = "પાછળ",
        completeNextLabel = "પૂર્ણ અને આગળ",
        mantraHeader = "મંત્ર"
    )

    private val bengali = defaultHindi.copy(
        appTitle = "নিত্য পূজা ও বাহন রক্ষা",
        mottoTitle = "ধারণাৎ ধর্ম ইত্যাহুঃ",
        mottoBody = "ধর্ম কারো ওপর চাপিয়ে দেওয়া হয় না; বরং নিজের কুল-পরম্পরা, শ্রদ্ধা ও মাতৃভাষা অনুযায়ী সহজভাবে ধারণ করা হয়।",
        tabPuja = "নিত্য পূজা",
        tabPanchang = "পঞ্জিকা",
        tabTravel = "যাত্রা রক্ষা",
        tabJapa = "জপ মালা",
        tabProfile = "প্রোফাইল",
        pujaModeHeader = "আপনার সুবিধা অনুযায়ী পূজা পদ্ধতি বেছে নিন",
        modeDetailedLabel = "বিস্তারিত (১৭ ধাপ)",
        modeSimpleLabel = "সরল পঞ্চোপচার (৫)",
        modeTravelLabel = "বাহন ও যাত্রা রক্ষা",
        modeManasLabel = "মানস পূজা",
        heroTitle = "নিত্য পূজা ও রক্ষা বিধি",
        progressLabel = "আজকের পূজার অগ্রগতি",
        startCta = "পূজা শুরু করুন",
        continueCta = "চালিয়ে যান",
        completedAllCta = "আজকের পূজা পূর্ণ",
        allStepsChip = "সব ধাপ",
        showMeaningLabel = "সহজ অর্থ ও সন্ধি-বিচ্ছেদ দেখুন",
        hideMeaningLabel = "অর্থ লুকান",
        transliterationHeader = "বাংলা লিপিতে উচ্চারণ:",
        meaningLabel = "সহজ ভাবার্থ",
        listenMeaningLabel = "অর্থ শুনুন",
        listenShlokaLabel = "শ্লোক শুনুন",
        stopAudioLabel = "থামুন",
        prevStepLabel = "আগের ধাপ",
        completeNextLabel = "সম্পন্ন ও পরবর্তী",
        mantraHeader = "মন্ত্র"
    )

    private val assamese = bengali.copy(
        appTitle = "নিত্য পূজা আৰু বাহন ৰক্ষা",
        mottoBody = "ধৰ্ম কাৰো ওপৰত জাপি দিয়া নহয়; নিজৰ কুল-পৰম্পৰা, শ্ৰদ্ধা আৰু মাতৃভাষা অনুসৰি সহজভাৱে ধাৰণ কৰা হয়।",
        transliterationHeader = "অসমীয়া লিপিত উচ্চাৰণ:",
        listenMeaningLabel = "অৰ্থ শুনক",
        listenShlokaLabel = "শ্লোক শুনক"
    )

    private val odia = defaultHindi.copy(
        appTitle = "ନିତ୍ୟ ପୂଜା ଓ ବାହନ ରକ୍ଷା",
        mottoTitle = "ଧାରଣାତ୍ ଧର୍ମ ଇତ୍ୟାହୁଃ",
        mottoBody = "ଧର୍ମ କାହା ଉପରେ ଥୋପାଯାଏ ନାହିଁ; ନିଜର କୁଳ-ପରମ୍ପରା, ଶ୍ରଦ୍ଧା ଏବଂ ମାତୃଭାଷା ଅନୁଯାୟୀ ସହଜରେ ଧାରଣ କରାଯାଏ।",
        tabPuja = "ନିତ୍ୟ ପୂଜା",
        tabPanchang = "ପାଞ୍ଜି",
        tabTravel = "ଯାତ୍ରା ରକ୍ଷା",
        tabJapa = "ଜପ ମାଳା",
        tabProfile = "ପ୍ରୋଫାଇଲ୍",
        pujaModeHeader = "ନିଜ ସୁବିଧା ଅନୁସାରେ ପୂଜା ବିଧି ବାଛନ୍ତୁ",
        modeDetailedLabel = "ବିସ୍ତୃତ (୧୭ ସୋପାନ)",
        modeSimpleLabel = "ସରଳ ପଞ୍ଚୋପଚାର (୫)",
        modeTravelLabel = "ବାହନ ଓ ଯାତ୍ରା ରକ୍ଷା",
        modeManasLabel = "ମାନସ ପୂଜା",
        heroTitle = "ନିତ୍ୟ ପୂଜା ଓ ରକ୍ଷା ବିଧି",
        progressLabel = "ଆଜିର ପୂଜା ପ୍ରଗତି",
        startCta = "ପୂଜା ଆରମ୍ଭ କରନ୍ତୁ",
        continueCta = "ଜାରି ରଖନ୍ତୁ",
        showMeaningLabel = "ସରଳ ଅର୍ଥ ଦେଖନ୍ତୁ",
        hideMeaningLabel = "ଅର୍ଥ ଲୁଚାନ୍ତୁ",
        transliterationHeader = "ଓଡ଼ିଆ ଲିପିରେ ଉଚ୍ଚାରଣ:",
        meaningLabel = "ସରଳ ଭାବର୍ଥ",
        listenMeaningLabel = "ଅର୍ଥ ଶୁଣନ୍ତୁ",
        listenShlokaLabel = "ଶ୍ଳୋକ ଶୁଣନ୍ତୁ",
        stopAudioLabel = "ରୋକନ୍ତୁ",
        prevStepLabel = "ପୂର୍ବ",
        completeNextLabel = "ପୂର୍ଣ୍ଣ ଓ ପରବର୍ତ୍ତୀ"
    )

    private val punjabi = defaultHindi.copy(
        appTitle = "ਨਿੱਤ ਪੂਜਾ ਅਤੇ ਵਾਹਨ ਰੱਖਿਆ",
        mottoTitle = "ਧਾਰਣਾਤ ਧਰਮ ਇਤਿਆਹੁਃ",
        mottoBody = "ਧਰਮ ਕਿਸੇ ਉੱਤੇ ਥੋਪਿਆ ਨਹੀਂ ਜਾਂਦਾ; ਸਗੋਂ ਆਪਣੀ ਕੁੱਲ-ਪਰੰਪਰਾ, ਸ਼ਰਧਾ ਅਤੇ ਮਾਤ-ਭਾਸ਼ਾ ਅਨੁਸਾਰ ਸਹਿਜ ਹੀ ਧਾਰਨ ਕੀਤਾ ਜਾਂਦਾ ਹੈ।",
        tabPuja = "ਨਿੱਤ ਪੂਜਾ",
        tabPanchang = "ਪੰਚਾਂਗ",
        tabTravel = "ਯਾਤਰਾ ਮੋਡ",
        tabJapa = "ਜਪ ਮਾਲਾ",
        tabProfile = "ਪ੍ਰੋਫ਼ਾਈਲ",
        pujaModeHeader = "ਆਪਣੀ ਸਹੂਲਤ ਅਨੁਸਾਰ ਪੂਜਾ ਵਿਧੀ ਚੁਣੋ",
        modeDetailedLabel = "ਵਿਸਤ੍ਰਿਤ (੧੭ ਚਰਨ)",
        modeSimpleLabel = "ਸਰਲ ਪੰਚੋਪਚਾਰ (੫)",
        modeTravelLabel = "ਵਾਹਨ ਤੇ ਯਾਤਰਾ ਰੱਖਿਆ",
        modeManasLabel = "ਮਾਨਸ ਪੂਜਾ",
        startCta = "ਪੂਜਾ ਸ਼ੁਰੂ ਕਰੋ",
        continueCta = "ਜਾਰੀ ਰੱਖੋ",
        showMeaningLabel = "ਸਰਲ ਅਰਥ ਵੇਖੋ",
        hideMeaningLabel = "ਅਰਥ ਛੁਪਾਓ",
        transliterationHeader = "ਗੁਰਮੁਖੀ ਲਿਪੀ ਵਿੱਚ ਉਚਾਰਨ:",
        meaningLabel = "ਸਰਲ ਅਰਥ",
        listenMeaningLabel = "ਅਰਥ ਸੁਣੋ",
        listenShlokaLabel = "ਸ਼ਲੋਕ ਸੁਣੋ",
        stopAudioLabel = "ਰੋਕੋ"
    )

    private val tamil = defaultHindi.copy(
        appTitle = "நித்திய பூஜை & வாகன பாதுகாப்பு",
        mottoTitle = "தாரணாத் தர்ம இத்யாஹுஃ",
        mottoBody = "தர்மம் எவர் மீதும் திணிக்கப்படுவதில்லை; அது அவரவர் குல மரபு, பக்தி மற்றும் தாய்மொழிக்கேற்ப இயல்பாகக் கடைப்பிடிக்கப்படுகிறது.",
        tabPuja = "நித்திய பூஜை",
        tabPanchang = "பஞ்சாங்கம்",
        tabTravel = "பயண முறை",
        tabJapa = "ஜப மாலை",
        tabProfile = "சுயவிவரம்",
        pujaModeHeader = "உங்கள் வசதிக்கேற்ப பூஜை முறையைத் தேர்ந்தெடுக்கவும்",
        modeDetailedLabel = "விரிவான (17 படி)",
        modeSimpleLabel = "எளிய பஞ்சோபசாரம் (5)",
        modeTravelLabel = "வாகன & பயண பாதுகாப்பு",
        modeManasLabel = "மானச பூஜை",
        heroTitle = "நித்திய பூஜை & பாதுகாப்பு",
        progressLabel = "இன்றைய முன்னேற்றம்",
        startCta = "பூஜையைத் தொடங்குக",
        continueCta = "தொடர்க",
        completedAllCta = "இன்றைய பூஜை நிறைவு",
        allStepsChip = "அனைத்து படிகள்",
        showMeaningLabel = "எளிய பொருள் காண்க",
        hideMeaningLabel = "பொருளை மறைக்க",
        transliterationHeader = "தமிழ் எழுத்துகளில் உச்சரிப்பு:",
        meaningLabel = "எளிய பொருள்",
        listenMeaningLabel = "பொருள் கேட்க",
        listenShlokaLabel = "ஸ்லோகம் கேட்க",
        stopAudioLabel = "நிறுத்து",
        prevStepLabel = "முந்தைய",
        completeNextLabel = "நிறைவு & அடுத்து"
    )

    private val telugu = defaultHindi.copy(
        appTitle = "నిత్య పూజ & వాహన రక్షణ",
        mottoTitle = "ధారణాత్ ధర్మ ఇత్యాహుః",
        mottoBody = "ధర్మం ఎవరిపైనా బలవంతంగా రుద్దబడదు; అది తమ కుల సంప్రదాయం, భక్తి మరియు మాతృభాషకు అనుగుణంగా సహజంగా ఆచరించబడుతుంది.",
        tabPuja = "నిత్య పూజ",
        tabPanchang = "పంచాంగం",
        tabTravel = "ప్రయాణ మోడ్",
        tabJapa = "జప మాల",
        tabProfile = "ప్రొఫైల్",
        pujaModeHeader = "మీ సౌకర్యాన్ని బట్టి పూజా విధానాన్ని ఎంచుకోండి",
        modeDetailedLabel = "విస్తృత (17 దశలు)",
        modeSimpleLabel = "సరళ పంచోపచారం (5)",
        modeTravelLabel = "వాహన & ప్రయాణ రక్షణ",
        modeManasLabel = "మానస పూజ",
        heroTitle = "నిత్య పూజ & రక్షణ విధి",
        progressLabel = "నేటి పురోగతి",
        startCta = "పూజ ప్రారంభించండి",
        continueCta = "కొనసాగించండి",
        completedAllCta = "నేటి పూజ పూర్తి",
        allStepsChip = "అన్ని దశలు",
        showMeaningLabel = "సరళ అర్థం చూడండి",
        hideMeaningLabel = "అర్థం దాచండి",
        transliterationHeader = "తెలుగు లిపిలో ఉచ్చారణ:",
        meaningLabel = "సరళ భావార్థం",
        listenMeaningLabel = "అర్థం వినండి",
        listenShlokaLabel = "శ్లోకం వినండి",
        stopAudioLabel = "ఆపండి",
        prevStepLabel = "మునుపటి",
        completeNextLabel = "పూర్తి & తదుపరి"
    )

    private val kannada = defaultHindi.copy(
        appTitle = "ನಿತ್ಯ ಪೂಜೆ ಮತ್ತು ವಾಹನ ರಕ್ಷಣೆ",
        mottoTitle = "ಧಾರಣಾತ್ ಧರ್ಮ ಇತ್ಯಾಹುಃ",
        mottoBody = "ಧರ್ಮವನ್ನು ಯಾರ ಮೇಲೂ ಹೇರಲಾಗುವುದಿಲ್ಲ; ತಮ್ಮ ಕುಲ ಪರಂಪರೆ, ಶ್ರದ್ಧೆ ಮತ್ತು ಮಾತೃಭಾಷೆಗೆ ಅನುಗುಣವಾಗಿ ಸಹಜವಾಗಿ ಆಚರಿಸಲಾಗುತ್ತದೆ.",
        tabPuja = "ನಿತ್ಯ ಪೂಜೆ",
        tabPanchang = "ಪಂಚಾಂಗ",
        tabTravel = "ಪ್ರಯಾಣ ಮೋಡ್",
        tabJapa = "ಜಪ ಮಾಲೆ",
        tabProfile = "ಪ್ರೊಫೈಲ್",
        pujaModeHeader = "ನಿಮ್ಮ ಅನುಕೂಲಕ್ಕೆ ತಕ್ಕಂತೆ ಪೂಜಾ ವಿಧಾನ ಆಯ್ಕೆ ಮಾಡಿ",
        modeDetailedLabel = "ವಿಸ್ತೃತ (17 ಹಂತ)",
        modeSimpleLabel = "ಸರಳ ಪಂಚೋಪಚಾರ (5)",
        modeTravelLabel = "ವಾಹನ & ಪ್ರಯಾಣ ರಕ್ಷಣೆ",
        modeManasLabel = "ಮಾನಸ ಪೂಜೆ",
        heroTitle = "ನಿತ್ಯ ಪೂಜೆ & ರಕ್ಷಣಾ ವಿಧಿ",
        progressLabel = "ಇಂದಿನ ಪ್ರಗತಿ",
        startCta = "ಪೂಜೆ ಪ್ರಾರಂಭಿಸಿ",
        continueCta = "ಮುಂದುವರಿಸಿ",
        completedAllCta = "ಇಂದಿನ ಪೂಜೆ ಪೂರ್ಣ",
        allStepsChip = "ಎಲ್ಲಾ ಹಂತಗಳು",
        showMeaningLabel = "ಸರಳ ಅರ್ಥ ನೋಡಿ",
        hideMeaningLabel = "ಅರ್ಥ ಮರೆಮಾಡಿ",
        transliterationHeader = "ಕನ್ನಡ ಲಿಪಿಯಲ್ಲಿ ಉಚ್ಚಾರಣೆ:",
        meaningLabel = "ಸರಳ ಭಾವಾರ್ಥ",
        listenMeaningLabel = "ಅರ್ಥ ಕೇಳಿ",
        listenShlokaLabel = "ಶ್ಲೋಕ ಕೇಳಿ",
        stopAudioLabel = "ನಿಲ್ಲಿಸಿ",
        prevStepLabel = "ಹಿಂದಿನ",
        completeNextLabel = "ಪೂರ್ಣ & ಮುಂದಿನ"
    )

    private val malayalam = defaultHindi.copy(
        appTitle = "നിത്യപൂജ & വാഹനരക്ഷ",
        mottoTitle = "ധാരണാത് ധർമ്മ ഇത്യാഹുഃ",
        mottoBody = "ധർമ്മം ആരിലും അടിച്ചേൽപ്പിക്കുന്നതല്ല; സ്വന്തം കുലപരമ്പര, ഭക്തി, മാതൃഭാഷ എന്നിവയ്ക്കനുസരിച്ച് ലളിതമായി ധരിക്കുന്നതാണ്.",
        tabPuja = "നിത്യപൂജ",
        tabPanchang = "പഞ്ചാംഗം",
        tabTravel = "യാത്രാരക്ഷ",
        tabJapa = "ജപമാല",
        tabProfile = "പ്രൊഫൈൽ",
        pujaModeHeader = "നിങ്ങളുടെ സൗകര്യമനുസരിച്ച് പൂജാരീതി തിരഞ്ഞെടുക്കുക",
        modeDetailedLabel = "വിശദമായ (17)",
        modeSimpleLabel = "ലളിത പഞ്ചോപചാരം (5)",
        modeTravelLabel = "വാഹന & യാത്രാരക്ഷ",
        modeManasLabel = "മാനസപൂജ",
        heroTitle = "നിത്യപൂജ & രക്ഷാവിധി",
        progressLabel = "ഇന്നത്തെ പുരോഗതി",
        startCta = "പൂജ ആരംഭിക്കുക",
        continueCta = "തുടരുക",
        completedAllCta = "ഇന്നത്തെ പൂജ പൂർത്തിയായി",
        allStepsChip = "എല്ലാ ഘട്ടങ്ങളും",
        showMeaningLabel = "ലളിത അർത്ഥം കാണുക",
        hideMeaningLabel = "അർത്ഥം മറയ്ക്കുക",
        transliterationHeader = "മലയാളം ലിപിയിൽ ഉച്ചാരണം:",
        meaningLabel = "ലളിത ഭാവാർത്ഥം",
        listenMeaningLabel = "അർത്ഥം കേൾക്കുക",
        listenShlokaLabel = "ശ്ലോകം കേൾക്കുക",
        stopAudioLabel = "നിർത്തുക",
        prevStepLabel = "മുമ്പത്തെ",
        completeNextLabel = "പൂർത്തി & അടുത്തത്"
    )

    private val bhojpuri = defaultHindi.copy(
        mottoBody = "धरम केहू पर थोपल ना जाला, बलुक आपन कुल-परंपरा, श्रद्धा आ मातृभाषा के अनुसार सहज भाव से धारण कइल जाला।",
        pujaModeHeader = "आपन सुविधा से पूजा विधि चुनीं (कवनो जबरदस्ती ना)",
        startCta = "पूजा शुरू करीं",
        continueCta = "आगे जारी राखीं",
        showMeaningLabel = "सरल अरथ देखीं",
        listenMeaningLabel = "अरथ सुनीं",
        listenShlokaLabel = "श्लोक सुनीं"
    )

    private val chhattisgarhi = defaultHindi.copy(
        mottoBody = "धरम कोनो ऊपर थोपे नइ जाए, बलिक अपन कुल-परंपरा, श्रद्धा अउ मातृभाषा अनुसार सहजता ले धारण करे जाथे।",
        pujaModeHeader = "अपन सुभीता ले पूजा विधि चुनव (कोनो जोर-जबरदस्ती नइ)",
        startCta = "पूजा सुरु करव",
        continueCta = "आगू जारी रखव",
        showMeaningLabel = "सरल अरथ देखव",
        listenMeaningLabel = "अरथ सुनव",
        listenShlokaLabel = "श्लोक सुनव"
    )

    private val rajasthani = defaultHindi.copy(
        mottoBody = "धरम किणी पर थोप्यो कोनी जावे, बल्कि आपणै कुल-परंपरा, सरधा अर मातृभाषा मुजब सहजता सूं धारण करीजै।",
        pujaModeHeader = "आपरी सुविधा सूं पूजा विधि चुणो (कोई बाध्यता कोनी)",
        startCta = "पूजा शुरू करो",
        continueCta = "आगे जारी राखो",
        showMeaningLabel = "सरल अरथ देखो",
        listenMeaningLabel = "अरथ सुणो",
        listenShlokaLabel = "श्लोक सुणो"
    )

    private val maithili = defaultHindi.copy(
        mottoBody = "धर्म ककरो पर थोपल नहि जाइत अछि, अपितु अपन कुल-परंपरा, श्रद्धा आ मातृभाषाक अनुसार सहज रूपें धारण कएल जाइत अछि।",
        startCta = "पूजा आरंभ करू",
        listenMeaningLabel = "अर्थ सुनू",
        listenShlokaLabel = "श्लोक सुनू"
    )

    private val nepali = defaultHindi.copy(
        mottoBody = "धर्म कसैमाथि थोपिएको हुँदैन, बरु आफ्नो कुल-परम्परा, श्रद्धा र मातृभाषा अनुसार सहजै धारण गरिन्छ।",
        startCta = "पूजा सुरु गर्नुहोस्",
        listenMeaningLabel = "अर्थ सुन्नुहोस्",
        listenShlokaLabel = "श्लोक सुन्नुहोस्"
    )

    fun forLanguage(language: AppLanguage): LocalizedStrings = when (language) {
        AppLanguage.ENGLISH -> english
        AppLanguage.SANSKRIT -> sanskrit
        AppLanguage.MARATHI, AppLanguage.KONKANI -> marathi
        AppLanguage.GUJARATI -> gujarati
        AppLanguage.BENGALI, AppLanguage.MANIPURI -> bengali
        AppLanguage.ASSAMESE -> assamese
        AppLanguage.ODIA -> odia
        AppLanguage.PUNJABI -> punjabi
        AppLanguage.TAMIL -> tamil
        AppLanguage.TELUGU -> telugu
        AppLanguage.KANNADA -> kannada
        AppLanguage.MALAYALAM -> malayalam
        AppLanguage.BHOJPURI -> bhojpuri
        AppLanguage.CHHATTISGARHI -> chhattisgarhi
        AppLanguage.RAJASTHANI -> rajasthani
        AppLanguage.MAITHILI -> maithili
        AppLanguage.NEPALI -> nepali
        AppLanguage.URDU -> defaultHindi.copy(
            mottoBody = "دھرم کسی پر مسلط نہیں کیا جاتا، بلکہ اپنی خاندانی روایت، عقیدت اور مادری زبان کے مطابق آسانی سے اپنایا جاتا ہے۔ (" + defaultHindi.mottoBody + ")"
        )
        AppLanguage.SINDHI -> defaultHindi.copy(
            mottoBody = "ڌرم ڪنهن تي مڙهيو ناهي ويندو، پر پنهنجي خانداني روايت، شردھا ۽ مادري ٻولي موجب سهولت سان اپنايو ويندو آهي।"
        )
        AppLanguage.DOGRI -> defaultHindi.copy(
            mottoBody = "धर्म कुसै पर थोपेआ नेईं जंदा, बल्कि अपनी कुल-परंपरा, श्रद्धा ते मातृभाषा अनुसार सहज कन्नै धारण कीता जंदा ऐ।"
        )
        AppLanguage.KASHMIRI -> defaultHindi.copy(
            mottoBody = "धर्म कांहिस प्यठ थोपुन ने, बल्कि पनिनि कुल-परंपरा, श्रद्धा ते मातृभाषा अनुसार सहज धारण करुन। (" + defaultHindi.mottoBody + ")"
        )
        AppLanguage.SANTALI -> defaultHindi.copy(
            mottoBody = "ᱫᱷᱚᱨᱚᱢ ᱫᱚ ᱚᱠᱚᱭ ᱪᱮᱛᱟᱱ ᱨᱮᱦᱚᱸ ᱵᱟᱝ ᱞᱟᱫᱟᱜ-ᱟ; ᱟᱯᱱᱟᱨ ᱜᱷᱟᱨᱚᱸᱡᱽ ᱨᱤᱛᱤ, ᱥᱨᱚᱫᱷᱟ ᱟᱨ ᱟᱭᱳ ᱟᱲᱟᆼ ᱞᱮᱠᱟᱛᱮ ᱟᱞᱜᱟ ᱛᱮ ᱟᱯᱱᱟᱨᱚᱜ-ᱟ।"
        )
        AppLanguage.BODO -> defaultHindi.copy(
            mottoBody = "धर्मया सोरनि सायावबो बयखौनो जोबोरै दोन्नो हाया; गावनि कुल-परम्परा, श्रद्धा आरो बिमानि रावजों जोनोमनिफ्रायनो मोजाङै नाजावजायो।"
        )
        AppLanguage.HINDI -> defaultHindi
    }
}
