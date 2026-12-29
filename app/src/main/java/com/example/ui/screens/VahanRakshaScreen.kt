package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsCar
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
import com.example.ui.theme.instructionTextStyle

@Composable
fun VahanRakshaScreen(
    vahanSteps: List<VahanStep>,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    journeyBlessedVisible: Boolean,
    onToggleSpeakAll: () -> Unit,
    onToggleSpeakStep: (VahanStep) -> Unit,
    onBlessJourney: () -> Unit,
    onDismissBlessed: () -> Unit,
    onRingBell: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPlayingAll = isSpeaking && activeSpeechKey == "vahan_all"

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "vahan_hero") {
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
                                .height(175.dp)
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
                            IconButton(
                                onClick = onRingBell,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(10.dp)
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color.Black.copy(alpha = 0.35f))
                                    .testTag("vahan_ring_bell")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.NotificationsActive,
                                    contentDescription = stringResource(R.string.reader_ring_bell),
                                    tint = Color(0xFFFFD88A)
                                )
                            }
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.vahan_hero_title),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color(0xFFFFF5E4),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "गणेश · कालभैरव · राम-लक्ष्मण · एकलिङ्गनाथ · बाणमाता",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFFFFD8A8)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.DirectionsCar,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.padding(top = 2.dp)
                                    )
                                    Text(
                                        text = PujaContentRepository.vahanIntroInstruction,
                                        style = instructionTextStyle(fontScale),
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                }
                            }

                            Button(
                                onClick = onToggleSpeakAll,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("vahan_listen_all_button"),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(
                                    imageVector = if (isPlayingAll) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isPlayingAll) {
                                        stringResource(R.string.vahan_stop_audio)
                                    } else {
                                        stringResource(R.string.vahan_listen_all)
                                    },
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            items(vahanSteps, key = { it.id }) { step ->
                val isStepSpeaking = isSpeaking && activeSpeechKey == step.id
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                    )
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
                            CharanStepBadge(
                                badgeText = step.stepBadge,
                                isCompleted = journeyBlessedVisible
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = step.subtitle,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = step.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            FilledTonalIconButton(
                                onClick = { onToggleSpeakStep(step) },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("vahan_speak_${step.id}")
                            ) {
                                Icon(
                                    imageVector = if (isStepSpeaking) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = if (isStepSpeaking) "रोकें" else "सुनें"
                                )
                            }
                        }

                        RitualBlocksColumn(
                            blocks = step.blocks,
                            fontScale = fontScale
                        )
                    }
                }
            }

            item(key = "bless_journey_section") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    AnimatedVisibility(visible = journeyBlessedVisible) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("vahan_blessed_banner"),
                            shape = RoundedCornerShape(18.dp),
                            color = AuspiciousGreen.copy(alpha = 0.14f),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                AuspiciousGreen.copy(alpha = 0.5f)
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = AuspiciousGreen
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "शुभ यात्रा एवं व्यवसाय मंगल कामना!",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "श्री एकलिङ्गनाथ, बाणमाता, कालभैरव एवं पितृ आशीर्वाद सदा आपके साथ रहें।",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    Button(
                        onClick = {
                            if (journeyBlessedVisible) onDismissBlessed() else onBlessJourney()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("vahan_bless_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Verified,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (journeyBlessedVisible) {
                                "पुनः यात्रा संकल्प दोहराएं"
                            } else {
                                stringResource(R.string.vahan_bless_journey)
                            },
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
