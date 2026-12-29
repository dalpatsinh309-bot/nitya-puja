package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.UserProfile
import com.example.util.PanchangInfo
import com.example.util.PanchangShareCardBuilder

@Composable
fun PanchangShareDialog(
    panchang: PanchangInfo,
    profile: UserProfile,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val dateLabel = remember { PanchangShareCardBuilder.formattedIstDateLabel() }
    val shloka = remember { PanchangShareCardBuilder.shlokaForToday() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "आज का शुभ पंचांग कार्ड",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Visual Saffron & Gold Preview Card
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(2.dp, Color(0xFFD6A230)),
                    color = Color(0xFFFFF8E8),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0xFF7A1C0C), Color(0xFFB03E10))
                                    )
                                )
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = "॥ श्री गणेशाय नमः ॥",
                                    color = Color(0xFFFFE28A),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "आज का शुभ पंचांग",
                                    color = Color(0xFFFFF8E6),
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$dateLabel · IST",
                                    color = Color(0xFFFFDC96),
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ShareCardInfoRow("संवत्सर", "${panchang.samvatsaraName} · वि.सं. ${panchang.vikramSamvat}")
                            HorizontalDivider(color = Color(0x33B27A28))
                            ShareCardInfoRow("मास / पक्ष", "${panchang.lunarMonth} · ${panchang.paksha}")
                            HorizontalDivider(color = Color(0x33B27A28))
                            ShareCardInfoRow("तिथि", panchang.tithi)
                            HorizontalDivider(color = Color(0x33B27A28))
                            ShareCardInfoRow("वार", panchang.vara)
                            HorizontalDivider(color = Color(0x33B27A28))
                            ShareCardInfoRow("नक्षत्र", panchang.nakshatra)

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFFFF0D2),
                                border = BorderStroke(1.dp, Color(0x66D6A230)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 6.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = "॥ आज का पावन श्लोक ॥",
                                        color = Color(0xFF8E220E),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = shloka.sanskrit,
                                        color = Color(0xFF58180C),
                                        fontSize = 13.sp,
                                        lineHeight = 19.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        textAlign = TextAlign.Center
                                    )
                                    Text(
                                        text = "${shloka.meaningHindi} (${shloka.source})",
                                        color = Color(0xFF4A301A),
                                        fontSize = 11.5.sp,
                                        lineHeight = 16.sp,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }

                // Action buttons inside dialog for crisp layout on narrow screens
                Button(
                    onClick = {
                        PanchangShareCardBuilder.shareImageCard(
                            context = context,
                            panchang = panchang,
                            profile = profile,
                            dateLabel = dateLabel,
                            shloka = shloka
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("panchang_share_image_button")
                ) {
                    Icon(Icons.Filled.Image, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("WhatsApp इमेज कार्ड शेयर करें")
                }

                OutlinedButton(
                    onClick = {
                        PanchangShareCardBuilder.shareText(
                            context = context,
                            panchang = panchang,
                            profile = profile,
                            dateLabel = dateLabel,
                            shloka = shloka
                        )
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("panchang_share_text_button")
                ) {
                    Icon(Icons.Filled.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("संदेश (Text) के रूप में शेयर करें")
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                Text("बंद करें")
            }
        }
    )
}

@Composable
private fun ShareCardInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            color = Color(0xFF8E300C),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(76.dp)
        )
        Text(
            text = value,
            color = Color(0xFF342010),
            fontSize = 12.5.sp,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f)
        )
    }
}
