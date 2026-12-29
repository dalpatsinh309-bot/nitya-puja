package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AncestorProfile
import com.example.model.AppLanguage
import com.example.model.BusinessCategory
import com.example.model.FamilyMemberRole
import com.example.model.FamilyRelationshipMode
import com.example.model.HindiTithiReminder
import com.example.model.ProfileGenderMode
import com.example.model.PujaMode
import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.SmartaPeetha
import com.example.model.ThemeMode
import com.example.model.Upaveda
import com.example.model.UserPreferences
import com.example.model.UserProfile
import com.example.model.VarnaCategory
import com.example.model.Veda
import com.example.model.VedaUpaveda
import com.example.util.SadhanaAndReminderUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.userPrefsStore: DataStore<Preferences> by preferencesDataStore(name = "nitya_puja_user_store")

class ProfilePreferencesRepository(private val context: Context) {

    private object Keys {
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val CLEAR_LOUD_VOICE = booleanPreferencesKey("clear_loud_voice_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val CHIME_ENABLED = booleanPreferencesKey("chime_enabled")
        val KEEP_SCREEN_ON = booleanPreferencesKey("keep_screen_on")
        val IS_MANAS_PUJA_MODE = booleanPreferencesKey("is_manas_puja_mode")
        val PUJA_MODE = stringPreferencesKey("puja_mode")
        val SHOW_TRANSLITERATION = booleanPreferencesKey("show_transliteration")
        val FAMILY_ROLE = stringPreferencesKey("family_role")
        val COMPLETED_STEPS = stringSetPreferencesKey("completed_steps_today")
        val LAST_SAVED_DATE = stringPreferencesKey("last_saved_date")
        val JAPA_COUNT = intPreferencesKey("japa_count")
        val COMPLETED_MALAS_TODAY = intPreferencesKey("completed_malas_today")
        val BAL_COMPLETED_STEPS = stringSetPreferencesKey("bal_completed_steps_today")
        val BAL_QUIZ_ANSWERS = stringPreferencesKey("bal_quiz_answers")
        val ACTIVE_FESTIVAL_ID = stringPreferencesKey("active_festival_id")
        val ACTIVE_NAVRATRI_DEVI_ID = stringPreferencesKey("active_navratri_devi_id")
        val COMPLETED_PUJA_DATES = stringSetPreferencesKey("completed_puja_dates")
        val HINDI_TITHI_REMINDERS = stringPreferencesKey("hindi_tithi_reminders")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")

        // Panchang Override Keys
        val OVERRIDE_VIKRAM = stringPreferencesKey("override_vikram")
        val OVERRIDE_SHAKA = stringPreferencesKey("override_shaka")
        val OVERRIDE_LUNAR = stringPreferencesKey("override_lunar")
        val OVERRIDE_PAKSHA = stringPreferencesKey("override_paksha")
        val OVERRIDE_TITHI = stringPreferencesKey("override_tithi")
        val OVERRIDE_VARA = stringPreferencesKey("override_vara")
        val OVERRIDE_NAKSHATRA = stringPreferencesKey("override_nakshatra")
        val OVERRIDE_YOGA = stringPreferencesKey("override_yoga")
        val OVERRIDE_KARANA = stringPreferencesKey("override_karana")
        val OVERRIDE_SUN_SIGN = stringPreferencesKey("override_sun_sign")
        val OVERRIDE_MOON_SIGN = stringPreferencesKey("override_moon_sign")
        val OVERRIDE_CHANDRA_NIVASA = stringPreferencesKey("override_chandra_nivasa")
        val OVERRIDE_LUNAR_SYSTEM = stringPreferencesKey("override_lunar_system")

        // Profile Keys
        val FULL_NAME = stringPreferencesKey("profile_full_name")
        val PARENTS_NAMES = stringPreferencesKey("profile_parents_names")
        val GOTRA_OPTION = stringPreferencesKey("profile_gotra_option")
        val GOTRA = stringPreferencesKey("profile_gotra")
        val BIRTH_DATE = stringPreferencesKey("profile_birth_date")
        val BIRTH_TIME = stringPreferencesKey("profile_birth_time")
        val STATE = stringPreferencesKey("profile_state")
        val CITY = stringPreferencesKey("profile_city")
        val SMARTA_PEETHA = stringPreferencesKey("profile_smarta_peetha")
        val GURU_NAME = stringPreferencesKey("profile_guru_name")
        val ISHTA_DEV = stringPreferencesKey("profile_ishta_dev")
        val KULADEVATA = stringPreferencesKey("profile_kuladevata")
        val KULADEVI = stringPreferencesKey("profile_kuladevi")
        val SAMPRADAYA = stringPreferencesKey("profile_sampradaya")
        val VEDA = stringPreferencesKey("profile_veda")
        val UPAVEDA = stringPreferencesKey("profile_upaveda")
        val VARNA_CATEGORY = stringPreferencesKey("profile_varna_category")
        val VARNA_VAMSA = stringPreferencesKey("profile_varna_vamsa")
        val VANSHA_TYPE = stringPreferencesKey("profile_vansha_type")
        val KHAP_BRANCH = stringPreferencesKey("profile_khap_branch")
        val VEDA_SHAKHA = stringPreferencesKey("profile_veda_shakha")
        val MOOL_ADI_PURUSH = stringPreferencesKey("profile_mool_adi_purush")
        val PRATAPI_VANSHAJ = stringPreferencesKey("profile_pratapi_vanshaj")
        val VANSHA_HISTORY_NOTE = stringPreferencesKey("profile_vansha_history_note")
        val SAMAJ_NAME = stringPreferencesKey("profile_samaj_name")
        val SURNAME = stringPreferencesKey("profile_surname")
        val STHANA_DEVATA = stringPreferencesKey("profile_sthana_devata")
        val GRAM_DEVATA = stringPreferencesKey("profile_gram_devata")
        val CUSTOM_PRAVARA = stringPreferencesKey("profile_custom_pravara")
        val HAS_YAJNOPAVITA = booleanPreferencesKey("profile_has_yajnopavita")
        val VEDA_UPAVEDA = stringPreferencesKey("profile_veda_upaveda")
        val BUSINESS_CAT = stringPreferencesKey("profile_business_cat")
        val IS_TRAVEL_MODE = booleanPreferencesKey("profile_is_travel_mode")
        val APP_LANG = stringPreferencesKey("profile_app_lang")
        val GENDER_MODE = stringPreferencesKey("profile_gender_mode")
        val RELATIONSHIP_MODE = stringPreferencesKey("profile_relationship_mode")
        val SPOUSE_NAME = stringPreferencesKey("profile_spouse_name")
        val ANCESTORS_SERIALIZED = stringPreferencesKey("profile_ancestors_serialized")
    }

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
            timeZone = java.util.TimeZone.getTimeZone("Asia/Kolkata")
        }.format(Date())

