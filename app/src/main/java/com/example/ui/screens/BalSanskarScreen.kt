package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.PujaContentRepository
import com.example.model.UserProfile
import com.example.model.toDevanagariDigits
import com.example.ui.components.ShlokaBlockCard

private data class BalPujaMiniStep(
    val number: String,
    val title: String,
    val mantra: String,
    val tip: String
)

private val balPujaMiniSteps = listOf(
    BalPujaMiniStep(
        number = "१",
        title = "श्री गणेश वंदना (बुद्धि व सफलता)",
        mantra = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ। निर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
        tip = "पढ़ाई व दिन की शुरुआत से पहले भगवान गणेश को प्रणाम करें।"
    ),
    BalPujaMiniStep(
        number = "२",
        title = "दीप दर्शन (सद्बुद्धि का प्रकाश)",
        mantra = "दीपज्योतिः परब्रह्म दीपज्योतिर्जनार्दनः। दीपो हरतु मे पापं दीपज्योतिर्नमोऽस्तु ते॥",
        tip = "पूजा के दीपक के समक्ष हाथ जोड़कर अज्ञान दूर करने की प्रार्थना करें।"
    ),
    BalPujaMiniStep(
        number = "३",
        title = "जल एवं तीर्थ स्मरण",
        mantra = "गङ्गे च यमुने चैव गोदावरि सरस्वति। नर्मदे सिन्धु कावेरि जलेऽस्मिन् सन्निधिं कुरु॥",
        tip = "शुद्ध जल का आचमन करें और प्रकृति-नदियों का सम्मान करें।"
    ),
    BalPujaMiniStep(
        number = "४",
        title = "इष्ट व कुलदेवता-शक्ति वंदना",
        mantra = "या देवी सर्वभूतेषु शक्तिरूपेण संस्थिता। नमस्तस्यै नमस्तस्यै नमस्तस्यै नमो नमः॥",
        tip = "अपने इष्टदेव और कुलदेवी-कुलदेवता को पुष्प अर्पित करें।"
    ),
    BalPujaMiniStep(
        number = "५",
        title = "माता-पिता, गुरु व पूर्वज प्रणाम",
        mantra = "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः। तस्मै श्रीगुरवे नमः॥",
        tip = "माता-पिता, बड़ों और गुरुदेव के चरण स्पर्श कर आशीर्वाद लें।"
    )
)

