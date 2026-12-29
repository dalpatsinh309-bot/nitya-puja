package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.BhogCategory
import com.example.data.NaivedyaDatabase
import com.example.model.UserProfile
import com.example.util.TransliterationScript

@Composable
fun DynamicNaivedyaCard(
    profile: UserProfile,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (String, String) -> Unit,
    onRingBell: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val deityOptions = remember(profile) { NaivedyaDatabase.buildDeityOptions(profile) }
    val fruitPresets = remember { NaivedyaDatabase.bhogPresets.filter { it.category == BhogCategory.SEASONAL_FRUITS } }
    val traditionalPresets = remember { NaivedyaDatabase.bhogPresets.filter { it.category == BhogCategory.TRADITIONAL_BHOG } }

    var selectedDeityOptionId by remember(deityOptions) { mutableStateOf(deityOptions.first().id) }
    var customDeityText by remember { mutableStateOf("") }

    var selectedBhogPresetId by remember { mutableStateOf(fruitPresets.first().id) }
    var customBhogText by remember { mutableStateOf("") }

    var showCopied by remember { mutableStateOf(false) }

    val effectiveDeityInput = customDeityText.trim().ifBlank {
        deityOptions.firstOrNull { it.id == selectedDeityOptionId }?.sanskritDative
            ?: "सर्वेभ्यो देवेभ्यो"
    }
    val effectiveBhogInput = customBhogText.trim().ifBlank {
        NaivedyaDatabase.bhogPresets.firstOrNull { it.id == selectedBhogPresetId }?.sanskritTerm
            ?: "ऋतुफलम्"
    }

    val offering = remember(effectiveDeityInput, effectiveBhogInput, profile.appLanguage) {
        NaivedyaDatabase.buildNaivedyaOffering(
            deityNameInput = effectiveDeityInput,
            bhogItemInput = effectiveBhogInput,
            targetScript = profile.appLanguage.transliterationScript
        )
    }

    val ttsKey = "dynamic_naivedya_mantra"
    val speakingThis = isSpeaking && activeSpeechKey == ttsKey

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("dynamic_naivedya_card"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Card Header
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
                        imageVector = Icons.Filled.Restaurant,
                        contentDescription = "नैवेद्य भोग अर्पण",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "डायनामिक नैवेद्य (भोग) अर्पण मंत्र",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "देवता एवं मौसमी फल/भोग चुनें या लिखें — मंत्र व TTS स्वतः अपडेट होगा",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onRingBell,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("naivedya_ring_bell_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.NotificationsActive,
                        contentDescription = "घंटी बजाएं",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 1. One-Tap Deity Switcher
            Text(
                text = "१. देवता चुनें (प्रोफ़ाइल व पूजा अनुसार)",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                deityOptions.forEach { opt ->
                    val isSelected = customDeityText.isBlank() && selectedDeityOptionId == opt.id
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedDeityOptionId = opt.id
                            customDeityText = ""
                        },
                        label = {
                            Text(
                                text = opt.labelHindi,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("naivedya_deity_${opt.id}")
                    )
                }
            }

            OutlinedTextField(
                value = customDeityText,
                onValueChange = { customDeityText = it },
                label = { Text("स्वयं देवता जोड़ें (इच्छानुसार)") },
                placeholder = { Text("उदा. श्री बाबा रामदेव जी / कुलदेवी माँ...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("naivedya_custom_deity_input"),
                shape = RoundedCornerShape(14.dp)
            )

            // 2. Seasonal Fruit & Traditional Bhog Selector
            Text(
                text = "२. मौसमी फल (ऋतुफलम्) चुनें",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                fruitPresets.forEach { preset ->
                    val isSelected = customBhogText.isBlank() && selectedBhogPresetId == preset.id
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedBhogPresetId = preset.id
                            customBhogText = ""
                        },
                        label = { Text("${preset.labelHindi} (${preset.sanskritTerm})", maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("naivedya_bhog_${preset.id}")
                    )
                }
            }

            Text(
                text = "पारंपरिक भोग एवं सात्विक भोजन",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                traditionalPresets.forEach { preset ->
                    val isSelected = customBhogText.isBlank() && selectedBhogPresetId == preset.id
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedBhogPresetId = preset.id
                            customBhogText = ""
                        },
                        label = { Text(preset.labelHindi, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.tertiary,
                            selectedLabelColor = MaterialTheme.colorScheme.onTertiary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("naivedya_bhog_${preset.id}")
                    )
                }
            }

            OutlinedTextField(
                value = customBhogText,
                onValueChange = { customBhogText = it },
                label = { Text("स्वयं भोग लिखें (इच्छानुसार)") },
                placeholder = { Text("उदा. ताज़ा आम और मिश्री") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("naivedya_custom_bhog_input"),
                shape = RoundedCornerShape(14.dp)
            )

            // 3. Live Universal Naivedya Mantra Display
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("naivedya_live_mantra_box"),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "कॉमन वैदिक / पौराणिक नैवेद्य मंत्र",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = offering.sanskritDevanagari,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = (16f * fontScale).sp,
                            lineHeight = (26f * fontScale).sp
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Medium
                    )

                    if (offering.scriptUsed != TransliterationScript.DEVANAGARI) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "आपकी भाषा लिपि में (${offering.scriptUsed.labelHindi}):",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = offering.transliteratedText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }

                    ScripturalReferenceBadge(reference = offering.scripturalReference)
                }
            }

            // 4. Smart Tulsi / Bilvapatra / Water Reminder
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("naivedya_leaf_reminder"),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.Eco,
                        contentDescription = "तुलसी एवं बिल्वपत्र नियम",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = offering.leafReminder,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // 5. Copy & Dynamic TTS Audio Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        clipboardManager.setText(AnnotatedString(offering.sanskritDevanagari))
                        showCopied = true
                    },
                    modifier = Modifier
                        .weight(0.9f)
                        .height(48.dp)
                        .testTag("naivedya_copy_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("कॉपी करें", maxLines = 1)
                }
                Button(
                    onClick = { onToggleSpeak(ttsKey, offering.speechText) },
                    modifier = Modifier
                        .weight(1.3f)
                        .height(48.dp)
                        .testTag("naivedya_tts_button"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = if (speakingThis) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (speakingThis) "उच्चारण रोकें" else "भोग मंत्र सुनें (TTS)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            AnimatedVisibility(visible = showCopied, enter = fadeIn(), exit = fadeOut()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "नैवेद्य मंत्र क्लिपबोर्ड पर कॉपी हो गया।",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
