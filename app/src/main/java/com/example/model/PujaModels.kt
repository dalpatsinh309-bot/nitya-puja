package com.example.model

enum class ThemeMode(val labelDevanagari: String) {
    SYSTEM("सिस्टम"),
    LIGHT("प्रातः (उज्ज्वल)"),
    DARK("संध्या (रात्रि)")
}

enum class FamilyMemberRole(val id: String, val labelDevanagari: String) {
    SELF("self", "स्वयं (Self)"),
    DHARMAPATNI("dharmapatni", "धर्मपत्नी (Dharmapatni)"),
    PUTRA("putra", "पुत्र (Putra)"),
    BHAI_BEHEN("bhai_behen", "भाई-बहन (Bhai-Behen)"),
    CHACHERE_BHAI_BEHEN("chachere", "चचेरे भाई-बहन (Chachere)")
}

enum class PujaChapter(
    val id: String,
    val title: String,
    val shortTitle: String
) {
    PURVANG(
        id = "purvang",
        title = "भाग १ : पवित्री, आसन, आचमन, दीप एवं श्री गुरु वंदन",
        shortTitle = "चरण १–५"
    ),
    PITRI_DEV_VANDANA(
        id = "pitri_dev",
        title = "भाग २ : पितृ देव, मंगलाचरण एवं दीपदान",
        shortTitle = "चरण ६–८"
    ),
    ABHISHEK_SHRINGAR(
        id = "abhishek",
        title = "भाग ३ : जलार्पण, वस्त्र, उपवस्त्र एवं श्रृंगार पूजन",
        shortTitle = "चरण ९–११"
    ),
    DHOOP_JAPA(
        id = "dhoop_japa",
        title = "भाग ४ : धूप, रक्षा, नैवेद्य, क्षत्रिय धर्म एवं जप",
        shortTitle = "चरण १२–१४"
    ),
    AARTI_SAMARPAN(
        id = "aarti_samarpan",
        title = "भाग ५ : आरती, पुष्पांजलि एवं क्षमा याचना",
        shortTitle = "चरण १५–१७"
    ),
    PARISHISHTA(
        id = "parishishta",
        title = "परिशिष्ट : वाहन रक्षा एवं संध्याकालीन दीपदान",
        shortTitle = "परिशिष्ट"
    )
}

sealed interface RitualBlock {
    data class Instruction(val text: String) : RitualBlock
    data class Shloka(
        val lines: List<String>,
        val label: String? = null,
        val sandhiVichchhed: String? = null,
        val simpleMeaning: String? = null
    ) : RitualBlock
    data class Mantra(val text: String) : RitualBlock
    data class Note(val text: String) : RitualBlock
    data class SubSection(
        val numberDevanagari: String,
        val title: String,
        val blocks: List<RitualBlock>
    ) : RitualBlock
    data object JapaCounterEmbed : RitualBlock
    data object PranayamaTimerEmbed : RitualBlock
}

data class PujaStep(
    val id: String,
    val stepBadge: String,
    val title: String,
    val ritualTag: String,
    val chapter: PujaChapter,
    val blocks: List<RitualBlock>,
    val hasAartiFlame: Boolean = false,
    val isParishishta: Boolean = false,
    val customSpeechText: String? = null
) {
    val speechText: String by lazy {
        customSpeechText ?: buildString {
            append(title)
            append(". ")
            blocks.forEach { block ->
                appendBlockSpeech(block)
            }
        }
    }
}

data class VahanStep(
    val id: String,
    val stepBadge: String,
    val title: String,
    val subtitle: String,
    val blocks: List<RitualBlock>
) {
    val speechText: String by lazy {
        buildString {
            append(title)
            append(". ")
            blocks.forEach { block ->
                appendBlockSpeech(block)
            }
        }
    }
}

