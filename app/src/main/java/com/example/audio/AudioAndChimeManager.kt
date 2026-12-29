package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import java.util.concurrent.atomic.AtomicInteger

/**
 * Non-blocking, 100% offline audio manager for devotional Sanskrit/Hindi TTS chanting,
 * resonant brass temple bell (घंटी), and sacred conch (शंखनाद).
 *
 * All voice lookups, phonetic preprocessing, TTS queueing, and AudioTrack synthesis run
 * on background IO coroutines so UI scrolling and touch gestures never hang or freeze.
 */
class AudioAndChimeManager(context: Context) {

    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val systemAudioManager =
        appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    private val mediaSpeechAttributes: AudioAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
        .build()

    private val mediaToneAttributes: AudioAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
        .build()

    @Volatile
    private var tts: TextToSpeech? = null

    @Volatile
    private var isTtsReady = false

    @Volatile
    private var audioFocusRequest: AudioFocusRequest? = null

    @Volatile
    private var activeSpeakJob: Job? = null

    @Volatile
    private var activeToneJob: Job? = null

    private val speakGeneration = AtomicInteger(0)
    private val toneGeneration = AtomicInteger(0)

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _activeSpeechKey = MutableStateFlow<String?>(null)
    val activeSpeechKey: StateFlow<String?> = _activeSpeechKey.asStateFlow()

    private val _ttsAvailable = MutableStateFlow(true)
    val ttsAvailable: StateFlow<Boolean> = _ttsAvailable.asStateFlow()

    private val _isPlayingTone = MutableStateFlow(false)
    val isPlayingTone: StateFlow<Boolean> = _isPlayingTone.asStateFlow()

