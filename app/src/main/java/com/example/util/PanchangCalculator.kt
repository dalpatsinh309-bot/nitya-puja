package com.example.util

import com.example.data.NavratriDevi
import com.example.data.RegionalFestival
import com.example.model.IndianRegions
import com.example.model.RegionalPanchangSystem
import com.example.model.Sampradaya
import com.example.model.UserProfile
import java.util.Calendar

data class PanchangInfo(
    val samvatsaraName: String,
    val vikramSamvat: String,
    val shakaSamvatsara: String,
    val kaliyugaSamvat: String,
    val ayana: String,
    val ritu: String,
    val lunarMonth: String,
    val paksha: String,
    val tithi: String,
    val vara: String,
    val nakshatra: String,
    val yoga: String,
    val karana: String,
    val sunSign: String,
    val moonSign: String,
    val chandraNivasa: String,
    val choghadiyaDay: List<String> = listOf("अमृत (शुभ)", "काल (अशुभ)", "शुभ (उत्तम)", "रोग (मध्यम)", "उद्वेग (सामान्य)", "चर (चल)", "लाभ (उत्तम)", "अमृत (शुभ)"),
    val choghadiyaNight: List<String> = listOf("चर (चल)", "रोग (मध्यम)", "काल (अशुभ)", "लाभ (उत्तम)", "उद्वेग (सामान्य)", "शुभ (उत्तम)", "अमृत (शुभ)", "चर (चल)"),
    val isManuallyAdjusted: Boolean = false,
    val lunarSystem: String = "पूर्णिमान्त प्रणाली",
    val regionalSystemLabel: String = RegionalPanchangSystem.PURNIMANTA_VIKRAM.labelHindi,
    val regionalEraName: String = "",
    val regionalRegionLabel: String = "",
    val regionalNote: String = ""
)

data class TraditionMantraInfo(
    val title: String,
    val mantraText: String,
    val scriptureProof: String,
    val guidanceNote: String
)

enum class WeekdayDishashool(
    val calendarDay: Int,
    val hindiName: String,
    val shortLabel: String,
    val dishashoolDirection: String,
    val pariharUpaya: String,
    val shastricNote: String
) {
    MONDAY(
        calendarDay = Calendar.MONDAY,
        hindiName = "सोमवार",
        shortLabel = "सोम",
        dishashoolDirection = "पूर्व दिशा (East)",
        pariharUpaya = "दर्पण (शीशा) देखकर या अदरक / उड़द खाकर प्रस्थान करें।",
        shastricNote = "सोमवार व शनिवार को पूर्व दिशा में दिशाशूल रहता है।"
    ),
    TUESDAY(
        calendarDay = Calendar.TUESDAY,
        hindiName = "मंगलवार",
        shortLabel = "मंगल",
        dishashoolDirection = "उत्तर दिशा (North)",
        pariharUpaya = "गुड़ या धनिया खाकर प्रस्थान करें।",
        shastricNote = "मंगलवार व बुधवार को उत्तर दिशा में दिशाशूल रहता है।"
    ),
    WEDNESDAY(
        calendarDay = Calendar.WEDNESDAY,
        hindiName = "बुधवार",
        shortLabel = "बुध",
        dishashoolDirection = "उत्तर दिशा (North)",
        pariharUpaya = "गुड़ या धनिया (तथा तिल) खाकर प्रस्थान करें।",
        shastricNote = "मंगलवार व बुधवार को उत्तर दिशा में दिशाशूल रहता है।"
    ),
    THURSDAY(
        calendarDay = Calendar.THURSDAY,
        hindiName = "गुरुवार",
        shortLabel = "गुरु",
        dishashoolDirection = "दक्षिण दिशा (South)",
        pariharUpaya = "दही या जीरा खाकर प्रस्थान करें।",
        shastricNote = "गुरुवार को दक्षिण दिशा में दिशाशूल रहता है।"
    ),
    FRIDAY(
        calendarDay = Calendar.FRIDAY,
        hindiName = "शुक्रवार",
        shortLabel = "शुक्र",
        dishashoolDirection = "पश्चिम दिशा (West)",
        pariharUpaya = "दलिया, घी या पान खाकर प्रस्थान करें।",
        shastricNote = "रविवार व शुक्रवार को पश्चिम दिशा में दिशाशूल रहता है।"
    ),
    SATURDAY(
        calendarDay = Calendar.SATURDAY,
        hindiName = "शनिवार",
        shortLabel = "शनि",
        dishashoolDirection = "पूर्व दिशा (East)",
        pariharUpaya = "दर्पण (शीशा) देखकर या अदरक / उड़द खाकर प्रस्थान करें।",
        shastricNote = "सोमवार व शनिवार को पूर्व दिशा में दिशाशूल रहता है।"
    ),
    SUNDAY(
        calendarDay = Calendar.SUNDAY,
        hindiName = "रविवार",
        shortLabel = "रवि",
        dishashoolDirection = "पश्चिम दिशा (West)",
        pariharUpaya = "दलिया, घी या पान खाकर प्रस्थान करें।",
        shastricNote = "रविवार व शुक्रवार को पश्चिम दिशा में दिशाशूल रहता है।"
    )
}

