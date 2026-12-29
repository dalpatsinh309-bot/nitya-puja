package com.example.data

import com.example.model.FamilyMemberRole
import com.example.model.PujaChapter
import com.example.model.PujaStep
import com.example.model.RitualBlock
import com.example.model.Sampradaya
import com.example.model.UserProfile
import com.example.model.VahanStep
import com.example.model.toDevanagariDigits
import com.example.util.PanchangCalculator

data class ShlokaStudyItem(
    val title: String,
    val shlokaLines: List<String>,
    val sandhiVichchhed: String,
    val simpleMeaning: String,
    val scriptureProof: String
)

data class RootsQuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

object PujaContentRepository {

    /**
     * Generates a dynamic Sanskrit Pitru Vandana verse from user-entered ancestors
     * without ever hardcoding personal creator family names.
     */
    fun buildDynamicPitruVandanaShloka(profile: UserProfile): List<String> {
        val relMode = profile.effectiveRelationshipMode
        val named = profile.ancestors.map { it.name.trim() }.filter { it.isNotBlank() }

        fun findByRelation(keywords: List<String>, exclude: List<String> = emptyList()): String? =
            profile.ancestors.firstOrNull { anc ->
                val rel = anc.relation.trim()
                val gen = anc.generationLabel.trim()
                anc.name.isNotBlank() &&
                    keywords.any { kw -> rel.contains(kw, ignoreCase = true) || gen.contains(kw, ignoreCase = true) } &&
                    exclude.none { ex -> rel.contains(ex, ignoreCase = true) || gen.contains(ex, ignoreCase = true) }
            }?.name?.trim()

        val gf = findByRelation(listOf("पितामह", "दादा", "आर्यश्वशुर", "प्रपितामह"), exclude = listOf("ज्येष्ठ"))
            ?: named.getOrNull(0)
        val eu = findByRelation(listOf("ज्येष्ठ", "ताऊ", "बड़े पिता", "बड़े पापा"))
            ?: named.getOrNull(1)
        val f = findByRelation(listOf("पिता", "श्वशुर", "ससुर"), exclude = listOf("पितामह", "आर्यश्वशुर", "ज्येष्ठ", "प्रपितामह"))
            ?: named.getOrNull(2)
        val m = findByRelation(listOf("माता", "दादी", "सास", "पत्नी", "धर्मपत्नी", "भाभी", "भ्रातृजाया", "सती"))
            ?: named.getOrNull(3)

        val gPart = gf ?: "कुलपूर्वजं"
        val uPart = eu ?: "कुलज्येष्ठं"
        val fPart = f ?: "कुलपितरं"
        val mPart = m ?: "कुलमातरम्"

        return when (relMode) {
            com.example.model.FamilyRelationshipMode.SELF_YAJAMAN -> listOf(
                "पितामहं $gPart ज्येष्ठतातं च $uPart।",
                "पितरं $fPart च धर्मपत्नीम् $mPart॥"
            )
            com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI -> listOf(
                "आर्यश्वशुरं $gPart ज्येष्ठश्वशुरं च $uPart।",
                "श्वशुरं $fPart च पूज्याम् $mPart सतीम्॥"
            )
            com.example.model.FamilyRelationshipMode.SON,
            com.example.model.FamilyRelationshipMode.DAUGHTER -> listOf(
                "प्रपितामहं $gPart ज्येष्ठपितामहं $uPart।",
                "पितामहं $fPart च पूज्यां मातरम् $mPart॥"
            )
            com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER -> listOf(
                "पितामहं $gPart ज्येष्ठतातं च $uPart।",
                "पितरं $fPart च भ्रातृजायाम् $mPart॥"
            )
        }
    }

