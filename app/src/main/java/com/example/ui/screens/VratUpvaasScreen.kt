package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.FastingType
import com.example.data.VratCategory
import com.example.data.VratUpvaasDatabase
import com.example.model.UserProfile
import com.example.ui.components.VratParanaTab
import com.example.ui.components.VratRulesAndDietTab
import com.example.ui.components.VratSankalpaAndVidhiTab
import com.example.util.PanchangCalculator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VratUpvaasScreen(
    profile: UserProfile,
    panchangOverrides: Map<String, String>,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (String, String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit,
    onOpenMandatorySamapan: () -> Unit,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val todayPanchang = remember(profile.state, profile.city, panchangOverrides) {
        PanchangCalculator.getTodayPanchang(overrides = panchangOverrides, profile = profile)
    }

    var selectedCategory by remember { mutableStateOf(VratCategory.SAPTAHIK) }
    val vratsInCategory = remember(selectedCategory) {
        VratUpvaasDatabase.vratsForCategory(selectedCategory)
    }
    var selectedVratId by remember(selectedCategory) {
        mutableStateOf(vratsInCategory.first().id)
    }
    val selectedVrat = remember(selectedCategory, selectedVratId) {
        vratsInCategory.firstOrNull { it.id == selectedVratId } ?: vratsInCategory.first()
    }

    var selectedEkadashiId by remember { mutableStateOf(VratUpvaasDatabase.all24Ekadashis.first().id) }
    var ekadashiMenuExpanded by remember { mutableStateOf(false) }
    val selectedEkadashi = remember(selectedEkadashiId) {
        VratUpvaasDatabase.all24Ekadashis.firstOrNull { it.id == selectedEkadashiId }
            ?: VratUpvaasDatabase.all24Ekadashis.first()
    }

    var selectedFastingType by remember(selectedVrat.id) {
        mutableStateOf(selectedVrat.recommendedFastingTypes.firstOrNull() ?: FastingType.PHALAHAR)
    }

    var activeTabIndex by remember { mutableIntStateOf(0) }
    var showCopiedBanner by remember { mutableStateOf(false) }

    val generatedSankalpa = remember(profile, todayPanchang, selectedVrat, selectedFastingType, selectedEkadashi) {
        VratUpvaasDatabase.generateVratSankalpa(
            profile = profile,
            panchang = todayPanchang,
            vrat = selectedVrat,
            fastingType = selectedFastingType,
            selectedEkadashi = if (selectedVrat.category == VratCategory.EKADASHI) selectedEkadashi else null
        )
    }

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Card
            item(key = "vrat_header") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("vrat_header_card"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primary
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.EventAvailable,
                                    contentDescription = "व्रत एवं उपवास विधान",
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(24.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "व्रत, उपवास एवं पारण विधान",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${todayPanchang.lunarMonth} · ${todayPanchang.paksha} · ${todayPanchang.tithi} · ${todayPanchang.vara}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                            IconButton(
                                onClick = onBlowShankh,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("vrat_blow_shankh")
                            ) {
                                Icon(imageVector = Icons.Filled.Air, contentDescription = "शंख बजाएं", tint = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(
                                onClick = onRingBell,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("vrat_ring_bell")
                            ) {
                                Icon(imageVector = Icons.Filled.NotificationsActive, contentDescription = "घंटी बजाएं", tint = MaterialTheme.colorScheme.primary)
                            }
                        }

                        Text(
                            text = "परंपरा: ${profile.sampradaya.label} · भाषा: ${profile.appLanguage.nativeLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Vrat Category Chips
            item(key = "vrat_category_chips") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    VratCategory.entries.forEach { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            label = { Text(category.shortLabel, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("vrat_cat_${category.id}")
                        )
                    }
                }
            }

            // Vrat Picker Chips (within category) or 24 Ekadashi Dropdown
            if (selectedCategory == VratCategory.EKADASHI) {
                item(key = "ekadashi_24_picker") {
                    ExposedDropdownMenuBox(
                        expanded = ekadashiMenuExpanded,
                        onExpandedChange = { ekadashiMenuExpanded = !ekadashiMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = "${selectedEkadashi.number}. ${selectedEkadashi.nameHindi} (${selectedEkadashi.monthAndPaksha})",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("२४ एकादशियों में से चुनें") },
                            supportingText = { Text(selectedEkadashi.specialtyHindi) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = ekadashiMenuExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                                .testTag("vrat_ekadashi_dropdown"),
                            shape = RoundedCornerShape(14.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = ekadashiMenuExpanded,
                            onDismissRequest = { ekadashiMenuExpanded = false }
                        ) {
                            VratUpvaasDatabase.all24Ekadashis.forEach { eka ->
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text("${eka.number}. ${eka.nameHindi}", fontWeight = FontWeight.SemiBold)
                                            Text("${eka.monthAndPaksha} · ${eka.specialtyHindi}", style = MaterialTheme.typography.bodySmall)
                                        }
                                    },
                                    onClick = {
                                        selectedEkadashiId = eka.id
                                        ekadashiMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            } else {
                item(key = "vrat_item_chips") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        vratsInCategory.forEach { vrat ->
                            FilterChip(
                                selected = selectedVrat.id == vrat.id,
                                onClick = { selectedVratId = vrat.id },
                                label = {
                                    Text(
                                        text = vrat.nameHindi,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("vrat_pick_${vrat.id}")
                            )
                        }
                    }
                }
            }

            // Dynamic Fasting Type Selector
            item(key = "fasting_type_selector") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "उपवास का प्रकार चुनें (संकल्प व आहार स्वतः बदलेगा)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FastingType.entries.forEach { type ->
                                FilterChip(
                                    selected = selectedFastingType == type,
                                    onClick = { selectedFastingType = type },
                                    label = { Text(type.shortLabel, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.tertiary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onTertiary
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("fasting_type_${type.id}")
                                )
                            }
                        }
                        Text(
                            text = selectedFastingType.summaryHindi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Selected Vrat Summary Header + 3 Tabs
            item(key = "vrat_3_tabs") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (selectedVrat.category == VratCategory.EKADASHI) {
                            "${selectedEkadashi.nameHindi} (${selectedEkadashi.monthAndPaksha})"
                        } else {
                            "${selectedVrat.nameHindi} · ${selectedVrat.tithiOrDay}"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    TabRow(
                        selectedTabIndex = activeTabIndex,
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    ) {
                        Tab(
                            selected = activeTabIndex == 0,
                            onClick = { activeTabIndex = 0 },
                            text = { Text("संकल्प व विधि", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.testTag("vrat_tab_sankalpa")
                        )
                        Tab(
                            selected = activeTabIndex == 1,
                            onClick = { activeTabIndex = 1 },
                            text = { Text("नियम व आहार", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.testTag("vrat_tab_rules")
                        )
                        Tab(
                            selected = activeTabIndex == 2,
                            onClick = { activeTabIndex = 2 },
                            text = { Text("पारण विधि", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.testTag("vrat_tab_parana")
                        )
                    }
                }
            }

            // Copied Confirmation
            item(key = "copied_feedback") {
                AnimatedVisibility(visible = showCopiedBanner, enter = fadeIn(), exit = fadeOut()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("मंत्र क्लिपबोर्ड पर कॉपी हो गया।", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            // Active Tab Content
            item(key = "vrat_tab_content_$activeTabIndex") {
                when (activeTabIndex) {
                    0 -> VratSankalpaAndVidhiTab(
                        vrat = selectedVrat,
                        fastingType = selectedFastingType,
                        sankalpa = generatedSankalpa,
                        fontScale = fontScale,
                        isSpeakingKey = activeSpeechKey,
                        isSpeaking = isSpeaking,
                        onCopy = { text ->
                            clipboardManager.setText(AnnotatedString(text))
                            showCopiedBanner = true
                        },
                        onToggleSpeak = onToggleSpeak
                    )
                    1 -> VratRulesAndDietTab(
                        vrat = selectedVrat,
                        fastingType = selectedFastingType
                    )
                    else -> VratParanaTab(
                        vrat = selectedVrat,
                        selectedEkadashi = if (selectedVrat.category == VratCategory.EKADASHI) selectedEkadashi else null,
                        targetScript = profile.appLanguage.transliterationScript,
                        fontScale = fontScale,
                        isSpeakingKey = activeSpeechKey,
                        isSpeaking = isSpeaking,
                        onCopy = { text ->
                            clipboardManager.setText(AnnotatedString(text))
                            showCopiedBanner = true
                        },
                        onToggleSpeak = onToggleSpeak,
                        onOpenMandatorySamapan = onOpenMandatorySamapan
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
