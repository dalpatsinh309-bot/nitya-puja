package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.model.AppLanguage
import com.example.model.IndianRegion
import com.example.model.IndianRegions
import com.example.model.RegionZone

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun IndianRegionSelectorSection(
    stateValue: String,
    cityValue: String,
    onSelectRegion: (IndianRegion) -> Unit,
    onCityChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showRegionDialog by remember { mutableStateOf(false) }

    val resolvedRegion = remember(stateValue) { IndianRegions.findRegion(stateValue) }
    val activeSystem = remember(stateValue, cityValue) {
        IndianRegions.getPanchangSystemForLocation(stateValue, cityValue)
    }
    val sanskritState = remember(stateValue) { IndianRegions.sanskritStateName(stateValue) }
    val sanskritCity = remember(cityValue) { IndianRegions.sanskritCityName(cityValue) }

    val displayStateText = resolvedRegion?.displayLabel ?: stateValue

    if (showRegionDialog) {
        IndianRegionPickerDialog(
            selectedRegion = resolvedRegion,
            onDismiss = { showRegionDialog = false },
            onSelect = { region ->
                onSelectRegion(region)
                showRegionDialog = false
            }
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // State / Union Territory Dropdown Trigger (All 28 States + 8 UTs)
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = displayStateText,
                onValueChange = {},
                readOnly = true,
                label = { Text("राज्य / केंद्र शासित प्रदेश (28 राज्य व 8 UT)") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = "राज्य चुनें"
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("profile_state_selector"),
                shape = RoundedCornerShape(12.dp)
            )
            // Full-area accessible click overlay so tapping anywhere opens the picker cleanly
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable(onClick = { showRegionDialog = true })
            )
        }

        // City / District Input
        OutlinedTextField(
            value = cityValue,
            onValueChange = onCityChange,
            label = { Text("शहर / जिला / क्षेत्र (City / District)") },
            placeholder = { Text("उदा. वाराणसी, सिलचर, पुणे, कोच्चि...") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("profile_city_input"),
            shape = RoundedCornerShape(12.dp)
        )

        // Quick city chips for the selected State/UT
        val suggestedCities = resolvedRegion?.sampleCities.orEmpty()
        if (suggestedCities.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                suggestedCities.forEach { sampleCity ->
                    FilterChip(
                        selected = cityValue.equals(sampleCity, ignoreCase = true),
                        onClick = { onCityChange(sampleCity) },
                        label = { Text(sampleCity, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }
        }

        // Live Auto-Mapped Panchang System & Sankalpa Location Preview
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("profile_regional_panchang_preview"),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.CalendarMonth,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "स्वतः चयनित पंचांग प्रणाली: ${activeSystem.labelHindi}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = activeSystem.descriptionHindi,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (resolvedRegion?.regionalNote?.isNotBlank() == true) {
                    Text(
                        text = "विशेष: ${resolvedRegion.regionalNote}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
                Text(
                    text = "संकल्प स्थान: ...आर्यावर्तैकदेशान्तर्गते $sanskritState-प्रान्ते $sanskritCity-क्षेत्रे...",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun IndianRegionPickerDialog(
    selectedRegion: IndianRegion?,
    onDismiss: () -> Unit,
    onSelect: (IndianRegion) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedZone by remember { mutableStateOf<RegionZone?>(null) }

    val filteredGrouped = remember(searchQuery, selectedZone) {
        val base = IndianRegions.search(searchQuery).let { list ->
            if (selectedZone == null) list else list.filter { it.zone == selectedZone }
        }
        RegionZone.entries.mapNotNull { zone ->
            val items = base.filter { it.zone == zone }
            if (items.isEmpty()) null else zone to items
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "राज्य / केंद्र शासित प्रदेश चुनें",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "भारत के सभी 28 राज्य एवं 8 केंद्र शासित प्रदेश (कुल 36)",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("खोजें (उदा. असम, Kerala, दिल्ली)...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "साफ़ करें")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("region_search_input")
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = selectedZone == null,
                        onClick = { selectedZone = null },
                        label = { Text("सभी (36)") },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                    RegionZone.entries.forEach { zone ->
                        val count = remember(zone) { IndianRegions.allRegions.count { it.zone == zone } }
                        FilterChip(
                            selected = selectedZone == zone,
                            onClick = { selectedZone = if (selectedZone == zone) null else zone },
                            label = { Text("${zone.hindiLabel} ($count)") },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (filteredGrouped.isEmpty()) {
                        item {
                            Text(
                                text = "कोई मिलान नहीं मिला। कृपया हिन्दी या अंग्रेज़ी नाम से खोजें।",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }
                    filteredGrouped.forEach { (zone, regions) ->
                        item(key = "zone_${zone.name}") {
                            Text(
                                text = "${zone.displayHeader} — ${regions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                            )
                        }
                        items(regions, key = { it.code }) { region ->
                            val isSelected = selectedRegion?.code == region.code
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 52.dp)
                                    .clickable { onSelect(region) }
                                    .testTag("region_option_${region.code}"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                },
                                border = if (isSelected) {
                                    BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                                } else {
                                    null
                                }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = region.displayLabel,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                            color = if (isSelected) {
                                                MaterialTheme.colorScheme.onPrimaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onSurface
                                            },
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = region.panchangSystem.displayLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "चयनित",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text("बंद करें")
            }
        }
    )
}

@Composable
fun ScheduledLanguagePickerField(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        LanguagePickerDialog(
            selectedLanguage = selectedLanguage,
            onDismiss = { showDialog = false },
            onSelect = { lang ->
                onSelectLanguage(lang)
                showDialog = false
            }
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = selectedLanguage.nativeLabel,
                onValueChange = {},
                readOnly = true,
                label = { Text("भाषा चयन (सभी 22 अनुसूचित भारतीय भाषाएँ)") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Language,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                },
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Filled.ArrowDropDown,
                        contentDescription = "भाषा चुनें"
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("settings_language_selector"),
                shape = RoundedCornerShape(12.dp)
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { showDialog = true }
            )
        }
        Text(
            text = "निर्देश व अर्थ के लिए 22 अनुसूचित भाषाएँ (+ English, भोजपुरी, राजस्थानी/मारवाड़ी, छत्तीसगढ़ी) उपलब्ध हैं। संस्कृत श्लोक शुद्ध देवनागरी में तथा उच्चारण स्पष्ट hi-IN स्वर में सुरक्षित रहेंगे।",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun LanguagePickerDialog(
    selectedLanguage: AppLanguage,
    onDismiss: () -> Unit,
    onSelect: (AppLanguage) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filteredScheduled = remember(query) {
        val q = query.trim().lowercase()
        AppLanguage.scheduledLanguages.filter {
            q.isEmpty() || it.nativeLabel.lowercase().contains(q) || it.code.lowercase().contains(q) || it.name.lowercase().contains(q)
        }
    }
    val filteredRegional = remember(query) {
        val q = query.trim().lowercase()
        AppLanguage.entries.filter { !it.isScheduledLanguage }.filter {
            q.isEmpty() || it.nativeLabel.lowercase().contains(q) || it.code.lowercase().contains(q) || it.name.lowercase().contains(q)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "भाषा चुनें (Language)",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "आठवीं अनुसूची की सभी 22 भाषाएँ एवं क्षेत्रीय/संपर्क भाषाएँ",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("भाषा खोजें (उदा. असमिया, Odia, தமிழ்)...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Filled.Close, contentDescription = "साफ़ करें")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("language_search_input")
                )

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (filteredScheduled.isNotEmpty()) {
                        item(key = "lang_header_scheduled") {
                            Text(
                                text = "संविधान की 8वीं अनुसूची (${filteredScheduled.size} / 22)",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                            )
                        }
                        items(filteredScheduled, key = { it.name }) { lang ->
                            LanguageRow(
                                lang = lang,
                                isSelected = lang == selectedLanguage,
                                onClick = { onSelect(lang) }
                            )
                        }
                    }
                    if (filteredRegional.isNotEmpty()) {
                        item(key = "lang_divider") {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                            Text(
                                text = "क्षेत्रीय लोक भाषाएँ (${filteredRegional.size})",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 2.dp)
                            )
                        }
                        items(filteredRegional, key = { it.name }) { lang ->
                            LanguageRow(
                                lang = lang,
                                isSelected = lang == selectedLanguage,
                                onClick = { onSelect(lang) }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text("बंद करें")
            }
        }
    )
}

@Composable
private fun LanguageRow(
    lang: AppLanguage,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(onClick = onClick)
            .testTag("language_option_${lang.code}"),
        shape = RoundedCornerShape(10.dp),
        color = if (isSelected) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        },
        border = if (isSelected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = lang.nativeLabel,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier.weight(1f)
            )
            if (isSelected) {
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "चयनित",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
