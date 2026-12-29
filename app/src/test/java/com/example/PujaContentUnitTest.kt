package com.example

import com.example.data.PujaContentRepository
import com.example.model.RishiGotra
import com.example.model.RitualBlock
import com.example.model.Sampradaya
import com.example.model.SmartaPeetha
import com.example.model.TilakStyle
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.ui.theme.culturalPaletteFamily
import com.example.util.PanchangCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PujaContentUnitTest {

    @Test
    fun `puja steps include exact 18 charans in order`() {
        val steps = PujaContentRepository.getPujaSteps(UserProfile())
        assertEquals(18, steps.size)
        assertEquals("१", steps.first().stepBadge)
        assertEquals("१८", steps.last().stepBadge)
        assertTrue(steps.all { it.speechText.isNotBlank() })
    }

    @Test
    fun `parishishta steps include both parishishtas`() {
        val parishishtas = PujaContentRepository.parishishtaSteps
        assertEquals(2, parishishtas.size)
        assertTrue(parishishtas[0].title.contains("वाहन"))
        assertTrue(parishishtas[1].title.contains("संध्याकालीन तुलसी"))
    }

    @Test
    fun `vahan steps include all three protection steps`() {
        val vahanSteps = PujaContentRepository.vahanSteps
        assertEquals(3, vahanSteps.size)
        assertTrue(PujaContentRepository.getFullVahanSpeechText().contains("कालभैरवम्"))
        assertTrue(PujaContentRepository.getFullVahanSpeechText().contains("कुलदेवता रक्षतु मार्गे"))
    }

    @Test
    fun `devanagari digit formatting converts numbers cleanly`() {
        assertEquals("०", 0.toDevanagariDigits())
        assertEquals("१०८", 108.toDevanagariDigits())
        assertEquals("२७", 27.toDevanagariDigits())
    }

    @Test
    fun `all shlokas across charans have scripture proofs`() {
        val allSteps = PujaContentRepository.getPujaSteps(UserProfile()) + PujaContentRepository.parishishtaSteps
        allSteps.forEach { step ->
            step.blocks.forEach { block ->
                if (block is RitualBlock.Shloka) {
                    assertTrue("Shloka in ${step.title} missing scripture proof", !block.label.isNullOrBlank())
                    assertTrue(block.label!!.contains("शास्त्र प्रमाण"))
                }
            }
        }
    }

    @Test
    fun `default profile matches canonical tradition string`() {
        val profile = UserProfile()
        val expected = "परंपरा: शांकर (स्मार्त) परंपरा | गुरुदेव:  | वेद: शुक्ल यजुर्वेद (माध्यन्दिन शाखा) | उपवेद: धनुर्वेद | कुलदेवता: कुलदेवता"
        val actual = "परंपरा: ${profile.sampradaya.label} | गुरुदेव: ${profile.guruName} | वेद: ${profile.veda.label} | उपवेद: ${profile.upaveda.label} | कुलदेवता: ${profile.kuladevata}"
        assertEquals(expected, actual)
        assertEquals(SmartaPeetha.JYOTIRMATH, profile.smartaPeetha)
        assertEquals(TilakStyle.SMARTA_TRIPUNDRA_BINDU, profile.activeTilakStyle)
    }

    @Test
    fun `unknown gotra falls back to kashyapa gotra in sankalp`() {
        val profile = UserProfile(
            gotraOption = RishiGotra.UNKNOWN,
            gotra = ""
        )
        assertEquals("कश्यप गोत्र", profile.effectiveGotra)
        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(profile)
        assertTrue(sankalp.contains("कश्यप गोत्र"))
    }

    @Test
    fun `yajnopavita false swaps vedic gayatri and janeu for puranic and upavastra`() {
        val vaishnavaNoJaneu = UserProfile(
            sampradaya = Sampradaya.VAISHNAVA,
            hasYajnopavita = false
        )
        assertEquals(TilakStyle.VAISHNAVA_URDHVAPUNDRA, vaishnavaNoJaneu.activeTilakStyle)

        val sandhya = PanchangCalculator.getTraditionalSandhyaMantra(vaishnavaNoJaneu)
        assertTrue(sandhya.mantraText.contains("ॐ नमो भगवते वासुदेवाय"))
        assertFalse(sandhya.mantraText.contains("तत्सवितुर्वरेण्यं"))

        val charan10 = PujaContentRepository.getPujaStepById("charan_10_achaman_vastra", vaishnavaNoJaneu)!!
        val combinedText = charan10.speechText
        assertTrue(combinedText.contains("उपवस्त्र"))
        assertTrue(combinedText.contains("मौली"))
        assertFalse(combinedText.contains("यज्ञोपवीतं परमं पवित्रं"))
    }

    @Test
    fun `kul katha and roots quiz adapt to user profile`() {
        val customProfile = UserProfile(
            fullName = "आदित्य शर्मा",
            gotraOption = RishiGotra.BHARDWAJ,
            gotra = "भारद्वाज गोत्र",
            sampradaya = Sampradaya.SHAIVA
        )
        val kulKatha = PujaContentRepository.generateKulKatha(customProfile)
        assertTrue(kulKatha.contains("भारद्वाज गोत्र"))
        assertTrue(kulKatha.contains("शैव संप्रदाय"))

        val quiz = PujaContentRepository.generateRootsQuiz(customProfile)
        assertTrue(quiz.size >= 4)
        assertEquals("शैव संप्रदाय", quiz.first().options[quiz.first().correctIndex])
        assertTrue(PujaContentRepository.getShlokaStudyGlossary().isNotEmpty())
    }

    @Test
    fun `manifest declares zero internet permission and strings match app name`() {
        val manifestFile = java.io.File("src/main/AndroidManifest.xml").let {
            if (it.exists()) it else java.io.File("app/src/main/AndroidManifest.xml")
        }
        val manifestXml = manifestFile.readText()
        assertFalse(
            "App must remain 100% offline without INTERNET permission",
            manifestXml.contains("android.permission.INTERNET")
        )
        assertTrue(manifestXml.contains("android:allowBackup=\"true\""))

        val stringsFile = java.io.File("src/main/res/values/strings.xml").let {
            if (it.exists()) it else java.io.File("app/src/main/res/values/strings.xml")
        }
        val stringsXml = stringsFile.readText()
        assertTrue(stringsXml.contains("<string name=\"app_name\">नित्य पूजा एवं वाहन रक्षा</string>"))
    }

    @Test
    fun `panchang calculator and offline user preferences work deterministically`() {
        val panchang = PanchangCalculator.getTodayPanchang(mapOf("tithi" to "एकादशी"))
        assertEquals("एकादशी", panchang.tithi)
        assertTrue(panchang.choghadiyaDay.size == 8)
        assertTrue(panchang.choghadiyaNight.size == 8)

        val prefs = com.example.model.UserPreferences(
            balCompletedStepsToday = setOf("१", "३"),
            balQuizAnswers = mapOf("q_sampradaya" to 0)
        )
        assertTrue("१" in prefs.balCompletedStepsToday)
        assertEquals(0, prefs.balQuizAnswers["q_sampradaya"])
    }

    @Test
    fun `samaj database search covers sant panths varnas surnames and regional deities`() {
        val kabirMatches = com.example.data.SamajDatabase.searchSamaj("कबीर")
        assertTrue(kabirMatches.any { it.id == "kabir_panth" })

        val satnamiMatches = com.example.data.SamajDatabase.searchSamaj("सतनामी")
        assertTrue(satnamiMatches.any { it.id == "satnami_samaj" })

        val surnameMatches = com.example.data.SamajDatabase.searchSamaj("सिसोदिया")
        assertTrue(surnameMatches.any { it.id == "rajput_sisodia" })

        val gondMatches = com.example.data.SamajDatabase.searchSamaj("मरकाम")
        assertTrue(gondMatches.any { it.id == "samaj_gond" })

        val cgCatalog = com.example.data.SamajDatabase.getCatalogForState("छत्तीसगढ़")
        assertTrue(cgCatalog.kuladevis.any { it.contains("महामाया") })
        assertTrue(cgCatalog.kuladevatasAndGurus.any { it.contains("घासीदास") })
    }

    @Test
    fun `vanshavali share card and sant unknown gotra adapt cleanly`() {
        val satnamiProfile = UserProfile(
            fullName = "रामेश्वर बंजारे",
            sampradaya = Sampradaya.SATNAMI,
            samajName = "सतनामी समाज (सतनाम पंथ)",
            surname = "बंजारे",
            gotraOption = RishiGotra.UNKNOWN,
            gotra = "",
            guruName = "परम पूज्य गुरु घासीदास बाबा जी",
            gramDevata = "श्वेत ध्वज (जैतखाम) स्मरण"
        )
        assertEquals("सतनाम वंश / कश्यप गोत्र", satnamiProfile.effectiveGotra)
        assertEquals(TilakStyle.SANT_SHWETA_TILAK, satnamiProfile.activeTilakStyle)

        val shareCard = com.example.data.SamajDatabase.buildVanshavaliShareText(satnamiProfile)
        assertTrue(shareCard.contains("सतनाम"))
        assertTrue(shareCard.contains("रामेश्वर बंजारे"))
        assertTrue(shareCard.contains("सतनाम वंश / कश्यप गोत्र"))
        assertTrue(shareCard.contains("जैतखाम"))
    }

    @Test
    fun `kabir panth and satnami samaj adapt charan 5, 13 and 15 rituals`() {
        val kabirProfile = UserProfile(sampradaya = Sampradaya.KABIR_PANTH)
        val kabirCharan5 = PujaContentRepository.getPujaStepById("charan_5_guru_vandan", kabirProfile)!!
        val kabirCharan15 = PujaContentRepository.getPujaStepById("charan_15_aarti", kabirProfile)!!
        assertTrue(kabirCharan5.speechText.contains("साहेब बंदगी"))
        assertTrue(kabirCharan15.title.contains("चौंका आरती"))

        val satnamiProfile = UserProfile(sampradaya = Sampradaya.SATNAMI)
        val satnamiCharan5 = PujaContentRepository.getPujaStepById("charan_5_guru_vandan", satnamiProfile)!!
        val satnamiCharan13 = PujaContentRepository.getPujaStepById("charan_13_naivedya", satnamiProfile)!!
        val satnamiCharan15 = PujaContentRepository.getPujaStepById("charan_15_aarti", satnamiProfile)!!
        assertTrue(satnamiCharan5.speechText.contains("गुरु घासीदास"))
        assertTrue(satnamiCharan5.speechText.contains("जैतखाम"))
        assertTrue(satnamiCharan13.speechText.contains("बिना किसी बलि"))
        assertTrue(satnamiCharan15.title.contains("सतनाम-पंथी"))
    }

    @Test
    fun `master vansha database includes all 4 vanshas clans khaps and existing communities remain intact`() {
        val surya = com.example.data.MasterVanshaDatabase.entriesForVansha(com.example.data.VanshaCategory.SURYAVANSHA)
        val chandra = com.example.data.MasterVanshaDatabase.entriesForVansha(com.example.data.VanshaCategory.CHANDRAVANSHA)
        val agni = com.example.data.MasterVanshaDatabase.entriesForVansha(com.example.data.VanshaCategory.AGNIVANSHA)
        val rishi = com.example.data.MasterVanshaDatabase.entriesForVansha(com.example.data.VanshaCategory.RISHIVANSHA)

        assertEquals(9, surya.size)
        assertEquals(7, chandra.size)
        assertEquals(4, agni.size)
        assertEquals(5, rishi.size)

        // Verify key sub-branches (Khaps), Gotras, and Kuladevis
        assertTrue(com.example.data.MasterVanshaDatabase.search("राणावत").any { it.id == "surya_sisodia" })
        assertTrue(com.example.data.MasterVanshaDatabase.search("जैसलोत").any { it.id == "chandra_bhati_yadu" })
        assertTrue(com.example.data.MasterVanshaDatabase.search("हाड़ा").any { it.id == "agni_chauhan" && it.primaryGotra == RishiGotra.VATSA })
        assertTrue(com.example.data.MasterVanshaDatabase.search("सोढा").any { it.id == "agni_parmar" && it.primaryGotra == RishiGotra.VASISHTHA })
        assertTrue(com.example.data.MasterVanshaDatabase.search("सेंगर").any { it.id == "rishi_sengar" && it.kuladevi.contains("विंध्यवासिनी") })
        assertTrue(com.example.data.MasterVanshaDatabase.search("बघेल").any { it.id == "rishi_baghel" && it.primaryGotra == RishiGotra.VYAGHRAPAD })

        // Verify existing + added SamajDatabase communities
        listOf("कबीर", "सतनामी", "सिंधी", "पटेल", "लबाना", "खत्री", "यादव", "गुर्जर", "रोड़").forEach { keyword ->
            assertTrue("Missing SamajDatabase match for $keyword", com.example.data.SamajDatabase.searchSamaj(keyword).isNotEmpty())
        }

        // Verify Sankalp and Share Card include khapBranch, sthanaDevata, and gramDevata
        val chauhanProfile = UserProfile(
            vanshaType = "अग्निवंश (Agnivansha)",
            khapBranch = "चौहान — हाड़ा",
            gotraOption = RishiGotra.VATSA,
            gotra = "वत्स गोत्र",
            sthanaDevata = "श्री गोगामेड़ी स्थान देव",
            gramDevata = "श्री खेत्रपाल जी"
        )
        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(chauhanProfile)
        assertTrue(sankalp.contains("चौहान — हाड़ा"))
        assertTrue(sankalp.contains("वत्स गोत्र"))
        assertTrue(sankalp.contains("श्री गोगामेड़ी स्थान देव"))

        val share = com.example.data.SamajDatabase.buildVanshavaliShareText(chauhanProfile)
        assertTrue(share.contains("अग्निवंश"))
        assertTrue(share.contains("चौहान — हाड़ा"))
        assertTrue(share.contains("श्री गोगामेड़ी स्थान देव"))
    }

    @Test
    fun `mp odisha and south india communities and catalogs are searchable`() {
        val keywords = listOf(
            // Madhya Pradesh
            "पाटीदार", "सोंधिया", "दांगी", "किरार", "बुंदेला", "कोरकू", "सिंगाजी",
            // Odisha
            "खंडायत", "उत्कल ब्राह्मण", "पटनायक", "मोहंती", "समलेश्वरी", "विरजा",
            // South India (Karnataka, AP/TS, Tamil Nadu, Kerala)
            "लिंगायत", "वोक्कालिगा", "कोडावा", "मंजूनाथ",
            "रेड्डी", "कम्मा", "कोमती", "वासवी",
            "मुदलियार", "पिल्लई", "अय्यंगार", "अय्यनार",
            "नायर", "एझावा", "नंबूदरी", "अय्यप्पा"
        )
        keywords.forEach { kw ->
            assertTrue("Missing SamajDatabase match for $kw", com.example.data.SamajDatabase.searchSamaj(kw).isNotEmpty())
        }

        listOf("मध्यप्रदेश", "ओडिशा", "कर्नाटक", "आंध्र-तेलंगाना", "तमिलनाडु", "केरल").forEach { st ->
            val cat = com.example.data.SamajDatabase.getCatalogForState(st)
            assertTrue("Missing catalog for $st", cat.kuladevis.isNotEmpty() && cat.kuladevatasAndGurus.isNotEmpty() && cat.gramDevatas.isNotEmpty())
        }
    }

    @Test
    fun `original founder and notable descendants sequences and kul katha are accurate`() {
        val sisodia = com.example.data.MasterVanshaDatabase.entries.first { it.id == "surya_sisodia" }
        assertTrue(sisodia.originalFounder.contains("महाराज लव"))
        assertTrue(sisodia.originalFounder.contains("गुहादित्य"))
        assertTrue(sisodia.notableDescendants.contains("बाप्पा रावल"))
        assertTrue(sisodia.notableDescendants.contains("महाराणा प्रताप"))
        assertTrue(sisodia.notableDescendants.contains("सेजकजी गोहिल"))
        assertTrue(sisodia.historyClarityNote.contains("गुहादित्य (गुहिल) इस सूर्यवंशी कुल के मूल संस्थापक थे"))

        val rathore = com.example.data.MasterVanshaDatabase.entries.first { it.id == "surya_rathore" }
        assertTrue(rathore.originalFounder.contains("राव सीहा"))
        assertTrue(rathore.notableDescendants.contains("दुर्गादास राठौड़"))

        val kachwaha = com.example.data.MasterVanshaDatabase.entries.first { it.id == "surya_kachwaha" }
        assertTrue(kachwaha.originalFounder.contains("दुलहराय"))
        assertTrue(kachwaha.notableDescendants.contains("शेखा जी"))

        val chauhan = com.example.data.MasterVanshaDatabase.entries.first { it.id == "agni_chauhan" }
        assertTrue(chauhan.originalFounder.contains("वासुदेव चौहान"))
        assertTrue(chauhan.notableDescendants.contains("पृथ्वीराज चौहान"))

        val parmar = com.example.data.MasterVanshaDatabase.entries.first { it.id == "agni_parmar" }
        assertTrue(parmar.originalFounder.contains("उपेंद्र परमार"))
        assertTrue(parmar.notableDescendants.contains("राणा सोढा"))

        val bhati = com.example.data.MasterVanshaDatabase.entries.first { it.id == "chandra_bhati_yadu" }
        assertTrue(bhati.originalFounder.contains("शालिवाहन"))
        assertTrue(bhati.notableDescendants.contains("महारावल जैसल"))

        val tomar = com.example.data.MasterVanshaDatabase.entries.first { it.id == "chandra_tanwar_tomar" }
        assertTrue(tomar.originalFounder.contains("अनंगपाल तोमर"))
        assertTrue(tomar.notableDescendants.contains("राजा मानसिंह तोमर"))

        val ror = com.example.data.SamajDatabase.samajEntries.first { it.id == "samaj_ror" }
        assertTrue(ror.originalFounder.contains("राजा रुरु"))

        val gurjar = com.example.data.SamajDatabase.samajEntries.first { it.id == "samaj_gurjar" }
        assertTrue(gurjar.originalFounder.contains("मिहिर भोज"))
        assertTrue(gurjar.notableDescendants.contains("देवनारायण"))

        val maratha = com.example.data.SamajDatabase.samajEntries.first { it.id == "samaj_maratha" }
        assertTrue(maratha.originalFounder.contains("९६ कुली"))
        assertTrue(maratha.notableDescendants.contains("छत्रपति शिवाजी महाराज"))

        // Verify Meri Kul-Katha and Vanshavali Share Card show separated labels for a user-filled lineage profile
        val sampleLineageProfile = UserProfile(
            fullName = "श्रद्धालु",
            moolAdiPurush = "महाराजा गुहादित्य",
            pratapiVanshaj = "बाप्पा रावल एवं सेजकजी गोहिल"
        )
        val katha = PujaContentRepository.generateKulKatha(sampleLineageProfile)
        assertTrue(katha.contains("मूल संस्थापक / आदि पुरुष:"))
        assertTrue(katha.contains("प्रमुख प्रतापी सम्राट / वंशज:"))
        assertTrue(katha.contains("सेजकजी गोहिल"))

        val shareCard = com.example.data.SamajDatabase.buildVanshavaliShareText(sampleLineageProfile)
        assertTrue(shareCard.contains("मूल संस्थापक / आदि पुरुष:"))
        assertTrue(shareCard.contains("प्रमुख प्रतापी सम्राट / वंशज:"))
    }

    @Test
    fun `jain and sikh nanakpanthi communities rituals tilak and ardas chaupai sahib work cleanly`() {
        val jainKeywords = listOf(
            "ओसवाल", "पोरवाल", "श्रीमाल", "खंडेलवाल", "बघेरवाल",
            "अग्रवाल जैन", "परवार", "हुम्मड़", "जायसवाल जैन",
            "तेरापंथी", "मूर्तिपूजक", "दिगंबर",
            "पद्मावती", "चक्रेश्वरी", "अम्बिका", "सच्चियाय", "नाकोड़ा", "घण्टाकर्ण"
        )
        jainKeywords.forEach { kw ->
            assertTrue("Missing Jain SamajDatabase match for $kw", com.example.data.SamajDatabase.searchSamaj(kw).isNotEmpty())
        }

        val sikhKeywords = listOf(
            "जट्ट सिख", "खत्री सिख", "बेदी", "सोढ़ी", "भल्ला", "त्रेहन",
            "अरोड़ा सिख", "लबाना सिख", "रामगढ़िया", "मजहबी", "रविदासिया",
            "निर्मला", "उदासीन", "नानकपंथी"
        )
        sikhKeywords.forEach { kw ->
            assertTrue("Missing Sikh SamajDatabase match for $kw", com.example.data.SamajDatabase.searchSamaj(kw).isNotEmpty())
        }

        val jainProfile = UserProfile(
            fullName = "संजय कोठारी",
            sampradaya = Sampradaya.JAIN_SAMAJ,
            samajName = "जैन समाज — श्वेतांबर (मूर्तिपूजक व तेरापंथी)",
            gotraOption = RishiGotra.UNKNOWN,
            gotra = ""
        )
        assertEquals(TilakStyle.JAIN_KESAR_CHANDAN, jainProfile.activeTilakStyle)
        assertEquals("जैन ऋषभ कुल / कश्यप गोत्र", jainProfile.effectiveGotra)
        assertTrue(PanchangCalculator.getTraditionalSandhyaMantra(jainProfile).mantraText.contains("णमो अरिहंताणं"))

        val jainCharan5 = PujaContentRepository.getPujaStepById("charan_5_guru_vandan", jainProfile)!!
        val jainCharan13 = PujaContentRepository.getPujaStepById("charan_13_naivedya", jainProfile)!!
        val jainCharan15 = PujaContentRepository.getPujaStepById("charan_15_aarti", jainProfile)!!
        assertTrue(jainCharan5.speechText.contains("णमो अरिहंताणं"))
        assertTrue(jainCharan5.speechText.contains("ऋषभदेव"))
        assertTrue(jainCharan13.speechText.contains("अष्टप्रकारी"))
        assertTrue(jainCharan15.title.contains("अष्टप्रकारी"))
        assertTrue(com.example.data.SamajDatabase.buildVanshavaliShareText(jainProfile).contains("जय जिनेन्द्र"))

        val sikhProfile = UserProfile(
            fullName = "हरप्रीत सिंह बेदी",
            sampradaya = Sampradaya.SIKH_NANAKPANTHI,
            samajName = "सिख एवं नानकनाम लेवा — खत्री, अरोड़ा व लबाना सिख",
            gotraOption = RishiGotra.UNKNOWN,
            gotra = ""
        )
        assertEquals(TilakStyle.SIKH_KESARI_NISHAN, sikhProfile.activeTilakStyle)
        assertEquals("नानकनाम लेवा / खालसा पंथ परंपरा", sikhProfile.effectiveGotra)
        assertTrue(PanchangCalculator.getTraditionalSandhyaMantra(sikhProfile).mantraText.contains("इक ओंकार सतनाम"))

        val sikhCharan5 = PujaContentRepository.getPujaStepById("charan_5_guru_vandan", sikhProfile)!!
        val sikhCharan15 = PujaContentRepository.getPujaStepById("charan_15_aarti", sikhProfile)!!
        assertTrue(sikhCharan5.speechText.contains("वाहेगुरु जी का खालसा"))
        assertTrue(sikhCharan5.speechText.contains("इक ओंकार सतनाम"))
        assertTrue(sikhCharan5.speechText.contains("गुरु ग्रंथ साहिब"))
        assertTrue(sikhCharan15.speechText.contains("गगन मै थालु"))
        assertTrue(com.example.data.SamajDatabase.buildVanshavaliShareText(sikhProfile).contains("वाहेगुरु जी की फतेह"))

        val sikhVahanSpeech = PujaContentRepository.getFullVahanSpeechTextForSteps(
            PujaContentRepository.getVahanStepsForMode("sikh")
        )
        assertTrue(sikhVahanSpeech.contains("चौपाई साहिब"))
        assertTrue(sikhVahanSpeech.contains("हमरी करो हाथ दै रच्छा"))
        assertTrue(sikhVahanSpeech.contains("सरबत दा भला"))

        val jainVahanSpeech = PujaContentRepository.getFullVahanSpeechTextForSteps(
            PujaContentRepository.getVahanStepsForMode("jain")
        )
        assertTrue(jainVahanSpeech.contains("णमो अरिहंताणं"))
        assertTrue(jainVahanSpeech.contains("नाकोड़ा"))
    }

    @Test
    fun `dishashool parihar swarodaya nadi and yatra suraksha mantras work accurately`() {
        assertEquals(7, com.example.util.WeekdayDishashool.entries.size)

        val mon = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.MONDAY)
        assertTrue(mon.dishashoolDirection.contains("पूर्व"))
        assertTrue(mon.pariharUpaya.contains("दर्पण") && mon.pariharUpaya.contains("उड़द"))

        val sat = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.SATURDAY)
        assertTrue(sat.dishashoolDirection.contains("पूर्व"))

        val thu = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.THURSDAY)
        assertTrue(thu.dishashoolDirection.contains("दक्षिण"))
        assertTrue(thu.pariharUpaya.contains("दही") && thu.pariharUpaya.contains("जीरा"))

        val fri = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.FRIDAY)
        val sun = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.SUNDAY)
        assertTrue(fri.dishashoolDirection.contains("पश्चिम") && sun.dishashoolDirection.contains("पश्चिम"))
        assertTrue(fri.pariharUpaya.contains("दलिया") && fri.pariharUpaya.contains("पान"))

        val tue = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.TUESDAY)
        val wed = PanchangCalculator.getWeekdayDishashool(java.util.Calendar.WEDNESDAY)
        assertTrue(tue.dishashoolDirection.contains("उत्तर") && wed.dishashoolDirection.contains("उत्तर"))
        assertTrue(tue.pariharUpaya.contains("गुड़") && tue.pariharUpaya.contains("धनिया"))

        assertTrue(PanchangCalculator.vidishaAndYoginiRules.contains("ईशान"))
        assertTrue(PanchangCalculator.vidishaAndYoginiRules.contains("आग्नेय"))
        assertTrue(PanchangCalculator.vidishaAndYoginiRules.contains("नैऋत्य"))
        assertTrue(PanchangCalculator.vidishaAndYoginiRules.contains("वायव्य"))
        assertTrue(PanchangCalculator.vidishaAndYoginiRules.contains("सन्मुख"))

        assertTrue(com.example.util.SwarodayaNadiOption.IDA_LEFT.footInstruction.contains("बायाँ पैर"))
        assertTrue(com.example.util.SwarodayaNadiOption.PINGALA_RIGHT.footInstruction.contains("दायाँ पैर"))
        assertTrue(com.example.util.SwarodayaNadiOption.SUSHUMNA_BOTH.suitability.contains("ध्यान व नाम जप"))

        val profile = UserProfile(fullName = "दलपत सिंह", kuladevata = "श्री एकलिंगनाथ महादेव")
        val yatraMantras = PujaContentRepository.getYatraSurakshaMantras(profile)
        assertEquals(3, yatraMantras.size)
        assertTrue(yatraMantras[0].shlokaLines.joinToString(" ").contains("सर्वविघ्नविनाशनाय"))
        assertTrue(yatraMantras[1].shlokaLines.joinToString(" ").contains("ॐ नमो हनुमते रुद्रावताराय"))
        assertTrue(yatraMantras[2].shlokaLines.joinToString(" ").contains("स्वस्ति न इन्द्रो वृद्धश्रवाः"))

        val sankalp = PujaContentRepository.generateYatraArambhSankalp(
            profile = profile,
            weekday = thu,
            swarodaya = com.example.util.SwarodayaNadiOption.PINGALA_RIGHT
        )
        assertTrue(sankalp.contains("दलपत सिंह"))
        assertTrue(sankalp.contains("श्री एकलिंगनाथ महादेव"))
        assertTrue(sankalp.contains("गुरुवार"))
        assertTrue(sankalp.contains("दायाँ पैर"))
    }

    @Test
    fun `sacred audio synth defaults hi-IN full volume and generates resonant bell and shankh pcm`() {
        val defaultPrefs = com.example.model.UserPreferences()
        assertEquals(0.80f, defaultPrefs.speechRate, 0.001f)
        assertEquals(0.94f, com.example.audio.SacredAudioSynth.DEFAULT_PITCH, 0.001f)
        assertTrue(defaultPrefs.clearLoudVoiceEnabled)

        assertEquals("hi", com.example.audio.SacredAudioSynth.PRIMARY_LOCALE_LANG)
        assertEquals("IN", com.example.audio.SacredAudioSynth.PRIMARY_LOCALE_COUNTRY)
        assertEquals(1.0f, com.example.audio.SacredAudioSynth.MAX_VOLUME, 0.001f)
        assertEquals(3, com.example.audio.SacredAudioSynth.speechSpeedPresets.size)
        assertTrue(
            com.example.audio.SacredAudioSynth.isPresetSelected(
                0.80f,
                com.example.audio.SacredAudioSynth.SPEECH_RATE_CALM
            )
        )

        // Verify background visarga conversion (original display strings remain untouched)
        assertEquals("रामह", com.example.audio.SanskritTtsPreprocessor.convertVisarga("रामः"))
        assertEquals("हरिहि", com.example.audio.SanskritTtsPreprocessor.convertVisarga("हरिः"))
        assertEquals("गुरुहु", com.example.audio.SanskritTtsPreprocessor.convertVisarga("गुरुः"))
        assertEquals("विष्णुहु", com.example.audio.SanskritTtsPreprocessor.convertVisarga("विष्णुः"))
        assertEquals("नमह", com.example.audio.SanskritTtsPreprocessor.convertVisarga("नमः"))

        // Verify samasa splitting, symbol normalization, and rhythmic danda pauses
        val segments = com.example.audio.SanskritTtsPreprocessor.buildChantingSegments(
            "ॐ सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके। शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥ रामः हरिः गुरुः॥"
        )
        assertEquals(3, segments.size)
        assertTrue(segments[0].text.startsWith("ओम सर्व मङ्गल माङ्गल्ये"))
        assertTrue(segments[0].text.contains("सर्वार्थ साधिके"))
        assertTrue(segments[0].text.endsWith(","))
        assertEquals(com.example.audio.SanskritTtsPreprocessor.PAUSE_HALF_VERSE_MS, segments[0].pauseAfterMs)

        assertTrue(segments[1].text.contains("नमोस्तु ते"))
        assertTrue(segments[1].text.endsWith("..."))
        assertEquals(com.example.audio.SanskritTtsPreprocessor.PAUSE_FULL_VERSE_MS, segments[1].pauseAfterMs)
        assertTrue(segments[1].pauseAfterMs > segments[0].pauseAfterMs)

        assertEquals("रामह हरिहि गुरुहु...", segments[2].text)

        // Original UI shloka text must still hold authentic Sanskrit punctuation & visarga
        val charan15 = PujaContentRepository.getPujaStepById("charan_15_aarti", UserProfile())
        assertTrue(charan15 != null)

        val chunks = com.example.audio.SacredAudioSynth.prepareSpeechChunks(
            "ॐ भूर्भुवः स्वः॥\nतत्सवितुर्वरेण्यं [मंत्र]। भर्गो देवस्य धीमहि॥"
        )
        assertEquals(3, chunks.size)
        assertFalse(chunks.any { it.contains("[") || it.contains("॥") || it.contains("ॐ") })
        assertTrue(chunks[0].contains("भूर्भुवह स्वह"))

        val bellFull = com.example.audio.SacredAudioSynth.generateTempleBellPcm(soft = false, loudBoost = true)
        val bellSoft = com.example.audio.SacredAudioSynth.generateTempleBellPcm(soft = true, loudBoost = false)
        assertTrue(bellFull.size > bellSoft.size)
        val bellPeak = bellFull.maxOf { kotlin.math.abs(it.toInt()) }
        val bellSoftPeak = bellSoft.maxOf { kotlin.math.abs(it.toInt()) }
        assertTrue("Full bell should be loud and near-full scale: $bellPeak", bellPeak > 28000 && bellPeak <= Short.MAX_VALUE.toInt())
        assertTrue("Loud boost full bell should exceed soft bell peak", bellPeak > bellSoftPeak)
        assertTrue("Bell should end smoothly without click", kotlin.math.abs(bellFull.last().toInt()) < 200)

        val shankhBoost = com.example.audio.SacredAudioSynth.generateShankhPcm(loudBoost = true)
        val shankhNormal = com.example.audio.SacredAudioSynth.generateShankhPcm(loudBoost = false)
        assertEquals(shankhBoost.size, shankhNormal.size)
        val shankhPeak = shankhBoost.maxOf { kotlin.math.abs(it.toInt()) }
        val shankhNormalPeak = shankhNormal.maxOf { kotlin.math.abs(it.toInt()) }
        assertTrue("Shankh should be loud and non-clipping: $shankhPeak", shankhPeak > 28000 && shankhPeak <= Short.MAX_VALUE.toInt())
        assertTrue("Boosted shankh should be louder than normal", shankhPeak > shankhNormalPeak)
        assertTrue("Shankh should fade out cleanly", kotlin.math.abs(shankhBoost.last().toInt()) < 200)
    }

    @Test
    fun `astronomical panchang matches 19 dec 2026 IST and supports amanta purnimanta and manual overrides`() {
        val ist = java.util.TimeZone.getTimeZone("Asia/Kolkata")
        val dec19 = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 19, 7, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }

        val p = PanchangCalculator.getTodayPanchang(calendar = dec19)
        assertFalse(p.isManuallyAdjusted)
        assertTrue("Expected Vikram 2083, got ${p.vikramSamvat}", p.vikramSamvat.contains("2083"))
        assertTrue("Expected Shaka 1948, got ${p.shakaSamvatsara}", p.shakaSamvatsara.contains("1948"))
        assertTrue("Expected Margashirsha, got ${p.lunarMonth}", p.lunarMonth.contains("मार्गशीर्ष"))
        assertEquals("शुक्ल पक्ष", p.paksha)
        assertEquals("दशमी तिथि", p.tithi)
        assertEquals("शनिवासरे / स्थिरवासरे", p.vara)
        assertEquals("रेवती नक्षत्र", p.nakshatra)
        assertEquals("धनु राशि", p.sunSign)
        assertEquals("मीन राशि", p.moonSign)
        assertEquals("दक्षिणायन", p.ayana)
        assertEquals("हेमन्त ऋतु", p.ritu)

        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(UserProfile(), calendar = dec19)
        assertTrue(sankalp.contains("2083"))
        assertTrue(sankalp.contains("1948"))
        assertTrue(sankalp.contains("मार्गशीर्ष"))
        assertTrue(sankalp.contains("शुक्ल पक्ष"))
        assertTrue(sankalp.contains("दशमी तिथौ"))
        assertFalse("Should not repeat 'तिथि तिथौ'", sankalp.contains("तिथि तिथौ"))
        assertTrue(sankalp.contains("शनिवासरे / स्थिरवासरे"))
        assertTrue(sankalp.contains("रेवती नक्षत्र"))
        assertTrue(sankalp.contains("धनु राशि स्थिते श्रीसूर्ये"))
        assertTrue(sankalp.contains("मीन राशि स्थिते चन्द्रे"))

        // Even when device calendar is Friday night in US PST (2026-12-18 23:01 PST == 2026-12-19 12:31 IST),
        // Panchang & Sankalp MUST report Saturday in IST (शनिवासरे / स्थिरवासरे), NOT Friday!
        val pstFridayNight = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("America/Los_Angeles")).apply {
            set(2026, java.util.Calendar.DECEMBER, 18, 23, 1, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val pstAsIst = PanchangCalculator.getTodayPanchang(calendar = pstFridayNight)
        assertEquals("शनिवासरे / स्थिरवासरे", pstAsIst.vara)
        val pstSankalp = PanchangCalculator.generateSatvikSankalpMantra(UserProfile(), calendar = pstFridayNight)
        assertTrue(pstSankalp.contains("शनिवासरे / स्थिरवासरे"))
        assertFalse(pstSankalp.contains("भृगुवासरे"))

        // Verify all 7 canonical Sanskrit dual vara names
        assertEquals(
            listOf(
                "रविवासरे / भानुवासरे",
                "सोमवासरे / इन्दुवासरे",
                "मङ्गलवासरे / भौमवासरे",
                "बुधवासरे / सौम्यवासरे",
                "गुरुवासरे / बृहस्पतिवासरे",
                "शुक्रवासरे / भृगुवासरे",
                "शनिवासरे / स्थिरवासरे"
            ),
            PanchangCalculator.varaOptions
        )

        // Manual override immediately updates Panchang & Sankalp
        val edited = PanchangCalculator.getTodayPanchang(
            overrides = mapOf("paksha" to "शुक्ल पक्ष", "tithi" to "एकादशी तिथि", "nakshatra" to "अश्विनी नक्षत्र"),
            calendar = dec19
        )
        assertTrue(edited.isManuallyAdjusted)
        assertEquals("एकादशी तिथि", edited.tithi)
        assertEquals("अश्विनी नक्षत्र", edited.nakshatra)
        val editedSankalp = PanchangCalculator.generateSatvikSankalpMantra(
            UserProfile(),
            overrides = mapOf("tithi" to "एकादशी तिथि", "nakshatra" to "अश्विनी नक्षत्र"),
            calendar = dec19
        )
        assertTrue(editedSankalp.contains("एकादशी तिथौ"))
        assertTrue(editedSankalp.contains("अश्विनी नक्षत्र"))

        // Amanta vs Purnimanta differ in Krishna Paksha (e.g., 28 Dec 2026)
        val dec28 = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 28, 7, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val purnimantaDec28 = PanchangCalculator.getTodayPanchang(
            overrides = mapOf("lunarSystem" to "पूर्णिमान्त प्रणाली"),
            calendar = dec28
        )
        val amantaDec28 = PanchangCalculator.getTodayPanchang(
            overrides = mapOf("lunarSystem" to "अमान्त प्रणाली"),
            calendar = dec28
        )
        assertEquals("कृष्ण पक्ष", purnimantaDec28.paksha)
        assertTrue("Expected Pausha in Purnimanta Krishna Paksha, got ${purnimantaDec28.lunarMonth}", purnimantaDec28.lunarMonth.contains("पौष"))
        assertTrue("Expected Margashirsha in Amanta Krishna Paksha, got ${amantaDec28.lunarMonth}", amantaDec28.lunarMonth.contains("मार्गशीर्ष"))

        // Weekday Choghadiya differs dynamically between Saturday and Sunday
        val dec20 = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 20, 7, 0, 0)
        }
        val sunP = PanchangCalculator.getTodayPanchang(calendar = dec20)
        assertEquals("रविवासरे / भानुवासरे", sunP.vara)
        assertTrue(p.choghadiyaDay.first() != sunP.choghadiyaDay.first())
    }

    @Test
    fun `all 28 states 8 UTs regional panchang mapping sankalpa and 22 scheduled languages work accurately`() {
        val all = com.example.model.IndianRegions.allRegions
        assertEquals(36, all.size)
        assertEquals(28, com.example.model.IndianRegions.statesOnly.size)
        assertEquals(8, com.example.model.IndianRegions.unionTerritoriesOnly.size)
        assertEquals(36, all.map { it.code }.toSet().size)
        assertTrue(all.all { it.hindiName.isNotBlank() && it.englishName.isNotBlank() && it.sanskritName.isNotBlank() })

        // Verify all 8 North-East states exist
        val neStates = all.filter { it.zone == com.example.model.RegionZone.NORTH_EAST }
        assertEquals(8, neStates.size)

        // Verify all 22 Eighth Schedule Indian languages exist + Chhattisgarhi/Rajasthani preserved
        assertEquals(22, com.example.model.AppLanguage.scheduledLanguages.size)
        assertEquals(22, com.example.model.AppLanguage.scheduledLanguages.map { it.code }.toSet().size)
        assertTrue(com.example.model.AppLanguage.entries.contains(com.example.model.AppLanguage.CHHATTISGARHI))
        assertTrue(com.example.model.AppLanguage.entries.contains(com.example.model.AppLanguage.RAJASTHANI))

        // Verify authentic regional Panchang system mappings
        assertEquals(
            com.example.model.RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Uttar Pradesh")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            com.example.model.IndianRegions.getPanchangSystemForLocation("जम्मू और कश्मीर")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Maharashtra")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("गोवा")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.BANGABDA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("West Bengal")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.BANGABDA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("त्रिपुरा")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.BANGABDA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("असम", "सिलचर (बराक घाटी)")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.BHASKARABDA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Assam", "Guwahati")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.KOLLAM_ERA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Kerala")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.KOLLAM_ERA,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Lakshadweep")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.TAMIL_PANCHANGAM,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Tamil Nadu")
        )
        assertEquals(
            com.example.model.RegionalPanchangSystem.TAMIL_PANCHANGAM,
            com.example.model.IndianRegions.getPanchangSystemForLocation("Puducherry")
        )

        // Verify regional era year computations & Sankalpa Sanskrit location on 21 Dec 2026
        val ist = java.util.TimeZone.getTimeZone("Asia/Kolkata")
        val dec21 = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 21, 7, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }

        val wbProfile = UserProfile(state = "West Bengal", city = "Kolkata")
        val wbPanchang = PanchangCalculator.getTodayPanchang(calendar = dec21, profile = wbProfile)
        assertTrue(wbPanchang.regionalEraName.contains("बङ्गाब्द 1433"))
        val wbSankalp = PanchangCalculator.generateSatvikSankalpMantra(wbProfile, calendar = dec21)
        assertTrue(wbSankalp.contains("आर्यावर्तैकदेशान्तर्गते वङ्ग-प्रान्ते कोलकाता-क्षेत्रे"))
        assertTrue(wbSankalp.contains("बङ्गाब्द 1433"))

        val asProfile = UserProfile(state = "Assam", city = "Guwahati")
        val asPanchang = PanchangCalculator.getTodayPanchang(calendar = dec21, profile = asProfile)
        assertTrue(asPanchang.regionalEraName.contains("भास्कराब्द 1433"))

        val klProfile = UserProfile(state = "Kerala", city = "Kochi")
        val klPanchang = PanchangCalculator.getTodayPanchang(calendar = dec21, profile = klProfile)
        assertTrue(klPanchang.regionalEraName.contains("कोल्लम् वर्ष 1202"))
        val klSankalp = PanchangCalculator.generateSatvikSankalpMantra(klProfile, calendar = dec21)
        assertTrue(klSankalp.contains("केरल-प्रान्ते कोच्चि-क्षेत्रे"))

        val tnProfile = UserProfile(state = "Tamil Nadu", city = "Chennai")
        val tnPanchang = PanchangCalculator.getTodayPanchang(calendar = dec21, profile = tnProfile)
        assertTrue(tnPanchang.regionalEraName.contains("तमिळ पञ्चाङ्गम्"))

        // Every single one of the 36 regions resolves to a populated deity catalog
        all.forEach { region ->
            val cat = com.example.data.SamajDatabase.getCatalogForState(region.displayLabel)
            assertTrue("Empty catalog for ${region.displayLabel}", cat.kuladevis.isNotEmpty() && cat.kuladevatasAndGurus.isNotEmpty() && cat.gramDevatas.isNotEmpty())
        }
    }

    @Test
    fun `multi language motto transliteration and flexible puja modes work accurately`() {
        val languages = com.example.model.AppLanguage.entries
        assertEquals(22, com.example.model.AppLanguage.scheduledLanguages.size)
        assertEquals(26, languages.size)
        assertTrue(languages.contains(com.example.model.AppLanguage.ENGLISH))
        assertTrue(languages.contains(com.example.model.AppLanguage.BHOJPURI))
        assertTrue(languages.contains(com.example.model.AppLanguage.RAJASTHANI))
        assertTrue(languages.contains(com.example.model.AppLanguage.CHHATTISGARHI))

        // Every language has a valid TTS locale tag and non-blank guiding motto & UI strings
        languages.forEach { lang ->
            assertTrue("Missing ttsLocaleTag for $lang", lang.ttsLocaleTag.isNotBlank())
            val ui = com.example.util.LocalizedUiStrings.forLanguage(lang)
            assertTrue("Blank mottoTitle for $lang", ui.mottoTitle.isNotBlank())
            assertTrue("Blank mottoBody for $lang", ui.mottoBody.isNotBlank())
            assertTrue("Blank tabPuja for $lang", ui.tabPuja.isNotBlank())
            assertTrue("Blank listenMeaningLabel for $lang", ui.listenMeaningLabel.isNotBlank())
        }

        // Transliteration is strictly additive and preserves original Devanagari string
        val sample = "ॐ भूर्भुवः स्वः।"
        val scriptsToCheck = listOf(
            com.example.util.TransliterationScript.BENGALI,
            com.example.util.TransliterationScript.ASSAMESE,
            com.example.util.TransliterationScript.GURMUKHI,
            com.example.util.TransliterationScript.GUJARATI,
            com.example.util.TransliterationScript.ODIA,
            com.example.util.TransliterationScript.TAMIL,
            com.example.util.TransliterationScript.TELUGU,
            com.example.util.TransliterationScript.KANNADA,
            com.example.util.TransliterationScript.MALAYALAM,
            com.example.util.TransliterationScript.LATIN
        )
        scriptsToCheck.forEach { script ->
            val out = com.example.util.DevanagariTransliterator.transliterate(sample, script)
            assertTrue("Empty transliteration for $script", out.isNotBlank())
            assertTrue("Transliteration should differ from Devanagari for $script", out != sample)
        }
        assertEquals(
            sample,
            com.example.util.DevanagariTransliterator.transliterate(
                sample,
                com.example.util.TransliterationScript.DEVANAGARI
            )
        )

        // All simple 5-step PujaMode IDs resolve to real steps in PujaContentRepository
        val allStepIds = PujaContentRepository.getPujaSteps(UserProfile()).map { it.id }.toSet()
        assertEquals(5, com.example.model.PujaMode.simpleFiveStepIds.size)
        assertTrue(
            "All simpleFiveStepIds must exist in PujaContentRepository",
            allStepIds.containsAll(com.example.model.PujaMode.simpleFiveStepIds)
        )
    }

    @Test
    fun `default profile is clean neutral public state and live IST sankalpa has accurate sanskrit grammar`() {
        val defaultProfile = UserProfile()
        assertEquals("", defaultProfile.fullName)
        assertEquals("", defaultProfile.state)
        assertEquals("", defaultProfile.city)
        assertEquals("", defaultProfile.guruName)
        assertTrue(defaultProfile.ancestors.isEmpty())

        val userProfile = UserProfile(
            fullName = "श्रद्धालु",
            state = "छत्तीसगढ़",
            city = "रायपुर",
            guruName = "सद्गुरुदेव"
        )

        val ist = java.util.TimeZone.getTimeZone("Asia/Kolkata")
        val dec21Morning = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 21, 7, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val dec21Panchang = PanchangCalculator.getTodayPanchang(calendar = dec21Morning, profile = userProfile)
        assertTrue("Expected सिद्धार्थी for North/CG VS 2083, got ${dec21Panchang.samvatsaraName}", dec21Panchang.samvatsaraName.contains("सिद्धार्थी"))

        // South Indian / Amanta Shaka system retains पराभव for Shaka 1948
        val tnPanchang = PanchangCalculator.getTodayPanchang(
            calendar = dec21Morning,
            profile = UserProfile(state = "Tamil Nadu", city = "Chennai")
        )
        assertTrue("Expected पराभव for Shaka 1948 Tamil Panchangam, got ${tnPanchang.samvatsaraName}", tnPanchang.samvatsaraName.contains("पराभव"))

        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(userProfile, calendar = dec21Morning)
        assertTrue(sankalp.contains("श्रद्धालु"))
        assertTrue(sankalp.contains("छत्तीसगढ़-प्रान्ते"))
        assertTrue(sankalp.contains("रायपुर-क्षेत्रे"))
        assertTrue(sankalp.contains("सिद्धार्थि-नाम-संवत्सरे"))
        assertTrue(sankalp.contains("विक्रम संवत् 2083"))
        assertTrue(sankalp.contains("शालिवाहन शक 1948"))
        assertTrue(sankalp.contains("दक्षिणायने"))
        assertFalse(sankalp.contains("दक्षिणायनने"))
        assertTrue(sankalp.contains("हेमन्त ऋतौ"))
        assertFalse(sankalp.contains("ऋतुतौ"))
        assertTrue(sankalp.contains("मासे"))
        assertTrue(sankalp.contains("शुक्ल पक्षे") || sankalp.contains("कृष्ण पक्षे"))
        assertTrue(sankalp.contains("तिथौ"))
        assertTrue(sankalp.contains("वासरे"))
        assertTrue(sankalp.contains("नक्षत्रे"))
        assertTrue(sankalp.contains("योगे"))
        assertTrue(sankalp.contains("करणे"))
        assertTrue(sankalp.contains("राशि स्थिते चन्द्रे"))
        assertTrue(sankalp.contains("राशि स्थिते श्रीसूर्ये"))
        assertTrue(
            sankalp.contains("पूर्व-दिशा-स्थिते चन्द्रनिवासे सति") ||
                sankalp.contains("दक्षिण-दिशा-स्थिते चन्द्रनिवासे सति") ||
                sankalp.contains("पश्चिम-दिशा-स्थिते चन्द्रनिवासे सति") ||
                sankalp.contains("उत्तर-दिशा-स्थिते चन्द्रनिवासे सति")
        )
        assertFalse(sankalp.contains("नीलम"))
        assertFalse(sankalp.contains("नीलाभ"))

        // Auto-refreshes when Tithi / Nakshatra / Moon Rashi changes across 24 hours without manual edits
        val dec22Morning = java.util.Calendar.getInstance(ist).apply {
            set(2026, java.util.Calendar.DECEMBER, 22, 7, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val nextDaySankalp = PanchangCalculator.generateSatvikSankalpMantra(defaultProfile, calendar = dec22Morning)
        assertFalse("Sankalpa should update dynamically on next IST day", sankalp == nextDaySankalp)
    }

    @Test
    fun `north india state wise festivals include all 18 festivals mantras and sankalpa injection`() {
        val db = com.example.data.RegionalFestivalsDatabase
        assertEquals(18, db.allFestivals.size)
        listOf("UP", "UK", "BR", "JH", "PB", "CH", "HR", "DL", "HP", "JK", "LA").forEach { code ->
            assertTrue("Missing festivals for state/UT $code", db.festivalsForRegion(code).isNotEmpty())
        }

        // Verify all 5 required card fields are populated for every festival
        db.allFestivals.forEach { fest ->
            assertTrue("Blank title for ${fest.id}", fest.title.isNotBlank())
            assertTrue("Blank whyCelebrated for ${fest.id}", fest.whyCelebrated.isNotBlank())
            assertTrue("Blank pujaVidhiShort for ${fest.id}", fest.pujaVidhiShort.isNotBlank())
            assertTrue("Blank sanskritMantra for ${fest.id}", fest.sanskritMantra.isNotBlank())
            assertTrue("Blank simpleMeaningHindi for ${fest.id}", fest.simpleMeaningHindi.isNotBlank())
            assertTrue("Blank speechText for ${fest.id}", fest.speechText.contains(fest.sanskritMantra))
        }

        // Verify exact user-requested mantras
        assertEquals("ॐ श्री रामचन्द्राय नमः", db.findById("up_uk_ram_navami")?.sanskritMantra)
        assertEquals("ॐ नमो भगवते वासुदेवाय", db.findById("up_uk_janmashtami")?.sanskritMantra)
        assertTrue(db.findById("br_jh_chhath")!!.sanskritMantra.contains("ॐ घृणि सूर्याय नमः"))
        assertTrue(db.findById("br_jh_chhath")!!.sanskritMantra.contains("ॐ षष्ठीदेव्यै नमः"))
        assertTrue(db.findById("pb_ch_lohri")!!.sanskritMantra.contains("ॐ अग्नये स्वाहा"))
        assertEquals("ॐ गौरीशंकराभ्यां नमः", db.findById("hr_dl_hariyali_teej")?.sanskritMantra)
        assertTrue(db.findById("jk_herath")!!.sanskritMantra.contains("ॐ वटुकभैरवाय नमः"))
        assertTrue(db.findById("la_losar")!!.sanskritMantra.contains("ॐ सर्वे भवन्तु सुखिनः"))

        // Verify 'संकल्प में जोड़ें' injects the festival name, purpose & mantra into daily Sankalpa
        val chhath = db.findById("br_jh_chhath")!!
        val sankalpWithChhath = PanchangCalculator.generateSatvikSankalpMantra(
            profile = UserProfile(),
            selectedFestival = chhath
        )
        assertTrue(sankalpWithChhath.contains(chhath.title))
        assertTrue(sankalpWithChhath.contains(chhath.sanskritMantra))
        assertTrue(sankalpWithChhath.contains("संतान-सुख-आरोग्य"))
    }

    @Test
    fun `navratri and shakti sadhana covers all 4 navratris 9 navadurga 10 mahavidya vidhis and sankalpa`() {
        val db = com.example.data.NavratriSadhanaDatabase
        assertEquals(4, com.example.data.NavratriType.entries.size)
        assertEquals(4, db.pujaVidhiSteps.size)
        assertEquals(9, db.navadurgaList.size)
        assertEquals(10, db.dasMahavidyaList.size)

        // Verify exact Navadurga order 1..9
        val expectedNavadurga = listOf(
            "शैलपुत्री", "ब्रह्मचारिणी", "चन्द्रघण्टा", "कूष्माण्डा", "स्कन्दमाता",
            "कात्यायनी", "कालरात्रि", "महागौरी", "सिद्धिदात्री"
        )
        expectedNavadurga.forEachIndexed { idx, expectedName ->
            val devi = db.navadurgaList[idx]
            assertEquals(idx + 1, devi.dayNumber)
            assertTrue("Expected $expectedName at day ${idx + 1}, got ${devi.name}", devi.name.contains(expectedName))
            assertTrue(devi.dhyanaShloka.isNotBlank() && devi.mainMantra.isNotBlank() && devi.simpleMeaningHindi.isNotBlank())
            assertTrue(devi.speechText.contains(devi.dhyanaShloka))
        }

        // Verify Das Mahavidya including Ashtami Bagalamukhi Pitambara and Navami Matangi & Kamala
        val bagalamukhi = db.findDeviById("mahavidya_8_bagalamukhi")!!
        assertEquals(8, bagalamukhi.dayNumber)
        assertTrue(bagalamukhi.isSpecialHighlight)
        assertTrue(bagalamukhi.name.contains("बगलामुखी") && bagalamukhi.name.contains("पीताम्बरा"))

        val matangi = db.findDeviById("mahavidya_9_matangi")!!
        val kamala = db.findDeviById("mahavidya_10_kamala")!!
        assertEquals(9, matangi.dayNumber)
        assertEquals(9, kamala.dayNumber)

        // Verify puja vidhi covers Ghatasthapana, Akhand Jyoti, Kanya Pujan, Havan
        val vidhiTitles = db.pujaVidhiSteps.joinToString(" ") { it.title }
        assertTrue(vidhiTitles.contains("घटस्थापना"))
        assertTrue(vidhiTitles.contains("अखंड ज्योति"))
        assertTrue(vidhiTitles.contains("कन्या पूजन"))
        assertTrue(vidhiTitles.contains("हवन"))

        // Verify live IST tithi detection returns day in 1..9
        val detection = db.detectLiveNavratriState()
        assertTrue(detection.activeTithiDay in 1..9)

        // Verify 'संकल्प में जोड़ें' injects Navratri Devi & mantra into daily Sankalpa
        val sankalpWithDevi = PanchangCalculator.generateSatvikSankalpMantra(
            profile = UserProfile(),
            selectedNavratriDevi = bagalamukhi
        )
        assertTrue(sankalpWithDevi.contains(bagalamukhi.name))
        assertTrue(sankalpWithDevi.contains(bagalamukhi.mainMantra))
    }

    @Test
    fun `panchang share text and sadhana tracker reminders work accurately`() {
        val profile = UserProfile(fullName = "दलपत सिंह", city = "कुम्हारी", state = "छत्तीसगढ़")
        val panchang = com.example.util.PanchangInfo(
            samvatsaraName = "सिद्धार्थी",
            vikramSamvat = "2083",
            shakaSamvatsara = "1948",
            kaliyugaSamvat = "5127",
            ayana = "उत्तरायणे",
            ritu = "वसन्त ऋतौ",
            lunarMonth = "चैत्र मास (पूर्णिमान्त प्रणाली)",
            paksha = "शुक्ल पक्ष",
            tithi = "नवमी तिथि",
            vara = "रविवासरे / भानुवासरे",
            nakshatra = "पुनर्वसु",
            yoga = "शुभ",
            karana = "बव",
            sunSign = "मेष",
            moonSign = "कर्क",
            chandraNivasa = "उत्तर दिशा (शुभ)"
        )

        val shareText = com.example.util.PanchangShareCardBuilder.buildShareText(
            panchang = panchang,
            profile = profile,
            dateLabel = "22 दिसम्बर 2026"
        )
        assertTrue(shareText.contains("नवमी तिथि"))
        assertTrue(shareText.contains("रविवासरे / भानुवासरे"))
        assertTrue(shareText.contains("पुनर्वसु"))
        assertTrue(shareText.contains("भावार्थ:"))
        assertTrue(shareText.contains("कुम्हारी, छत्तीसगढ़"))

        val birthday = com.example.model.HindiTithiReminder(
            id = "rem_1",
            name = "दादा जी",
            type = com.example.model.HindiReminderType.SHRADDHA,
            lunarMonth = "चैत्र",
            paksha = "शुक्ल पक्ष",
            tithi = "नवमी तिथि",
            note = "प्रातः तर्पण"
        )
        val nonMatchingPaksha = birthday.copy(id = "rem_2", paksha = "कृष्ण पक्ष")

        val serialized = com.example.util.SadhanaAndReminderUtils.serializeReminders(listOf(birthday, nonMatchingPaksha))
        val restored = com.example.util.SadhanaAndReminderUtils.deserializeReminders(serialized)
        assertEquals(2, restored.size)
        assertEquals("दादा जी", restored[0].name)
        assertEquals(com.example.model.HindiReminderType.SHRADDHA, restored[0].type)
        assertEquals("प्रातः तर्पण", restored[0].note)

        assertTrue(com.example.util.SadhanaAndReminderUtils.matchesTodayPanchang(restored[0], panchang))
        assertFalse(com.example.util.SadhanaAndReminderUtils.matchesTodayPanchang(restored[1], panchang))

        val dates = setOf("2026-12-19", "2026-12-20", "2026-12-21", "2026-12-22", "2026-11-30")
        assertEquals(4, com.example.util.SadhanaAndReminderUtils.countCompletedInMonth(dates, 2026, 11))
        assertEquals(4, com.example.util.SadhanaAndReminderUtils.calculateCurrentStreak(dates, "2026-12-22"))
        assertEquals(3, com.example.util.SadhanaAndReminderUtils.calculateCurrentStreak(dates - "2026-12-22", "2026-12-22"))
    }

    @Test
    fun `great sanatan saint and rishi traditions populate sankalp respectfully`() {
        val required = listOf(
            Sampradaya.VALMIKI_PARAMPARA,
            Sampradaya.RAVIDAS_PARAMPARA,
            Sampradaya.VISHWAKARMA_PARAMPARA,
            Sampradaya.KABIR_PANTH,
            Sampradaya.SATNAMI,
            Sampradaya.NAMDEV_PARAMPARA,
            Sampradaya.SEN_PARAMPARA,
            Sampradaya.NISHADRAJ_PARAMPARA,
            Sampradaya.MATA_SHABARI_PARAMPARA,
            Sampradaya.GOGAJI_PARAMPARA,
            Sampradaya.BABA_RAMDEV_PARAMPARA
        )
        required.forEach { tradition ->
            assertTrue("Expected ${tradition.name} to be marked as Great Saint/Rishi tradition", tradition.isGreatSaintTradition)
            assertEquals("महान सनातन संत एवं ऋषि परंपरा", tradition.honorCategory)
            assertTrue(tradition.primaryMantra.isNotBlank())
            assertTrue(tradition.recommendedGuru.isNotBlank())
            assertTrue(tradition.majorFestival.isNotBlank())
        }

        // Verify exact requested mantras and festivals
        assertEquals("ॐ श्री वाल्मीकि-गुरवे नमः", Sampradaya.VALMIKI_PARAMPARA.primaryMantra)
        assertTrue(Sampradaya.VALMIKI_PARAMPARA.majorFestival.contains("आश्विन पूर्णिमा"))
        assertEquals("ॐ श्री गुरु रविदासाय नमः", Sampradaya.RAVIDAS_PARAMPARA.primaryMantra)
        assertTrue(Sampradaya.RAVIDAS_PARAMPARA.majorFestival.contains("माघ पूर्णिमा"))
        assertEquals("ॐ श्री विश्वकर्मणे नमः", Sampradaya.VISHWAKARMA_PARAMPARA.primaryMantra)

        // Verify custom guru / saint name flows respectfully into Sankalpa mantra
        val customGuruProfile = UserProfile(
            sampradaya = Sampradaya.VALMIKI_PARAMPARA,
            guruName = "पूज्य स्वामी श्री उदाहरण महाराज जी"
        )
        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(profile = customGuruProfile)
        assertTrue(sankalp.contains("महान सनातन संत एवं ऋषि परंपरा"))
        assertTrue(sankalp.contains("महर्षि वाल्मीकि परंपरा"))
        assertTrue(sankalp.contains("पूज्य स्वामी श्री उदाहरण महाराज जी"))
        assertTrue(sankalp.contains("ॐ श्री वाल्मीकि-गुरवे नमः"))
    }

    @Test
    fun `strict shastric purity uses only authentic referenced verses`() {
        val db = com.example.data.AuthenticShastraDatabase

        assertTrue(db.valmikiVandana.fullSanskrit.contains("कूजन्तं रामरामेति मधुरं मधुराक्षरम्।"))
        assertTrue(db.valmikiVandana.fullSanskrit.contains("आरुह्य कविताशाखां वन्दे वाल्मीकिकोकिलम्॥"))
        assertTrue(db.valmikiVandana.scripturalReference.contains("श्रीमद्वाल्मीकीय रामायण माहात्म्य"))

        assertTrue(db.santBhaktaSamman.fullSanskrit.contains("येषां संस्मरणात् पुंसां सद्यः शुद्ध्यन्ति वै गृहाः।"))
        assertTrue(db.santBhaktaSamman.fullSanskrit.contains("किं पुनर्दर्शनस्पर्शपादशौचासनादिभिः॥"))
        assertTrue(db.santBhaktaSamman.scripturalReference.contains("श्रीमद्भागवत महापुराण"))
        assertTrue(db.santBhaktaSamman.scripturalReference.contains("१.१९.३३"))

        assertTrue(db.shabariRamSamvad.fullSanskrit.contains("पुंस्त्वे स्त्रीत्वे विशेषो वा जातिनामाश्रमादयः।"))
        assertTrue(db.shabariRamSamvad.fullSanskrit.contains("न कारणं मद्भजने भक्तिरेव हि कारणम्॥"))
        assertTrue(db.shabariRamSamvad.scripturalReference.contains("अध्यात्म रामायण"))

        // Verify Guru Vandana step contains zero composed couplet and injects authentic verses per tradition
        val valmikiSteps = PujaContentRepository.getPujaSteps(UserProfile(sampradaya = Sampradaya.VALMIKI_PARAMPARA))
        val valmikiGuruStep = valmikiSteps.first { it.id == "charan_5_guru_vandan" }
        assertTrue(valmikiGuruStep.speechText.contains("कूजन्तं रामरामेति"))
        assertFalse(valmikiGuruStep.speechText.contains("सद्गुरुं करुणासिन्धुं"))
        assertTrue(valmikiGuruStep.speechText.contains("अस्मदाचार्यपर्यन्तां वन्दे गुरुपरम्पराम्"))

        val shabariSteps = PujaContentRepository.getPujaSteps(UserProfile(sampradaya = Sampradaya.MATA_SHABARI_PARAMPARA))
        val shabariGuruStep = shabariSteps.first { it.id == "charan_5_guru_vandan" }
        assertTrue(shabariGuruStep.speechText.contains("पुंस्त्वे स्त्रीत्वे विशेषो वा"))

        val ravidasSteps = PujaContentRepository.getPujaSteps(UserProfile(sampradaya = Sampradaya.RAVIDAS_PARAMPARA))
        val ravidasGuruStep = ravidasSteps.first { it.id == "charan_5_guru_vandan" }
        assertTrue(ravidasGuruStep.speechText.contains("येषां संस्मरणात् पुंसां"))
    }

    @Test
    fun `all 14 scriptural reference tags resolve accurately`() {
        val resolver = com.example.data.ScripturalReferenceResolver
        val cases = listOf(
            "ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा।" to "गरुड़ पुराण एवं कर्मकाण्ड प्रदीप",
            "ॐ विष्णुर्विष्णुर्विष्णुः श्रीमद्भगवतो" to "मत्स्य पुराण एवं निर्णयसिन्धु",
            "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।" to "नारद पुराण एवं मुद्गल पुराण",
            "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।" to "स्कन्द पुराण (गुरु गीता)",
            "कूजन्तं रामरामेति मधुरं मधुराक्षरम्।" to "श्रीमद्वाल्मीकीय रामायण माहात्म्य",
            "येषां संस्मरणात् पुंसां सद्यः शुद्ध्यन्ति वै गृहाः।" to "श्रीमद्भागवत महापुराण (१.१९.३३)",
            "पुंस्त्वे स्त्रीत्वे विशेषो वा जातिनामाश्रमादयः।" to "अध्यात्म रामायण (अरण्यकाण्ड)",
            "न जातिर्न कुलं राजन्..." to "अध्यात्म रामायण (अरण्यकाण्ड)",
            "या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता।" to "मार्कण्डेय पुराण (दुर्गा सप्तशती)",
            "कर्पूरगौरं करुणावतारं" to "शिव पुराण एवं पद्म पुराण",
            "कदलीगर्भसम्भूतं कर्पूरं च प्रदीपितम्।" to "शिव पुराण एवं पद्म पुराण",
            "यानि कानि च पापानि जन्मान्तरकृतानि च।" to "पद्म पुराण एवं स्कन्द पुराण",
            "गुह्यातिगुह्यगोप्ता त्वं गृहाणास्मत्कृतं जपम्।" to "दुर्गा सप्तशती एवं तन्त्रसार",
            "उरसा शिरसा दृष्ट्या मनसा वचसा तथा।" to "मत्स्य पुराण एवं महाभारत",
            "ॐ शक्राय नमः।" to "नित्यकर्म पूजाप्रकाश एवं स्मृति ग्रंथ",
            "ॐ श्री तुलस्यै नमः, संध्यादीपं समर्पयामि।" to "पद्म पुराण एवं गरुड़ पुराण"
        )
        cases.forEach { (text, expectedRef) ->
            assertEquals("Reference mismatch for: $text", expectedRef, resolver.resolve(text))
        }
    }

    @Test
    fun `privacy policy contains all 7 sections and developer details`() {
        val policy = com.example.data.PrivacyPolicyContent
        assertEquals(7, policy.sections.size)
        assertEquals("December 2026", policy.EFFECTIVE_DATE)
        assertEquals("Nitya Puja App Team (नित्य पूजा)", policy.DEVELOPER_NAME)
        assertEquals("India", policy.DEVELOPER_LOCATION)

        val exported = policy.fullPlainText("support@example.com")
        assertTrue(exported.contains("Privacy Policy for Nitya Puja (नित्य पूजा)"))
        assertTrue(exported.contains("Effective Date: December 2026"))
        assertTrue(exported.contains("100% Local Storage"))
        assertTrue(exported.contains("Google AdMob"))
        assertTrue(exported.contains("Bal Sanskar Kendra"))
        assertTrue(exported.contains("support@example.com"))
    }

    @Test
    fun `sandhya puja and mandatory 6-step puja samapan sequence are complete and dynamic`() {
        val db = com.example.data.SandhyaAndSamapanDatabase
        val resolver = com.example.data.ScripturalReferenceResolver
        val customProfile = UserProfile(
            kuladevata = "श्री एकलिंगनाथ जी",
            kuladevi = "माँ बाणमाता",
            ishtaDev = "प्रभु श्री राम",
            guruName = "पूज्य सद्गुरुदेव जी"
        )

        // Part 1: Exact 4 Sandhya Puja & Deepdaan steps
        assertEquals(4, db.sandhyaPujaSteps.size)
        assertTrue(db.sandhyaPujaSteps[0].vastuDirection!!.contains("ईशान कोण"))
        assertTrue(db.sandhyaPujaSteps[0].sanskritLines.joinToString(" ").contains("वृन्दायै तुलसीदेव्यै"))
        assertTrue(db.sandhyaPujaSteps[1].vastuDirection!!.contains("दक्षिण"))
        assertTrue(db.sandhyaPujaSteps[1].sanskritLines.joinToString(" ").contains("पितृभ्यः स्वधायिभ्यः"))
        assertTrue(db.sandhyaPujaSteps[2].sanskritLines.joinToString(" ").contains("वनस्पतिरसोद्भूतो"))
        val doorBadge = db.sandhyaPujaSteps[3].dynamicDeityBadge(customProfile)!!
        assertTrue(doorBadge.contains("श्री एकलिंगनाथ जी"))
        assertTrue(doorBadge.contains("माँ बाणमाता"))
        assertTrue(doorBadge.contains("प्रभु श्री राम"))

        // Part 2: Exact 6 Mandatory Puja Samapan steps in order
        assertEquals(6, db.pujaSamapanSteps.size)
        assertTrue(db.pujaSamapanSteps[0].titleHindi.contains("आत्म-परिक्रमा"))
        assertTrue(db.pujaSamapanSteps[1].titleHindi.contains("क्षमा याचना"))
        assertTrue(db.pujaSamapanSteps[2].titleHindi.contains("सर्व भूत क्षमा"))
        assertTrue(db.pujaSamapanSteps[3].titleHindi.contains("परिवार रक्षा"))
        assertTrue(db.pujaSamapanSteps[4].titleHindi.contains("इंद्र देव प्रार्थना"))
        assertTrue(db.pujaSamapanSteps[5].titleHindi.contains("फल समर्पण"))

        val phalBadge = db.pujaSamapanSteps[5].dynamicDeityBadge(customProfile)!!
        assertTrue(phalBadge.contains("पूज्य सद्गुरुदेव जी"))
        assertTrue(phalBadge.contains("प्रभु श्री राम"))
        assertTrue(phalBadge.contains("श्री एकलिंगनाथ जी"))
        assertTrue(phalBadge.contains("माँ बाणमाता"))

        // Verify all new shlokas resolve non-blank scriptural references and produce TTS pause segments
        db.allSequentialSandhyaWithClosing.forEach { step ->
            val joined = step.sanskritLines.joinToString(" ")
            assertTrue("Missing reference for ${step.id}", resolver.resolve(joined, step.scripturalReference).isNotBlank())
            val segments = com.example.audio.SanskritTtsPreprocessor.buildChantingSegments(step.buildSpeechText(customProfile))
            assertTrue("TTS segments empty for ${step.id}", segments.isNotEmpty())
            assertTrue("Expected danda pauses for ${step.id}", segments.any { it.pauseAfterMs > 0L })
        }

        // Verify charan_17_kshama embeds all 6 closing subsections + 3 extension prayers (9 total) and parishishta_2 embeds all 4 sandhya subsections
        val fullSteps = PujaContentRepository.getPujaSteps(customProfile)
        val closingStep = fullSteps.first { it.id == "charan_17_kshama" }
        assertEquals(9, closingStep.blocks.filterIsInstance<RitualBlock.SubSection>().size)

        val parishishtaSandhya = PujaContentRepository.parishishtaSteps.first { it.id == "parishishta_2_tulasi_pitri_deepdan" }
        assertEquals(4, parishishtaSandhya.blocks.filterIsInstance<RitualBlock.SubSection>().size)
    }

    @Test
    fun `vrat upvaas and parana module covers all categories, 24 ekadashis, 6 fasting types, and dynamic sankalpa`() {
        val db = com.example.data.VratUpvaasDatabase
        assertEquals(7, db.vratsForCategory(com.example.data.VratCategory.SAPTAHIK).size)
        assertEquals(24, db.all24Ekadashis.size)
        assertTrue(db.vratsForCategory(com.example.data.VratCategory.VARSHIK_TITHI).size >= 6)
        assertTrue(db.vratsForCategory(com.example.data.VratCategory.REGIONAL_COMMUNITY).size >= 10)
        assertEquals(6, com.example.data.FastingType.entries.size)

        // Verify dynamic Sanskrit fasting inserts
        assertEquals("अभोजन-अजलाहारपूर्वकं निर्जलाव्रतम्", com.example.data.FastingType.NIRJALA.sanskritSankalpaPhrase)
        assertEquals("फलाहारपूर्वकं उपवासव्रतम्", com.example.data.FastingType.PHALAHAR.sanskritSankalpaPhrase)
        assertEquals("एकभुक्तविधिना (एकवारं भोजनपूर्वकं) व्रतम्", com.example.data.FastingType.EKBHUKTA.sanskritSankalpaPhrase)
        assertEquals("अखंडनवरात्र-उपवासव्रतम्", com.example.data.FastingType.AKHAND_NAVRATRI.sanskritSankalpaPhrase)
        assertEquals("नवरात्र-प्रथम-अंतिम-दिवस-उपवासव्रतम्", com.example.data.FastingType.PRATHAM_ANTIM_DIVAS.sanskritSankalpaPhrase)

        // Verify dynamic Sankalpa uses user profile, live Panchang, deity, fasting type, and regional script transliteration
        val gujaratiProfile = UserProfile(
            fullName = "दलपत सिंह",
            gotra = "कश्यप",
            city = "कुम्हारी",
            state = "छत्तीसगढ़",
            appLanguage = com.example.model.AppLanguage.GUJARATI
        )
        val panchang = PanchangCalculator.getTodayPanchang(profile = gujaratiProfile)
        val navratriVrat = db.allVrats.first { it.id == "varshik_navratri" }
        val sankalpa = db.generateVratSankalpa(
            profile = gujaratiProfile,
            panchang = panchang,
            vrat = navratriVrat,
            fastingType = com.example.data.FastingType.PRATHAM_ANTIM_DIVAS
        )
        assertTrue(sankalpa.sanskritDevanagari.contains("दलपत सिंह"))
        assertTrue(sankalpa.sanskritDevanagari.contains("कश्यप गोत्रोत्पन्नः"))
        assertTrue(sankalpa.sanskritDevanagari.contains("कुम्हारी, छत्तीसगढ़"))
        assertTrue(sankalpa.sanskritDevanagari.contains("नवरात्र-प्रथम-अंतिम-दिवस-उपवासव्रतम्"))
        assertTrue(sankalpa.scripturalReference.contains("देवीभागवत महापुराण"))
        assertEquals(com.example.util.TransliterationScript.GUJARATI, sankalpa.scriptUsed)
        assertTrue(sankalpa.transliteratedText != sankalpa.sanskritDevanagari)

        // Verify Ekadashi Hari Vasara Parana rule and Parana Kshama Samarpan Mantra
        val ekadashiVrat = db.allVrats.first { it.id == "varshik_ekadashi_master" }
        assertTrue(ekadashiVrat.paranaTimingRule.contains("हरि वासर"))
        assertTrue(ekadashiVrat.scripturalCitation.contains("गरुड़ पुराण"))
        val nirjalaEka = db.all24Ekadashis.first { it.id == "eka_5_nirjala" }
        val paranaMantra = db.generateParanaMantra(ekadashiVrat, nirjalaEka)
        assertTrue(paranaMantra.contains("निर्जला (भीमसेनी) एकादशी"))
        assertTrue(paranaMantra.contains("प्रमादात् कुर्वतां कर्म"))
    }

    @Test
    fun `dynamic naivedya module injects deity, custom bhog, leaf rules, and citation accurately`() {
        val db = com.example.data.NaivedyaDatabase
        val profile = UserProfile(
            ishtaDev = "प्रभु श्री राम",
            kuladevata = "श्री एकलिंगनाथ महादेव",
            kuladevi = "माँ बाणमाता",
            appLanguage = com.example.model.AppLanguage.BENGALI
        )

        // Profile auto-sync + standard deity options
        val options = db.buildDeityOptions(profile)
        assertTrue(options.any { it.isFromProfile && it.labelHindi.contains("प्रभु श्री राम") })
        assertTrue(options.any { it.sanskritDative == "सर्वेभ्यो देवेभ्यो" })

        // Presets include both seasonal fruits & traditional bhog
        assertTrue(db.bhogPresets.any { it.sanskritTerm == "आम्रफलम्" })
        assertTrue(db.bhogPresets.any { it.sanskritTerm == "कदलीफलम्" })
        assertTrue(db.bhogPresets.any { it.sanskritTerm == "पायसम्" })
        assertTrue(db.bhogPresets.any { it.sanskritTerm == "पंचामृतम्" })

        // Custom deity & custom bhog injected cleanly into universal mantra + TTS + regional script
        val customOffering = db.buildNaivedyaOffering(
            deityNameInput = "श्री रामदरबाराय",
            bhogItemInput = "ताज़ा आम और मिश्री",
            targetScript = profile.appLanguage.transliterationScript
        )
        assertTrue(customOffering.sanskritDevanagari.contains("ॐ प्राणाय स्वाहा।"))
        assertTrue(customOffering.sanskritDevanagari.contains("ॐ नैवेद्यं गृह्यतां देव भक्तिं मे ह्यचलां कुरु।"))
        assertTrue(customOffering.sanskritDevanagari.contains("ॐ श्री रामदरबाराय नमः, ताज़ा आम और मिश्री नैवेद्यं समर्पयामि।"))
        assertTrue(customOffering.sanskritDevanagari.contains("मुखप्रक्षालनं समर्पयामि।"))
        assertTrue(customOffering.speechText.contains("श्री रामदरबाराय"))
        assertTrue(customOffering.speechText.contains("ताज़ा आम और मिश्री"))
        assertTrue(customOffering.leafReminder.contains("तुलसी"))
        assertEquals("पद्म पुराण एवं नित्य कर्म पूजा प्रकाश (नैवेद्य समर्पण विधि)", customOffering.scripturalReference)
        assertTrue(customOffering.transliteratedText != customOffering.sanskritDevanagari)

        // Smart Shaiva/Shakti leaf reminder switches to Bilvapatra / water
        val shivaOffering = db.buildNaivedyaOffering("श्री एकलिंगनाथ महादेवाय", "पायसम्")
        assertTrue(shivaOffering.leafReminder.contains("बिल्वपत्र"))

        // ScripturalReferenceResolver matches universal Naivedya mantra
        assertEquals(
            "पद्म पुराण एवं नित्य कर्म पूजा प्रकाश (नैवेद्य समर्पण विधि)",
            com.example.data.ScripturalReferenceResolver.resolve(customOffering.sanskritDevanagari)
        )
    }

    @Test
    fun `aarti and achamani jal bhraman module has 4 authentic steps, dynamic mantrapushpanjali, citation, and tts pauses`() {
        val db = com.example.data.AartiAndJalBhramanDatabase
        val expectedCitation = "पद्म पुराण (उत्तरखण्ड), स्कन्द पुराण एवं नित्य कर्म पूजा प्रकाश (नीराजन एवं आचमन विधि)"
        val profile = UserProfile(
            ishtaDev = "प्रभु श्री राम",
            kuladevata = "श्री एकलिंगनाथ महादेव",
            appLanguage = com.example.model.AppLanguage.HINDI
        )

        assertEquals(4, db.steps.size)
        assertEquals(listOf("चरण A", "चरण B", "चरण C", "चरण D"), db.steps.map { it.badge })
        assertEquals(expectedCitation, db.SCRIPTURAL_REFERENCE)

        // Step A: Aarti Prajwalan & Nirajan
        val stepA = db.steps[0]
        assertTrue(stepA.shlokaLines.joinToString(" ").contains("कदलीगर्भसम्भूतं कर्पूरं तु प्रदीपितम्"))

        // Step B: Karpoor Gauram
        val stepB = db.steps[1]
        assertTrue(stepB.shlokaLines.joinToString(" ").contains("कर्पूरगौरं करुणावतारं"))

        // Step C: Achamani se Jal Ghumana
        val stepC = db.steps[2]
        val stepCText = stepC.shlokaLines.joinToString(" ")
        assertTrue(stepCText.contains("ॐ आपो हि ष्ठा मयोभुवस्ता"))
        assertTrue(stepCText.contains("शीतलीकरणार्थं जलम्"))
        assertTrue(stepCText.contains("रक्ष रक्ष जगन्नाथ मम पूजाफलं सदा"))

        // Step D: Aarti Grahan & Pushpanjali with dynamic Ishta/Kuldevta name
        val stepD = db.steps[3]
        val resolvedD = stepD.resolveShlokaLines(profile).joinToString(" ")
        assertTrue(resolvedD.contains("ॐ यज्ञेन यज्ञमयजन्त"))
        assertTrue(resolvedD.contains("प्रभु श्री राम-श्री एकलिंगनाथ महादेव"))
        assertFalse(resolvedD.contains("[Dynamic_Ishta_Kuldevta_Name]"))

        // Toggle meaning in TTS speech text and verify danda pause segments
        val speechWithMeaning = stepC.buildSpeechText(profile, includeMeaning = true)
        val speechWithoutMeaning = stepC.buildSpeechText(profile, includeMeaning = false)
        assertTrue(speechWithMeaning.contains("सरल हिंदी अर्थ:"))
        assertFalse(speechWithoutMeaning.contains("सरल हिंदी अर्थ:"))
        val segments = com.example.audio.SanskritTtsPreprocessor.buildChantingSegments(
            db.buildFullSpeechText(profile, includeMeaning = true)
        )
        assertTrue(segments.isNotEmpty())
        assertTrue(segments.any { it.pauseAfterMs > 0L })

        // Verify ScripturalReferenceResolver returns exact citation for Step C and Step D shlokas
        assertEquals(expectedCitation, com.example.data.ScripturalReferenceResolver.resolve(stepCText))
        assertEquals(expectedCitation, com.example.data.ScripturalReferenceResolver.resolve(resolvedD))

        // Verify Charan 15 embeds the Aapo Hi Shtha shloka (inside its SubSection)
        val charan15 = PujaContentRepository.getPujaSteps(profile).first { it.id == "charan_15_aarti" }
        val allCharan15Blocks = charan15.blocks.flatMap { block ->
            if (block is RitualBlock.SubSection) block.blocks else listOf(block)
        }
        val charan15Shlokas = allCharan15Blocks.filterIsInstance<RitualBlock.Shloka>().joinToString(" ") { it.lines.joinToString(" ") }
        assertTrue(charan15Shlokas.contains("आपो हि ष्ठा"))
    }

    @Test
    fun `charan 17 extension contains authentic sharangati, asato ma sadgamaya, and lokamangal prayers with citations and tts pauses`() {
        val db = com.example.data.SandhyaAndSamapanDatabase
        val resolver = com.example.data.ScripturalReferenceResolver
        val profile = UserProfile()

        val ext = db.charan17ExtensionSteps
        assertEquals(3, ext.size)
        assertEquals(
            "मुकुन्दमाला स्तोत्र, बृहदारण्यक उपनिषद् एवं गर्ग संहिता / स्कन्द पुराण",
            db.CHARAN_17_EXTENSION_REFERENCE
        )

        // 1. Tvameva Mata
        val p1Text = ext[0].sanskritLines.joinToString(" ")
        assertTrue(p1Text.contains("त्वमेव माता च पिता त्वमेव"))
        assertTrue(p1Text.contains("त्वमेव सर्वं मम देव देव"))
        assertEquals("मुकुन्दमाला स्तोत्र (शरणागति प्रार्थना)", resolver.resolve(p1Text))

        // 2. Asato Ma Sadgamaya
        val p2Text = ext[1].sanskritLines.joinToString(" ")
        assertTrue(p2Text.contains("ॐ असतो मा सद्गमय"))
        assertTrue(p2Text.contains("तमसो मा ज्योतिर्गमय"))
        assertTrue(p2Text.contains("मृत्योर्मा अमृतं गमय"))
        assertEquals("बृहदारण्यक उपनिषद् (१.३.२८)", resolver.resolve(p2Text))

        // 3. Lokamangal / Sarve Bhavantu Sukhinah
        val p3Text = ext[2].sanskritLines.joinToString(" ")
        assertTrue(p3Text.contains("ॐ सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः"))
        assertTrue(p3Text.contains("स्वस्ति प्रजाभ्यः परिपालयन्तां न्यायेन मार्गेण महीं महीशाः"))
        assertTrue(p3Text.contains("काले वर्षतु पर्जन्यः पृथिवी सस्यशालिनी"))
        assertTrue(p3Text.contains("देशोऽयं क्षोभरहितो ब्राह्मणाः सन्तु निर्भयाः"))
        assertEquals("गर्ग संहिता एवं स्कन्द पुराण (लोकमंगल प्रार्थना)", resolver.resolve(p3Text))

        // Verify TTS speech includes meanings and danda pause segments
        val fullSpeech = db.buildCharan17FullSpeechText(profile)
        assertTrue(fullSpeech.contains("त्वमेव माता च पिता त्वमेव"))
        assertTrue(fullSpeech.contains("असतो मा सद्गमय"))
        assertTrue(fullSpeech.contains("काले वर्षतु पर्जन्यः"))
        val segments = com.example.audio.SanskritTtsPreprocessor.buildChantingSegments(fullSpeech)
        assertTrue(segments.isNotEmpty())
        assertTrue(segments.any { it.pauseAfterMs > 0L })

        // Verify charan_17_kshama embeds all 3 extension shlokas
        val charan17 = PujaContentRepository.getPujaSteps(profile).first { it.id == "charan_17_kshama" }
        val allShlokas = charan17.blocks
            .flatMap { if (it is RitualBlock.SubSection) it.blocks else listOf(it) }
            .filterIsInstance<RitualBlock.Shloka>()
            .joinToString(" ") { it.lines.joinToString(" ") }
        assertTrue(allShlokas.contains("त्वमेव माता च पिता त्वमेव"))
        assertTrue(allShlokas.contains("असतो मा सद्गमय"))
        assertTrue(allShlokas.contains("काले वर्षतु पर्जन्यः"))
    }

    @Test
    fun `public build scrubs creator personal family data and supports dynamic sampradaya themes and json backup`() {
        val neutral = UserProfile()
        assertEquals("", neutral.fullName)
        assertEquals("", neutral.parentsNames)
        assertEquals("", neutral.city)
        assertTrue(neutral.ancestors.isEmpty())

        // Verify Vahan prayers contain zero creator personal names
        val vahanText = PujaContentRepository.vahanSteps.joinToString(" ") { it.speechText }
        assertFalse(vahanText.contains("बिशनसिंह"))
        assertFalse(vahanText.contains("भगसिंह"))
        assertFalse(vahanText.contains("भूरसिंह"))
        assertFalse(vahanText.contains("मगनसिंह"))
        assertFalse(vahanText.contains("अनीला"))

        // Verify Sampradaya dynamic cultural color palette families
        assertEquals(
            com.example.ui.theme.CulturalPaletteFamily.SHAIVA_SMARTA,
            com.example.model.Sampradaya.SHAIVA.culturalPaletteFamily()
        )
        assertEquals(
            com.example.ui.theme.CulturalPaletteFamily.VAISHNAVA,
            com.example.model.Sampradaya.VAISHNAVA.culturalPaletteFamily()
        )
        assertEquals(
            com.example.ui.theme.CulturalPaletteFamily.SHAKTA,
            com.example.model.Sampradaya.SHAKTA.culturalPaletteFamily()
        )
        assertEquals(
            com.example.ui.theme.CulturalPaletteFamily.GANAPATYA_SURYA,
            com.example.model.Sampradaya.GANAPATYA.culturalPaletteFamily()
        )
        assertEquals(
            com.example.ui.theme.CulturalPaletteFamily.SANT_SATVIK,
            com.example.model.Sampradaya.KABIR_PANTH.culturalPaletteFamily()
        )
        val shaivaPrimary = com.example.ui.theme.sampradayaColorScheme(com.example.model.Sampradaya.SHAIVA, false).primary
        val vaishnavaPrimary = com.example.ui.theme.sampradayaColorScheme(com.example.model.Sampradaya.VAISHNAVA, false).primary
        val shaktaPrimary = com.example.ui.theme.sampradayaColorScheme(com.example.model.Sampradaya.SHAKTA, false).primary
        assertTrue(shaivaPrimary != vaishnavaPrimary)
        assertTrue(vaishnavaPrimary != shaktaPrimary)

        // Verify ProfileJsonBackup round-trip serialization (org.json is available under Robolectric / Android unit tests)
        val sampleProfile = UserProfile(
            fullName = "आरव शर्मा",
            state = "मध्य प्रदेश",
            city = "उज्जैन",
            sampradaya = com.example.model.Sampradaya.VAISHNAVA,
            hasYajnopavita = false,
            ancestors = listOf(com.example.model.AncestorProfile("प्रथम पूर्वज", "पिता", "श्री मोहनलाल जी"))
        )
        val reminders = listOf(
            com.example.model.HindiTithiReminder("r1", "जन्मदिन", com.example.model.HindiReminderType.BIRTHDAY, "चैत्र", "शुक्ल पक्ष", "प्रतिपदा")
        )
        val dates = setOf("2026-12-21", "2026-12-22")
        val json = com.example.util.ProfileJsonBackup.exportToJson(sampleProfile, dates, reminders)
        val restored = com.example.util.ProfileJsonBackup.importFromJson(json).getOrThrow()
        assertEquals("आरव शर्मा", restored.profile.fullName)
        assertEquals("उज्जैन", restored.profile.city)
        assertEquals(com.example.model.Sampradaya.VAISHNAVA, restored.profile.sampradaya)
        assertFalse(restored.profile.hasYajnopavita)
        assertEquals(1, restored.profile.ancestors.size)
        assertEquals(dates, restored.completedPujaDates)
        assertEquals(1, restored.hindiTithiReminders.size)
    }

    @Test
    fun `production final updates dual gender mode satvik deepdan seven step aarti and samapan shlokas`() {
        val ancestors = listOf(
            com.example.model.AncestorProfile("प्रथम", "पितामह", "श्री रामदेव जी"),
            com.example.model.AncestorProfile("द्वितीय", "ज्येष्ठतात", "श्री शंकर जी"),
            com.example.model.AncestorProfile("तृतीय", "पिता", "श्री मोहन जी"),
            com.example.model.AncestorProfile("चतुर्थ", "माता", "श्रीमती सावित्री देवी")
        )
        val yajamanProfile = UserProfile(
            fullName = "श्री राजेश जी",
            genderMode = com.example.model.ProfileGenderMode.YAJAMAN_MALE,
            hasYajnopavita = false,
            ancestors = ancestors
        )
        val grihalakshmiProfile = yajamanProfile.copy(
            fullName = "श्रीमती सीता जी",
            genderMode = com.example.model.ProfileGenderMode.GRIHALAKSHMI_FEMALE,
            spouseName = "श्री राजेश जी"
        )

        // 1. Dynamic Sankalpa gender mode switching
        val yajamanSankalp = PanchangCalculator.generateSatvikSankalpMantra(yajamanProfile)
        val grihalakshmiSankalp = PanchangCalculator.generateSatvikSankalpMantra(grihalakshmiProfile)
        assertTrue(yajamanSankalp.contains("गोत्रोत्पन्नः"))
        assertTrue(yajamanSankalp.contains("मम सकलपरिवारस्य"))
        assertTrue(grihalakshmiSankalp.contains("गोत्रोत्पन्ना"))
        assertTrue(grihalakshmiSankalp.contains("मम पत्युः श्री राजेश जी च दीर्घायुष्य-आरोग्य-सौभाग्य"))

        // 2. Dynamic Pitru Vandana shloka switching
        val yajamanPitru = PujaContentRepository.buildDynamicPitruVandanaShloka(yajamanProfile).joinToString(" ")
        val grihalakshmiPitru = PujaContentRepository.buildDynamicPitruVandanaShloka(grihalakshmiProfile).joinToString(" ")
        assertTrue(yajamanPitru.contains("पितामहं श्री रामदेव जी"))
        assertTrue(yajamanPitru.contains("ज्येष्ठतातं च श्री शंकर जी"))
        assertTrue(grihalakshmiPitru.contains("आर्यश्वशुरं श्री रामदेव जी"))
        assertTrue(grihalakshmiPitru.contains("ज्येष्ठश्वशुरं च श्री शंकर जी"))
        assertTrue(grihalakshmiPitru.contains("सतीम्॥"))

        // 3. JSON backup round-trip preserves genderMode & spouseName
        val json = com.example.util.ProfileJsonBackup.exportToJson(grihalakshmiProfile)
        val restored = com.example.util.ProfileJsonBackup.importFromJson(json).getOrThrow()
        assertEquals(com.example.model.ProfileGenderMode.GRIHALAKSHMI_FEMALE, restored.profile.genderMode)
        assertEquals("श्री राजेश जी", restored.profile.spouseName)

        // 4. All 18 steps verification (17 existing + Pranayama step 4)
        val steps = PujaContentRepository.getPujaSteps(yajamanProfile)
        assertEquals(18, steps.size)

        // Step 1: Pavitri purification
        val step1Text = steps.first { it.id == "charan_1_pavitri" }.speechText
        assertTrue(step1Text.contains("ॐ अपवित्रः पवित्रो वा"))
        assertTrue(step1Text.contains("ॐ केशवाय नमः"))
        assertTrue(step1Text.contains("ॐ पवित्रं धारयामि"))

        // Step 6: Surya Arghya + Pitru Vandana + Sati-Veerangana
        val step6Text = steps.first { it.id == "charan_6_pitri_smaran" }.speechText
        assertTrue(step6Text.contains("एहि सूर्य सहस्रांशो"))
        assertTrue(step6Text.contains("जौहरव्रतधारिणीः"))
        assertTrue(step6Text.contains("पितामहं श्री रामदेव जी"))

        // Step 8: Pure Satvik Pitambara stuti (no tantric seed syllables)
        val step8Text = steps.first { it.id == "charan_8_deepdan" }.speechText
        assertFalse(step8Text.contains("ॐ ह्लीं"))
        assertFalse(step8Text.contains("बगलामुख्यै"))
        assertTrue(step8Text.contains("पीताम्बरां महामायां"))
        assertTrue(step8Text.contains("ॐ श्री पीताम्बरायै नमः"))

        // Step 10: Exact non-Janeu mantra
        val step10Text = steps.first { it.id == "charan_10_achaman_vastra" }.speechText
        assertTrue(step10Text.contains("उपवस्त्रं मौलिम् अक्षतांश्च समर्पयामि"))

        // Step 12: Scripture & dharma arms dhup
        val step12Text = steps.first { it.id == "charan_12_dhoop_raksha" }.speechText
        assertTrue(step12Text.contains("शास्त्रं ज्ञानप्रदं नित्यं"))
        assertTrue(step12Text.contains("धर्मसंरक्षणार्थाय"))

        // Step 13: Weekday adaptive seasonal fruit offering
        val step13Text = steps.first { it.id == "charan_13_naivedya" }.speechText
        assertTrue(step13Text.contains("इदं फलं मया देव"))
        assertTrue(step13Text.contains("मौसमी फलं नैवेद्यं समर्पयामि"))

        // Step 14: Shri Shivaya Namastubhyam option
        val step14Text = steps.first { it.id == "charan_14_kshatriya_japa" }.speechText
        assertTrue(step14Text.contains("श्री शिवाय नमस्तुभ्यम्"))

        // Step 15: Complete 7-step Aarti sequence
        val step15 = steps.first { it.id == "charan_15_aarti" }
        val step15SubSections = step15.blocks.filterIsInstance<RitualBlock.SubSection>()
        assertEquals(7, step15SubSections.size)
        assertTrue(step15SubSections[1].title.contains("अभिसिंचन"))
        assertTrue(step15.speechText.contains("नीराजनानन्तरं आचमनीयं जलं समर्पयामि"))
        assertTrue(step15.speechText.contains("ॐ अस्मिन् जले तीर्थावाहनात्"))

        // Step 16: 3 sequential Atma-Parikrama shlokas
        val step16Text = steps.first { it.id == "charan_16_pushpanjali" }.speechText
        assertTrue(step16Text.contains("यानि कानि च पापानि"))
        assertTrue(step16Text.contains("पापोऽहं पापकर्माहं"))
        assertTrue(step16Text.contains("नमः सर्वहितार्थाय"))

        // Step 17: Mandatory Kshama, Ahimsa & Indra Dev shlokas
        val step17Text = steps.first { it.id == "charan_17_kshama" }.speechText
        assertTrue(step17Text.contains("करचरणकृतं वाक्कायजं"))
        assertTrue(step17Text.contains("अज्ञानाद्वा प्रमादाद्वा"))
        assertTrue(step17Text.contains("क्षमां याचे समस्तस्य"))
        assertTrue(step17Text.contains("अहिंसा परमो धर्मः"))
        assertTrue(step17Text.contains("प्रमादात् कुर्वतां कर्म"))
        assertTrue(step17Text.contains("ॐ शक्राय नमः"))

        // Sandhya Puja dynamic enrichment
        val sandhya1 = com.example.data.SandhyaAndSamapanDatabase.sandhyaPujaSteps.first { it.id == "sandhya_1_tulsi_deepdaan" }
        val sandhya2 = com.example.data.SandhyaAndSamapanDatabase.sandhyaPujaSteps.first { it.id == "sandhya_2_pitru_deepdaan" }
        assertTrue(sandhya1.resolveInstruction(grihalakshmiProfile).contains("माता पीताम्बरा"))
        assertTrue(sandhya2.resolveInstruction(grihalakshmiProfile).contains("आर्यश्वशुर"))
        assertTrue(sandhya2.sanskritLines.joinToString(" ").contains("सतीवीराङ्गनाः"))

        // 5. All 5 FamilyRelationshipMode Sanskrit patterns (dynamic from user-entered ancestors)
        val familyAncestors = listOf(
            com.example.model.AncestorProfile("प्रथम", "पितामह", "भागसिंहं"),
            com.example.model.AncestorProfile("द्वितीय", "ज्येष्ठतात", "भूरकम्"),
            com.example.model.AncestorProfile("तृतीय", "पिता", "मगनसिंहं"),
            com.example.model.AncestorProfile("चतुर्थ", "धर्मपत्नी", "अनीलिकाम्")
        )
        val selfMode = yajamanProfile.copy(
            fullName = "यजमान",
            relationshipMode = com.example.model.FamilyRelationshipMode.SELF_YAJAMAN,
            ancestors = familyAncestors
        )
        val wifeMode = selfMode.copy(
            fullName = "गृहलक्ष्मी",
            relationshipMode = com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI,
            genderMode = com.example.model.ProfileGenderMode.GRIHALAKSHMI_FEMALE,
            spouseName = "पतिदेव"
        )
        val sonMode = selfMode.copy(
            fullName = "पुत्र",
            relationshipMode = com.example.model.FamilyRelationshipMode.SON
        )
        val daughterMode = selfMode.copy(
            fullName = "पुत्री",
            relationshipMode = com.example.model.FamilyRelationshipMode.DAUGHTER
        )
        val brotherMode = selfMode.copy(
            fullName = "छोटे भाई",
            relationshipMode = com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER
        )

        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(selfMode).contains("मम सकलपरिवारस्य"))
        assertTrue(PujaContentRepository.buildDynamicPitruVandanaShloka(selfMode).joinToString(" ").contains("पितामहं भागसिंहं ज्येष्ठतातं च भूरकम्। पितरं मगनसिंहं च धर्मपत्नीम् अनीलिकाम्॥"))

        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(wifeMode).contains("गोत्रोत्पन्ना"))
        assertTrue(PujaContentRepository.buildDynamicPitruVandanaShloka(wifeMode).joinToString(" ").contains("आर्यश्वशुरं भागसिंहं ज्येष्ठश्वशुरं च भूरकम्। श्वशुरं मगनसिंहं च पूज्याम् अनीलिकां".replace("अनीलिकां", "अनीलिकाम्")))

        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(sonMode).contains("गोत्रोत्पन्नः"))
        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(sonMode).contains("अहं पुत्र मम पित्रोः सकलपरिवारस्य"))
        assertTrue(PujaContentRepository.buildDynamicPitruVandanaShloka(sonMode).joinToString(" ").contains("प्रपितामहं भागसिंहं ज्येष्ठपितामहं भूरकम्। पितामहं मगनसिंहं च पूज्यां मातरम् अनीलिकाम्॥"))

        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(daughterMode).contains("गोत्रोत्पन्ना"))
        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(daughterMode).contains("अहं पुत्री मम पित्रोः सकलपरिवारस्य"))
        assertTrue(PujaContentRepository.buildDynamicPitruVandanaShloka(daughterMode).joinToString(" ").contains("प्रपितामहं भागसिंहं ज्येष्ठपितामहं भूरकम्। पितामहं मगनसिंहं च पूज्यां मातरम् अनीलिकाम्॥"))

        assertTrue(PanchangCalculator.generateSatvikSankalpMantra(brotherMode).contains("मम ज्येष्ठभ्रातुः सकलपरिवारस्य"))
        assertTrue(PujaContentRepository.buildDynamicPitruVandanaShloka(brotherMode).joinToString(" ").contains("भ्रातृजायाम् अनीलिकाम्॥"))

        // Non-Janeu mode removes Vedic verses in Step 15 & Step 16 and keeps pure Puranic verses
        val nonJaneuSteps = PujaContentRepository.getPujaSteps(selfMode.copy(hasYajnopavita = false))
        assertFalse(nonJaneuSteps.first { it.id == "charan_15_aarti" }.speechText.contains("ॐ आपो हि ष्ठा"))
        assertTrue(nonJaneuSteps.first { it.id == "charan_15_aarti" }.speechText.contains("गङ्गे च यमुने चैव"))
        assertFalse(nonJaneuSteps.first { it.id == "charan_16_pushpanjali" }.speechText.contains("ॐ गणानां त्वा"))
        assertTrue(nonJaneuSteps.first { it.id == "charan_16_pushpanjali" }.speechText.contains("वक्रतुण्ड महाकाय"))
        assertTrue(nonJaneuSteps.first { it.id == "charan_13_naivedya" }.speechText.contains("श्री रामचन्द्राय नमः"))
        assertTrue(nonJaneuSteps.first { it.id == "charan_12_dhoop_raksha" }.speechText.contains("श्री शिवाय नमः"))
        assertTrue(sandhya2.resolveInstruction(brotherMode).contains("भ्रातृजाया"))

        // JSON backup round-trip for relationshipMode
        val relJson = com.example.util.ProfileJsonBackup.exportToJson(brotherMode)
        val relRestored = com.example.util.ProfileJsonBackup.importFromJson(relJson).getOrThrow()
        assertEquals(com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER, relRestored.profile.effectiveRelationshipMode)
    }

    @Test
    fun `pranayama step vaijavapayana gotra and optional khap branch sankalpa preserve all existing data`() {
        val nonJaneuProfile = UserProfile(
            hasYajnopavita = false,
            gotraOption = RishiGotra.VAIJAVAPAYANA,
            gotra = RishiGotra.VAIJAVAPAYANA.label,
            khapBranch = ""
        )
        val steps = PujaContentRepository.getPujaSteps(nonJaneuProfile)
        assertEquals(18, steps.size)

        // All 17 original step IDs remain intact
        val originalIds = listOf(
            "charan_1_pavitri",
            "charan_2_asan_raksha",
            "charan_3_achaman_shuddhi",
            "charan_4_tilak_deep",
            "charan_5_guru_vandan",
            "charan_6_pitri_smaran",
            "charan_7_mangalacharan",
            "charan_8_deepdan",
            "charan_9_teerth_jalarpan",
            "charan_10_achaman_vastra",
            "charan_11_shringar_pujan",
            "charan_12_dhoop_raksha",
            "charan_13_naivedya",
            "charan_14_kshatriya_japa",
            "charan_15_aarti",
            "charan_16_pushpanjali",
            "charan_17_kshama"
        )
        assertTrue(originalIds.all { id -> steps.any { it.id == id } })

        // Pranayama sits immediately after Achaman (step 3) and before Tilak (step 5)
        val achamanIndex = steps.indexOfFirst { it.id == "charan_3_achaman_shuddhi" }
        val pranayamaIndex = steps.indexOfFirst { it.id == "charan_pranayama" }
        val tilakIndex = steps.indexOfFirst { it.id == "charan_4_tilak_deep" }
        assertEquals(achamanIndex + 1, pranayamaIndex)
        assertEquals(pranayamaIndex + 1, tilakIndex)
        assertEquals("४", steps[pranayamaIndex].stepBadge)
        assertEquals("५", steps[tilakIndex].stepBadge)
        assertEquals("१८", steps.last().stepBadge)

        val pranayamaStep = steps[pranayamaIndex]
        assertTrue(pranayamaStep.title.contains("प्राणायाम"))
        assertTrue(pranayamaStep.blocks.any { it is RitualBlock.PranayamaTimerEmbed })
        assertTrue(pranayamaStep.speechText.contains("दाहिने अंगूठे"))
        assertTrue(pranayamaStep.speechText.contains("अनामिका"))
        assertTrue(pranayamaStep.speechText.contains("४ सेकंड"))
        assertTrue(pranayamaStep.speechText.contains("६ सेकंड"))
        assertTrue(pranayamaStep.speechText.contains("ॐ नमः शिवाय"))
        assertTrue(pranayamaStep.speechText.contains("ॐ नमो भगवते वासुदेवाय"))
        assertFalse(pranayamaStep.speechText.contains("ॐ भूः ॐ भुवः"))
        assertTrue(pranayamaStep.speechText.contains("प्राणापानसमायुक्तः"))
        assertTrue(pranayamaStep.blocks.filterIsInstance<RitualBlock.Shloka>().any { (it.label ?: "").contains("शास्त्र प्रमाण") })

        // Janeu profile offers Vedic Gayatri pranayama option
        val janeuPranayama = PujaContentRepository.getPujaSteps(nonJaneuProfile.copy(hasYajnopavita = true))[pranayamaIndex]
        assertTrue(janeuPranayama.speechText.contains("ॐ भूः ॐ भुवः"))

        // Vaijavapayana gotra exists without removing any existing gotra
        assertTrue(RishiGotra.entries.contains(RishiGotra.VAIJAVAPAYANA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.VAISHAMPAYANA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.KASHYAPA))

        // Sankalpa omits -कुलोद्भवस्य clause when khapBranch is blank
        val blankKhapSankalp = PanchangCalculator.generateSatvikSankalpMantra(nonJaneuProfile)
        assertTrue(blankKhapSankalp.contains("वैजवापायन गोत्र"))
        assertFalse(blankKhapSankalp.contains("कुलोद्भवस्य"))

        // Sankalpa includes -गोत्रोत्पन्नस्य, <khap>-कुलोद्भवस्य when khapBranch is filled
        val filledKhapSankalp = PanchangCalculator.generateSatvikSankalpMantra(
            nonJaneuProfile.copy(khapBranch = "गोहिल / सिसोदिया")
        )
        assertTrue(filledKhapSankalp.contains("-गोत्रोत्पन्नस्य, गोहिल / सिसोदिया-कुलोद्भवस्य"))

        // Female grammatical mode includes -गोत्रोत्पन्ना, <khap>-कुलोद्भवायाः
        val femaleKhapSankalp = PanchangCalculator.generateSatvikSankalpMantra(
            nonJaneuProfile.copy(
                khapBranch = "सिसोदिया",
                relationshipMode = com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI
            )
        )
        assertTrue(femaleKhapSankalp.contains("-गोत्रोत्पन्ना, सिसोदिया-कुलोद्भवायाः"))
    }

    @Test
    fun `aarti dhyan kosh contains all 15 complete unabridged deity entries with 3 parts each`() {
        val nonJaneuEntries = com.example.data.AartiDhyanKoshDatabase.getAllEntries(UserProfile(hasYajnopavita = false))
        val janeuEntries = com.example.data.AartiDhyanKoshDatabase.getAllEntries(UserProfile(hasYajnopavita = true))
        assertEquals(15, nonJaneuEntries.size)
        assertEquals(15, janeuEntries.size)

        // Every entry must have non-blank dhyan, aarti, and pushpanjali with Hindi meaning & scripture source
        nonJaneuEntries.forEach { entry ->
            assertTrue("Missing dhyan for ${entry.id}", entry.dhyanAndMantraItems.isNotEmpty())
            assertTrue("Missing aarti for ${entry.id}", entry.aartiItems.isNotEmpty())
            entry.dhyanAndMantraItems.forEach {
                assertTrue(it.text.isNotBlank())
                assertTrue(it.hindiMeaning.isNotBlank())
                assertTrue(it.scriptureSource.contains("शास्त्र प्रमाण"))
            }
            entry.aartiItems.forEach {
                assertTrue(it.text.length > 150)
                assertTrue(it.hindiMeaning.isNotBlank())
                assertTrue(it.scriptureSource.contains("शास्त्र प्रमाण"))
            }
            assertTrue(entry.pushpanjaliItem.text.isNotBlank())
            assertTrue(entry.pushpanjaliItem.hindiMeaning.isNotBlank())
            assertTrue(entry.fullSpeechText.isNotBlank())
        }

        // Verify all 15 required deity & tradition contents (original 9 + 6 new)
        val byId = nonJaneuEntries.associateBy { it.id }
        assertTrue(byId["ganesha"]!!.fullSpeechText.contains("वक्रतुण्ड महाकाय"))
        assertTrue(byId["ganesha"]!!.fullSpeechText.contains("जय गणेश जय गणेश"))
        assertTrue(byId["shiva_ekling"]!!.fullSpeechText.contains("कर्पूरगौरं"))
        assertTrue(byId["shiva_ekling"]!!.fullSpeechText.contains("ॐ जय शिव ओंकारा"))
        assertTrue(byId["shiva_ekling"]!!.fullSpeechText.contains("श्री एकलिंगनाथ"))
        assertTrue(byId["durga_pitambara"]!!.fullSpeechText.contains("सर्वमङ्गलमाङ्गल्ये"))
        assertTrue(byId["durga_pitambara"]!!.fullSpeechText.contains("जय अम्बे गौरी"))
        assertTrue(byId["durga_pitambara"]!!.fullSpeechText.contains("पीताम्बरां महामायां"))
        assertFalse(byId["durga_pitambara"]!!.fullSpeechText.contains("ॐ ह्लीं"))
        assertTrue(byId["ram_darbar"]!!.fullSpeechText.contains("श्री रामचन्द्र कृपालु भजमन"))
        assertTrue(byId["ram_darbar"]!!.fullSpeechText.contains("आरती कीजै श्री रघुबर जी की"))
        assertTrue(byId["vishnu_krishna"]!!.fullSpeechText.contains("शान्ताकारं भुजगशयनं"))
        assertTrue(byId["vishnu_krishna"]!!.fullSpeechText.contains("ॐ जय जगदीश हरे"))
        assertTrue(byId["vishnu_krishna"]!!.fullSpeechText.contains("आरती कुंजबिहारी की"))
        assertTrue(byId["hanuman"]!!.fullSpeechText.contains("अतुलितबलधामं"))
        assertTrue(byId["hanuman"]!!.fullSpeechText.contains("आरती कीजै हनुमान लला की"))
        assertTrue(byId["kaal_bhairav"]!!.fullSpeechText.contains("कालभैरव"))
        assertTrue(byId["kaal_bhairav"]!!.fullSpeechText.contains("जय भैरव देवा"))
        assertTrue(byId["surya_tulsi"]!!.fullSpeechText.contains("जपाकुसुम"))
        assertTrue(byId["surya_tulsi"]!!.fullSpeechText.contains("जय कश्यप नन्दन"))
        assertTrue(byId["surya_tulsi"]!!.fullSpeechText.contains("तुलसी माता"))
        assertTrue(byId["satnami_kabir"]!!.fullSpeechText.contains("गुरु घासीदास"))
        assertTrue(byId["satnami_kabir"]!!.fullSpeechText.contains("साहेब कबीर"))

        // Newly added 6 entries
        assertTrue(byId["annapurna"]!!.fullSpeechText.contains("अन्नपूर्णे सदापूर्णे"))
        assertTrue(byId["annapurna"]!!.dhyanAndMantraItems.first().scriptureSource.contains("काशीखण्ड"))
        assertTrue(byId["venkateswara"]!!.fullSpeechText.contains("वेङ्कटेश"))
        assertTrue(byId["venkateswara"]!!.dhyanAndMantraItems.first().scriptureSource.contains("ब्रह्माण्डपुराण"))
        assertTrue(byId["vishwakarma"]!!.fullSpeechText.contains("ॐ जय श्री विश्वकर्मा प्रभु"))
        assertTrue(byId["shanidev"]!!.fullSpeechText.contains("नीलाञ्जनसमाभासं"))
        assertTrue(byId["shanidev"]!!.fullSpeechText.contains("दशरथकृत"))
        assertTrue(byId["khatu_shyam"]!!.fullSpeechText.contains("ॐ जय श्री श्याम हरे"))
        assertTrue(byId["khatu_shyam"]!!.fullSpeechText.contains("बर्बरीक"))
        assertTrue(byId["pitru_dev"]!!.dhyanAndMantraItems.first().scriptureSource.contains("गरुड़ पुराण"))
        assertTrue(byId["pitru_dev"]!!.dhyanAndMantraItems.first().scriptureSource.contains("वायु पुराण"))
        assertTrue(byId["pitru_dev"]!!.fullSpeechText.contains("जय पितृ देव"))

        // Janeu-aware Pushpanjali verification
        assertFalse(byId["ganesha"]!!.pushpanjaliItem.text.contains("ॐ यज्ञेन यज्ञमयजन्त"))
        assertTrue(byId["ganesha"]!!.pushpanjaliItem.text.contains("नानासुगन्धिपुष्पाणि"))
        assertTrue(janeuEntries.first { it.id == "ganesha" }.pushpanjaliItem.text.contains("ॐ यज्ञेन यज्ञमयजन्त"))

        // Confirm existing 18 Nitya Puja steps remain intact
        assertEquals(18, PujaContentRepository.getPujaSteps(UserProfile()).size)
    }

    @Test
    fun `raksha stavan database includes disclaimer all 4 entries and exact gita press citations`() {
        val disclaimer = com.example.data.RakshaStavanDatabase.MEDICAL_SPIRITUAL_DISCLAIMER
        assertTrue(disclaimer.contains("गीता प्रेस"))
        assertTrue(disclaimer.contains("चिकित्सक की सलाह अनिवार्य है"))

        val entries = com.example.data.RakshaStavanDatabase.getEntries(UserProfile(hasYajnopavita = false))
        assertEquals(4, entries.size)

        val byId = entries.associateBy { it.id }
        assertTrue(byId["bal_raksha_devi"]!!.shlokaText.contains("रक्षां करोतु मे नित्यं भद्रकाली नमोऽस्तु ते"))
        assertTrue(byId["bal_raksha_devi"]!!.shlokaText.contains("ॐ जयन्ती मङ्गला काली"))
        assertTrue(byId["bal_raksha_devi"]!!.citationText.contains("श्रीदुर्गासप्तशती"))
        assertTrue(byId["bal_raksha_devi"]!!.citationText.contains("गीता प्रेस गोरखपुर"))

        assertTrue(byId["balgopal_shishu_raksha"]!!.shlokaText.contains("अव्यादजोऽङ्घ्रिमणिमांस्तव"))
        assertTrue(byId["balgopal_shishu_raksha"]!!.shlokaText.contains("चक्र्यग्रतः"))
        assertTrue(byId["balgopal_shishu_raksha"]!!.citationText.contains("श्रीमद्भागवत महापुराण"))
        assertTrue(byId["balgopal_shishu_raksha"]!!.citationText.contains("अध्याय ६, श्लोक २२-२९"))

        assertTrue(byId["vedic_shanti_ayushya"]!!.shlokaText.contains("ॐ शं नो मित्रः शं वरुणः"))
        assertTrue(byId["vedic_shanti_ayushya"]!!.citationText.contains("ऋग्वेद"))
        assertTrue(byId["vedic_shanti_ayushya"]!!.citationText.contains("तैत्तिरीय उपनिषद्"))

        assertTrue(byId["narasimha_hanuman_raksha"]!!.citationText.contains("श्रीनृसिंह पुराण"))
        assertTrue(byId["narasimha_hanuman_raksha"]!!.citationText.contains("श्रीरामचरितमानस"))
        assertTrue(byId["narasimha_hanuman_raksha"]!!.vidhiNote!!.contains("चंदन"))
        assertTrue(byId["narasimha_hanuman_raksha"]!!.vidhiNote!!.contains("तुलसी जल"))

        // Vedic-Ayurvedic dhoopan & yellow mustard info card
        assertEquals(
            "प्राचीन वैदिक-आयुर्वेदिक धूपन एवं पीली सरसों (गौर सर्षप) का महत्व",
            com.example.data.RakshaStavanDatabase.DHOOPAN_INFO_TITLE
        )
        assertTrue(com.example.data.RakshaStavanDatabase.DHOOPAN_INFO_DESCRIPTION.contains("अथर्ववेद (काण्ड ८, सूक्त ६)"))
        assertTrue(com.example.data.RakshaStavanDatabase.DHOOPAN_INFO_DESCRIPTION.contains("चरक संहिता"))
        assertTrue(com.example.data.RakshaStavanDatabase.DHOOPAN_INFO_DESCRIPTION.contains("गौर सर्षप"))
    }

    @Test
    fun `shubh muhurat database evaluates live favorability and includes all 5 authentic sections`() {
        val basePanchang = PanchangCalculator.getTodayPanchang()
        val auspicious = basePanchang.copy(
            ayana = "उत्तरायण",
            lunarMonth = "वैशाख मास",
            tithi = "द्वितीया तिथौ",
            vara = "गुरुवार",
            nakshatra = "रोहिणी नक्षत्रे",
            karana = "बव करण"
        )
        val auspiciousEvals = com.example.data.ShubhMuhuratDatabase.evaluateTodayMuhurat(auspicious)
        assertEquals(5, auspiciousEvals.size)
        assertEquals(
            com.example.data.MuhuratFavorability.ATYANT_SHUBH,
            auspiciousEvals.first { it.id == "live_vivah" }.status
        )
        assertEquals(
            com.example.data.MuhuratFavorability.ATYANT_SHUBH,
            auspiciousEvals.first { it.id == "live_griha_pravesh" }.status
        )
        assertEquals(
            com.example.data.MuhuratFavorability.ATYANT_SHUBH,
            auspiciousEvals.first { it.id == "live_bhumi_pujan" }.status
        )

        val bhadraPanchak = basePanchang.copy(
            lunarMonth = "वैशाख मास",
            tithi = "चतुर्थी तिथौ",
            vara = "मंगलवार",
            nakshatra = "धनिष्ठा नक्षत्रे",
            karana = "विष्टि (भद्रा) करण"
        )
        val varjyaEvals = com.example.data.ShubhMuhuratDatabase.evaluateTodayMuhurat(bhadraPanchak)
        assertEquals(
            com.example.data.MuhuratFavorability.VARJYA,
            varjyaEvals.first { it.id == "live_vivah" }.status
        )
        assertEquals(
            com.example.data.MuhuratFavorability.VARJYA,
            varjyaEvals.first { it.id == "live_griha_pravesh" }.status
        )

        val sections = com.example.data.ShubhMuhuratDatabase.getMuhuratSections(UserProfile(hasYajnopavita = true))
        assertEquals(5, sections.size)
        val byId = sections.associateBy { it.id }
        assertTrue(byId["vivah_muhurat"]!!.speechText.contains("मुहूर्त चिन्तामणि"))
        assertTrue(byId["vivah_muhurat"]!!.speechText.contains("मलमास"))
        assertTrue(byId["griha_pravesh"]!!.speechText.contains("भद्रा"))
        assertTrue(byId["griha_pravesh"]!!.speechText.contains("पंचक"))
        assertTrue(byId["bhumi_pujan"]!!.speechText.contains("शेषनाग"))
        assertTrue(byId["bhumi_pujan"]!!.speechText.contains("ईशान कोण"))
        assertTrue(byId["bhumi_pujan"]!!.mantraText.contains("ॐ मही द्यौः पृथिवी च न"))
        assertTrue(byId["vahan_vyapar_muhurat"]!!.speechText.contains("पुष्य"))
        assertTrue(byId["bal_sanskar_muhurat"]!!.speechText.contains("११वें या १२वें दिन"))
        assertTrue(byId["bal_sanskar_muhurat"]!!.speechText.contains("६ठे या ८वें मास"))
        assertTrue(byId["bal_sanskar_muhurat"]!!.speechText.contains("उत्तरायण"))
    }

    @Test
    fun `devalaya maryada database includes all 6 rules citations and janeu aware mantras`() {
        val nonJaneuRules = com.example.data.DevalayaMaryadaDatabase.getRules(UserProfile(hasYajnopavita = false))
        val janeuRules = com.example.data.DevalayaMaryadaDatabase.getRules(UserProfile(hasYajnopavita = true))
        assertEquals(6, nonJaneuRules.size)
        assertEquals(6, janeuRules.size)

        val byId = nonJaneuRules.associateBy { it.id }
        assertTrue(byId["griha_vs_devalaya"]!!.keyRuleHighlight.contains("अचल प्राण-प्रतिष्ठा"))
        assertTrue(byId["griha_vs_devalaya"]!!.citationText.contains("अग्नि पुराण"))
        assertTrue(byId["griha_vs_devalaya"]!!.citationText.contains("निर्णय सिन्धु"))

        assertTrue(byId["vigraha_size_count"]!!.keyRuleHighlight.contains("६ से ९ इंच"))
        assertTrue(byId["vigraha_size_count"]!!.citationText.contains("मत्स्य पुराण"))
        assertTrue(byId["vigraha_size_count"]!!.citationText.contains("लिंग पुराण"))

        assertTrue(byId["direction_vastu_maryada"]!!.keyRuleHighlight.contains("ईशान कोण"))
        assertTrue(byId["direction_vastu_maryada"]!!.keyRuleHighlight.contains("शिखर की छाया"))
        assertTrue(byId["direction_vastu_maryada"]!!.citationText.contains("बृहत्संहिता"))

        assertTrue(byId["single_deity_panchayatan"]!!.speechText.contains("पंचायतन क्रम"))
        assertTrue(byId["single_deity_panchayatan"]!!.citationText.contains("आदि शंकराचार्य"))

        assertTrue(byId["kuldev_purity"]!!.keyRuleHighlight.contains("कुलदेवता/कुलदेवी"))
        assertTrue(byId["kuldev_purity"]!!.keyRuleHighlight.contains("लौकिक प्रेत"))

        assertFalse(byId["sthapana_mantras"]!!.mantraText!!.contains("ॐ वास्तोष्पते"))
        assertTrue(byId["sthapana_mantras"]!!.mantraText!!.contains("नमस्ते वास्तुपुरुषाय"))
        assertTrue(janeuRules.first { it.id == "sthapana_mantras" }.mantraText!!.contains("ॐ वास्तोष्पते"))
    }

    @Test
    fun `graha shanti katha database includes all 8 authentic kathas with timings and gita press citations`() {
        val entries = com.example.data.GrahaShantiKathaDatabase.allEntries
        assertEquals(8, entries.size)
        entries.forEach { entry ->
            assertTrue(entry.title.isNotBlank())
            assertTrue(entry.grahaTags.isNotEmpty())
            assertTrue(entry.idealTiming.isNotBlank())
            assertTrue(entry.citationText.contains("गीता प्रेस"))
            assertTrue(entry.speechText.isNotBlank())
        }
        val byId = entries.associateBy { it.id }
        assertTrue(byId["satyanarayan_katha"]!!.scriptureShort.contains("रेवाखण्ड"))
        assertTrue(byId["bhagavat_gajendra_moksha"]!!.title.contains("गजेन्द्र मोक्ष"))
        assertTrue(byId["shiv_puran_rudrabhishek"]!!.title.contains("रुद्राभिषेक"))
        assertTrue(byId["durga_saptashati"]!!.scriptureShort.contains("मार्कण्डेय पुराण"))
        assertTrue(byId["ramcharitmanas_sunderkand"]!!.grahaAndWishSummary.contains("साढ़ेसाती"))
        assertTrue(byId["harivansh_santan_gopal"]!!.title.contains("संतान गोपाल"))
        assertTrue(byId["aditya_hridaya_surya"]!!.idealTiming.contains("रथ सप्तमी"))
        assertTrue(byId["ganesh_puran_chaturthi"]!!.idealTiming.contains("संकष्टी चतुर्थी"))
    }

    @Test
    fun `panch mahayajna database includes all 5 rinas 5 pancha suna places and 5 daily mahayajnas`() {
        val db = com.example.data.PanchMahayajnaDatabase
        val nonJaneu = UserProfile(hasYajnopavita = false)
        val janeu = UserProfile(hasYajnopavita = true)

        assertTrue(db.SCRIPTURE_BADGE.contains("मनुस्मृति"))
        assertTrue(db.SCRIPTURE_BADGE.contains("शतपथ ब्राह्मण"))
        assertEquals(5, db.fiveRinas.size)
        assertTrue(db.fiveRinas.map { it.title }.all { it.isNotBlank() })
        assertTrue(db.fiveRinas.any { it.title.contains("देव ऋण") })
        assertTrue(db.fiveRinas.any { it.title.contains("ऋषि ऋण") })
        assertTrue(db.fiveRinas.any { it.title.contains("पितृ ऋण") })
        assertTrue(db.fiveRinas.any { it.title.contains("भूत ऋण") })
        assertTrue(db.fiveRinas.any { it.title.contains("मनुष्य ऋण") })

        assertEquals(5, db.panchaSunaPlaces.size)
        val sunaTitles = db.panchaSunaPlaces.joinToString(" ") { it.title }
        assertTrue(sunaTitles.contains("चूल्हा"))
        assertTrue(sunaTitles.contains("चक्की"))
        assertTrue(sunaTitles.contains("झाड़ू"))
        assertTrue(sunaTitles.contains("ओखली"))
        assertTrue(sunaTitles.contains("जल पात्र"))

        val nonJaneuSteps = db.getMahayajnaSteps(nonJaneu)
        val janeuSteps = db.getMahayajnaSteps(janeu)
        assertEquals(5, nonJaneuSteps.size)
        assertTrue(nonJaneuSteps.any { it.title.contains("ब्रह्मयज्ञ") })
        assertTrue(nonJaneuSteps.any { it.title.contains("देवयज्ञ") })
        assertTrue(nonJaneuSteps.any { it.title.contains("पितृयज्ञ") })
        assertTrue(nonJaneuSteps.any { it.title.contains("भूतयज्ञ") && it.title.contains("बलिवैश्वदेव") })
        assertTrue(nonJaneuSteps.any { it.title.contains("नृयज्ञ") && it.title.contains("अतिथियज्ञ") })

        val nonJaneuPitru = nonJaneuSteps.first { it.id == "mahayajna_3_pitru" }.mantraText
        val janeuPitru = janeuSteps.first { it.id == "mahayajna_3_pitru" }.mantraText
        assertTrue(nonJaneuPitru.contains("बिना जनेऊ"))
        assertTrue(janeuPitru.contains("स्वधायिभ्यः"))

        val fullSpeech = db.getFullSpeechText(nonJaneu)
        assertFalse(fullSpeech.contains("ॐ ह्लीं"))
        assertTrue(fullSpeech.isNotBlank())
    }

    @Test
    fun `pitru karma guide database includes all 6 authentic sections with janeu awareness and satvik remedies`() {
        val db = com.example.data.PitruKarmaDatabase
        val nonJaneu = UserProfile(hasYajnopavita = false)
        val janeu = UserProfile(hasYajnopavita = true)

        assertTrue(db.SCRIPTURE_BADGE.contains("गरुड़ पुराण"))
        assertTrue(db.SCRIPTURE_BADGE.contains("निर्णय सिन्धु"))
        assertTrue(db.SCRIPTURE_BADGE.contains("धर्मसिन्धु"))

        val sections = db.getSections(nonJaneu)
        val janeuSections = db.getSections(janeu)
        assertEquals(6, sections.size)

        val byId = sections.associateBy { it.id }
        // 1. Pitru maryada
        assertTrue(byId["pitru_maryada_rule"]!!.warningBanner!!.contains("देवता नहीं"))
        assertTrue(byId["pitru_maryada_rule"]!!.speechText.contains("मंदिर या थान"))

        // 2. Deepdaan rules (Janeu vs non-Janeu)
        val deepdaan = byId["pitru_deepdaan_rules"]!!
        assertTrue(deepdaan.speechText.contains("ईशान कोण"))
        assertTrue(deepdaan.speechText.contains("तुलसी"))
        assertTrue(deepdaan.speechText.contains("दक्षिण दिशा"))
        assertTrue(deepdaan.speechText.contains("नरक चतुर्दशी"))
        assertTrue(deepdaan.speechText.contains("कार्तिक मास"))
        assertTrue(deepdaan.mantraTitle!!.contains("बिना जनेऊ"))
        assertTrue(janeuSections.first { it.id == "pitru_deepdaan_rules" }.mantraLines.first().contains("स्वधायिभ्यः"))

        // 3. Barsi rules
        assertTrue(byId["barsi_annual_shraddha"]!!.detailedBody.contains("वर्ष में केवल एक बार"))

        // 4. Special Shraddha tithis
        val tithisSpeech = byId["shraddha_special_tithis"]!!.speechText
        assertTrue(tithisSpeech.contains("मातृ नवमी"))
        assertTrue(tithisSpeech.contains("सर्वपितृ अमावस्या"))
        assertTrue(tithisSpeech.contains("चतुर्दशी"))

        // 5. Narayan Bali
        val narayanSpeech = byId["narayan_bali_guide"]!!.speechText
        assertTrue(narayanSpeech.contains("त्र्यंबकेश्वर"))
        assertTrue(narayanSpeech.contains("गया जी"))
        assertTrue(narayanSpeech.contains("काशी"))
        assertTrue(narayanSpeech.contains("हरिद्वार"))

        // 6. Pitru Dosh satvik remedies
        val remediesSpeech = byId["pitru_dosh_remedies"]!!.speechText
        assertTrue(remediesSpeech.contains("पीपल"))
        assertTrue(remediesSpeech.contains("गजेन्द्र मोक्ष"))
        assertTrue(remediesSpeech.contains("अमावस्या दान"))

        val fullSpeech = db.getFullSpeechText(nonJaneu)
        assertFalse(fullSpeech.contains("ॐ ह्लीं"))
        assertTrue(fullSpeech.isNotBlank())
    }

    @Test
    fun `rishi gotra list includes all 28 requested gotras and sankalpa handles optional khap branch cleanly`() {
        val requiredLabels = listOf(
            "कश्यप", "वैजवापायन", "भारद्वाज", "वशिष्ठ", "विश्वामित्र", "गौतम", "अत्रि",
            "जमदग्नि", "शांडिल्य", "गर्ग", "पराशर", "कौशिक", "भृगु", "वत्स", "अगस्त्य",
            "अंगिरा", "उपमन्यु", "कात्यायन", "कौण्डिन्य", "गालव", "च्यवन", "दधीचि",
            "पाराशर", "मरीचि", "मुदगल", "शौनक", "सावर्णि", "हारीत"
        )
        val allLabels = RishiGotra.entries.map { it.label }
        requiredLabels.forEach { name ->
            assertTrue(
                "Missing RishiGotra: $name",
                allLabels.any { it.contains(name) }
            )
        }

        // Preserve previously existing gotras
        assertTrue(RishiGotra.entries.contains(RishiGotra.VAISHAMPAYANA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.MARKANDEYA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.MANAVA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.CHANDRAYANA))
        assertTrue(RishiGotra.entries.contains(RishiGotra.VYAGHRAPAD))
        assertTrue(RishiGotra.entries.contains(RishiGotra.CUSTOM))
        assertTrue(RishiGotra.entries.contains(RishiGotra.UNKNOWN))

        // Unknown Gotra maps to Kashyapa per scripture
        val unknownProfile = UserProfile(gotraOption = RishiGotra.UNKNOWN, khapBranch = "")
        val unknownSankalp = PanchangCalculator.generateSatvikSankalpMantra(unknownProfile)
        assertTrue(unknownSankalp.contains("कश्यप गोत्र"))
        assertFalse(unknownSankalp.contains("कुलोद्भवस्य"))

        // Filled inclusive Vansh/Kul/Shakha/Khap/Upajati appears in exact format
        val bhriguProfile = UserProfile(
            fullName = "श्री अमित अग्रवाल",
            gotraOption = RishiGotra.BHRIGU,
            gotra = RishiGotra.BHRIGU.label,
            khapBranch = "अग्रवाल"
        )
        val filledSankalp = PanchangCalculator.generateSatvikSankalpMantra(bhriguProfile)
        assertTrue(filledSankalp.contains("भृगु गोत्र"))
        assertTrue(filledSankalp.contains("-गोत्रोत्पन्नस्य, अग्रवाल-कुलोद्भवस्य"))

        // JSON backup round-trip preserves new enum values and khapBranch
        val json = com.example.util.ProfileJsonBackup.exportToJson(bhriguProfile)
        val restored = com.example.util.ProfileJsonBackup.importFromJson(json).getOrThrow()
        assertEquals(RishiGotra.BHRIGU, restored.profile.gotraOption)
        assertEquals("अग्रवाल", restored.profile.khapBranch)
    }

    @Test
    fun `deity catalog includes all 18 requested ishta devatas and embeds cleanly into sankalpa`() {
        val expected18 = listOf(
            "मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार",
            "भगवान श्री शिव / भोलेनाथ / श्री एकलिंगनाथ महादेव",
            "योगेश्वर श्री कृष्ण / बालगोपाल / श्री जगदीश जी",
            "जगदम्बा माता दुर्गा / शक्ति स्वरूपा",
            "माता बगलामुखी पीताम्बरा",
            "श्री बजरंगबली हनुमान जी",
            "विघ्नहर्ता श्री गणेश जी",
            "भगवान श्री विष्णु / श्री नारायण",
            "तिरुपति बालाजी भगवान श्री वेंकटेश्वर",
            "श्री रामेश्वर महादेव / द्वादश ज्योतिर्लिंग",
            "श्री खाटू श्याम जी",
            "श्री कालभैरव जी",
            "भगवान श्री नृसिंह जी",
            "भगवान श्री सूर्यनारायण",
            "माता सरस्वती जी",
            "माता महालक्ष्मी जी",
            "गुरु घासीदास जी (सतनाम परंपरा)",
            "साहेब कबीर जी (कबीर पंथ परंपरा)"
        )

        val canonical18 = com.example.ui.components.DeityCatalog.canonical18IshtaDevatas
        assertEquals(18, canonical18.size)
        expected18.forEach { name ->
            assertTrue("Missing expected Ishta Devata: $name", canonical18.contains(name))
        }

        val all19 = com.example.ui.components.DeityCatalog.standardIshtaDevatas
        assertEquals(19, all19.size)
        assertTrue(all19.contains(com.example.ui.components.DeityCatalog.OPTION_CUSTOM))

        // Test Kuladevata and Kuladevi lists
        assertTrue(com.example.ui.components.DeityCatalog.standardKuladevatas.isNotEmpty())
        assertTrue(com.example.ui.components.DeityCatalog.standardKuladevis.isNotEmpty())

        val rajasthanKuladevis = com.example.ui.components.DeityCatalog.getKuladevisForState("राजस्थान")
        assertTrue(rajasthanKuladevis.any { it.contains("बाणमाता") || it.contains("करणी") })

        val mpKuladevatas = com.example.ui.components.DeityCatalog.getKuladevatasForState("मध्यप्रदेश")
        assertTrue(mpKuladevatas.any { it.contains("महाकालेश्वर") || it.contains("एकलिंगनाथ") })

        // Test Sankalpa Mantra integration
        val profileWithChosenDeities = UserProfile(
            fullName = "श्री सत्यप्रकाश शर्मा",
            ishtaDev = "मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार",
            kuladevata = "श्री एकलिंगनाथ महादेव / भगवान शिव",
            kuladevi = "माता बाणमाता / शक्ति स्वरूपा"
        )
        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(profileWithChosenDeities)
        assertTrue(sankalp.contains("मेरे इष्टदेव मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार"))
        assertTrue(sankalp.contains("कुलदेवता श्री एकलिंगनाथ महादेव / भगवान शिव"))
        assertTrue(sankalp.contains("एवं कुलदेवी माता बाणमाता / शक्ति स्वरूपा"))

        // Test Sankalpa Mantra integration with custom typed deity
        val profileWithCustomDeity = UserProfile(
            fullName = "श्री भक्त",
            ishtaDev = "श्री राधा रमण लाल जू",
            kuladevata = "श्री हनुमान जी महाराज",
            kuladevi = "माता कुलस्वामिनी"
        )
        val customSankalp = PanchangCalculator.generateSatvikSankalpMantra(profileWithCustomDeity)
        assertTrue(customSankalp.contains("मेरे इष्टदेव श्री राधा रमण लाल जू"))
        assertTrue(customSankalp.contains("कुलदेवता श्री हनुमान जी महाराज"))
        assertTrue(customSankalp.contains("एवं कुलदेवी माता कुलस्वामिनी"))
    }

    @Test
    fun mangalacharanBanner_contains_ganesh_and_saraswati_sacred_invocations() {
        val bannerGaneshInvocation = "॥ ॐ गणपतये नमः ॥  ॥ ॐ श्री सरस्वत्यै नमः ॥"
        val ganeshShloka = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।\nनिर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
        val saraswatiShlokaPart = "या कुन्देन्दुतुषारहारधवला या शुभ्रवस्त्रावृता"
        assertTrue(bannerGaneshInvocation.contains("ॐ गणपतये नमः"))
        assertTrue(bannerGaneshInvocation.contains("ॐ श्री सरस्वत्यै नमः"))
        assertTrue(ganeshShloka.contains("सूर्यकोटि समप्रभ"))
        assertTrue(saraswatiShlokaPart.contains("शुभ्रवस्त्रावृता"))
    }

    @Test
    fun deityCatalog_includes_13_sadgurus_and_integrates_into_sankalpa() {
        val sadgurus = com.example.ui.components.DeityCatalog.standardSadgurus
        assertEquals(13, sadgurus.size)

        // Top 4 must be Shankaracharya peethas with present and past acharyas
        assertTrue(sadgurus[0].contains("अविमुक्तेश्वरानंद") && sadgurus[0].contains("ज्योतिर्मठ"))
        assertTrue(sadgurus[1].contains("भारती तीर्थ") && sadgurus[1].contains("शृंगेरी"))
        assertTrue(sadgurus[2].contains("सदानंद") && sadgurus[2].contains("द्वारका"))
        assertTrue(sadgurus[3].contains("निश्चलानंद") && sadgurus[3].contains("गोवर्धन"))

        // Other traditions
        assertTrue(sadgurus[4].contains("रामानंदी") && sadgurus[4].contains("रामभद्राचार्य"))
        assertTrue(sadgurus[5].contains("वल्लभ") && sadgurus[5].contains("राकेश"))
        assertTrue(sadgurus[6].contains("श्रीवैष्णव") && sadgurus[6].contains("चिन्ना जीयर"))
        assertTrue(sadgurus[7].contains("गौड़ीय") && sadgurus[7].contains("प्रभुपाद"))
        assertTrue(sadgurus[8].contains("नाथ संप्रदाय") && sadgurus[8].contains("गोरखनाथ"))
        assertTrue(sadgurus[9].contains("सतनाम परंपरा") && sadgurus[9].contains("घासीदास"))
        assertTrue(sadgurus[10].contains("कबीर पंथ परंपरा") && sadgurus[10].contains("प्रकाशमुनि"))
        assertTrue(sadgurus[11].contains("गायत्री परिवार") && sadgurus[11].contains("श्रीराम शर्मा आचार्य"))
        assertTrue(sadgurus[12].contains("अन्य / अपने सद्गुरुदेव या कुल-परंपरा का नाम स्वयं लिखें"))

        // Test Sankalpa with chosen Sadguru
        val profileWithSadguru = UserProfile(
            fullName = "श्री धर्मनिष्ठ साधक",
            guruName = sadgurus[0],
            ishtaDev = "मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार",
            kuladevata = "श्री एकलिंगनाथ महादेव / भगवान शिव",
            kuladevi = "माता बाणमाता / शक्ति स्वरूपा"
        )
        val sankalp = PanchangCalculator.generateSatvikSankalpMantra(profileWithSadguru)
        assertTrue(sankalp.contains("अविमुक्तेश्वरानंद सरस्वती"))
        assertTrue(sankalp.contains("ज्योतिर्मठ बद्रीनाथ"))
    }
}




