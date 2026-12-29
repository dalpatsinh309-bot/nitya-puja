package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import com.example.model.FamilyRelationshipMode
import com.example.model.IndianRegions
import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.UserProfile
import com.example.ui.components.MangalacharanBanner
import com.example.ui.components.OneColumnDeitiesSection
import com.example.ui.components.ScheduledLanguagePickerField
import com.example.ui.components.SearchableGotraSelectorSection
import com.example.ui.theme.culturalPaletteFamily

/**
 * Clean, neutral, privacy-first first-launch setup screen.
 * Never pre-fills creator personal names, residence, or family lineage.
 * Everything entered here stays strictly local on the user's device.
 */
@Composable
fun OnboardingScreen(
    initialProfile: UserProfile,
    onPreviewSampradaya: (Sampradaya) -> Unit = {},
    onComplete: (UserProfile) -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    var fullName by remember { mutableStateOf(initialProfile.fullName) }
    var relationshipMode by remember { mutableStateOf(initialProfile.effectiveRelationshipMode) }
    var spouseName by remember { mutableStateOf(initialProfile.spouseName) }
    var stateName by remember { mutableStateOf(initialProfile.state) }
    var cityName by remember { mutableStateOf(initialProfile.city) }
    var appLanguage by remember { mutableStateOf(initialProfile.appLanguage) }
    var sampradaya by remember { mutableStateOf(initialProfile.sampradaya) }
    var hasYajnopavita by remember { mutableStateOf(initialProfile.hasYajnopavita) }
    var gotraOption by remember { mutableStateOf(initialProfile.gotraOption) }
    var customGotra by remember {
        mutableStateOf(
            if (initialProfile.gotraOption == RishiGotra.CUSTOM) initialProfile.gotra else ""
        )
    }
    var khapBranch by remember { mutableStateOf(initialProfile.khapBranch) }
    var ishtaDev by remember { mutableStateOf(if (initialProfile.ishtaDev == "इष्टदेवता") "" else initialProfile.ishtaDev) }
    var kuladevata by remember { mutableStateOf(if (initialProfile.kuladevata == "कुलदेवता") "" else initialProfile.kuladevata) }
    var kuladevi by remember { mutableStateOf(if (initialProfile.kuladevi == "कुलदेवी") "" else initialProfile.kuladevi) }
    var guruName by remember { mutableStateOf(initialProfile.guruName) }

    val quickSampradayas = remember {
        listOf(
            Sampradaya.SMARTA_SHANKAR,
            Sampradaya.SHAIVA,
            Sampradaya.VAISHNAVA,
            Sampradaya.SHAKTA,
            Sampradaya.GANAPATYA,
            Sampradaya.VALMIKI_PARAMPARA,
            Sampradaya.RAVIDAS_PARAMPARA,
            Sampradaya.KABIR_PANTH,
            Sampradaya.SATNAMI,
            Sampradaya.VISHWAKARMA_PARAMPARA,
            Sampradaya.JAIN_SAMAJ,
            Sampradaya.SIKH_NANAKPANTHI
        )
    }

    val popularStates = remember { IndianRegions.allRegions.map { it.hindiName }.take(12) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize(),
            userScrollEnabled = true,
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "onboard_mangalacharan") {
                MangalacharanBanner()
            }

            item(key = "onboard_header") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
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
                                    imageVector = Icons.Filled.SelfImprovement,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier
                                        .padding(10.dp)
                                        .size(28.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "नित्य पूजा एवं वाहन रक्षा",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "आपका निजी, 100% ऑफ़लाइन व सुरक्षित पूजा मंच",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "आपकी सभी जानकारी केवल आपके फ़ोन में ही सुरक्षित रहती है। कोई भी डेटा किसी सर्वर पर नहीं भेजा जाता।",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // Personal Basics
            item(key = "onboard_identity") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "१. सामान्य परिचय (वैकल्पिक)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedTextField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            label = { Text("आपका शुभ नाम (संकल्प हेतु)") },
                            placeholder = { Text("जैसे: श्री राजेश शर्मा / श्रीमती मीरा देवी") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("onboard_name_input")
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FamilyRelationshipMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = relationshipMode == mode,
                                    onClick = { relationshipMode = mode },
                                    label = { Text(mode.shortChipLabel, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("onboard_relationship_${mode.name}")
                                )
                            }
                        }
                        if (relationshipMode == FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI) {
                            OutlinedTextField(
                                value = spouseName,
                                onValueChange = { spouseName = it },
                                label = { Text("पति का शुभ नाम (सौभाग्य संकल्प हेतु)") },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("onboard_spouse_input")
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = cityName,
                                onValueChange = { cityName = it },
                                label = { Text("शहर / गाँव") },
                                singleLine = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("onboard_city_input")
                            )
                            OutlinedTextField(
                                value = stateName,
                                onValueChange = { stateName = it },
                                label = { Text("राज्य") },
                                singleLine = true,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("onboard_state_input")
                            )
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            popularStates.forEach { st ->
                                FilterChip(
                                    selected = stateName == st,
                                    onClick = { stateName = st },
                                    label = { Text(st, maxLines = 1) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        ScheduledLanguagePickerField(
                            selectedLanguage = appLanguage,
                            onSelectLanguage = { appLanguage = it }
                        )
                    }
                }
            }

            // Sampradaya & Live Cultural Color Palette
            item(key = "onboard_sampradaya") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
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
                                imageVector = Icons.Filled.Palette,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "२. संप्रदाय एवं परंपरा (रंग थीम स्वतः बदलेगी)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = sampradaya.culturalPaletteFamily().labelHindi,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            quickSampradayas.forEach { samp ->
                                FilterChip(
                                    selected = sampradaya == samp,
                                    onClick = {
                                        sampradaya = samp
                                        onPreviewSampradaya(samp)
                                    },
                                    label = { Text(samp.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("onboard_samp_${samp.name}")
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "यज्ञोपवीत (जनेऊ) परंपरा",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = if (hasYajnopavita) {
                                        "वैदिक व पारंपरिक जनेऊ मंत्र"
                                    } else {
                                        "उत्तरीय वस्त्र / गमछा, मौली व पौराणिक मंत्र"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = hasYajnopavita,
                                onCheckedChange = { hasYajnopavita = it },
                                modifier = Modifier.testTag("onboard_janeu_switch")
                            )
                        }
                    }
                }
            }

            // Gotra & Deities
            item(key = "onboard_gotra_deities") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "३. गोत्र एवं आराध्य देव (वैकल्पिक)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        SearchableGotraSelectorSection(
                            gotraOption = gotraOption,
                            customGotraText = customGotra,
                            khapBranch = khapBranch,
                            sampradaya = sampradaya,
                            onSelectGotraOption = { selected ->
                                gotraOption = selected
                                if (selected == RishiGotra.UNKNOWN) {
                                    customGotra = ""
                                }
                            },
                            onCustomGotraTextChange = { customGotra = it },
                            onKhapBranchChange = { khapBranch = it },
                            tagPrefix = "onboard"
                        )
                        OneColumnDeitiesSection(
                            ishtaDev = ishtaDev,
                            onIshtaDevChange = { ishtaDev = it },
                            kuladevata = kuladevata,
                            onKuladevataChange = { kuladevata = it },
                            kuladevi = kuladevi,
                            onKuladeviChange = { kuladevi = it },
                            guruName = guruName,
                            onGuruNameChange = { guruName = it },
                            stateName = stateName,
                            tagPrefix = "onboard"
                        )
                    }
                }
            }

            // Action Buttons
            item(key = "onboard_actions") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            val resolvedGotra = when {
                                gotraOption == RishiGotra.UNKNOWN -> RishiGotra.KASHYAPA.label
                                gotraOption == RishiGotra.CUSTOM && customGotra.isNotBlank() -> customGotra.trim()
                                else -> gotraOption.label
                            }
                            onComplete(
                                initialProfile.copy(
                                    fullName = fullName.trim(),
                                    genderMode = relationshipMode.mappedGenderMode,
                                    relationshipMode = relationshipMode,
                                    spouseName = spouseName.trim(),
                                    state = stateName.trim(),
                                    city = cityName.trim(),
                                    appLanguage = appLanguage,
                                    sampradaya = sampradaya,
                                    hasYajnopavita = hasYajnopavita,
                                    gotraOption = gotraOption,
                                    gotra = resolvedGotra,
                                    khapBranch = khapBranch.trim(),
                                    ishtaDev = ishtaDev.trim().ifBlank { "इष्टदेवता" },
                                    kuladevata = kuladevata.trim().ifBlank { "कुलदेवता" },
                                    kuladevi = kuladevi.trim().ifBlank { "कुलदेवी" },
                                    guruName = guruName.trim()
                                )
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("onboard_save_start_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "सहेजें व पूजा आरंभ करें",
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                    }

                    TextButton(
                        onClick = onSkip,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("onboard_skip_button")
                    ) {
                        Text("अभी छोड़ें (बाद में प्रोफ़ाइल से भर सकते हैं)")
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
