package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ClipboardManager
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.SacredAudioSynth
import com.example.data.NavratriSadhanaDatabase
import com.example.data.RegionalFestivalsDatabase
import com.example.model.PujaStep
import com.example.model.UserProfile
import com.example.ui.components.AnimatedAartiDiyaBanner
import com.example.ui.components.ManasPujaBanner
import com.example.ui.components.RitualBlocksColumn
import com.example.ui.components.TilakPreviewStrip
import com.example.util.LocalizedUiStrings
import com.example.util.PanchangCalculator
import com.example.util.TransliterationScript

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PujaReaderScreen(
    step: PujaStep,
    stepIndex: Int,
    totalSteps: Int,
    fontScale: Float,
    speechRate: Float = SacredAudioSynth.DEFAULT_SPEECH_RATE,
    clearLoudVoiceEnabled: Boolean = true,
    japaCount: Int,
    completedMalasToday: Int,
    hapticsEnabled: Boolean,
    isSpeakingThisStep: Boolean,
    isManasPujaMode: Boolean = false,
    userProfile: UserProfile,
    panchangOverrides: Map<String, String>,
    onUpdateOverride: (String, String) -> Unit,
    onClearOverrides: () -> Unit,
    onBack: () -> Unit,
    onPrevStep: () -> Unit,
    onCompleteAndNext: () -> Unit,
    onToggleSpeak: () -> Unit,
    onSetSpeechRate: (Float) -> Unit = {},
    onSetClearLoudVoiceEnabled: (Boolean) -> Unit = {},
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit = {},
    onAdjustFontScale: (Float) -> Unit,
    onIncrementJapa: () -> Boolean,
    onResetJapa: () -> Unit,
    showTransliteration: Boolean = true,
    onSetShowTransliteration: (Boolean) -> Unit = {},
    onToggleSpeakMeaning: (key: String, text: String) -> Unit = { _, _ -> },
    isSpeakingSankalp: Boolean = false,
    onToggleSpeakSankalp: ((String) -> Unit)? = null,
    activeFestivalId: String = "",
    activeNavratriDeviId: String = "",
    onOpenSandhyaPuja: (Int) -> Unit = {},
    onOpenAartiDhyanKosh: () -> Unit = {},
    onOpenPanchMahayajna: () -> Unit = {},
    isSpeakingAny: Boolean = false,
    activeSpeechKey: String? = null,
    onToggleSpeakDynamicText: (String, String) -> Unit = { _, _ -> }
) {
    val ui = remember(userProfile.appLanguage) {
        LocalizedUiStrings.forLanguage(userProfile.appLanguage)
    }
    val listState = rememberLazyListState()
    var showPanchangEditDialog by remember { mutableStateOf(false) }
    var timeBucket by remember {
        androidx.compose.runtime.mutableLongStateOf(System.currentTimeMillis() / 300_000L)
    }

    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(60_000L)
            val nextBucket = System.currentTimeMillis() / 300_000L
            if (nextBucket != timeBucket) {
                timeBucket = nextBucket
            }
        }
    }

    val currentCal = remember(timeBucket) {
        java.util.Calendar.getInstance(PanchangCalculator.istTimeZone).apply {
            timeInMillis = timeBucket * 300_000L
        }
    }
    val todayPanchang = remember(userProfile.state, userProfile.city, panchangOverrides, timeBucket) {
        PanchangCalculator.getTodayPanchang(panchangOverrides, currentCal, userProfile)
    }
    val activeFestival = remember(activeFestivalId) {
        RegionalFestivalsDatabase.findById(activeFestivalId)
    }
    val activeNavratriDevi = remember(activeNavratriDeviId) {
        NavratriSadhanaDatabase.findDeviById(activeNavratriDeviId)
    }
    val satvikSankalpText = remember(userProfile, panchangOverrides, timeBucket, activeFestival, activeNavratriDevi) {
        PanchangCalculator.generateSatvikSankalpMantra(
            profile = userProfile,
            overrides = panchangOverrides,
            calendar = currentCal,
            selectedFestival = activeFestival,
            selectedNavratriDevi = activeNavratriDevi
        )
    }
    val clipboardManager: ClipboardManager = LocalClipboardManager.current

    if (showPanchangEditDialog) {
        PanchangEditDialog(
            panchang = todayPanchang,
            onDismiss = { showPanchangEditDialog = false },
            onSave = onUpdateOverride,
            onReset = onClearOverrides
        )
    }

    LaunchedEffect(step.id) {
        listState.scrollToItem(0)
    }

    Scaffold(
        contentWindowInsets = WindowInsets.statusBars,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "चरण ${step.stepBadge} · ${step.ritualTag}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = step.chapter.title,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { onAdjustFontScale((fontScale - 0.1f).coerceAtLeast(0.85f)) },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("reader_font_decrease")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.TextDecrease,
                            contentDescription = "अक्षर छोटा करें"
                        )
                    }
                    IconButton(
                        onClick = { onAdjustFontScale((fontScale + 0.1f).coerceAtMost(1.55f)) },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("reader_font_increase")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.TextIncrease,
                            contentDescription = "अक्षर बड़ा करें"
                        )
                    }
                    IconButton(
                        onClick = onRingBell,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("reader_ring_bell")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.NotificationsActive,
                            contentDescription = stringResource(R.string.reader_ring_bell),
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                    FilledTonalIconButton(
                        onClick = onToggleSpeak,
                        modifier = Modifier
                            .padding(end = 6.dp)
                            .size(48.dp)
                            .testTag("reader_tts_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeakingThisStep) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                            contentDescription = if (isSpeakingThisStep) {
                                ui.stopAudioLabel
                            } else {
                                ui.listenShlokaLabel
                            }
                        )
                    }
                }
            )
        },
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 4.dp
            ) {
                Column(modifier = Modifier.navigationBarsPadding()) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onPrevStep,
                            enabled = stepIndex > 0,
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("reader_prev_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(ui.prevStepLabel, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Button(
                            onClick = onCompleteAndNext,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("reader_next_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            val isLast = stepIndex >= totalSteps - 1
                            Text(
                                text = if (isLast) {
                                    ui.finishPujaLabel
                                } else {
                                    ui.completeNextLabel
                                },
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = if (isLast) Icons.Filled.Check else Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                userScrollEnabled = true,
                contentPadding = PaddingValues(start = 16.dp, top = 18.dp, end = 16.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item(key = "reader_mangalacharan_banner") {
                    com.example.ui.components.MangalacharanBanner(compact = true)
                }

                item(key = "step_header") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "[ ${step.stepBadge}वाँ चरण ]",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = step.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Compact Audio, Loud/Clear Boost, Speed, Bell & Shankh Control Strip
                item(key = "reader_audio_controls") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("reader_audio_controls_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                FilterChip(
                                    selected = clearLoudVoiceEnabled,
                                    onClick = { onSetClearLoudVoiceEnabled(!clearLoudVoiceEnabled) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Filled.GraphicEq,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(R.string.audio_clear_loud_voice),
                                            maxLines = 1
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("reader_loud_voice_toggle")
                                )
                                if (userProfile.appLanguage.transliterationScript != TransliterationScript.DEVANAGARI) {
                                    FilterChip(
                                        selected = showTransliteration,
                                        onClick = { onSetShowTransliteration(!showTransliteration) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Filled.Translate,
                                                contentDescription = null,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = userProfile.appLanguage.shortChipLabel,
                                                maxLines = 1
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("reader_transliteration_toggle")
                                    )
                                }
                                OutlinedButton(
                                    onClick = onRingBell,
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("reader_inline_bell_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.NotificationsActive,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(stringResource(R.string.reader_ring_bell), maxLines = 1)
                                }
                                OutlinedButton(
                                    onClick = onBlowShankh,
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("reader_inline_shankh_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Air,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(stringResource(R.string.reader_blow_shankh), maxLines = 1)
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "गति:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold
                                )
                                SacredAudioSynth.speechSpeedPresets.forEach { preset ->
                                    val selected = SacredAudioSynth.isPresetSelected(speechRate, preset.rate)
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onSetSpeechRate(preset.rate) },
                                        label = { Text(preset.label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("reader_speed_${preset.id}")
                                    )
                                }
                            }
                        }
                    }
                }

                if (isManasPujaMode) {
                    item(key = "reader_manas_banner") {
                        ManasPujaBanner(isManasPujaMode = true)
                    }
                }

                if (step.id == "charan_4_tilak_deep") {
                    item(key = "charan_4_tilak_preview") {
                        TilakPreviewStrip(
                            tilakStyle = userProfile.activeTilakStyle,
                            sampradayaLabel = userProfile.sampradaya.label
                        )
                    }
                }

                if (step.hasAartiFlame) {
                    item(key = "aarti_flame_banner") {
                        AnimatedAartiDiyaBanner(
                            onRingBell = onRingBell,
                            onBlowShankh = onBlowShankh
                        )
                    }
                }

                item(key = "ritual_blocks") {
                    RitualBlocksColumn(
                        blocks = step.blocks,
                        fontScale = fontScale,
                        japaCount = japaCount,
                        completedMalasToday = completedMalasToday,
                        hapticsEnabled = hapticsEnabled,
                        onIncrementJapa = onIncrementJapa,
                        onResetJapa = onResetJapa,
                        appLanguage = userProfile.appLanguage,
                        showTransliteration = showTransliteration,
                        onToggleSpeakMeaning = onToggleSpeakMeaning
                    )
                }

                // Dedicated live Sankalp card for Charan 4 (Tilak, Deep & Daily Sankalp)
                // Positioned DIRECTLY BELOW Deepak Prajwalana as requested!
                if (step.id == "charan_4_tilak_deep") {
                    item(key = "sankalp_live_card") {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)),
                            border = androidx.compose.foundation.BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        modifier = Modifier.weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                        Text(
                                            text = "आज का दैनिक संकल्प मंत्र (Live Auto-Updated)",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    OutlinedButton(
                                        onClick = { showPanchangEditDialog = true },
                                        shape = RoundedCornerShape(10.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("reader_panchang_edit_button")
                                    ) {
                                        Icon(imageVector = Icons.Filled.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("पंचांग संपादित करें")
                                    }
                                }

                                Text(
                                    text = satvikSankalpText,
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
                                        onClick = { clipboardManager.setText(AnnotatedString(satvikSankalpText)) },
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = null)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("कॉपी करें")
                                    }
                                    val sankalpSpeaking = if (onToggleSpeakSankalp != null) isSpeakingSankalp else isSpeakingThisStep
                                    Button(
                                        onClick = {
                                            if (onToggleSpeakSankalp != null) {
                                                onToggleSpeakSankalp(satvikSankalpText)
                                            } else {
                                                onToggleSpeak()
                                            }
                                        },
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("reader_sankalp_listen_button"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(imageVector = if (sankalpSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp, contentDescription = null)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(if (sankalpSpeaking) "रोकें" else "संकल्प सुनें")
                                    }
                                }
                            }
                        }
                    }
                }

                if (step.id == "charan_13_naivedya") {
                    item(key = "reader_dynamic_naivedya_card") {
                        com.example.ui.components.DynamicNaivedyaCard(
                            profile = userProfile,
                            fontScale = fontScale,
                            isSpeaking = isSpeakingAny,
                            activeSpeechKey = activeSpeechKey,
                            onToggleSpeak = onToggleSpeakDynamicText,
                            onRingBell = onRingBell
                        )
                    }
                }

                if (step.id == "charan_15_aarti") {
                    item(key = "reader_aarti_jal_bhraman_card") {
                        com.example.ui.components.AartiJalBhramanCard(
                            profile = userProfile,
                            fontScale = fontScale,
                            isSpeaking = isSpeakingAny,
                            activeSpeechKey = activeSpeechKey,
                            onToggleSpeak = onToggleSpeakDynamicText,
                            onRingBell = onRingBell,
                            onBlowShankh = onBlowShankh
                        )
                    }

                    item(key = "reader_aarti_dhyan_kosh_link") {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reader_aarti_dhyan_kosh_card"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                            )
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
                                        imageVector = Icons.Filled.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        text = "आरती, ध्यान मंत्र एवं पुष्पांजलि कोष",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                                Text(
                                    text = "प्रमुख १५ देवताओं एवं परंपराओं के संपूर्ण ध्यान श्लोक, मूल मंत्र, संपूर्ण आरती व मंत्रपुष्पांजलि (हिंदी अर्थ व TTS सहित) पढ़ने के लिए खोलें।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Button(
                                    onClick = onOpenAartiDhyanKosh,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("reader_open_aarti_dhyan_kosh_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text(
                                        text = "संपूर्ण आरती एवं पुष्पांजलि कोष खोलें",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                if (step.id == "charan_15_aarti" || step.id == "charan_17_kshama" || step.id == "parishishta_2_tulasi_pitri_deepdan") {
                    item(key = "reader_mandatory_samapan_card") {
                        val isParishishtaSandhya = step.id == "parishishta_2_tulasi_pitri_deepdan"
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reader_mandatory_samapan_card"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.2.dp,
                                MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = if (isParishishtaSandhya) {
                                        "संध्या पूजा एवं अनिवार्य ६-चरणीय समापन क्रम"
                                    } else {
                                        "अनिवार्य पूजा समापन क्रम (६ चरण)"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "प्रत्येक छोटी व बड़ी पूजा के अंत में आत्म-परिक्रमा, क्षमा याचना, सर्व भूत क्षमा, परिवार रक्षा, इंद्र देव प्रार्थना एवं अंतिम फल समर्पण (गुरु/इष्ट/कुलदेव/पितृ) अनिवार्य रूप से पूर्ण करें।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Button(
                                    onClick = { onOpenSandhyaPuja(if (isParishishtaSandhya) 0 else 1) },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("reader_open_samapan_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text(
                                        text = if (isParishishtaSandhya) {
                                            "इंटरैक्टिव संध्या पूजा व समापन खोलें (TTS)"
                                        } else {
                                            "६-चरणीय अनिवार्य पूजा समापन खोलें (TTS)"
                                        },
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                if (step.id == "charan_17_kshama") {
                    item(key = "reader_panch_mahayajna_card") {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("reader_panch_mahayajna_card"),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.52f)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.2.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "नित्य पूजा अध्याय: गृहस्थ के ५ ऋण एवं दैनिक पंच महायज्ञ",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "मनुस्मृति अध्याय ३ एवं शतपथ ब्राह्मण अनुसार ५ ऋण, ५ पंच-सूना स्थान एवं प्रतिदिन के ५ महायज्ञ (ब्रह्म, देव, पितृ, भूत व नृयज्ञ) का संपूर्ण विधान पढ़ें।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Button(
                                    onClick = onOpenPanchMahayajna,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("reader_open_panch_mahayajna_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text(
                                        text = "पंच महायज्ञ विधि खोलें",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