    private fun serializeAncestors(ancestors: List<AncestorProfile>): String =
        ancestors.joinToString(separator = "|||") { item ->
            listOf(
                item.generationLabel.replace(":::", " ").replace("|||", " "),
                item.relation.replace(":::", " ").replace("|||", " "),
                item.name.replace(":::", " ").replace("|||", " ")
            ).joinToString(":::")
        }

    private fun deserializeAncestors(raw: String?, fallback: List<AncestorProfile>): List<AncestorProfile> {
        if (raw.isNullOrBlank()) return fallback
        val parsed = raw.split("|||").mapNotNull { chunk ->
            val parts = chunk.split(":::")
            if (parts.size == 3 && parts[2].isNotBlank()) {
                AncestorProfile(
                    generationLabel = parts[0],
                    relation = parts[1],
                    name = parts[2]
                )
            } else null
        }
        return parsed.ifEmpty { fallback }
    }

    private fun serializeQuizAnswers(answers: Map<String, Int>): String =
        answers.entries.joinToString(separator = "|") { "${it.key.replace("|", "").replace(":", "")}:${it.value}" }

    private fun deserializeQuizAnswers(raw: String?): Map<String, Int> {
        if (raw.isNullOrBlank()) return emptyMap()
        return raw.split("|").mapNotNull { entry ->
            val parts = entry.split(":")
            val idx = parts.getOrNull(1)?.toIntOrNull()
            if (parts.size == 2 && parts[0].isNotBlank() && idx != null) {
                parts[0] to idx
            } else null
        }.toMap()
    }