    fun getPujaSteps(
        profile: UserProfile,
        panchangOverrides: Map<String, String>? = null,
        selectedFestivalId: String? = null,
        selectedNavratriDeviId: String? = null
    ): List<PujaStep> {
        val selectedFestival = RegionalFestivalsDatabase.findById(selectedFestivalId)
        val selectedNavratriDevi = NavratriSadhanaDatabase.findDeviById(selectedNavratriDeviId)
        val sankalpText = PanchangCalculator.generateSatvikSankalpMantra(
            profile = profile,
            overrides = panchangOverrides,
            selectedFestival = selectedFestival,
            selectedNavratriDevi = selectedNavratriDevi
        )
        val sandhyaMantra = PanchangCalculator.getTraditionalSandhyaMantra(profile)
        val peethaLine = if (profile.sampradaya == Sampradaya.SMARTA_SHANKAR) {
            "${profile.smartaPeetha.peethaName} — ${profile.effectiveGuruName}"
        } else {
            "${profile.sampradaya.label} — ${profile.effectiveGuruName}"
        }
        val ancestorNamesJoined = profile.ancestors.joinToString(", ") { "${it.relation}: ${it.name}" }

        return listOf(
            PujaStep(
                id = "charan_1_pavitri",
                stepBadge = "१",
                title = "पवित्री एवं उत्तरीय वस्त्र धारण करना",
                ritualTag = "पवित्री धारण",
                chapter = PujaChapter.PURVANG,
                blocks = listOf(
                    RitualBlock.Instruction("पूजा आरंभ करने से पूर्व दाहिने हाथ में पवित्र जल लेकर स्वयं व पूजा सामग्री पर छिड़कें, दाहिने हाथ की अनामिका में कुशा/स्वर्ण/रजत की पवित्री धारण करें और उत्तरीय वस्त्र ओढ़ें।"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा।",
                            "यः स्मरेत्पुण्डरीकाक्षं स बाह्याभ्यन्तरः शुचिः॥",
                            "पवित्रपाणिः शुचिरुत्तरीयसमन्वितः।",
                            "आचम्य प्राणिनां शुद्ध्यै पूजां समुपक्रमेत्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं कर्मकाण्ड प्रदीप",
                        sandhiVichchhed = "अ + पवित्रः · सर्व + अवस्थाम् · गतः + अपि · स्मरेत् + पुण्डरीक + अक्षम् · बाह्य + आभ्यन्तरः · शुचिः + उत्तरीय + समन्वितः",
                        simpleMeaning = "पवित्र हो या अपवित्र, किसी भी अवस्था में स्थित व्यक्ति जब कमलनयन भगवान श्री विष्णु का स्मरण करता है, तो वह बाहर और भीतर दोनों से शुद्ध हो जाता है। पवित्र हाथों और अंगवस्त्र सहित आचमन कर सबके कल्याण हेतु पूजा आरंभ करनी चाहिए।"
                    ),
                    RitualBlock.Mantra("ॐ केशवाय नमः, ॐ नारायणाय नमः, ॐ माधवाय नमः, ॐ पवित्रं धारयामि।")
                )
            ),
            PujaStep(
                id = "charan_2_asan_raksha",
                stepBadge = "२",
                title = "आसन शुद्धि, पृथ्वी वंदन एवं स्थल-दिशा-आत्मरक्षा",
                ritualTag = "आसन व रक्षा",
                chapter = PujaChapter.PURVANG,
                blocks = listOf(
                    RitualBlock.Instruction("अपने बैठने के आसन को स्पर्श कर पृथ्वी माता को प्रणाम करें तथा विघ्नों को हटाने एवं दिशाओं की रक्षा का मंत्र बोलें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "पृथ्वि त्वया धृता लोका देवि त्वं विष्णुना धृता।",
                            "त्वं च धारय मां नित्यं पवित्रं कुरु चासनम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: तैत्तिरीय संहिता एवं ऋग्वेद",
                        sandhiVichchhed = "पृथ्वि · त्वया · धृताः · लोकाः · देवि · त्वम् · विष्णुना · धृता · त्वम् · च · धारय · माम् · नित्यम् · पवित्रम् · कुरु · च + आसनम्",
                        simpleMeaning = "हे पृथ्वी माता! आपने समस्त लोकों को धारण किया है और भगवान विष्णु ने आपको धारण किया है। आप मुझे भी सदा संभालें और मेरे इस पूजा आसन को पवित्र करें।"
                    ),
                    RitualBlock.Mantra("अपसर्पन्तु ते भूता ये भूताः पृथ्वीस्थिताः। ये भूता विघ्नकर्तारस्ते नश्यन्तु शिवाज्ञया॥"),
                    RitualBlock.Instruction("अब दसों दिशाओं की रक्षा एवं आत्मरक्षा का मंत्र बोलें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "प्राच्यां रक्षतु गोविन्दः आग्नेय्यां गरुडध्वजः।",
                            "याम्यां रक्षतु वाराहो नैऋत्यां मधुसूदनः॥",
                            "प्रतीच्यां वारुणो रक्षेद् वायव्यां प्राणनायकः।",
                            "उदीच्यां श्रीपतिर्लक्ष्म्या ऐशान्यां परमेश्वरः॥",
                            "ऊर्ध्वं गोवर्धनो रक्षेदधस्ताद्धरणीधरः।",
                            "एवं दशदिशो रक्षेद् वासुदेवो जनार्दनः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: रुद्रयामल तन्त्र एवं मण्डूक उपनिषद",
                        sandhiVichchhed = "श्रीपतिः + लक्ष्म्या · रक्षेत् + अधस्तात् + धरणीधरः · दश + दिशः · वासुदेवः · जनार्दनः",
                        simpleMeaning = "पूर्व में गोविन्द, दक्षिण में वाराह, पश्चिम में वरुण, उत्तर में लक्ष्मीपति, ऊपर गोवर्धनधारी और नीचे धरणीधर—इस प्रकार दसों दिशाओं में भगवान वासुदेव हमारी रक्षा करें।"
                    )
                )
            ),
            PujaStep(
                id = "charan_3_achaman_shuddhi",
                stepBadge = "३",
                title = "शरीर और मन का शुद्धिकरण एवं आचमन",
                ritualTag = "आचमन शुद्धि",
                chapter = PujaChapter.PURVANG,
                blocks = listOf(
                    RitualBlock.Instruction("आचमनी से दाहिने हाथ की हथेली में जल लेकर तीन बार आचमन करें और शरीर को पवित्र करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा।",
                            "यः स्मरेत्पुण्डरीकाक्षं स बाह्याभ्यन्तरः शुचिः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं कर्मकाण्ड प्रदीप",
                        sandhiVichchhed = "अपवित्रः · पवित्रः · वा · सर्व + अवस्थाम् · गतः + अपि · वा · यः · स्मरेत् + पुण्डरीक + अक्षम् · सः · बाह्य + आभ्यन्तरः · शुचिः",
                        simpleMeaning = "चाहे मनुष्य पवित्र हो या अपवित्र, किसी भी स्थिति में क्यों न हो—जो कमलनयन भगवान विष्णु का स्मरण करता है, वह बाहर और भीतर से पूर्णतः शुद्ध हो जाता है।"
                    ),
                    RitualBlock.Mantra("ॐ केशवाय स्वाहा। ॐ नारायणाय स्वाहा। ॐ माधवाय स्वाहा।\nहृषिकेशाय नमः। पुनश्च आचम्य, ॐ गोविन्दाय नमः॥")
                )
            ),
            PujaStep(
                id = "charan_pranayama",
                stepBadge = "४",
                title = "संक्षिप्त प्राणायाम (२ मिनट)",
                ritualTag = "प्राणायाम",
                chapter = PujaChapter.PURVANG,
                blocks = listOf(
                    RitualBlock.Instruction(
                        "रीढ़ सीधी कर स्थिर आसन पर बैठें और नेत्र कोमलता से बंद करें। दाहिने हाथ के अंगूठे (दाहिने अंगूठे) से दाहिनी नासिका बंद कर बायीं नासिका से ४ सेकंड श्वास भीतर लें (पूरक), फिर दोनों नासिका हल्के से बंद रखकर ४ सेकंड सहजता से भीतर रोकें (कुम्भक), और अनामिका से बायीं नासिका बंद कर दाहिनी नासिका से ६ सेकंड धीरे-धीरे श्वास बाहर छोड़ें (रेचक)। इसी क्रम को विपरीत नासिका से दोहराकर शांत चित्त से ३ चक्र (अनुलोम-विलोम / नाड़ी शोधन) पूर्ण करें।"
                    ),
                    RitualBlock.PranayamaTimerEmbed,
                    if (profile.hasYajnopavita) {
                        RitualBlock.Mantra(
                            "प्राणायाम मंत्र (यज्ञोपवीत परंपरा):\n" +
                                "ॐ भूः ॐ भुवः ॐ स्वः ॐ महः ॐ जनः ॐ तपः ॐ सत्यम्।\n" +
                                "अथवा सहज नाम-स्मरण: 'ॐ नमः शिवाय' / 'ॐ नमो भगवते वासुदेवाय' का मानसिक जप करें।"
                        )
                    } else {
                        RitualBlock.Mantra(
                            "प्राणायाम नाम-स्मरण (सरल पौराणिक परंपरा — बिना जनेऊ):\n" +
                                "'ॐ नमः शिवाय' अथवा 'ॐ नमो भगवते वासुदेवाय' का शांत मानसिक स्मरण करते हुए ३ चक्र पूर्ण करें।"
                        )
                    },
                    RitualBlock.Note(
                        "शारीरिक असुविधा, उच्च रक्तचाप या श्वास रोग होने पर कुम्भक (श्वास रोकना) न करें—केवल सहज पूरक (४ सेकंड) व रेचक (६ सेकंड) करें।"
                    ),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "अहं वैश्वानरो भूत्वा प्राणिनां देहमाश्रितः।",
                            "प्राणापानसमायुक्तः पचाम्यन्नं चतुर्विधम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: श्रीमद्भगवद्गीता १५.१४ (प्राण-अपान समन्वय स्मरण)",
                        sandhiVichchhed = "अहम् · वैश्वानरः · भूत्वा · प्राणिनाम् · देहम् + आश्रितः · प्राण + अपान + समायुक्तः · पचामि + अन्नम् · चतुः + विधम्",
                        simpleMeaning = "प्रभु श्रीकृष्ण कहते हैं: मैं ही समस्त प्राणियों के शरीर में वैश्वानर अग्नि बनकर, प्राण और अपान वायु से संयुक्त होकर चार प्रकार के अन्न (चर्व्य, चोष्य, लेह्य, पेय) को पचाता हूँ।"
                    ),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "चले वाते चलं चित्तं निश्चले निश्चलं भवेत्।",
                            "योगी स्थाणुत्वमाप्नोति ततो वायुं निरोधयेत्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: हठप्रदीपिका २.२ एवं महर्षि पतञ्जलि योगसूत्र २.४९",
                        sandhiVichchhed = "चले · वाते · चलम् · चित्तम् · निश्चले · निश्चलम् · भवेत् · स्थाणुत्वम् + आप्नोति · ततः · वायुम् · निरोधयेत्",
                        simpleMeaning = "जब तक श्वास (वायु) चंचल रहती है तब तक मन भी चंचल रहता है, और श्वास स्थिर होने पर मन स्वतः एकाग्र व शांत हो जाता है; इसलिए पूजन से पूर्व प्राणायाम करना चाहिए।"
                    )
                ),
                customSpeechText = buildString {
                    append("चरण ४: संक्षिप्त प्राणायाम (२ मिनट). ")
                    append("रीढ़ सीधी रखकर स्थिर आसन पर बैठें। दाहिने अंगूठे से दाहिनी नासिका बंद कर बायीं नासिका से ४ सेकंड पूरक करें, ४ सेकंड सहज कुम्भक रखें और अनामिका से बायीं नासिका बंद कर दाहिनी नासिका से ६ सेकंड रेचक करें। ")
                    append("इस प्रकार ३ शांत चक्र करें। ")
                    if (profile.hasYajnopavita) {
                        append("ॐ भूः ॐ भुवः ॐ स्वः ॐ महः ॐ जनः ॐ तपः ॐ सत्यम्। अथवा ॐ नमः शिवाय, ॐ नमो भगवते वासुदेवाय का मानसिक जप करें। ")
                    } else {
                        append("ॐ नमः शिवाय अथवा ॐ नमो भगवते वासुदेवाय का मानसिक जप करें। ")
                    }
                    append("अहं वैश्वानरो भूत्वा प्राणिनां देहमाश्रितः। प्राणापानसमायुक्तः पचाम्यन्नं चतुर्विधम्॥ ")
                    append("चले वाते चलं चित्तं निश्चले निश्चलं भवेत्। योगी स्थाणुत्वमाप्नोति ततो वायुं निरोधयेत्॥")
                }
            ),
            PujaStep(
                id = "charan_4_tilak_deep",
                stepBadge = "५",
                title = "तिलक धारण (${profile.activeTilakStyle.label}), दीप एवं दैनिक संकल्प",
                ritualTag = "तिलक, दीप व संकल्प",
                chapter = PujaChapter.PURVANG,
                blocks = listOf(
                    RitualBlock.Note("सक्रिय परंपरा: ${profile.sampradaya.label}\nतिलक विधि (${profile.activeTilakStyle.label}): ${profile.activeTilakStyle.howToApply}"),
                    RitualBlock.Instruction("अपने मस्तक पर ${profile.activeTilakStyle.label} धारण करें तथा पूजा की साक्षी हेतु दीपक प्रज्वलित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "चन्दनं धारयेद् यस्तु भालमध्ये समाहितः।",
                            "स पूज्यो सर्वलोकेषु देवतासु च सर्वदा॥",
                            "भो दीप ब्रह्मरूपस्त्वं ज्योतिषां प्रभुरव्ययः।",
                            "आरोग्यं देहि मे सौभाग्यं बुद्धिमच्च परं सुखम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: निर्णयसिन्धु एवं भविष्योत्तर पुराण",
                        sandhiVichchhed = "चन्दनम् · धारयेत् + यः + तु · भाल + मध्ये · समाहितः · ब्रह्म + रूपः + त्वम् · प्रभुः + अव्ययः · बुद्धि + मत् + च",
                        simpleMeaning = "जो एकाग्र मन से मस्तक के मध्य में पवित्र तिलक/चंदन धारण करता है वह सर्वत्र आदरणीय होता है। हे दीपक! आप स्वयं ब्रह्मरूप हैं, हमें उत्तम स्वास्थ्य, सौभाग्य और सद्बुद्धि प्रदान करें।"
                    ),
                    RitualBlock.Mantra("ॐ दीपज्योतिः परब्रह्म दीपज्योतिर्जनार्दनः। दीपो हरतु मे पापं दीपज्योतिर्नमोऽस्तु ते॥"),
                    RitualBlock.Note("${sandhyaMantra.title}\n${sandhyaMantra.mantraText}\n(${sandhyaMantra.scriptureProof})")
                ),
                customSpeechText = buildString {
                    append("चरण ५: ${profile.activeTilakStyle.label}, दीप प्रज्वलन एवं दैनिक संकल्प. ")
                    append("${profile.activeTilakStyle.howToApply} ")
                    append("चन्दनं धारयेद् यस्तु भालमध्ये समाहितः। स पूज्यो सर्वलोकेषु देवतासु च सर्वदा॥ ")
                    append("ॐ दीपज्योतिः परब्रह्म दीपज्योतिर्जनार्दनः। दीपो हरतु मे पापं दीपज्योतिर्नमोऽस्तु ते॥ ")
                    append("आज का संप्रदाय व यज्ञोपवीत अनुसार मंत्र: ${sandhyaMantra.mantraText} ")
                    append("अब आज का दैनिक सात्विक संकल्प मंत्र: ")
                    append(sankalpText)
                }
            ),
            PujaStep(
                id = "charan_5_guru_vandan",
                stepBadge = "६",
                title = when (profile.sampradaya) {
                    Sampradaya.KABIR_PANTH -> "सद्गुरु कबीर साहेब एवं धर्मदास साहेब वंदन"
                    Sampradaya.SATNAMI -> "परम पूज्य गुरु घासीदास बाबा जी वंदना"
                    Sampradaya.JAIN_SAMAJ -> "२४ तीर्थंकर भगवान एवं श्री णमोकार महामंत्र वंदना"
                    Sampradaya.SIKH_NANAKPANTHI -> "इक ओंकार सतनाम एवं दस गुरु साहिबान वंदना"
                    else -> "श्री गुरुदेव एवं परंपरा वंदन"
                },
                ritualTag = "गुरु वंदना",
                chapter = PujaChapter.PURVANG,
                blocks = buildList {
                    add(RitualBlock.Note("वर्तमान परंपरा व पीठ: $peethaLine"))
                    when (profile.sampradaya) {
                        Sampradaya.KABIR_PANTH -> {
                            add(RitualBlock.Note("अभिवादन: 'साहेब बंदगी' | श्वेत चंदन तिलक एवं सद्गुरु कबीर साहेब व श्री धर्मदास साहेब की सात्त्विक वंदना करें:"))
                            add(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "गुरु गोविन्द दोऊ खड़े, काके लागूं पाय।",
                                        "बलिहारी गुरु आपने, गोविन्द दियो बताय॥",
                                        "जाति न पूछो साधु की, पूछ लीजिए ज्ञान।",
                                        "मोल करो तलवार का, पड़ा रहन दो म्यान॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: कबीर बीजक साखी व सद्गुरु वंदना",
                                    sandhiVichchhed = "गुरु + गोविन्द · दोऊ खड़े · काके लागूँ पाय · बलिहारी · गुरु आपने",
                                    simpleMeaning = "हे सद्गुरु कबीर साहेब और धर्मदास साहेब! साहेब बंदगी। गुरु ही सच्चे ज्ञान और परमात्मा का मार्ग दिखाते हैं—प्रभु से भी पहले हम सद्गुरु के चरणों में नमन करते हैं।"
                                )
                            )
                            add(RitualBlock.Mantra("साहेब बंदगी। सद्गुरु कबीर साहेब एवं श्री धर्मदास साहेब चरणकमलेभ्यो नमः, ध्यानं समर्पयामि।"))
                        }
                        Sampradaya.SATNAMI -> {
                            add(RitualBlock.Note("अभिवादन: 'सतनाम' | श्वेत ध्वज (जैतखाम) स्मरण करते हुए परम पूज्य गुरु घासीदास बाबा जी की सत्य-अहिंसा वंदना करें:"))
                            add(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "मनखे-मनखे एक समान, सत्य ही ईश्वर का नाम।",
                                        "अहिंसा, करुणा, सादा जीवन — गुरु घासीदास उपदेश महान॥",
                                        "श्वेत ध्वज जैतखाम साक्षी, निर्मल मन से सतनाम ध्यावें।",
                                        "सत्य के मार्ग चलें सदा हम, सब जीवों का मंगल गावें॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: सतनाम पन्थ उपदेश व गुरु घासीदास वंदना",
                                    sandhiVichchhed = "मनखे-मनखे · एक + समान · सत्य + ही · अ + हिंसा · श्वेत + ध्वज · सत् + नाम",
                                    simpleMeaning = "जय सतनाम! परम पूज्य गुरु घासीदास बाबा जी के सप्त सिद्धांतों—सत्य, अहिंसा, समता व सात्विकता—को स्मरण कर श्वेत ध्वज जैतखाम के समक्ष नमन करते हैं।"
                                )
                            )
                            add(RitualBlock.Mantra("सतनाम। परम पूज्य गुरु घासीदास बाबा जी चरणकमलेभ्यो नमः, श्वेत ध्वज जैतखाम स्मरणं समर्पयामि।"))
                        }
                        Sampradaya.JAIN_SAMAJ -> {
                            add(RitualBlock.Note("अभिवादन: 'जय जिनेन्द्र' | केसर/चंदन तिलक धारण कर २४ तीर्थंकर भगवान (श्री आदिनाथ ऋषभदेव जी, श्री पार्श्वनाथ जी, श्री महावीर स्वामी जी) तथा पञ्चपरमेष्ठी का स्मरण करें:"))
                            add(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "णमो अरिहंताणं, णमो सिद्धाणं,",
                                        "णमो आयरियाणं, णमो उवज्झायाणं,",
                                        "णमो लोए सव्वसाहूणं।",
                                        "एसो पंच णमोक्कारो, सव्व पावप्पणासणो।",
                                        "मंगलाणं च सव्वेसिं, पढमं हवइ मंगलं॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: श्री णमोकार महामंत्र (जैन आगम)",
                                    sandhiVichchhed = "णमो + अरिहंताणम् · णमो + सिद्धाणम् · सव्व + साहूणम् · सव्व + पाव + प्पणासणो · पढमम् + मंगलम्",
                                    simpleMeaning = "जय जिनेन्द्र! समस्त अरिहंत, सिद्ध, आचार्य, उपाध्याय एवं लोक के सभी साधुओं को नमस्कार है। यह पंच परमेष्ठी नमस्कार सभी पापों का नाशक एवं सर्वप्रथम मंगलकारी महामंत्र है।"
                                )
                            )
                            add(RitualBlock.Mantra("जय जिनेन्द्र। श्री आदिनाथ ऋषभदेव, श्री पार्श्वनाथ, श्री महावीर स्वामी आदि २४ तीर्थंकर भगवद्भ्यः तथा शासन देवी-देवता (माता पद्मावती, चक्रेश्वरी, अम्बिका, सच्चियाय माता, श्री नाकोड़ा भैरव व श्री घण्टाकर्ण महावीर जी) भ्यः नमः।"))
                        }
                        Sampradaya.SIKH_NANAKPANTHI -> {
                            add(RitualBlock.Note("अभिवादन: 'वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह' एवं 'सतनाम श्री वाहेगुरु' | मूल मंत्र तथा श्री गुरु नानक देव जी से श्री गुरु गोबिंद सिंह जी महाराज व शब्द-गुरु श्री गुरु ग्रंथ साहिब जी का स्मरण करें:"))
                            add(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "इक ओंकार सतनाम करता पुरखु निरभउ निरवैरु",
                                        "अकाल मूरति अजूनी सैभं गुर प्रसादि॥",
                                        "जपु॥ आदि सचु जुगादि सचु।",
                                        "है भी सचु नानक होसी भी सचु॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: श्री गुरु ग्रंथ साहिब जी (मूल मंत्र व जपुजी साहिब)",
                                    sandhiVichchhed = "इक + ओंकार · सत् + नाम · करता + पुरखु · निर् + भउ · निर् + वैरु · अ + काल मूरति · अ + जूनी · स्वयम् + भम् · गुर + प्रसादि",
                                    simpleMeaning = "अकाल पुरख परमात्मा एक है, उसका नाम सत्य है, वह सृष्टि का कर्ता, निर्भय, निर्वैर, काल से परे, अजन्मा और स्वयं प्रकाशित है तथा गुरु की कृपा से प्राप्त होता है।"
                                )
                            )
                            add(RitualBlock.Mantra("वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह! सतनाम श्री वाहेगुरु। दसों गुरु साहिबान (श्री गुरु नानक देव जी से श्री गुरु गोबिंद सिंह जी महाराज) एवं शब्द-गुरु श्री गुरु ग्रंथ साहिब जी के पावन चरणों में कोटि-कोटि नमन।"))
                        }
                        else -> {
                            add(RitualBlock.Instruction("पितृ स्मरण (चरण ६) से पूर्व अनिवार्य रूप से अपने सद्गुरुदेव भगवान एवं समस्त पूज्य संतों-ऋषियों का वंदन करें:"))
                            if (profile.sampradaya == Sampradaya.VALMIKI_PARAMPARA) {
                                val valmiki = AuthenticShastraDatabase.valmikiVandana
                                add(
                                    RitualBlock.Shloka(
                                        lines = valmiki.lines,
                                        label = "📖 शास्त्र प्रमाण: ${valmiki.scripturalReference}",
                                        sandhiVichchhed = valmiki.sandhiVichchhed,
                                        simpleMeaning = valmiki.simpleMeaningHindi
                                    )
                                )
                            } else if (profile.sampradaya == Sampradaya.MATA_SHABARI_PARAMPARA || profile.sampradaya == Sampradaya.NISHADRAJ_PARAMPARA) {
                                val shabari = AuthenticShastraDatabase.shabariRamSamvad
                                add(
                                    RitualBlock.Shloka(
                                        lines = shabari.lines,
                                        label = "📖 शास्त्र प्रमाण: ${shabari.scripturalReference}",
                                        sandhiVichchhed = shabari.sandhiVichchhed,
                                        simpleMeaning = shabari.simpleMeaningHindi
                                    )
                                )
                            } else if (profile.sampradaya.isGreatSaintTradition) {
                                val bhagavata = AuthenticShastraDatabase.santBhaktaSamman
                                add(
                                    RitualBlock.Shloka(
                                        lines = bhagavata.lines,
                                        label = "📖 शास्त्र प्रमाण: ${bhagavata.scripturalReference}",
                                        sandhiVichchhed = bhagavata.sandhiVichchhed,
                                        simpleMeaning = bhagavata.simpleMeaningHindi
                                    )
                                )
                            }
                            add(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।",
                                        "गुरुः साक्षात् परं ब्रह्म तस्मै श्रीगुरवे नमः॥",
                                        "अखंडमण्डलाकारं व्याप्तं येन चराचरम्।",
                                        "तत्पदं दर्शितं येन तस्मै श्रीगुरवे नमः॥",
                                        "सदाशिवसमारम्भां शङ्कराचार्यमध्यमाम्।",
                                        "अस्मदाचार्यपर्यन्तां वन्दे गुरुपरम्पराम्॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: स्कन्द पुराण (गुरु गीता)",
                                    sandhiVichchhed = "गुरुः + ब्रह्मा · गुरुः + विष्णुः · गुरुः + देवः · महेश्वरः · अखण्ड + मण्डल + आकारम् · तत् + पदम् · सदाशिव + समारम्भाम् · अस्मत् + आचार्य + पर्यन्ताम्",
                                    simpleMeaning = "गुरु ही सृजनकर्त्ता ब्रह्मा, पालनकर्त्ता विष्णु और संहारक महेश्वर हैं; वास्तव में गुरु साक्षात् परब्रह्म हैं। आदि शंकराचार्य, चारों पीठ (ज्योतिर्मठ, शृंगेरी, द्वारका, पुरी), दीक्षा गुरुदेव (${profile.effectiveGuruName}) एवं समग्र गुरु-परंपरा को बारम्बार नमन है।"
                                )
                            )
                            add(RitualBlock.Mantra("ॐ श्रीसद्गुरुदेव (${profile.effectiveGuruName}) चरणकमलेभ्यो नमः, ध्यानं समर्पयामि।"))
                        }
                    }
                }
            ),
            PujaStep(
                id = "charan_6_pitri_smaran",
                stepBadge = "७",
                title = "सूर्य अर्घ्य, पितृ देव, कुल-पूर्वज एवं सती-वीरांगना स्मरण",
                ritualTag = "सूर्य व पितृ स्मरण",
                chapter = PujaChapter.PITRI_DEV_VANDANA,
                blocks = listOf(
                    RitualBlock.Instruction("पहले भगवान सूर्यनारायण को श्रद्धापूर्वक जल अर्घ्य एवं प्रणाम अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "एहि सूर्य सहस्रांशो तेजोराशे जगत्पते।",
                            "अनुकम्पय मां भक्त्या गृहाणार्घ्यं दिवाकर॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: आदित्यहृदय स्तोत्र एवं भविष्य पुराण",
                        sandhiVichchhed = "एहि · सहस्र + अंशो · तेजो + राशे · जगत् + पते · अनुकम्पय · माम् · गृहाण + अर्घ्यम् · दिवाकर",
                        simpleMeaning = "हे सहस्र किरणों वाले, तेज के पुंज और जगत् के स्वामी भगवान सूर्यदेव! भक्तिपूर्वक अर्पित मेरे इस अर्घ्य को स्वीकार कर मुझ पर कृपा करें।"
                    ),
                    RitualBlock.Note("प्रोफ़ाइल के अनुसार आपका कुल-वंश: ${profile.effectiveGotra} | वर्ण/वंश: ${profile.varnaVamsa.ifBlank { profile.varnaCategory.label }} | रिश्ता मोड: ${profile.effectiveRelationshipMode.labelHindi}\nमाता-पिता: ${profile.parentsNames.ifBlank { "प्रोफ़ाइल से जोड़ें" }}\nस्मृत पूर्वज: ${ancestorNamesJoined.ifBlank { "प्रोफ़ाइल से ७-पीढ़ी वंशावली जोड़ें" }}"),
                    RitualBlock.Instruction("अपने माता-पिता, कुल के श्रेष्ठ पूर्वजों, पितरों एवं सती माताओं का श्रद्धापूर्वक स्मरण करें (स्मरण रहे: पितरों की मूर्ति या थानक स्थापित नहीं की जाती, केवल वंदना व सद्गति की प्रार्थना होती है):"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "आदित्यवसवो रुद्रा विश्वेदेवाः सनातनाः।",
                            "पितरः कुलजाः सर्वे पूजिताः सन्तु सर्वदा॥",
                            "येऽस्मत्कुले समुत्पन्ना मातापितृपितामहाः।",
                            "तेभ्यः सद्गतिसिद्ध्यर्थं प्रणमामि पुनः पुनः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: वायुपुराण एवं गरुड़ पुराण",
                        sandhiVichchhed = "आदित्य + वसवः · रुद्राः · विश्वे + देवाः · ये + अस्मत् + कुले · समुत्पन्नाः · माता + पितृ + पितामहाः · तेभ्यः · सद्गति + सिद्ध्यर्थम्",
                        simpleMeaning = "हमारे कुल में उत्पन्न हुए माता, पिता, दादा-दादी और समस्त पूर्वजों को सद्गति एवं तृप्ति प्राप्त हो—इस मंगल भावना से हम अपने पितृदेवों को बारम्बार प्रणाम करते हैं।"
                    ),
                    RitualBlock.Shloka(
                        lines = buildDynamicPitruVandanaShloka(profile),
                        label = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं कुल-पितृ वंदना परंपरा",
                        sandhiVichchhed = "पितामहम् / आर्यश्वशुरम् / प्रपितामहम् · पितरम् / श्वशुरम् / पितामहम् · धर्मपत्नीम् / सतीम् / मातरम् / भ्रातृजायाम्",
                        simpleMeaning = when (profile.effectiveRelationshipMode) {
                            com.example.model.FamilyRelationshipMode.SELF_YAJAMAN ->
                                "स्वयं / यजमान भाव से पितामह, ज्येष्ठतात, पिता एवं धर्मपत्नी सहित समस्त कुल-पूर्वजों को सादर प्रणाम।"
                            com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI ->
                                "धर्मपत्नी / गृहलक्ष्मी भाव से आर्यश्वशुर, ज्येष्ठश्वशुर, श्वशुर एवं पूज्या सती-पूर्वजों को सादर प्रणाम।"
                            com.example.model.FamilyRelationshipMode.SON ->
                                "पुत्र भाव से प्रपितामह, ज्येष्ठपितामह, पितामह एवं पूज्या माता सहित समस्त पूर्वजों को सादर प्रणाम।"
                            com.example.model.FamilyRelationshipMode.DAUGHTER ->
                                "पुत्री भाव से प्रपितामह, ज्येष्ठपितामह, पितामह एवं पूज्या माता सहित समस्त पूर्वजों को सादर प्रणाम।"
                            com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER ->
                                "छोटे भाई भाव से पितामह, ज्येष्ठतात, पिता एवं पूज्या भ्रातृजाया (भाभी) सहित समस्त पूर्वजों को सादर प्रणाम।"
                        }
                    ),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "धर्ममर्यादारक्षार्थं जौहरव्रतधारिणीः।",
                            "सतीवीराङ्गनाः सर्वाः प्रणमामि पुनः पुनः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: पद्म पुराण एवं भारतीय सती-वीरांगना परंपरा",
                        sandhiVichchhed = "धर्म + मर्यादा + रक्षार्थम् · जौहर + व्रत + धारिणीः · सती + वीराङ्गनाः · सर्वाः · प्रणमामि",
                        simpleMeaning = "धर्म और कुल की मर्यादा की रक्षा के लिए अडिग रहने वाली समस्त पूज्य सती माताओं और वीरांगनाओं को मैं बारम्बार सादर प्रणाम करता/करती हूँ।"
                    ),
                    RitualBlock.Mantra(
                        "ॐ अस्मत्कुलपितृभ्यः (${profile.parentsNames.ifBlank { "समस्त पूर्वजगण" }} तथा ${ancestorNamesJoined.ifBlank { "सप्त-पीढ़ी पितृगण" }}) सद्गत्यर्थं नमः॥"
                    )
                )
            ),
            PujaStep(
                id = "charan_7_mangalacharan",
                stepBadge = "८",
                title = "विग्रह-रूप एवं अविग्रह-रूप समस्त देवताओं व देवियों का मंगलाचरण",
                ritualTag = "मंगलाचरण",
                chapter = PujaChapter.PITRI_DEV_VANDANA,
                blocks = listOf(
                    RitualBlock.Instruction("गृहाधिष्ठातृ महादेवी पीताम्बरा, कुलदेव एकलिङ्गनाथ, कुलदेवी बाणमाता, कालभैरव एवं समस्त स्थान-ग्राम देवताओं का वंदन करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "पीताम्बरां महादेवीं गृहस्याधिष्ठितां शिवाम्।",
                            "एकलिङ्गं कुलदेवं रामेश्वरं सदाशिवम्॥",
                            "सीतारामं सपरिवारं जगदीशं रमापतिम्।",
                            "बालगोपाल-कृष्णं च वेंकटेशं नमाम्यहम्॥",
                            "स्फटिकं गणनायकं दक्षिणस्थं हनूमन्तम्।",
                            "प्रत्यक्षविग्रहानेतान् प्रणमामि मुदा सदा॥",
                            "बाणमातां कुलदेवीं खेड़स्थां महिषमर्दिनीम्।",
                            "क्षेत्रपालं खेतलाजीं च चित्तौड़गढ़संस्थितम्॥",
                            "अन्नपूर्णां महामायां चामुण्डां चोटिलास्थिताम्॥",
                            "आईनाथं महाशक्तिं गुरड़िया-धैगवासिनीम्।",
                            "सतीमातॄश्च सर्वास्ताः प्रणमामि कृपामयीः॥",
                            "विन्ध्याचले महाघाटे भैरवघाटसंस्थितम्।",
                            "यात्राविघ्नहरं देवं कालभैरवमाश्रये॥",
                            "ग्रामदेवान् स्थानदेवान् अविग्रहस्वरूपिणः।",
                            "प्रत्यक्षफलदान् नित्यं वन्देऽहं कुलरक्षकान्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: श्रीसूक्त एवं देवीभागवत पुराण"
                    )
                )
            ),
            PujaStep(
                id = "charan_8_deepdan",
                stepBadge = "९",
                title = "सर्वदेवी-समाहित माता पीताम्बरा दीपदान",
                ritualTag = "दीपदान",
                chapter = PujaChapter.PITRI_DEV_VANDANA,
                blocks = listOf(
                    RitualBlock.Instruction("अब मुख्य पूजा दीपक में पीले अक्षत व पुष्प अर्पित करते हुए समस्त शक्तियों का पूजन करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                            "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥",
                            "पीताम्बरां महादेवीं गृहाधिष्ठातृदेवताम्।",
                            "अस्यां दीपशिखायां तु सर्वा देव्यः समाहिताः॥",
                            "बाणमाता महिषमर्दिनी अन्नपूर्णा च पार्वती।",
                            "चामुण्डा आईनाथश्च सतीमातॄश्च याः सदा॥",
                            "ताः सर्वाः पीताम्बरायां प्रविश्य दीपमर्च्यताम्॥",
                            "साज्यं च वर्तिसंयुक्तं वह्निना योजितं मया।",
                            "दीपं गृहाण देवेशि त्रैलोक्यतिमिरापहम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: अग्निपुराण एवं तन्त्रसार",
                        sandhiVichchhed = "सर्व + मङ्गल + माङ्गल्ये · सर्व + अर्थ + साधिके · त्र्यम्बके · नमः + अस्तु · गृहाण · त्रैलोक्य + तिमिर + अपहम्",
                        simpleMeaning = "सबका मंगल करने वाली माता गौरी की ज्योति इस दीपशिखा में विराजमान है। हे देवेश्वरी! तीनों लोकों के अंधकार को हरने वाला यह घी का दीपक स्वीकार करें।"
                    ),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "पीताम्बरां महामायां जगत्कल्याणकारिणीम्।",
                            "सात्त्विक्या दीपशिखया प्रणमामि जगदम्बिकाम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: दुर्गा सप्तशती एवं सात्त्विक शक्ति स्तुति",
                        sandhiVichchhed = "पीताम्बराम् · महा + मायाम् · जगत् + कल्याण + कारिणीम् · सात्त्विक्या · दीप + शिखया · प्रणमामि · जगत् + अम्बिकाम्",
                        simpleMeaning = "संपूर्ण जगत् का कल्याण करने वाली सात्त्विक आदिशक्ति माता पीताम्बरा और समस्त मातृशक्तियों को इस पावन दीपशिखा के समक्ष विनम्र प्रणाम करता/करती हूँ।"
                    ),
                    RitualBlock.Mantra(
                        "ॐ श्री पीताम्बरायै नमः, समस्त-आदिशक्तिस्वरूपायै नमः, दीपं समर्पयामि॥"
                    )
                )
            ),
            PujaStep(
                id = "charan_9_teerth_jalarpan",
                stepBadge = "१०",
                title = "तीर्थ आवाहन एवं कुलदेवता श्री एकलिंगनाथ सहित सर्वदेव-जलार्पण",
                ritualTag = "जलार्पण",
                chapter = PujaChapter.ABHISHEK_SHRINGAR,
                blocks = listOf(
                    RitualBlock.Instruction("पहले जल पात्र में पवित्र नदियों का आवाहन करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "गङ्गे च यमुने चैव गोदावरि सरस्वति।",
                            "नर्मदे सिन्धु कावेरि जलेऽस्मिन् सन्निधिं कुरु॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: ऋग्वेद नदीसूक्त"
                    ),
                    RitualBlock.Instruction("अब शिवलिंग पर जल की धारा और अन्य विग्रहों पर जल के छींटे दें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "सूर्यवंशकुलदेवं तमेकलिङ्गं सदाशिवम्।",
                            "यस्मिन् सर्वे समाविष्टाः देवाः शक्तय एव च॥",
                            "मन्दाकिन्यास्तु यद्वारि सर्वपापहरं शुभम्।",
                            "तदिदं कल्पितं देव स्नानार्थं प्रतिगृह्यताम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: शिवमहापुराण"
                    ),
                    RitualBlock.Mantra(
                        "श्री एकलिङ्गनाथ-महादेवाय, साम्ब-सदाशिवाय, श्रीरामेश्वर-महादेवाय, श्रीरामदरबार-पीताम्बरा-विष्णु-लक्ष्मी-गणेश-हनुमद्-वेंकटेश-बाणमाता-खेड़स्थमहिषासुरमर्दिनी-चित्तौड़गढ-खेतलाजी-भेरूघाट-कालभैरव-ग्राम-स्थान-देवतादि-सर्वेभ्यो देवेभ्यो देवीभ्यश्च नमः, स्नानीयं जलं समर्पयामि॥"
                    )
                )
            ),
            PujaStep(
                id = "charan_10_achaman_vastra",
                stepBadge = "११",
                title = if (profile.hasYajnopavita) {
                    "आचमन, वस्त्र, उपवस्त्र एवं यज्ञोपवीत अर्पण"
                } else {
                    "आचमन, वस्त्र, उपवस्त्र (अंगवस्त्र) एवं कलावा अर्पण"
                },
                ritualTag = "वस्त्र व उपवस्त्र",
                chapter = PujaChapter.ABHISHEK_SHRINGAR,
                blocks = buildList {
                    add(RitualBlock.Instruction("पहले आचमन के लिए जल छोड़ें:"))
                    add(RitualBlock.Mantra("स्नानानन्तरं आचमनीयं जलं समर्पयामि।"))
                    add(RitualBlock.Instruction("अब भगवान को वस्त्र के रूप में अक्षत या मौली अर्पित करें:"))
                    add(
                        RitualBlock.Shloka(
                            lines = listOf(
                                "शीतवातोष्णसन्त्राणं लज्जाया रक्षणं परम्।",
                                "देहालङ्करणं वस्त्रमतः शान्तिं प्रयच्छ मे॥"
                            ),
                            label = "📖 शास्त्र प्रमाण: विष्णुधर्मोत्तर पुराण",
                            sandhiVichchhed = "शीत + वात + उष्ण + सन्त्राणम् · लज्जायाः · रक्षणम् · परम् · देह + अलङ्करणम् · वस्त्रम् + अतः · शान्तिम् · प्रयच्छ · मे",
                            simpleMeaning = "सर्दी, हवा और गर्मी से रक्षा करने वाला तथा शरीर की शोभा बढ़ाने वाला यह दिव्य वस्त्र मैं आपको अर्पित करता हूँ; हे प्रभु मुझे शांति प्रदान करें।"
                        )
                    )
                    add(RitualBlock.Mantra("वस्त्रं समर्पयामि।"))
                    if (profile.hasYajnopavita) {
                        add(RitualBlock.Instruction("अब यज्ञोपवीत धारक परंपरा के अनुसार भगवान को उपवस्त्र एवं पवित्र यज्ञोपवीत (जनेऊ) अर्पित करें:"))
                        add(
                            RitualBlock.Shloka(
                                lines = listOf(
                                    "यज्ञोपवीतं परमं पवित्रं प्रजापतेर्यत्सहजं पुरस्तात्।",
                                    "आयुष्यमग्र्यं प्रतिमुञ्च शुभ्रं यज्ञोपवीतं बलमस्तु तेजः॥"
                                ),
                                label = "📖 शास्त्र प्रमाण: पारस्कर गृह्यसूत्र एवं यजुर्वेद",
                                sandhiVichchhed = "यज्ञ + उपवीतम् · परमम् · पवित्रम् · प्रजापतेः + यत् + सहजम् · पुरस्तात् · आयुष्यम् + अग्र्यम् · प्रतिमुञ्च · शुभ्रम् · बलम् + अस्तु · तेजः",
                                simpleMeaning = "प्रजापति के साथ सृष्टि के आदि से प्रकट यह परम पवित्र और शुभ्र यज्ञोपवीत हमें दीर्घायु, बल और दिव्य तेज प्रदान करे।"
                            )
                        )
                        add(RitualBlock.Mantra("यज्ञोपवीतं उपवस्त्रं च समर्पयामि।"))
                    } else {
                        add(RitualBlock.Instruction("बिना यज्ञोपवीत / सार्वभौमिक कुल-परंपरा अनुसार जनेऊ मंत्र के स्थान पर भगवान को उपवस्त्र / उत्तरीय वस्त्र / कलावा (मौली) एवं अक्षत श्रद्धा से अर्पित करें:"))
                        add(
                            RitualBlock.Shloka(
                                lines = listOf(
                                    "उपवस्त्रं प्रयच्छामि देवाय परमात्मने।",
                                    "भक्त्या समर्पितं देव प्रसीद परमेश्वर॥"
                                ),
                                label = "📖 शास्त्र प्रमाण: विष्णुधर्मोत्तर पुराण",
                                sandhiVichchhed = "उपवस्त्रम् · प्रयच्छामि · देवाय · परम + आत्मने · भक्त्या · समर्पितम् · देव · प्रसीद · परम + ईश्वर",
                                simpleMeaning = "हे परमात्मा देव! मैं भक्तिपूर्वक यह उपवस्त्र (उत्तरीय वस्त्र / कलावा व अक्षत) अर्पित करता हूँ, कृपया प्रसन्न हों।"
                            )
                        )
                        add(RitualBlock.Mantra("उपवस्त्रं मौलिम् अक्षतांश्च समर्पयामि।"))
                    }
                }
            ),
            PujaStep(
                id = "charan_11_shringar_pujan",
                stepBadge = "१२",
                title = "श्रृंगार पूजन (चंदन, अक्षत, दूर्वा, बिल्वपत्र, तुलसी दल, देवी पुष्प व माला)",
                ritualTag = "श्रृंगार पूजन",
                chapter = PujaChapter.ABHISHEK_SHRINGAR,
                blocks = listOf(
                    RitualBlock.Instruction("सबसे पहले सभी देवताओं को चंदन अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "श्रीखण्डं चन्दनं दिव्यं गन्धाढ्यं सुमनोहरम्।",
                            "विलेपनं सुरश्रेष्ठ चन्दनं प्रतिगृह्यताम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: पद्मपुराण"
                    ),
                    RitualBlock.Mantra("ॐ सर्वेभ्यो देवेभ्यो देवीभ्यश्च नमः, चन्दनं समर्पयामि।"),
                    RitualBlock.Instruction("अब साबुत अक्षत अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "अक्षताश्च सुरश्रेष्ठ कुङ्कुमाक्ताः सुशोभिताः।",
                            "मया निवेदिता भक्त्या गृहाण परमेश्वर॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: पद्मपुराण"
                    ),
                    RitualBlock.Mantra("ॐ अक्षतान् समर्पयामि।"),
                    RitualBlock.Instruction("अब श्री गणेश जी को दूर्वा अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "काण्डात्काण्डात्प्ररोहन्ती परुषः परुषस्परि।",
                            "एवा नो दूर्वे प्रतनु सहस्रेण शतेन च॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: शुक्ल यजुर्वेद"
                    ),
                    RitualBlock.Instruction("अब श्री एकलिंगनाथ व रामेश्वर महादेव को बिल्वपत्र अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "त्रिदलं त्रिगुणाकारं त्रिनेत्रं च त्रियायुधम्।",
                            "त्रिजन्मपापसंहारं एकबिल्वं शिवार्पणम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: शिवमहापुराण"
                    ),
                    RitualBlock.Instruction("अब भगवान विष्णु, रामदरबार व वेंकटेश बालाजी को तुलसी दल अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "तुलसी श्रीसखि शुभे पापहारिणि पुण्यदे।",
                            "नमस्ते नारदनुते नमो नारायणप्रिये॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: पद्मपुराण"
                    ),
                    RitualBlock.Instruction("अब माता पीताम्बरा, बाणमाता, महिषासुरमर्दिनी सहित समस्त देवियों को पुष्प अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता।",
                            "नमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: दुर्गासप्तशती"
                    ),
                    RitualBlock.Mantra("ॐ पीताम्बरा-बाणमाता-महिषासुरमर्दिनी-अन्नपूर्णा-चामुण्डा-आईनाथ-समस्त-शक्तिस्वरूपाभ्यो देविभ्यो नमः, पुष्पाणि समर्पयामि।"),
                    RitualBlock.Instruction("अब सभी देवी-देवताओं को पुष्प एवं पुष्पमाला अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "माल्यादीनि सुगन्धीनि मालत्यादीनि वै प्रभो।",
                            "मयानीतानि पुष्पाणि पूजार्थं प्रतिगृह्यताम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: पद्मपुराण"
                    ),
                    RitualBlock.Mantra("ॐ नानाविधपरिमलपुष्पाणि समर्पयामि।")
                )
            ),
            PujaStep(
                id = "charan_12_dhoop_raksha",
                stepBadge = "१३",
                title = "धूप दर्शन, अष्टदिशा परिक्रमा एवं मुख्य द्वार रक्षा",
                ritualTag = "धूप एवं द्वार रक्षा",
                chapter = PujaChapter.DHOOP_JAPA,
                blocks = listOf(
                    RitualBlock.Instruction("अब धूप प्रज्वलित करें और भगवान को दिखाएं:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "वनस्पतिरसोद्भूतो गन्धाढ्यो गन्ध उत्तमः।",
                            "आघ्रेयः सर्वदेवानां धूपोऽयं प्रतिगृह्यताम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: बृहत्पराशरहोराशास्त्र"
                    ),
                    RitualBlock.Mantra("ॐ धूपमाघ्रापयामि।"),
                    RitualBlock.Instruction("अब धूप लेकर घर के भीतर भ्रमण करें अथवा पूजा स्थान पर ही घर की आठों दिशाओं की रक्षा हेतु मंत्र बोलें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "प्राच्यां रक्षतु गोविन्दः आग्नेय्यां गरुडध्वजः।",
                            "याम्यां रक्षतु वाराहो नैऋत्यां मधुसूदनः॥",
                            "प्रतीच्यां वारुणो रक्षेद् वायव्यां प्राणनायकः।",
                            "उदीच्यां श्रीपतिर्लक्ष्म्या ऐशान्यां परमेश्वरः॥",
                            "ऊर्ध्वं गोवर्धनो रक्षेदधस्ताद्धरणीधरः।",
                            "एवं दशदिशो रक्षेद् वासुदेवो जनार्दनः॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: रुद्रयामल तन्त्र"
                    ),
                    RitualBlock.Mantra("ॐ गृहवास्तुदेवताभ्यो नमः, सर्वदिशासु रक्षां कुरु कुरु स्वाहा॥"),
                    RitualBlock.Instruction("अब घर के मुख्य द्वार पर धूप घुमाते हुए गृह एवं वाहन-यात्रा की संपूर्ण रक्षा के लिए यह विशेष रक्षा मंत्र बोलें:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "सर्वबाधाविनिर्मुक्तो धनधान्यसुतान्वितः।",
                            "मनुष्यो मत्प्रसादेन भविष्यति न संशयः॥",
                            "रक्ष रक्ष महादेवि भक्तानामभयङ्करि।",
                            "गृहं मे सर्वदा रक्ष पीताम्बरे नमोऽस्तु ते॥",
                            "अग्रतः पृष्ठतश्चैव पार्श्वतश्च महाबलौ।",
                            "आकर्णपूर्णधन्वानौ रक्षेतां रामलक्ष्मणौ॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: वाल्मीकि रामायण एवं दुर्गासप्तशती"
                    ),
                    RitualBlock.Mantra("ॐ ह्रीं बटुकाय आपदुद्धारणाय कुरु कुरु बटुकाय ह्रीं ॐ श्री शिवाय नमः।"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "मार्गे रक्षतु मे नित्यं भैरवघाटसंस्थितः।",
                            "अकालापमृत्युहरं वन्देऽहं कालभैरवम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: कालभैरवाष्टकम्"
                    ),
                    RitualBlock.Instruction("अब घर में रखे पावन धर्मग्रंथों एवं न्याय-धर्म की रक्षा करने वाले पारिवारिक आयुधों को श्रद्धापूर्वक धूप दिखाएं:"),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "शास्त्रं ज्ञानप्रदं नित्यं धर्ममार्गप्रदर्शकम्।",
                            "धूपेन पूजयाम्यद्य सर्वकल्याणहेतवे॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: महाभारत एवं स्कन्द पुराण",
                        sandhiVichchhed = "शास्त्रम् · ज्ञान + प्रदम् · धर्म + मार्ग + प्रदर्शकम् · धूपेन · पूजयामि + अद्य · सर्व + कल्याण + हेतवे",
                        simpleMeaning = "सत्य ज्ञान देने वाले और धर्म का मार्ग दिखाने वाले पावन शास्त्रों की मैं सबके कल्याण हेतु सुगंधित धूप से पूजा करता/करती हूँ।"
                    ),
                    RitualBlock.Shloka(
                        lines = listOf(
                            "धर्मसंरक्षणार्थाय न्यायशौर्यप्रदाय च।",
                            "आयुधानि च सर्वाणि धूपेन पूजयाम्यहम्॥"
                        ),
                        label = "📖 शास्त्र प्रमाण: वाल्मीकि रामायण एवं महाभारत",
                        sandhiVichchhed = "धर्म + संरक्षण + अर्थाय · न्याय + शौर्य + प्रदाय · आयुधानि · सर्वाणि · धूपेन · पूजयामि + अहम्",
                        simpleMeaning = "धर्म, न्याय और निर्बलों की रक्षा के प्रतीक समस्त शस्त्रों व आयुधों का मैं सात्त्विक धूप द्वारा सम्मानपूर्वक पूजन करता/करती हूँ।"
                    )
                )
            ),
            PujaStep(
                id = "charan_13_naivedya",
                stepBadge = "१४",
                title = when (profile.sampradaya) {
                    Sampradaya.JAIN_SAMAJ -> "अष्टप्रकारी पूजा, सात्त्विक नैवेद्य एवं शासन देव अर्पण"
                    Sampradaya.SIKH_NANAKPANTHI -> "सात्त्विक कड़ाह प्रसाद, भोग एवं सरबत दा भला अर्पण"
                    else -> "नैवेद्य, पंचप्राण आहुति, ताम्बूल एवं भैरव जी का विशेष अर्पण"
                },
                ritualTag = "नैवेद्य अर्पण",
                chapter = PujaChapter.DHOOP_JAPA,
                blocks = buildList {
                    if (profile.sampradaya == Sampradaya.SATNAMI || profile.sampradaya == Sampradaya.KABIR_PANTH) {
                        add(RitualBlock.Note("सात्त्विक अहिंसक प्रसाद नियम (${profile.sampradaya.label}): बिना किसी बलि या तामसिक वस्तुओं के, केवल शुद्ध फल, मिश्री, नारियल व सात्त्विक शाकाहारी प्रसाद अर्पित करें।"))
                    } else if (profile.sampradaya == Sampradaya.JAIN_SAMAJ) {
                        add(RitualBlock.Note("जैन अष्टप्रकारी पूजा नियम: जल, चंदन, पुष्प, धूप, दीप, अक्षत, नैवेद्य एवं फल—इन आठ अहिंसक द्रव्यों से २४ तीर्थंकर भगवान की पूजा व सात्त्विक नैवेद्य अर्पण करें।"))
                    } else if (profile.sampradaya == Sampradaya.SIKH_NANAKPANTHI) {
                        add(RitualBlock.Note("सिख एवं नानकनाम लेवा प्रसाद नियम: शुद्ध आटा-घी-शक्कर का कड़ाह प्रसाद, फल व मिश्री द्वारा 'तेरा भाणा मीठा लागे' भाव से सात्त्विक भोग एवं सरबत दा भला प्रार्थना करें।"))
                    }
                    add(RitualBlock.Instruction("अब मिश्री, फल या सात्विक भोजन पर जल छिड़क कर भगवान को भोग लगाएं:"))
                    add(
                        RitualBlock.Shloka(
                            lines = listOf(
                                "शर्कराखण्डखाद्यानि दधिक्षीरघृतानि च।",
                                "आहारं भक्ष्यभोज्यं च नैवेद्यं प्रतिगृह्यताम्॥"
                            ),
                            label = "📖 शास्त्र प्रमाण: शतपथ ब्राह्मण"
                        )
                    )
                    add(
                        RitualBlock.Mantra(
                            "ॐ प्राणाय स्वाहा, ॐ अपानाय स्वाहा, ॐ व्यानाय स्वाहा,\nॐ उदानाय स्वाहा, ॐ समानाय स्वाहा, ॐ ब्रह्मणे स्वाहा।\nमध्ये पानीयं समर्पयामि। उत्तरापोशनं समर्पयामि। हस्तप्रक्षालनं मुखप्रक्षालनं समर्पयामि."
                        )
                    )
                    add(RitualBlock.Instruction("अब मुखशुद्धि के लिए ताम्बूल अर्थात पान, लौंग-इलायची या सुपारी अर्पित करें:"))
                    add(
                        RitualBlock.Shloka(
                            lines = listOf(
                                "पूगीफलं महद्दिव्यं नागवल्लीदलैर्युतम्।",
                                "कर्पूरैलासमायुक्तं ताम्बूलं प्रतिगृह्यताम्॥"
                            ),
                            label = "📖 शास्त्र प्रमाण: महानिर्वाण तन्त्र"
                        )
                    )
                    add(RitualBlock.Mantra("ॐ ताम्बूलं समर्पयामि।"))
                    add(
                        RitualBlock.Instruction(
                            when (profile.sampradaya) {
                                Sampradaya.SATNAMI, Sampradaya.KABIR_PANTH ->
                                    "अब श्री क्षेत्रपाल व ग्राम रक्षक (${profile.gramDevata}) के निमित्त पूर्णतः सात्त्विक नारियल-मिश्री का अर्पण करें:"
                                Sampradaya.JAIN_SAMAJ ->
                                    "अब अष्टप्रकारी अहिंसक विधि से शासन देवी-देवता (${profile.kuladevi}, श्री नाकोड़ा भैरव जी व श्री घण्टाकर्ण महावीर जी) के निमित्त शुद्ध सात्त्विक फल-नैवेद्य अर्पित करें:"
                                Sampradaya.SIKH_NANAKPANTHI ->
                                    "अब लंगर सेवा व सरबत दा भला भाव से सात्त्विक प्रसाद (कड़ाह प्रसाद / मिश्री-फल) पांच प्यारों व संगत-परिवार हेतु समर्पित करें:"
                                else ->
                                    "अब भैरव घाट के श्री कालभैरव जी एवं क्षेत्रपाल खेतलाजी के निमित्त गुड़-लौंग या नारियल का भोग अर्पित करें:"
                            }
                        )
                    )
                    val weekdayFruit = PanchangCalculator.getWeekdayFruitOfferingDeity()
                    add(
                        RitualBlock.Note(
                            "आज (${weekdayFruit.varaHindi}) के अधिष्ठाता देव: ${weekdayFruit.deityHindi} · उपयुक्त मौसमी फल भोग: ${weekdayFruit.suggestedFruitHindi}।"
                        )
                    )
                    add(
                        RitualBlock.Mantra(
                            "श्री रामचन्द्राय नमः, समस्त-देवताभ्यो नमः, नैवेद्यं समर्पयामि॥\nॐ श्री पीताम्बरायै नमः, समस्त-आदिशक्तिस्वरूपायै नमः, नैवेद्यं समर्पयामि॥"
                        )
                    )
                    add(
                        RitualBlock.Shloka(
                            lines = listOf(
                                "इदं फलं मया देव स्थापितं पुरतस्तव।",
                                "तेन मे सफलावाप्तिर्भवेज्जन्मनि जन्मनि॥"
                            ),
                            label = "📖 शास्त्र प्रमाण: पद्म पुराण एवं नित्यकर्म पूजाप्रकाश",
                            sandhiVichchhed = "इदम् · फलम् · मया · देव · स्थापितम् · पुरतः + तव · तेन · मे · सफल + अवाप्तिः + भवेत् · जन्मनि जन्मनि",
                            simpleMeaning = "हे देव! मैंने यह शुद्ध मौसमी फल आपके समक्ष रखा है; इसकी कृपा से मुझे प्रत्येक जन्म में शुभ कर्मों का सफल फल प्राप्त हो।"
                        )
                    )
                    add(
                        RitualBlock.Mantra(
                            "${weekdayFruit.deitySanskritDative}, मौसमी फलं नैवेद्यं समर्पयामि॥"
                        )
                    )
                    add(
                        RitualBlock.Mantra(
                            when (profile.sampradaya) {
                                Sampradaya.JAIN_SAMAJ -> "जय जिनेन्द्र। ॐ ह्रीं श्रीं अष्टप्रकारी पूजायां सात्त्विक नैवेद्यं फलं च समर्पयामि। माता पद्मावती-चक्रेश्वरी-अम्बिका-सच्चियाय माता एवं श्री नाकोड़ा भैरव-घण्टाकर्ण महावीर जी नमः।"
                                Sampradaya.SIKH_NANAKPANTHI -> "सतनाम श्री वाहेगुरु। कड़ाह प्रसाद व सात्त्विक भोग परवान होवे, सरबत दा भला होवे जी।"
                                else -> "ॐ भ्रां भ्रीं भ्रौं सः भैरवाय नमः। क्षेत्रपालाय नमः। विशेषनैवेद्यं समर्पयामि।"
                            }
                        )
                    )
                }
            ),
            PujaStep(
                id = "charan_14_kshatriya_japa",
                stepBadge = "१५",
                title = "कुल रक्षा, क्षत्रिय धर्म पालन, दिव्य आयुध स्मरण, माला शुद्धिकरण एवं इष्ट मंत्र जप",
                ritualTag = "क्षत्रिय धर्म व जप",
                chapter = PujaChapter.DHOOP_JAPA,
                blocks = listOf(
                    RitualBlock.Instruction("अब हाथों में अक्षत लेकर कुल रक्षा, महाभारत एवं श्रीमद्भगवद्गीता उपदिष्ट क्षत्रिय धर्म पालन तथा सूर्यवंशी दिव्य आयुधों का स्मरण करें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: पद्मपुराण",
                        lines = listOf(
                            "गुरुर्मे रक्षतु नित्यं कुलदेवः सदाशिवः।",
                            "पीताम्बरा महादेवी बाणमाता कुलस्य नः॥",
                            "रामचन्द्रः सदा पातु सपरिवारमेव च।",
                            "कुलं मे वर्धतां नित्यं धर्मो रक्षतु रक्षितः॥"
                        )
                    ),
                    RitualBlock.Instruction("अब महाभारत, श्रीमद्भगवद्गीता एवं रघुवंश में वर्णित क्षत्रिय धर्म के पालन तथा शौर्य-तेज के लिए यह पावन श्लोक बोलें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: श्रीमद्भगवद्गीता एवं रघुवंश महाकाव्यम्",
                        lines = listOf(
                            "प्रजानां रक्षणं दानमिज्याध्ययनमेव च।",
                            "विषयेष्वप्रसक्तिश्च क्षत्रियस्य समासतः॥",
                            "स्वधर्ममपि चावेक्ष्य न विकम्पितुमर्हसि।",
                            "धर्म्याद्धि युद्धाच्छ्रेयोऽन्यत् क्षत्रियस्य न विद्यते॥",
                            "क्षतात् किल त्रायत इत्युदग्रः क्षत्रस्य शब्दो भुवनेषु रूढः।",
                            "सूर्यवंशकुले जातः स्वधर्मं पालयाम्यहम्॥"
                        )
                    ),
                    RitualBlock.Instruction("अब दिव्य आयुधों को प्रणाम करते हुए अक्षत अर्पित करें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: वाल्मीकि रामायण एवं महाभारत",
                        lines = listOf(
                            "कोदण्डं रामचन्द्रस्य पिनाकं च पिनाकिनः।",
                            "पीताम्बरायाः पाशं च गदां वज्रं हनूमतः॥",
                            "दण्डं च कालभैरवस्य मार्गरक्षां प्रकुर्वतः।",
                            "क्षत्रतेजः समुद्भूतं धर्मरक्षार्थमेव च।",
                            "आयुधानि च सर्वाणि प्रणमामि पुनः पुनः॥"
                        )
                    ),
                    RitualBlock.Mantra("सर्वदिव्यायुधेभ्यः क्षत्रधर्मतेजसे च नमः, अक्षतान् समर्पयामि।"),
                    RitualBlock.Instruction("अब जप आरंभ करने से पहले अपनी जप माला को दाहिने हाथ में लेकर, मस्तक से स्पर्श करते हुए माला शुद्धिकरण एवं प्रार्थना का यह मंत्र बोलें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: तन्त्रसार एवं नित्यकर्म पूजाप्रकाश",
                        lines = listOf(
                            "ॐ मां माले महामाये सर्वशक्तिस्वरूपिणि।",
                            "चतुर्वर्गस्त्वयि न्यस्तस्तस्मान्मे सिद्धिदा भव॥",
                            "ॐ अविघ्नं कुरु माले त्वं गृह्णामि दक्षिणे करे।",
                            "जपकाले च सिद्ध्यर्थं प्रसीद मम सिद्धये॥"
                        ),
                        sandhiVichchhed = "चतुः + वर्गः + त्वयि · न्यस्तः + तस्मात् + मे · सिद्धि + दा · भव · अ + विघ्नम् · गृह्णामि · दक्षिणे · करे",
                        simpleMeaning = "हे महामाया और सर्वशक्तिस्वरूपिणी जप माला! धर्म, अर्थ, काम और मोक्ष—ये चारों पुरुषार्थ आप में निहित हैं। मैं दाहिने हाथ में आपको धारण करता हूँ, मेरे जप को निर्विघ्न और सिद्ध करें।"
                    ),
                    RitualBlock.Instruction("अब 'श्री शिवाय नमस्तुभ्यम्' अथवा अपने इष्ट मंत्र (${profile.sampradaya.primaryMantra}) या गुरुदेव प्रदत्त मंत्र का कम से कम एक माला (१०८ मनके) मानस अथवा उपांशु जप करें:"),
                    RitualBlock.Mantra("श्री शिवाय नमस्तुभ्यम्॥"),
                    RitualBlock.JapaCounterEmbed,
                    RitualBlock.Instruction("१०८ जप पूर्ण होने पर माला को पुनः मस्तक से लगाकर यह जप समर्पण श्लोक बोलें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: दुर्गा सप्तशती एवं तन्त्रसार",
                        lines = listOf(
                            "गुह्यातिगुह्यगोप्ता त्वं गृहाणास्मत्कृतं जपम्।",
                            "सिद्धिर्भवतु मे देव त्वत्प्रसादात् रघूत्तम॥"
                        ),
                        sandhiVichchhed = "गुह्य + अति + गुह्य + गोप्ता · त्वम् · गृहाण + अस्मत् + कृतम् · जपम् · सिद्धिः + भवतु · मे · देव · त्वत् + प्रसादात्",
                        simpleMeaning = "हे गुह्य से भी अति गुह्य रहस्यों की रक्षा करने वाले परमेश्वर! मेरे द्वारा किए गए इस १०८ जप को स्वीकार करें और आपकी कृपा से मुझे सिद्धि व शांति प्राप्त हो।"
                    )
                )
            ),
            PujaStep(
                id = "charan_15_aarti",
                stepBadge = "१६",
                title = when (profile.sampradaya) {
                    Sampradaya.KABIR_PANTH -> "संपूर्ण सप्त-चरणीय व सात्त्विक चौंका आरती विधि"
                    Sampradaya.SATNAMI -> "संपूर्ण सप्त-चरणीय व सतनाम-पंथी आरती विधि"
                    Sampradaya.JAIN_SAMAJ -> "संपूर्ण अष्टप्रकारी पूजा एवं श्री महावीर-जिन आरती विधि"
                    Sampradaya.SIKH_NANAKPANTHI -> "गगन मै थाल आरती एवं शब्द-गुरु अरदास विधि"
                    else -> "संपूर्ण सप्त-चरणीय कर्पूर आरती विधि"
                },
                ritualTag = "सप्त-चरणीय आरती",
                chapter = PujaChapter.AARTI_SAMARPAN,
                hasAartiFlame = true,
                blocks = buildList {
                    when (profile.sampradaya) {
                        Sampradaya.KABIR_PANTH -> add(RitualBlock.Note("साहेब बंदगी! कबीर पंथ परंपरा में शुद्ध घी व कर्पूर की सात्त्विक चौंका आरती तथा बीजक साखी स्मरण किया जाता है।"))
                        Sampradaya.SATNAMI -> add(RitualBlock.Note("सतनाम! सतनामी समाज परंपरा में श्वेत ध्वज जैतखाम का स्मरण कर पंथी व सतनाम भजन के साथ शुद्ध अहिंसक आरती की जाती है।"))
                        Sampradaya.JAIN_SAMAJ -> add(RitualBlock.Note("जय जिनेन्द्र! जैन परंपरा में पूर्ण अहिंसक भाव से अष्टप्रकारी पूजा (जल, चंदन, पुष्प, धूप, दीप, अक्षत, नैवेद्य, फल) व २४ तीर्थंकर भगवान की मंगल आरती की जाती है।"))
                        Sampradaya.SIKH_NANAKPANTHI -> add(RitualBlock.Note("वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह! श्री गुरु नानक देव जी रचित 'गगन मै थालु' आरती द्वारा संपूर्ण ब्रह्माण्ड में विद्यमान अकाल पुरख की स्तुति व अरदास की जाती है।"))
                        else -> Unit
                    }
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "१",
                            title = "आरती प्रज्वलन",
                            blocks = listOf(
                                RitualBlock.Instruction("सबसे पहले कर्पूर या घी का दीपक प्रज्वलित करें:"),
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "साज्यं च वर्तिसंयुक्तं वह्निना योजितं मया।",
                                        "दीपं गृहाण देवेश त्रैलोक्यतिमिरापहम्॥",
                                        "भक्त्या दीपं प्रयच्छामि देवाय परमात्मने।",
                                        "त्राहि मां निरयाद् घोराद् दीपज्योतिर्नमोऽस्तु ते॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: स्कन्दपुराण ईश्वरसंहिता"
                                )
                            )
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "२",
                            title = "अभिसिंचन (आरती थाल व दीपक पवित्रीकरण)",
                            blocks = listOf(
                                RitualBlock.Instruction("आरती प्रज्वलित करने के पश्चात् थोड़ा शुद्ध जल लेकर थाली एवं दीपक के चारों ओर छिड़कते हुए पवित्रीकरण करें:"),
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा।",
                                        "आपो हि ष्ठा मयोभुवस्ता न ऊर्जे दधातन॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं पद्म पुराण (अभिसिंचन विधि)",
                                    sandhiVichchhed = "अ + पवित्रः · सर्व + अवस्थाम् · गतः + अपि · आपः · हि · स्था · मयोभुवः · ऊर्जे · दधातन",
                                    simpleMeaning = "पवित्र जल के अभिसिंचन द्वारा आरती की थाल और दीपक को शुद्ध कर भगवान के नीराजन हेतु समर्पित किया जाता है।"
                                ),
                                RitualBlock.Mantra("ॐ आर्तिक्यपात्राय नमः, अभिसिञ्चनं करोमि।")
                            )
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "३",
                            title = "सामूहिक आरती स्तुति",
                            blocks = buildList {
                                add(RitualBlock.Instruction("अब समस्त देवी-देवताओं व सद्गुरु परंपरा की आरती उतारें:"))
                                when (profile.sampradaya) {
                                    Sampradaya.KABIR_PANTH -> {
                                        add(
                                            RitualBlock.Shloka(
                                                lines = listOf(
                                                    "आरती कीजै सतगुरु केरी, साहेब बंदगी बारम्बार।",
                                                    "सत्यनाम का दीप जलावें, उतरे भवसागर से पार॥"
                                                ),
                                                label = "📖 शास्त्र प्रमाण: कबीर साहेब चौंका आरती व बीजक परंपरा",
                                                sandhiVichchhed = "सत + गुरु · साहेब बंदगी · सत्य + नाम · भव + सागर",
                                                simpleMeaning = "सद्गुरु कबीर साहेब एवं धर्मदास साहेब की सात्त्विक आरती उतारकर सत्यनाम के प्रकाश से संसार सागर पार होने की प्रार्थना करते हैं।"
                                            )
                                        )
                                    }
                                    Sampradaya.SATNAMI -> {
                                        add(
                                            RitualBlock.Shloka(
                                                lines = listOf(
                                                    "जय सतनाम आरती गावें, गुरु घासीदास चरण शीश नवावें।",
                                                    "श्वेत ध्वज जैतखाम पखारे, सत्य-अहिंसा पथ उजियारे॥"
                                                ),
                                                label = "📖 शास्त्र प्रमाण: सतनाम-पंथी भजन एवं गुरु घासीदास परंपरा",
                                                sandhiVichchhed = "सत् + नाम · घासीदास चरण · श्वेत + ध्वज · सत्य + अहिंसा",
                                                simpleMeaning = "सतनाम आरती और पंथी भजन द्वारा परम पूज्य गुरु घासीदास बाबा जी तथा श्वेत जैतखाम का वंदन कर सत्य व अहिंसा का प्रकाश जीवन में धारण करते हैं।"
                                            )
                                        )
                                    }
                                    Sampradaya.JAIN_SAMAJ -> {
                                        add(
                                            RitualBlock.Shloka(
                                                lines = listOf(
                                                    "ॐ जय महावीर प्रभो, स्वामी जय महावीर प्रभो।",
                                                    "कुण्डलपुर अवतारी, त्रिशला नंद विभो॥",
                                                    "जय आदिनाथ-पार्श्व-जिनवर, मंगल दीप जले।",
                                                    "णमो अरिहंताणं जप से, हर जन पाप टले॥"
                                                ),
                                                label = "📖 शास्त्र प्रमाण: श्री जैन स्तवन एवं अष्टप्रकारी मंगल आरती",
                                                sandhiVichchhed = "जय + आदिनाथ · कुण्डल + पुर · अवतारी · मंगल दीप",
                                                simpleMeaning = "जय जिनेन्द्र! भगवान श्री महावीर स्वामी, श्री आदिनाथ ऋषभदेव व श्री पार्श्वनाथ सहित २४ तीर्थंकरों की मंगल आरती कर अहिंसा, सत्य और शांति की प्रार्थना करते हैं।"
                                            )
                                        )
                                    }
                                    Sampradaya.SIKH_NANAKPANTHI -> {
                                        add(
                                            RitualBlock.Shloka(
                                                lines = listOf(
                                                    "गगन मै थालु रवि चंदु दीपक बने,",
                                                    "तारिका मंडल जनक मोती॥",
                                                    "धूपु मलआनलो पवणु चवरो करे,",
                                                    "सगल बनराइ फूलंत जोती॥",
                                                    "कैसी आरती होइ भव खंडना तेरी आरती।",
                                                    "अनहता सबद वाजंत भेरी॥"
                                                ),
                                                label = "📖 शास्त्र प्रमाण: श्री गुरु ग्रंथ साहिब जी (राग धनासरी, श्री गुरु नानक देव जी)",
                                                sandhiVichchhed = "गगन मै थालु · रवि + चंदु · मलय + अनलो · सगल बनराइ · भव + खंडना",
                                                simpleMeaning = "सारा आकाश थाल है जिसमें सूर्य और चंद्रमा दीपक हैं, तारे मोती हैं, मलय पर्वत की सुगंधित वायु धूप व चंवर कर रही है—हे भवभयभंजन अकाल पुरख! समूची प्रकृति आपकी अखंड आरती कर रही है।"
                                            )
                                        )
                                    }
                                    else -> Unit
                                }
                                add(
                                    RitualBlock.Shloka(
                                        lines = listOf(
                                            "कर्पूरगौरं करुणावतारं संसारसारं भुजगेन्द्रहारम्।",
                                            "सदा वसन्तं हृदयारविन्दे भवं भवानीसहितं नमामि॥",
                                            "मङ्गलं भगवान् विष्णुः मङ्गलं गरुडध्वजः।",
                                            "मङ्गलं पुण्डरीकाक्षो मङ्गलायतनो हरिः॥",
                                            "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                                            "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
                                        ),
                                        label = "📖 शास्त्र प्रमाण: शिव पुराण एवं पद्म पुराण",
                                        sandhiVichchhed = "कर्पूर + गौरम् · करुणा + अवतारम् · संसार + सारम् · भुजग + इन्द्र + हारम् · हृदय + अरविन्दे · भवानि + सहितम्",
                                        simpleMeaning = "कर्पूर के समान श्वेत वर्ण वाले, करुणा के अवतार, संसार के सार और सर्पराज का हार धारण करने वाले भगवान शिव माता पार्वती सहित हमारे हृदय-कमल में सदा निवास करें।"
                                    )
                                )
                            }
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "४",
                            title = "देवताओं को आरती समर्पण (नीराजन)",
                            blocks = listOf(
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "कदलीगर्भसम्भूतं कर्पूरं च प्रदीपितम्।",
                                        "आरार्तिकमहं कुर्वे पश्य मे वरदो भव॥",
                                        "चन्द्रादित्यौ च धरणिर्विद्युदग्निस्तथैव च।",
                                        "त्वमेव सर्वज्योतींषि आर्तिक्यं प्रतिगृह्यताम्॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: शिव पुराण एवं पद्म पुराण"
                                ),
                                RitualBlock.Mantra("ॐ कर्पूरनीराजनं समर्पयामि।")
                            )
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "५",
                            title = "आरती को शांत करना (आचमनी जल भ्रमण एवं शीतलीकरण)",
                            blocks = listOf(
                                RitualBlock.Instruction("अब आचमनी (चम्मच) या दाहिने हाथ में शुद्ध जल लेकर आरती के दीपक व देवताओं के चारों ओर ३ बार घड़ी की सुई की दिशा में घुमाएं और नीचे थाली/धरती पर छोड़ें:"),
                                RitualBlock.Shloka(
                                    lines = if (profile.hasYajnopavita) {
                                        listOf(
                                            "ॐ आपो हि ष्ठा मयोभुवस्ता न ऊर्जे दधातन।",
                                            "महे रणाय चक्षसे॥",
                                            "यो वः शिवतमो रसस्तस्य भाजयतेह नः।",
                                            "उशतीरिव मातरः॥",
                                            "इदं नीराजनं शीतलीकरणार्थं जलम् समर्पयामि।",
                                            "रक्ष रक्ष जगन्नाथ मम पूजाफलं सदा॥"
                                        )
                                    } else {
                                        listOf(
                                            "गङ्गे च यमुने चैव गोदावरि सरस्वति।",
                                            "नर्मदे सिन्धु कावेरि जलेऽस्मिन् सन्निधिं कुरु॥",
                                            "इदं नीराजनं शीतलीकरणार्थं जलम् समर्पयामि।",
                                            "रक्ष रक्ष जगन्नाथ मम पूजाफलं सदा॥"
                                        )
                                    },
                                    label = "📖 शास्त्र प्रमाण: ${AartiAndJalBhramanDatabase.SCRIPTURAL_REFERENCE}",
                                    simpleMeaning = "हे जीवनदायिनी और कल्याणकारी दिव्य जल! इस आरती की अग्नि को शांत करने (शीतलीकरण) और पूजा फल की रक्षा हेतु मैं यह जल समर्पित करता/करती हूं।"
                                ),
                                RitualBlock.Mantra("ॐ शान्तिः शान्तिः शान्तिः। नीराजनानन्तरं आचमनीयं जलं समर्पयामि।")
                            )
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "६",
                            title = "जल पात्र ३ बार घुमाकर घर में मार्जन",
                            blocks = listOf(
                                RitualBlock.Instruction("अब जल के पात्र में जल लेकर भगवान के समक्ष आरती की तरह तीन बार घुमाएं और पुष्प से स्वयं पर तथा पूरे घर में छिड़कें:"),
                                RitualBlock.Mantra(
                                    "ॐ अस्मिन् जले तीर्थावाहनात् सर्वदेवतेजोमयम् अमृतं भवतु।\nॐ पुनातु पुण्डरीकाक्षः पुनातु पुण्डरीकाक्षः पुनातु।\nॐ सर्वबाधाप्रशमनं त्रैलोक्यस्याखिलेश्वरि।\nएवमेव त्वया कार्यमस्मद्वैरिविनाशनम्॥ ॐ शान्तिः शान्तिः शान्तिः॥"
                                )
                            )
                        )
                    )
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = "७",
                            title = "स्वयं आरती ग्रहण करना",
                            blocks = listOf(
                                RitualBlock.Instruction("अब आरती के ऊपर दोनों हाथ घुमाकर अपने नेत्रों व मस्तक से लगाएं:"),
                                RitualBlock.Shloka(
                                    lines = listOf(
                                        "दीपो ज्योतिः परं ब्रह्म दीपज्योतिर्जनार्दनः।",
                                        "दीपो हरतु मे पापं आरतीं प्रतिगृह्णामि॥"
                                    ),
                                    label = "📖 शास्त्र प्रमाण: भविष्योत्तर पुराण"
                                )
                            )
                        )
                    )
                }
            ),
            PujaStep(
                id = "charan_16_pushpanjali",
                stepBadge = "१७",
                title = "पौराणिक मंत्र पुष्पांजलि एवं प्रदक्षिणा",
                ritualTag = "पुष्पांजलि व प्रदक्षिणा",
                chapter = PujaChapter.AARTI_SAMARPAN,
                blocks = listOf(
                    RitualBlock.Instruction("हाथों में पुष्प लेकर समस्त देवताओं को पुष्पांजलि अर्पित करें:"),
                    RitualBlock.Shloka(
                        lines = if (profile.hasYajnopavita) {
                            listOf(
                                "ॐ गणानां त्वा गणपतिं हवामहे प्रियाणां त्वा प्रियपतिं हवामहे निधीनां त्वा निधिपतिं हवामहे वसो मम।",
                                "ॐ नमः शम्भवाय च मयोभवाय च नमः शङ्कराय च मयस्कराय च नमः शिवाय च शिवतराय च।",
                                "ॐ नमो ब्रह्मण्यदेवाय गोब्राह्मणहिताय च। जगद्धिताय कृष्णाय गोविन्दाय नमो नमः॥",
                                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके। शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥",
                                "नानासुगन्धिपुष्पाणि यथाकालोद्भवानि च।",
                                "पुष्पाञ्जलिर्मया दत्तो गृहाण परमेश्वर॥"
                            )
                        } else {
                            listOf(
                                "वक्रतुण्ड महाकाय सूर्यकोटिसमप्रभ। निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
                                "ॐ नमो ब्रह्मण्यदेवाय गोब्राह्मणहिताय च। जगद्धिताय कृष्णाय गोविन्दाय नमो नमः॥",
                                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके। शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥",
                                "नानासुगन्धिपुष्पाणि यथाकालोद्भवानि च।",
                                "पुष्पाञ्जलिर्मया दत्तो गृहाण परमेश्वर॥"
                            )
                        },
                        label = if (profile.hasYajnopavita) {
                            "📖 शास्त्र प्रमाण: तैत्तिरीय आरण्यक एवं मत्स्य पुराण"
                        } else {
                            "📖 शास्त्र प्रमाण: मत्स्य पुराण एवं नारद पुराण (शुद्ध पौराणिक पुष्पांजलि)"
                        },
                        sandhiVichchhed = "नाना + सुगन्धि + पुष्पाणि · यथा + काल + उद्भवानि · पुष्पाञ्जलिः + मया · दत्तः · गृहाण · परम + ईश्वर",
                        simpleMeaning = "विविध सुगंधित एवं ऋतु-अनुकूल दिव्य पुष्पों की यह शुद्ध पुष्पांजलि मैं समस्त देवताओं व आदिशक्तियों को अर्पित करता/करती हूँ; कृपया इसे स्वीकार करें।"
                    ),
                    RitualBlock.Mantra("ॐ सर्वेभ्यो देवेभ्यो देवीभ्यश्च नमः, नानाविधपरिमल-मन्त्रपुष्पाञ्जलिं समर्पयामि।"),
                    RitualBlock.Instruction("अब अपने स्थान पर खड़े होकर घड़ी की सुई की दिशा में क्रमशः ३ आत्म-परिक्रमा श्लोक बोलते हुए तीन परिक्रमाएँ करें:"),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: पद्म पुराण एवं स्कन्द पुराण (प्रथम परिक्रमा)",
                        lines = listOf(
                            "यानि कानि च पापानि जन्मान्तरकृतानि च।",
                            "तानि सर्वाणि नश्यन्ति प्रदक्षिणे पदे पदे॥"
                        ),
                        sandhiVichchhed = "जन्म + अन्तर + कृतानि · तानि · सर्वाणि · नश्यन्ति · प्रदक्षिणे · पदे पदे",
                        simpleMeaning = "इस जन्म और पूर्व जन्मों में किए गए सभी पाप प्रदक्षिणा के प्रत्येक कदम पर नष्ट हो जाएं।"
                    ),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: स्कन्द पुराण एवं नित्यकर्म पूजाप्रकाश (द्वितीय परिक्रमा)",
                        lines = listOf(
                            "पापोऽहं पापकर्माहं पापात्मा पापसम्भवः।",
                            "त्राहि मां पुण्डरीकाक्ष सर्वपापहरे हरे॥"
                        ),
                        sandhiVichchhed = "पापः + अहम् · पाप + कर्मा + अहम् · पाप + आत्मा · त्राहि · माम् · पुण्डरीक + अक्ष",
                        simpleMeaning = "हे कमलनयन पापनाशक श्री हरि! मुझसे जाने-अनजाने जो भी दोष हुए हों, उनसे मेरी रक्षा कर मुझे शुद्ध बनाएं।"
                    ),
                    RitualBlock.Shloka(
                        label = "📖 शास्त्र प्रमाण: पद्म पुराण एवं श्रीमद्भागवत महापुराण (तृतीय परिक्रमा)",
                        lines = listOf(
                            "नमः सर्वहितार्थाय जगदाधारहेतवे।",
                            "साष्टाङ्गोऽयं प्रणामस्ते प्रयत्नेन मया कृतः॥"
                        ),
                        sandhiVichchhed = "सर्व + हित + अर्थाय · जगत् + आधार + हेतवे · साष्टाङ्गः + अयम् · प्रणामः + ते",
                        simpleMeaning = "संपूर्ण जगत् का हित करने वाले और सृष्टि के आधारस्वरूप परमेश्वर को यह प्रदक्षिणा सहित साष्टांग प्रणाम समर्पित है।"
                    )
                )
            ),
            PujaStep(
                id = "charan_17_kshama",
                stepBadge = "१८",
                title = "अनिवार्य पूजा समापन क्रम (६ चरण : परिक्रमा, क्षमा, परिवार रक्षा, इंद्र प्रार्थना एवं फल समर्पण)",
                ritualTag = "अनिवार्य पूजा समापन",
                chapter = PujaChapter.AARTI_SAMARPAN,
                blocks = buildList {
                    add(
                        RitualBlock.Note(
                            "हर छोटी (संध्या) व बड़ी (नित्य) पूजा के अंत में यह ६-चरणीय समापन क्रम अनिवार्य रूप से इसी क्रम (१→६) में पूर्ण करें।"
                        )
                    )
                    SandhyaAndSamapanDatabase.pujaSamapanSteps.forEach { samapan ->
                        val devIdx = samapan.number.toDevanagariDigits()
                        val deityBadge = samapan.dynamicDeityBadge(profile)
                        add(
                            RitualBlock.SubSection(
                                numberDevanagari = devIdx,
                                title = samapan.titleHindi,
                                blocks = buildList {
                                    add(RitualBlock.Instruction(samapan.resolveInstruction(profile)))
                                    if (deityBadge != null) {
                                        add(RitualBlock.Note(deityBadge))
                                    }
                                    add(
                                        RitualBlock.Shloka(
                                            lines = samapan.sanskritLines,
                                            label = "📖 शास्त्र प्रमाण: ${samapan.scripturalReference}",
                                            simpleMeaning = samapan.hindiMeaning
                                        )
                                    )
                                }
                            )
                        )
                    }
                    add(
                        RitualBlock.Note(
                            "${SandhyaAndSamapanDatabase.CHARAN_17_EXTENSION_TITLE}\n(संदर्भ: ${SandhyaAndSamapanDatabase.CHARAN_17_EXTENSION_REFERENCE})"
                        )
                    )
                    SandhyaAndSamapanDatabase.charan17ExtensionSteps.forEach { ext ->
                        val devIdx = "वि.${ext.number.toDevanagariDigits()}"
                        add(
                            RitualBlock.SubSection(
                                numberDevanagari = devIdx,
                                title = ext.titleHindi,
                                blocks = listOf(
                                    RitualBlock.Instruction(ext.resolveInstruction(profile)),
                                    RitualBlock.Shloka(
                                        lines = ext.sanskritLines,
                                        label = "📖 शास्त्र प्रमाण: ${ext.scripturalReference}",
                                        simpleMeaning = ext.hindiMeaning
                                    )
                                )
                            )
                        )
                    }
                },
                customSpeechText = SandhyaAndSamapanDatabase.buildCharan17FullSpeechText(profile)
            )
        )
    }

    val parishishtaSteps: List<PujaStep> = listOf(
        PujaStep(
            id = "parishishta_1_vahan",
            stepBadge = "प. १",
            title = "परिशिष्ट १ : श्री वाहन एवं व्यवसाय निर्विघ्न रक्षा विधि",
            ritualTag = "वाहन एवं व्यवसाय रक्षा",
            chapter = PujaChapter.PARISHISHTA,
            isParishishta = true,
            blocks = listOf(
                RitualBlock.Instruction("प्रतिदिन वाहन प्रारंभ करने से पूर्व अपने दाहिने हाथ से स्टीयरिंग या डैशबोर्ड को स्पर्श करें और शांत मन से यह रक्षा मंत्र सुनें तथा दोहराएं:"),
                RitualBlock.Shloka(
                    lines = listOf(
                        "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                        "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: नारद पुराण एवं मुद्गल पुराण"
                ),
                RitualBlock.Mantra("ॐ ह्रीं बटुकाय आपदुद्धारणाय कुरु कुरु बटुकाय ह्रीं ॐ नमः शिवाय।"),
                RitualBlock.Shloka(
                    lines = listOf(
                        "मार्गे रक्षतु मे नित्यं भैरवघाटसंस्थितः।",
                        "अकालापमृत्युहरं वन्देऽहं कालभैरवम्॥",
                        "ॐ ऐं ह्रीं श्रीं वास्तु-वाहन-रक्षा-कवचाय हुम् फट् स्वाहा।",
                        "अग्रतः पृष्ठतश्चैव पार्श्वतश्च महाबलौ।",
                        "आकर्णपूर्णधन्वानौ रक्षेतां रामलक्ष्मणौ॥",
                        "अग्रतो नारसिंहश्च पृष्ठतो गरुडध्वजः।",
                        "पार्श्वयोस्तु धनुर्धारी रामः पातु स-लक्ष्मणः॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: शिव स्वरोदय शास्त्र एवं वास्तुतन्त्र"
                ),
                RitualBlock.Note("(अर्थात आगे नृसिंह भगवान, पीछे गरुड़ध्वज विष्णु और दोनों ओर कानों तक धनुष खींचे हुए महाबली श्रीराम-लक्ष्मण मेरी और मेरे वाहन की रक्षा करें।)"),
                RitualBlock.Shloka(
                    lines = listOf(
                        "कुलदेवता रक्षतु मार्गे कुलदेवी च सर्वदा।",
                        "इष्टदेव-सद्गुरुकृपाभिः समस्तपितृगण-आशीर्वादात्॥",
                        "मम परिवारस्य वाहनस्य व्यवसायस्य च सर्वदा शुभं भवेत्॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: कुलपरंपरागत रक्षा प्रार्थना"
                ),
                RitualBlock.Instruction("अब यात्रा प्रारंभ करने से पूर्व धरती माता को प्रणाम करें और अपने व्यवसाय की निर्विघ्न सिद्धि हेतु प्रभु से प्रार्थना करें। शुभ यात्रा।")
            )
        ),
        PujaStep(
            id = "parishishta_2_tulasi_pitri_deepdan",
            stepBadge = "प. २",
            title = "परिशिष्ट २ : संध्याकालीन तुलसी माता, पितृ दीपदान, धूप-दीप भ्रमण एवं मुख्य द्वार रक्षा विधि",
            ritualTag = "संध्या दीपदान",
            chapter = PujaChapter.PARISHISHTA,
            isParishishta = true,
            blocks = buildList {
                add(
                    RitualBlock.Note(
                        "संध्या पूजा पूर्ण करने के पश्चात ६-चरणीय अनिवार्य पूजा समापन क्रम (आत्म-परिक्रमा से अंतिम फल समर्पण तक) अवश्य पूर्ण करें।"
                    )
                )
                SandhyaAndSamapanDatabase.sandhyaPujaSteps.forEach { sandhya ->
                    add(
                        RitualBlock.SubSection(
                            numberDevanagari = sandhya.number.toDevanagariDigits(),
                            title = sandhya.titleHindi,
                            blocks = buildList {
                                if (!sandhya.vastuDirection.isNullOrBlank()) {
                                    add(RitualBlock.Note("वास्तु दिशा: ${sandhya.vastuDirection}"))
                                }
                                add(RitualBlock.Instruction(sandhya.instruction))
                                add(
                                    RitualBlock.Shloka(
                                        lines = sandhya.sanskritLines,
                                        label = "📖 शास्त्र प्रमाण: ${sandhya.scripturalReference}",
                                        simpleMeaning = sandhya.hindiMeaning
                                    )
                                )
                            }
                        )
                    )
                }
                add(
                    RitualBlock.Note(
                        "इसके पश्चात अनिवार्य पूजा समापन क्रम (चरण १७ — आत्म-परिक्रमा, क्षमा याचना, सर्व भूत क्षमा, परिवार रक्षा, इंद्र देव प्रार्थना एवं फल समर्पण) पूर्ण करें।"
                    )
                )
            },
            customSpeechText = SandhyaAndSamapanDatabase.buildFullSequenceSpeechText(
                SandhyaAndSamapanDatabase.sandhyaPujaSteps,
                UserProfile()
            )
        )
    )

    val vahanIntroInstruction: String =
        "प्रतिदिन वाहन प्रारंभ करने से पूर्व अपने दाहिने हाथ से स्टीयरिंग या डैशबोर्ड को स्पर्श करें और शांत मन से यह रक्षा मंत्र सुनें तथा दोहराएं।"

    val vahanSteps: List<VahanStep> = listOf(
        VahanStep(
            id = "vahan_1",
            stepBadge = "१",
            title = "विघ्नहर्ता श्री गणेश एवं यात्रा रक्षक श्री कालभैरव स्मरण",
            subtitle = "प्रथम स्मरण · निर्विघ्न यात्रा",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।",
                        "निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: गणेश पुराण"
                ),
                RitualBlock.Mantra("ॐ ह्रीं बटुकाय आपदुद्धारणाय कुरु कुरु बटुकाय ह्रीं ॐ नमः शिवाय।"),
                RitualBlock.Shloka(
                    lines = listOf(
                        "मार्गे रक्षतु मे नित्यं भैरवघाटसंस्थितः।",
                        "अकालापमृत्युहरं वन्देऽहं कालभैरवम्॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: कालभैरवाष्टकम्"
                )
            )
        ),
        VahanStep(
            id = "vahan_2",
            stepBadge = "२",
            title = "वाहन रक्षा कवच एवं शुभ यात्रा मंत्र",
            subtitle = "चतुर्दिशा दिव्य कवच",
            blocks = listOf(
                RitualBlock.Mantra("ॐ ऐं ह्रीं श्रीं वास्तु-वाहन-रक्षा-कवचाय हुम् फट् स्वाहा।"),
                RitualBlock.Shloka(
                    lines = listOf(
                        "अग्रतः पृष्ठतश्चैव पार्श्वतश्च महाबलौ।",
                        "आकर्णपूर्णधन्वानौ रक्षेतां रामलक्ष्मणौ॥",
                        "अग्रतो नारसिंहश्च पृष्ठतो गरुडध्वजः।",
                        "पार्श्वयोस्तु धनुर्धारी रामः पातु स-लक्ष्मणः॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: वाल्मीकि रामायण"
                ),
                RitualBlock.Note("(अर्थात आगे नृसिंह भगवान, पीछे गरुड़ध्वज विष्णु और दोनों ओर कानों तक धनुष खींचे हुए महाबली श्रीराम-लक्ष्मण मेरी और मेरे वाहन की रक्षा करें।)")
            )
        ),
        VahanStep(
            id = "vahan_3",
            stepBadge = "३",
            title = "कुलदेवता, कुलदेवी व पितृ आशीर्वाद",
            subtitle = "व्यवसाय सिद्धि एवं मंगल यात्रा",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "कुलदेवता रक्षतु मार्गे कुलदेवी च सर्वदा।",
                        "इष्टदेव-सद्गुरुकृपाभिः समस्तपितृगण-आशीर्वादात्॥",
                        "मम परिवारस्य वाहनस्य व्यवसायस्य च सर्वदा शुभं भवेत्॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: कुलपरंपरागत रक्षा प्रार्थना"
                ),
                RitualBlock.Instruction("अब यात्रा प्रारंभ करने से पूर्व धरती माता को प्रणाम करें और अपने व्यवसाय की निर्विघ्न सिद्धि हेतु प्रभु से प्रार्थना करें। शुभ यात्रा।")
            )
        )
    )

    val malaShuddhikaranLines: List<String> = listOf(
        "ॐ मां माले महामाये सर्वशक्तिस्वरूपिणि।",
        "चतुर्वर्गस्त्वयि न्यस्तस्तस्मान्मे सिद्धिदा भव॥",
        "ॐ अविघ्नं कुरु माले त्वं गृह्णामि दक्षिणे करे।",
        "जपकाले च सिद्ध्यर्थं प्रसीद मम सिद्धये॥"
    )

    val japaSamarpanLines: List<String> = listOf(
        "गुह्यातिगुह्यगोप्ता त्वं गृहाणास्मत्कृतं जपम्।",
        "सिद्धिर्भवतु मे देव त्वत्प्रसादात् रघूत्तम॥"
    )

    fun getPujaStepById(stepId: String, profile: UserProfile, panchangOverrides: Map<String, String>? = null): PujaStep? =
        getPujaSteps(profile, panchangOverrides).find { it.id == stepId } ?: parishishtaSteps.find { it.id == stepId }

    val sikhVahanSteps: List<VahanStep> = listOf(
        VahanStep(
            id = "vahan_sikh_1",
            stepBadge = "१",
            title = "इक ओंकार सतनाम (मूल मंत्र) एवं दस गुरु साहिबान स्मरण",
            subtitle = "सिख एवं नानकनाम लेवा परंपरा · मंगलाचरण",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "इक ओंकार सतनाम करता पुरखु निरभउ निरवैरु",
                        "अकाल मूरति अजूनी सैभं गुर प्रसादि॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: श्री गुरु ग्रंथ साहिब जी (मूल मंत्र)",
                    sandhiVichchhed = "इक + ओंकार · सत् + नाम · करता + पुरखु · निर् + भउ · निर् + वैरु",
                    simpleMeaning = "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह! अकाल पुरख परमात्मा एक है और उसकी कृपा से समस्त यात्रा निर्भय व मंगलमय होती है।"
                ),
                RitualBlock.Mantra("सतनाम श्री वाहेगुरु। दसों गुरु साहिबान (श्री गुरु नानक देव जी से श्री गुरु गोबिंद सिंह जी महाराज) एवं शब्द-गुरु श्री गुरु ग्रंथ साहिब जी सहाय होवें।")
            )
        ),
        VahanStep(
            id = "vahan_sikh_2",
            stepBadge = "२",
            title = "श्री चौपाई साहिब रक्षा पाठ (कबच व अंग-संग सहाय)",
            subtitle = "यात्रा व संकट रक्षा बाणी",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "हमरी करो हाथ दै रच्छा। पूरन होइ चित की इच्छा॥",
                        "तव चरनन मन रहै हमारा। अपना जान करो प्रतिपारा॥",
                        "राखि लेहु मुहि राखनहारे। साहिब संत सहाय पियारे॥",
                        "तत् ते मैं जो अरदास करौं। सो तुम सुनहु दीनदयारा॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: श्री दसम ग्रंथ साहिब (कबियोबाच बेनती चौपाई साहिब)",
                    sandhiVichchhed = "हाथ दै रच्छा · चित्त की इच्छा · राखनहारे · दीन + दयारा",
                    simpleMeaning = "हे अकाल पुरख वाहेगुरु! अपना हाथ देकर हमारी और हमारे वाहन-परिवार की रक्षा करें, हमारे चित्त की शुभ इच्छा पूर्ण करें और सदैव अंग-संग सहाय रहें।"
                ),
                RitualBlock.Note("(प्रस्थान पूर्व तीन या पाँच बार चौपाई साहिब पाठ कर यात्रा आरंभ करने की पावन मर्यादा है।)")
            )
        ),
        VahanStep(
            id = "vahan_sikh_3",
            stepBadge = "३",
            title = "यात्रा एवं वाहन रक्षा अरदास (सरबत दा भला)",
            subtitle = "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह",
            blocks = listOf(
                RitualBlock.Mantra(
                    "अर्दास: हे अकाल पुरख वाहेगुरु जी! दसों पातशाहीयां दी ओट सदका साडे सफर, वाहन अते कार-विहार विच सुख-शांति, चढ़दी कला ते अंग-संग रक्ख्या बख्शणी जी। नानक नाम चढ़दी कला, तेरे भाणे सरबत दा भला॥"
                ),
                RitualBlock.Instruction("अब 'वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह' बोलकर सुरक्षित व मंगलमय यात्रा आरंभ करें।")
            )
        )
    )

    val jainVahanSteps: List<VahanStep> = listOf(
        VahanStep(
            id = "vahan_jain_1",
            stepBadge = "१",
            title = "श्री णमोकार महामंत्र एवं २४ तीर्थंकर स्मरण",
            subtitle = "जय जिनेन्द्र · सर्वमंगल रक्षा",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "णमो अरिहंताणं, णमो सिद्धाणं,",
                        "णमो आयरियाणं, णमो उवज्झायाणं,",
                        "णमो लोए सव्वसाहूणं॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: श्री णमोकार महामंत्र (जैन आगम)"
                ),
                RitualBlock.Mantra("जय जिनेन्द्र। श्री आदिनाथ ऋषभदेव, श्री पार्श्वनाथ, श्री महावीर स्वामी आदि २४ तीर्थंकर भगवान मार्ग में सुख-शांति व रक्षा प्रदान करें।")
            )
        ),
        VahanStep(
            id = "vahan_jain_2",
            stepBadge = "२",
            title = "श्री नाकोड़ा भैरव, घण्टाकर्ण महावीर व शासन देवी रक्षा",
            subtitle = "निर्विघ्न यात्रा व अहिंसा रक्षा",
            blocks = listOf(
                RitualBlock.Shloka(
                    lines = listOf(
                        "ॐ ह्रीं श्रीं क्लीं श्री नाकोड़ा-भैरवाय नमो नमः।",
                        "ॐ श्री घण्टाकर्ण महावीराय सर्व-उपद्रव-नाशनाय नमः॥"
                    ),
                    label = "📖 शास्त्र प्रमाण: श्री जैन तीर्थ व रक्षा स्तोत्र"
                ),
                RitualBlock.Mantra("माता पद्मावती देवी, माता चक्रेश्वरी देवी, माता अम्बिका देवी एवं माता सच्चियाय माता जी सफर व व्यवसाय में सदैव मंगल रक्षा करें।")
            )
        )
    )

    fun getVahanStepsForMode(modeId: String): List<VahanStep> = when (modeId) {
        "sikh" -> sikhVahanSteps
        "jain" -> jainVahanSteps
        else -> vahanSteps
    }

    fun getFullVahanSpeechText(): String = getFullVahanSpeechTextForSteps(vahanSteps)

    fun getFullVahanSpeechTextForSteps(steps: List<VahanStep>): String = buildString {
        append(vahanIntroInstruction).append(" ")
        steps.forEach { step ->
            append(step.speechText).append(" ")
        }
    }

    fun getYatraSurakshaMantras(profile: UserProfile): List<ShlokaStudyItem> = listOf(
        ShlokaStudyItem(
            title = "१. वाहन स्पर्श एवं प्रस्थान मंत्र",
            shlokaLines = listOf(
                "ॐ नमो भगवते वासुदेवाय नमः। ॐ श्री एकलिंगनाथाय (${profile.kuladevata}) नमः॥",
                "ॐ ह्रीं श्रीं क्लीं सर्वविघ्नविनाशनाय, सर्वारिष्टनिवारणाय,",
                "सर्वसौख्यप्रदाय, मम वाहनस्य यात्रायाश्च रक्षां कुरु कुरु स्वाहा॥"
            ),
            sandhiVichchhed = "सर्व + विघ्न + विनाशनाय · सर्व + अरिष्ट + निवारणाय · सर्व + सौख्य + प्रदाय · यात्रायाः + च",
            simpleMeaning = "वाहन को स्पर्श कर भगवान वासुदेव तथा अपने कुलदेवता (${profile.kuladevata}) से प्रार्थना है कि वे समस्त विघ्नों व अरिष्टों का निवारण कर मेरे वाहन और यात्रा की सर्वत्र रक्षा करें।",
            scriptureProof = "📖 शास्त्र प्रमाण: विष्णु पुराण एवं स्कंद पुराण"
        ),
        ShlokaStudyItem(
            title = "२. श्री हनुमान यात्रा रक्षा मंत्र",
            shlokaLines = listOf(
                "ॐ नमो हनुमते रुद्रावताराय सर्वशत्रुसंहारणाय",
                "सर्वरोगहराय सर्ववशीकरणाय रामदूताय स्वाहा॥"
            ),
            sandhiVichchhed = "रुद्र + अवताराय · सर्व + शत्रु + संहारणाय · सर्व + रोग + हराय · राम + दूताय",
            simpleMeaning = "रुद्रावतार संकटमोचन श्री हनुमान जी मार्ग में आने वाले समस्त भय, संकट, रोग व बाधाओं को दूर कर हमारी सुरक्षित यात्रा सिद्ध करें।",
            scriptureProof = "📖 शास्त्र प्रमाण: श्री हनुमान रहस्य एवं पद्म पुराण"
        ),
        ShlokaStudyItem(
            title = "३. वैदिक मार्ग व दिशा रक्षा (स्वस्तिवाचन) मंत्र",
            shlokaLines = listOf(
                "स्वस्ति न इन्द्रो वृद्धश्रवाः स्वस्ति नः पूषा विश्ववेदाः।",
                "स्वस्ति नस्तार्क्ष्यो अरिष्टनेमिः स्वस्ति नो बृहस्पतिर्दधातु॥"
            ),
            sandhiVichchhed = "स्वस्ति + नः · वृद्ध + श्रवाः · विश्व + वेदाः · नः + तार्क्ष्यः · अरिष्ट + नेमिः · बृहस्पतिः + दधातु",
            simpleMeaning = "महान् कीर्ति वाले इंद्र, सर्वज्ञ पोषक सूर्य (पूषा), अरिष्टों का नाश करने वाले गरुड़देव (तार्क्ष्य) तथा देवगुरु बृहस्पति हमारी यात्रा व दसों दिशाओं में मंगल-कल्याण प्रदान करें।",
            scriptureProof = "📖 शास्त्र प्रमाण: अथर्ववेद एवं पद्म पुराण (स्वस्तिवाचन)"
        )
    )

    fun generateYatraArambhSankalp(
        profile: UserProfile,
        weekday: com.example.util.WeekdayDishashool,
        swarodaya: com.example.util.SwarodayaNadiOption
    ): String {
        val prefix = when (profile.sampradaya) {
            Sampradaya.JAIN_SAMAJ -> "जय जिनेन्द्र। णमो अरिहंताणं। "
            Sampradaya.SIKH_NANAKPANTHI -> "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह। सतनाम श्री वाहेगुरु। "
            Sampradaya.KABIR_PANTH -> "साहेब बंदगी। "
            Sampradaya.SATNAMI -> "जय सतनाम। "
            else -> "ॐ विष्णुर्विष्णुर्विष्णुः। ॐ नमो भगवते वासुदेवाय नमः। "
        }
        return buildString {
            append(prefix)
            append("अद्य ${weekday.hindiName} के पावन दिन, ")
            append("मम गोत्र '${profile.effectiveGotra}', नाम '${profile.fullName}' (${profile.sampradaya.label}), ")
            append("इष्टदेव ${profile.ishtaDev}, कुलदेवता ${profile.kuladevata} एवं कुलदेवी ${profile.kuladevi} के पावन स्मरण सहित ")
            append("वाहन व यात्रा आरंभ करता हूँ। ")
            append("दिशाशूल विचार (${weekday.dishashoolDirection}) का परिहार '${weekday.pariharUpaya}' तथा स्वरोदय (${swarodaya.shortLabel}: ${swarodaya.footInstruction}) के अनुकूल ")
            append("मम वाहनस्य यात्रायाश्च रक्षां कुरु कुरु स्वाहा। ")
            append("स्वस्ति न इन्द्रो वृद्धश्रवाः स्वस्ति नः पूषा विश्ववेदाः। ")
            append("शुभ एवं सुरक्षित यात्रा हो।")
        }
    }

    fun adaptTextForRole(text: String, role: FamilyMemberRole): String {
        return when (role) {
            FamilyMemberRole.SELF -> text
            FamilyMemberRole.DHARMAPATNI -> text.replace("मेरी और", "मेरी और मेरे पति की").replace("मेरी रक्षा", "हमारे परिवार की रक्षा")
            FamilyMemberRole.PUTRA -> text.replace("मेरी रक्षा", "मेरे पुत्र की रक्षा")
            FamilyMemberRole.BHAI_BEHEN -> text.replace("मेरी रक्षा", "हमारे भाई-बहन की रक्षा")
            FamilyMemberRole.CHACHERE_BHAI_BEHEN -> text.replace("मेरी रक्षा", "हमारे परिवार की रक्षा")
        }
    }

    fun generateKulKatha(profile: UserProfile): String {
        val ancestorsText = profile.ancestors.joinToString("\n• ") { "${it.generationLabel}: ${it.name}" }
        val vamsaStr = profile.varnaVamsa.ifBlank { profile.varnaCategory.label }
        return buildString {
            append("हम ${profile.sampradaya.label} के अनुयायी हैं, जिसका पावन मार्गदर्शन ${profile.effectiveGuruName} जी से प्राप्त होता है। ")
            append("हमारा ऋषि गोत्र '${profile.effectiveGotra}' (${profile.effectivePravara.ifBlank { "कश्यप प्रवर" }}) है और हमारा वर्ण-वंश '$vamsaStr' (${profile.khapBranch}) है। ")
            append("हमारी वैदिक शाखा ${profile.veda.label} तथा उपवेद ${profile.upaveda.label} है।\n\n")
            if (profile.moolAdiPurush.isNotBlank()) {
                appendLine("मूल संस्थापक / आदि पुरुष: ${profile.moolAdiPurush}")
            }
            if (profile.pratapiVanshaj.isNotBlank()) {
                appendLine("प्रमुख प्रतापी सम्राट / वंशज: ${profile.pratapiVanshaj}")
            }
            if (profile.vanshaHistoryNote.isNotBlank()) {
                appendLine("वंश-इतिहास स्पष्टीकरण: ${profile.vanshaHistoryNote}")
            }
            if (profile.moolAdiPurush.isNotBlank() || profile.pratapiVanshaj.isNotBlank()) {
                appendLine()
            }
            append("हमारे घर-परिवार के इष्टदेव ${profile.ishtaDev}, कुलदेवता ${profile.kuladevata} तथा कुलदेवी ${profile.kuladevi} हैं। ")
            append("हम अपने माता-पिता (${profile.parentsNames}) और परम आदरणीय पूर्वजों के पदचिह्नों पर चलते हुए धर्म, सत्य, सेवा और मर्यादा का पालन करते हैं:\n\n")
            append("• $ancestorsText")
        }
    }

    fun getShlokaStudyGlossary(): List<ShlokaStudyItem> = listOf(
        ShlokaStudyItem(
            title = "१. स्नान एवं शुद्धिकरण (अपवित्रः पवित्रो वा)",
            shlokaLines = listOf(
                "ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा।",
                "यः स्मरेत्पुण्डरीकाक्षं स बाह्याभ्यन्तरः शुचिः॥"
            ),
            sandhiVichchhed = "सर्व + अवस्थाम् · गतः + अपि · स्मरेत् + पुण्डरीक + अक्षम् · बाह्य + आभ्यन्तरः",
            simpleMeaning = "व्यक्ति किसी भी स्थिति में हो, भगवान श्री विष्णु का स्मरण करने से वह बाहर और मन—दोनों से पवित्र हो जाता है।",
            scriptureProof = "📖 पद्मपुराण, उत्तरखण्ड"
        ),
        ShlokaStudyItem(
            title = "२. श्री गुरुदेव वंदना (गुरुर्ब्रह्मा)",
            shlokaLines = listOf(
                "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।",
                "गुरुः साक्षात् परं ब्रह्म तस्मै श्रीगुरवे नमः॥"
            ),
            sandhiVichchhed = "गुरुः + ब्रह्मा · गुरुः + विष्णुः · गुरुः + देवः · श्री + गुरवे",
            simpleMeaning = "गुरु ही सृजन, पालन और अज्ञान के नाश करने वाले साक्षात् परब्रह्म हैं; ऐसे ज्ञानदाता सद्गुरु को हम प्रणाम करते हैं।",
            scriptureProof = "📖 श्रीगुरुगीता (स्कन्दपुराण)"
        ),
        ShlokaStudyItem(
            title = "३. पवित्र तीर्थ आवाहन (गङ्गे च यमुने)",
            shlokaLines = listOf(
                "गङ्गे च यमुने चैव गोदावरि सरस्वति।",
                "नर्मदे सिन्धु कावेरि जलेऽस्मिन् सन्निधिं कुरु॥"
            ),
            sandhiVichchhed = "च + एव = चैव · जले + अस्मिन् = जलेऽस्मिन् · सन्निधिम् + कुरु",
            simpleMeaning = "हे गंगा, यमुना, गोदावरी, सरस्वती, नर्मदा, सिंधु और कावेरी नदियो! कृपया पूजा के इस जल में अपनी पवित्र उपस्थिति प्रदान करें।",
            scriptureProof = "📖 ऋग्वेद नदीसूक्त"
        ),
        ShlokaStudyItem(
            title = "४. शक्ति स्तुति (सर्वमङ्गलमाङ्गल्ये)",
            shlokaLines = listOf(
                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
            ),
            sandhiVichchhed = "सर्व + मङ्गल + माङ्गल्ये · सर्व + अर्थ + साधिके · त्र्यम्बके (त्रि + अम्बके) · नमः + अस्तु = नमोऽस्तु",
            simpleMeaning = "सब का मंगल करने वाली, सभी कामनाओं को पूर्ण करने वाली, तीन नेत्रों वाली माता गौरी नारायणी को हमारा नमस्कार है।",
            scriptureProof = "📖 दुर्गासप्तशती (मार्कण्डेय पुराण)"
        ),
        ShlokaStudyItem(
            title = "५. क्षमा प्रार्थना एवं विश्व कल्याण",
            shlokaLines = listOf(
                "सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः।",
                "सर्वे भद्राणि पश्यन्तु मा कश्चिद्दुःखभाग्भवेत्॥"
            ),
            sandhiVichchhed = "निरामयाः (निः + आमयाः = रोगरहित) · कश्चित् + दुःख + भाक् + भवेत्",
            simpleMeaning = "संसार के सभी प्राणी सुखी हों, सभी रोगमुक्त रहें, सब का कल्याण हो और कोई भी दुःखी न रहे।",
            scriptureProof = "📖 बृहदारण्यक उपनिषद एवं गरुड़ पुराण"
        )
    )

    fun generateRootsQuiz(profile: UserProfile): List<RootsQuizQuestion> {
        val primaryAncestor = profile.ancestors.lastOrNull()?.name ?: profile.parentsNames
        val distractorsSampradaya = Sampradaya.entries
            .filter { it != profile.sampradaya }
            .take(2)
            .map { it.label }
        val q1Options = listOf(profile.sampradaya.label) + distractorsSampradaya

        val q2Options = listOf(profile.veda.label) + com.example.model.Veda.entries
            .filter { it != profile.veda }
            .take(2)
            .map { it.label }

        val q3Options = listOf(profile.effectiveGotra) + listOf("अत्रि गोत्र", "गौतम गोत्र")
            .filter { it != profile.effectiveGotra }
            .take(2)

        return listOf(
            RootsQuizQuestion(
                id = "q_sampradaya",
                question = "१. आपके परिवार की मुख्य आध्यात्मिक परंपरा (संप्रदाय) कौन-सी है?",
                options = q1Options,
                correctIndex = 0,
                explanation = "शाबाश! आपका परिवार '${profile.sampradaya.label}' से जुड़ा है और आपका तिलक '${profile.activeTilakStyle.label}' है।"
            ),
            RootsQuizQuestion(
                id = "q_veda",
                question = "२. आपकी कुल परंपरा किस पावन वेद एवं उपवेद से संबंधित है?",
                options = q2Options,
                correctIndex = 0,
                explanation = "बिल्कुल सही! आपकी परंपरा का मुख्य वेद '${profile.veda.label}' तथा उपवेद '${profile.upaveda.label}' है।"
            ),
            RootsQuizQuestion(
                id = "q_gotra",
                question = "३. दैनिक पूजा संकल्प में उच्चारित होने वाला आपका ऋषि गोत्र क्या है?",
                options = q3Options,
                correctIndex = 0,
                explanation = "अतिउत्तम! आपका गोत्र '${profile.effectiveGotra}' है, जो हमें प्राचीन ऋषि परंपरा से जोड़ता है।"
            ),
            RootsQuizQuestion(
                id = "q_pitru_maryada",
                question = "४. शास्त्रों के अनुसार हमारे पूर्वजों (पितरों) की पूजा कैसे की जाती है?",
                options = listOf(
                    "प्रत्येक सायं दक्षिण दिशा में दीपदान, वर्ष में बरसी एवं श्राद्ध तर्पण द्वारा",
                    "घर में उनकी मूर्ति या मंदिर स्थापित करके",
                    "उन्हें देवताओं से ऊपर मानकर"
                ),
                correctIndex = 0,
                explanation = "सही उत्तर! गरुड़ पुराण अनुसार पितरों ($primaryAncestor आदि) की मूर्ति/थानक नहीं बनाई जाती, बल्कि दीपदान, तर्पण व उनके आदर्शों के स्मरण से सम्मान होता है।"
            )
        )
    }
}
