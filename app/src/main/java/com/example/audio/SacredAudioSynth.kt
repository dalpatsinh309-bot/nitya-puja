package com.example.audio

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.sin
import kotlin.math.tanh
import kotlin.random.Random

/**
 * Pure Kotlin DSP synthesizer & audio configuration constants for 100% offline
 * devotional speech, resonant temple bell (घंटी), and sacred conch (शंखनाद).
 */
object SacredAudioSynth {

    const val PRIMARY_LOCALE_LANG = "hi"
    const val PRIMARY_LOCALE_COUNTRY = "IN"
    const val MAX_VOLUME = 1.0f

    const val SPEECH_RATE_SLOW = 0.70f
    const val SPEECH_RATE_CALM = SanskritTtsPreprocessor.CHANT_SPEECH_RATE // 0.80f
    const val SPEECH_RATE_NORMAL = 0.95f
    const val DEFAULT_SPEECH_RATE = SPEECH_RATE_CALM
    const val DEFAULT_PITCH = SanskritTtsPreprocessor.CHANT_PITCH // 0.94f

    const val BELL_SAMPLE_RATE = 22050
    const val SHANKH_SAMPLE_RATE = 22050
    const val LOUD_BOOST_GAIN_MB = 650 // +6.5 dB safe loudness enhancer boost

    data class SpeechSpeedPreset(
        val id: String,
        val label: String,
        val rate: Float
    )

    val speechSpeedPresets: List<SpeechSpeedPreset> = listOf(
        SpeechSpeedPreset(id = "slow", label = "धीमा (०.७०x)", rate = SPEECH_RATE_SLOW),
        SpeechSpeedPreset(id = "calm", label = "मंत्रोच्चार (०.८०x)", rate = SPEECH_RATE_CALM),
        SpeechSpeedPreset(id = "normal", label = "सामान्य (०.९५x)", rate = SPEECH_RATE_NORMAL)
    )

    /**
     * Prepares devotional Sanskrit/Hindi text into smooth, clearly paused chanting chunks
     * via SanskritTtsPreprocessor (visarga echo, samasa splitting, pada/shloka pauses).
     */
    fun prepareSpeechChunks(rawText: String): List<String> {
        return SanskritTtsPreprocessor.buildChantingSegments(rawText).map { it.text }
    }

    /**
     * Synthesizes a full-volume, rich brass temple bell (घंटी) with inharmonic partials,
     * gentle chorus beating, warm sanctum echo tail, and soft-limited peak normalization.
     */
    fun generateTempleBellPcm(
        soft: Boolean = false,
        loudBoost: Boolean = true,
        sampleRate: Int = BELL_SAMPLE_RATE
    ): ShortArray {
        val durationSec = if (soft) 1.6 else 3.2
        val numSamples = (sampleRate * durationSec).toInt()
        val dry = DoubleArray(numSamples)

        val baseFreq = if (soft) 660.0 else 528.0
        val decayScale = if (soft) 1.7 else 1.0

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            // Crisp brass mallet attack (5 ms)
            val attack = (t / 0.005).coerceAtMost(1.0)

            // Realistic brass bell partials: hum, fundamental, warm prime beating, tierce, quint, nominal & shimmer
            val sample =
                0.18 * exp(-t * 1.15 * decayScale) * sin(2.0 * PI * (baseFreq * 0.50) * t) +
                    0.46 * exp(-t * 1.35 * decayScale) * sin(2.0 * PI * baseFreq * t) +
                    0.16 * exp(-t * 1.50 * decayScale) * sin(2.0 * PI * (baseFreq * 1.0035) * t) +
                    0.15 * exp(-t * 2.15 * decayScale) * sin(2.0 * PI * (baseFreq * 1.198) * t) +
                    0.11 * exp(-t * 2.65 * decayScale) * sin(2.0 * PI * (baseFreq * 1.504) * t) +
                    0.20 * exp(-t * 2.85 * decayScale) * sin(2.0 * PI * (baseFreq * 2.002) * t) +
                    0.09 * exp(-t * 4.20 * decayScale) * sin(2.0 * PI * (baseFreq * 2.758) * t) +
                    0.05 * exp(-t * 5.80 * decayScale) * sin(2.0 * PI * (baseFreq * 3.992) * t)

            dry[i] = sample * attack
        }

        val withEcho = applySanctumEcho(
            input = dry,
            sampleRate = sampleRate,
            tapsMs = if (soft) intArrayOf(120, 260) else intArrayOf(145, 310, 510),
            tapGains = if (soft) doubleArrayOf(0.22, 0.11) else doubleArrayOf(0.30, 0.18, 0.09)
        )