enum class SwarodayaNadiOption(
    val id: String,
    val title: String,
    val shortLabel: String,
    val natureLabel: String,
    val footInstruction: String,
    val suitability: String
) {
    IDA_LEFT(
        id = "ida",
        title = "बायाँ स्वर (इड़ा / चन्द्र नाड़ी - शीतल)",
        shortLabel = "बायाँ स्वर (इड़ा)",
        natureLabel = "चन्द्र नाड़ी · शीतल एवं सौम्य",
        footInstruction = "पहले बायाँ पैर (Left Foot) घर से बाहर रखें।",
        suitability = "शुभ, शांत, व्यापारिक वार्ता और स्थिर कार्यों के लिए उत्तम।"
    ),
    PINGALA_RIGHT(
        id = "pingala",
        title = "दायाँ स्वर (पिंगला / सूर्य नाड़ी - उष्ण)",
        shortLabel = "दायाँ स्वर (पिंगला)",
        natureLabel = "सूर्य नाड़ी · उष्ण एवं तेजस्वी",
        footInstruction = "पहले दायाँ पैर (Right Foot) घर से बाहर रखें।",
        suitability = "लंबी यात्रा, वाहन चालन, पराक्रम और कठिन कार्यों के लिए उत्तम।"
    ),
    SUSHUMNA_BOTH(
        id = "sushumna",
        title = "दोनों स्वर समान (सुषुम्ना नाड़ी)",
        shortLabel = "दोनों स्वर (सुषुम्ना)",
        natureLabel = "मध्य नाड़ी · ध्यान एवं स्थिरता",
        footInstruction = "तुरंत प्रस्थान न करें — कुछ क्षण रुककर किसी एक स्वर के चलने पर ही यात्रा आरंभ करें।",
        suitability = "केवल भगवान का ध्यान व नाम जप करें; स्वर बदलने पर प्रस्थान करें।"
    )
}

object PanchangCalculator {

    val istTimeZone: java.util.TimeZone = AstronomicalPanchangEngine.IST_TIME_ZONE

    fun getWeekdayDishashool(
        calendarDay: Int = AstronomicalPanchangEngine.istCalendar().get(Calendar.DAY_OF_WEEK)
    ): WeekdayDishashool {
        return WeekdayDishashool.entries.firstOrNull { it.calendarDay == calendarDay } ?: WeekdayDishashool.MONDAY
    }

    val vidishaAndYoginiRules: String = buildString {
        appendLine("चारों विदिशाएं (कोण विचार):")
        appendLine("• ईशान (उत्तर-पूर्व): सोम, मंगल, बुध, शनि को मिश्रित विचार (आवश्यक होने पर परिहार कर जाएं)।")
        appendLine("• आग्नेय (दक्षिण-पूर्व): सोम, गुरु, शनि को मिश्रित विचार (परिहार सहित शुभ)।")
        appendLine("• नैऋत्य (दक्षिण-पश्चिम): रवि, गुरु, शुक्र को मिश्रित विचार (परिहार सहित शुभ)।")
        appendLine("• वायव्य (उत्तर-पश्चिम): रवि, मंगल, बुध, शुक्र को मिश्रित विचार (परिहार सहित शुभ)।")
        append("योगिनी वास नियम: सन्मुख (सामने की) योगिनी यात्रा में त्याज्य है; बाईं (वाम) तथा पीछे (पृष्ठ) की योगिनी यात्रा में शुभ एवं फलदायी होती है।")
    }

    private val samvatsaras = listOf(
        "प्रभव", "विभव", "शुक्ल", "प्रमोद", "प्रजापति", "अंगिरा", "श्रीमुख", "भाव", "युवा", "धाता",
        "ईश्वर", "बहुधान्य", "प्रमाथी", "विक्रम", "वृष", "चित्रभानु", "सुभानु", "तारण", "पार्थिव", "व्यय",
        "सर्वजित", "सर्वधारी", "विरोधी", "विकृति", "खर", "नन्दन", "विजय", "जय", "मन्मथ", "दुर्मुख",
        "हेमलम्ब", "विलम्बी", "विकारी", "शार्वरी", "प्लव", "शुभकृत", "शोभन", "क्रोधी", "विश्वावसु", "पराभव",
        "प्लवंग", "कीलक", "सौम्य", "साधारण", "विरोधकृत", "परिधावी", "प्रमादी", "आनन्द", "राक्षस", "नल",
        "पिंगल", "कालयुक्त", "सिद्धार्थी", "रौद्र", "दुर्मति", "दुन्दुभि", "रुधिरोद्गारी", "रक्ताक्ष", "क्रोधन", "अक्षय"
    )

    private val nakshatras = listOf(
        "अश्विनी नक्षत्र", "भरणी नक्षत्र", "कृत्तिका नक्षत्र", "रोहिणी नक्षत्र", "मृगशीर्ष नक्षत्र", "आर्द्रा नक्षत्र",
        "पुनर्वसु नक्षत्र", "पुष्य नक्षत्र", "आश्लेषा नक्षत्र", "मघा नक्षत्र", "पूर्वा फाल्गुनी नक्षत्र", "उत्तरा फाल्गुनी नक्षत्र",
        "हस्त नक्षत्र", "चित्रा नक्षत्र", "स्वाति नक्षत्र", "विशाखा नक्षत्र", "अनुराधा नक्षत्र", "ज्येष्ठा नक्षत्र",
        "मूल नक्षत्र", "पूर्वा आषाढ़ा नक्षत्र", "उत्तरा आषाढ़ा नक्षत्र", "श्रवण नक्षत्र", "धनिष्ठा नक्षत्र", "शतभिषा नक्षत्र",
        "पूर्वा भाद्रपदा नक्षत्र", "उत्तरा भाद्रपदा नक्षत्र", "रेवती नक्षत्र"
    )

    private val yogas = listOf(
        "विष्कुंभ योग", "प्रीति योग", "आयुष्मान योग", "सौभाग्य योग", "शोभन योग", "अतिगंड योग",
        "सुकर्मा योग", "धृति योग", "शूल योग", "गंड योग", "वृद्धि योग", "ध्रुव योग",
        "व्याघात योग", "हर्षण योग", "वज्र योग", "सिद्धि योग", "व्यतिपात योग", "वरीयान् योग",
        "परिघ योग", "शिव योग", "सिद्ध योग", "साध्य योग", "शुभ योग", "शुक्ल योग",
        "ब्रह्म योग", "ऐन्द्र योग", "वैधृति योग"
    )

    private val karanas = listOf(
        "बव करण", "बालव करण", "कौलव करण", "तैतिल करण", "गर करण", "वणिज करण",
        "विष्टि (भद्रा) करण", "शकुनि करण", "चतुष्पाद् करण", "नाग करण", "किंस्तुघ्न करण"
    )