    val userPreferencesFlow: Flow<UserPreferences> = context.userPrefsStore.data.map { prefs ->
        val today = todayKey()
        val savedDate = prefs[Keys.LAST_SAVED_DATE] ?: today
        val isSameDay = savedDate == today

        val themeName = prefs[Keys.THEME_MODE] ?: ThemeMode.LIGHT.name
        val themeMode = runCatching { ThemeMode.valueOf(themeName) }.getOrDefault(ThemeMode.LIGHT)

        val roleName = prefs[Keys.FAMILY_ROLE] ?: FamilyMemberRole.SELF.name
        val familyRole = runCatching { FamilyMemberRole.valueOf(roleName) }.getOrDefault(FamilyMemberRole.SELF)

        val overrides = mutableMapOf<String, String>()
        prefs[Keys.OVERRIDE_VIKRAM]?.let { overrides["vikramSamvat"] = it }
        prefs[Keys.OVERRIDE_SHAKA]?.let { overrides["shakaSamvatsara"] = it }
        prefs[Keys.OVERRIDE_LUNAR]?.let { overrides["lunarMonth"] = it }
        prefs[Keys.OVERRIDE_PAKSHA]?.let { overrides["paksha"] = it }
        prefs[Keys.OVERRIDE_TITHI]?.let { overrides["tithi"] = it }
        prefs[Keys.OVERRIDE_VARA]?.let { overrides["vara"] = it }
        prefs[Keys.OVERRIDE_NAKSHATRA]?.let { overrides["nakshatra"] = it }
        prefs[Keys.OVERRIDE_YOGA]?.let { overrides["yoga"] = it }
        prefs[Keys.OVERRIDE_KARANA]?.let { overrides["karana"] = it }
        prefs[Keys.OVERRIDE_SUN_SIGN]?.let { overrides["sunSign"] = it }
        prefs[Keys.OVERRIDE_MOON_SIGN]?.let { overrides["moonSign"] = it }
        prefs[Keys.OVERRIDE_CHANDRA_NIVASA]?.let { overrides["chandraNivasa"] = it }
        prefs[Keys.OVERRIDE_LUNAR_SYSTEM]?.let { overrides["lunarSystem"] = it }

        UserPreferences(
            fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.55f),
            themeMode = themeMode,
            speechRate = (prefs[Keys.SPEECH_RATE] ?: 0.80f).coerceIn(0.6f, 1.3f),
            clearLoudVoiceEnabled = prefs[Keys.CLEAR_LOUD_VOICE] ?: true,
            hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
            chimeEnabled = prefs[Keys.CHIME_ENABLED] ?: true,
            keepScreenOn = prefs[Keys.KEEP_SCREEN_ON] ?: true,
            familyMemberRole = familyRole,
            completedStepIdsToday = if (isSameDay) prefs[Keys.COMPLETED_STEPS] ?: emptySet() else emptySet(),
            lastSavedDate = today,
            japaCount = (prefs[Keys.JAPA_COUNT] ?: 0).coerceIn(0, 108),
            completedMalasToday = if (isSameDay) prefs[Keys.COMPLETED_MALAS_TODAY] ?: 0 else 0,
            panchangOverrides = overrides,
            isManasPujaMode = prefs[Keys.IS_MANAS_PUJA_MODE] ?: false,
            pujaMode = prefs[Keys.PUJA_MODE]?.let { name ->
                runCatching { PujaMode.valueOf(name) }.getOrDefault(PujaMode.DETAILED_SHODASHOPACHARA)
            } ?: PujaMode.DETAILED_SHODASHOPACHARA,
            showTransliteration = prefs[Keys.SHOW_TRANSLITERATION] ?: true,
            balCompletedStepsToday = if (isSameDay) prefs[Keys.BAL_COMPLETED_STEPS] ?: emptySet() else emptySet(),
            balQuizAnswers = deserializeQuizAnswers(prefs[Keys.BAL_QUIZ_ANSWERS]),
            activeFestivalId = prefs[Keys.ACTIVE_FESTIVAL_ID] ?: "",
            activeNavratriDeviId = prefs[Keys.ACTIVE_NAVRATRI_DEVI_ID] ?: "",
            completedPujaDates = prefs[Keys.COMPLETED_PUJA_DATES] ?: emptySet(),
            hindiTithiReminders = SadhanaAndReminderUtils.deserializeReminders(prefs[Keys.HINDI_TITHI_REMINDERS]),
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false
        )
    }

    val userProfileFlow: Flow<UserProfile> = context.userPrefsStore.data.map { prefs ->
        val defaultProfile = UserProfile()
        val sampName = prefs[Keys.SAMPRADAYA] ?: defaultProfile.sampradaya.name
        val sampradaya = runCatching { Sampradaya.valueOf(sampName) }.getOrDefault(defaultProfile.sampradaya)

        val peethaName = prefs[Keys.SMARTA_PEETHA] ?: defaultProfile.smartaPeetha.name
        val smartaPeetha = runCatching { SmartaPeetha.valueOf(peethaName) }.getOrDefault(defaultProfile.smartaPeetha)

        val gotraOptName = prefs[Keys.GOTRA_OPTION] ?: defaultProfile.gotraOption.name
        val gotraOption = runCatching { RishiGotra.valueOf(gotraOptName) }.getOrDefault(defaultProfile.gotraOption)

        val varnaCatName = prefs[Keys.VARNA_CATEGORY] ?: defaultProfile.varnaCategory.name
        val varnaCategory = runCatching { VarnaCategory.valueOf(varnaCatName) }.getOrDefault(defaultProfile.varnaCategory)

        val vedaValName = prefs[Keys.VEDA] ?: defaultProfile.veda.name
        val vedaVal = runCatching { Veda.valueOf(vedaValName) }.getOrDefault(defaultProfile.veda)

        val upavedaValName = prefs[Keys.UPAVEDA] ?: defaultProfile.upaveda.name
        val upavedaVal = runCatching { Upaveda.valueOf(upavedaValName) }.getOrDefault(defaultProfile.upaveda)

        val vedaName = prefs[Keys.VEDA_UPAVEDA] ?: defaultProfile.vedaUpaveda.name
        val veda = runCatching { VedaUpaveda.valueOf(vedaName) }.getOrDefault(defaultProfile.vedaUpaveda)

        val busName = prefs[Keys.BUSINESS_CAT] ?: defaultProfile.businessCategory.name
        val business = runCatching { BusinessCategory.valueOf(busName) }.getOrDefault(defaultProfile.businessCategory)

        val langName = prefs[Keys.APP_LANG] ?: defaultProfile.appLanguage.name
        val lang = runCatching { AppLanguage.valueOf(langName) }.getOrDefault(defaultProfile.appLanguage)

        val genderName = prefs[Keys.GENDER_MODE] ?: defaultProfile.genderMode.name
        val genderMode = runCatching { ProfileGenderMode.valueOf(genderName) }.getOrDefault(defaultProfile.genderMode)

        val fallbackRel = if (genderMode == ProfileGenderMode.GRIHALAKSHMI_FEMALE) {
            FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI
        } else {
            FamilyRelationshipMode.SELF_YAJAMAN
        }
        val relName = prefs[Keys.RELATIONSHIP_MODE]
        val relationshipMode = if (!relName.isNullOrBlank()) {
            runCatching { FamilyRelationshipMode.valueOf(relName) }.getOrDefault(fallbackRel)
        } else {
            fallbackRel
        }

        val guru = prefs[Keys.GURU_NAME] ?: defaultProfile.guruName
        val kuladevata = prefs[Keys.KULADEVATA] ?: defaultProfile.kuladevata
        val fullName = prefs[Keys.FULL_NAME] ?: defaultProfile.fullName

        UserProfile(
            fullName = fullName,
            parentsNames = prefs[Keys.PARENTS_NAMES] ?: defaultProfile.parentsNames,
            gotraOption = gotraOption,
            gotra = prefs[Keys.GOTRA] ?: defaultProfile.gotra,
            birthDate = prefs[Keys.BIRTH_DATE] ?: defaultProfile.birthDate,
            birthTime = prefs[Keys.BIRTH_TIME] ?: defaultProfile.birthTime,
            state = prefs[Keys.STATE] ?: defaultProfile.state,
            city = prefs[Keys.CITY] ?: defaultProfile.city,
            smartaPeetha = smartaPeetha,
            guruName = guru,
            ishtaDev = prefs[Keys.ISHTA_DEV] ?: defaultProfile.ishtaDev,
            kuladevata = kuladevata,
            kuladevi = prefs[Keys.KULADEVI] ?: defaultProfile.kuladevi,
            sampradaya = sampradaya,
            veda = vedaVal,
            upaveda = upavedaVal,
            varnaCategory = varnaCategory,
            varnaVamsa = prefs[Keys.VARNA_VAMSA] ?: defaultProfile.varnaVamsa,
            vanshaType = prefs[Keys.VANSHA_TYPE] ?: defaultProfile.vanshaType,
            khapBranch = prefs[Keys.KHAP_BRANCH] ?: defaultProfile.khapBranch,
            vedaShakha = prefs[Keys.VEDA_SHAKHA] ?: defaultProfile.vedaShakha,
            moolAdiPurush = prefs[Keys.MOOL_ADI_PURUSH] ?: defaultProfile.moolAdiPurush,
            pratapiVanshaj = prefs[Keys.PRATAPI_VANSHAJ] ?: defaultProfile.pratapiVanshaj,
            vanshaHistoryNote = prefs[Keys.VANSHA_HISTORY_NOTE] ?: defaultProfile.vanshaHistoryNote,
            samajName = prefs[Keys.SAMAJ_NAME] ?: defaultProfile.samajName,
            surname = prefs[Keys.SURNAME] ?: defaultProfile.surname,
            sthanaDevata = prefs[Keys.STHANA_DEVATA] ?: defaultProfile.sthanaDevata,
            gramDevata = prefs[Keys.GRAM_DEVATA] ?: defaultProfile.gramDevata,
            customPravara = prefs[Keys.CUSTOM_PRAVARA] ?: defaultProfile.customPravara,
            hasYajnopavita = prefs[Keys.HAS_YAJNOPAVITA] ?: defaultProfile.hasYajnopavita,
            vedaUpaveda = veda,
            businessCategory = business,
            isTravelMode = prefs[Keys.IS_TRAVEL_MODE] ?: defaultProfile.isTravelMode,
            appLanguage = lang,
            genderMode = relationshipMode.mappedGenderMode,
            relationshipMode = relationshipMode,
            spouseName = prefs[Keys.SPOUSE_NAME] ?: defaultProfile.spouseName,
            ancestors = deserializeAncestors(prefs[Keys.ANCESTORS_SERIALIZED], defaultProfile.ancestors)
        )
    }

    suspend fun saveProfile(profile: UserProfile) {
        context.userPrefsStore.edit { prefs ->
            prefs[Keys.FULL_NAME] = profile.fullName
            prefs[Keys.PARENTS_NAMES] = profile.parentsNames
            prefs[Keys.GOTRA_OPTION] = profile.gotraOption.name
            prefs[Keys.GOTRA] = profile.gotra
            prefs[Keys.BIRTH_DATE] = profile.birthDate
            prefs[Keys.BIRTH_TIME] = profile.birthTime
            prefs[Keys.STATE] = profile.state
            prefs[Keys.CITY] = profile.city
            prefs[Keys.SMARTA_PEETHA] = profile.smartaPeetha.name
            prefs[Keys.GURU_NAME] = profile.guruName
            prefs[Keys.ISHTA_DEV] = profile.ishtaDev
            prefs[Keys.KULADEVATA] = profile.kuladevata
            prefs[Keys.KULADEVI] = profile.kuladevi
            prefs[Keys.SAMPRADAYA] = profile.sampradaya.name
            prefs[Keys.VEDA] = profile.veda.name
            prefs[Keys.UPAVEDA] = profile.upaveda.name
            prefs[Keys.VARNA_CATEGORY] = profile.varnaCategory.name
            prefs[Keys.VARNA_VAMSA] = profile.varnaVamsa
            prefs[Keys.VANSHA_TYPE] = profile.vanshaType
            prefs[Keys.KHAP_BRANCH] = profile.khapBranch
            prefs[Keys.VEDA_SHAKHA] = profile.vedaShakha
            prefs[Keys.MOOL_ADI_PURUSH] = profile.moolAdiPurush
            prefs[Keys.PRATAPI_VANSHAJ] = profile.pratapiVanshaj
            prefs[Keys.VANSHA_HISTORY_NOTE] = profile.vanshaHistoryNote
            prefs[Keys.SAMAJ_NAME] = profile.samajName
            prefs[Keys.SURNAME] = profile.surname
            prefs[Keys.STHANA_DEVATA] = profile.sthanaDevata
            prefs[Keys.GRAM_DEVATA] = profile.gramDevata
            prefs[Keys.CUSTOM_PRAVARA] = profile.customPravara
            prefs[Keys.HAS_YAJNOPAVITA] = profile.hasYajnopavita
            prefs[Keys.VEDA_UPAVEDA] = profile.vedaUpaveda.name
            prefs[Keys.BUSINESS_CAT] = profile.businessCategory.name
            prefs[Keys.IS_TRAVEL_MODE] = profile.isTravelMode
            prefs[Keys.APP_LANG] = profile.appLanguage.name
            prefs[Keys.GENDER_MODE] = profile.effectiveRelationshipMode.mappedGenderMode.name
            prefs[Keys.RELATIONSHIP_MODE] = profile.effectiveRelationshipMode.name
            prefs[Keys.SPOUSE_NAME] = profile.spouseName
            prefs[Keys.ANCESTORS_SERIALIZED] = serializeAncestors(profile.ancestors)
        }
    }

    suspend fun setManasPujaMode(enabled: Boolean) {
        context.userPrefsStore.edit {
            it[Keys.IS_MANAS_PUJA_MODE] = enabled
            if (enabled) {
                it[Keys.PUJA_MODE] = PujaMode.MANAS_PUJA.name
            } else if (it[Keys.PUJA_MODE] == PujaMode.MANAS_PUJA.name) {
                it[Keys.PUJA_MODE] = PujaMode.DETAILED_SHODASHOPACHARA.name
            }
        }
    }

    suspend fun setPujaMode(mode: PujaMode) {
        context.userPrefsStore.edit {
            it[Keys.PUJA_MODE] = mode.name
            it[Keys.IS_MANAS_PUJA_MODE] = (mode == PujaMode.MANAS_PUJA)
        }
    }

    suspend fun setShowTransliteration(enabled: Boolean) {
        context.userPrefsStore.edit { it[Keys.SHOW_TRANSLITERATION] = enabled }
    }

    suspend fun setActiveFestivalId(festivalId: String) {
        context.userPrefsStore.edit { it[Keys.ACTIVE_FESTIVAL_ID] = festivalId }
    }

    suspend fun setActiveNavratriDeviId(deviId: String) {
        context.userPrefsStore.edit { it[Keys.ACTIVE_NAVRATRI_DEVI_ID] = deviId }
    }

    suspend fun setFontScale(scale: Float) {
        context.userPrefsStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.55f) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.userPrefsStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFamilyMemberRole(role: FamilyMemberRole) {
        context.userPrefsStore.edit { it[Keys.FAMILY_ROLE] = role.name }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.userPrefsStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.6f, 1.3f) }
    }

    suspend fun setClearLoudVoiceEnabled(enabled: Boolean) {
        context.userPrefsStore.edit { it[Keys.CLEAR_LOUD_VOICE] = enabled }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.userPrefsStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
    }

    suspend fun setChimeEnabled(enabled: Boolean) {
        context.userPrefsStore.edit { it[Keys.CHIME_ENABLED] = enabled }
    }

    suspend fun setKeepScreenOn(enabled: Boolean) {
        context.userPrefsStore.edit { it[Keys.KEEP_SCREEN_ON] = enabled }
    }

    suspend fun updatePanchangOverride(key: String, value: String) {
        val prefKey = when (key) {
            "vikramSamvat" -> Keys.OVERRIDE_VIKRAM
            "shakaSamvatsara" -> Keys.OVERRIDE_SHAKA
            "lunarMonth" -> Keys.OVERRIDE_LUNAR
            "paksha" -> Keys.OVERRIDE_PAKSHA
            "tithi" -> Keys.OVERRIDE_TITHI
            "vara" -> Keys.OVERRIDE_VARA
            "nakshatra" -> Keys.OVERRIDE_NAKSHATRA
            "yoga" -> Keys.OVERRIDE_YOGA
            "karana" -> Keys.OVERRIDE_KARANA
            "sunSign" -> Keys.OVERRIDE_SUN_SIGN
            "moonSign" -> Keys.OVERRIDE_MOON_SIGN
            "chandraNivasa" -> Keys.OVERRIDE_CHANDRA_NIVASA
            "lunarSystem" -> Keys.OVERRIDE_LUNAR_SYSTEM
            else -> null
        }
        if (prefKey != null) {
            context.userPrefsStore.edit { it[prefKey] = value }
        }
    }

    suspend fun clearPanchangOverrides() {
        context.userPrefsStore.edit { prefs ->
            prefs.remove(Keys.OVERRIDE_VIKRAM)
            prefs.remove(Keys.OVERRIDE_SHAKA)
            prefs.remove(Keys.OVERRIDE_LUNAR)
            prefs.remove(Keys.OVERRIDE_PAKSHA)
            prefs.remove(Keys.OVERRIDE_TITHI)
            prefs.remove(Keys.OVERRIDE_VARA)
            prefs.remove(Keys.OVERRIDE_NAKSHATRA)
            prefs.remove(Keys.OVERRIDE_YOGA)
            prefs.remove(Keys.OVERRIDE_KARANA)
            prefs.remove(Keys.OVERRIDE_SUN_SIGN)
            prefs.remove(Keys.OVERRIDE_MOON_SIGN)
            prefs.remove(Keys.OVERRIDE_CHANDRA_NIVASA)
            prefs.remove(Keys.OVERRIDE_LUNAR_SYSTEM)
        }
    }

    suspend fun markStepCompleted(stepId: String) {
        val today = todayKey()
        context.userPrefsStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val current = if (savedDate == today) prefs[Keys.COMPLETED_STEPS] ?: emptySet() else emptySet()
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = current + stepId
            val dates = prefs[Keys.COMPLETED_PUJA_DATES] ?: emptySet()
            prefs[Keys.COMPLETED_PUJA_DATES] = dates + today
        }
    }

    suspend fun toggleStepCompleted(stepId: String) {
        val today = todayKey()
        context.userPrefsStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val current = if (savedDate == today) prefs[Keys.COMPLETED_STEPS] ?: emptySet() else emptySet()
            val updated = if (stepId in current) current - stepId else current + stepId
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = updated
            if (updated.isNotEmpty()) {
                val dates = prefs[Keys.COMPLETED_PUJA_DATES] ?: emptySet()
                prefs[Keys.COMPLETED_PUJA_DATES] = dates + today
            }
        }
    }

    suspend fun togglePujaDateCompleted(dateKey: String) {
        context.userPrefsStore.edit { prefs ->
            val dates = prefs[Keys.COMPLETED_PUJA_DATES] ?: emptySet()
            prefs[Keys.COMPLETED_PUJA_DATES] = if (dateKey in dates) dates - dateKey else dates + dateKey
        }
    }

    suspend fun addHindiTithiReminder(reminder: HindiTithiReminder) {
        context.userPrefsStore.edit { prefs ->
            val current = SadhanaAndReminderUtils.deserializeReminders(prefs[Keys.HINDI_TITHI_REMINDERS])
            val updated = current.filterNot { it.id == reminder.id } + reminder
            prefs[Keys.HINDI_TITHI_REMINDERS] = SadhanaAndReminderUtils.serializeReminders(updated)
        }
    }

    suspend fun removeHindiTithiReminder(reminderId: String) {
        context.userPrefsStore.edit { prefs ->
            val current = SadhanaAndReminderUtils.deserializeReminders(prefs[Keys.HINDI_TITHI_REMINDERS])
            val updated = current.filterNot { it.id == reminderId }
            prefs[Keys.HINDI_TITHI_REMINDERS] = SadhanaAndReminderUtils.serializeReminders(updated)
        }
    }

    suspend fun resetTodayProgress() {
        val today = todayKey()
        context.userPrefsStore.edit { prefs ->
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = emptySet()
        }
    }

    suspend fun updateJapaState(beadCount: Int, malasIncrement: Int = 0) {
        val today = todayKey()
        context.userPrefsStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val existingMalas = if (savedDate == today) prefs[Keys.COMPLETED_MALAS_TODAY] ?: 0 else 0
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.JAPA_COUNT] = beadCount.coerceIn(0, 108)
            prefs[Keys.COMPLETED_MALAS_TODAY] = (existingMalas + malasIncrement).coerceAtLeast(0)
        }
    }

    suspend fun toggleBalStepCompleted(stepNumber: String) {
        val today = todayKey()
        context.userPrefsStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val current = if (savedDate == today) prefs[Keys.BAL_COMPLETED_STEPS] ?: emptySet() else emptySet()
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.BAL_COMPLETED_STEPS] = if (stepNumber in current) current - stepNumber else current + stepNumber
        }
    }

    suspend fun setBalQuizAnswer(questionId: String, optionIndex: Int) {
        context.userPrefsStore.edit { prefs ->
            val current = deserializeQuizAnswers(prefs[Keys.BAL_QUIZ_ANSWERS]).toMutableMap()
            current[questionId] = optionIndex
            prefs[Keys.BAL_QUIZ_ANSWERS] = serializeQuizAnswers(current)
        }
    }

    suspend fun clearBalQuizAnswers() {
        context.userPrefsStore.edit { prefs ->
            prefs.remove(Keys.BAL_QUIZ_ANSWERS)
        }
    }

    suspend fun setAppLanguage(language: AppLanguage) {
        context.userPrefsStore.edit { prefs ->
            prefs[Keys.APP_LANG] = language.name
        }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.userPrefsStore.edit { prefs ->
            prefs[Keys.ONBOARDING_COMPLETED] = completed
        }
    }

    suspend fun importBackupData(
        profile: UserProfile,
        completedDates: Set<String>,
        reminders: List<HindiTithiReminder>
    ) {
        saveProfile(profile)
        context.userPrefsStore.edit { prefs ->
            prefs[Keys.COMPLETED_PUJA_DATES] = completedDates
            prefs[Keys.HINDI_TITHI_REMINDERS] = SadhanaAndReminderUtils.serializeReminders(reminders)
            prefs[Keys.ONBOARDING_COMPLETED] = true
        }
    }

    suspend fun clearAllLocalData() {
        context.userPrefsStore.edit { prefs ->
            prefs.clear()
        }
    }
}
