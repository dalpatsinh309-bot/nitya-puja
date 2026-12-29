package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.SandhyaAndSamapanDatabase
import com.example.data.SandhyaSamapanStep
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.ui.components.ShlokaBlockCard

@Composable
fun SandhyaPujaScreen(
    profile: UserProfile,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (String, String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit,
    onMarkTodayPujaDone: () -> Unit = {},
    initialSection: Int = 0, // 0 = Sandhya Deepdaan (4), 1 = Mandatory Closing Sequence (6)
    modifier: Modifier = Modifier
) {
    var selectedSection by remember(initialSection) { mutableIntStateOf(initialSection.coerceIn(0, 1)) }
    var completedIds by remember { mutableStateOf(setOf<String>()) }
    var extensionCompletedIds by remember { mutableStateOf(setOf<String>()) }
    var showCompletionBanner by remember { mutableStateOf(false) }

    val sandhyaSteps = SandhyaAndSamapanDatabase.sandhyaPujaSteps
    val samapanSteps = SandhyaAndSamapanDatabase.pujaSamapanSteps
    val extensionSteps = SandhyaAndSamapanDatabase.charan17ExtensionSteps
    val visibleSteps = if (selectedSection == 0) sandhyaSteps else samapanSteps

    val totalCount = sandhyaSteps.size + samapanSteps.size
    val doneCount = completedIds.size
    val progress = if (totalCount > 0) doneCount.toFloat() / totalCount else 0f

    val sequenceSpeechKey = if (selectedSection == 0) "sandhya_all_speech" else "samapan_all_speech"
    val isSpeakingSequence = isSpeaking && activeSpeechKey == sequenceSpeechKey

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            userScrollEnabled = true,
            contentPadding = PaddingValues(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Evening Header Card
            item(key = "sandhya_header") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sandhya_puja_header_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primary
                            ) {
                                Icon(
                                    imageVector = if (selectedSection == 0) Icons.Filled.NightsStay else Icons.Filled.Verified,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(26.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (selectedSection == 0) {
                                        "संध्या पूजा एवं दीपदान विधि"
                                    } else {
                                        "अनिवार्य पूजा समापन क्रम (६ चरण)"
                                    },
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "प्रत्येक छोटी (संध्या) व बड़ी (नित्य) पूजा के अंत में ६-चरणीय समापन क्रम अनिवार्य है",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "पूर्ण क्रम प्रगति: ${doneCount.toDevanagariDigits()} / ${totalCount.toDevanagariDigits()}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                IconButton(
                                    onClick = onBlowShankh,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("sandhya_blow_shankh_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Air,
                                        contentDescription = "शंख बजाएं",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(
                                    onClick = onRingBell,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("sandhya_ring_bell_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.NotificationsActive,
                                        contentDescription = "घंटी बजाएं",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                        )

                        Button(
                            onClick = {
                                val text = SandhyaAndSamapanDatabase.buildFullSequenceSpeechText(visibleSteps, profile)
                                onToggleSpeak(sequenceSpeechKey, text)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("sandhya_play_all_tts_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = if (isSpeakingSequence) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isSpeakingSequence) {
                                    "संपूर्ण पाठ रोकें"
                                } else if (selectedSection == 0) {
                                    "संपूर्ण संध्या पाठ सुनें (श्लोक + अर्थ)"
                                } else {
                                    "संपूर्ण ६-चरणीय समापन सुनें (श्लोक + अर्थ)"
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Section Switcher Chips
            item(key = "sandhya_section_tabs") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedSection == 0,
                        onClick = { selectedSection = 0 },
                        label = {
                            Text(
                                text = "भाग १: संध्या व दीपदान (४)",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("tab_sandhya_part1")
                    )
                    FilterChip(
                        selected = selectedSection == 1,
                        onClick = { selectedSection = 1 },
                        label = {
                            Text(
                                text = "भाग २: समापन क्रम (६)",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("tab_sandhya_part2")
                    )
                }
            }

            // Sequential Step Cards
            items(visibleSteps, key = { it.id }) { step ->
                val isCompleted = step.id in completedIds
                val stepSpeechKey = "sandhya_step_${step.id}"
                val isSpeakingStep = isSpeaking && activeSpeechKey == stepSpeechKey

                SandhyaSamapanStepCard(
                    step = step,
                    profile = profile,
                    fontScale = fontScale,
                    isCompleted = isCompleted,
                    isSpeakingThis = isSpeakingStep,
                    onToggleComplete = {
                        completedIds = if (isCompleted) completedIds - step.id else completedIds + step.id
                    },
                    onToggleSpeak = {
                        onToggleSpeak(stepSpeechKey, step.buildSpeechText(profile))
                    }
                )
            }

            // Optional-but-recommended Charan 17 Extension: Sharangati, Asato Ma & Lokamangal
            if (selectedSection == 1) {
                item(key = "charan17_extension_header") {
                    val extAllKey = "charan17_extension_all_speech"
                    val isSpeakingExtAll = isSpeaking && activeSpeechKey == extAllKey
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("charan17_extension_header_card"),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                        ),
                        border = BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = SandhyaAndSamapanDatabase.CHARAN_17_EXTENSION_TITLE,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "📖 संदर्भ: ${SandhyaAndSamapanDatabase.CHARAN_17_EXTENSION_REFERENCE}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                            )
                            Button(
                                onClick = {
                                    onToggleSpeak(
                                        extAllKey,
                                        SandhyaAndSamapanDatabase.buildFullSequenceSpeechText(extensionSteps, profile)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("charan17_extension_play_all_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = if (isSpeakingExtAll) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isSpeakingExtAll) {
                                        "विस्तार प्रार्थना पाठ रोकें"
                                    } else {
                                        "तीनों प्रार्थनाएँ सुनें (श्लोक + अर्थ)"
                                    },
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }

                items(extensionSteps, key = { it.id }) { step ->
                    val isExtCompleted = step.id in extensionCompletedIds
                    val extSpeechKey = "charan17_ext_${step.id}"
                    val isSpeakingExt = isSpeaking && activeSpeechKey == extSpeechKey

                    SandhyaSamapanStepCard(
                        step = step,
                        profile = profile,
                        fontScale = fontScale,
                        isCompleted = isExtCompleted,
                        isSpeakingThis = isSpeakingExt,
                        onToggleComplete = {
                            extensionCompletedIds = if (isExtCompleted) {
                                extensionCompletedIds - step.id
                            } else {
                                extensionCompletedIds + step.id
                            }
                        },
                        onToggleSpeak = {
                            onToggleSpeak(extSpeechKey, step.buildSpeechText(profile))
                        }
                    )
                }
            }

            // Mandatory Sequence CTA Footer
            item(key = "sandhya_footer_cta") {
                if (selectedSection == 0) {
                    Button(
                        onClick = {
                            completedIds = completedIds + sandhyaSteps.map { it.id }
                            selectedSection = 1
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("sandhya_proceed_to_samapan_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "आगे बढ़ें: अनिवार्य पूजा समापन क्रम (६ चरण)",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = {
                                completedIds = completedIds + samapanSteps.map { it.id }
                                extensionCompletedIds = extensionCompletedIds + extensionSteps.map { it.id }
                                onMarkTodayPujaDone()
                                onRingBell()
                                showCompletionBanner = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("samapan_complete_puja_button"),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "पूजा सानंद संपन्न हुई (साधना कैलेंडर में दर्ज करें)",
                                fontWeight = FontWeight.Bold
                            )
                        }

                        AnimatedVisibility(
                            visible = showCompletionBanner,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Verified,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "ॐ तत्सत् श्रीब्रह्मार्पणमस्तु। आपकी पूजा संपूर्ण समापन क्रम सहित पूर्ण हो गई है।",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun SandhyaSamapanStepCard(
    step: SandhyaSamapanStep,
    profile: UserProfile,
    fontScale: Float,
    isCompleted: Boolean,
    isSpeakingThis: Boolean,
    onToggleComplete: () -> Unit,
    onToggleSpeak: () -> Unit
) {
    val dynamicBadge = step.dynamicDeityBadge(profile)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("sandhya_card_${step.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCompleted) {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (isCompleted) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isCompleted) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.primaryContainer
                    }
                ) {
                    Text(
                        text = step.stepBadge,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isCompleted) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        },
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Text(
                    text = step.titleHindi,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onToggleComplete,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("sandhya_toggle_${step.id}")
                ) {
                    Icon(
                        imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                        contentDescription = if (isCompleted) "चरण पूर्ण" else "चरण पूर्ण करें",
                        tint = if (isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                }
            }

            // Vastu Direction Highlight
            if (!step.vastuDirection.isNullOrBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Explore,
                            contentDescription = "वास्तु दिशा",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "वास्तु दिशा: ${step.vastuDirection}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            // Dynamic Kuldevta / Kuldevi / Ishta / Guru Protection Strip
            if (dynamicBadge != null) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sandhya_dynamic_deity_${step.id}"),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Shield,
                            contentDescription = "व्यक्तिगत देव स्मरण",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = dynamicBadge,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Instruction Text
            Text(
                text = step.resolveInstruction(profile),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Sanskrit Shloka with automatic Scriptural Reference Badge
            ShlokaBlockCard(
                label = "📖 शास्त्र प्रमाण: ${step.scripturalReference}",
                lines = step.sanskritLines,
                fontScale = fontScale,
                simpleMeaning = step.hindiMeaning
            )

            // Dedicated Hindi TTS button (shloka + meaning with danda pauses)
            OutlinedButton(
                onClick = onToggleSpeak,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("sandhya_tts_${step.id}"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = if (isSpeakingThis) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                    contentDescription = if (isSpeakingThis) "रोकें" else "सुनें",
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isSpeakingThis) "उच्चारण रोकें" else "श्लोक एवं हिंदी अर्थ सुनें (hi-IN TTS)",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