    private val rashis = listOf(
        "मेष राशि", "वृषभ राशि", "मिथुन राशि", "कर्क राशि", "सिंह राशि", "कन्या राशि",
        "तुला राशि", "वृश्चिक राशि", "धनु राशि", "मकर राशि", "कुंभ राशि", "मीन राशि"
    )

    // Chaitra-indexed (0 = चैत्र .. 8 = मार्गशीर्ष .. 11 = फाल्गुन) to match AstronomicalPanchangEngine
    private val lunarMonthsChaitra = listOf(
        "चैत्र मास", "वैशाख मास", "ज्येष्ठ मास", "आषाढ़ मास",
        "श्रावण मास", "भाद्रपद मास", "आश्विन मास", "कार्तिक मास",
        "मार्गशीर्ष मास", "पौष मास", "माघ मास", "फाल्गुन मास"
    )

    private val ritusByBiMonth = listOf(
        "वसन्त ऋतु", "ग्रीष्म ऋतु", "वर्षा ऋतु", "शरद ऋतु", "हेमन्त ऋतु", "शिशिर ऋतु"
    )

    private val baseTithiNames = listOf(
        "प्रतिपदा तिथि", "द्वितीया तिथि", "तृतीया तिथि", "चतुर्थी तिथि", "पञ्चमी तिथि",
        "षष्ठी तिथि", "सप्तमी तिथि", "अष्टमी तिथि", "नवमी तिथि", "दशमी तिथि",
        "एकादशी तिथि", "द्वादशी तिथि", "त्रयोदशी तिथि", "चतुर्दशी तिथि"
    )

    // Classical Vedic Choghadiya order (Sun, Venus, Mercury, Moon, Saturn, Jupiter, Mars)
    private val choghadiyaOrder = listOf(
        "उद्वेग (सामान्य)",
        "चर (चल)",
        "लाभ (उत्तम)",
        "अमृत (शुभ)",
        "काल (अशुभ)",
        "शुभ (उत्तम)",
        "रोग (मध्यम)"
    )

    // Exposed immutable option lists for one-touch Manual Panchang Edit pickers
    val lunarSystemOptions: List<String> = RegionalPanchangSystem.entries.map { it.systemKey }
    val pakshaOptions: List<String> = listOf("शुक्ल पक्ष", "कृष्ण पक्ष")
    val varaOptions: List<String> = listOf(
        "रविवासरे / भानुवासरे",
        "सोमवासरे / इन्दुवासरे",
        "मङ्गलवासरे / भौमवासरे",
        "बुधवासरे / सौम्यवासरे",
        "गुरुवासरे / बृहस्पतिवासरे",
        "शुक्रवासरे / भृगुवासरे",
        "शनिवासरे / स्थिरवासरे"
    )
    val nakshatraOptions: List<String> = nakshatras
    val yogaOptions: List<String> = yogas
    val karanaOptions: List<String> = karanas
    val rashiOptions: List<String> = rashis
    val lunarMonthOptions: List<String> = lunarMonthsChaitra
    val chandraNivasaOptions: List<String> = listOf(
        "पूर्व दिशा (शुभ)",
        "दक्षिण दिशा (शुभ)",
        "पश्चिम दिशा (शुभ)",
        "उत्तर दिशा (शुभ)"
    )

    fun tithiOptionsForPaksha(paksha: String): List<String> {
        val last = if (paksha.contains("कृष्ण")) "अमावस्या तिथि" else "पूर्णिमा तिथि"
        return baseTithiNames + last
    }

    private fun chandraNivasaForMoonRashi(moonSignIndex: Int): String = when (moonSignIndex) {
        0, 4, 8 -> "पूर्व दिशा (शुभ)"
        1, 5, 9 -> "दक्षिण दिशा (शुभ)"
        2, 6, 10 -> "पश्चिम दिशा (शुभ)"
        else -> "उत्तर दिशा (शुभ)"
    }

    private fun varaLabelForCalendarDay(dayOfWeek: Int): String = when (dayOfWeek) {
        Calendar.SUNDAY -> "रविवासरे / भानुवासरे"
        Calendar.MONDAY -> "सोमवासरे / इन्दुवासरे"
        Calendar.TUESDAY -> "मङ्गलवासरे / भौमवासरे"
        Calendar.WEDNESDAY -> "बुधवासरे / सौम्यवासरे"
        Calendar.THURSDAY -> "गुरुवासरे / बृहस्पतिवासरे"
        Calendar.FRIDAY -> "शुक्रवासरे / भृगुवासरे"
        else -> "शनिवासरे / स्थिरवासरे"
    }

    private fun buildWeekdayChoghadiya(dayOfWeek: Int): Pair<List<String>, List<String>> {
        // Day Choghadiya start index in choghadiyaOrder (Sun=0, Mon=3, Tue=6, Wed=2, Thu=5, Fri=1, Sat=4)
        val dayStart = when (dayOfWeek) {
            Calendar.SUNDAY -> 0
            Calendar.MONDAY -> 3
            Calendar.TUESDAY -> 6
            Calendar.WEDNESDAY -> 2
            Calendar.THURSDAY -> 5
            Calendar.FRIDAY -> 1
            else -> 4
        }
        // Night Choghadiya shifts by +5 slots per Vedic tradition (e.g., Sun night starts with शुभ=5)
        val nightStart = when (dayOfWeek) {
            Calendar.SUNDAY -> 5
            Calendar.MONDAY -> 1
            Calendar.TUESDAY -> 4
            Calendar.WEDNESDAY -> 0
            Calendar.THURSDAY -> 3
            Calendar.FRIDAY -> 6
            else -> 2
        }
        val dayList = List(8) { idx -> choghadiyaOrder[(dayStart + idx) % 7] }
        val nightList = List(8) { idx -> choghadiyaOrder[(nightStart + idx) % 7] }
        return dayList to nightList
    }

