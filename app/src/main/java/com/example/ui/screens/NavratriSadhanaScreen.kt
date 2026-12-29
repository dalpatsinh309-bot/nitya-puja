package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.NavratriDevi
import com.example.data.NavratriSadhanaDatabase
import com.example.data.NavratriType
import com.example.data.NavratriVidhiStep
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.util.AstronomicalPanchangEngine
import com.example.util.DevanagariTransliterator
import com.example.util.TransliterationScript
import kotlinx.coroutines.delay

@Composable
fun NavratriSadhanaScreen(
    profile: UserProfile,
    activeNavratriDeviId: String,
    japaCount: Int,
    completedMalasToday: Int,
    hapticsEnabled: Boolean,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    showTransliteration: Boolean = true,
    onToggleSpeak: (key: String, text: String) -> Unit,
    onToggleDeviInSankalp: (deviId: String) -> Unit,
    onClearDeviInSankalp: () -> Unit,
    onIncrementJapa: () -> Boolean,
    onResetJapa: () -> Unit,
    modifier: Modifier = Modifier
) {
    var timeBucket by remember { mutableLongStateOf(System.currentTimeMillis() / 900_000L) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(300_000L)
            val nextBucket = System.currentTimeMillis() / 900_000L
            if (nextBucket != timeBucket) {
                timeBucket = nextBucket
            }
        }
    }

    val liveDetection = remember(timeBucket) {
        NavratriSadhanaDatabase.detectLiveNavratriState(
            AstronomicalPanchangEngine.istCalendar(timeBucket * 900_000L)
        )
    }

    var selectedType by remember { mutableStateOf(liveDetection.recommendedType) }
    var showVidhiExpanded by remember { mutableStateOf(true) }
    val devis = remember(selectedType) { NavratriSadhanaDatabase.devisForType(selectedType) }
    val highlightedDeviDefault = remember(devis, liveDetection.activeTithiDay) {
        devis.firstOrNull { it.dayNumber == liveDetection.activeTithiDay } ?: devis.first()
    }
    var japaSelectedDeviId by remember(selectedType, activeNavratriDeviId) {
        mutableStateOf(
            NavratriSadhanaDatabase.findDeviById(activeNavratriDeviId)
                ?.takeIf { it.isGuptaMahavidya == selectedType.isGupta }
                ?.id ?: highlightedDeviDefault.id
        )
    }
    val japaDevi = remember(japaSelectedDeviId, devis) {
        devis.firstOrNull { it.id == japaSelectedDeviId } ?: highlightedDeviDefault
    }
    val activeSankalpDevi = remember(activeNavratriDeviId) {
        NavratriSadhanaDatabase.findDeviById(activeNavratriDeviId)
    }

    val haptics = LocalHapticFeedback.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            userScrollEnabled = true,
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero & 4 Navratri Switcher
            item(key = "navratri_header_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.primaryContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "नवरात्रि एवं शक्ति साधना",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "वर्ष की चारों नवरात्रियाँ · नवदुर्गा एवं दस महाविद्या विधान",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Live IST Tithi Status Badge
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (liveDetection.isExactNavratriWindow) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                            }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = if (liveDetection.isExactNavratriWindow) {
                                        "आज सक्रिय: ${liveDetection.activeNavratriType?.title} · दिन ${liveDetection.activeTithiDay.toDevanagariDigits()} (${liveDetection.currentTithiLabel})"
                                    } else {
                                        "आज की तिथि: ${liveDetection.currentTithiLabel} — दिन ${liveDetection.activeTithiDay.toDevanagariDigits()} की देवी स्वतः हाइलाइट है"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (liveDetection.isExactNavratriWindow) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onSecondaryContainer
                                    },
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        // 4 Navratri Type Filter Chips
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            NavratriType.entries.forEach { type ->
                                val isSelected = selectedType == type
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { selectedType = type },
                                    label = {
                                        Text(
                                            text = type.shortChipLabel,
                                            maxLines = 1
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = if (type.isGupta) {
                                            MaterialTheme.colorScheme.tertiaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.primaryContainer
                                        },
                                        selectedLabelColor = if (type.isGupta) {
                                            MaterialTheme.colorScheme.onTertiaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        }
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("navratri_type_${type.id}")
                                )
                            }
                        }

                        // Active Navratri Introduction
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = selectedType.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${selectedType.categoryLabel} · ${selectedType.monthPakshaLabel}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = selectedType.introduction,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // Active Sankalpa Devi Banner
            if (activeSankalpDevi != null) {
                item(key = "active_navratri_sankalp_banner") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("active_navratri_sankalp_banner"),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "संकल्प में सक्रिय शक्ति: ${activeSankalpDevi.name}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "मंत्र: ${activeSankalpDevi.mainMantra} — दैनिक संकल्प में स्वतः जुड़ा है।",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.88f)
                                )
                            }
                            IconButton(
                                onClick = onClearDeviInSankalp,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("clear_navratri_sankalp_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "संकल्प से हटाएँ",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }

            // Embedded 108 Japa Counter for the selected Devi's mantra
            item(key = "navratri_japa_counter") {
                NavratriJapaCounterCard(
                    activeDevi = japaDevi,
                    japaCount = japaCount,
                    completedMalasToday = completedMalasToday,
                    isSpeaking = isSpeaking && activeSpeechKey == "japa_${japaDevi.id}",
                    onToggleSpeak = {
                        onToggleSpeak("japa_${japaDevi.id}", "${japaDevi.name} का जप मंत्र: ${japaDevi.mainMantra}")
                    },
                    onIncrementBead = {
                        val completed = onIncrementJapa()
                        if (hapticsEnabled) {
                            haptics.performHapticFeedback(
                                if (completed) HapticFeedbackType.LongPress else HapticFeedbackType.TextHandleMove
                            )
                        }
                    },
                    onResetMala = onResetJapa
                )
            }

            // Complete Navratri Puja Vidhi Card (घटस्थापना, अखंड ज्योति, कन्या पूजन, हवन)
            item(key = "navratri_puja_vidhi_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clickable { showVidhiExpanded = !showVidhiExpanded }
                                .testTag("navratri_vidhi_toggle"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "पूर्ण नवरात्रि पूजन विधि (४ मुख्य विधान)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "घटस्थापना · अखंड ज्योति · कन्या पूजन · हवन विधि",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = if (showVidhiExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = if (showVidhiExpanded) "छुपाएँ" else "देखें"
                            )
                        }

                        AnimatedVisibility(visible = showVidhiExpanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                NavratriSadhanaDatabase.pujaVidhiSteps.forEach { vidhi ->
                                    NavratriVidhiRow(
                                        vidhi = vidhi,
                                        isSpeaking = isSpeaking && activeSpeechKey == vidhi.id,
                                        onToggleSpeak = { onToggleSpeak(vidhi.id, vidhi.speechText) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Section Header for Navadurga / Das Mahavidya
            item(key = "devis_section_header") {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (selectedType.isGupta) {
                            "दस महाविद्या साधना सूची (गुप्त नवरात्रि)"
                        } else {
                            "नवदुर्गा ध्यान एवं पूजा सूची (प्रतिपदा से नवमी)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (selectedType.isGupta) {
                            "अष्टमी विशेष: माता बगलामुखी (पीताम्बरा) · नवमी: माँ मातंगी व कमला"
                        } else {
                            "शुद्ध पौराणिक ध्यान श्लोक, हिंदी अर्थ, TTS ऑडियो, संकल्प व 108 जप"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Devi Cards
            items(devis, key = { it.id }) { devi ->
                val isTodayHighlighted = devi.dayNumber == liveDetection.activeTithiDay
                val isSpeakingThis = isSpeaking && activeSpeechKey == "devi_${devi.id}"
                val isInSankalp = activeNavratriDeviId == devi.id
                val isSelectedForJapa = japaSelectedDeviId == devi.id

                NavratriDeviCard(
                    devi = devi,
                    isTodayHighlighted = isTodayHighlighted,
                    isExactNavratriWindow = liveDetection.isExactNavratriWindow,
                    appLanguageScript = profile.appLanguage.transliterationScript,
                    showTransliteration = showTransliteration,
                    isSpeaking = isSpeakingThis,
                    isAddedToSankalp = isInSankalp,
                    isSelectedForJapa = isSelectedForJapa,
                    onToggleSpeak = { onToggleSpeak("devi_${devi.id}", devi.speechText) },
                    onToggleAddToSankalp = { onToggleDeviInSankalp(devi.id) },
                    onSelectForJapa = { japaSelectedDeviId = devi.id }
                )
            }

            item(key = "navratri_bottom_spacer") {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun NavratriJapaCounterCard(
    activeDevi: NavratriDevi,
    japaCount: Int,
    completedMalasToday: Int,
    isSpeaking: Boolean,
    onToggleSpeak: () -> Unit,
    onIncrementBead: () -> Unit,
    onResetMala: () -> Unit
) {
    val progress = (japaCount / 108f).coerceIn(0f, 1f)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("navratri_japa_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.52f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.SelfImprovement,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "108 जप काउंटर · ${activeDevi.name}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = activeDevi.mainMantra,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = onToggleSpeak,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("navratri_japa_speak_button")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = if (isSpeaking) "रोकें" else "जप मंत्र सुनें"
                    )
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.secondary,
                trackColor = MaterialTheme.colorScheme.surface
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onIncrementBead,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("navratri_japa_increment_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.TouchApp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "जप करें: ${japaCount.toDevanagariDigits()} / १०८",
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Text(
                        text = "माला: ${completedMalasToday.toDevanagariDigits()}",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
                    )
                }
                IconButton(
                    onClick = onResetMala,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("navratri_japa_reset_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "माला रीसेट करें"
                    )
                }
            }
        }
    }
}

@Composable
private fun NavratriVidhiRow(
    vidhi: NavratriVidhiStep,
    isSpeaking: Boolean,
    onToggleSpeak: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = vidhi.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onToggleSpeak,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("navratri_vidhi_tts_${vidhi.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = if (isSpeaking) "रोकें" else "विधि सुनें",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            Text(
                text = vidhi.shortSummary,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = vidhi.detailedSteps,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "मंत्र: ${vidhi.mantra}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun NavratriDeviCard(
    devi: NavratriDevi,
    isTodayHighlighted: Boolean,
    isExactNavratriWindow: Boolean,
    appLanguageScript: TransliterationScript,
    showTransliteration: Boolean,
    isSpeaking: Boolean,
    isAddedToSankalp: Boolean,
    isSelectedForJapa: Boolean,
    onToggleSpeak: () -> Unit,
    onToggleAddToSankalp: () -> Unit,
    onSelectForJapa: () -> Unit
) {
    val transliterated = remember(devi.dhyanaShloka, appLanguageScript, showTransliteration) {
        if (showTransliteration && appLanguageScript != TransliterationScript.DEVANAGARI) {
            DevanagariTransliterator.transliterate(devi.dhyanaShloka, appLanguageScript)
        } else {
            ""
        }
    }

    val borderColor = when {
        isAddedToSankalp -> MaterialTheme.colorScheme.primary
        isTodayHighlighted -> MaterialTheme.colorScheme.tertiary
        devi.isSpecialHighlight -> MaterialTheme.colorScheme.secondary
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("navratri_devi_card_${devi.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isTodayHighlighted) {
                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = if (isTodayHighlighted || isAddedToSankalp || devi.isSpecialHighlight) 1.5.dp else 1.dp,
            color = borderColor
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Badges + Name
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(
                            if (isTodayHighlighted) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.primaryContainer
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = devi.dayNumber.toDevanagariDigits(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isTodayHighlighted) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        }
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = devi.tithiLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        if (isTodayHighlighted) {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.primary
                            ) {
                                Text(
                                    text = if (isExactNavratriWindow) "आज सक्रिय आराधना" else "आज की तिथि",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        if (devi.isSpecialHighlight && devi.id == "mahavidya_8_bagalamukhi") {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.tertiary
                            ) {
                                Text(
                                    text = "अष्टमी विशेष · पीताम्बरा",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onTertiary,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                    Text(
                        text = devi.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = devi.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // Shloka / Mantra Block
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.42f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (devi.isGuptaMahavidya) "पौराणिक महाविद्या मंत्र व ध्यान:" else "शुद्ध पौराणिक ध्यान श्लोक:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = devi.dhyanaShloka,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    if (transliterated.isNotBlank()) {
                        Text(
                            text = transliterated,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "जप मंत्र: ${devi.mainMantra}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "सरल अर्थ: ${devi.simpleMeaningHindi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            // Action Buttons (TTS, Add to Sankalpa, Select for 108 Japa)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onToggleSpeak,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .weight(0.95f)
                        .heightIn(min = 48.dp)
                        .testTag("navratri_tts_${devi.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isSpeaking) "रोकें" else "सुनें",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                OutlinedButton(
                    onClick = onSelectForJapa,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .weight(0.95f)
                        .heightIn(min = 48.dp)
                        .testTag("navratri_select_japa_${devi.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.SelfImprovement,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isSelectedForJapa) "जप सक्रिय" else "108 जप",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = onToggleAddToSankalp,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp),
                    modifier = Modifier
                        .weight(1.25f)
                        .heightIn(min = 48.dp)
                        .testTag("navratri_sankalp_${devi.id}")
                ) {
                    Icon(
                        imageVector = if (isAddedToSankalp) Icons.Filled.CheckCircle else Icons.Filled.AddCircleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isAddedToSankalp) "जुड़ा ✓" else "संकल्प में जोड़ें",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
