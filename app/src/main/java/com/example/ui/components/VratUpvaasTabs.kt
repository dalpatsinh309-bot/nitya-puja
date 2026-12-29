package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.EkadashiCalendarItem
import com.example.data.FastingType
import com.example.data.GeneratedVratSankalpa
import com.example.data.VratEntry
import com.example.data.VratUpvaasDatabase
import com.example.util.TransliterationScript

@Composable
fun VratSankalpaAndVidhiTab(
    vrat: VratEntry,
    fastingType: FastingType,
    sankalpa: GeneratedVratSankalpa,
    fontScale: Float,
    isSpeakingKey: String?,
    isSpeaking: Boolean,
    onCopy: (String) -> Unit,
    onToggleSpeak: (String, String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Live Dynamic Sankalpa Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("vrat_sankalpa_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
            ),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.55f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "स्वतः निर्मित व्रत संकल्प मंत्र (Live IST)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "प्रातः स्नान के बाद दाहिने हाथ में जल, अक्षत एवं पुष्प लेकर यह संकल्प बोलें:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                )

                Text(
                    text = sankalpa.sanskritDevanagari,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Medium
                )

                if (sankalpa.scriptUsed != TransliterationScript.DEVANAGARI) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "आपकी भाषा लिपि में (${sankalpa.scriptUsed.labelHindi}):",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = sankalpa.transliteratedText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                ScripturalReferenceBadge(reference = sankalpa.scripturalReference)

                val sankalpaKey = "vrat_sankalpa_${vrat.id}_${fastingType.id}"
                val speakingThis = isSpeaking && isSpeakingKey == sankalpaKey
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { onCopy(sankalpa.sanskritDevanagari) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("vrat_sankalpa_copy_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("कॉपी करें", maxLines = 1)
                    }
                    Button(
                        onClick = { onToggleSpeak(sankalpaKey, sankalpa.sanskritDevanagari) },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(48.dp)
                            .testTag("vrat_sankalpa_tts_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = if (speakingThis) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (speakingThis) "रोकें" else "संकल्प सुनें", maxLines = 1)
                    }
                }
            }
        }

        // Deity Dhyan Shloka (with automatic Scriptural Reference Badge)
        ShlokaBlockCard(
            label = "📖 शास्त्र प्रमाण: ${vrat.dhyanShlokaRef}",
            lines = vrat.dhyanShlokaLines,
            fontScale = fontScale,
            simpleMeaning = "${vrat.deityNameHindi} का ध्यान मंत्र"
        )

        // Japa Mantra Card
        MantraBlockCard(
            text = vrat.japaMantra,
            fontScale = fontScale
        )

        // Katha Summary & TTS Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "संक्षिप्त व्रत कथा एवं महत्व",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = vrat.kathaSummaryHindi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!vrat.communityHint.isNullOrBlank()) {
                    Text(
                        text = "प्रमुख क्षेत्र / परंपरा: ${vrat.communityHint}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
                ScripturalReferenceBadge(reference = vrat.scripturalCitation)

                val kathaKey = "vrat_katha_${vrat.id}"
                val speakingKatha = isSpeaking && isSpeakingKey == kathaKey
                OutlinedButton(
                    onClick = {
                        val ttsText = "${vrat.nameHindi}। ${vrat.dhyanShlokaLines.joinToString(" ")}॥ जप मंत्र: ${vrat.japaMantra}॥ कथा सार: ${vrat.kathaSummaryHindi}॥"
                        onToggleSpeak(kathaKey, ttsText)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("vrat_katha_tts_button"),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = if (speakingKatha) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (speakingKatha) "रोकें" else "ध्यान श्लोक व कथा सुनें (hi-IN TTS)", maxLines = 1)
                }
            }
        }
    }
}