    private fun resolveSystemFromKey(key: String): RegionalPanchangSystem {
        RegionalPanchangSystem.entries.firstOrNull {
            it.systemKey == key || it.labelHindi == key
        }?.let { return it }
        return when {
            key.contains("बङ्गाब्द") || key.contains("बंगाली") || key.contains("bangabda", ignoreCase = true) -> RegionalPanchangSystem.BANGABDA
            key.contains("भास्कराब्द") || key.contains("असमिया") || key.contains("bhaskarabda", ignoreCase = true) -> RegionalPanchangSystem.BHASKARABDA
            key.contains("कोल्लम्") || key.contains("मलयालम") || key.contains("kollam", ignoreCase = true) -> RegionalPanchangSystem.KOLLAM_ERA
            key.contains("तमिळ") || key.contains("तमिल") || key.contains("tamil", ignoreCase = true) -> RegionalPanchangSystem.TAMIL_PANCHANGAM
            key.contains("अमान्त") || key.contains("amanta", ignoreCase = true) -> RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA
            else -> RegionalPanchangSystem.PURNIMANTA_VIKRAM
        }
    }

    private fun computeRegionalEraText(
        system: RegionalPanchangSystem,
        istCal: Calendar,
        snap: AstronomicalPanchangEngine.Snapshot,
        samvatsaraStr: String
    ): String {
        val gregYear = istCal.get(Calendar.YEAR)
        val gregMonth = istCal.get(Calendar.MONTH)
        val isBeforeMeshaSankranti =
            gregMonth < Calendar.APRIL || (gregMonth == Calendar.APRIL && snap.sunRashiIndex == 11)
        val isBeforeSimhaSankranti =
            gregMonth < Calendar.AUGUST || (gregMonth == Calendar.AUGUST && snap.sunRashiIndex == 3)
        return when (system) {
            RegionalPanchangSystem.BANGABDA -> {
                val bangabdaYear = if (isBeforeMeshaSankranti) gregYear - 594 else gregYear - 593
                "बङ्गाब्द $bangabdaYear (बंगाली पञ्जिका)"
            }
            RegionalPanchangSystem.BHASKARABDA -> {
                val bhaskarabdaYear = if (isBeforeMeshaSankranti) gregYear - 594 else gregYear - 593
                "भास्कराब्द $bhaskarabdaYear (असमिया पञ्जिका)"
            }
            RegionalPanchangSystem.KOLLAM_ERA -> {
                val kollamYear = if (isBeforeSimhaSankranti) gregYear - 825 else gregYear - 824
                "कोल्लम् वर्ष $kollamYear (मलयालम)"
            }
            RegionalPanchangSystem.TAMIL_PANCHANGAM -> {
                "तमिळ पञ्चाङ्गम् ($samvatsaraStr)"
            }
            RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA -> {
                "अमान्त विक्रम संवत् ${snap.vikramYear} / शक ${snap.shakaYear}"
            }
            RegionalPanchangSystem.PURNIMANTA_VIKRAM -> ""
        }
    }

