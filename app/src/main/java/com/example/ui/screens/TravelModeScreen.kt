package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PujaContentRepository
import com.example.model.VahanStep
import com.example.ui.components.CharanStepBadge
import com.example.ui.components.RitualBlocksColumn
import com.example.ui.theme.AuspiciousGreen

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.model.Sampradaya

import com.example.model.UserProfile
import com.example.ui.components.DishashoolPariharCard
import com.example.ui.components.SwarodayaNadiInteractiveCard
import com.example.ui.components.YatraArambhOneTouchSankalpCard
import com.example.ui.components.YatraSurakshaMantrasCard
import com.example.util.PanchangCalculator
import com.example.util.SwarodayaNadiOption

@Composable
fun TravelModeScreen(
    vahanSteps: List<VahanStep>,
    userProfile: UserProfile = UserProfile(),
    sampradaya: Sampradaya = userProfile.sampradaya,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    journeyBlessedVisible: Boolean,
    onToggleSpeakText: (key: String, text: String) -> Unit,
    onBlessJourney: () -> Unit,
    onDismissBlessed: () -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit = {},
    showTransliteration: Boolean = true,
    onToggleSpeakMeaning: ((key: String, text: String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val isPlayingAll = isSpeaking && activeSpeechKey == "vahan_all"
    var selectedModeId by remember(sampradaya) {
        mutableStateOf(
            when (sampradaya) {
                Sampradaya.SIKH_NANAKPANTHI -> "sikh"
                Sampradaya.JAIN_SAMAJ -> "jain"
                else -> "sanatan"
            }
        )
    }
    val todayWeekday = remember { PanchangCalculator.getWeekdayDishashool() }
    var selectedWeekday by remember { mutableStateOf(todayWeekday) }
    var selectedNadi by remember { mutableStateOf(SwarodayaNadiOption.IDA_LEFT) }
    var showOneTouchSankalpBox by remember { mutableStateOf(false) }

    val yatraArambhSankalpText = remember(userProfile, selectedWeekday, selectedNadi) {
        PujaContentRepository.generateYatraArambhSankalp(
            profile = userProfile,
            weekday = selectedWeekday,
            swarodaya = selectedNadi
        )
    }

    val displayedSteps = remember(selectedModeId, vahanSteps) {
        if (selectedModeId == "sanatan") vahanSteps else PujaContentRepository.getVahanStepsForMode(selectedModeId)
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
            // Hero Banner
            item(key = "travel_hero") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(165.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_vahan_raksha),
                                contentDescription = stringResource(R.string.cd_vahan_banner),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Black.copy(alpha = 0.2f),
                                                Color(0xFF330A07).copy(alpha = 0.88f)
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
                                        .testTag("travel_blow_shankh")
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
                                        .testTag("travel_ring_bell")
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
                                    text = "यात्रा / सफर मोड एवं वाहन रक्षा",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFFFFF5E4),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "स्वरोदय नाड़ी जांच, अष्टदिशा योगिनी तालिका एवं वाहन मंत्र",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFFFD8A8)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = "यात्रा रक्षा पाठ विकल्प चुनें:",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    "sanatan" to "पारंपरिक रक्षा मंत्र",
                                    "sikh" to "अरदास एवं चौपाई साहिब",
                                    "jain" to "जैन णमोकार व रक्षा"
                                ).forEach { (modeId, label) ->
                                    FilterChip(
                                        selected = selectedModeId == modeId,
                                        onClick = { selectedModeId = modeId },
                                        label = { Text(label) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier
                                            .heightIn(min = 48.dp)
                                            .testTag("travel_mode_chip_$modeId")
                                    )
                                }
                            }
                            Button(
                                onClick = {
                                    onToggleSpeakText(
                                        "vahan_all",
                                        PujaContentRepository.getFullVahanSpeechTextForSteps(displayedSteps)
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("travel_listen_all_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlayingAll) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isPlayingAll) "पाठ रोकें" else "संपूर्ण यात्रा रक्षा पाठ सुनें",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            // 1. Dishashool & Parihar (with 7-day selector + Vidisha/Yogini rules)
            item(key = "dishashool_card") {
                DishashoolPariharCard(
                    selectedWeekday = selectedWeekday,
                    todayWeekday = todayWeekday,
                    onSelectWeekday = { selectedWeekday = it }
                )
            }

            // 2. Swarodaya Nadi Interactive Check (Left / Right / Sushumna)
            item(key = "swarodaya_card") {
                SwarodayaNadiInteractiveCard(
                    selectedNadi = selectedNadi,
                    onSelectNadi = { selectedNadi = it }
                )
            }

            // 3. One-Touch Yatra Arambh Sankalp (Personalized with UserProfile)
            item(key = "one_touch_sankalp_card") {
                YatraArambhOneTouchSankalpCard(
                    profile = userProfile,
                    selectedWeekday = selectedWeekday,
                    selectedNadi = selectedNadi,
                    isSpeakingSankalp = isSpeaking && activeSpeechKey == "yatra_arambh_sankalp",
                    sankalpText = yatraArambhSankalpText,
                    sankalpExpanded = showOneTouchSankalpBox,
                    onOneTouchSankalp = {
                        showOneTouchSankalpBox = true
                        onBlessJourney()
                        onToggleSpeakText("yatra_arambh_sankalp", yatraArambhSankalpText)
                    }
                )
            }

            // 4. Complete Yatra Suraksha Mantras (with simple Hindi meaning & Scripture proof)
            item(key = "yatra_suraksha_mantras") {
                YatraSurakshaMantrasCard(
                    profile = userProfile,
                    fontScale = fontScale,
                    isSpeaking = isSpeaking,
                    activeSpeechKey = activeSpeechKey,
                    onToggleSpeakText = onToggleSpeakText
                )
            }

            // Yogini & Bhairava Table Card (Direction Raksha)
            item(key = "yogini_table_card") {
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
                            text = "अष्टदिशा योगिनी (अष्टमातृका) एवं अष्टभैरव वास तालिका",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "• पूर्व: ब्राह्मी योगिनी · असितांग भैरव\n• आग्नेय: माहेश्वरी योगिनी · रुरु भैरव\n• दक्षिण: कौमारी योगिनी · चण्ड भैरव\n• नैऋत्य: वाराही योगिनी · क्रोध भैरव\n• पश्चिम: वैष्णवी योगिनी · उन्मत्त भैरव\n• वायव्य: इंद्राणी योगिनी · कपाल भैरव\n• उत्तर: चामुण्डा योगिनी · भीषण भैरव\n• ईशान: महालक्ष्मी योगिनी · संहार भैरव\n(संदर्भ: रुद्रयामल तंत्र एवं मुहूर्तचिंतामणि)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Vahan / Ardas / Raksha Steps
            items(displayedSteps, key = { it.id }) { step ->
                val isStepSpeaking = isSpeaking && activeSpeechKey == step.id
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CharanStepBadge(badgeText = step.stepBadge, isCompleted = journeyBlessedVisible)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = step.subtitle, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                Text(text = step.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Bold)
                            }
                            FilledTonalIconButton(
                                onClick = { onToggleSpeakText(step.id, step.speechText) },
                                modifier = Modifier.size(48.dp).testTag("vahan_speak_${step.id}")
                            ) {
                                Icon(imageVector = if (isStepSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp, contentDescription = null)
                            }
                        }
                        RitualBlocksColumn(
                            blocks = step.blocks,
                            fontScale = fontScale,
                            appLanguage = userProfile.appLanguage,
                            showTransliteration = showTransliteration,
                            onToggleSpeakMeaning = onToggleSpeakMeaning
                        )
                    }
                }
            }

            // Journey Blessed Section
            item(key = "bless_section") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (journeyBlessedVisible) {
                        Surface(
                            modifier = Modifier.fillMaxWidth().testTag("travel_blessed_banner"),
                            shape = RoundedCornerShape(18.dp),
                            color = AuspiciousGreen.copy(alpha = 0.14f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, AuspiciousGreen.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.CheckCircle, contentDescription = null, tint = AuspiciousGreen)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = "शुभ यात्रा एवं व्यवसाय मंगल कामना!", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(
                                        text = when (selectedModeId) {
                                            "sikh" -> "वाहेगुरु जी का खालसा, वाहेगुरु जी की फतेह! दस गुरु साहिबान व चौपाई साहिब जी की रक्षा सदा अंग-संग है।"
                                            "jain" -> "जय जिनेन्द्र! २४ तीर्थंकर भगवान, श्री नाकोड़ा भैरव व श्री घण्टाकर्ण महावीर जी की मंगल रक्षा सदा साथ है।"
                                            else -> "श्री एकलिंगनाथ, बाणमाता, कालभैरव एवं पितृ आशीर्वाद सदा साथ हैं।"
                                        },
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = { if (journeyBlessedVisible) onDismissBlessed() else onBlessJourney() },
                        modifier = Modifier.fillMaxWidth().height(54.dp).testTag("travel_bless_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                    ) {
                        Icon(imageVector = Icons.Filled.Verified, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (journeyBlessedVisible) "पुनः यात्रा संकल्प दोहराएं" else "शुभ यात्रा संकल्प पूर्ण", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
