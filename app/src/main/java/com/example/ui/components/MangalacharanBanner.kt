package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Reusable sacred Mangalacharan strip rendered at the top of the Home screen,
 * first-launch onboarding, and Puja step reader.
 *
 * Adorned with auspicious Swastika/Tilak marks, Shri Ganesh & Mata Saraswati Vandana,
 * and the sacred shlokas:
 * - "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ। निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥"
 * - "या कुन्देन्दुतुषारहारधवला या शुभ्रवस्त्रावृता..."
 */
@Composable
fun MangalacharanBanner(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("mangalacharan_banner"),
        shape = RoundedCornerShape(if (compact) 14.dp else 20.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.68f),
        border = BorderStroke(
            width = if (compact) 1.dp else 1.5.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = if (compact) 12.dp else 16.dp,
                    vertical = if (compact) 8.dp else 14.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp)
        ) {
            // मंगल तिलक / स्वस्तिक चिह्न एवं सर्वमंगलकारी उद्घोष
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "卐",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (compact) 14.sp else 18.sp
                )
                Text(
                    text = "॥ ॐ गणपतये नमः ॥  ॥ ॐ श्री सरस्वत्यै नमः ॥",
                    style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "卐",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (compact) 14.sp else 18.sp
                )
            }

            // परंपरा संरक्षण: आदिशक्ति पीताम्बरा स्मरण
            Text(
                text = "॥ जय माँ पीताम्बरा आदिशक्ति ॥",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            // प्रथम पूज्य श्री गणेश मंगल श्लोक
            Text(
                text = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।\nनिर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
                style = if (compact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            // माँ सरस्वती विद्या-ज्ञान वंदना श्लोक
            Text(
                text = if (compact) {
                    "या कुन्देन्दुतुषारहारधवला या शुभ्रवस्त्रावृता...\nसा मां पातु सरस्वती भगवती निःशेषजाड्यापहा॥"
                } else {
                    "या कुन्देन्दुतुषारहारधवला या शुभ्रवस्त्रावृता या वीणावरदण्डमण्डितकरा या श्वेतपद्मासना।\nया ब्रह्माच्युतशंकरप्रभृतिभिर्देवैः सदा वन्दिता सा मां पातु सरस्वती भगवती निःशेषजाड्यापहा॥"
                },
                style = if (compact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            if (!compact) {
                Text(
                    text = "📖 शास्त्र प्रमाण: नारद पुराण, मुद्गल पुराण एवं बृहद्धर्म पुराण (प्रथम पूज्य श्री गणेश एवं वाग्देवी वंदना)",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

