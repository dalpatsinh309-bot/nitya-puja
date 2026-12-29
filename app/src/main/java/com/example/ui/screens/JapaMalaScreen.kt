package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PujaContentRepository
import com.example.ui.components.ShlokaBlockCard
import com.example.ui.theme.TempleGoldBright
import com.example.model.toDevanagariDigits
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun JapaMalaScreen(
    japaCount: Int,
    completedMalasToday: Int,
    fontScale: Float,
    hapticsEnabled: Boolean,
    onIncrementBead: () -> Boolean,
    onUndoBead: () -> Unit,
    onResetMala: () -> Unit,
    onRingBell: () -> Unit,
    modifier: Modifier = Modifier
) {
    val haptics = LocalHapticFeedback.current
    var showShuddhikaran by remember { mutableStateOf(true) }
    var showSamarpan by remember { mutableStateOf(false) }

    val primaryColor = MaterialTheme.colorScheme.primary
    val goldColor = TempleGoldBright
    val beadInactiveColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)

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
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item(key = "japa_header") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.japa_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.japa_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "आज पूर्ण मालाएँ: ${completedMalasToday.toDevanagariDigits()}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Interactive 108-Bead Mala Medallion
            item(key = "mala_medallion") {
                Box(
                    modifier = Modifier
                        .size(296.dp)
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = ripple(bounded = true),
                            onClick = {
                                val finished = onIncrementBead()
                                if (finished) showSamarpan = true
                                if (hapticsEnabled) {
                                    haptics.performHapticFeedback(
                                        if (finished || japaCount == 26 || japaCount == 53 || japaCount == 80) {
                                            HapticFeedbackType.LongPress
                                        } else {
                                            HapticFeedbackType.TextHandleMove
                                        }
                                    )
                                }
                            }
                        )
                        .testTag("japa_mala_tap_area"),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val radius = size.minDimension * 0.43f
                        val totalBeads = 108

                        // Outer soft halo
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    primaryColor.copy(alpha = 0.14f),
                                    primaryColor.copy(alpha = 0.02f)
                                ),
                                center = center,
                                radius = radius * 0.92f
                            )
                        )

                        // Draw 108 beads around the ring
                        for (i in 0 until totalBeads) {
                            val angleRad = (-PI / 2.0) + (2.0 * PI * i / totalBeads)
                            val bx = center.x + (radius * cos(angleRad)).toFloat()
                            val by = center.y + (radius * sin(angleRad)).toFloat()
                            val isActive = i < japaCount
                            val isQuarterMarker = i % 27 == 0
                            val beadRadius = if (isQuarterMarker) 4.8.dp.toPx() else 2.8.dp.toPx()

                            drawCircle(
                                color = when {
                                    i == 0 -> goldColor
                                    isActive -> primaryColor
                                    else -> beadInactiveColor
                                },
                                radius = beadRadius,
                                center = Offset(bx, by)
                            )
                        }
                    }

                    // Center Count Readout
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.SelfImprovement,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(30.dp)
                        )
                        Text(
                            text = japaCount.toDevanagariDigits(),
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "१०८ में से (${(108 - japaCount).coerceAtLeast(0).toDevanagariDigits()} शेष)",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (japaCount >= 108) {
                                stringResource(R.string.japa_mala_completed)
                            } else {
                                stringResource(R.string.japa_tap_hint)
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Action Controls
            item(key = "japa_controls") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onUndoBead,
                        enabled = japaCount > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("japa_undo_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Undo,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(stringResource(R.string.japa_undo_bead))
                    }
                    OutlinedButton(
                        onClick = onRingBell,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("japa_bell_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.NotificationsActive,
                            contentDescription = stringResource(R.string.reader_ring_bell),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    OutlinedButton(
                        onClick = onResetMala,
                        enabled = japaCount > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("japa_reset_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(stringResource(R.string.japa_reset_mala))
                    }
                }
            }

            // Expandable Mala Shuddhikaran Mantra
            item(key = "mala_shuddhikaran") {
                ExpandableMantraCard(
                    title = "माला शुद्धिकरण एवं प्रार्थना मंत्र (जप से पूर्व)",
                    expanded = showShuddhikaran,
                    onToggle = { showShuddhikaran = !showShuddhikaran },
                    lines = PujaContentRepository.malaShuddhikaranLines,
                    fontScale = fontScale
                )
            }

            // Expandable Japa Samarpan Shloka
            item(key = "japa_samarpan") {
                ExpandableMantraCard(
                    title = "जप समर्पण श्लोक (१०८ जप पूर्ण होने पर)",
                    expanded = showSamarpan || japaCount >= 108,
                    onToggle = { showSamarpan = !showSamarpan },
                    lines = PujaContentRepository.japaSamarpanLines,
                    fontScale = fontScale
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun ExpandableMantraCard(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    lines: List<String>,
    fontScale: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggle)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            AnimatedVisibility(visible = expanded) {
                Box(
                    modifier = Modifier
                        .padding(start = 12.dp, end = 12.dp, bottom = 12.dp)
                ) {
                    ShlokaBlockCard(
                        lines = lines,
                        label = null,
                        fontScale = fontScale
                    )
                }
            }
        }
    }
}
