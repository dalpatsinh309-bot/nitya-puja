package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material.icons.filled.FamilyRestroom
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.heightIn
import com.example.R
import com.example.model.AppLanguage
import com.example.model.FamilyMemberRole
import com.example.model.HindiTithiReminder
import com.example.model.PujaChapter
import com.example.model.PujaMode
import com.example.model.PujaStep
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.ui.components.LanguagePickerDialog
import com.example.ui.components.ManasPujaBanner
import com.example.ui.components.MangalacharanBanner
import com.example.ui.components.PanchangShareDialog
import com.example.ui.components.TilakPreviewStrip
import com.example.util.LocalizedUiStrings
import com.example.util.PanchangCalculator
import com.example.util.SadhanaAndReminderUtils

@Composable
fun PujaHomeScreen(
    profile: UserProfile,
    steps: List<PujaStep>,
    parishishtaSteps: List<PujaStep>,
    completedStepIds: Set<String>,
    selectedChapter: PujaChapter?,
    familyRole: FamilyMemberRole,
    isManasPujaMode: Boolean,
    pujaMode: PujaMode = PujaMode.DETAILED_SHODASHOPACHARA,
    onSetPujaMode: (PujaMode) -> Unit = {},
    onSelectLanguage: (AppLanguage) -> Unit = {},
    onSetManasPujaMode: (Boolean) -> Unit,
    onSelectFamilyRole: (FamilyMemberRole) -> Unit,
    onSelectChapter: (PujaChapter?) -> Unit,
    onOpenStep: (String) -> Unit,
    onToggleComplete: (String) -> Unit,
    onResetToday: () -> Unit,
    onOpenVahanQuick: () -> Unit,
    onOpenBalSanskar: () -> Unit,
    onOpenPitruMaryada: () -> Unit,
    onOpenShuddhiGuide: () -> Unit,
    onOpenRegionalFestivals: () -> Unit = {},
    onOpenNavratriSadhana: () -> Unit = {},
    onOpenSadhanaTracker: (Int) -> Unit = {},
    onOpenSandhyaPuja: (Int) -> Unit = {},
    onOpenVratUpvaas: () -> Unit = {},
    onOpenNaivedya: () -> Unit = {},
    onOpenAartiDhyanKosh: () -> Unit = {},
    onOpenRakshaStavan: () -> Unit = {},
    onOpenDevalayaMaryada: () -> Unit = {},
    onOpenGrahaShantiKatha: () -> Unit = {},
    onOpenPanchMahayajna: () -> Unit = {},
    onOpenPitruKarmaGuide: () -> Unit = {},
    onOpenProfile: () -> Unit = {},
    keepScreenOn: Boolean = true,
    onSetKeepScreenOn: (Boolean) -> Unit = {},
    panchangOverrides: Map<String, String> = emptyMap(),
    completedPujaDates: Set<String> = emptySet(),
    hindiTithiReminders: List<HindiTithiReminder> = emptyList(),
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showSharePanchangDialog by remember { mutableStateOf(false) }
    val ui = remember(profile.appLanguage) { LocalizedUiStrings.forLanguage(profile.appLanguage) }
    val todayPanchang = remember(profile.state, profile.city, panchangOverrides) {
        PanchangCalculator.getTodayPanchang(
            overrides = panchangOverrides,
            profile = profile
        )
    }
    val todayMatchingReminders = remember(hindiTithiReminders, todayPanchang) {
        SadhanaAndReminderUtils.matchingRemindersForPanchang(hindiTithiReminders, todayPanchang)
    }
    val currentStreak = remember(completedPujaDates) {
        SadhanaAndReminderUtils.calculateCurrentStreak(completedPujaDates)
    }

    val activeModeBaseSteps = remember(steps, pujaMode) {
        if (pujaMode == PujaMode.SIMPLE_PANCHOPACHARA) {
            steps.filter { it.id in PujaMode.simpleFiveStepIds }
        } else {
            steps
        }
    }

    val allCombined = if (pujaMode == PujaMode.SIMPLE_PANCHOPACHARA) {
        activeModeBaseSteps
    } else {
        steps + parishishtaSteps
    }
    val totalSteps = allCombined.size
    val completedCount = allCombined.count { it.id in completedStepIds }
    val progress = if (totalSteps > 0) completedCount.toFloat() / totalSteps else 0f
    val nextStep = allCombined.firstOrNull { it.id !in completedStepIds } ?: allCombined.firstOrNull() ?: steps.first()

    val filteredSteps = when {
        pujaMode == PujaMode.SIMPLE_PANCHOPACHARA -> activeModeBaseSteps
        selectedChapter == null -> steps
        selectedChapter == PujaChapter.PARISHISHTA -> parishishtaSteps
        else -> steps.filter { it.chapter == selectedChapter }
    }

    if (showLanguageDialog) {
        LanguagePickerDialog(
            selectedLanguage = profile.appLanguage,
            onDismiss = { showLanguageDialog = false },
            onSelect = { lang ->
                onSelectLanguage(lang)
                showLanguageDialog = false
            }
        )
    }

    if (showSharePanchangDialog) {
        PanchangShareDialog(
            panchang = todayPanchang,
            profile = profile,
            onDismiss = { showSharePanchangDialog = false }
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
            // Top Sacred Mangalacharan: Shri Ganesh Vandana & Jai Maa Pitambara Adishakti
            item(key = "home_mangalacharan_banner") {
                MangalacharanBanner()
            }

            // instant Search Box & 12 Easy Shortcut Cards for all 12 Chapters
            item(key = "home_instant_search_and_12_shortcuts") {
                var searchQuery by remember { mutableStateOf("") }
                val shortcuts = remember {
                    listOf(
                        Triple("प्रातः नित्य महापूजा पद्धति", "१७ चरण · मुख्य साधना", { onOpenStep(nextStep.id) }),
                        Triple("सायंकालीन संध्या, तुलसी व पितृ दीपदान", "संध्या वंदन, दीपदान व समापन", { onOpenSandhyaPuja(0) }),
                        Triple("पितृ-कर्म, श्राद्ध, बरसी व मार्गदर्शिका", "तर्पण, श्राद्ध व नारायण बलि", onOpenPitruKarmaGuide),
                        Triple("गृहस्थ के ५ ऋण एवं 'पंच महायज्ञ'", "ब्रह्मयज्ञ, देवयज्ञ, पितृयज्ञ", onOpenPanchMahayajna),
                        Triple("तीर्थयात्रा संकल्प एवं वाहन रक्षा", "यात्रा स्तोत्र व वाहन कवच", onOpenVahanQuick),
                        Triple("संपूर्ण आरती, ध्यान मंत्र एवं कोष", "आरती, चालीसा व मंत्रपुष्पांजलि", onOpenAartiDhyanKosh),
                        Triple("शुभ मुहूर्त कैलेंडर", "विवाह, गृह प्रवेश, भूमि पूजन", { onOpenSadhanaTracker(0) }),
                        Triple("देवालय स्थापना की शास्त्रीय मर्यादा", "गृह मंदिर नियम व प्रतिष्ठा", onOpenDevalayaMaryada),
                        Triple("ग्रह-शांति एवं पौराणिक कथा मार्गदर्शिका", "नवग्रह शांति व कथाएं", onOpenGrahaShantiKatha),
                        Triple("बाल-रक्षा कवच एवं गृह-शांति स्तवन", "वैदिक बाल रक्षा स्तवन", onOpenRakshaStavan),
                        Triple("बाल संस्कार केंद्र एवं कुल-कथा", "बच्चों के संस्कार व पूजा", onOpenBalSanskar),
                        Triple("सूतक / अशौच मानस पूजा व बैकअप", "मानस पूजा व डेटा बैकअप", { onOpenSadhanaTracker(1) })
                    )
                }

                val filteredShortcuts = remember(searchQuery) {
                    val q = searchQuery.trim()
                    if (q.isBlank()) shortcuts
                    else shortcuts.filter { it.first.contains(q, ignoreCase = true) || it.second.contains(q, ignoreCase = true) }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            label = { Text("तुरंत खोजें (Search)") },
                            placeholder = { Text("यहाँ खोजें: यात्रा संकल्प, पितृ दीपदान, विवाह मुहूर्त...") },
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
                                .testTag("home_instant_search_input")
                        )

                        Text(
                            text = "📚 संपूर्ण विषय-सूची (१२ आसान शॉर्टकट कार्ड्स)",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            filteredShortcuts.chunked(2).forEach { pair ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    pair.forEachIndexed { idx, (title, subtitle, onClick) ->
                                        Surface(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(12.dp))
                                                .clickable(onClick = onClick)
                                                .testTag("shortcut_card_${title.take(6)}"),
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                                            border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f))
                                        ) {
                                            Column(
                                                modifier = Modifier.padding(10.dp),
                                                verticalArrangement = Arrangement.spacedBy(2.dp)
                                            ) {
                                                Text(
                                                    text = title,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    text = subtitle,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                    if (pair.size == 1) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                            if (filteredShortcuts.isEmpty()) {
                                Text(
                                    text = "कोई संबंधित अध्याय नहीं मिला।",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Welcoming "धारणात् धर्म इत्याहुः" Motto & Prominent Language Selector
            item(key = "home_motto_language_card") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_motto_language_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "॥ ${ui.mottoTitle} ॥",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = { showLanguageDialog = true },
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("home_language_selector_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Language,
                                    contentDescription = ui.languageButtonLabel,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = profile.appLanguage.shortChipLabel,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                        Text(
                            text = ui.mottoBody,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 19.sp
                        )
                    }
                }
            }

            // Live Hindi Tithi Reminder Banner (shows automatically when today's IST Panchang matches)
            if (todayMatchingReminders.isNotEmpty()) {
                item(key = "home_tithi_reminder_banner") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenSadhanaTracker(1) }
                            .testTag("home_tithi_reminder_banner"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.5.dp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NotificationsActive,
                                contentDescription = "आज की हिंदी तिथि स्मरण",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "🔔 आज विशेष हिंदी तिथि स्मरण!",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                todayMatchingReminders.forEach { reminder ->
                                    Text(
                                        text = "${reminder.type.greetingPrefix}: ${reminder.name} (${reminder.tithi})",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Temple / Offline Keep Screen Awake Quick Control Strip
            item(key = "home_temple_mode_strip") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = keepScreenOn,
                        onClick = { onSetKeepScreenOn(!keepScreenOn) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.WbSunny,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        label = {
                            Text(
                                text = if (keepScreenOn) "मंदिर मोड · स्क्रीन चालू रहेगी" else "स्क्रीन ऑटो-लॉक",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("home_keep_screen_awake_chip")
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = "100% ऑफ़लाइन",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            // Flexible Puja Mode Switcher (Detailed / Simple 5-Step / Travel / Manas Puja)
            item(key = "home_puja_mode_switcher") {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = ui.pujaModeHeader,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 2.dp)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val modeItems = listOf(
                            PujaMode.DETAILED_SHODASHOPACHARA to ui.modeDetailedLabel,
                            PujaMode.SIMPLE_PANCHOPACHARA to ui.modeSimpleLabel,
                            PujaMode.TRAVEL_VAHAN to ui.modeTravelLabel,
                            PujaMode.MANAS_PUJA to ui.modeManasLabel
                        )
                        modeItems.forEach { (mode, label) ->
                            val selected = when (mode) {
                                PujaMode.MANAS_PUJA -> isManasPujaMode || pujaMode == PujaMode.MANAS_PUJA
                                PujaMode.TRAVEL_VAHAN -> false
                                else -> !isManasPujaMode && pujaMode == mode
                            }
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    if (mode == PujaMode.TRAVEL_VAHAN) {
                                        onOpenVahanQuick()
                                    } else {
                                        onSetPujaMode(mode)
                                    }
                                },
                                label = { Text(label, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("puja_mode_${mode.id}")
                            )
                        }
                    }
                    Text(
                        text = ui.nonJudgmentalNote,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 2.dp)
                    )
                }
            }

            // Sacred Tradition Header Card
            item(key = "tradition_header_card") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("tradition_header_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        width = 1.5.dp,
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary,
                                MaterialTheme.colorScheme.tertiary
                            )
                        )
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = androidx.compose.foundation.shape.CircleShape,
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = when (profile.sampradaya) {
                                        com.example.model.Sampradaya.SIKH_NANAKPANTHI -> "ੴ"
                                        else -> "ॐ"
                                    },
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = when {
                                    profile.sampradaya == com.example.model.Sampradaya.JAIN_SAMAJ -> "जैन धर्म, तीर्थंकर एवं कुल परंपरा परिचय"
                                    profile.sampradaya == com.example.model.Sampradaya.SIKH_NANAKPANTHI -> "सिख एवं नानकनाम लेवा कुल परंपरा परिचय"
                                    profile.sampradaya.isGreatSaintTradition -> "महान सनातन संत एवं ऋषि परंपरा"
                                    else -> "सनातन कुल परंपरा एवं वैदिक परिचय"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            val traditionText = "परंपरा: ${profile.sampradaya.label} | गुरुदेव: ${profile.effectiveGuruName} | वेद: ${profile.veda.label} | उपवेद: ${profile.upaveda.label} | कुलदेवता: ${profile.kuladevata}"
                            Text(
                                text = traditionText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Medium,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }

            // Dynamic Canvas Tilak Diagram Preview
            item(key = "home_tilak_preview") {
                TilakPreviewStrip(
                    tilakStyle = profile.activeTilakStyle,
                    sampradayaLabel = profile.sampradaya.label
                )
            }

            // Sutak / Ashaucha Manas Puja Interactive Banner
            item(key = "home_manas_puja_banner") {
                ManasPujaBanner(
                    isManasPujaMode = isManasPujaMode,
                    onToggleMode = onSetManasPujaMode,
                    onOpenShuddhiGuide = onOpenShuddhiGuide
                )
            }

            // Family Member Selector Banner Card
            item(key = "family_selector_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.FamilyRestroom,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "पारिवारिक सदस्य चुनें (पाठ अनुकूलन हेतु)",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FamilyMemberRole.entries.forEach { role ->
                                FilterChip(
                                    selected = familyRole == role,
                                    onClick = { onSelectFamilyRole(role) },
                                    label = { Text(role.labelDevanagari) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.testTag("role_${role.id}")
                                )
                            }
                        }
                    }
                }
            }

            // Hero Sanctum Banner Card
            item(key = "hero_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(175.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_puja_sanctum),
                                contentDescription = stringResource(R.string.cd_sanctum_banner),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.15f),
                                                Color(0xFF280D06).copy(alpha = 0.86f)
                                            )
                                        )
                                    )
                            )
                            Row(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                IconButton(
                                    onClick = onBlowShankh,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Color.Black.copy(alpha = 0.35f))
                                        .testTag("home_blow_shankh_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Air,
                                        contentDescription = stringResource(R.string.reader_blow_shankh),
                                        tint = Color(0xFFFFD88A)
                                    )
                                }
                                IconButton(
                                    onClick = onRingBell,
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Color.Black.copy(alpha = 0.35f))
                                        .testTag("home_ring_bell_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.NotificationsActive,
                                        contentDescription = stringResource(R.string.reader_ring_bell),
                                        tint = Color(0xFFFFD88A)
                                    )
                                }
                            }
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = ui.heroTitle,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color(0xFFFFF5E4),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = ui.heroSubtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFFFD8A8)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = ui.progressLabel,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${completedCount.toDevanagariDigits()} / ${totalSteps.toDevanagariDigits()}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                color = MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { onOpenStep(nextStep.id) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("puja_primary_cta"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = when {
                                            completedCount == totalSteps -> ui.completedAllCta
                                            completedCount > 0 -> "${ui.continueCta} · ${nextStep.stepBadge}"
                                            else -> ui.startCta
                                        },
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                if (completedCount > 0) {
                                    OutlinedButton(
                                        onClick = onResetToday,
                                        modifier = Modifier
                                            .height(48.dp)
                                            .testTag("puja_reset_button"),
                                        shape = RoundedCornerShape(14.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Refresh,
                                            contentDescription = stringResource(R.string.puja_reset_today),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                            }
                            OutlinedButton(
                                onClick = { showSharePanchangDialog = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("home_share_panchang_button"),
                                shape = RoundedCornerShape(14.dp),
                                border = androidx.compose.foundation.BorderStroke(
                                    1.2.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Share,
                                    contentDescription = "आज का शुभ पंचांग शेयर करें",
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "आज का शुभ पंचांग शेयर करें (WhatsApp कार्ड)",
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // 6 Primary Pan-Indian Devotional Module Cards
            item(key = "home_six_primary_cards") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "मुख्य पूजा एवं साधना केंद्र (६ खंड)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PrimaryModuleGridCard(
                            badge = "१",
                            title = "नित्य प्रातः संपूर्ण पूजा",
                            subtitle = "१७ चरण · ५ अध्याय",
                            onClick = { onOpenStep(nextStep.id) },
                            tag = "home_card_1_nitya_puja",
                            modifier = Modifier.weight(1f)
                        )
                        PrimaryModuleGridCard(
                            badge = "२",
                            title = "संक्षिप्त संध्या व दीपदान",
                            subtitle = "तुलसी, पितृ व समापन",
                            onClick = { onOpenSandhyaPuja(0) },
                            tag = "home_card_2_sandhya_puja",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PrimaryModuleGridCard(
                            badge = "३",
                            title = "वाहन एवं व्यवसाय रक्षा",
                            subtitle = "स्वरोदय, योगिनी व कवच",
                            onClick = onOpenVahanQuick,
                            tag = "home_card_3_vahan_raksha",
                            modifier = Modifier.weight(1f)
                        )
                        PrimaryModuleGridCard(
                            badge = "४",
                            title = "व्रत एवं उपवास विधान",
                            subtitle = "सप्ताह, २४ एकादशी व पारण",
                            onClick = onOpenVratUpvaas,
                            tag = "home_card_4_vrat_upvaas",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        PrimaryModuleGridCard(
                            badge = "५",
                            title = "विशेष पर्व व बाल संस्कार",
                            subtitle = "मानस पूजा, नवरात्रि व बच्चे",
                            onClick = onOpenBalSanskar,
                            tag = "home_card_5_special_bal",
                            modifier = Modifier.weight(1f)
                        )
                        PrimaryModuleGridCard(
                            badge = "६",
                            title = "प्रोफ़ाइल एवं वंशावली",
                            subtitle = "गोत्र, कुलदेव व ७ पीढ़ी",
                            onClick = onOpenProfile,
                            tag = "home_card_6_profile_vanshavali",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Quick Vahan Raksha Shortcut Strip
            item(key = "vahan_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenVahanQuick)
                        .testTag("quick_vahan_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DirectionsCar,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ui.vahanShortcutTitle,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = ui.vahanShortcutSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // Bal Sanskar & Pitru Maryada Quick Access Row
            item(key = "sanskar_pitru_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(onClick = onOpenBalSanskar)
                            .testTag("quick_bal_sanskar_card"),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoStories,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                            Text(
                                text = ui.balSanskarTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "बाल पूजा, क्विज़ व संधि-विच्छेद",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(onClick = onOpenPitruMaryada)
                            .testTag("quick_pitru_maryada_card"),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Balance,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = ui.pitruMaryadaTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "शास्त्रीय सत्य व सूतक नियम",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // State-wise Regional Festivals ('क्षेत्रीय पर्व एवं पूजा पद्धति') Quick Access Card
            item(key = "regional_festivals_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenRegionalFestivals)
                        .testTag("quick_regional_festivals_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.52f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.tertiary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Celebration,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "क्षेत्रीय पर्व एवं पूजा पद्धति",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "राज्य अनुसार पर्व, पूजा विधि, संस्कृत मंत्र, TTS व संकल्प में जोड़ें",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            // Navratri & Shakti Sadhana Quick Access Card
            item(key = "navratri_sadhana_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenNavratriSadhana)
                        .testTag("quick_navratri_sadhana_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "नवरात्रि एवं शक्ति साधना",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "चारों नवरात्रियाँ · नवदुर्गा, दस महाविद्या, TTS व 108 जप",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Sadhana Calendar (Puja Tracker) & Hindi Tithi Reminder Shortcut Card
            item(key = "sadhana_tracker_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onOpenSadhanaTracker(0) }
                        .testTag("quick_sadhana_tracker_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CalendarMonth,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "साधना कैलेंडर व हिंदी तिथि रिमाइंडर",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = buildString {
                                    append("🪔 नियमित श्रृंखला: ${currentStreak.toDevanagariDigits()} दिन")
                                    append(" · रिमाइंडर: ${hindiTithiReminders.size.toDevanagariDigits()}")
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // Sandhya Puja & Deepdaan + Mandatory 6-Step Puja Samapan Quick Access Card
            item(key = "sandhya_puja_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onOpenSandhyaPuja(0) }
                        .testTag("quick_sandhya_puja_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.62f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NightsStay,
                                contentDescription = "संध्या पूजा एवं दीपदान",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "संध्या पूजा, दीपदान एवं पूजा समापन",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "तुलसी व पितृ दीपदान, धूप-दीप भ्रमण, मुख्य द्वार रक्षा व अनिवार्य ६-चरणीय समापन",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Vrat, Upvaas & Parana Module Quick Access Card
            item(key = "vrat_upvaas_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenVratUpvaas)
                        .testTag("quick_vrat_upvaas_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EventAvailable,
                                contentDescription = "व्रत, उपवास एवं पारण विधान",
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "व्रत, उपवास एवं पारण विधान",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "७ वार, २४ एकादशी, नवरात्रि, क्षेत्रीय व्रत, ६ उपवास प्रकार व पारण मंत्र",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // Dynamic Naivedya (Bhog) Arpan Quick Access Card
            item(key = "naivedya_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenNaivedya)
                        .testTag("quick_naivedya_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.tertiary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Restaurant,
                                contentDescription = "नैवेद्य भोग अर्पण",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "नैवेद्य (भोग) अर्पण मंत्र",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "देवता व मौसमी फल/भोग चुनें या लिखें — मंत्र, तुलसी नियम व TTS तुरंत अपडेट",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            // Aarti, Dhyan Mantra & Pushpanjali Kosh Quick Access Card
            item(key = "aarti_dhyan_kosh_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenAartiDhyanKosh)
                        .testTag("quick_aarti_dhyan_kosh_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "आरती, ध्यान मंत्र एवं पुष्पांजलि कोष",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "आरती, ध्यान मंत्र एवं पुष्पांजलि कोष",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "१५ देवता व परंपराएँ: गणेश, शिव-एकलिंगनाथ, दुर्गा-पीताम्बरा, राम, विष्णु-कृष्ण, हनुमान, भैरव, सूर्य-तुलसी, सतनाम-कबीर, अन्नपूर्णा, बालाजी, विश्वकर्मा, शनिदेव, खाटू श्याम व पितृ देव",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Vedic & Puranic Raksha Stavan Quick Access Card
            item(key = "raksha_stavan_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenRakshaStavan)
                        .testTag("quick_raksha_stavan_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = "वैदिक एवं पौराणिक रक्षा स्तवन",
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "वैदिक एवं पौराणिक रक्षा स्तवन",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "बाल-रक्षा देवी स्तुति, बालगोपाल रक्षा (भागवत १०.६), वैदिक शांति मंत्र व नृसिंह-हनुमान स्तवन (गीता प्रेस संदर्भ)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // Devalaya & Griha-Mandir Maryada Quick Access Card
            item(key = "devalaya_maryada_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenDevalayaMaryada)
                        .testTag("quick_devalaya_maryada_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.54f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.tertiary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AccountBalance,
                                contentDescription = "देवालय एवं गृह-मंदिर स्थापना की शास्त्रीय मर्यादा",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "देवालय एवं गृह-मंदिर स्थापना की मर्यादा",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "अग्नि, लिंग व मत्स्य पुराण अनुसार ६ स्पष्ट नियम: प्राण-प्रतिष्ठा, विग्रह आकार, ईशान कोण, पंचायतन व कुल-स्थान शुद्धि",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            // Graha Shanti & Katha Guide Quick Access Card
            item(key = "graha_shanti_katha_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenGrahaShantiKatha)
                        .testTag("quick_graha_shanti_katha_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.42f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoStories,
                                contentDescription = "ग्रह शांति एवं कामना अनुसार पौराणिक कथा मार्गदर्शिका",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ग्रह शांति एवं पौराणिक कथा मार्गदर्शिका",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "८ प्रामाणिक कथाएँ व पाठ (सत्यनारायण, भागवत, शिवपुराण, सप्तशती, सुंदरकाण्ड, हरिवंश, आदित्य हृदय, गणेश पुराण) — तालिका व गीता प्रेस संदर्भ",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // Part 1: Nitya Puja Chapter - Grihastha 5 Rinas & Daily Panch Mahayajna
            item(key = "panch_mahayajna_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenPanchMahayajna)
                        .testTag("quick_panch_mahayajna_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.56f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.tertiary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "गृहस्थ के ५ ऋण एवं दैनिक पंच महायज्ञ विधि",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "नित्य पूजा: गृहस्थ के ५ ऋण एवं पंच महायज्ञ विधि",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "मनुस्मृति ३ व शतपथ ब्राह्मण: ५ ऋण, ५ पंच-सूना स्थान एवं ब्रह्म, देव, पितृ, भूत व नृयज्ञ (इंटरैक्टिव चेकलिस्ट व TTS)",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }

            // Part 2: Independent Section - Pitru-Karma, Shraddha, Deepdaan & Pitru-Dosh Guide
            item(key = "pitru_karma_guide_shortcut") {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(onClick = onOpenPitruKarmaGuide)
                        .testTag("quick_pitru_karma_guide_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Balance,
                                contentDescription = "पितृ-कर्म, श्राद्ध, दीपदान एवं पितृ-दोष निवारण संपूर्ण मार्गदर्शिका",
                                tint = MaterialTheme.colorScheme.onSecondary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "पितृ-कर्म, श्राद्ध, दीपदान एवं पितृ-दोष मार्गदर्शिका",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "गरुड़ पुराण, निर्णय सिन्धु व धर्मसिन्धु: मर्यादा, दीपदान नियम, बरसी, मातृ नवमी, सर्वपितृ अमावस्या, नारायण बलि व सात्त्विक निवारण",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // Chapter Filter Chips (hidden when Simple 5-Step mode is active)
            if (pujaMode != PujaMode.SIMPLE_PANCHOPACHARA) {
                item(key = "chapter_filters") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedChapter == null,
                            onClick = { onSelectChapter(null) },
                            label = { Text(ui.allStepsChip) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("filter_all")
                        )
                    PujaChapter.entries.forEach { chapter ->
                        FilterChip(
                            selected = selectedChapter == chapter,
                            onClick = {
                                onSelectChapter(if (selectedChapter == chapter) null else chapter)
                            },
                            label = { Text(chapter.shortTitle) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier.testTag("filter_${chapter.id}")
                        )
                    }
                }
            }
            }

            // Puja Step Cards
            items(filteredSteps, key = { it.id }) { step ->
                val isCompleted = step.id in completedStepIds
                PujaStepListItem(
                    step = step,
                    isCompleted = isCompleted,
                    onClick = { onOpenStep(step.id) },
                    onToggleComplete = { onToggleComplete(step.id) }
                )
            }

            // Mandatory 6-Step Puja Samapan card after Simple 5-Step mode
            if (pujaMode == PujaMode.SIMPLE_PANCHOPACHARA) {
                item(key = "mandatory_samapan_after_simple") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenSandhyaPuja(1) }
                            .testTag("home_mandatory_samapan_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f),
                        border = androidx.compose.foundation.BorderStroke(
                            1.2.dp,
                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(MaterialTheme.colorScheme.tertiary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "अनिवार्य पूजा समापन",
                                    tint = MaterialTheme.colorScheme.onTertiary
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "अनिवार्य पूजा समापन क्रम (६ चरण)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "आत्म-परिक्रमा → क्षमा → सर्व भूत क्षमा → परिवार रक्षा → इंद्र प्रार्थना → फल समर्पण",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun PujaStepListItem(
    step: PujaStep,
    isCompleted: Boolean,
    onClick: () -> Unit,
    onToggleComplete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag("puja_step_card_${step.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCompleted) {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = if (isCompleted) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            } else {
                MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            com.example.ui.components.CharanStepBadge(
                badgeText = step.stepBadge,
                isCompleted = isCompleted
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = step.chapter.shortTitle + " · " + step.ritualTag,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = step.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onToggleComplete,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("toggle_complete_${step.id}")
            ) {
                Icon(
                    imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = if (isCompleted) "चरण पूर्ण" else "चरण अपूर्ण",
                    tint = if (isCompleted) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outline
                    }
                )
            }
        }
    }
}

@Composable
private fun PrimaryModuleGridCard(
    badge: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    tag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 96.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = badge,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