    fun getTodayPanchang(
        overrides: Map<String, String>? = null,
        calendar: Calendar = AstronomicalPanchangEngine.istCalendar(),
        profile: UserProfile? = null
    ): PanchangInfo {
        val istCal = AstronomicalPanchangEngine.istCalendar(calendar.timeInMillis)
        val snap = AstronomicalPanchangEngine.compute(istCal)
        val dayOfWeek = istCal.get(Calendar.DAY_OF_WEEK)

        val resolvedRegion = profile?.let { IndianRegions.findRegion(it.state) }
        val autoSystem = if (profile != null) {
            IndianRegions.getPanchangSystemForLocation(profile.state, profile.city)
        } else {
            RegionalPanchangSystem.PURNIMANTA_VIKRAM
        }

        val overrideSystemKey = overrides?.get("lunarSystem")?.takeIf { it.isNotBlank() }
        val activeSystem = if (overrideSystemKey != null) {
            resolveSystemFromKey(overrideSystemKey)
        } else {
            autoSystem
        }
        val selectedSystem = overrideSystemKey ?: activeSystem.systemKey
        val isAmanta = activeSystem.isAmantaLunar
        val useShakaSamvatsara = activeSystem == RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA ||
            activeSystem == RegionalPanchangSystem.TAMIL_PANCHANGAM ||
            activeSystem == RegionalPanchangSystem.KOLLAM_ERA
        val activeSamvatsaraIdx = if (useShakaSamvatsara) snap.samvatsaraIndex else snap.vikramSamvatsaraIndex
        val samvatsaraStr = "${samvatsaras[activeSamvatsaraIdx]} नाम संवत्सर"
        val vikram = "विक्रम संवत् ${snap.vikramYear}"
        val shaka = "शालिवाहन शक ${snap.shakaYear}"
        val kali = "कलियुग संवत् ${snap.kaliyugaYear}"

        // Makara..Mithuna (9,10,11,0,1,2) = Uttarayana; Karka..Dhanu (3..8) = Dakshinayana
        val isUttarayana = snap.sunRashiIndex >= 9 || snap.sunRashiIndex <= 2
        val ayanaStr = if (isUttarayana) "उत्तरायण" else "दक्षिणायन"

        val rituStr = ritusByBiMonth[(snap.amantaMonthIndex / 2).coerceIn(0, 5)]

        val monthIdx = if (isAmanta) snap.amantaMonthIndex else snap.purnimantaMonthIndex
        val adhikaPrefix = if (snap.isAdhikaMaas) "अधिक " else ""
        val lunarComputed = "$adhikaPrefix${lunarMonthsChaitra[monthIdx]} ($selectedSystem)"

        val regionalEraText = computeRegionalEraText(activeSystem, istCal, snap, samvatsaraStr)

        val pakshaStr = if (snap.isShuklaPaksha) "शुक्ल पक्ष" else "कृष्ण पक्ष"
        val tithiStr = when {
            snap.pakshaTithiIndex < 14 -> baseTithiNames[snap.pakshaTithiIndex]
            snap.isShuklaPaksha -> "पूर्णिमा तिथि"
            else -> "अमावस्या तिथि"
        }

        val varaStr = varaLabelForCalendarDay(dayOfWeek)
        val nakshatraStr = nakshatras[snap.nakshatraIndex]
        val yogaStr = yogas[snap.yogaIndex]
        val karanaStr = karanas[snap.karanaTableIndex]

        val sunSignStr = rashis[snap.sunRashiIndex]
        val moonSignStr = rashis[snap.moonRashiIndex]
        val chandraNivasaStr = chandraNivasaForMoonRashi(snap.moonRashiIndex)
        val (dayChoghadiya, nightChoghadiya) = buildWeekdayChoghadiya(dayOfWeek)

        val effectiveMoonSign = overrides?.get("moonSign")?.takeIf { it.isNotBlank() } ?: moonSignStr
        val autoChandraNivasa = rashiOptions.indexOf(effectiveMoonSign).let { idx ->
            if (idx >= 0) chandraNivasaForMoonRashi(idx) else chandraNivasaStr
        }

        val hasAnyOverride = !overrides.isNullOrEmpty() && overrides.values.any { it.isNotBlank() }

        return PanchangInfo(
            samvatsaraName = overrides?.get("samvatsaraName")?.takeIf { it.isNotBlank() } ?: samvatsaraStr,
            vikramSamvat = overrides?.get("vikramSamvat")?.takeIf { it.isNotBlank() } ?: vikram,
            shakaSamvatsara = overrides?.get("shakaSamvatsara")?.takeIf { it.isNotBlank() } ?: shaka,
            kaliyugaSamvat = overrides?.get("kaliyugaSamvat")?.takeIf { it.isNotBlank() } ?: kali,
            ayana = overrides?.get("ayana")?.takeIf { it.isNotBlank() } ?: ayanaStr,
            ritu = overrides?.get("ritu")?.takeIf { it.isNotBlank() } ?: rituStr,
            lunarMonth = overrides?.get("lunarMonth")?.takeIf { it.isNotBlank() } ?: lunarComputed,
            paksha = overrides?.get("paksha")?.takeIf { it.isNotBlank() } ?: pakshaStr,
            tithi = overrides?.get("tithi")?.takeIf { it.isNotBlank() } ?: tithiStr,
            vara = overrides?.get("vara")?.takeIf { it.isNotBlank() } ?: varaStr,
            nakshatra = overrides?.get("nakshatra")?.takeIf { it.isNotBlank() } ?: nakshatraStr,
            yoga = overrides?.get("yoga")?.takeIf { it.isNotBlank() } ?: yogaStr,
            karana = overrides?.get("karana")?.takeIf { it.isNotBlank() } ?: karanaStr,
            sunSign = overrides?.get("sunSign")?.takeIf { it.isNotBlank() } ?: sunSignStr,
            moonSign = effectiveMoonSign,
            chandraNivasa = overrides?.get("chandraNivasa")?.takeIf { it.isNotBlank() } ?: autoChandraNivasa,
            choghadiyaDay = dayChoghadiya,
            choghadiyaNight = nightChoghadiya,
            isManuallyAdjusted = hasAnyOverride,
            lunarSystem = selectedSystem,
            regionalSystemLabel = activeSystem.labelHindi,
            regionalEraName = regionalEraText,
            regionalRegionLabel = resolvedRegion?.displayLabel ?: (profile?.state ?: ""),
            regionalNote = resolvedRegion?.regionalNote.orEmpty()
        )
    }

