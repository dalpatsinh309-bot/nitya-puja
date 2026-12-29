package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioAndChimeManager
import com.example.data.ProfilePreferencesRepository
import com.example.data.PujaContentRepository
import com.example.model.AppLanguage
import com.example.model.FamilyMemberRole
import com.example.model.HindiTithiReminder
import com.example.model.PujaChapter
import com.example.model.PujaMode
import com.example.model.PujaStep
import com.example.model.ThemeMode
import com.example.model.UserPreferences
import com.example.model.UserProfile
import com.example.model.VahanStep
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PujaViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = ProfilePreferencesRepository(application)
    private val audioManager = AudioAndChimeManager(application)

    private val _hasLoadedPreferences = MutableStateFlow(false)
    val hasLoadedPreferences: StateFlow<Boolean> = _hasLoadedPreferences.asStateFlow()

    val preferences: StateFlow<UserPreferences> = prefsRepo.userPreferencesFlow
        .map { prefs ->
            _hasLoadedPreferences.value = true
            prefs
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    val userProfile: StateFlow<UserProfile> = prefsRepo.userProfileFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserProfile()
    )

    private val panchangOverridesFlow = preferences
        .map { it.panchangOverrides }
        .distinctUntilChanged()

    private val activeFestivalIdFlow = preferences
        .map { it.activeFestivalId }
        .distinctUntilChanged()

    private val activeNavratriDeviIdFlow = preferences
        .map { it.activeNavratriDeviId }
        .distinctUntilChanged()

    private val livePanchangSignatureFlow = flow {
        while (true) {
            val snap = com.example.util.AstronomicalPanchangEngine.compute()
            val istDay = com.example.util.AstronomicalPanchangEngine.istCalendar().get(java.util.Calendar.DAY_OF_YEAR)
            emit("${istDay}_${snap.tithiNumber}_${snap.nakshatraIndex}_${snap.yogaIndex}_${snap.karanaHalfIndex}_${snap.moonRashiIndex}_${snap.sunRashiIndex}")
            delay(300_000L)
        }
    }.distinctUntilChanged().flowOn(Dispatchers.Default)

    val allPujaSteps: StateFlow<List<PujaStep>> = combine(
        userProfile,
        panchangOverridesFlow,
        activeFestivalIdFlow,
        activeNavratriDeviIdFlow,
        livePanchangSignatureFlow
    ) { profile, overrides, activeFestivalId, activeNavratriDeviId, _ ->
        PujaContentRepository.getPujaSteps(profile, overrides, activeFestivalId, activeNavratriDeviId)
    }.flowOn(Dispatchers.Default).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PujaContentRepository.getPujaSteps(UserProfile())
    )

    val parishishtaSteps: List<PujaStep> = PujaContentRepository.parishishtaSteps
    val vahanSteps: List<VahanStep> = PujaContentRepository.vahanSteps

    fun updatePanchangOverride(key: String, value: String) {
        viewModelScope.launch {
            prefsRepo.updatePanchangOverride(key, value)
        }
    }

    fun clearPanchangOverrides() {
        viewModelScope.launch {
            prefsRepo.clearPanchangOverrides()
        }
    }

    fun setManasPujaMode(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setManasPujaMode(enabled)
        }
    }

    fun setPujaMode(mode: PujaMode) {
        viewModelScope.launch {
            prefsRepo.setPujaMode(mode)
        }
    }

    fun setShowTransliteration(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setShowTransliteration(enabled)
        }
    }

    fun toggleFestivalInSankalp(festivalId: String) {
        viewModelScope.launch {
            val current = preferences.value.activeFestivalId
            val next = if (current == festivalId) "" else festivalId
            prefsRepo.setActiveFestivalId(next)
        }
    }

    fun clearFestivalInSankalp() {
        viewModelScope.launch {
            prefsRepo.setActiveFestivalId("")
        }
    }

    fun toggleNavratriDeviInSankalp(deviId: String) {
        viewModelScope.launch {
            val current = preferences.value.activeNavratriDeviId
            val next = if (current == deviId) "" else deviId
            prefsRepo.setActiveNavratriDeviId(next)
        }
    }

    fun clearNavratriDeviInSankalp() {
        viewModelScope.launch {
            prefsRepo.setActiveNavratriDeviId("")
        }
    }

    private val _selectedChapter = MutableStateFlow<PujaChapter?>(null)
    val selectedChapter: StateFlow<PujaChapter?> = _selectedChapter.asStateFlow()

    val isSpeaking: StateFlow<Boolean> = audioManager.isSpeaking
    val activeSpeechKey: StateFlow<String?> = audioManager.activeSpeechKey

    private val _mediaVolumePercent = MutableStateFlow(100)
    val mediaVolumePercent: StateFlow<Int> = _mediaVolumePercent.asStateFlow()

    init {
        refreshMediaVolume()
    }

    private val _journeyBlessedMessageVisible = MutableStateFlow(false)
    val journeyBlessedMessageVisible: StateFlow<Boolean> = _journeyBlessedMessageVisible.asStateFlow()

    fun selectChapter(chapter: PujaChapter?) {
        _selectedChapter.value = chapter
    }

    fun toggleStepCompleted(stepId: String) {
        viewModelScope.launch {
            prefsRepo.toggleStepCompleted(stepId)
        }
    }

    fun markStepCompleted(stepId: String, playChimeIfEnabled: Boolean = true) {
        viewModelScope.launch {
            prefsRepo.markStepCompleted(stepId)
            if (playChimeIfEnabled && preferences.value.chimeEnabled) {
                audioManager.playTempleBellChime(
                    soft = true,
                    loudBoost = preferences.value.clearLoudVoiceEnabled
                )
            }
        }
    }

    fun resetTodayProgress() {
        viewModelScope.launch {
            prefsRepo.resetTodayProgress()
        }
    }

    fun togglePujaDateCompleted(dateKey: String) {
        viewModelScope.launch {
            prefsRepo.togglePujaDateCompleted(dateKey)
        }
    }

    fun addHindiTithiReminder(reminder: HindiTithiReminder) {
        viewModelScope.launch {
            prefsRepo.addHindiTithiReminder(reminder)
        }
    }

    fun removeHindiTithiReminder(reminderId: String) {
        viewModelScope.launch {
            prefsRepo.removeHindiTithiReminder(reminderId)
        }
    }

    fun incrementJapaBead(): Boolean {
        val current = preferences.value.japaCount
        val next = if (current >= 108) 1 else current + 1
        val completedMala = next == 108
        viewModelScope.launch {
            prefsRepo.updateJapaState(
                beadCount = next,
                malasIncrement = if (completedMala) 1 else 0
            )
            if (completedMala && preferences.value.chimeEnabled) {
                audioManager.playTempleBellChime(
                    soft = false,
                    loudBoost = preferences.value.clearLoudVoiceEnabled
                )
            }
        }
        return completedMala
    }

    fun undoJapaBead() {
        val current = preferences.value.japaCount
        if (current > 0) {
            viewModelScope.launch {
                prefsRepo.updateJapaState(beadCount = current - 1)
            }
        }
    }

    fun resetJapaMala() {
        viewModelScope.launch {
            prefsRepo.updateJapaState(beadCount = 0)
        }
    }

    fun toggleSpeak(key: String, text: String) {
        val adapted = PujaContentRepository.adaptTextForRole(text, preferences.value.familyMemberRole)
        audioManager.toggleSpeak(
            key = key,
            text = adapted,
            speechRate = preferences.value.speechRate,
            loudBoost = preferences.value.clearLoudVoiceEnabled
        )
    }

    fun toggleSpeakMeaning(key: String, meaningText: String) {
        val language = userProfile.value.appLanguage
        audioManager.speakMeaning(
            key = key,
            text = meaningText,
            localeTag = language.ttsLocaleTag,
            speechRate = preferences.value.speechRate,
            loudBoost = preferences.value.clearLoudVoiceEnabled
        )
    }

    fun stopSpeaking() {
        audioManager.stopSpeaking()
    }

    fun ringBell(soft: Boolean = false) {
        audioManager.playTempleBellChime(
            soft = soft,
            loudBoost = preferences.value.clearLoudVoiceEnabled
        )
    }

    fun blowShankh() {
        audioManager.playShankh(loudBoost = preferences.value.clearLoudVoiceEnabled)
    }

    fun refreshMediaVolume() {
        viewModelScope.launch(Dispatchers.IO) {
            _mediaVolumePercent.value = audioManager.getMediaVolumePercent()
        }
    }

    fun maximizeMediaVolume() {
        viewModelScope.launch(Dispatchers.IO) {
            _mediaVolumePercent.value = audioManager.maximizeMediaVolume()
        }
    }

    fun blessJourney() {
        _journeyBlessedMessageVisible.value = true
        if (preferences.value.chimeEnabled) {
            audioManager.playTempleBellChime(
                soft = false,
                loudBoost = preferences.value.clearLoudVoiceEnabled
            )
        }
    }

    fun dismissJourneyBlessed() {
        _journeyBlessedMessageVisible.value = false
    }

    fun saveProfile(profile: UserProfile) {
        viewModelScope.launch {
            prefsRepo.saveProfile(profile)
        }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch { prefsRepo.setFontScale(scale) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { prefsRepo.setThemeMode(mode) }
    }

    fun setFamilyMemberRole(role: FamilyMemberRole) {
        viewModelScope.launch { prefsRepo.setFamilyMemberRole(role) }
    }

    fun setSpeechRate(rate: Float) {
        viewModelScope.launch { prefsRepo.setSpeechRate(rate) }
    }

    fun setClearLoudVoiceEnabled(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setClearLoudVoiceEnabled(enabled) }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setHapticsEnabled(enabled) }
    }

    fun setChimeEnabled(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setChimeEnabled(enabled) }
    }

    fun setKeepScreenOn(enabled: Boolean) {
        viewModelScope.launch { prefsRepo.setKeepScreenOn(enabled) }
    }

    fun toggleBalStepCompleted(stepNumber: String) {
        viewModelScope.launch { prefsRepo.toggleBalStepCompleted(stepNumber) }
    }

    fun setBalQuizAnswer(questionId: String, optionIndex: Int) {
        viewModelScope.launch { prefsRepo.setBalQuizAnswer(questionId, optionIndex) }
    }

    fun clearBalQuizAnswers() {
        viewModelScope.launch { prefsRepo.clearBalQuizAnswers() }
    }

    fun setAppLanguage(language: AppLanguage) {
        viewModelScope.launch { prefsRepo.setAppLanguage(language) }
    }

    fun completeOnboarding(profile: UserProfile) {
        viewModelScope.launch {
            prefsRepo.saveProfile(profile)
            prefsRepo.setOnboardingCompleted(true)
        }
    }

    fun skipOnboarding() {
        viewModelScope.launch {
            prefsRepo.setOnboardingCompleted(true)
        }
    }

    fun reopenOnboarding() {
        viewModelScope.launch {
            prefsRepo.setOnboardingCompleted(false)
        }
    }

    fun exportBackupJson(): String =
        com.example.util.ProfileJsonBackup.exportToJson(
            profile = userProfile.value,
            completedPujaDates = preferences.value.completedPujaDates,
            hindiTithiReminders = preferences.value.hindiTithiReminders
        )

    fun importBackupJson(rawJson: String, onResult: (Result<String>) -> Unit) {
        val parsed = com.example.util.ProfileJsonBackup.importFromJson(rawJson)
        parsed.onSuccess { payload ->
            viewModelScope.launch {
                prefsRepo.importBackupData(
                    profile = payload.profile,
                    completedDates = payload.completedPujaDates,
                    reminders = payload.hindiTithiReminders
                )
                onResult(
                    Result.success(
                        "बैकअप सफलतापूर्वक पुनर्स्थापित हो गया (${payload.completedPujaDates.size} पूजा तिथियाँ, ${payload.hindiTithiReminders.size} तिथि स्मरण)।"
                    )
                )
            }
        }.onFailure { err ->
            onResult(Result.failure(err))
        }
    }

    fun clearAllLocalData() {
        viewModelScope.launch { prefsRepo.clearAllLocalData() }
    }

    override fun onCleared() {
        audioManager.release()
        super.onCleared()
    }
}
