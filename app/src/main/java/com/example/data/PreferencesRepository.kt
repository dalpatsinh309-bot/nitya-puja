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
import com.example.model.FamilyMemberRole
import com.example.model.ThemeMode
import com.example.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "nitya_puja_prefs")

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val CLEAR_LOUD_VOICE = booleanPreferencesKey("clear_loud_voice_enabled")
        val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
        val CHIME_ENABLED = booleanPreferencesKey("chime_enabled")
        val KEEP_SCREEN_ON = booleanPreferencesKey("keep_screen_on")
        val FAMILY_ROLE = stringPreferencesKey("family_role")
        val COMPLETED_STEPS = stringSetPreferencesKey("completed_steps_today")
        val LAST_SAVED_DATE = stringPreferencesKey("last_saved_date")
        val JAPA_COUNT = intPreferencesKey("japa_count")
        val COMPLETED_MALAS_TODAY = intPreferencesKey("completed_malas_today")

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
    }

    private fun todayKey(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).apply {
            timeZone = java.util.TimeZone.getTimeZone("Asia/Kolkata")
        }.format(Date())

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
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
            panchangOverrides = overrides
        )
    }

    suspend fun setFontScale(scale: Float) {
        context.dataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.55f) }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFamilyMemberRole(role: FamilyMemberRole) {
        context.dataStore.edit { it[Keys.FAMILY_ROLE] = role.name }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.dataStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.6f, 1.3f) }
    }

    suspend fun setClearLoudVoiceEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.CLEAR_LOUD_VOICE] = enabled }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
    }

    suspend fun setChimeEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.CHIME_ENABLED] = enabled }
    }

    suspend fun setKeepScreenOn(enabled: Boolean) {
        context.dataStore.edit { it[Keys.KEEP_SCREEN_ON] = enabled }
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
            context.dataStore.edit { it[prefKey] = value }
        }
    }

    suspend fun clearPanchangOverrides() {
        context.dataStore.edit { prefs ->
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
        context.dataStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val current = if (savedDate == today) prefs[Keys.COMPLETED_STEPS] ?: emptySet() else emptySet()
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = current + stepId
        }
    }

    suspend fun toggleStepCompleted(stepId: String) {
        val today = todayKey()
        context.dataStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val current = if (savedDate == today) prefs[Keys.COMPLETED_STEPS] ?: emptySet() else emptySet()
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = if (stepId in current) current - stepId else current + stepId
        }
    }

    suspend fun resetTodayProgress() {
        val today = todayKey()
        context.dataStore.edit { prefs ->
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.COMPLETED_STEPS] = emptySet()
        }
    }

    suspend fun updateJapaState(beadCount: Int, malasIncrement: Int = 0) {
        val today = todayKey()
        context.dataStore.edit { prefs ->
            val savedDate = prefs[Keys.LAST_SAVED_DATE]
            val existingMalas = if (savedDate == today) prefs[Keys.COMPLETED_MALAS_TODAY] ?: 0 else 0
            prefs[Keys.LAST_SAVED_DATE] = today
            prefs[Keys.JAPA_COUNT] = beadCount.coerceIn(0, 108)
            prefs[Keys.COMPLETED_MALAS_TODAY] = (existingMalas + malasIncrement).coerceAtLeast(0)
        }
    }
}