        val targetPeak = when {
            soft && loudBoost -> 0.80
            soft -> 0.62
            loudBoost -> 0.96
            else -> 0.88
        }
        return normalizeAndSoftLimit(
            samples = withEcho,
            sampleRate = sampleRate,
            targetPeak = targetPeak,
            drive = if (loudBoost) 1.45 else 1.10,
            fadeOutMs = 160
        )
    }

    /**
     * Synthesizes a resonant sacred conch (शंखनाद) tone with natural breath rise,
     * gentle vibrato, rich brassy harmonics, airy conch sheen, and warm echo tail.
     */
    fun generateShankhPcm(
        loudBoost: Boolean = true,
        sampleRate: Int = SHANKH_SAMPLE_RATE
    ): ShortArray {
        val durationSec = 3.4
        val numSamples = (sampleRate * durationSec).toInt()
        val dry = DoubleArray(numSamples)
        val noiseRng = Random(108)
        var filteredNoise = 0.0

        val baseFreq = 233.08 // Sacred warm deep conch resonance (Bb3)
        var phase = 0.0

        for (i in 0 until numSamples) {
            val t = i.toDouble() / sampleRate
            val progress = t / durationSec

            // Natural breath envelope: gentle swell, steady resonant sustain, peaceful release
            val attackEnv = when {
                t < 0.42 -> sin((t / 0.42) * (PI / 2.0))
                else -> 1.0
            }
            val releaseEnv = when {
                t > 2.55 -> ((durationSec - t) / (durationSec - 2.55)).coerceIn(0.0, 1.0).let {
                    it * it * (3.0 - 2.0 * it)
                }
                else -> 1.0
            }
            val breathEnv = attackEnv * releaseEnv

            // Subtle pitch bend up as breath engages the conch, plus gentle organic vibrato
            val pitchRise = 1.0 - 0.065 * exp(-t * 5.8)
            val pitchDrop = if (t > 2.65) 1.0 - 0.025 * ((t - 2.65) / (durationSec - 2.65)) else 1.0
            val vibratoDepth = if (t > 0.35) 0.0065 else 0.002
            val vibrato = 1.0 + vibratoDepth * sin(2.0 * PI * 4.6 * t)

            val instFreq = baseFreq * pitchRise * pitchDrop * vibrato
            phase += 2.0 * PI * instFreq / sampleRate

            // Warm conch harmonic series (formant-weighted to feel brassy & deep, never piercing)
            val harmonicTone =
                0.56 * sin(phase) +
                    0.40 * sin(phase * 2.0) +
                    0.26 * sin(phase * 3.0) +
                    0.16 * sin(phase * 4.0) +
                    0.09 * sin(phase * 5.0) +
                    0.04 * sin(phase * 6.0)

            // Subtle breathy air texture smoothed via one-pole low-pass filter
            val white = noiseRng.nextDouble(-1.0, 1.0)
            filteredNoise = filteredNoise * 0.88 + white * 0.12
            val breathNoise = filteredNoise * 0.09 * (1.0 - 0.35 * progress)

            dry[i] = (harmonicTone + breathNoise) * breathEnv
        }

        val withEcho = applySanctumEcho(
            input = dry,
            sampleRate = sampleRate,
            tapsMs = intArrayOf(180, 390, 620),
            tapGains = doubleArrayOf(0.28, 0.16, 0.08)
        )

        val targetPeak = if (loudBoost) 0.95 else 0.86
        return normalizeAndSoftLimit(
            samples = withEcho,
            sampleRate = sampleRate,
            targetPeak = targetPeak,
            drive = if (loudBoost) 1.40 else 1.08,
            fadeOutMs = 200
        )
    }

    private fun applySanctumEcho(
        input: DoubleArray,
        sampleRate: Int,
        tapsMs: IntArray,
        tapGains: DoubleArray
    ): DoubleArray {
        val output = DoubleArray(input.size)
        for (i in input.indices) {
            var sum = input[i]
            for (tap in tapsMs.indices) {
                val delaySamples = (sampleRate * tapsMs[tap]) / 1000
                val srcIdx = i - delaySamples
                if (srcIdx >= 0) {
                    sum += input[srcIdx] * tapGains[tap]
                }
            }
            output[i] = sum
        }
        return output
    }

    private fun normalizeAndSoftLimit(
        samples: DoubleArray,
        sampleRate: Int,
        targetPeak: Double,
        drive: Double,
        fadeOutMs: Int
    ): ShortArray {
        var maxAbs = 0.0
        for (s in samples) {
            val a = kotlin.math.abs(s)
            if (a.isFinite() && a > maxAbs) maxAbs = a
        }
        val normScale = if (maxAbs > 1e-6) 1.0 / maxAbs else 1.0
        val tanhNorm = if (drive > 1.0) tanh(drive) else 1.0
        val fadeSamples = ((sampleRate * fadeOutMs) / 1000).coerceIn(1, samples.size)
        val fadeStart = samples.size - fadeSamples

        val pcm = ShortArray(samples.size)
        for (i in samples.indices) {
            val raw = if (samples[i].isFinite()) samples[i] * normScale else 0.0
            var shaped = if (drive > 1.0) tanh(raw * drive) / tanhNorm else raw

            if (i >= fadeStart) {
                val fadeRatio = (samples.size - 1 - i).toDouble() / fadeSamples.toDouble()
                val smoothFade = 0.5 * (1.0 - cos(PI * fadeRatio.coerceIn(0.0, 1.0)))
                shaped *= smoothFade
            }

            val intVal = (shaped * targetPeak * Short.MAX_VALUE).toInt()
            pcm[i] = intVal.coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }
        return pcm
    }

    /**
     * Helper to match the closest preset rate for UI selection chips.
     */
    fun isPresetSelected(currentRate: Float, presetRate: Float): Boolean {
        return kotlin.math.abs(currentRate - presetRate) < 0.04f
    }

    /**
     * Avoids unused warning for math helper imports while giving clear dB inspection.
     */
    fun peakToDecibels(peakFraction: Double): Double {
        return 20.0 * ln(peakFraction.coerceAtLeast(1e-9)) / ln(10.0)
    }
}
