package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.TempleHindu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.SamajDatabase

/**
 * Scriptural 18 primary Ishta Devatas + 19th Custom option, specified by the user.
 */
object DeityCatalog {
    const val OPTION_CUSTOM = "अन्य / स्वयं लिखें (Custom Input Box)"

    val canonical18IshtaDevatas: List<String> = listOf(
        "मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार",
        "भगवान श्री शिव / भोलेनाथ / श्री एकलिंगनाथ महादेव",
        "योगेश्वर श्री कृष्ण / बालगोपाल / श्री जगदीश जी",
        "जगदम्बा माता दुर्गा / शक्ति स्वरूपा",
        "माता बगलामुखी पीताम्बरा",
        "श्री बजरंगबली हनुमान जी",
        "विघ्नहर्ता श्री गणेश जी",
        "भगवान श्री विष्णु / श्री नारायण",
        "तिरुपति बालाजी भगवान श्री वेंकटेश्वर",
        "श्री रामेश्वर महादेव / द्वादश ज्योतिर्लिंग",
        "श्री खाटू श्याम जी",
        "श्री कालभैरव जी",
        "भगवान श्री नृसिंह जी",
        "भगवान श्री सूर्यनारायण",
        "माता सरस्वती जी",
        "माता महालक्ष्मी जी",
        "गुरु घासीदास जी (सतनाम परंपरा)",
        "साहेब कबीर जी (कबीर पंथ परंपरा)"
    )

    val standardIshtaDevatas: List<String> = canonical18IshtaDevatas + listOf(OPTION_CUSTOM)

    val standardKuladevatas: List<String> = listOf(
        "श्री एकलिंगनाथ महादेव / भगवान शिव",
        "श्री भेरूजी महाराज / कालभैरव",
        "श्री सालासर / मेहंदीपुर बालाजी",
        "भगवान श्री सूर्यनारायण",
        "भगवान श्री लक्ष्मीनारायण / श्री विष्णु",
        "श्री जगदीश जी / बालगोपाल / श्री कृष्ण",
        "श्री रामदेव पीर (रुणिचा)",
        "श्री तेजाजी महाराज / वीर बावन",
        "श्री गोगाजी महाराज / जाहरवीर",
        "श्री पाबूजी महाराज",
        "श्री नागदेवता / वासुकि नाग",
        "श्री मल्लिनाथ जी महाराज",
        "श्री झुंझार जी / भोमिया जी",
        "श्री बड़ादेव / बूढ़ादेव",
        "श्री खंडोबा / मल्हारी मार्तंड",
        "श्री वेंकटेश्वर / तिरुपति बालाजी",
        "श्री नरसिंह भगवान",
        "श्री पितृ देव / कुलदेव"
    )

    val standardKuladevis: List<String> = listOf(
        "माता बाणमाता / शक्ति स्वरूपा",
        "माता करणी जी (देशनोक)",
        "माता शाकम्भरी जी (सकराय/सांभर)",
        "माता जीण माता",
        "माता नागणेची जी",
        "माता कैला देवी",
        "माता ज्वालाजी / कांगड़ा",
        "माता चामुण्डा जी",
        "माता बिजासन / विन्ध्यवासिनी",
        "माता शीतला जी / खेरमाई",
        "माता आशापुरा जी",
        "माता हिंगलाज जी",
        "माता महामाया (रतनपुर)",
        "माता दंतेश्वरी (दंतेवाड़ा)",
        "माता बम्लेश्वरी (डोंगरगढ़)",
        "माता हरसिद्धि (उज्जैन)",
        "माता शारदा (मैहर)",
        "माता कामाख्या देवी"
    )

    fun getKuladevatasForState(stateName: String): List<String> {
        val regional = if (stateName.isNotBlank()) {
            SamajDatabase.getCatalogForState(stateName).kuladevatasAndGurus
        } else {
            emptyList()
        }
        return (regional + standardKuladevatas).distinct()
    }

    fun getKuladevisForState(stateName: String): List<String> {
        val regional = if (stateName.isNotBlank()) {
            SamajDatabase.getCatalogForState(stateName).kuladevis
        } else {
            emptyList()
        }
        return (regional + standardKuladevis).distinct()
    }