private fun StringBuilder.appendBlockSpeech(block: RitualBlock) {
    when (block) {
        is RitualBlock.Instruction -> append(block.text).append(" ")
        is RitualBlock.Shloka -> {
            block.lines.forEach { line ->
                append(line).append(" ")
            }
        }
        is RitualBlock.Mantra -> append(block.text).append(" ")
        is RitualBlock.Note -> append(block.text).append(" ")
        is RitualBlock.SubSection -> {
            append(block.title).append(". ")
            block.blocks.forEach { appendBlockSpeech(it) }
        }
        is RitualBlock.JapaCounterEmbed -> Unit
        is RitualBlock.PranayamaTimerEmbed -> Unit
    }
}

enum class PujaMode(
    val id: String,
    val labelHindi: String,
    val shortLabel: String
) {
    DETAILED_SHODASHOPACHARA(
        id = "detailed",
        labelHindi = "विस्तृत षोडशोपचार (१८ चरण)",
        shortLabel = "विस्तृत (१८)"
    ),
    SIMPLE_PANCHOPACHARA(
        id = "simple_5",
        labelHindi = "सरल पंचोपचार (५ चरण)",
        shortLabel = "सरल (५)"
    ),
    TRAVEL_VAHAN(
        id = "travel",
        labelHindi = "वाहन एवं यात्रा रक्षा",
        shortLabel = "यात्रा मोड"
    ),
    MANAS_PUJA(
        id = "manas",
        labelHindi = "मानस पूजा (सूतक / अस्वस्थता)",
        shortLabel = "मानस पूजा"
    );

    companion object {
        val simpleFiveStepIds: Set<String> = setOf(
            "charan_4_tilak_deep",
            "charan_5_guru_vandan",
            "charan_12_dhoop_raksha",
            "charan_13_naivedya",
            "charan_15_aarti"
        )
    }
}

enum class HindiReminderType(
    val id: String,
    val labelHindi: String,
    val greetingPrefix: String
) {
    BIRTHDAY("birthday", "जन्मदिन", "आज शुभ जन्मदिन स्मरण"),
    SHRADDHA("shraddha", "श्राद्ध तिथि", "आज पावन श्राद्ध तिथि स्मरण"),
    PUNYATITHI("punyatithi", "पुण्यतिथि", "आज सादर पुण्यतिथि स्मरण"),
    OTHER("other", "अन्य शुभ तिथि", "आज विशेष तिथि स्मरण")
}

data class HindiTithiReminder(
    val id: String,
    val name: String,
    val type: HindiReminderType = HindiReminderType.BIRTHDAY,
    val lunarMonth: String,
    val paksha: String,
    val tithi: String,
    val note: String = ""
)

data class UserPreferences(
    val fontScale: Float = 1.0f,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val speechRate: Float = 0.80f,
    val clearLoudVoiceEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val chimeEnabled: Boolean = true,
    val keepScreenOn: Boolean = true,
    val familyMemberRole: FamilyMemberRole = FamilyMemberRole.SELF,
    val completedStepIdsToday: Set<String> = emptySet(),
    val lastSavedDate: String = "",
    val japaCount: Int = 0,
    val completedMalasToday: Int = 0,
    val panchangOverrides: Map<String, String> = emptyMap(),
    val isManasPujaMode: Boolean = false,
    val pujaMode: PujaMode = PujaMode.DETAILED_SHODASHOPACHARA,
    val showTransliteration: Boolean = true,
    val balCompletedStepsToday: Set<String> = emptySet(),
    val balQuizAnswers: Map<String, Int> = emptyMap(),
    val activeFestivalId: String = "",
    val activeNavratriDeviId: String = "",
    val completedPujaDates: Set<String> = emptySet(),
    val hindiTithiReminders: List<HindiTithiReminder> = emptyList(),
    val onboardingCompleted: Boolean = false
)

fun Int.toDevanagariDigits(): String {
    val map = charArrayOf('०', '१', '२', '३', '४', '५', '६', '७', '८', '९')
    return this.toString().map { ch ->
        if (ch in '0'..'9') map[ch - '0'] else ch
    }.joinToString("")
}