    init {
        runCatching {
            tts = TextToSpeech(appContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    // Run voice IPC lookups off the Main Thread so startup never stalls or hangs
                    scope.launch {
                        val engine = tts ?: return@launch
                        runCatching {
                            engine.setAudioAttributes(mediaSpeechAttributes)
                            configureBestIndianHindiVoice(engine)
                            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                                override fun onStart(utteranceId: String?) {
                                    _isSpeaking.value = true
                                }

                                override fun onDone(utteranceId: String?) {
                                    if (utteranceId != null && utteranceId.endsWith("_FINAL")) {
                                        _isSpeaking.value = false
                                        _activeSpeechKey.value = null
                                        abandonAudioFocus()
                                    }
                                }

                                @Deprecated("Deprecated in Java")
                                override fun onError(utteranceId: String?) {
                                    _isSpeaking.value = false
                                    _activeSpeechKey.value = null
                                    abandonAudioFocus()
                                }

                                override fun onError(utteranceId: String?, errorCode: Int) {
                                    _isSpeaking.value = false
                                    _activeSpeechKey.value = null
                                    abandonAudioFocus()
                                }
                            })
                            isTtsReady = true
                            _ttsAvailable.value = true
                        }.onFailure {
                            isTtsReady = false
                            _ttsAvailable.value = false
                        }
                    }
                } else {
                    isTtsReady = false
                    _ttsAvailable.value = false
                }
            }
        }.onFailure {
            isTtsReady = false
            _ttsAvailable.value = false
        }
    }

    /**
     * Selects the highest-quality natural offline voice off the UI thread:
     * uses 'sa-IN' only if a high-quality local Sanskrit voice is installed,
     * otherwise selects the best natural Indian Hindi ('hi-IN') voice.
     */
    private fun configureBestIndianHindiVoice(engine: TextToSpeech) {
        val selectedVoice: Voice? = runCatching {
            val voices = engine.voices ?: return@runCatching null
            val highQualitySanskrit = voices
                .filter { v ->
                    v.locale.language.equals("sa", ignoreCase = true) &&
                        !v.isNetworkConnectionRequired &&
                        v.quality >= Voice.QUALITY_HIGH
                }
                .sortedWith(
                    compareByDescending<Voice> { it.locale.country.equals("IN", ignoreCase = true) }
                        .thenByDescending { it.quality }
                        .thenBy { it.latency }
                )
                .firstOrNull()

            val bestHindi = voices
                .filter { v -> v.locale.language.equals("hi", ignoreCase = true) }
                .sortedWith(
                    compareByDescending<Voice> { it.locale.country.equals("IN", ignoreCase = true) }
                        .thenByDescending { !it.isNetworkConnectionRequired }
                        .thenByDescending { it.quality }
                        .thenBy { it.latency }
                )
                .firstOrNull()

            highQualitySanskrit ?: bestHindi
        }.getOrNull()

        if (selectedVoice != null) {
            val result = runCatching { engine.setVoice(selectedVoice) }.getOrDefault(TextToSpeech.ERROR)
            if (result == TextToSpeech.SUCCESS) return
        }

        val hiIn = Locale(SacredAudioSynth.PRIMARY_LOCALE_LANG, SacredAudioSynth.PRIMARY_LOCALE_COUNTRY)
        val hiResult = runCatching { engine.setLanguage(hiIn) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
        if (hiResult == TextToSpeech.LANG_MISSING_DATA || hiResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            val saIn = Locale("sa", "IN")
            val saResult = runCatching { engine.setLanguage(saIn) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
            if (saResult == TextToSpeech.LANG_MISSING_DATA || saResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                val hiOnly = Locale(SacredAudioSynth.PRIMARY_LOCALE_LANG)
                val hiOnlyResult = runCatching { engine.setLanguage(hiOnly) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
                if (hiOnlyResult == TextToSpeech.LANG_MISSING_DATA || hiOnlyResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    runCatching { engine.language = Locale.getDefault() }
                }
            }
        }
    }

    fun getMediaVolumePercent(): Int {
        return runCatching {
            val am = systemAudioManager ?: return@runCatching 100
            val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC).coerceAtLeast(1)
            val current = am.getStreamVolume(AudioManager.STREAM_MUSIC).coerceIn(0, max)
            ((current * 100f) / max).toInt()
        }.getOrDefault(100)
    }

    fun maximizeMediaVolume(): Int {
        runCatching {
            val am = systemAudioManager ?: return 100
            val max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
            am.setStreamVolume(AudioManager.STREAM_MUSIC, max, 0)
        }
        return getMediaVolumePercent()
    }

    fun toggleSpeak(
        key: String,
        text: String,
        speechRate: Float = SacredAudioSynth.DEFAULT_SPEECH_RATE,
        loudBoost: Boolean = true
    ) {
        if (_isSpeaking.value && _activeSpeechKey.value == key) {
            stopSpeaking()
            return
        }
        speak(key, text, speechRate, loudBoost)
    }

    private fun selectVoiceForLocale(engine: TextToSpeech, localeTag: String) {
        val parts = localeTag.split("-")
        val lang = parts.getOrNull(0) ?: SacredAudioSynth.PRIMARY_LOCALE_LANG
        val country = parts.getOrNull(1).orEmpty()
        val matched = runCatching {
            val voices = engine.voices ?: return@runCatching null
            voices.filter { v -> v.locale.language.equals(lang, ignoreCase = true) }
                .sortedWith(
                    compareByDescending<Voice> { country.isNotEmpty() && it.locale.country.equals(country, ignoreCase = true) }
                        .thenByDescending { !it.isNetworkConnectionRequired }
                        .thenByDescending { it.quality }
                        .thenBy { it.latency }
                )
                .firstOrNull()
        }.getOrNull()

        if (matched != null) {
            val ok = runCatching { engine.setVoice(matched) }.getOrDefault(TextToSpeech.ERROR)
            if (ok == TextToSpeech.SUCCESS) return
        }

        val targetLocale = if (country.isNotEmpty()) Locale(lang, country) else Locale(lang)
        val res = runCatching { engine.setLanguage(targetLocale) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
        if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
            configureBestIndianHindiVoice(engine)
        }
    }

    /**
     * Speaks a shloka meaning or instruction using the user's selected regional language voice
     * when installed locally (falling back cleanly to Indian Hindi 'hi-IN'), while keeping
     * full conversational clarity off the Main Thread.
     */
    fun speakMeaning(
        key: String,
        text: String,
        localeTag: String,
        speechRate: Float = 0.90f,
        loudBoost: Boolean = true
    ) {
        if (_isSpeaking.value && _activeSpeechKey.value == key) {
            stopSpeaking()
            return
        }
        activeSpeakJob?.cancel()
        val gen = speakGeneration.incrementAndGet()
        _activeSpeechKey.value = key
        _isSpeaking.value = true

        activeSpeakJob = scope.launch {
            val engine = tts
            if (engine == null || !isTtsReady || text.isBlank()) {
                if (speakGeneration.get() == gen) {
                    _isSpeaking.value = false
                    _activeSpeechKey.value = null
                }
                return@launch
            }
            runCatching {
                requestAudioFocus()
                engine.stop()
                engine.setAudioAttributes(mediaSpeechAttributes)
                selectVoiceForLocale(engine, localeTag)
                engine.setSpeechRate((speechRate + 0.08f).coerceIn(0.80f, 1.15f))
                engine.setPitch(1.0f)

                val params = Bundle().apply {
                    putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, SacredAudioSynth.MAX_VOLUME)
                    putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, AudioManager.STREAM_MUSIC)
                }
                engine.speak(text.trim(), TextToSpeech.QUEUE_FLUSH, params, "${key}_${gen}_FINAL")
            }.onFailure {
                if (speakGeneration.get() == gen) {
                    _isSpeaking.value = false
                    _activeSpeechKey.value = null
                    abandonAudioFocus()
                }
            }
        }
    }

    fun speak(
        key: String,
        text: String,
        speechRate: Float = SacredAudioSynth.DEFAULT_SPEECH_RATE,
        loudBoost: Boolean = true
    ) {
        activeSpeakJob?.cancel()
        val gen = speakGeneration.incrementAndGet()
        _activeSpeechKey.value = key
        _isSpeaking.value = true

        activeSpeakJob = scope.launch {
            val engine = tts
            if (engine == null || !isTtsReady) {
                if (speakGeneration.get() == gen) {
                    _isSpeaking.value = false
                    _activeSpeechKey.value = null
                }
                return@launch
            }

            val segments = SanskritTtsPreprocessor.buildChantingSegments(text)
            if (segments.isEmpty() || !isActive || speakGeneration.get() != gen) {
                if (speakGeneration.get() == gen) {
                    _isSpeaking.value = false
                    _activeSpeechKey.value = null
                }
                return@launch
            }

            runCatching {
                requestAudioFocus()
                engine.stop()
                engine.setAudioAttributes(mediaSpeechAttributes)
                // Always restore devotional Sanskrit / hi-IN voice for shlokas & mantras
                configureBestIndianHindiVoice(engine)
                engine.setSpeechRate(speechRate.coerceIn(0.6f, 1.3f))
                engine.setPitch(SacredAudioSynth.DEFAULT_PITCH)

                // Batch very long chapters gently if needed so binder queue stays snappy
                val effectiveSegments = if (segments.size > 28) {
                    segments.chunked(2).map { pair ->
                        SanskritTtsPreprocessor.ChantingSegment(
                            text = pair.joinToString(" ") { it.text },
                            pauseAfterMs = pair.last().pauseAfterMs
                        )
                    }
                } else {
                    segments
                }

                effectiveSegments.forEachIndexed { index, segment ->
                    if (!isActive || speakGeneration.get() != gen) return@launch
                    val queueMode = if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
                    val isLast = index == effectiveSegments.lastIndex
                    val utteranceId = if (isLast) "${key}_${gen}_FINAL" else "${key}_${gen}_part_$index"

                    val params = Bundle().apply {
                        putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, SacredAudioSynth.MAX_VOLUME)
                        putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, AudioManager.STREAM_MUSIC)
                    }

                    engine.speak(segment.text, queueMode, params, utteranceId)

                    if (!isLast && segment.pauseAfterMs > 0L) {
                        engine.playSilentUtterance(
                            segment.pauseAfterMs,
                            TextToSpeech.QUEUE_ADD,
                            "${key}_${gen}_pause_$index"
                        )
                    }
                }
            }.onFailure {
                if (speakGeneration.get() == gen) {
                    _isSpeaking.value = false
                    _activeSpeechKey.value = null
                    abandonAudioFocus()
                }
            }
        }
    }

    fun stopSpeaking() {
        speakGeneration.incrementAndGet()
        activeSpeakJob?.cancel()
        activeSpeakJob = null
        _isSpeaking.value = false
        _activeSpeechKey.value = null
        scope.launch {
            runCatching { tts?.stop() }
            abandonAudioFocus()
        }
    }

    /**
     * Plays a rich, full-volume brass temple bell (घंटी) with sanctum echo tail.
     * Cancels any prior tone immediately so rapid taps never stall AudioFlinger.
     */
    fun playTempleBellChime(soft: Boolean = false, loudBoost: Boolean = true) {
        activeToneJob?.cancel()
        val gen = toneGeneration.incrementAndGet()
        activeToneJob = scope.launch {
            val pcm = SacredAudioSynth.generateTempleBellPcm(
                soft = soft,
                loudBoost = loudBoost,
                sampleRate = SacredAudioSynth.BELL_SAMPLE_RATE
            )
            playPcmBuffer(pcm = pcm, sampleRate = SacredAudioSynth.BELL_SAMPLE_RATE, gen = gen)
        }
    }

    /**
     * Plays a resonant sacred conch (शंखनाद) tone at full Media volume.
     */
    fun playShankh(loudBoost: Boolean = true) {
        activeToneJob?.cancel()
        val gen = toneGeneration.incrementAndGet()
        activeToneJob = scope.launch {
            val pcm = SacredAudioSynth.generateShankhPcm(
                loudBoost = loudBoost,
                sampleRate = SacredAudioSynth.SHANKH_SAMPLE_RATE
            )
            playPcmBuffer(pcm = pcm, sampleRate = SacredAudioSynth.SHANKH_SAMPLE_RATE, gen = gen)
        }
    }

    private suspend fun playPcmBuffer(pcm: ShortArray, sampleRate: Int, gen: Int) {
        var track: AudioTrack? = null
        _isPlayingTone.value = true
        try {
            val format = AudioFormat.Builder()
                .setSampleRate(sampleRate)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()

            track = AudioTrack.Builder()
                .setAudioAttributes(mediaToneAttributes)
                .setAudioFormat(format)
                .setBufferSizeInBytes(pcm.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            val activeTrack = track ?: return
            if (activeTrack.state != AudioTrack.STATE_INITIALIZED) return

            activeTrack.setVolume(AudioTrack.getMaxVolume())
            activeTrack.write(pcm, 0, pcm.size)
            activeTrack.play()

            val durationMs = ((pcm.size.toDouble() / sampleRate.toDouble()) * 1000.0).toLong()
            // Cancellable coroutine delay keeps UI responsive and cleans up immediately on rapid re-tap
            delay(durationMs + 80L)
        } catch (_: CancellationException) {
            // Cancelled intentionally by a newer bell/shankh tap or lifecycle cleanup
        } catch (_: Throwable) {
            // Swallow audio device errors cleanly so UI never freezes or crashes
        } finally {
            runCatching { track?.stop() }
            runCatching { track?.release() }
            if (toneGeneration.get() == gen) {
                _isPlayingTone.value = false
            }
        }
    }

    private fun requestAudioFocus() {
        val am = systemAudioManager ?: return
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val request = audioFocusRequest ?: AudioFocusRequest.Builder(
                    AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
                )
                    .setAudioAttributes(mediaSpeechAttributes)
                    .setAcceptsDelayedFocusGain(false)
                    .build()
                    .also { audioFocusRequest = it }
                am.requestAudioFocus(request)
            } else {
                @Suppress("DEPRECATION")
                am.requestAudioFocus(
                    null,
                    AudioManager.STREAM_MUSIC,
                    AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
                )
            }
        }
    }

    private fun abandonAudioFocus() {
        val am = systemAudioManager ?: return
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                audioFocusRequest?.let { am.abandonAudioFocusRequest(it) }
            } else {
                @Suppress("DEPRECATION")
                am.abandonAudioFocus(null)
            }
        }
    }

    fun release() {
        speakGeneration.incrementAndGet()
        activeSpeakJob?.cancel()
        activeToneJob?.cancel()
        val engine = tts
        tts = null
        isTtsReady = false
        Thread {
            runCatching { engine?.stop() }
            runCatching { engine?.shutdown() }
            abandonAudioFocus()
        }.start()
        scope.cancel()
    }
}