    val standardSadgurus: List<String> = listOf(
        "जगद्गुरु शंकराचार्य स्वामी श्री अविमुक्तेश्वरानंद सरस्वती जी महाराज (वर्तमान - ज्योतिर्मठ बद्रीनाथ पीठ; पूर्व: स्वामी श्री स्वरूपानंद सरस्वती जी महाराज)",
        "जगद्गुरु शंकराचार्य स्वामी श्री भारती तीर्थ महास्वामी जी एवं विधुशेखर भारती जी (वर्तमान - शृंगेरी शारदा पीठ; पूर्व: स्वामी अभिनव विद्यातीर्थ जी)",
        "जगद्गुरु शंकराचार्य स्वामी श्री सदानंद सरस्वती जी महाराज (वर्तमान - द्वारका शारदा पीठ; पूर्व: स्वामी श्री स्वरूपानंद सरस्वती जी महाराज)",
        "जगद्गुरु शंकराचार्य स्वामी श्री निश्चलानंद सरस्वती जी महाराज (वर्तमान - गोवर्धन मठ पुरी पीठ; पूर्व: स्वामी निरंजन देव तीर्थ जी)",
        "रामानंदी परंपरा: जगद्गुरु रामानंदाचार्य स्वामी श्री रामभद्राचार्य जी / स्वामी श्री रामनरेशाचार्य जी महाराज",
        "वल्लभ (पुष्टिमार्ग) परंपरा: श्री वल्लभाचार्य जी (तिलकायत श्री राकेश जी महाराज)",
        "श्रीवैष्णव (रामानुज) परंपरा: श्री त्रिदंडी चिन्ना जीयर स्वामी जी (पूर्व: श्री रामानुजाचार्य जी)",
        "गौड़ीय वैष्णव परंपरा: श्री चैतन्य महाप्रभु जी / श्रील प्रभुपाद जी",
        "नाथ संप्रदाय (गोरखपीठ): गुरु श्री गोरखनाथ जी / योगी आदित्यनाथ जी (पूर्व: महंत श्री अवैद्यनाथ जी)",
        "सतनाम परंपरा: परमपूज्य गुरु घासीदास जी महाराज",
        "कबीर पंथ परंपरा: सद्गुरु साहेब कबीर जी / वंशाचार्य श्री प्रकाशमुनि नाम साहेब जी",
        "गायत्री परिवार: पं. श्रीराम शर्मा आचार्य जी (वर्तमान: डॉ. प्रणव पण्ड्या जी)",
        "अन्य / अपने सद्गुरुदेव या कुल-परंपरा का नाम स्वयं लिखें (Custom Input Box)"
    )
}

/**
 * 1-Column Full-Width Deities and Sadguru Selection Section.
 * Strictly stacks:
 * 1. Box 1: इष्टदेव / आराध्य देव (सूची + स्वयं लिखने का विकल्प)
 * 2. Box 2: कुलदेवता (सूची + स्वयं लिखने का विकल्प)
 * 3. Box 3: कुलदेवी (सूची + स्वयं लिखने का विकल्प)
 * 4. Box 4: पूज्य सद्गुरुदेव / कुल-परंपरा (सूची + स्वयं लिखने का विकल्प)
 * vertically one under another (full width) so nothing gets crowded on mobile screens.
 */
@Composable
fun OneColumnDeitiesSection(
    ishtaDev: String,
    onIshtaDevChange: (String) -> Unit,
    kuladevata: String,
    onKuladevataChange: (String) -> Unit,
    kuladevi: String,
    onKuladeviChange: (String) -> Unit,
    guruName: String = "",
    onGuruNameChange: (String) -> Unit = {},
    stateName: String = "",
    tagPrefix: String = "deity",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // पहला बॉक्स: इष्टदेव / आराध्य देव (सूची + स्वयं लिखने का विकल्प)
        DeitySingleFullWidthCard(
            title = "१. इष्टदेव / आराध्य देव",
            icon = Icons.Filled.AutoAwesome,
            currentValue = ishtaDev,
            onValueChange = onIshtaDevChange,
            options = DeityCatalog.standardIshtaDevatas,
            placeholder = "जैसे: मर्यादा पुरुषोत्तम प्रभु श्री राम एवं रामदरबार",
            supportingText = "नित्य पूजा संकल्प मंत्र में '...मेरे इष्टदेव [${ishtaDev.ifBlank { "..." }}] के प्रीत्यर्थम्...' स्वतः जुड़ेगा।",
            dialogTitle = "इष्टदेव / आराध्य देव चुनें",
            tagPrefix = "${tagPrefix}_ishta"
        )

        // दूसरा बॉक्स: कुलदेवता (सूची + स्वयं लिखने का विकल्प)
        val stateKuladevatas = remember(stateName) { DeityCatalog.getKuladevatasForState(stateName) }
        DeitySingleFullWidthCard(
            title = "२. कुलदेवता",
            icon = Icons.Filled.TempleHindu,
            currentValue = kuladevata,
            onValueChange = onKuladevataChange,
            options = stateKuladevatas,
            placeholder = "जैसे: श्री एकलिंगनाथ महादेव / भेरूजी महाराज...",
            supportingText = "नित्य पूजा संकल्प मंत्र में '...कुलदेवता [${kuladevata.ifBlank { "..." }}]...' स्वतः जुड़ेगा।",
            dialogTitle = "कुलदेवता चुनें",
            tagPrefix = "${tagPrefix}_kuladevata"
        )

        // तीसरा बॉक्स: कुलदेवी (सूची + स्वयं लिखने का विकल्प)
        val stateKuladevis = remember(stateName) { DeityCatalog.getKuladevisForState(stateName) }
        DeitySingleFullWidthCard(
            title = "३. कुलदेवी",
            icon = Icons.Filled.Spa,
            currentValue = kuladevi,
            onValueChange = onKuladeviChange,
            options = stateKuladevis,
            placeholder = "जैसे: माता बाणमाता / करणी जी / शाकम्भरी जी...",
            supportingText = "नित्य पूजा संकल्प मंत्र में '...एवं कुलदेवी [${kuladevi.ifBlank { "..." }}]...' स्वतः जुड़ेगा।",
            dialogTitle = "कुलदेवी चुनें",
            tagPrefix = "${tagPrefix}_kuladevi"
        )

        // चौथा बॉक्स: पूज्य सद्गुरुदेव / कुल-परंपरा (सूची + स्वयं लिखने का विकल्प)
        DeitySingleFullWidthCard(
            title = "४. पूज्य सद्गुरुदेव / कुल-परंपरा",
            icon = Icons.Filled.Person,
            currentValue = guruName,
            onValueChange = onGuruNameChange,
            options = DeityCatalog.standardSadgurus,
            placeholder = "जैसे: जगद्गुरु शंकराचार्य स्वामी श्री अविमुक्तेश्वरानंद सरस्वती जी महाराज...",
            supportingText = "नित्य पूजा संकल्प मंत्र में '...पूज्य कुल-गुरु एवं ऋषि/संत परंपरा [${guruName.ifBlank { "परम पूज्य सद्गुरुदेव भगवान" }}] के कृपाशीर्वाद से...' स्वतः जुड़ेगा।",
            dialogTitle = "पूज्य सद्गुरुदेव / कुल-परंपरा चुनें",
            tagPrefix = "${tagPrefix}_guru"
        )
    }
}

