package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.RegionalFestival
import com.example.data.RegionalFestivalsDatabase
import com.example.model.IndianRegions
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.util.DevanagariTransliterator
import com.example.util.TransliterationScript

/**
 * Full-screen wrapper for the dedicated 'क्षेत्रीय पर्व एवं पूजा पद्धति' route.
 */
@Composable
fun RegionalFestivalsScreen(
    profile: UserProfile,
    activeFestivalId: String,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    showTransliteration: Boolean = true,
    onToggleSpeakFestival: (key: String, text: String) -> Unit,
    onToggleFestivalInSankalp: (festivalId: String) -> Unit,
    onClearFestivalInSankalp: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        RegionalFestivalsContent(
            profile = profile,
            activeFestivalId = activeFestivalId,
            isSpeaking = isSpeaking,
            activeSpeechKey = activeSpeechKey,
            showTransliteration = showTransliteration,
            onToggleSpeakFestival = onToggleSpeakFestival,
            onToggleFestivalInSankalp = onToggleFestivalInSankalp,
            onClearFestivalInSankalp = onClearFestivalInSankalp,
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        )
    }
}

/**
 * Reusable State/UT-wise Regional Festivals list content — used both inside
 * the dedicated screen and as a tab inside PanchangTabsScreen.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionalFestivalsContent(
    profile: UserProfile,
    activeFestivalId: String,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    showTransliteration: Boolean = true,
    onToggleSpeakFestival: (key: String, text: String) -> Unit,
    onToggleFestivalInSankalp: (festivalId: String) -> Unit,
    onClearFestivalInSankalp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val profileRegionCode = remember(profile.state) {
        IndianRegions.findRegion(profile.state)?.code ?: "UP"
    }
    var selectedRegionCode by remember(profileRegionCode) {
        mutableStateOf(profileRegionCode)
    }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var showAllNorthIndia by remember(profileRegionCode) {
        mutableStateOf(profileRegionCode !in RegionalFestivalsDatabase.coveredRegionCodes)
    }

    val selectedRegion = remember(selectedRegionCode) {
        IndianRegions.allRegions.firstOrNull { it.code == selectedRegionCode }
            ?: IndianRegions.allRegions.first()
    }
    val regionFestivals = remember(selectedRegionCode) {
        RegionalFestivalsDatabase.festivalsForRegion(selectedRegionCode)
    }
    val displayedFestivals = if (showAllNorthIndia) {
        RegionalFestivalsDatabase.allFestivals
    } else {
        regionFestivals
    }
    val activeFestival = remember(activeFestivalId) {
        RegionalFestivalsDatabase.findById(activeFestivalId)
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header + State/UT Selector Card
        item(key = "regional_festivals_header") {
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
                        Icon(
                            imageVector = Icons.Filled.Celebration,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "क्षेत्रीय पर्व एवं पूजा पद्धति",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "आपकी प्रोफ़ाइल राज्य (${profile.state}) से स्वतः जुड़ा हुआ · 100% ऑफ़लाइन",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = { dropdownExpanded = it },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val selectedCount = RegionalFestivalsDatabase.countForRegion(selectedRegion.code)
                        val countBadge = if (selectedCount > 0) " · ${selectedCount.toDevanagariDigits()} पर्व" else ""
                        OutlinedTextField(
                            value = "${selectedRegion.hindiName} (${selectedRegion.englishName})$countBadge",
                            onValueChange = {},
                            readOnly = true,
                            singleLine = true,
                            label = { Text("राज्य / केंद्र शासित प्रदेश चुनें (State/UT)") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.LocationOn,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                                .testTag("festival_state_dropdown")
                        )

                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            IndianRegions.allRegions.forEach { region ->
                                val count = RegionalFestivalsDatabase.countForRegion(region.code)
                                val suffix = if (count > 0) " (${count.toDevanagariDigits()} पर्व)" else ""
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${region.hindiName} · ${region.englishName}",
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = if (count > 0) FontWeight.SemiBold else FontWeight.Normal,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (suffix.isNotBlank()) {
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(
                                                    text = suffix,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.primary,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    },
                                    onClick = {
                                        selectedRegionCode = region.code
                                        showAllNorthIndia = false
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = !showAllNorthIndia,
                            onClick = { showAllNorthIndia = false },
                            label = {
                                Text(
                                    text = "${selectedRegion.hindiName} (${regionFestivals.size.toDevanagariDigits()})",
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("festival_filter_selected_state")
                        )
                        FilterChip(
                            selected = showAllNorthIndia,
                            onClick = { showAllNorthIndia = true },
                            label = {
                                Text(
                                    text = "उत्तर भारत के सभी पर्व (${RegionalFestivalsDatabase.allFestivals.size.toDevanagariDigits()})",
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("festival_filter_north_india")
                        )
                    }
                }
            }
        }

        // Currently active Sankalpa festival banner
        if (activeFestival != null) {
            item(key = "active_sankalp_festival_banner") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("active_festival_sankalp_banner"),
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
                                text = "संकल्प में सक्रिय पर्व: ${activeFestival.title}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "दैनिक संस्कृत संकल्प व पूजा चरण ४ में स्वतः जुड़ गया है।",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                            )
                        }
                        IconButton(
                            onClick = onClearFestivalInSankalp,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("clear_festival_sankalp_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "संकल्प से पर्व हटाएँ",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }
        }

        // Notice if user's chosen state doesn't have entries yet
        if (!showAllNorthIndia && regionFestivals.isEmpty()) {
            item(key = "region_coming_soon") {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${selectedRegion.hindiName} के क्षेत्रीय पर्व शीघ्र जोड़े जा रहे हैं",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = "प्रथम चरण में उत्तर भारत के ११ राज्यों/केंद्र शासित प्रदेशों (उत्तर प्रदेश, उत्तराखंड, बिहार, झारखंड, पंजाब, चंडीगढ़, हरियाणा, दिल्ली, हिमाचल प्रदेश, जम्मू-कश्मीर व लद्दाख) के १८ प्रमुख पर्व जोड़े गए हैं। आप अभी ऊपर बटन से उत्तर भारत के सभी पर्व देख, सुन और अपने संकल्प में जोड़ सकते हैं।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { showAllNorthIndia = true },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("festival_explore_north_india_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("उत्तर भारत के १८ पर्व देखें")
                        }
                    }
                }
            }
        }

        // Festival Cards
        items(displayedFestivals, key = { it.id }) { festival ->
            val speechKey = "festival_${festival.id}"
            val isSpeakingThis = isSpeaking && activeSpeechKey == speechKey
            val isInSankalp = activeFestivalId == festival.id

            RegionalFestivalCard(
                festival = festival,
                appLanguageScript = profile.appLanguage.transliterationScript,
                showTransliteration = showTransliteration,
                isSpeaking = isSpeakingThis,
                isAddedToSankalp = isInSankalp,
                onToggleSpeak = { onToggleSpeakFestival(speechKey, festival.speechText) },
                onToggleAddToSankalp = { onToggleFestivalInSankalp(festival.id) }
            )
        }

        item(key = "festivals_bottom_spacer") {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun RegionalFestivalCard(
    festival: RegionalFestival,
    appLanguageScript: TransliterationScript,
    showTransliteration: Boolean,
    isSpeaking: Boolean,
    isAddedToSankalp: Boolean,
    onToggleSpeak: () -> Unit,
    onToggleAddToSankalp: () -> Unit
) {
    val transliteratedMantra = remember(festival.sanskritMantra, appLanguageScript, showTransliteration) {
        if (showTransliteration && appLanguageScript != TransliterationScript.DEVANAGARI) {
            DevanagariTransliterator.transliterate(festival.sanskritMantra, appLanguageScript)
        } else {
            ""
        }
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("festival_card_${festival.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = if (isAddedToSankalp) 1.5.dp else 1.dp,
            color = if (isAddedToSankalp) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Title + Timing + Region Badge
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = festival.regionGroupLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                    ) {
                        Text(
                            text = festival.tithiOrTiming,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Text(
                    text = festival.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            // (१) त्योहार क्यों मनाते हैं
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = "(१) त्योहार क्यों मनाते हैं:",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = festival.whyCelebrated,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            // (२) संक्षिप्त पूजा विधि
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = "(२) संक्षिप्त पूजा विधि:",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = festival.pujaVidhiShort,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // (३) मुख्य पौराणिक संस्कृत मंत्र व सरल हिंदी अर्थ
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "(३) मुख्य पौराणिक संस्कृत मंत्र:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = festival.sanskritMantra,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    if (transliteratedMantra.isNotBlank()) {
                        Text(
                            text = transliteratedMantra,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "सरल अर्थ: ${festival.simpleMeaningHindi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            // (४) हिंदी TTS ऑडियो बटन & (५) 'संकल्प में जोड़ें' बटन
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onToggleSpeak,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("festival_tts_${festival.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSpeaking) "रोकें" else "सुनें (TTS)",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Button(
                    onClick = onToggleAddToSankalp,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1.25f)
                        .heightIn(min = 48.dp)
                        .testTag("festival_sankalp_${festival.id}")
                ) {
                    Icon(
                        imageVector = if (isAddedToSankalp) Icons.Filled.CheckCircle else Icons.Filled.AddCircleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isAddedToSankalp) "संकल्प में जुड़ा ✓" else "संकल्प में जोड़ें",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