    fun getTraditionalSandhyaMantra(profile: UserProfile): TraditionMantraInfo {
        return if (profile.hasYajnopavita) {
            TraditionMantraInfo(
                title = "वैदिक संध्या गायत्री मंत्र (यज्ञोपवीत धारक हेतु)",
                mantraText = "ॐ भूर्भुवः स्वः तत्सवितुर्वरेण्यं भर्गो देवस्य धीमहि। धियो यो नः प्रचोदयात्॥\n(संप्रदाय इष्ट मंत्र: ${profile.sampradaya.primaryMantra})",
                scriptureProof = "📖 शास्त्र प्रमाण: ऋग्वेद (३.६२.१०) एवं यजुर्वेद",
                guidanceNote = "यज्ञोपवीत धारण करने वाले साधकों के लिए वैदिक गायत्री जप एवं संप्रदाय-मंत्र शास्त्रसम्मत है।"
            )
        } else {
            val puranicText = when (profile.sampradaya) {
                Sampradaya.SHAIVA -> "ॐ नमः शिवाय॥ तथा शिव गायत्री: ॐ तत्पुरुषाय विद्महे महादेवाय धीमहि। तन्नो रुद्रः प्रचोदयात्॥"
                Sampradaya.VAISHNAVA -> "ॐ नमो भगवते वासुदेवाय॥ तथा विष्णु गायत्री: ॐ नारायणाय विद्महे वासुदेवाय धीमहि। तन्नो विष्णुः प्रचोदयात्॥"
                Sampradaya.SHAKTA -> "ॐ ऐं ह्रीं क्लीं चामुण्डायै विच्चे॥ तथा शक्ति स्तुति: सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके। शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
                Sampradaya.GANAPATYA -> "ॐ गं गणपतये नमः॥ तथा गणेश गायत्री: ॐ एकदन्ताय विद्महे वक्रतुण्डाय धीमहि। तन्नो दन्ती प्रचोदयात्॥"
                Sampradaya.VALMIKI_PARAMPARA -> "ॐ श्री वाल्मीकि-गुरवे नमः॥ आश्विन पूर्णिमा (वाल्मीकि जयंती) एवं प्रभु श्रीराम स्मरण सहित आदिकवि महर्षि वाल्मीकि जी की वंदना॥"
                Sampradaya.RAVIDAS_PARAMPARA -> "ॐ श्री गुरु रविदासाय नमः॥ माघ पूर्णिमा (रविदास जयंती) एवं समता-भक्ति भाव सहित सद्गुरु संत रविदास जी महाराज की वंदना॥"
                Sampradaya.VISHWAKARMA_PARAMPARA -> "ॐ श्री विश्वकर्मणे नमः॥ आदिशिल्पी एवं सृष्टि के महान शिल्प-देव भगवान श्री विश्वकर्मा जी की वंदना॥"
                Sampradaya.SATNAMI -> "सतनाम साहेब। जय सतनाम — गुरु घासीदास बाबा जी व श्वेत ध्वज (जैतखाम) स्मरण, अहिंसक सात्त्विक मन से सतनाम परब्रह्म का ध्यान॥"
                Sampradaya.KABIR_PANTH -> "साहेब बंदगी। सद्गुरु कबीर साहेब एवं धर्मदास साहेब वंदना — बीजक साखी व सात्त्विक आरती स्मरण॥"
                Sampradaya.NAMDEV_PARAMPARA -> "ॐ श्री संत नामदेवाय नमः · जय विठ्ठल॥ संत शिरोमणि श्री नामदेव जी महाराज की भक्ति वंदना॥"
                Sampradaya.SEN_PARAMPARA -> "ॐ श्री संत सेनाय नमः॥ भक्त शिरोमणि संत श्री सेन जी महाराज की सात्त्विक वंदना॥"
                Sampradaya.NISHADRAJ_PARAMPARA -> "ॐ श्री निषादराज-गुहाय नमः · जय श्रीराम॥ प्रभु श्रीराम के परम सखा महाराज निषादराज गुह्य जी की वंदना॥"
                Sampradaya.MATA_SHABARI_PARAMPARA -> "ॐ श्री शबरी-मातायै नमः · जय श्रीराम॥ परम भक्त शिरोमणि माता शबरी जी एवं महर्षि मतंग जी की वंदना॥"
                Sampradaya.GOGAJI_PARAMPARA -> "ॐ श्री गोगादेवाय नमः · जय जाहरवीर॥ लोक-रक्षक जाहरवीर श्री गोगाजी महाराज की वंदना॥"
                Sampradaya.BABA_RAMDEV_PARAMPARA -> "ॐ श्री रामदेव-गुरवे नमः · जय बाबे री॥ लोक-देवता श्री बाबा रामदेव जी महाराज (रुणिचा धाम) की वंदना॥"
                Sampradaya.JAIN_SAMAJ -> "जय जिनेन्द्र। श्री णमोकार महामंत्र: णमो अरिहंताणं, णमो सिद्धाणं, णमो आयरियाणं, णमो उवज्झायाणं, णमो लोए सव्वसाहूणं॥ २४ तीर्थंकर भगवान वंदना॥"
                Sampradaya.SIKH_NANAKPANTHI -> "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह। सतनाम श्री वाहेगुरु। इक ओंकार सतनाम करता पुरखु निरभउ निरवैरु अकाल मूरति अजूनी सैभं गुर प्रसादि॥"
                Sampradaya.SMARTA_SHANKAR, Sampradaya.OTHER -> "ॐ नमः शिवाय। ॐ नमो भगवते वासुदेवाय। सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके॥"
            }
            TraditionMantraInfo(
                title = "पौराणिक व नाम मंत्र विधि (बिना यज्ञोपवीत / सार्वभौमिक)",
                mantraText = puranicText,
                scriptureProof = "📖 शास्त्र प्रमाण: शिवपुराण, भागवत पुराण एवं धर्मसिन्धु (पौराणिक मंत्र अधिकार)",
                guidanceNote = "बिना यज्ञोपवीत वाले सनातनी भाई-बहनों व कुलपरंपरा साधकों के लिए वैदिक गायत्री के स्थान पर ये सिद्ध पौराणिक मंत्र पूर्ण फलदायी हैं।"
            )
        }
    }

    private fun formatSamvatsaraLocative(raw: String): String {
        val base = raw.removeSuffix(" नाम संवत्सर").removeSuffix("-नाम-संवत्सरे").trim()
        val sandhiStem = if (base.endsWith("ी")) base.dropLast(1) + "ि" else base
        return "$sandhiStem-नाम-संवत्सरे"
    }

    private fun formatAyanaLocative(raw: String): String = when {
        raw.endsWith("णे") -> raw
        raw.contains("उत्तरायण") -> "उत्तरायणे"
        raw.contains("दक्षिणायन") -> "दक्षिणायने"
        else -> "${raw.trim()}े"
    }

    private fun formatRituLocative(raw: String): String {
        val base = raw.removeSuffix(" ऋतौ").removeSuffix(" ऋतु").trim()
        return "$base ऋतौ"
    }

    private fun formatLunarMonthLocative(raw: String): String {
        val systemSuffix = raw.substringAfter(" (", missingDelimiterValue = "")
            .let { if (it.isNotBlank()) " ($it" else "" }
        val baseMonth = raw.substringBefore(" (").removeSuffix(" मासे").removeSuffix(" मास").trim()
        return "$baseMonth मासे$systemSuffix"
    }

    private fun formatChandraNivasaLocative(raw: String): String {
        val direction = when {
            raw.contains("पूर्व") -> "पूर्व"
            raw.contains("दक्षिण") -> "दक्षिण"
            raw.contains("पश्चिम") -> "पश्चिम"
            raw.contains("उत्तर") -> "उत्तर"
            else -> raw.substringBefore(" ").trim().ifBlank { "पूर्व" }
        }
        return "$direction-दिशा-स्थिते चन्द्रनिवासे सति"
    }

