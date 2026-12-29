package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.unit.dp
import com.example.data.AartiDhyanKoshDatabase
import com.example.data.DeityAartiKoshEntry
import com.example.data.KoshVerseItem
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.ui.components.MangalacharanBanner
import com.example.ui.theme.mantraTextStyle
import com.example.ui.theme.shlokaTextStyle

@Composable
fun AartiDhyanKoshScreen(
    profile: UserProfile,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (key: String, text: String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allEntries = remember(profile.hasYajnopavita) {
        AartiDhyanKoshDatabase.getAllEntries(profile)
    }
    var selectedEntryId by remember { mutableStateOf<String?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedEntryId by remember { mutableStateOf(allEntries.firstOrNull()?.id) }

    val filteredEntries = remember(allEntries, selectedEntryId, searchQuery) {
        val q = searchQuery.trim()
        allEntries.filter { entry ->
            val matchesChip = selectedEntryId == null || entry.id == selectedEntryId
            val matchesQuery = q.isBlank() ||
                entry.title.contains(q, ignoreCase = true) ||
                entry.subtitle.contains(q, ignoreCase = true) ||
                entry.dhyanAndMantraItems.any { it.title.contains(q, ignoreCase = true) || it.text.contains(q, ignoreCase = true) } ||
                entry.aartiItems.any { it.title.contains(q, ignoreCase = true) || it.text.contains(q, ignoreCase = true) } ||
                entry.pushpanjaliItem.text.contains(q, ignoreCase = true)
            matchesChip && matchesQuery
        }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "kosh_mangalacharan") {
                MangalacharanBanner(compact = true)
            }

            item(key = "kosh_header") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "आरती, ध्यान मंत्र एवं पुष्पांजलि कोष",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "प्रत्येक देवता एवं परंपरा के लिए (क) ध्यान श्लोक व मूल मंत्र, (ख) संपूर्ण प्रामाणिक आरती और (ग) मंत्रपुष्पांजलि — हिंदी अर्थ व स्पष्ट TTS ऑडियो सहित।",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    ) {
                        Text(
                            text = if (profile.hasYajnopavita) {
                                "सक्रिय परंपरा: यज्ञोपवीतधारी (मंत्रपुष्पांजलि में वैदिक 'ॐ यज्ञेन यज्ञमयजन्त...' सहित)"
                            } else {
                                "सक्रिय परंपरा: बिना जनेऊ कुल-परंपरा (शुद्ध पौराणिक पुष्पांजलि 'नानासुगन्धिपुष्पाणि...')"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            item(key = "kosh_search") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("देवता, आरती या मंत्र खोजें...") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Filled.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (searchQuery.isNotBlank()) {
                            IconButton(
                                onClick = { searchQuery = "" },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = "खोज साफ करें"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("kosh_search_input")
                )
            }

            item(key = "kosh_filter_chips") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedEntryId == null,
                        onClick = { selectedEntryId = null },
                        label = { Text("सभी (${allEntries.size.toDevanagariDigits()})", maxLines = 1) },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("kosh_chip_all")
                    )
                    allEntries.forEach { entry ->
                        FilterChip(
                            selected = selectedEntryId == entry.id,
                            onClick = {
                                selectedEntryId = entry.id
                                expandedEntryId = entry.id
                            },
                            label = { Text(entry.shortChipLabel, maxLines = 1) },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("kosh_chip_${entry.id}")
                        )
                    }
                }
            }

            if (filteredEntries.isEmpty()) {
                item(key = "kosh_empty") {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "इस खोज से मेल खाने वाली आरती या मंत्र नहीं मिला। कृपया अन्य शब्द लिखें या 'सभी (${allEntries.size.toDevanagariDigits()})' चुनें।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(18.dp)
                        )
                    }
                }
            } else {
                items(items = filteredEntries, key = { it.id }) { entry ->
                    val isExpanded = selectedEntryId == entry.id || expandedEntryId == entry.id
                    DeityAartiKoshCard(
                        entry = entry,
                        isExpanded = isExpanded,
                        fontScale = fontScale,
                        isSpeaking = isSpeaking,
                        activeSpeechKey = activeSpeechKey,
                        onToggleExpand = {
                            expandedEntryId = if (isExpanded && selectedEntryId == null) null else entry.id
                        },
                        onToggleSpeak = onToggleSpeak,
                        onRingBell = onRingBell,
                        onBlowShankh = onBlowShankh
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun DeityAartiKoshCard(
    entry: DeityAartiKoshEntry,
    isExpanded: Boolean,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleExpand: () -> Unit,
    onToggleSpeak: (key: String, text: String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit
) {
    val fullKey = "kosh_full_${entry.id}"
    val isSpeakingFull = isSpeaking && activeSpeechKey == fullKey

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("kosh_card_${entry.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = if (isExpanded) 1.5.dp else 1.dp,
            color = if (isExpanded) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Card Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = entry.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (isExpanded) "संक्षिप्त करें" else "पूरा खोलें",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Full Card TTS + Bell / Shankh row
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { onToggleSpeak(fullKey, entry.fullSpeechText) },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("kosh_full_tts_${entry.id}"),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = if (isSpeakingFull) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isSpeakingFull) "ऑडियो रोकें" else "तीनों भाग सुनें", maxLines = 1)
                        }

                        OutlinedButton(
                            onClick = onRingBell,
                            modifier = Modifier.heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NotificationsActive,
                                contentDescription = "घंटी बजाएं",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("घंटी", maxLines = 1)
                        }

                        OutlinedButton(
                            onClick = onBlowShankh,
                            modifier = Modifier.heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Air,
                                contentDescription = "शंख ध्वनि बजाएं",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("शंख", maxLines = 1)
                        }
                    }

                    // भाग (क): ध्यान श्लोक एवं मूल मंत्र
                    KoshSectionHeader(
                        badge = "क",
                        title = "भाग (क): ध्यान श्लोक एवं मूल मंत्र"
                    )
                    entry.dhyanAndMantraItems.forEach { item ->
                        KoshVerseCard(
                            item = item,
                            fontScale = fontScale,
                            isSpeaking = isSpeaking && activeSpeechKey == "kosh_${item.id}",
                            isAartiText = false,
                            onToggleSpeak = { onToggleSpeak("kosh_${item.id}", item.speechText) }
                        )
                    }

                    // भाग (ख): संपूर्ण प्रामाणिक आरती
                    KoshSectionHeader(
                        badge = "ख",
                        title = "भाग (ख): संपूर्ण प्रामाणिक आरती"
                    )
                    entry.aartiItems.forEach { item ->
                        KoshVerseCard(
                            item = item,
                            fontScale = fontScale,
                            isSpeaking = isSpeaking && activeSpeechKey == "kosh_${item.id}",
                            isAartiText = true,
                            onToggleSpeak = { onToggleSpeak("kosh_${item.id}", item.speechText) }
                        )
                    }

                    // भाग (ग): मंत्रपुष्पांजलि
                    KoshSectionHeader(
                        badge = "ग",
                        title = "भाग (ग): मंत्रपुष्पांजलि"
                    )
                    KoshVerseCard(
                        item = entry.pushpanjaliItem,
                        fontScale = fontScale,
                        isSpeaking = isSpeaking && activeSpeechKey == "kosh_${entry.pushpanjaliItem.id}",
                        isAartiText = false,
                        onToggleSpeak = {
                            onToggleSpeak("kosh_${entry.pushpanjaliItem.id}", entry.pushpanjaliItem.speechText)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun KoshSectionHeader(
    badge: String,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(top = 4.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
private fun KoshVerseCard(
    item: KoshVerseItem,
    fontScale: Float,
    isSpeaking: Boolean,
    isAartiText: Boolean,
    onToggleSpeak: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = if (isAartiText) {
            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.28f)
        } else {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.26f)
        },
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isAartiText) Icons.Filled.LocalFireDepartment else Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                OutlinedButton(
                    onClick = onToggleSpeak,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("kosh_tts_${item.id}"),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                        contentDescription = if (isSpeaking) "ऑडियो रोकें" else "ऑडियो सुनें",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isSpeaking) "रोकें" else "सुनें", maxLines = 1)
                }
            }

            Text(
                text = item.text,
                style = if (isAartiText) mantraTextStyle(fontScale) else shlokaTextStyle(fontScale),
                color = MaterialTheme.colorScheme.onSurface
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "हिंदी अर्थ:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = item.hindiMeaning,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = item.scriptureSource,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
