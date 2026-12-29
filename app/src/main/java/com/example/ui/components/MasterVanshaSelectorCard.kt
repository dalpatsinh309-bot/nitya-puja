package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import com.example.data.MasterLineageEntry
import com.example.data.MasterVanshaDatabase
import com.example.data.VanshaCategory
import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MasterVanshaDatabaseCard(
    currentVanshaType: String,
    currentKhapBranch: String,
    onApplyLineage: (MasterLineageEntry, String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedVansha by remember(currentVanshaType) {
        mutableStateOf(
            VanshaCategory.entries.firstOrNull { currentVanshaType.contains(it.shortTitle.substringAfter(". ")) }
                ?: VanshaCategory.SURYAVANSHA
        )
    }
    var searchQuery by remember { mutableStateOf("") }

    val matchingEntries = remember(selectedVansha, searchQuery) {
        if (searchQuery.isNotBlank()) {
            MasterVanshaDatabase.search(searchQuery, vanshaFilter = null)
        } else {
            MasterVanshaDatabase.entriesForVansha(selectedVansha)
        }
    }

    val activeEntry = remember(currentKhapBranch, matchingEntries) {
        MasterVanshaDatabase.entries.firstOrNull { entry ->
            currentKhapBranch.contains(entry.kulName, ignoreCase = true) ||
                entry.khapBranches.any { khap -> currentKhapBranch.contains(khap, ignoreCase = true) }
        } ?: matchingEntries.firstOrNull()
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("master_vansha_database_card"),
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
                Icon(
                    imageVector = Icons.Filled.AccountTree,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "चार वंश मास्टर डेटाबेस (सूर्य · चंद्र · अग्नि · ऋषि)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "किसी भी वंश, कुल या उपशाखा (खाप) को चुनते ही गोत्र, प्रवर, वेद-उपवेद, कुलदेवता-कुलदेवी व स्थान/ग्राम देवता स्वतः भर जाते हैं।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Search box across all 4 Vanshas, Kuls, Khaps, Gotras
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("खोजें: सिसोदिया, राणावत, जादौन, हाड़ा, सेंगर, बघेल...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { searchQuery = "" },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(Icons.Filled.Clear, contentDescription = "साफ़ करें")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("master_vansha_search_input"),
                shape = RoundedCornerShape(12.dp)
            )

            // 4 Ordered Vansha Selector Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VanshaCategory.entries.forEach { vansha ->
                    FilterChip(
                        selected = selectedVansha == vansha && searchQuery.isBlank(),
                        onClick = {
                            selectedVansha = vansha
                            searchQuery = ""
                        },
                        label = { Text(vansha.shortTitle, fontWeight = FontWeight.SemiBold) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("vansha_tab_${vansha.name.lowercase()}")
                    )
                }
            }

            // Scriptural Veda & Upaveda Banner for Active Vansha
            val bannerVansha = if (searchQuery.isNotBlank() && matchingEntries.isNotEmpty()) {
                matchingEntries.first().vansha
            } else {
                selectedVansha
            }
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.42f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${bannerVansha.title} — शास्त्रीय प्रमाण",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "वेद / शाखा: ${bannerVansha.vedaShakhaNote} | उपवेद: ${bannerVansha.upavedaNote}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "मूल परंपरा: ${bannerVansha.scripturalOrigin}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Kul Selection Chips
            Text(
                text = if (searchQuery.isNotBlank()) "खोज परिणाम (${matchingEntries.size}):" else "${selectedVansha.shortTitle} के प्रमुख कुल (चुनें):",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                matchingEntries.forEach { entry ->
                    val isSelected = activeEntry?.id == entry.id
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedVansha = entry.vansha
                            onApplyLineage(entry, null)
                        },
                        label = {
                            Text(
                                text = entry.kulName,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondary,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("kul_chip_${entry.id}")
                    )
                }
            }

            // Selected Kul Khap (Sub-branch) & Scriptural Details Preview
            activeEntry?.let { entry ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${entry.kulName} — उपशाखा / खाप चुनें:",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            entry.khapBranches.forEach { khap ->
                                val khapSelected = currentKhapBranch.contains(khap, ignoreCase = true)
                                FilterChip(
                                    selected = khapSelected,
                                    onClick = {
                                        selectedVansha = entry.vansha
                                        onApplyLineage(entry, khap)
                                    },
                                    label = { Text(khap) },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                        Text(
                            text = "मूल संस्थापक / आदि पुरुष: ${entry.originalFounder}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "प्रमुख प्रतापी सम्राट / वंशज: ${entry.notableDescendants}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (entry.historyClarityNote.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "स्पष्ट नोट: ${entry.historyClarityNote}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
                        Text(
                            text = "गोत्र: ${entry.gotraSummary} · प्रवर: ${entry.pravaraSummary}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "कुलदेवता: ${entry.kuladevata} · कुलदेवी: ${entry.kuladevi}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UnifiedOrderedLineageCard(
    profile: UserProfile,
    onVanshaTypeChange: (String) -> Unit,
    onKhapBranchChange: (String) -> Unit,
    onMoolAdiPurushChange: (String) -> Unit,
    onPratapiVanshajChange: (String) -> Unit,
    onGotraOptionChange: (RishiGotra) -> Unit,
    onCustomGotraChange: (String) -> Unit,
    onPravaraChange: (String) -> Unit,
    onVedaShakhaChange: (String) -> Unit,
    onGuruNameChange: (String) -> Unit,
    onKuladevataChange: (String) -> Unit,
    onKuladeviChange: (String) -> Unit,
    onSthanaDevataChange: (String) -> Unit,
    onGramDevataChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("unified_ordered_lineage_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "एकीकृत वंश, स्थान-ग्राम देवता, संप्रदाय व ७-पीढ़ी कार्ड",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "चयन के बाद ये सभी ७ विवरण क्रम से स्वतः भर जाते हैं और आप प्रत्येक को अपनी कुल-परंपरा अनुसार संपादित (Edit) कर सकते हैं:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // (1) वंश व कुल / उपशाखा
            OrderedSectionHeader("१", "वंश व कुल / उपशाखा (खाप)")
            OutlinedTextField(
                value = profile.vanshaType,
                onValueChange = onVanshaTypeChange,
                label = { Text("वंश (उदा. सूर्यवंश / चंद्रवंश / अग्निवंश / ऋषिवंश)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.khapBranch,
                onValueChange = onKhapBranchChange,
                label = { Text("कुल एवं उपशाखा / खाप (उदा. गोहिल / गहलोत / सिसोदिया)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_khap_branch"),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.moolAdiPurush,
                onValueChange = onMoolAdiPurushChange,
                label = { Text("मूल संस्थापक / आदि पुरुष") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_mool_adi_purush"),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.pratapiVanshaj,
                onValueChange = onPratapiVanshajChange,
                label = { Text("प्रमुख प्रतापी सम्राट / वंशज") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_pratapi_vanshaj"),
                shape = RoundedCornerShape(12.dp)
            )
            if (profile.vanshaHistoryNote.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "स्पष्ट नोट: ${profile.vanshaHistoryNote}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (2) गोत्र व प्रवर
            OrderedSectionHeader("२", "गोत्र व प्रवर")
            OutlinedTextField(
                value = profile.effectiveGotra,
                onValueChange = {
                    onGotraOptionChange(RishiGotra.CUSTOM)
                    onCustomGotraChange(it)
                },
                label = { Text("ऋषि गोत्र (स्वतः भरा गया / संपादित करें)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.effectivePravara,
                onValueChange = onPravaraChange,
                label = { Text("प्रवर (उदा. वैशम्पायन - कश्यप - आवत्सार)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (3) वेद, उपवेद व शाखा
            OrderedSectionHeader("३", "वेद, उपवेद व शाखा")
            OutlinedTextField(
                value = profile.vedaShakha.ifBlank { "${profile.veda.label} · ${profile.upaveda.label}" },
                onValueChange = onVedaShakhaChange,
                label = { Text("वेद, शाखा एवं उपवेद विवरण") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (4) संप्रदाय व गुरु परंपरा
            OrderedSectionHeader("४", "संप्रदाय व गुरु परंपरा (शैव / शाक्त / वैष्णव / स्मार्त चारों पीठ)")
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (profile.sampradaya == Sampradaya.SMARTA_SHANKAR) {
                        "संप्रदाय: ${profile.sampradaya.label} · पीठ: ${profile.smartaPeetha.peethaName}"
                    } else {
                        "संप्रदाय: ${profile.sampradaya.label}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(10.dp)
                )
            }
            OutlinedTextField(
                value = profile.guruName,
                onValueChange = onGuruNameChange,
                label = { Text("सद्गुरुदेव / परंपरा आचार्य नाम") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (5) कुलदेवता व कुलदेवी
            OrderedSectionHeader("५", "कुलदेवता व कुलदेवी")
            OutlinedTextField(
                value = profile.kuladevata,
                onValueChange = onKuladevataChange,
                label = { Text("कुलदेवता") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.kuladevi,
                onValueChange = onKuladeviChange,
                label = { Text("कुलदेवी") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (6) स्थान देवता व ग्राम देवता (खेत्रपाल, कालभैरव, हनुमान जी, खेड़ा बाबा, भूमि-देवता आदि — मैनुअल बॉक्स सहित)
            OrderedSectionHeader("६", "स्थान देवता व ग्राम देवता")
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MasterVanshaDatabase.sthanaGramSuggestions.forEach { dev ->
                    FilterChip(
                        selected = profile.sthanaDevata.contains(dev) || profile.gramDevata.contains(dev),
                        onClick = {
                            if (dev == "भूमि-देवता" || dev == "खेड़ा बाबा") {
                                onSthanaDevataChange("श्री $dev")
                            } else {
                                onGramDevataChange("श्री $dev")
                            }
                        },
                        label = { Text(dev) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }
            OutlinedTextField(
                value = profile.sthanaDevata,
                onValueChange = onSthanaDevataChange,
                label = { Text("स्थान देवता / भूमि-देवता (मैनुअल नाम लिखें)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_sthana_devata"),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = profile.gramDevata,
                onValueChange = onGramDevataChange,
                label = { Text("ग्राम देवता (खेत्रपाल, कालभैरव, हनुमान जी, खेड़ा बाबा आदि)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_unified_gram_devata"),
                shape = RoundedCornerShape(12.dp)
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))

            // (7) 7 पीढ़ियों की वंशावली
            OrderedSectionHeader("७", "७ पीढ़ियों की वंशावली स्मरण")
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    profile.ancestors.take(7).forEachIndexed { idx, anc ->
                        Text(
                            text = "${(idx + 1).toDevanagariDigits()}. ${anc.generationLabel}: ${anc.name}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    if (profile.ancestors.size < 7) {
                        Text(
                            text = "नीचे 'पारिवारिक वंशावली व पूर्वज' कार्ड से आप शेष पीढ़ियों के नाम जोड़ सकते हैं।",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OrderedLineageReadOnlySummary(
    profile: UserProfile,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
        border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "संकल्प हेतु ७-चरणीय कुल एवं परंपरा सार",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "(१) वंश व कुल/उपशाखा: ${profile.vanshaType} — ${profile.khapBranch}",
                style = MaterialTheme.typography.bodySmall
            )
            if (profile.moolAdiPurush.isNotBlank()) {
                Text(
                    text = "• मूल संस्थापक / आदि पुरुष: ${profile.moolAdiPurush}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            if (profile.pratapiVanshaj.isNotBlank()) {
                Text(
                    text = "• प्रमुख प्रतापी सम्राट / वंशज: ${profile.pratapiVanshaj}",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(
                text = "(२) गोत्र व प्रवर: ${profile.effectiveGotra} (${profile.effectivePravara})",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "(३) वेद, उपवेद व शाखा: ${profile.vedaShakha.ifBlank { profile.veda.label }} | ${profile.upaveda.label}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "(४) संप्रदाय व गुरु परंपरा: ${profile.sampradaya.label} — ${profile.effectiveGuruName}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "(५) कुलदेवता व कुलदेवी: ${profile.kuladevata} | ${profile.kuladevi}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "(६) स्थान व ग्राम देवता: ${profile.sthanaDevata} | ${profile.gramDevata}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "(७) ७ पीढ़ियाँ: ${profile.ancestors.take(7).joinToString(" · ") { it.name }}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun OrderedSectionHeader(number: String, title: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = number,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
    }
}