    fun generateSatvikSankalpMantra(
        profile: UserProfile,
        overrides: Map<String, String>? = null,
        calendar: Calendar = AstronomicalPanchangEngine.istCalendar(),
        selectedFestival: RegionalFestival? = null,
        selectedNavratriDevi: NavratriDevi? = null
    ): String {
        val panchang = getTodayPanchang(overrides, calendar, profile)
        val sanskritState = IndianRegions.sanskritStateName(profile.state)
        val sanskritCity = IndianRegions.sanskritCityName(profile.city)
        val gotraToUse = profile.effectiveGotra
        val pravaraNote = if (profile.effectivePravara.isNotBlank()) " (${profile.effectivePravara} प्रवर)" else ""
        val ancestorsSummary = profile.ancestors
            .take(5)
            .joinToString(", ") { it.name }
            .ifBlank { profile.parentsNames }

        val varnaLabel = if (profile.varnaVamsa.isNotBlank()) {
            "${profile.varnaCategory.label} (${profile.varnaVamsa})"
        } else {
            profile.varnaCategory.label
        }

        val peethaMention = if (profile.sampradaya == Sampradaya.SMARTA_SHANKAR) {
            " (${profile.smartaPeetha.peethaName})"
        } else {
            ""
        }

        val vedaShakhaText = profile.vedaShakha.ifBlank { profile.veda.label }
        val khapTrimmed = profile.khapBranch.trim()
        val vanshaNote = if (khapTrimmed.isNotBlank() && profile.vanshaType.isNotBlank()) " (${profile.vanshaType})" else ""

        val samvatsaraLoc = formatSamvatsaraLocative(panchang.samvatsaraName)
        val ayanaLoc = formatAyanaLocative(panchang.ayana)
        val rituLoc = formatRituLocative(panchang.ritu)
        val masaLoc = formatLunarMonthLocative(panchang.lunarMonth)
        val pakshaLoc = "${panchang.paksha.removeSuffix("े").trim()}े"
        val tithiLoc = "${panchang.tithi.removeSuffix(" तिथौ").removeSuffix(" तिथि").trim()} तिथौ"
        val nakshatraLoc = "${panchang.nakshatra.removeSuffix(" नक्षत्रे").removeSuffix(" नक्षत्र").trim()} नक्षत्रे"
        val yogaLoc = "${panchang.yoga.removeSuffix(" योगे").removeSuffix(" योग").trim()} योगे"
        val karanaLoc = "${panchang.karana.removeSuffix(" करणे").removeSuffix(" करण").trim()} करणे"
        val chandraNivasaLoc = formatChandraNivasaLocative(panchang.chandraNivasa)

        return buildString {
            append("ॐ विष्णुर्विष्णुर्विष्णुः श्रीमद्भगवतो महापुरुषस्य विष्णोराज्ञया प्रवर्तमानस्य अद्य ब्रह्मणोऽह्नि द्वितीयपरार्धे श्रीश्वेतवाराहकल्पे वैवस्वतमन्वन्तरे अष्टाविंशतितमे कलियुगे कलिप्रथमचरणे जम्बूद्वीपे भरतखण्डे भारतवर्षे आर्यावर्तैकदेशान्तर्गते ")
            append(sanskritState)
            append("-प्रान्ते ")
            append(sanskritCity)
            append("-क्षेत्रे......")
            append(samvatsaraLoc)
            append(", ")
            append(panchang.vikramSamvat)
            append(", ")
            append(panchang.shakaSamvatsara)
            if (panchang.regionalEraName.isNotBlank() && !panchang.regionalEraName.startsWith("अमान्त विक्रम")) {
                append(", ")
                append(panchang.regionalEraName)
            }
            append(", ")
            append(ayanaLoc)
            append(", ")
            append(rituLoc)
            append(", ")
            append(masaLoc)
            append(", ")
            append(pakshaLoc)
            append(", ")
            append(tithiLoc)
            append(", ")
            append(panchang.vara)
            append(", ")
            append(nakshatraLoc)
            append(", ")
            append(yogaLoc)
            append(", ")
            append(karanaLoc)
            append(", ")
            append(panchang.moonSign)
            append(" स्थिते चन्द्रे, ")
            append(panchang.sunSign)
            append(" स्थिते श्रीसूर्ये, ")
            append(chandraNivasaLoc)
            append("......")
            if (profile.sampradaya.isGreatSaintTradition) {
                append("महान सनातन संत एवं ऋषि परंपरा अंतर्गत ")
            }
            append("${profile.sampradaya.label}$peethaMention अंतर्गत पूज्य कुल-गुरु एवं ऋषि/संत परंपरा ")
            append(profile.effectiveGuruName)
            if (profile.sampradaya.isGreatSaintTradition) {
                append(" (${profile.sampradaya.primaryMantra})")
            }
            append(" के कृपाशीर्वाद से, माता-पिता (${profile.parentsNames}) एवं पूर्वजों ($ancestorsSummary) के पुण्य स्मरण सहित; मम ")
            append(gotraToUse)
            val relMode = profile.effectiveRelationshipMode
            if (khapTrimmed.isNotBlank()) {
                append(
                    if (relMode.isFemaleGrammatical) {
                        "$pravaraNote-गोत्रोत्पन्ना, $khapTrimmed-कुलोद्भवायाः "
                    } else {
                        "$pravaraNote-गोत्रोत्पन्नस्य, $khapTrimmed-कुलोद्भवस्य "
                    }
                )
            } else {
                append(
                    if (relMode.isFemaleGrammatical) {
                        "$pravaraNote-गोत्रोत्पन्ना "
                    } else {
                        "$pravaraNote-गोत्रोत्पन्नः "
                    }
                )
            }
            append("$varnaLabel$vanshaNote, ")
            append(vedaShakhaText)
            append(" (")
            append(profile.upaveda.label)
            append(" परंपरा) ")
            val selfNamePart = profile.fullName.trim().ifBlank { "साधकः" }
            when (relMode) {
                com.example.model.FamilyRelationshipMode.SELF_YAJAMAN -> {
                    append("अहं $selfNamePart मम सकलपरिवारस्य सुख-शान्ति-समृद्धि-आरोग्य-धर्मरक्षार्थं")
                }
                com.example.model.FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI -> {
                    val spousePart = profile.spouseName.trim().ifBlank { "पतिदेवस्य" }
                    append("अहं $selfNamePart मम पत्युः $spousePart च दीर्घायुष्य-आरोग्य-सौभाग्य-सकलपरिवारस्य सुख-शान्ति-समृद्धि-धर्मरक्षार्थं")
                }
                com.example.model.FamilyRelationshipMode.SON -> {
                    append("अहं $selfNamePart मम पित्रोः सकलपरिवारस्य सुख-शान्ति-समृद्धि-आरोग्य-धर्मरक्षार्थं")
                }
                com.example.model.FamilyRelationshipMode.DAUGHTER -> {
                    append("अहं $selfNamePart मम पित्रोः सकलपरिवारस्य सुख-शान्ति-समृद्धि-आरोग्य-धर्मरक्षार्थं")
                }
                com.example.model.FamilyRelationshipMode.YOUNGER_BROTHER -> {
                    append("अहं $selfNamePart मम ज्येष्ठभ्रातुः सकलपरिवारस्य सुख-शान्ति-समृद्धि-आरोग्य-धर्मरक्षार्थं")
                }
            }
            if (selectedFestival != null) {
                append(" विशेषतः आज के पावन पर्व '${selectedFestival.title}' (${selectedFestival.sankalpPurposePhrase}; मुख्य मंत्र: ${selectedFestival.sanskritMantra}) के निमित्त")
            }
            if (selectedNavratriDevi != null) {
                val category = if (selectedNavratriDevi.isGuptaMahavidya) "गुप्त नवरात्रि दस महाविद्या" else "प्रकट नवरात्रि नवदुर्गा"
                append(" तथा $category आराधना के अंतर्गत ${selectedNavratriDevi.tithiLabel} '${selectedNavratriDevi.name}' (${selectedNavratriDevi.sankalpPurposePhrase}; मुख्य मंत्र: ${selectedNavratriDevi.mainMantra}) के निमित्त")
            }
            val ishtaPart = profile.ishtaDev.trim().let {
                if (it.isBlank() || it == "इष्टदेवता" || it.contains("स्वयं लिखें") || it.contains("Custom Input")) "इष्टदेव" else it
            }
            val kuladevataPart = profile.kuladevata.trim().let {
                if (it.isBlank() || it == "कुलदेवता" || it.contains("स्वयं लिखें") || it.contains("Custom Input")) "कुलदेवता" else it
            }
            val kuladeviPart = profile.kuladevi.trim().let {
                if (it.isBlank() || it == "कुलदेवी" || it.contains("स्वयं लिखें") || it.contains("Custom Input")) "कुलदेवी" else it
            }
            append("......मेरे इष्टदेव ")
            append(ishtaPart)
            append(", कुलदेवता ")
            append(kuladevataPart)
            append(" एवं कुलदेवी ")
            append(kuladeviPart)
            append(" तथा स्थान देवता (${profile.sthanaDevata}) एवं ग्राम देवता (${profile.gramDevata}) के प्रीत्यर्थम्, यथाशक्ति, यथाज्ञान, यथोपलब्ध सामग्री द्वारा पूजनं अहं करिष्ये।")
        }
    }