@Composable
fun BalSanskarScreen(
    profile: UserProfile = UserProfile(),
    fontScale: Float = 1.0f,
    isSpeaking: Boolean = false,
    activeSpeechKey: String? = null,
    completedBalSteps: Set<String> = emptySet(),
    selectedQuizAnswers: Map<String, Int> = emptyMap(),
    onToggleBalStep: (String) -> Unit = {},
    onSelectQuizAnswer: (String, Int) -> Unit = { _, _ -> },
    onClearQuizAnswers: () -> Unit = {},
    onToggleSpeak: (String, String) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val kulKatha = remember(profile) { PujaContentRepository.generateKulKatha(profile) }
    val quizQuestions = remember(profile) { PujaContentRepository.generateRootsQuiz(profile) }
    val shlokaGlossary = remember { PujaContentRepository.getShlokaStudyGlossary() }

    val score = quizQuestions.count { q -> selectedQuizAnswers[q.id] == q.correctIndex }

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
            item(key = "header") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "बाल संस्कार एवं युवा अध्याय",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "२ मिनट की ५-चरणीय बाल पूजा, आपकी प्रोफ़ाइल अनुसार 'मेरी कुल-कथा', क्विज़ एवं श्लोक संधि-विच्छेद",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 1. Dynamic Kul-Katha Card
            item(key = "kul_katha") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bal_kul_katha_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(imageVector = Icons.Filled.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = "मेरी कुल-कथा (${profile.fullName} जी का परिवार)",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            val speakingKatha = isSpeaking && activeSpeechKey == "bal_kul_katha"
                            IconButton(
                                onClick = { onToggleSpeak("bal_kul_katha", kulKatha) },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = if (speakingKatha) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                    contentDescription = "कुल-कथा सुनें",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        if (profile.moolAdiPurush.isNotBlank() || profile.pratapiVanshaj.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                border = androidx.compose.foundation.BorderStroke(
                                    0.8.dp,
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("bal_kul_katha_founder_summary")
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (profile.moolAdiPurush.isNotBlank()) {
                                        Text(
                                            text = "मूल संस्थापक / आदि पुरुष: ${profile.moolAdiPurush}",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    if (profile.pratapiVanshaj.isNotBlank()) {
                                        Text(
                                            text = "प्रमुख प्रतापी सम्राट / वंशज: ${profile.pratapiVanshaj}",
                                            style = MaterialTheme.typography.bodySmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                    if (profile.vanshaHistoryNote.isNotBlank()) {
                                        Text(
                                            text = "स्पष्ट नोट: ${profile.vanshaHistoryNote}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.tertiary,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = kulKatha,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // 2. 2-Minute 5-Step Daily Bal Puja
            item(key = "kids_puja") {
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
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "२ मिनट की ५-चरणीय दैनिक बाल पूजा",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            val balCompleted = balPujaMiniSteps.count { it.number in completedBalSteps }
                            Text(
                                text = "${balCompleted.toDevanagariDigits()} / ५ पूर्ण",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        balPujaMiniSteps.forEach { step ->
                            val done = step.number in completedBalSteps
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (done) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.Top,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    IconButton(
                                        onClick = { onToggleBalStep(step.number) },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("bal_step_check_${step.number}")
                                    ) {
                                        Icon(
                                            imageVector = if (done) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                                            contentDescription = if (done) "पूर्ण" else "अपूर्ण",
                                            tint = if (done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                                        )
                                    }
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "${step.number}. ${step.title}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = step.mantra,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Text(
                                            text = step.tip,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 3. Interactive Roots Quiz
            item(key = "quiz_card") {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bal_roots_quiz_card"),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(imageVector = Icons.Filled.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(
                                    text = "अपनी जड़ों को पहचानो — क्विज़",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (selectedQuizAnswers.isNotEmpty()) {
                                IconButton(
                                    onClick = onClearQuizAnswers,
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(imageVector = Icons.Filled.Refresh, contentDescription = "क्विज़ पुनः आरंभ करें")
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "अंक: ${score.toDevanagariDigits()} / ${quizQuestions.size.toDevanagariDigits()} (${selectedQuizAnswers.size.toDevanagariDigits()} उत्तर दिए गए)",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(10.dp)
                            )
                        }

                        quizQuestions.forEach { q ->
                            val picked = selectedQuizAnswers[q.id]
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = q.question,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                q.options.forEachIndexed { idx, opt ->
                                    val isSelected = picked == idx
                                    OutlinedButton(
                                        onClick = { onSelectQuizAnswer(q.id, idx) },
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 48.dp)
                                            .testTag("quiz_${q.id}_opt_$idx")
                                    ) {
                                        Text(
                                            text = if (isSelected) "✓ $opt" else opt,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                }
                                AnimatedVisibility(visible = picked != null) {
                                    val isCorrect = picked == q.correctIndex
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (isCorrect) {
                                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                                        } else {
                                            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f)
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = if (isCorrect) q.explanation else "पुनः प्रयास करें — ऊपर सही विकल्प चुनें।",
                                            style = MaterialTheme.typography.bodySmall,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Shloka Sandhi-Vichchhed & Simple Meanings Section
            item(key = "shloka_glossary_header") {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Icon(imageVector = Icons.Filled.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = "कठिन संस्कृत श्लोकों का आसान संधि-विच्छेद व सरल अर्थ",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            shlokaGlossary.forEachIndexed { index, item ->
                item(key = "glossary_$index") {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        ShlokaBlockCard(
                            lines = item.shlokaLines,
                            label = item.scriptureProof,
                            fontScale = fontScale,
                            sandhiVichchhed = item.sandhiVichchhed,
                            simpleMeaning = item.simpleMeaning
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }
}
