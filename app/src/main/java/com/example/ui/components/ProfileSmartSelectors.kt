package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.SamajDatabase
import com.example.data.SamajEntry
import com.example.model.RishiGotra
import com.example.model.Sampradaya
import com.example.model.UserProfile

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SamajSurnameSmartCard(
    samajName: String,
    surname: String,
    sampradaya: Sampradaya,
    onSamajNameChange: (String) -> Unit,
    onSurnameChange: (String) -> Unit,
    onApplySmartSamaj: (SamajEntry) -> Unit,
    onPickSuggestedGotra: (RishiGotra) -> Unit,
    modifier: Modifier = Modifier
) {
    var showPickerDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedGroup by remember { mutableStateOf("सभी") }
    var lastAppliedEntry by remember {
        mutableStateOf(
            SamajDatabase.samajEntries.firstOrNull { it.samajName == samajName }
        )
    }

    val groupTabs = listOf(
        "सभी",
        "संत एवं निर्गुण/सगुण पंथ",
        "जैन परंपरा (Jain Samaj)",
        "सिख एवं नानकनाम लेवा परंपरा",
        "मध्य प्रदेश अंचल",
        "ओडिशा / उत्कल अंचल",
        "दक्षिण भारत अंचल",
        "क्षत्रिय / राजपूत समाज",
        "ब्राह्मण समाज",
        "वैश्य समाज",
        "अन्य सनातनी समाज"
    )

    if (showPickerDialog) {
        val filteredEntries = remember(searchQuery, selectedGroup) {
            SamajDatabase.searchSamaj(searchQuery).filter { entry ->
                selectedGroup == "सभी" || entry.groupTitle == selectedGroup
            }
        }

        AlertDialog(
            onDismissRequest = { showPickerDialog = false },
            title = {
                Text(
                    text = "वर्ण, समाज, अंचल व संत परंपरा चुनें",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .imePadding(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("खोजें: ओसवाल, पोरवाल, जट्ट सिख, बेदी, पाटीदार, खंडायत...") },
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
                            .testTag("samaj_search_input"),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        groupTabs.forEach { grp ->
                            FilterChip(
                                selected = selectedGroup == grp,
                                onClick = { selectedGroup = grp },
                                label = {
                                    Text(
                                        when (grp) {
                                            "संत एवं निर्गुण/सगुण पंथ" -> "संत पंथ"
                                            "जैन परंपरा (Jain Samaj)" -> "जैन समाज"
                                            "सिख एवं नानकनाम लेवा परंपरा" -> "सिख व नानकपंथी"
                                            "मध्य प्रदेश अंचल" -> "मध्य प्रदेश"
                                            "ओडिशा / उत्कल अंचल" -> "ओडिशा"
                                            "दक्षिण भारत अंचल" -> "दक्षिण भारत"
                                            "क्षत्रिय / राजपूत समाज" -> "क्षत्रिय"
                                            "ब्राह्मण समाज" -> "ब्राह्मण"
                                            "वैश्य समाज" -> "वैश्य"
                                            "अन्य सनातनी समाज" -> "अन्य समाज"
                                            else -> grp
                                        }
                                    )
                                },
                                modifier = Modifier.heightIn(min = 48.dp)
                            )
                        }
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 320.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filteredEntries, key = { it.id }) { entry ->
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        lastAppliedEntry = entry
                                        onApplySmartSamaj(entry)
                                        showPickerDialog = false
                                    }
                                    .testTag("samaj_item_${entry.id}"),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                border = BorderStroke(
                                    0.8.dp,
                                    MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = entry.samajName,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "उपनाम: ${entry.surnames.joinToString(", ")}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (entry.originalFounder.isNotBlank()) {
                                        Text(
                                            text = "मूल संस्थापक / आदि पुरुष: ${entry.originalFounder}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                    if (entry.notableDescendants.isNotBlank()) {
                                        Text(
                                            text = "प्रमुख प्रतापी सम्राट / वंशज: ${entry.notableDescendants}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    Text(
                                        text = "सुझाव: ${entry.suggestedGotras.firstOrNull()?.label ?: "कश्यप गोत्र"} · ${entry.recommendedKuladevi}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPickerDialog = false }) {
                    Text("बंद करें")
                }
            }
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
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
                    text = "धर्म, पंथ, वर्ण, समाज एवं कुल-परंपरा चयन",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = "अपना धर्म, समाज, परंपरा (जैन / सिख / कबीर / सतनामी / सनातन) या उपनाम चुनें — संभावित गोत्र, प्रवर, वेद, कुलदेवी-देवता व पूजा नियम स्वतः जुड़ जाएंगे।",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedButton(
                onClick = { showPickerDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("btn_open_samaj_search"),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(imageVector = Icons.Filled.Search, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (samajName.isNotBlank()) "चयनित: $samajName (बदलें)" else "धर्म / समाज / संत पंथ / उपनाम खोजें",
                    modifier = Modifier.weight(1f)
                )
            }

            // Quick shortcuts for Jain, Sikh, Kabir Panth, Satnami Samaj & Regional Communities
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val quickIds = listOf(
                    "jain_shwetambar",
                    "jain_digambar",
                    "sikh_jatt_ramgarhia_mazhabi",
                    "sikh_khatri_arora_labana",
                    "sikh_nanakpanthi_udasin_sindhi",
                    "kabir_panth",
                    "satnami_samaj",
                    "mp_patidar_khati",
                    "odisha_khandayat",
                    "south_ka_lingayat",
                    "south_ap_ts_reddy_kamma_raju",
                    "south_tn_iyer_iyengar",
                    "south_kl_nair_ezhava_namboodiri",
                    "rajput_sisodia",
                    "samaj_custom"
                )
                quickIds.forEach { qid ->
                    val entry = SamajDatabase.samajEntries.first { it.id == qid }
                    FilterChip(
                        selected = samajName == entry.samajName,
                        onClick = {
                            lastAppliedEntry = entry
                            onApplySmartSamaj(entry)
                        },
                        label = {
                            Text(
                                when (qid) {
                                    "jain_shwetambar" -> "जैन (श्वेतांबर)"
                                    "jain_digambar" -> "जैन (दिगंबर)"
                                    "sikh_jatt_ramgarhia_mazhabi" -> "सिख (जट्ट/रामगढ़िया)"
                                    "sikh_khatri_arora_labana" -> "सिख (खत्री/लबाना)"
                                    "sikh_nanakpanthi_udasin_sindhi" -> "नानकपंथी / उदासीन"
                                    "kabir_panth" -> "कबीर पंथ"
                                    "satnami_samaj" -> "सतनामी समाज"
                                    "mp_patidar_khati" -> "पाटीदार / म.प्र."
                                    "odisha_khandayat" -> "खंडायत / ओडिशा"
                                    "south_ka_lingayat" -> "लिंगायत / कर्नाटक"
                                    "south_ap_ts_reddy_kamma_raju" -> "रेड्डी / आंध्र-तेलंगाना"
                                    "south_tn_iyer_iyengar" -> "तमिलनाडु"
                                    "south_kl_nair_ezhava_namboodiri" -> "केरल"
                                    "rajput_sisodia" -> "क्षत्रिय (सिसोदिया)"
                                    else -> "अन्य लिखें"
                                }
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("quick_samaj_$qid")
                    )
                }
            }

            OutlinedTextField(
                value = samajName,
                onValueChange = onSamajNameChange,
                label = { Text("समाज / जाति / पंथ (स्वयं भी लिख सकते हैं)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = surname,
                onValueChange = onSurnameChange,
                label = { Text("आपका उपनाम (Surname - उदा. सिंह, तिवारी, साहू, बंजारे)") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            // Suggested Gotras from Samaj Database
            lastAppliedEntry?.let { entry ->
                if (entry.suggestedGotras.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "इस समाज के संभावित ऋषि गोत्र (चुनने हेतु स्पर्श करें):",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            entry.suggestedGotras.forEach { gotra ->
                                AssistChip(
                                    onClick = { onPickSuggestedGotra(gotra) },
                                    label = {
                                        Text(
                                            if (gotra == RishiGotra.UNKNOWN) {
                                                when (sampradaya) {
                                                    Sampradaya.KABIR_PANTH -> "कबीर वंश / कश्यप गोत्र"
                                                    Sampradaya.SATNAMI -> "सतनाम वंश / कश्यप गोत्र"
                                                    Sampradaya.JAIN_SAMAJ -> "जैन ऋषभ कुल / कश्यप गोत्र"
                                                    Sampradaya.SIKH_NANAKPANTHI -> "नानकनाम लेवा / खालसा पंथ परंपरा"
                                                    else -> "अज्ञात → कश्यप गोत्र"
                                                }
                                            } else gotra.label
                                        )
                                    },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Tradition / Non-violent Satvik rule banner for Sant, Jain & Sikh Traditions
            AnimatedVisibility(
                visible = sampradaya == Sampradaya.KABIR_PANTH ||
                    sampradaya == Sampradaya.SATNAMI ||
                    sampradaya == Sampradaya.JAIN_SAMAJ ||
                    sampradaya == Sampradaya.SIKH_NANAKPANTHI
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("sant_tradition_rule_banner")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = when (sampradaya) {
                                Sampradaya.KABIR_PANTH -> "॥ साहेब बंदगी ॥ — कबीर पंथ सात्त्विक परंपरा"
                                Sampradaya.SATNAMI -> "॥ सतनाम ॥ — गुरु घासीदास बाबा जी अहिंसक परंपरा"
                                Sampradaya.JAIN_SAMAJ -> "॥ जय जिनेन्द्र · णमो अरिहंताणं ॥ — जैन अहिंसक अष्टप्रकारी परंपरा"
                                Sampradaya.SIKH_NANAKPANTHI -> "॥ वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह ॥ — सिख एवं नानकनाम लेवा परंपरा"
                                else -> ""
                            },
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = when (sampradaya) {
                                Sampradaya.KABIR_PANTH ->
                                    "सद्गुरु कबीर साहेब एवं धर्मदास साहेब वंदना, श्वेत चंदन तिलक, सात्त्विक चौंका आरती एवं बीजक साखी व अहिंसक पूजा नियम सक्रिय।"
                                Sampradaya.SATNAMI ->
                                    "परम पूज्य गुरु घासीदास बाबा जी वंदना, श्वेत ध्वज (जैतखाम) स्मरण, श्वेत तिलक, पंथी/सतनाम भजन व पूर्णतः अहिंसक सात्त्विक पूजा (बिना बलि व तामसिक वस्तुओं के) सक्रिय।"
                                Sampradaya.JAIN_SAMAJ ->
                                    "श्री णमोकार महामंत्र, २४ तीर्थंकर भगवान वंदना, माता पद्मावती-चक्रेश्वरी-अम्बिका-सच्चियाय माता व श्री नाकोड़ा भैरव-घण्टाकर्ण महावीर स्मरण, केसर/चंदन तिलक एवं पूर्ण अहिंसक अष्टप्रकारी पूजा नियम सक्रिय।"
                                Sampradaya.SIKH_NANAKPANTHI ->
                                    "इक ओंकार सतनाम (मूल मंत्र), दस गुरु साहिबान व शब्द-गुरु श्री गुरु ग्रंथ साहिब जी स्मरण, गगन मै थाल आरती तथा यात्रा हेतु चौपाई साहिब व अरदास रक्षा पाठ सक्रिय।"
                                else -> ""
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RegionalDeityPickerCard(
    stateName: String,
    kuladevi: String,
    kuladevata: String,
    guruName: String,
    gramDevata: String,
    onSelectState: (String) -> Unit,
    onSelectKuladevi: (String) -> Unit,
    onSelectKuladevata: (String) -> Unit,
    onSelectGuru: (String) -> Unit,
    onGramDevataChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val catalog = remember(stateName) { SamajDatabase.getCatalogForState(stateName) }

    Card(
        modifier = modifier.fillMaxWidth(),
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
                Icon(imageVector = Icons.Filled.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "क्षेत्रीय कुलदेवी-कुलदेवता, संत-गुरु एवं ग्राम देवता",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            // State quick selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SamajDatabase.regionalCatalogs.forEach { reg ->
                    FilterChip(
                        selected = stateName.contains(reg.stateName, ignoreCase = true),
                        onClick = { onSelectState(reg.stateName) },
                        label = { Text(reg.stateName) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            Text(
                text = "${catalog.stateName} की प्रमुख कुलदेवियाँ (स्पर्श कर चुनें):",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                catalog.kuladevis.forEach { devi ->
                    FilterChip(
                        selected = kuladevi.contains(devi, ignoreCase = true),
                        onClick = { onSelectKuladevi(devi) },
                        label = { Text(devi) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            Text(
                text = "प्रमुख कुलदेवता व पूज्य संत-गुरु (स्पर्श कर चुनें):",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                catalog.kuladevatasAndGurus.forEach { deva ->
                    FilterChip(
                        selected = kuladevata.contains(deva, ignoreCase = true) || guruName.contains(deva, ignoreCase = true),
                        onClick = {
                            if (deva.contains("गुरु") || deva.contains("कबीर")) {
                                onSelectGuru(deva)
                            } else {
                                onSelectKuladevata(deva)
                            }
                        },
                        label = { Text(deva) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            Text(
                text = "क्षेत्रीय ग्राम देवता व क्षेत्रपाल (चुनें या नीचे स्वयं लिखें):",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                catalog.gramDevatas.forEach { gram ->
                    FilterChip(
                        selected = gramDevata == gram,
                        onClick = { onGramDevataChange(gram) },
                        label = { Text(gram) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            OutlinedTextField(
                value = gramDevata,
                onValueChange = onGramDevataChange,
                label = { Text("ग्राम देवता / स्थान देवता का नाम लिखें") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("input_gram_devata"),
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}

@Composable
fun VanshavaliShareCard(
    profile: UserProfile,
    onShareWhatsAppOrChooser: (String) -> Unit,
    onCopyCard: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shareText = remember(profile) { SamajDatabase.buildVanshavaliShareText(profile) }
    var copiedNotice by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("vanshavali_share_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.48f)),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(imageVector = Icons.Filled.TempleHindu, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "मेरी वंशावली व संकल्प शेयर कार्ड",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold
                )
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "${profile.fullName} · ${profile.samajName}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (profile.moolAdiPurush.isNotBlank()) {
                        Text(
                            text = "मूल संस्थापक / आदि पुरुष: ${profile.moolAdiPurush}",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    if (profile.pratapiVanshaj.isNotBlank()) {
                        Text(
                            text = "प्रमुख प्रतापी सम्राट / वंशज: ${profile.pratapiVanshaj}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "गोत्र: ${profile.effectiveGotra} | परंपरा: ${profile.sampradaya.label}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "इष्ट/कुलदेव: ${profile.ishtaDev}, ${profile.kuladevata} | कुलदेवी: ${profile.kuladevi}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "ग्राम देवता: ${profile.gramDevata} | पूर्वज: ${profile.ancestors.take(3).joinToString(", ") { it.name }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Button(
                onClick = { onShareWhatsAppOrChooser(shareText) },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .testTag("btn_share_vanshavali"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(imageVector = Icons.Filled.Share, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "अपनी वंशावली व संकल्प कार्ड शेयर करें (WhatsApp)",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            OutlinedButton(
                onClick = {
                    onCopyCard(shareText)
                    copiedNotice = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("btn_copy_vanshavali"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (copiedNotice) "वंशावली कार्ड कॉपी हो गया!" else "वंशावली कार्ड टेक्स्ट कॉपी करें")
            }
        }
    }
}
