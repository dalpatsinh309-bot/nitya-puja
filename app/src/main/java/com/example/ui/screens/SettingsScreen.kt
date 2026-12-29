package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.VolumeUp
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
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.SacredAudioSynth
import com.example.model.AppLanguage
import com.example.model.Sampradaya
import com.example.model.ThemeMode
import com.example.model.UserPreferences
import com.example.model.toDevanagariDigits
import com.example.ui.components.ScheduledLanguagePickerField
import com.example.ui.components.ShlokaBlockCard
import com.example.ui.theme.culturalPaletteFamily
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    preferences: UserPreferences,
    appLanguage: AppLanguage = AppLanguage.HINDI,
    isTestingVoice: Boolean,
    mediaVolumePercent: Int = 100,
    onSetAppLanguage: (AppLanguage) -> Unit = {},
    onSetFontScale: (Float) -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetSpeechRate: (Float) -> Unit,
    onSetClearLoudVoiceEnabled: (Boolean) -> Unit = {},
    onTestVoice: () -> Unit,
    onSetHapticsEnabled: (Boolean) -> Unit,
    onSetChimeEnabled: (Boolean) -> Unit,
    onSetKeepScreenOn: (Boolean) -> Unit,
    onSetManasPujaMode: (Boolean) -> Unit = {},
    onTestChime: () -> Unit,
    onTestShankh: () -> Unit = {},
    onMaximizeMediaVolume: () -> Unit = {},
    onRefreshMediaVolume: () -> Unit = {},
    onOpenPrivacyPolicy: () -> Unit = {},
    sampradaya: Sampradaya = Sampradaya.SMARTA_SHANKAR,
    onExportBackupJson: () -> String = { "{}" },
    onImportBackupJson: (String, (Result<String>) -> Unit) -> Unit = { _, cb -> cb(Result.failure(Exception("Unavailable"))) },
    onReopenOnboarding: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var backupStatusMessage by remember { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            runCatching {
                val json = onExportBackupJson()
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(json.toByteArray(Charsets.UTF_8))
                }
            }.onSuccess {
                backupStatusMessage = "प्रोफ़ाइल बैकअप फ़ाइल सुरक्षित रूप से सहेज दी गई है।"
            }.onFailure { err ->
                backupStatusMessage = "बैकअप सहेजने में त्रुटि: ${err.localizedMessage ?: "अज्ञात त्रुटि"}"
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                    ?: error("फ़ाइल पढ़ी नहीं जा सकी।")
            }.onSuccess { rawJson ->
                onImportBackupJson(rawJson) { result ->
                    backupStatusMessage = result.getOrElse { err ->
                        "इंपोर्ट त्रुटि: ${err.localizedMessage ?: "अमान्य JSON फ़ाइल"}"
                    }
                }
            }.onFailure { err ->
                backupStatusMessage = "फ़ाइल खोलने में त्रुटि: ${err.localizedMessage ?: "अज्ञात त्रुटि"}"
            }
        }
    }

    LaunchedEffect(Unit) {
        onRefreshMediaVolume()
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "settings_title") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.settings_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "प्रातः पूजा, भाषा, स्वर गति एवं ऑफ़लाइन प्राथमिकताएँ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Language Selection Card
            item(key = "lang_card") {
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.Language, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = "भारतीय भाषा एवं निर्देश चयन",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        ScheduledLanguagePickerField(
                            selectedLanguage = appLanguage,
                            onSelectLanguage = onSetAppLanguage
                        )
                    }
                }
            }

            // Font Size + Live Shloka Preview
            item(key = "font_size_card") {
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.FormatSize,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "${stringResource(R.string.settings_font_size)} (${(preferences.fontScale * 100).roundToInt()}%)",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Slider(
                            value = preferences.fontScale,
                            onValueChange = onSetFontScale,
                            valueRange = 0.85f..1.55f,
                            steps = 6,
                            modifier = Modifier.testTag("settings_font_slider")
                        )

                        ShlokaBlockCard(
                            label = "पूर्वावलोकन",
                            lines = listOf(
                                "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।",
                                "शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥"
                            ),
                            fontScale = preferences.fontScale
                        )
                    }
                }
            }

            // Theme Mode
            item(key = "theme_card") {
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Palette,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = stringResource(R.string.settings_theme_mode),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Text(
                            text = "सक्रिय सांस्कृतिक रंग थीम: ${sampradaya.culturalPaletteFamily().labelHindi}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ThemeMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = preferences.themeMode == mode,
                                    onClick = { onSetThemeMode(mode) },
                                    label = { Text(mode.labelDevanagari) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("theme_${mode.name}")
                                )
                            }
                        }
                    }
                }
            }

            // Voice Speech Rate, Loud/Clear Boost & Bell/Shankh Audio Controls
            item(key = "speech_card") {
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.RecordVoiceOver,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${stringResource(R.string.settings_speech_rate)} (${String.format("%.2fx", preferences.speechRate)})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "प्राकृतिक संस्कृत/हिंदी स्वर (hi-IN / sa-IN) · गंभीर शांत पिच (0.94) · शुद्ध विसर्ग एवं विराम लय",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Speed preset chips (Slow / Calm / Normal)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            SacredAudioSynth.speechSpeedPresets.forEach { preset ->
                                val selected = SacredAudioSynth.isPresetSelected(preferences.speechRate, preset.rate)
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSetSpeechRate(preset.rate) },
                                    label = { Text(preset.label, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .testTag("settings_speed_${preset.id}")
                                )
                            }
                        }

                        Slider(
                            value = preferences.speechRate,
                            onValueChange = onSetSpeechRate,
                            valueRange = 0.6f..1.3f,
                            steps = 6,
                            modifier = Modifier.testTag("settings_speech_slider")
                        )

                        // Loud / Clear Voice Boost Switch
                        SettingsSwitchRow(
                            title = stringResource(R.string.audio_clear_loud_voice),
                            subtitle = "मंत्र उच्चारण, घंटी एवं शंख को स्पष्टता व पूर्ण गूंज (Loudness Boost) के साथ बजाएं",
                            checked = preferences.clearLoudVoiceEnabled,
                            onCheckedChange = onSetClearLoudVoiceEnabled,
                            tag = "switch_clear_loud_voice"
                        )

                        // Device Media Volume helper status bar
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = if (mediaVolumePercent < 80) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.GraphicEq,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "डिवाइस मीडिया वॉल्यूम: ${mediaVolumePercent.toDevanagariDigits()}%",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )
                                if (mediaVolumePercent < 100) {
                                    TextButton(
                                        onClick = onMaximizeMediaVolume,
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("settings_max_media_volume")
                                    ) {
                                        Text("१००% करें", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }

                        // Voice + Temple Bell + Shankh test buttons
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = onTestVoice,
                                modifier = Modifier
                                    .weight(1.35f)
                                    .height(48.dp)
                                    .testTag("settings_test_voice"),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 10.dp)
                            ) {
                                Icon(
                                    imageVector = if (isTestingVoice) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isTestingVoice) "रोकें" else "उच्चारण सुनें",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            OutlinedButton(
                                onClick = onTestChime,
                                modifier = Modifier
                                    .weight(0.95f)
                                    .height(48.dp)
                                    .testTag("settings_test_chime"),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.NotificationsActive,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = stringResource(R.string.reader_ring_bell),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            OutlinedButton(
                                onClick = onTestShankh,
                                modifier = Modifier
                                    .weight(0.95f)
                                    .height(48.dp)
                                    .testTag("settings_test_shankh"),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Air,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = stringResource(R.string.reader_blow_shankh),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            // Ritual Preferences Toggles
            item(key = "toggles_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        SettingsSwitchRow(
                            title = stringResource(R.string.settings_haptics),
                            subtitle = "प्रत्येक जप मनके एवं १०८ पूर्ण होने पर हल्का स्पर्श कंपन",
                            checked = preferences.hapticsEnabled,
                            onCheckedChange = onSetHapticsEnabled,
                            tag = "switch_haptics"
                        )
                        SettingsSwitchRow(
                            title = stringResource(R.string.settings_chime),
                            subtitle = "पूजा चरण या १०८ माला पूर्ण होने पर मधुर घंटी ध्वनि",
                            checked = preferences.chimeEnabled,
                            onCheckedChange = onSetChimeEnabled,
                            tag = "switch_chime"
                        )
                        SettingsSwitchRow(
                            title = stringResource(R.string.settings_keep_screen_on),
                            subtitle = "पूजा पाठ के समय स्क्रीन स्वतः बंद न हो",
                            checked = preferences.keepScreenOn,
                            onCheckedChange = onSetKeepScreenOn,
                            tag = "switch_keep_screen"
                        )
                        SettingsSwitchRow(
                            title = "सूतक / अशौच मानस पूजा मोड",
                            subtitle = "ऑन होने पर केवल मानसिक स्मरण एवं श्लोक पाठ का निर्देश दिखता है",
                            checked = preferences.isManasPujaMode,
                            onCheckedChange = onSetManasPujaMode,
                            tag = "switch_settings_manas"
                        )
                    }
                }
            }

            // Offline & Authenticity Statement Card
            item(key = "authenticity_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "100% ऑफ़लाइन-प्रथम (Offline-First) एवं शास्त्रीय प्रामाणिकता",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "यह ऐप बिना इंटरनेट (Zero Internet Permission) के 100% ऑफ़लाइन संचालित होता है। इसके सभी १७ चरण, परिशिष्ट, श्लोक व संधि-विच्छेद, पंचांग गणना, जप माला, बाल संस्कार प्रगति तथा आपका संपूर्ण प्रोफ़ाइल डेटा सीधे आपके डिवाइस के स्थानीय डेटाबेस (DataStore) में सुरक्षित रहता है।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Privacy Policy Entry Card
            item(key = "privacy_policy_card") {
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
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "गोपनीयता नीति (Privacy Policy)",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "प्रभावी तिथि: दिसंबर २०२६ • 100% स्थानीय स्टोरेज एवं डेटा नियंत्रण",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        OutlinedButton(
                            onClick = onOpenPrivacyPolicy,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("settings_open_privacy_policy"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Shield,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("गोपनीयता नीति पढ़ें व डेटा प्रबंधित करें")
                        }
                    }
                }
            }

            // Local JSON Profile Backup / Restore Card
            item(key = "json_backup_card") {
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
                            text = "स्थानीय बैकअप एवं पुनर्स्थापना (JSON Backup / Restore)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "अपनी प्रोफ़ाइल, गोत्र, ७-पीढ़ी वंशावली, तिथि स्मरण व साधना तिथियों को अपने डिवाइस में JSON फ़ाइल के रूप में सुरक्षित रखें।",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { exportLauncher.launch("nitya_puja_backup.json") },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("settings_export_json_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("एक्सपोर्ट (JSON)", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            OutlinedButton(
                                onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("settings_import_json_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("इंपोर्ट (JSON)", maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        backupStatusMessage?.let { msg ->
                            Text(
                                text = msg,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Medium
                            )
                        }
                        OutlinedButton(
                            onClick = onReopenOnboarding,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("settings_reopen_onboarding_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.RestartAlt, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("प्रारंभिक सेटअप विज़ार्ड फिर खोलें")
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(tag)
        )
    }
}
