package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.RishiGotra
import com.example.model.Sampradaya

/**
 * Reusable, inclusive searchable Rishi Gotra selector + optional Vansh/Kul/Shakha/Khap/Upajati field
 * shared by both Onboarding ('३. गोत्र एवं आराध्य देव') and Profile ('३. गोत्र, प्रवर व व्यक्तिगत जानकारी').
 */
@Composable
fun SearchableGotraSelectorSection(
    gotraOption: RishiGotra,
    customGotraText: String,
    khapBranch: String,
    sampradaya: Sampradaya,
    onSelectGotraOption: (RishiGotra) -> Unit,
    onCustomGotraTextChange: (String) -> Unit,
    onKhapBranchChange: (String) -> Unit,
    tagPrefix: String,
    modifier: Modifier = Modifier
) {
    var showGotraDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val displayGotraValue = when {
        gotraOption == RishiGotra.CUSTOM && customGotraText.isNotBlank() ->
            "अन्य: $customGotraText"
        gotraOption == RishiGotra.UNKNOWN ->
            "कश्यप गोत्र (अज्ञात होने पर शास्त्र अनुसार)"
        else -> gotraOption.label
    }

    val filteredGotras = remember(searchQuery) {
        val q = searchQuery.trim()
        if (q.isBlank()) {
            RishiGotra.entries
        } else {
            RishiGotra.entries.filter { entry ->
                entry.label.contains(q, ignoreCase = true) ||
                    entry.pravara.contains(q, ignoreCase = true) ||
                    entry.name.contains(q, ignoreCase = true)
            }
        }
    }

    if (showGotraDialog) {
        AlertDialog(
            onDismissRequest = {
                showGotraDialog = false
                searchQuery = ""
            },
            title = {
                Text(
                    text = "ऋषि गोत्र खोजें एवं चुनें",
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
                        label = { Text("गोत्र खोजें (Search)") },
                        placeholder = { Text("जैसे: कश्यप, भारद्वाज, वैजवापायन, भृगु...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "गोत्र खोजें"
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(
                                    onClick = { searchQuery = "" },
                                    modifier = Modifier.testTag("${tagPrefix}_gotra_search_clear")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "खोज साफ करें"
                                    )
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("${tagPrefix}_gotra_search_input")
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 320.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        if (filteredGotras.isEmpty()) {
                            item(key = "empty_search") {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "यह गोत्र सूची में नहीं मिला।",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    OutlinedButton(
                                        onClick = {
                                            onSelectGotraOption(RishiGotra.CUSTOM)
                                            onCustomGotraTextChange(searchQuery.trim())
                                            showGotraDialog = false
                                            searchQuery = ""
                                        },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("${tagPrefix}_gotra_use_search_as_custom"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Text("'${searchQuery.trim()}' को स्वयं लिखें")
                                    }
                                }
                            }
                        } else {
                            items(items = filteredGotras, key = { it.name }) { option ->
                                val isSelected = option == gotraOption
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable {
                                            onSelectGotraOption(option)
                                            showGotraDialog = false
                                            searchQuery = ""
                                        }
                                        .testTag("${tagPrefix}_gotra_option_${option.name}"),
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
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = option.label,
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            if (option.pravara.isNotBlank()) {
                                                Text(
                                                    text = "प्रवर: ${option.pravara}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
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
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onSelectGotraOption(RishiGotra.CUSTOM)
                        showGotraDialog = false
                        searchQuery = ""
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("${tagPrefix}_gotra_dialog_custom_button")
                ) {
                    Text("अन्य गोत्र स्वयं लिखें")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showGotraDialog = false
                        searchQuery = ""
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("बंद करें")
                }
            }
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Searchable Dropdown Trigger Field
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .clickable { showGotraDialog = true }
                .testTag("${tagPrefix}_gotra_selector_button"),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "ऋषि गोत्र चुनें (खोज सुविधा सहित)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = displayGotraValue,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = Icons.Filled.ArrowDropDown,
                    contentDescription = "गोत्र सूची खोलें",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Clear Quick Action: Unknown Gotra -> Scriptural Kashyapa Gotra
        OutlinedButton(
            onClick = { onSelectGotraOption(RishiGotra.UNKNOWN) },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("${tagPrefix}_gotra_unknown_button"),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(
                width = if (gotraOption == RishiGotra.UNKNOWN) 1.5.dp else 1.dp,
                color = if (gotraOption == RishiGotra.UNKNOWN) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outline
                }
            )
        ) {
            Icon(
                imageVector = if (gotraOption == RishiGotra.UNKNOWN) {
                    Icons.Filled.CheckCircle
                } else {
                    Icons.Filled.HelpOutline
                },
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "गोत्र ज्ञात नहीं है (शास्त्र अनुसार कश्यप गोत्र चुनें)",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 2
            )
        }

        // Custom Gotra Input (always visible when CUSTOM selected, plus quick toggle link)
        if (gotraOption == RishiGotra.CUSTOM) {
            OutlinedTextField(
                value = customGotraText,
                onValueChange = onCustomGotraTextChange,
                label = { Text("अन्य गोत्र स्वयं लिखें (Custom Gotra)") },
                placeholder = { Text("जैसे: वत्स, गर्ग, कौशल, अथवा स्थानीय कुल गोत्र") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("${tagPrefix}_custom_gotra_input")
            )
        } else {
            TextButton(
                onClick = { onSelectGotraOption(RishiGotra.CUSTOM) },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("${tagPrefix}_gotra_custom_toggle")
            ) {
                Text("सूची में नहीं है? अन्य गोत्र स्वयं लिखें (Custom Gotra)")
            }
        }

        // Scriptural Gotra / Pravara Info Note
        if (gotraOption == RishiGotra.UNKNOWN) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)
            ) {
                Text(
                    text = when (sampradaya) {
                        Sampradaya.KABIR_PANTH -> "📖 पंथ नियम: गोत्र अज्ञात होने पर 'कबीर वंश / कश्यप गोत्र' स्वतः संकल्प में लागू होता है।"
                        Sampradaya.SATNAMI -> "📖 पंथ नियम: गोत्र अज्ञात होने पर 'सतनाम वंश / कश्यप गोत्र' स्वतः संकल्प में लागू होता है।"
                        Sampradaya.JAIN_SAMAJ -> "📖 जैन परंपरा नियम: गोत्र अज्ञात होने पर 'जैन ऋषभ कुल / कश्यप गोत्र' स्वतः संकल्प में लागू होता है।"
                        Sampradaya.SIKH_NANAKPANTHI -> "📖 सिख एवं नानकनाम लेवा नियम: गोत्र अज्ञात होने पर 'नानकनाम लेवा / खालसा पंथ परंपरा' स्वतः अरदास में लागू होता है।"
                        else -> "📖 शास्त्र नियम: गोत्र ज्ञात न होने पर 'कश्यप गोत्र' (कश्यप-आवत्सार-नैध्रुव प्रवर) स्वतः संकल्प में लागू होता है।"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }
        } else if (gotraOption.pravara.isNotBlank()) {
            Text(
                text = "प्रवर: ${gotraOption.pravara}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.SemiBold
            )
        }

        // Optional Inclusive Vansh / Kul / Shakha / Khap / Upajati Field
        OutlinedTextField(
            value = khapBranch,
            onValueChange = onKhapBranchChange,
            label = { Text("वंश / कुल / शाखा / खांप / उपजाति (वैकल्पिक)") },
            supportingText = {
                Text(
                    text = "जैसे: सूर्यवंशीय सिसोदिया गोहिल, राठौड़, अग्रवाल, माहेश्वरी, यादव, कुर्मी, कायस्थ, पटेल, मराठा, शर्मा आदि। खाली छोड़ने पर संकल्प मंत्र से यह भाग स्वतः छिपा रहेगा।"
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("${tagPrefix}_khap_branch_input")
        )
    }
}