@Composable
fun VratRulesAndDietTab(
    vrat: VratEntry,
    fastingType: FastingType
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Allowed Diet Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("vrat_allowed_diet_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "${fastingType.labelHindi} — क्या ग्रहण करें (अनुमत)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                fastingType.allowedDiet.forEach { line ->
                    Text(text = "• $line", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }

        // Prohibited Diet Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Block, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                    Text(
                        text = "क्या वर्जित है (त्याग योग्य)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
                fastingType.prohibitedDiet.forEach { line ->
                    Text(text = "• $line", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                }
            }
        }

        // Vrat Specific Rules
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${vrat.nameHindi} के विशेष नियम",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                vrat.specificRulesHindi.forEach { rule ->
                    Text(text = "• $rule", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        // Shastriya Pramana Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("vrat_shastriya_pramana_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Verified, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text(
                        text = "शास्त्रीय प्रमाण (Shastriya Pramana)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = fastingType.shastriyaNote,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                ScripturalReferenceBadge(reference = fastingType.shastriyaReference)
                ScripturalReferenceBadge(reference = VratUpvaasDatabase.GENERAL_VRAT_CITATION)
            }
        }
    }
}

@Composable
fun VratParanaTab(
    vrat: VratEntry,
    selectedEkadashi: EkadashiCalendarItem?,
    targetScript: TransliterationScript,
    fontScale: Float,
    isSpeakingKey: String?,
    isSpeaking: Boolean,
    onCopy: (String) -> Unit,
    onToggleSpeak: (String, String) -> Unit,
    onOpenMandatorySamapan: () -> Unit
) {
    val paranaMantra = VratUpvaasDatabase.generateParanaMantra(vrat, selectedEkadashi)
    val paranaTranslit = com.example.util.DevanagariTransliterator.transliterate(paranaMantra, targetScript)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Timing Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("vrat_parana_timing_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Filled.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Text(
                        text = "पारण (व्रत खोलने) का शुभ नियम",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = vrat.paranaTimingRule,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = vrat.paranaSpecialNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                )
                ScripturalReferenceBadge(reference = vrat.scripturalCitation)
            }
        }

        // Gograas & Daan Steps
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "पारण से पूर्व नैवेद्य, गोग्रास एवं दान विधि",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text("१. सर्वप्रथम आराध्य देव को तुलसी दल व शुद्ध जल सहित सात्विक नैवेद्य अर्पित करें।", style = MaterialTheme.typography.bodyMedium)
                Text("२. भोजन का प्रथम भाग गाय (गोग्रास), ब्राह्मण अथवा किसी जरूरतमंद को श्रद्धापूर्वक दान करें।", style = MaterialTheme.typography.bodyMedium)
                Text("३. नीचे दिया गया पारण क्षमा व समर्पण मंत्र बोलकर ही व्रत का पारण करें।", style = MaterialTheme.typography.bodyMedium)
            }
        }

        // Parana Kshama & Samarpan Mantra
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("vrat_parana_mantra_card"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.58f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "पारण क्षमा एवं समर्पण मंत्र",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = paranaMantra,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Medium
                )
                if (targetScript != TransliterationScript.DEVANAGARI) {
                    Text(
                        text = paranaTranslit,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                ScripturalReferenceBadge(reference = "पद्म पुराण एवं स्मृति ग्रंथ · ${vrat.scripturalCitation}")

                val paranaKey = "vrat_parana_${vrat.id}"
                val speakingParana = isSpeaking && isSpeakingKey == paranaKey
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { onCopy(paranaMantra) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("vrat_parana_copy_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("कॉपी करें", maxLines = 1)
                    }
                    Button(
                        onClick = { onToggleSpeak(paranaKey, paranaMantra) },
                        modifier = Modifier
                            .weight(1.2f)
                            .height(48.dp)
                            .testTag("vrat_parana_tts_button"),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = if (speakingParana) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (speakingParana) "रोकें" else "मंत्र सुनें", maxLines = 1)
                    }
                }
            }
        }

        // Mandatory 6-Step Puja Samapan CTA
        Button(
            onClick = onOpenMandatorySamapan,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("vrat_open_mandatory_samapan_button"),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "आगे: अनिवार्य ६-चरणीय पूजा समापन क्रम खोलें",
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
        }
    }
}
