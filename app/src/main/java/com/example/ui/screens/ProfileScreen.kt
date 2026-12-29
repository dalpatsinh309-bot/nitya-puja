package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TempleHindu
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
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import android.content.Intent
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AncestorProfile
import com.example.model.BusinessCategory
import com.example.model.FamilyRelationshipMode
import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.SmartaPeetha
import com.example.model.Upaveda
import com.example.model.UserProfile
import com.example.model.VarnaCategory
import com.example.model.Veda
import com.example.ui.components.MasterVanshaDatabaseCard
import com.example.model.AppLanguage
import com.example.model.IndianRegions
import com.example.ui.components.IndianRegionSelectorSection
import com.example.ui.components.OneColumnDeitiesSection
import com.example.ui.components.RegionalDeityPickerCard
import com.example.ui.components.SamajSurnameSmartCard
import com.example.ui.components.ScheduledLanguagePickerField
import com.example.ui.components.SearchableGotraSelectorSection
import com.example.ui.components.TilakPreviewStrip
import com.example.ui.components.UnifiedOrderedLineageCard
import com.example.ui.components.VanshavaliShareCard
import com.example.data.AuthenticShastraDatabase
import com.example.util.PanchangCalculator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    profile: UserProfile,
    onSaveProfile: (UserProfile) -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit = {},
    isSpeaking: Boolean = false,
    activeSpeechKey: String? = null,
    onToggleSpeak: (String, String) -> Unit = { _, _ -> },
    onOpenPrivacyPolicy: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var fullName by remember(profile.fullName) { mutableStateOf(profile.fullName) }
    var relationshipMode by remember(profile.relationshipMode, profile.genderMode) { mutableStateOf(profile.effectiveRelationshipMode) }
    var spouseName by remember(profile.spouseName) { mutableStateOf(profile.spouseName) }
    var parentsNames by remember(profile.parentsNames) { mutableStateOf(profile.parentsNames) }
    var gotraOption by remember(profile.gotraOption) { mutableStateOf(profile.gotraOption) }
    var gotra by remember(profile.gotra) { mutableStateOf(profile.gotra) }
    var state by remember(profile.state) { mutableStateOf(profile.state) }
    var city by remember(profile.city) { mutableStateOf(profile.city) }
    var selectedPeetha by remember(profile.smartaPeetha) { mutableStateOf(profile.smartaPeetha) }
    var guruName by remember(profile.guruName) { mutableStateOf(profile.guruName) }
    var ishtaDev by remember(profile.ishtaDev) { mutableStateOf(profile.ishtaDev) }
    var kuladevata by remember(profile.kuladevata) { mutableStateOf(profile.kuladevata) }
    var kuladevi by remember(profile.kuladevi) { mutableStateOf(profile.kuladevi) }
    var varnaCategory by remember(profile.varnaCategory) { mutableStateOf(profile.varnaCategory) }
    var varnaVamsa by remember(profile.varnaVamsa) { mutableStateOf(profile.varnaVamsa) }
    var vanshaType by remember(profile.vanshaType) { mutableStateOf(profile.vanshaType) }
    var khapBranch by remember(profile.khapBranch) { mutableStateOf(profile.khapBranch) }
    var vedaShakha by remember(profile.vedaShakha) { mutableStateOf(profile.vedaShakha) }
    var moolAdiPurush by remember(profile.moolAdiPurush) { mutableStateOf(profile.moolAdiPurush) }
    var pratapiVanshaj by remember(profile.pratapiVanshaj) { mutableStateOf(profile.pratapiVanshaj) }
    var vanshaHistoryNote by remember(profile.vanshaHistoryNote) { mutableStateOf(profile.vanshaHistoryNote) }
    var samajName by remember(profile.samajName) { mutableStateOf(profile.samajName) }
    var surname by remember(profile.surname) { mutableStateOf(profile.surname) }
    var sthanaDevata by remember(profile.sthanaDevata) { mutableStateOf(profile.sthanaDevata) }
    var gramDevata by remember(profile.gramDevata) { mutableStateOf(profile.gramDevata) }
    var customPravara by remember(profile.customPravara) { mutableStateOf(profile.customPravara) }
    var hasYajnopavita by remember(profile.hasYajnopavita) { mutableStateOf(profile.hasYajnopavita) }

    var selectedSampradaya by remember(profile.sampradaya) { mutableStateOf(profile.sampradaya) }
    var selectedVeda by remember(profile.veda) { mutableStateOf(profile.veda) }
    var selectedUpaveda by remember(profile.upaveda) { mutableStateOf(profile.upaveda) }
    var selectedBusiness by remember(profile.businessCategory) { mutableStateOf(profile.businessCategory) }

    val editableAncestors = remember(profile.ancestors) {
        mutableStateListOf<AncestorProfile>().apply { addAll(profile.ancestors) }
    }
    var newAncestorRelation by remember { mutableStateOf("") }
    var newAncestorName by remember { mutableStateOf("") }

    var sampradayaExpanded by remember { mutableStateOf(false) }
    var peethaExpanded by remember { mutableStateOf(false) }
    var varnaExpanded by remember { mutableStateOf(false) }
    var vedaExpanded by remember { mutableStateOf(false) }
    var upavedaExpanded by remember { mutableStateOf(false) }
    var businessExpanded by remember { mutableStateOf(false) }
    var showSavedConfirmation by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val draftProfile = remember(
        fullName, relationshipMode, spouseName, parentsNames, gotraOption, gotra, state, city, selectedPeetha, guruName,
        ishtaDev, kuladevata, kuladevi, varnaCategory, varnaVamsa, vanshaType, khapBranch,
        vedaShakha, moolAdiPurush, pratapiVanshaj, vanshaHistoryNote,
        samajName, surname, sthanaDevata, gramDevata, customPravara,
        hasYajnopavita, selectedSampradaya, selectedVeda, selectedUpaveda, selectedBusiness,
        editableAncestors.toList()
    ) {
        profile.copy(
            fullName = fullName,
            genderMode = relationshipMode.mappedGenderMode,
            relationshipMode = relationshipMode,
            spouseName = spouseName,
            parentsNames = parentsNames,
            gotraOption = gotraOption,
            gotra = gotra,
            state = state,
            city = city,
            smartaPeetha = selectedPeetha,
            guruName = guruName,
            ishtaDev = ishtaDev,
            kuladevata = kuladevata,
            kuladevi = kuladevi,
            varnaCategory = varnaCategory,
            varnaVamsa = varnaVamsa,
            vanshaType = vanshaType,
            khapBranch = khapBranch,
            vedaShakha = vedaShakha,
            moolAdiPurush = moolAdiPurush,
            pratapiVanshaj = pratapiVanshaj,
            vanshaHistoryNote = vanshaHistoryNote,
            samajName = samajName,
            surname = surname,
            sthanaDevata = sthanaDevata,
            gramDevata = gramDevata,
            customPravara = customPravara,
            hasYajnopavita = hasYajnopavita,
            sampradaya = selectedSampradaya,
            veda = selectedVeda,
            upaveda = selectedUpaveda,
            businessCategory = selectedBusiness,
            ancestors = editableAncestors.toList()
        )
    }
    val mantraPreview = remember(selectedSampradaya, hasYajnopavita, selectedPeetha) {
        PanchangCalculator.getTraditionalSandhyaMantra(draftProfile)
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
            contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "व्यक्तिगत धार्मिक प्रोफ़ाइल और परंपरा चयन",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "आपके संप्रदाय, पीठ, वर्ण, यज्ञोपवीत और गोत्र के अनुसार पूजा विधि, तिलक व मंत्र स्वतः बदल जाते हैं।",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Live Tilak & Tradition Preview
            item(key = "live_tilak_preview") {
                TilakPreviewStrip(
                    tilakStyle = selectedSampradaya.tilakStyle,
                    sampradayaLabel = selectedSampradaya.label
                )
            }

            // Prominent Mother-Tongue Language Selector
            item(key = "profile_language_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "मातृभाषा व लिपि चयन (Language)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        ScheduledLanguagePickerField(
                            selectedLanguage = profile.appLanguage,
                            onSelectLanguage = onSelectLanguage
                        )
                    }
                }
            }

            // 0. Smart Varna, Samaj, Surname & Sant Parampara Database
            item(key = "samaj_smart_card") {
                SamajSurnameSmartCard(
                    samajName = samajName,
                    surname = surname,
                    sampradaya = selectedSampradaya,
                    onSamajNameChange = { samajName = it },
                    onSurnameChange = { surname = it },
                    onApplySmartSamaj = { entry ->
                        samajName = if (entry.id == "samaj_custom") "" else entry.samajName
                        surname = entry.surnames.firstOrNull()?.takeIf { it != "अन्य" } ?: surname
                        varnaCategory = entry.varnaCategory
                        varnaVamsa = entry.defaultVamsa
                        vanshaType = entry.defaultVamsa
                        khapBranch = entry.samajName
                        moolAdiPurush = entry.originalFounder
                        pratapiVanshaj = entry.notableDescendants
                        vanshaHistoryNote = entry.historyClarityNote
                        selectedSampradaya = entry.recommendedSampradaya
                        entry.recommendedPeetha?.let { selectedPeetha = it }
                        selectedVeda = entry.recommendedVeda
                        selectedUpaveda = entry.recommendedUpaveda
                        vedaShakha = "${entry.recommendedVeda.label} · ${entry.recommendedUpaveda.label}"
                        guruName = entry.recommendedGuru
                        ishtaDev = entry.recommendedIshta
                        kuladevata = entry.recommendedKuladevata
                        kuladevi = entry.recommendedKuladevi
                        gramDevata = entry.recommendedGramDevata
                        val primaryGotra = entry.suggestedGotras.firstOrNull() ?: RishiGotra.UNKNOWN
                        gotraOption = primaryGotra
                        customPravara = ""
                        gotra = when (primaryGotra) {
                            RishiGotra.UNKNOWN -> UserProfile(
                                sampradaya = entry.recommendedSampradaya,
                                gotraOption = RishiGotra.UNKNOWN
                            ).effectiveGotra
                            RishiGotra.CUSTOM -> ""
                            else -> primaryGotra.label
                        }
                    },
                    onPickSuggestedGotra = { suggested ->
                        gotraOption = suggested
                        customPravara = ""
                        gotra = when (suggested) {
                            RishiGotra.UNKNOWN -> UserProfile(
                                sampradaya = selectedSampradaya,
                                gotraOption = RishiGotra.UNKNOWN
                            ).effectiveGotra
                            RishiGotra.CUSTOM -> ""
                            else -> suggested.label
                        }
                    }
                )
            }

            // 0.5 Master 4-Vansha (Surya, Chandra, Agni, Rishi) Scriptural Database
            item(key = "master_vansha_card") {
                MasterVanshaDatabaseCard(
                    currentVanshaType = vanshaType,
                    currentKhapBranch = khapBranch,
                    onApplyLineage = { lineage, chosenKhap ->
                        vanshaType = lineage.vansha.title
                        val khapText = if (!chosenKhap.isNullOrBlank()) {
                            "${lineage.kulName} — $chosenKhap"
                        } else {
                            "${lineage.kulName} (${lineage.khapBranches.joinToString(", ")})"
                        }
                        khapBranch = khapText
                        varnaCategory = VarnaCategory.KSHATRIYA
                        varnaVamsa = "${lineage.vansha.shortTitle.substringAfter(". ")} · ${lineage.kulName}"
                        samajName = "${lineage.vansha.shortTitle.substringAfter(". ")} — ${lineage.kulName}"
                        surname = chosenKhap ?: lineage.kulName
                        gotraOption = lineage.primaryGotra
                        gotra = lineage.gotraSummary
                        customPravara = lineage.pravaraSummary
                        selectedVeda = lineage.veda
                        selectedUpaveda = lineage.upaveda
                        vedaShakha = lineage.vedaShakhaDetail
                        selectedSampradaya = lineage.recommendedSampradaya
                        selectedPeetha = lineage.recommendedPeetha
                        guruName = lineage.recommendedGuru
                        ishtaDev = lineage.ishtaDev
                        kuladevata = lineage.kuladevata
                        kuladevi = lineage.kuladevi
                        sthanaDevata = lineage.sthanaDevata
                        gramDevata = lineage.gramDevata
                        moolAdiPurush = lineage.originalFounder
                        pratapiVanshaj = lineage.notableDescendants
                        vanshaHistoryNote = lineage.historyClarityNote
                    }
                )
            }

            // 1. Sampradaya & 4 Peetha Selector Card
            item(key = "tradition_selector_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.TempleHindu, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "१. मुख्य संप्रदाय एवं परंपरा चयन",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "॥ महान सनातन संत एवं ऋषि परंपरा ॥\nभारत के प्रत्येक समाज, पूज्य ऋषि एवं संत परंपरा को समान सम्मान और सादर स्थान प्राप्त है।",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                fontWeight = FontWeight.Medium
                            )
                        }

                        // Quick selector strip for Great Sanatan Saint & Rishi Traditions
                        val greatSaintTraditions = remember {
                            Sampradaya.entries.filter { it.isGreatSaintTradition }
                        }
                        Text(
                            text = "पूज्य ऋषि एवं संत परंपरा (शीघ्र चयन):",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            greatSaintTraditions.forEach { saintTrad ->
                                val isSelected = selectedSampradaya == saintTrad
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        selectedSampradaya = saintTrad
                                        if (saintTrad.recommendedGuru.isNotBlank()) {
                                            guruName = saintTrad.recommendedGuru
                                        }
                                    },
                                    label = { Text(saintTrad.label, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("saint_chip_${saintTrad.name}")
                                )
                            }
                        }

                        ExposedDropdownMenuBox(
                            expanded = sampradayaExpanded,
                            onExpandedChange = { sampradayaExpanded = !sampradayaExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedSampradaya.label,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("संप्रदाय / परंपरा चुनें") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sampradayaExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                                    .testTag("dropdown_sampradaya"),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = sampradayaExpanded,
                                onDismissRequest = { sampradayaExpanded = false }
                            ) {
                                Sampradaya.entries.forEach { samp ->
                                    DropdownMenuItem(
                                        text = {
                                            Column {
                                                Text(samp.label, fontWeight = FontWeight.SemiBold)
                                                Text(
                                                    text = if (samp.isGreatSaintTradition) {
                                                        "महान सनातन संत एवं ऋषि परंपरा · ${samp.focusDeityLabel}"
                                                    } else {
                                                        samp.focusDeityLabel
                                                    },
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                if (samp.majorFestival.isNotBlank()) {
                                                    Text(
                                                        text = "पर्व: ${samp.majorFestival}",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                            }
                                        },
                                        onClick = {
                                            selectedSampradaya = samp
                                            if (samp == Sampradaya.SMARTA_SHANKAR) {
                                                guruName = selectedPeetha.shankaracharyaName
                                            } else if (samp.recommendedGuru.isNotBlank()) {
                                                guruName = samp.recommendedGuru
                                            }
                                            sampradayaExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // 4 Peethas Selector when Smarta Shankaracharya is active
                        AnimatedVisibility(
                            visible = selectedSampradaya == Sampradaya.SMARTA_SHANKAR,
                            enter = fadeIn() + expandVertically(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            ExposedDropdownMenuBox(
                                expanded = peethaExpanded,
                                onExpandedChange = { peethaExpanded = !peethaExpanded }
                            ) {
                                OutlinedTextField(
                                    value = selectedPeetha.peethaName,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text("शंकराचार्य पीठ चुनें (४ प्रमुख मठ)") },
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = peethaExpanded) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .menuAnchor()
                                        .testTag("dropdown_smarta_peetha"),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                ExposedDropdownMenu(
                                    expanded = peethaExpanded,
                                    onDismissRequest = { peethaExpanded = false }
                                ) {
                                    SmartaPeetha.entries.forEach { peetha ->
                                        DropdownMenuItem(
                                            text = {
                                                Column {
                                                    Text(peetha.peethaName, fontWeight = FontWeight.SemiBold)
                                                    Text(peetha.shankaracharyaName, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                }
                                            },
                                            onClick = {
                                                selectedPeetha = peetha
                                                guruName = peetha.shankaracharyaName
                                                selectedVeda = peetha.traditionalVeda
                                                peethaExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "सम्मानित श्रेणी: ${selectedSampradaya.honorCategory}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "प्रमुख आराध्य: ${selectedSampradaya.focusDeityLabel}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "मूल मंत्र / वंदना: ${selectedSampradaya.primaryMantra}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (selectedSampradaya.majorFestival.isNotBlank()) {
                                    Text(
                                        text = "प्रमुख पर्व / जयंती: ${selectedSampradaya.majorFestival}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                if (selectedSampradaya.isGreatSaintTradition) {
                                    val authentic = AuthenticShastraDatabase.primaryShlokaForTradition(selectedSampradaya)
                                    Text(
                                        text = "मूल संदर्भित श्लोक (${authentic.scripturalReference}):\n${authentic.fullSanskrit}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        // Strict Shastric Purity & Authentic Referenced Verses Card
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("profile_shastric_purity_card"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.38f)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "📖 शास्त्रीय शुद्धता प्रमाण — मूल संदर्भित श्लोक",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = AuthenticShastraDatabase.STRICT_SHASTRIC_PURITY_POLICY,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                AuthenticShastraDatabase.coreSaintAndRishiVerses.forEach { verse ->
                                    val speakingThis = isSpeaking && activeSpeechKey == verse.id
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = androidx.compose.foundation.BorderStroke(
                                            1.dp,
                                            MaterialTheme.colorScheme.outlineVariant
                                        ),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = verse.titleHindi,
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                            Text(
                                                text = verse.fullSanskrit,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Text(
                                                text = "संदर्भ: ${verse.scripturalReference}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.secondary,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = "अर्थ: ${verse.simpleMeaningHindi}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                            OutlinedButton(
                                                onClick = { onToggleSpeak(verse.id, verse.speechText) },
                                                shape = RoundedCornerShape(10.dp),
                                                modifier = Modifier
                                                    .heightIn(min = 48.dp)
                                                    .testTag("tts_${verse.id}")
                                            ) {
                                                Icon(
                                                    imageVector = if (speakingThis) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                                    contentDescription = if (speakingThis) "रोकें" else "श्लोक सुनें",
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(6.dp))
                                                Text(if (speakingThis) "रोकें" else "श्लोक सुनें")
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = guruName,
                            onValueChange = { guruName = it },
                            label = { Text("अपने कुल-गुरु या पूज्य संत का नाम स्वयं लिखें") },
                            supportingText = {
                                Text("चुने या लिखे गए गुरु / ऋषि / संत का नाम दैनिक संस्कृत संकल्प मंत्र में पूरे सम्मान के साथ स्वतः जुड़ जाता है।")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("profile_custom_guru_input"),
                            shape = RoundedCornerShape(12.dp)
                        )

                        // Veda Dropdown
                        ExposedDropdownMenuBox(
                            expanded = vedaExpanded,
                            onExpandedChange = { vedaExpanded = !vedaExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedVeda.label,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("वेद (शाखा सहित)") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = vedaExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = vedaExpanded,
                                onDismissRequest = { vedaExpanded = false }
                            ) {
                                Veda.entries.forEach { veda ->
                                    DropdownMenuItem(
                                        text = { Text(veda.label) },
                                        onClick = {
                                            selectedVeda = veda
                                            vedaExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // Upaveda Dropdown
                        ExposedDropdownMenuBox(
                            expanded = upavedaExpanded,
                            onExpandedChange = { upavedaExpanded = !upavedaExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedUpaveda.label,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("उपवेद परंपरा") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = upavedaExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = upavedaExpanded,
                                onDismissRequest = { upavedaExpanded = false }
                            ) {
                                Upaveda.entries.forEach { upaveda ->
                                    DropdownMenuItem(
                                        text = { Text(upaveda.label) },
                                        onClick = {
                                            selectedUpaveda = upaveda
                                            upavedaExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OneColumnDeitiesSection(
                            ishtaDev = ishtaDev,
                            onIshtaDevChange = { ishtaDev = it },
                            kuladevata = kuladevata,
                            onKuladevataChange = { kuladevata = it },
                            kuladevi = kuladevi,
                            onKuladeviChange = { kuladevi = it },
                            guruName = guruName,
                            onGuruNameChange = { guruName = it },
                            stateName = state,
                            tagPrefix = "profile"
                        )
                    }
                }
            }

            // 2. Varna & Yajnopavita (Janeu) Logic Card
            item(key = "varna_yajnopavita_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "२. वर्ण, कुल एवं यज्ञोपवीत (जनेऊ) विधान",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        ExposedDropdownMenuBox(
                            expanded = varnaExpanded,
                            onExpandedChange = { varnaExpanded = !varnaExpanded }
                        ) {
                            OutlinedTextField(
                                value = varnaCategory.label,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("वर्ण / सनातनी पहचान") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = varnaExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor()
                                    .testTag("dropdown_varna"),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = varnaExpanded,
                                onDismissRequest = { varnaExpanded = false }
                            ) {
                                VarnaCategory.entries.forEach { cat ->
                                    DropdownMenuItem(
                                        text = { Text(cat.label) },
                                        onClick = {
                                            varnaCategory = cat
                                            varnaExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        OutlinedTextField(
                            value = varnaVamsa,
                            onValueChange = { varnaVamsa = it },
                            label = { Text("वंश / कुल विवरण (उदा. क्षत्रिय / सूर्यवंशी)") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        if (moolAdiPurush.isNotBlank() || pratapiVanshaj.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_varna_founder_summary")
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    if (moolAdiPurush.isNotBlank()) {
                                        Text(
                                            text = "मूल संस्थापक / आदि पुरुष: $moolAdiPurush",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    if (pratapiVanshaj.isNotBlank()) {
                                        Text(
                                            text = "प्रमुख प्रतापी सम्राट / वंशज: $pratapiVanshaj",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        Text(
                            text = "यज्ञोपवीत (जनेऊ) स्थिति:",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FilterChip(
                                selected = hasYajnopavita,
                                onClick = { hasYajnopavita = true },
                                label = { Text("हाँ (यज्ञोपवीत धारक)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("chip_yajnopavita_yes")
                            )
                            FilterChip(
                                selected = !hasYajnopavita,
                                onClick = { hasYajnopavita = false },
                                label = { Text("नहीं (पौराणिक व उपवस्त्र)") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("chip_yajnopavita_no")
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = mantraPreview.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = mantraPreview.guidanceNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = if (hasYajnopavita) {
                                        "चरण १०: वस्त्र, उपवस्त्र व यज्ञोपवीत मंत्र लागू रहेगा।"
                                    } else {
                                        "चरण १०: जनेऊ मंत्र के स्थान पर स्वतः 'उपवस्त्र / उत्तरीय वस्त्र / कलावा (मौली) एवं अक्षत' अर्पण होगा।"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }

            // 3. Gotra, Personal Details, Parents & Lineage Card
            item(key = "personal_gotra_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "३. गोत्र, प्रवर व व्यक्तिगत जानकारी",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        SearchableGotraSelectorSection(
                            gotraOption = gotraOption,
                            customGotraText = gotra,
                            khapBranch = khapBranch,
                            sampradaya = selectedSampradaya,
                            onSelectGotraOption = { option ->
                                gotraOption = option
                                gotra = when (option) {
                                    RishiGotra.UNKNOWN -> RishiGotra.KASHYAPA.label
                                    RishiGotra.CUSTOM -> if (gotra == RishiGotra.KASHYAPA.label) "" else gotra
                                    else -> option.label
                                }
                            },
                            onCustomGotraTextChange = { gotra = it },
                            onKhapBranchChange = { khapBranch = it },
                            tagPrefix = "profile"
                        )

                        OutlinedTextField(
                            value = fullName,
                            onValueChange = { fullName = it },
                            label = { Text("आपका पूरा नाम") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Text(
                            text = "परिवार रिश्ता चयन मोड (संकल्प एवं पितृ वंदना हेतु ५ विकल्प):",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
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
                                        .testTag("chip_relationship_${mode.name}")
                                )
                            }
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = relationshipMode.subtitleHindi,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                        AnimatedVisibility(
                            visible = relationshipMode == FamilyRelationshipMode.DHARMAPATNI_GRIHALAKSHMI,
                            enter = fadeIn() + expandVertically(),
                            exit = fadeOut() + shrinkVertically()
                        ) {
                            OutlinedTextField(
                                value = spouseName,
                                onValueChange = { spouseName = it },
                                label = { Text("पति का शुभ नाम (सौभाग्य संकल्प हेतु)") },
                                placeholder = { Text("संकल्प में दीर्घायुष्य व सौभाग्य कामना हेतु") },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("profile_spouse_name_input"),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        OutlinedTextField(
                            value = parentsNames,
                            onValueChange = { parentsNames = it },
                            label = { Text("माता-पिता का नाम (संकल्प व कुल-कथा हेतु)") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )

                        IndianRegionSelectorSection(
                            stateValue = state,
                            cityValue = city,
                            onSelectRegion = { selectedRegion ->
                                val previousRegion = IndianRegions.findRegion(state)
                                state = selectedRegion.hindiName
                                // Update city automatically if empty or still using previous state's default
                                if (city.isBlank() || (previousRegion != null && city == previousRegion.defaultCityHindi)) {
                                    city = selectedRegion.defaultCityHindi
                                }
                            },
                            onCityChange = { city = it }
                        )
                    }
                }
            }

            // 3.5 Regional Kuladevi, Kuladevata, Sant-Guru & Gram Devata Selector
            item(key = "regional_deity_card") {
                RegionalDeityPickerCard(
                    stateName = state,
                    kuladevi = kuladevi,
                    kuladevata = kuladevata,
                    guruName = guruName,
                    gramDevata = gramDevata,
                    onSelectState = { state = it },
                    onSelectKuladevi = { kuladevi = it },
                    onSelectKuladevata = { kuladevata = it },
                    onSelectGuru = { guruName = it },
                    onGramDevataChange = { gramDevata = it }
                )
            }

            // 3.75 Unified Ordered 7-Point Lineage, Sthana-Gram Devata & Vanshavali Card
            item(key = "unified_ordered_lineage_section") {
                UnifiedOrderedLineageCard(
                    profile = draftProfile,
                    onVanshaTypeChange = { vanshaType = it },
                    onKhapBranchChange = { khapBranch = it },
                    onMoolAdiPurushChange = { moolAdiPurush = it },
                    onPratapiVanshajChange = { pratapiVanshaj = it },
                    onGotraOptionChange = { gotraOption = it },
                    onCustomGotraChange = { gotra = it },
                    onPravaraChange = { customPravara = it },
                    onVedaShakhaChange = { vedaShakha = it },
                    onGuruNameChange = { guruName = it },
                    onKuladevataChange = { kuladevata = it },
                    onKuladeviChange = { kuladevi = it },
                    onSthanaDevataChange = { sthanaDevata = it },
                    onGramDevataChange = { gramDevata = it }
                )
            }

            // 4. Ancestors Editor Card (for Charan 6 & Bal Sanskar)
            item(key = "ancestors_editor_card") {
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
                            Icon(imageVector = Icons.Filled.FamilyRestroom, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "४. पारिवारिक वंशावली व पूर्वज (चरित्र स्मरण हेतु)",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "ये नाम चरण ६ (पितृ स्मरण), संकल्प एवं बच्चों की 'मेरी कुल-कथा' में स्वतः शामिल होते हैं।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        editableAncestors.forEachIndexed { idx, anc ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = anc.name,
                                    onValueChange = { updatedName ->
                                        editableAncestors[idx] = anc.copy(name = updatedName)
                                    },
                                    label = { Text(anc.generationLabel) },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                IconButton(
                                    onClick = {
                                        if (editableAncestors.size > 1) {
                                            editableAncestors.removeAt(idx)
                                        }
                                    },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Delete,
                                        contentDescription = "पूर्वज हटाएं",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = newAncestorRelation,
                                onValueChange = { newAncestorRelation = it },
                                label = { Text("संबंध (उदा. प्रपितामह)") },
                                modifier = Modifier.weight(0.9f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            OutlinedTextField(
                                value = newAncestorName,
                                onValueChange = { newAncestorName = it },
                                label = { Text("पूर्वज का नाम") },
                                modifier = Modifier.weight(1.2f),
                                shape = RoundedCornerShape(12.dp)
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                if (newAncestorName.isNotBlank()) {
                                    val rel = newAncestorRelation.ifBlank { "पूर्वज" }
                                    editableAncestors.add(
                                        AncestorProfile(
                                            generationLabel = rel,
                                            relation = rel,
                                            name = newAncestorName.trim()
                                        )
                                    )
                                    newAncestorRelation = ""
                                    newAncestorName = ""
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("नया पूर्वज नाम जोड़ें")
                        }
                    }
                }
            }

            // 5. Business & Professional Deity Selection Card
            item(key = "business_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.BusinessCenter, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "५. कार्य एवं व्यवसाय के अधिष्ठाता देवता",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        ExposedDropdownMenuBox(
                            expanded = businessExpanded,
                            onExpandedChange = { businessExpanded = !businessExpanded }
                        ) {
                            OutlinedTextField(
                                value = selectedBusiness.label,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("व्यवसाय श्रेणी") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = businessExpanded) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .menuAnchor(),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = businessExpanded,
                                onDismissRequest = { businessExpanded = false }
                            ) {
                                BusinessCategory.entries.forEach { cat ->
                                    DropdownMenuItem(
                                        text = { Text(cat.label) },
                                        onClick = {
                                            selectedBusiness = cat
                                            businessExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Text(
                            text = "अधिष्ठाता देवता: ${selectedBusiness.presidingDeities}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // 6. Vanshavali & Sankalp Share Card (WhatsApp / Family)
            item(key = "vanshavali_share_section") {
                VanshavaliShareCard(
                    profile = draftProfile,
                    onShareWhatsAppOrChooser = { shareText ->
                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "${draftProfile.fullName} — पारिवारिक वंशावली व संकल्प")
                            putExtra(Intent.EXTRA_TEXT, shareText)
                        }
                        val chooser = Intent.createChooser(sendIntent, "वंशावली व संकल्प कार्ड शेयर करें")
                        runCatching {
                            context.startActivity(chooser)
                        }.onFailure {
                            clipboardManager.setText(AnnotatedString(shareText))
                        }
                    },
                    onCopyCard = { shareText ->
                        clipboardManager.setText(AnnotatedString(shareText))
                    }
                )
            }

            // Save Button + Confirmation
            item(key = "save_btn") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            onSaveProfile(draftProfile)
                            showSavedConfirmation = true
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("btn_save_profile"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(imageVector = Icons.Filled.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("प्रोफ़ाइल एवं परंपरा सुरक्षित करें", style = MaterialTheme.typography.labelLarge)
                    }

                    AnimatedVisibility(
                        visible = showSavedConfirmation,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = "प्रोफ़ाइल सुरक्षित हो गई! होम, तिलक, पंचांग, संकल्प व पूजा चरण स्वतः अपडेट हो चुके हैं।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }

            item(key = "profile_privacy_link") {
                OutlinedButton(
                    onClick = onOpenPrivacyPolicy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("profile_open_privacy_policy"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Shield,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("गोपनीयता नीति (Privacy Policy) देखें")
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