    data class WeekdayFruitOffering(
        val varaHindi: String,
        val deitySanskritDative: String,
        val deityHindi: String,
        val suggestedFruitHindi: String
    )

    fun getWeekdayFruitOfferingDeity(
        calendar: Calendar = AstronomicalPanchangEngine.istCalendar()
    ): WeekdayFruitOffering = when (calendar.get(Calendar.DAY_OF_WEEK)) {
        Calendar.MONDAY -> WeekdayFruitOffering(
            varaHindi = "सोमवार",
            deitySanskritDative = "ॐ श्री साम्बसदाशिवाय नमः",
            deityHindi = "भगवान साम्बसदाशिव एवं चन्द्रदेव",
            suggestedFruitHindi = "केला, सेब, बेल फल या श्वेत मौसमी फल"
        )
        Calendar.TUESDAY -> WeekdayFruitOffering(
            varaHindi = "मंगलवार",
            deitySanskritDative = "ॐ श्री हनुमते नमः",
            deityHindi = "संकटमोचन श्री हनुमान जी एवं मङ्गलदेव",
            suggestedFruitHindi = "केला, नारंगी, अनार या लाल मौसमी फल"
        )
        Calendar.WEDNESDAY -> WeekdayFruitOffering(
            varaHindi = "बुधवार",
            deitySanskritDative = "ॐ श्री महागणपतये नमः",
            deityHindi = "विघ्नहर्ता श्री गणेश जी एवं श्री कृष्ण",
            suggestedFruitHindi = "अमरूद, हरा सेब, केला या मौसमी फल"
        )
        Calendar.THURSDAY -> WeekdayFruitOffering(
            varaHindi = "गुरुवार",
            deitySanskritDative = "ॐ श्री लक्ष्मीनारायणाय बृहस्पतये नमः",
            deityHindi = "श्री हरि विष्णु एवं बृहस्पति देव",
            suggestedFruitHindi = "पीला केला, आम, पपीता या पीला मौसमी फल"
        )
        Calendar.FRIDAY -> WeekdayFruitOffering(
            varaHindi = "शुक्रवार",
            deitySanskritDative = "ॐ श्री महालक्ष्म्यै जगदम्बायै नमः",
            deityHindi = "माता महालक्ष्मी एवं जगदम्बा आदिशक्ति",
            suggestedFruitHindi = "अनार, सेब, श्रीफल (नारियल) या श्वेत/लाल मौसमी फल"
        )
        Calendar.SATURDAY -> WeekdayFruitOffering(
            varaHindi = "शनिवार",
            deitySanskritDative = "ॐ श्री शनैश्चराय हनुमते नमः",
            deityHindi = "श्री शनिदेव एवं श्री हनुमान जी",
            suggestedFruitHindi = "जामुन, काला अंगूर, केला या मौसमी फल"
        )
        else -> WeekdayFruitOffering(
            varaHindi = "रविवार",
            deitySanskritDative = "ॐ श्री सूर्यनारायणाय नमः",
            deityHindi = "भगवान सूर्यनारायण देव",
            suggestedFruitHindi = "अनार, संतरा, सेब या लाल मौसमी फल"
        )
    }
}

