package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.ScripturalReferenceResolver
import com.example.model.AppLanguage
import com.example.model.RitualBlock
import com.example.model.toDevanagariDigits
import com.example.ui.theme.TempleGoldBright
import com.example.ui.theme.instructionTextStyle
import com.example.ui.theme.mantraTextStyle
import com.example.ui.theme.shlokaTextStyle
import com.example.util.DevanagariTransliterator
import com.example.util.LocalizedUiStrings
import com.example.util.TransliterationScript

@Composable
fun RitualBlocksColumn(
    blocks: List<RitualBlock>,
    fontScale: Float,
    japaCount: Int = 0,
    completedMalasToday: Int = 0,
    hapticsEnabled: Boolean = true,
    onIncrementJapa: () -> Boolean = { false },
    onResetJapa: () -> Unit = {},
    appLanguage: AppLanguage = AppLanguage.HINDI,
    showTransliteration: Boolean = true,
    onToggleSpeakMeaning: ((key: String, text: String) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        blocks.forEachIndexed { idx, block ->
            when (block) {
                is RitualBlock.Instruction -> InstructionBlockView(block.text, fontScale)
                is RitualBlock.Shloka -> ShlokaBlockCard(
                    lines = block.lines,
                    label = block.label,
                    fontScale = fontScale,
                    sandhiVichchhed = block.sandhiVichchhed,
                    simpleMeaning = block.simpleMeaning,
                    appLanguage = appLanguage,
                    showTransliteration = showTransliteration,
                    meaningSpeakKey = "meaning_${idx}_${block.lines.firstOrNull()?.take(12).orEmpty()}",
                    onToggleSpeakMeaning = onToggleSpeakMeaning
                )
                is RitualBlock.Mantra -> MantraBlockCard(block.text, fontScale, appLanguage)
                is RitualBlock.Note -> NoteBlockCard(block.text, fontScale)
                is RitualBlock.SubSection -> SubSectionCard(
                    subSection = block,
                    fontScale = fontScale,
                    japaCount = japaCount,
                    completedMalasToday = completedMalasToday,
                    hapticsEnabled = hapticsEnabled,
                    onIncrementJapa = onIncrementJapa,
                    onResetJapa = onResetJapa
                )
                is RitualBlock.JapaCounterEmbed -> EmbeddedJapaCard(
                    japaCount = japaCount,
                    completedMalasToday = completedMalasToday,
                    hapticsEnabled = hapticsEnabled,
                    onIncrementJapa = onIncrementJapa,
                    onResetJapa = onResetJapa
                )
                is RitualBlock.PranayamaTimerEmbed -> EmbeddedPranayamaCard(
                    fontScale = fontScale,
                    hapticsEnabled = hapticsEnabled
                )
            }
        }
    }
}

