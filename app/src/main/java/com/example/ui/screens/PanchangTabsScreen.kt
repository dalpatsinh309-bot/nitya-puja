package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ClipboardManager
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.NavratriSadhanaDatabase
import com.example.data.RegionalFestivalsDatabase
import com.example.model.UserProfile
import com.example.ui.components.OrderedLineageReadOnlySummary
import com.example.util.PanchangCalculator
import com.example.util.PanchangInfo
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun PanchangTabsScreen(
    profile: UserProfile,
    panchangOverrides: Map<String, String>,
    onUpdateOverride: (String, String) -> Unit,
    onClearOverrides: () -> Unit,
    isSpeakingSankalp: Boolean = false,
    onToggleSpeakSankalp: (String) -> Unit = {},
    activeFestivalId: String = "",
    activeNavratriDeviId: String = "",
    isSpeaking: Boolean = false,
    activeSpeechKey: String? = null,
    showTransliteration: Boolean = true,
    onToggleSpeakFestival: (key: String, text: String) -> Unit = { _, _ -> },
    onToggleFestivalInSankalp: (festivalId: String) -> Unit = {},
    onClearFestivalInSankalp: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }
    var showEditDialog by remember { mutableStateOf(false) }
    var timeBucket by remember { mutableLongStateOf(System.currentTimeMillis() / 300_000L) }

    // Keep Panchang & Sankalpa live across tithi/nakshatra/moon-rashi transitions without 30s full recomposes
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000L)
            val nextBucket = System.currentTimeMillis() / 300_000L
            if (nextBucket != timeBucket) {
                timeBucket = nextBucket
            }
        }
    }

    val currentCal = remember(timeBucket) {
        Calendar.getInstance(PanchangCalculator.istTimeZone).apply {
            timeInMillis = timeBucket * 300_000L
        }
    }
    val dateLabel = remember(timeBucket) {
        SimpleDateFormat("dd MMMM yyyy, EEEE", Locale("hi", "IN")).apply {
            timeZone = PanchangCalculator.istTimeZone
        }.format(Date(timeBucket * 300_000L))
    }

    val activeFestival = remember(activeFestivalId) {
        RegionalFestivalsDatabase.findById(activeFestivalId)
    }
    val activeNavratriDevi = remember(activeNavratriDeviId) {
        NavratriSadhanaDatabase.findDeviById(activeNavratriDeviId)
    }
    val panchang = remember(profile.state, profile.city, panchangOverrides, timeBucket) {
        PanchangCalculator.getTodayPanchang(panchangOverrides, currentCal, profile)
    }
    val satvikSankalp = remember(profile, panchangOverrides, timeBucket, activeFestival, activeNavratriDevi) {
        PanchangCalculator.generateSatvikSankalpMantra(
            profile = profile,
            overrides = panchangOverrides,
            calendar = currentCal,
            selectedFestival = activeFestival,
            selectedNavratriDevi = activeNavratriDevi
        )
    }
    val sandhyaMantra = remember(profile.sampradaya, profile.hasYajnopavita, profile.smartaPeetha) {
        PanchangCalculator.getTraditionalSandhyaMantra(profile)
    }
    val clipboardManager: ClipboardManager = LocalClipboardManager.current

    if (showEditDialog) {
        PanchangEditDialog(
            panchang = panchang,
            onDismiss = { showEditDialog = false },
            onSave = onUpdateOverride,
            onReset = onClearOverrides
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 16.dp,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("दैनिक पंचांग एवं संकल्प") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("वैदिक कालगणना ज्ञान") }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    text = { Text("चौघड़िया पद्धति") }
                )
                Tab(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    text = { Text("क्षेत्रीय पर्व") },
                    modifier = Modifier.testTag("panchang_tab_festivals")
                )
                Tab(
                    selected = selectedTab == 4,
                    onClick = { selectedTab = 4 },
                    text = { Text("शुभ मुहूर्त एवं संस्कार") },
                    modifier = Modifier.testTag("panchang_tab_muhurat")
                )
            }

            if (selectedTab == 3) {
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
                        .weight(1f)
                        .fillMaxWidth()
                )
            } else if (selectedTab == 4) {
                ShubhMuhuratContent(
                    profile = profile,
                    panchang = panchang,
                    isSpeaking = isSpeaking,
                    activeSpeechKey = activeSpeechKey,
                    onToggleSpeak = onToggleSpeakFestival,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
            } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                userScrollEnabled = true,
                contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (selectedTab == 0) {
                    // Panchang Details & Manual Edit Button
                    item(key = "panchang_summary") {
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
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.WbSunny,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "दैनिक खगोलीय पंचांग",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = dateLabel,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    OutlinedButton(
                                        onClick = { showEditDialog = true },
                                        shape = RoundedCornerShape(12.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("panchang_edit_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Edit,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("संपादित करें")
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (panchang.isManuallyAdjusted) {
                                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                                    } else {
                                        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                                    }
                                ) {
                                    Text(
                                        text = if (panchang.isManuallyAdjusted) {
                                            "मैनुअल सुधार सक्रिय (${panchang.lunarSystem}) — 'डिफ़ॉल्ट रीसेट' से स्वतः खगोलीय गणना पर लौटें"
                                        } else {
                                            "100% ऑफ़लाइन खगोलीय गणना (लाहड़ी अयनांश · ${panchang.lunarSystem})"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (panchang.isManuallyAdjusted) {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onSecondaryContainer
                                        },
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }

                                if (panchang.regionalRegionLabel.isNotBlank()) {
                                    PanchangRow("राज्य / क्षेत्र", panchang.regionalRegionLabel)
                                }
                                PanchangRow("पंचांग पद्धति", panchang.regionalSystemLabel)
                                if (panchang.regionalEraName.isNotBlank()) {
                                    PanchangRow("क्षेत्रीय वर्ष / संवत्", panchang.regionalEraName)
                                }
                                PanchangRow("संवत्सर", panchang.samvatsaraName)
                                PanchangRow("विक्रम संवत्", panchang.vikramSamvat)
                                PanchangRow("शक संवत्सर", panchang.shakaSamvatsara)
                                PanchangRow("कलियुग संवत्", panchang.kaliyugaSamvat)
                                PanchangRow("अयन व ऋतु", "${panchang.ayana} · ${panchang.ritu}")
                                PanchangRow("चंद्र मास प्रणाली", panchang.lunarMonth)
                                PanchangRow("पक्ष", panchang.paksha)
                                PanchangRow("तिथि", panchang.tithi)
                                PanchangRow("वार", panchang.vara)
                                PanchangRow("नक्षत्र", panchang.nakshatra)
                                PanchangRow("योग व करण", "${panchang.yoga} · ${panchang.karana}")
                                PanchangRow("सूर्य राशि", panchang.sunSign)
                                PanchangRow("चंद्र राशि", panchang.moonSign)
                                PanchangRow("चंद्र निवास दिशा", panchang.chandraNivasa)
                            }
                        }
                    }

                    // Tradition & Yajnopavita-aware Gayatri / Puranic Mantra Card
                    item(key = "sandhya_mantra_card") {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("panchang_sandhya_mantra_card"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.48f)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = sandhyaMantra.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = sandhyaMantra.mantraText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "${sandhyaMantra.guidanceNote}\n${sandhyaMantra.scriptureProof}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Satvik Sankalp Generator Card with quick Manual Edit option right above it
                    item(key = "satvik_sankalp") {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "शुद्ध सात्विक वैदिक संकल्प मंत्र (गोत्र व नाम सहित)",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.weight(1f)
                                    )
                                }

                                OutlinedButton(
                                    onClick = { showEditDialog = true },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                        .testTag("sankalp_manual_edit_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Edit,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("आज का पंचांग संपादित करें (Manual Panchang Edit)")
                                }

                                OrderedLineageReadOnlySummary(profile = profile)
                                Text(
                                    text = satvikSankalp,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                com.example.ui.components.ScripturalReferenceBadge(
                                    reference = com.example.data.ScripturalReferenceResolver.SANKALP_REFERENCE
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    OutlinedButton(
                                        onClick = { clipboardManager.setText(AnnotatedString(satvikSankalp)) },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("sankalp_copy_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("कॉपी करें")
                                    }
                                    Button(
                                        onClick = { onToggleSpeakSankalp(satvikSankalp) },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("sankalp_listen_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isSpeakingSankalp) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                            contentDescription = null
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(if (isSpeakingSankalp) "रोकें" else "संकल्प सुनें")
                                    }
                                }
                            }
                        }
                    }
                } else if (selectedTab == 1) {
                    // Vedic Astronomy Knowledge Card
                    item(key = "vedic_astronomy") {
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
                                    text = "वैदिक कालगणना एवं ज्योतिष ज्ञान",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "सनातन धर्म में समय की गणना सूर्य सिद्धांत और लाहड़ी (चित्रपक्ष) अयनांश पर आधारित है। यह ऐप आपके डिवाइस की वर्तमान तारीख और समय से सूर्य एवं चंद्रमा के वास्तविक निरयण रेखांश की ऑफ़लाइन गणना करके पक्ष, तिथि, नक्षत्र, योग, करण, सूर्य राशि व चंद्र राशि स्वतः निकालता है। यदि क्षेत्रीय पूर्णिमान्त या अमान्त पंचांग में सूक्ष्म अंतर हो, तो आप 'आज का पंचांग संपादित करें' से एक टच में सुधार कर सकते हैं।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                                ) {
                                    Text(
                                        text = "📖 शास्त्र प्रमाण: सूर्यसिद्धान्त, मुहुर्तचिंतामणि एवं ज्योतिषशास्त्र",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                } else if (selectedTab == 2) {
                    // Choghadiya Timings (dynamically computed for today's weekday)
                    item(key = "choghadiya") {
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
                                    Icon(imageVector = Icons.Filled.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Text(
                                        text = "आज (${panchang.vara}) का चौघड़िया चक्र",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "दिन का चौघड़िया (सूर्योदय से सूर्यास्त तक):",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                panchang.choghadiyaDay.forEachIndexed { idx, ch ->
                                    Text(text = "${idx + 1}. $ch", style = MaterialTheme.typography.bodyMedium)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "रात का चौघड़िया (सूर्यास्त से सूर्योदय तक):",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                panchang.choghadiyaNight.forEachIndexed { idx, ch ->
                                    Text(text = "${idx + 1}. $ch", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
            }
        }
    }
}

@Composable
fun PanchangEditDialog(
    panchang: PanchangInfo,
    onDismiss: () -> Unit,
    onSave: (String, String) -> Unit,
    onReset: () -> Unit
) {
    var lunarSystem by remember { mutableStateOf(panchang.lunarSystem) }
    var vikram by remember { mutableStateOf(panchang.vikramSamvat) }
    var shaka by remember { mutableStateOf(panchang.shakaSamvatsara) }
    var lunar by remember { mutableStateOf(panchang.lunarMonth) }
    var paksha by remember { mutableStateOf(panchang.paksha) }
    var tithi by remember { mutableStateOf(panchang.tithi) }
    var vara by remember { mutableStateOf(panchang.vara) }
    var nakshatra by remember { mutableStateOf(panchang.nakshatra) }
    var yoga by remember { mutableStateOf(panchang.yoga) }
    var karana by remember { mutableStateOf(panchang.karana) }
    var sunSign by remember { mutableStateOf(panchang.sunSign) }
    var moonSign by remember { mutableStateOf(panchang.moonSign) }
    var chandraNivasa by remember { mutableStateOf(panchang.chandraNivasa) }

    val tithiOptions = remember(paksha) { PanchangCalculator.tithiOptionsForPaksha(paksha) }
    val monthOptions = remember(lunarSystem) {
        PanchangCalculator.lunarMonthOptions.map { "$it ($lunarSystem)" }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "आज का पंचांग संपादित करें",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "मास प्रणाली (एक टच में चुनें):",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PanchangCalculator.lunarSystemOptions.forEach { sys ->
                                FilterChip(
                                    selected = lunarSystem == sys,
                                    onClick = {
                                        lunarSystem = sys
                                        val autoForSys = PanchangCalculator.getTodayPanchang(mapOf("lunarSystem" to sys))
                                        lunar = autoForSys.lunarMonth
                                    },
                                    label = { Text(sys.removeSuffix(" प्रणाली")) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("panchang_system_$sys")
                                )
                            }
                        }
                    }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "पक्ष चुनें:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PanchangCalculator.pakshaOptions.forEach { p ->
                                FilterChip(
                                    selected = paksha == p,
                                    onClick = {
                                        paksha = p
                                        if (p.contains("कृष्ण") && tithi == "पूर्णिमा तिथि") {
                                            tithi = "अमावस्या तिथि"
                                        } else if (p.contains("शुक्ल") && tithi == "अमावस्या तिथि") {
                                            tithi = "पूर्णिमा तिथि"
                                        }
                                    },
                                    label = { Text(p) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("panchang_paksha_$p")
                                )
                            }
                        }
                    }
                }

                item {
                    PanchangDropdownField(
                        label = "तिथि",
                        value = tithi,
                        options = tithiOptions,
                        onSelect = { tithi = it },
                        testTag = "panchang_dropdown_tithi"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "वार",
                        value = vara,
                        options = PanchangCalculator.varaOptions,
                        onSelect = { vara = it },
                        testTag = "panchang_dropdown_vara"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "नक्षत्र",
                        value = nakshatra,
                        options = PanchangCalculator.nakshatraOptions,
                        onSelect = { nakshatra = it },
                        testTag = "panchang_dropdown_nakshatra"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "चंद्र मास",
                        value = lunar,
                        options = monthOptions,
                        onSelect = { lunar = it },
                        testTag = "panchang_dropdown_month"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "सूर्य राशि",
                        value = sunSign,
                        options = PanchangCalculator.rashiOptions,
                        onSelect = { sunSign = it },
                        testTag = "panchang_dropdown_sun_sign"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "चंद्र राशि",
                        value = moonSign,
                        options = PanchangCalculator.rashiOptions,
                        onSelect = { moonSign = it },
                        testTag = "panchang_dropdown_moon_sign"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "योग",
                        value = yoga,
                        options = PanchangCalculator.yogaOptions,
                        onSelect = { yoga = it },
                        testTag = "panchang_dropdown_yoga"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "करण",
                        value = karana,
                        options = PanchangCalculator.karanaOptions,
                        onSelect = { karana = it },
                        testTag = "panchang_dropdown_karana"
                    )
                }
                item {
                    PanchangDropdownField(
                        label = "चंद्र निवास दिशा",
                        value = chandraNivasa,
                        options = PanchangCalculator.chandraNivasaOptions,
                        onSelect = { chandraNivasa = it },
                        testTag = "panchang_dropdown_chandra_nivasa"
                    )
                }
                item { OutlinedTextField(value = vikram, onValueChange = { vikram = it }, label = { Text("विक्रम संवत्") }, modifier = Modifier.fillMaxWidth()) }
                item { OutlinedTextField(value = shaka, onValueChange = { shaka = it }, label = { Text("शक संवत्सर") }, modifier = Modifier.fillMaxWidth()) }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave("lunarSystem", lunarSystem)
                    onSave("vikramSamvat", vikram)
                    onSave("shakaSamvatsara", shaka)
                    onSave("lunarMonth", lunar)
                    onSave("paksha", paksha)
                    onSave("tithi", tithi)
                    onSave("vara", vara)
                    onSave("nakshatra", nakshatra)
                    onSave("yoga", yoga)
                    onSave("karana", karana)
                    onSave("sunSign", sunSign)
                    onSave("moonSign", moonSign)
                    onSave("chandraNivasa", chandraNivasa)
                    onDismiss()
                },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("panchang_save_button")
            ) {
                Text("सहेजें (Save)")
            }
        },
        dismissButton = {
            OutlinedButton(
                onClick = {
                    onReset()
                    onDismiss()
                },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("panchang_reset_button")
            ) {
                Text("डिफ़ॉल्ट रीसेट")
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PanchangDropdownField(
    label: String,
    value: String,
    options: List<String>,
    onSelect: (String) -> Unit,
    testTag: String
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor()
                .testTag(testTag),
            shape = RoundedCornerShape(12.dp)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun PanchangRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(0.42f)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(0.58f)
        )
    }
}