@Composable
private fun DeitySingleFullWidthCard(
    title: String,
    icon: ImageVector,
    currentValue: String,
    onValueChange: (String) -> Unit,
    options: List<String>,
    placeholder: String,
    supportingText: String,
    dialogTitle: String,
    tagPrefix: String,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val filteredOptions = remember(searchQuery, options) {
        val q = searchQuery.trim()
        if (q.isBlank()) options
        else options.filter { it.contains(q, ignoreCase = true) }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {
                showDialog = false
                searchQuery = ""
            },
            title = {
                Text(
                    text = dialogTitle,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        label = { Text("खोजें (Search)") },
                        placeholder = { Text("नाम लिखें या खोजें...") },
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = "खोजें")
                        },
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
                            .testTag("${tagPrefix}_search_input")
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 320.dp),
                        userScrollEnabled = true,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        if (filteredOptions.isEmpty()) {
                            item(key = "empty_state") {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 12.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "सूची में यह नाम नहीं मिला।",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    OutlinedButton(
                                        onClick = {
                                            onValueChange(searchQuery.trim())
                                            showDialog = false
                                            searchQuery = ""
                                        },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.heightIn(min = 48.dp)
                                    ) {
                                        Text("'${searchQuery.trim()}' का प्रयोग करें")
                                    }
                                }
                            }
                        } else {
                            items(items = filteredOptions, key = { it }) { option ->
                                val isSelected = currentValue.equals(option, ignoreCase = true)
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable {
                                            if (option == DeityCatalog.OPTION_CUSTOM) {
                                                onValueChange("")
                                            } else {
                                                onValueChange(option)
                                            }
                                            showDialog = false
                                            searchQuery = ""
                                        }
                                        .testTag("${tagPrefix}_dialog_option_${option.take(10)}"),
                                    color = if (isSelected) {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                    } else {
                                        MaterialTheme.colorScheme.surface
                                    }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = option,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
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
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (searchQuery.isNotBlank()) {
                            onValueChange(searchQuery.trim())
                        }
                        showDialog = false
                        searchQuery = ""
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("अन्य / स्वयं लिखें")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        searchQuery = ""
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("बंद करें")
                }
            }
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = { showDialog = true },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("${tagPrefix}_picker_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "सूची से चुनें",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Quick popular chips strip (1-tap fast select)
            val quickChoices = remember(options) {
                (options.filter { it != DeityCatalog.OPTION_CUSTOM }.take(7) + listOf("अन्य / स्वयं लिखें")).distinct()
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickChoices.forEach { opt ->
                    val isSelected = currentValue.equals(opt, ignoreCase = true)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (opt.startsWith("अन्य") || opt.contains("स्वयं लिखें")) {
                                onValueChange("")
                            } else {
                                onValueChange(opt)
                            }
                        },
                        label = {
                            Text(
                                text = opt.split("/").firstOrNull()?.trim() ?: opt,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }

            // Full-width text input to see chosen name, edit, or write any custom name
            OutlinedTextField(
                value = currentValue,
                onValueChange = onValueChange,
                label = { Text("$title (सूची से चुनें या स्वयं लिखें)") },
                placeholder = { Text(placeholder) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                trailingIcon = {
                    IconButton(
                        onClick = { showDialog = true },
                        modifier = Modifier.testTag("${tagPrefix}_dropdown_icon")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowDropDown,
                            contentDescription = "सूची खोलें",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                supportingText = {
                    Text(
                        text = supportingText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("${tagPrefix}_input")
            )
        }
    }
}