@Composable
fun InstructionBlockView(text: String, fontScale: Float) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = Icons.Filled.Spa,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(top = 4.dp)
                .size(18.dp)
        )
        Text(
            text = text,
            style = instructionTextStyle(fontScale),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ShlokaBlockCard(
    lines: List<String>,
    label: String?,
    fontScale: Float,
    sandhiVichchhed: String? = null,
    simpleMeaning: String? = null,
    appLanguage: AppLanguage = AppLanguage.HINDI,
    showTransliteration: Boolean = true,
    meaningSpeakKey: String = "shloka_meaning",
    onToggleSpeakMeaning: ((key: String, text: String) -> Unit)? = null
) {
    var expandedMeaning by remember { mutableStateOf(false) }
    val hasBreakdown = !sandhiVichchhed.isNullOrBlank() || !simpleMeaning.isNullOrBlank()
    val ui = remember(appLanguage) { LocalizedUiStrings.forLanguage(appLanguage) }
    val originalDevanagari = remember(lines) { lines.joinToString("\n") }
    val needsRegionalScript = showTransliteration &&
        appLanguage.transliterationScript != TransliterationScript.DEVANAGARI
    val transliterated = remember(originalDevanagari, appLanguage.transliterationScript, needsRegionalScript) {
        if (needsRegionalScript) {
            DevanagariTransliterator.transliterate(originalDevanagari, appLanguage.transliterationScript)
        } else {
            ""
        }
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp,
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
        )
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(28.dp)
                    .align(Alignment.CenterVertically)
                    .padding(vertical = 2.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        ),
                        shape = RoundedCornerShape(2.dp)
                    )
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = originalDevanagari,
                    style = shlokaTextStyle(fontScale),
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (needsRegionalScript && transliterated.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.35f),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 0.75.dp,
                            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("shloka_transliteration_block")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${ui.transliterationHeader} (${appLanguage.transliterationScript.labelHindi})",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = transliterated,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                val resolvedReference = remember(originalDevanagari, label) {
                    ScripturalReferenceResolver.resolve(originalDevanagari, label)
                }
                ScripturalReferenceBadge(reference = resolvedReference)

                if (hasBreakdown) {
                    TextButton(
                        onClick = { expandedMeaning = !expandedMeaning },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("toggle_shloka_meaning")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (expandedMeaning) ui.hideMeaningLabel else ui.showMeaningLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = if (expandedMeaning) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    AnimatedVisibility(
                        visible = expandedMeaning,
                        enter = fadeIn() + expandVertically(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                            border = androidx.compose.foundation.BorderStroke(
                                0.75.dp,
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (!sandhiVichchhed.isNullOrBlank()) {
                                    Text(
                                        text = "संधि-विच्छेद: $sandhiVichchhed",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                if (!simpleMeaning.isNullOrBlank()) {
                                    Text(
                                        text = "${ui.meaningLabel}: $simpleMeaning",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (onToggleSpeakMeaning != null) {
                                        TextButton(
                                            onClick = { onToggleSpeakMeaning(meaningSpeakKey, simpleMeaning) },
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                            modifier = Modifier
                                                .heightIn(min = 48.dp)
                                                .testTag("listen_shloka_meaning")
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.VolumeUp,
                                                contentDescription = ui.listenMeaningLabel,
                                                modifier = Modifier.size(18.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "${ui.listenMeaningLabel} (${appLanguage.shortChipLabel})",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.primary
                                            )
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
}

@Composable
fun MantraBlockCard(
    text: String,
    fontScale: Float,
    appLanguage: AppLanguage = AppLanguage.HINDI
) {
    val ui = remember(appLanguage) { LocalizedUiStrings.forLanguage(appLanguage) }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = ui.mantraHeader,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Text(
                text = text,
                style = mantraTextStyle(fontScale),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            val mantraReference = remember(text) {
                ScripturalReferenceResolver.resolve(text)
            }
            ScripturalReferenceBadge(reference = mantraReference)
        }
    }
}

@Composable
fun ScripturalReferenceBadge(
    reference: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.testTag("scriptural_reference_badge"),
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.62f),
        border = androidx.compose.foundation.BorderStroke(
            width = 0.5.dp,
            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.38f)
        )
    ) {
        Text(
            text = "📖 संदर्भ: $reference",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun NoteBlockCard(text: String, fontScale: Float) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(18.dp)
            )
            Text(
                text = text,
                style = instructionTextStyle(fontScale),
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
fun SubSectionCard(
    subSection: RitualBlock.SubSection,
    fontScale: Float,
    japaCount: Int,
    completedMalasToday: Int,
    hapticsEnabled: Boolean,
    onIncrementJapa: () -> Boolean,
    onResetJapa: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = subSection.numberDevanagari,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = subSection.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
            }
            RitualBlocksColumn(
                blocks = subSection.blocks,
                fontScale = fontScale,
                japaCount = japaCount,
                completedMalasToday = completedMalasToday,
                hapticsEnabled = hapticsEnabled,
                onIncrementJapa = onIncrementJapa,
                onResetJapa = onResetJapa
            )
        }
    }
}

@Composable
fun EmbeddedJapaCard(
    japaCount: Int,
    completedMalasToday: Int,
    hapticsEnabled: Boolean,
    onIncrementJapa: () -> Boolean,
    onResetJapa: () -> Unit
) {
    val haptics = LocalHapticFeedback.current
    val progress = (japaCount.coerceIn(0, 108)) / 108f

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("embedded_japa_card"),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.48f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "इष्ट मंत्र जप माला (१०८ मनके)",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Text(
                        text = "पूर्ण मालाएँ आज: ${completedMalasToday.toDevanagariDigits()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onResetJapa,
                    modifier = Modifier.testTag("embedded_japa_reset")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "माला पुनः आरंभ करें",
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surface
            )

            Button(
                onClick = {
                    val finished = onIncrementJapa()
                    if (hapticsEnabled) {
                        haptics.performHapticFeedback(
                            if (finished) HapticFeedbackType.LongPress else HapticFeedbackType.TextHandleMove
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("embedded_japa_tap_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (japaCount >= 108) {
                        "१०८ जप पूर्ण · नई माला आरंभ करें"
                    } else {
                        "मनका गिनें (${japaCount.toDevanagariDigits()} / १०८)"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }

            AnimatedVisibility(
                visible = japaCount >= 108,
                enter = fadeIn() + expandVertically(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)),
                exit = fadeOut() + shrinkVertically()
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("embedded_japa_samarpan_card"),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    border = androidx.compose.foundation.BorderStroke(
                        1.5.dp,
                        MaterialTheme.colorScheme.primary
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "१०८ जप पूर्ण! जप समर्पण श्लोक बोलें:",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "गुह्यातिगुह्यगोप्ता त्वं गृहाणास्मत्कृतं जपम्।\nसिद्धिर्भवतु मे देव त्वत्प्रसादात् रघूत्तम॥",
                            style = shlokaTextStyle(1.0f),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "📖 शास्त्र प्रमाण: नित्यकर्म पूजाप्रकाश · माला मस्तक से स्पर्श कराएं।",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedAartiDiyaBanner(
    modifier: Modifier = Modifier,
    onRingBell: (() -> Unit)? = null,
    onBlowShankh: (() -> Unit)? = null
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val goldColor = TempleGoldBright

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = goldColor.copy(alpha = 0.4f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Canvas(modifier = Modifier.size(64.dp)) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val glowAlpha = 0.50f
                    val flicker = 1.0f
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                goldColor.copy(alpha = glowAlpha),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy * 0.72f),
                            radius = size.minDimension * 0.5f
                        )
                    )
                    val flameHeight = size.height * 0.42f * flicker
                    val flameWidth = size.width * 0.22f
                    val flameBaseY = size.height * 0.62f
                    val flamePath = Path().apply {
                        moveTo(cx, flameBaseY - flameHeight)
                        quadraticTo(cx + flameWidth, flameBaseY - flameHeight * 0.3f, cx, flameBaseY)
                        quadraticTo(cx - flameWidth, flameBaseY - flameHeight * 0.3f, cx, flameBaseY - flameHeight)
                        close()
                    }
                    drawPath(
                        path = flamePath,
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFFF3B0), goldColor, primaryColor)
                        )
                    )
                    val bowlPath = Path().apply {
                        moveTo(size.width * 0.18f, flameBaseY + 2f)
                        lineTo(size.width * 0.82f, flameBaseY + 2f)
                        quadraticTo(cx, size.height * 0.92f, size.width * 0.18f, flameBaseY + 2f)
                        close()
                    }
                    drawPath(
                        path = bowlPath,
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFF8C6214), goldColor, Color(0xFF8C6214))
                        )
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "षट्-चरणीय कर्पूर आरती",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "प्रज्वलन · स्तुति · समर्पण · आचमन शांत · मार्जन · आरती ग्रहण",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (onRingBell != null || onBlowShankh != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (onRingBell != null) {
                        Button(
                            onClick = onRingBell,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("aarti_live_bell_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.NotificationsActive,
                                contentDescription = "आरती के साथ मंदिर घंटी बजाएं",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("मंदिर घंटी", maxLines = 1)
                        }
                    }
                    if (onBlowShankh != null) {
                        OutlinedButton(
                            onClick = onBlowShankh,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .testTag("aarti_live_shankh_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Air,
                                contentDescription = "आरती के साथ शंख ध्वनि बजाएं",
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("शंख ध्वनि", maxLines = 1)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CharanStepBadge(
    badgeText: String,
    isCompleted: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isCompleted) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }
    val textColor = if (isCompleted) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onPrimaryContainer
    }
    Box(
        modifier = modifier
            .size(width = 48.dp, height = 48.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
                shape = RoundedCornerShape(14.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = badgeText,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = textColor,
            textAlign = TextAlign.Center
        )
    }
}

private enum class PranayamaPhase(
    val titleHindi: String,
    val instructionHindi: String,
    val durationSeconds: Int,
    val targetScale: Float
) {
    PURAKA(
        titleHindi = "पूरक (श्वास भीतर लें)",
        instructionHindi = "दाहिने अंगूठे से दाहिनी नासिका बंद कर बायीं नासिका से धीरे श्वास लें",
        durationSeconds = 4,
        targetScale = 1.0f
    ),
    KUMBHAKA(
        titleHindi = "कुम्भक (श्वास भीतर रोकें)",
        instructionHindi = "दोनों नासिका हल्के से बंद रखकर सहजता से श्वास भीतर स्थिर रखें",
        durationSeconds = 4,
        targetScale = 1.0f
    ),
    RECHAKA(
        titleHindi = "रेचक (श्वास धीरे छोड़ें)",
        instructionHindi = "अनामिका से बायीं नासिका बंद कर दाहिनी नासिका से धीरे श्वास बाहर छोड़ें",
        durationSeconds = 6,
        targetScale = 0.62f
    )
}

@Composable
private fun EmbeddedPranayamaCard(
    fontScale: Float,
    hapticsEnabled: Boolean = true
) {
    val haptic = LocalHapticFeedback.current
    val totalCycles = 3
    val phases = remember { PranayamaPhase.entries }
    var isRunning by remember { mutableStateOf(false) }
    var isCompleted by remember { mutableStateOf(false) }
    var currentCycle by remember { mutableIntStateOf(1) }
    var phaseIndex by remember { mutableIntStateOf(0) }
    var secondsLeft by remember { mutableIntStateOf(phases[0].durationSeconds) }

    val currentPhase = phases[phaseIndex]
    val totalSecondsPerCycle = remember { phases.sumOf { it.durationSeconds } }
    val totalSessionSeconds = totalSecondsPerCycle * totalCycles
    val elapsedInCurrentCycle = remember(phaseIndex, secondsLeft) {
        val completedPhaseSeconds = phases.take(phaseIndex).sumOf { it.durationSeconds }
        completedPhaseSeconds + (phases[phaseIndex].durationSeconds - secondsLeft)
    }
    val totalElapsed = remember(isCompleted, currentCycle, elapsedInCurrentCycle) {
        if (isCompleted) totalSessionSeconds
        else ((currentCycle - 1) * totalSecondsPerCycle) + elapsedInCurrentCycle
    }
    val overallProgress = (totalElapsed.toFloat() / totalSessionSeconds.toFloat()).coerceIn(0f, 1f)

    LaunchedEffect(isRunning, currentCycle, phaseIndex, secondsLeft) {
        if (!isRunning || isCompleted) return@LaunchedEffect
        delay(1000L)
        if (secondsLeft > 1) {
            secondsLeft -= 1
        } else {
            if (hapticsEnabled) {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
            if (phaseIndex < phases.lastIndex) {
                phaseIndex += 1
                secondsLeft = phases[phaseIndex].durationSeconds
            } else if (currentCycle < totalCycles) {
                currentCycle += 1
                phaseIndex = 0
                secondsLeft = phases[0].durationSeconds
            } else {
                isRunning = false
                isCompleted = true
                if (hapticsEnabled) {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                }
            }
        }
    }

    val targetOrbScale = when {
        isCompleted -> 0.85f
        !isRunning -> 0.72f
        else -> currentPhase.targetScale
    }
    val animatedOrbScale by animateFloatAsState(
        targetValue = targetOrbScale,
        animationSpec = tween(durationMillis = if (isRunning) 900 else 350, easing = FastOutSlowInEasing),
        label = "pranayama_orb_scale"
    )

    val phaseColor = when {
        isCompleted -> MaterialTheme.colorScheme.secondary
        currentPhase == PranayamaPhase.PURAKA -> MaterialTheme.colorScheme.primary
        currentPhase == PranayamaPhase.KUMBHAKA -> MaterialTheme.colorScheme.tertiary
        else -> MaterialTheme.colorScheme.secondary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("pranayama_timer_card"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f)
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = phaseColor.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Air,
                        contentDescription = null,
                        tint = phaseColor,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "संवादात्मक प्राणायाम मार्गदर्शक (४-४-६)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = phaseColor.copy(alpha = 0.14f)
                ) {
                    Text(
                        text = if (isCompleted) "पूर्ण (३/३)" else "चक्र ${currentCycle.toDevanagariDigits()}/${totalCycles.toDevanagariDigits()}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = phaseColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Box(
                modifier = Modifier.size(136.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(136.dp)) {
                    val maxRadius = size.minDimension / 2f
                    drawCircle(
                        color = phaseColor.copy(alpha = 0.14f),
                        radius = maxRadius
                    )
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                phaseColor.copy(alpha = 0.55f),
                                phaseColor.copy(alpha = 0.22f)
                            )
                        ),
                        radius = (maxRadius * animatedOrbScale).coerceAtLeast(32f)
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "तीनों प्राणायाम चक्र पूर्ण हुए",
                            tint = phaseColor,
                            modifier = Modifier.size(34.dp)
                        )
                        Text(
                            text = "शांत व पूर्ण",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    } else {
                        Text(
                            text = secondsLeft.toDevanagariDigits(),
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "सेकंड",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Text(
                text = if (isCompleted) "तीनों प्राणायाम चक्र शांतिपूर्वक संपन्न हुए।" else currentPhase.titleHindi,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = phaseColor,
                textAlign = TextAlign.Center
            )
            Text(
                text = if (isCompleted) {
                    "अब नेत्र खोलकर शांत चित्त से अगले चरण (तिलक एवं दीप प्रज्वलन) की ओर बढ़ें।"
                } else {
                    currentPhase.instructionHindi
                },
                style = instructionTextStyle(fontScale),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            LinearProgressIndicator(
                progress = { overallProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = phaseColor,
                trackColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PranayamaPhase.entries.forEachIndexed { idx, p ->
                    val isActive = !isCompleted && idx == phaseIndex
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isActive) phaseColor.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = if (isActive) phaseColor else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = when (p) {
                                    PranayamaPhase.PURAKA -> "पूरक"
                                    PranayamaPhase.KUMBHAKA -> "कुम्भक"
                                    PranayamaPhase.RECHAKA -> "रेचक"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                                color = if (isActive) phaseColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                            Text(
                                text = "${p.durationSeconds.toDevanagariDigits()} सेकंड",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        if (isCompleted) {
                            currentCycle = 1
                            phaseIndex = 0
                            secondsLeft = phases[0].durationSeconds
                            isCompleted = false
                            isRunning = true
                        } else {
                            isRunning = !isRunning
                        }
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("pranayama_start_button"),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = phaseColor)
                ) {
                    Icon(
                        imageVector = if (isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = when {
                            isCompleted -> "पुनः प्रारंभ करें"
                            isRunning -> "रोकें"
                            else -> "प्रारंभ करें"
                        },
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = {
                        isRunning = false
                        isCompleted = false
                        currentCycle = 1
                        phaseIndex = 0
                        secondsLeft = phases[0].durationSeconds
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("pranayama_reset_button"),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "प्राणायाम टाइमर रीसेट करें",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("रीसेट", maxLines = 1)
                }
            }
        }
    }
}
