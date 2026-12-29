package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.model.UserProfile
import com.example.ui.components.AartiJalBhramanCard
import com.example.ui.components.AnimatedAartiDiyaBanner

@Composable
fun AartiJalBhramanScreen(
    profile: UserProfile,
    fontScale: Float,
    isSpeaking: Boolean,
    activeSpeechKey: String?,
    onToggleSpeak: (String, String) -> Unit,
    onRingBell: () -> Unit,
    onBlowShankh: () -> Unit,
    onOpenMandatorySamapan: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "aarti_jal_header") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "आरती एवं आचमनी जल भ्रमण विधि",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "नैवेद्य (भोग) अर्पण के तुरंत बाद दीप-कर्पूर आरती, जल शीतलीकरण, आरती ग्रहण एवं मंत्रपुष्पांजलि।",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item(key = "aarti_jal_flame_banner") {
                AnimatedAartiDiyaBanner(
                    onRingBell = onRingBell,
                    onBlowShankh = onBlowShankh
                )
            }

            item(key = "aarti_jal_card") {
                AartiJalBhramanCard(
                    profile = profile,
                    fontScale = fontScale,
                    isSpeaking = isSpeaking,
                    activeSpeechKey = activeSpeechKey,
                    onToggleSpeak = onToggleSpeak,
                    onRingBell = onRingBell,
                    onBlowShankh = onBlowShankh
                )
            }

            item(key = "aarti_jal_next_samapan") {
                Button(
                    onClick = onOpenMandatorySamapan,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("aarti_jal_open_samapan_button"),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "आगे: अनिवार्य ६-चरणीय पूजा समापन क्रम",
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
