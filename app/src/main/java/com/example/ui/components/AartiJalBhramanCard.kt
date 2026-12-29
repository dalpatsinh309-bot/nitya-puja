package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.AartiAndJalBhramanDatabase
import com.example.model.UserProfile

@Composable
fun AartiJalBhramanCard(
    profile: UserProfile,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (String, String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showHindiMeaning by remember { mutableStateOf(true) }
    val allKey = "aarti_jal_bhraman_all"
    val speakingAll = isSpeaking && activeSpeechKey == allKey

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("aarti_jal_bhraman_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocalFireDepartment,
                        contentDescription = "आरती एवं जल भ्रमण",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "आरती एवं आचमनी जल भ्रमण विधि",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "नैवेद्य अर्पण के तुरंत बाद (चरण A से D क्रमशः)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onBlowShankh,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("aarti_jal_shankh_button")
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
                        .testTag("aarti_jal_bell_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.NotificationsActive,
                        contentDescription = "घंटी बजाएं",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Show/Hide Simple Hindi Meaning Toggle
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "सरल हिंदी अर्थ दिखाएँ",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Switch(
                        checked = showHindiMeaning,
                        onCheckedChange = { showHindiMeaning = it },
                        modifier = Modifier.testTag("aarti_jal_meaning_toggle")
                    )
                }
            }

            // Play All (A→D) TTS button
            Button(
                onClick = {
                    val text = AartiAndJalBhramanDatabase.buildFullSpeechText(profile, includeMeaning = showHindiMeaning)
                    onToggleSpeak(allKey, text)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("aarti_jal_play_all_button"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(
                    imageVector = if (speakingAll) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (speakingAll) "संपूर्ण आरती पाठ रोकें" else "संपूर्ण आरती व जल भ्रमण सुनें (A→D TTS)",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Step-by-Step A, B, C, D Cards
            AartiAndJalBhramanDatabase.steps.forEach { step ->
                val stepKey = "aarti_jal_${step.id}"
                val speakingThis = isSpeaking && activeSpeechKey == stepKey
                val isJalStep = step.id == "aarti_step_c_achamani_jal_bhraman"

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("aarti_jal_step_${step.id}"),
                    shape = RoundedCornerShape(16.dp),
                    color = if (isJalStep) {
                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)
                    } else {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                    },
                    border = BorderStroke(
                        1.dp,
                        if (isJalStep) {
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                        } else {
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (isJalStep) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                            ) {
                                Text(
                                    text = step.badge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isJalStep) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            if (isJalStep) {
                                Icon(
                                    imageVector = Icons.Filled.WaterDrop,
                                    contentDescription = "जल शीतलीकरण",
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Text(
                                text = step.titleHindi,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Text(
                            text = step.instruction,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        ShlokaBlockCard(
                            label = "📖 शास्त्र प्रमाण: ${step.scripturalReference}",
                            lines = step.resolveShlokaLines(profile),
                            fontScale = fontScale,
                            simpleMeaning = if (showHindiMeaning) step.hindiMeaning else null
                        )

                        OutlinedButton(
                            onClick = {
                                onToggleSpeak(stepKey, step.buildSpeechText(profile, includeMeaning = showHindiMeaning))
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("aarti_jal_tts_${step.id}"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = if (speakingThis) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (speakingThis) "उच्चारण रोकें" else "${step.badge} सुनें (hi-IN TTS)",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            ScripturalReferenceBadge(reference = AartiAndJalBhramanDatabase.SCRIPTURAL_REFERENCE)
        }
    }
}
