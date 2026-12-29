package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.ManasPujaBanner

@Composable
fun PitruMaryadaScreen(
    isManasPujaMode: Boolean = false,
    onSetManasPujaMode: (Boolean) -> Unit = {},
    initialTab: Int = 0,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, 1)) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("पितृ मर्यादा व सद्गुरु") },
                    modifier = Modifier.testTag("tab_pitru_maryada")
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("सूतक एवं शुद्धि नियम") },
                    modifier = Modifier.testTag("tab_sutak_shuddhi")
                )
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                userScrollEnabled = true,
                contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (selectedTab == 0) {
                    item(key = "title_pitru") {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "पितृ मर्यादा एवं शास्त्रीय सत्य",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "गरुड़ पुराण, धर्मसिन्धु एवं श्रीगुरुगीता पर आधारित प्रामाणिक मर्यादा",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    item(key = "card_1") {
                        ScripturalRuleCard(
                            title = "१. पितरों की मूर्ति या थानक स्थापना निषेध",
                            body = "शास्त्रों के अनुसार पितरों (पूर्वजों) की मूर्तियाँ, चबूतरा या मंदिर (थानक) स्थापित कर देवताओं की भाँति पूजा नहीं की जाती। प्रतिदिन सायंकाल दक्षिण दिशा में उनके निमित्त दीपदान, वर्ष में एक बार बरसी और तीन वर्ष पश्चात श्राद्ध पक्ष में तर्पण व दान ही शास्त्रोक्त विधि है।",
                            proof = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं धर्मसिन्धु"
                        )
                    }

                    item(key = "card_2") {
                        ScripturalRuleCard(
                            title = "२. अकाल मृत्यु या आत्महत्या करने वालों की मर्यादा",
                            body = "अकाल मृत्यु (दुर्घटना) या आत्महत्या करने वाले किसी व्यक्ति को देवता या कुलदेवता बनाकर पूजना पूर्णतः शास्त्र-विरुद्ध है। उनके लिए केवल भगवान के चरणों में सद्गति व शांति की प्रार्थना तथा नारायण बलि / श्राद्ध कर्म ही शास्त्रोक्त मार्ग है।",
                            proof = "📖 शास्त्र प्रमाण: गरुड़ पुराण (प्रेत कल्प)"
                        )
                    }

                    item(key = "card_3") {
                        ScripturalRuleCard(
                            title = "३. व्यक्ति पूजा नहीं, ज्ञानदाता सद्गुरु का वंदन",
                            body = "सनातन धर्म में किसी साधारण मनुष्य के शरीर या अहंकार की व्यक्ति-पूजा का विधान नहीं है। केवल वेद-शास्त्र प्रदाता, अज्ञान अंधकार से मुक्त करने वाले ब्रह्मनिष्ठ सद्गुरुदेव के चरण कमलों का वंदन ही शास्त्रसम्मत है — 'गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुः साक्षात् परं ब्रह्म'।",
                            proof = "📖 शास्त्र प्रमाण: श्रीगुरुगीता (स्कन्दपुराण)"
                        )
                    }
                } else {
                    item(key = "title_shuddhi") {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "सूतक, अशौच एवं शुद्धि नियम",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "अशौच काल में मानस पूजा तथा औषधि/आपद्धर्म में क्षमा-शुद्धि विधान",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    item(key = "interactive_manas_banner") {
                        ManasPujaBanner(
                            isManasPujaMode = isManasPujaMode,
                            onToggleMode = onSetManasPujaMode
                        )
                    }

                    item(key = "shuddhi_1") {
                        ScripturalRuleCard(
                            title = "१. सूतक व अशौच (जन्म/मरण) में मानस पूजा नियम",
                            body = "परिवार में जन्म-सूतक या मरण-पातक (अशौच) के दिनों में मंदिर जाना, भगवान की मूर्ति/विग्रह को छूना, घी का दीपक जलाना या सामग्री चढ़ाना वर्जित है। परंतु ईश्वर स्मरण कभी बंद नहीं होता—ऊपर दिया गया 'मानस पूजा मोड' ऑन कर शांत मन से मानसिक ध्यान एवं स्तोत्र पाठ किया जा सकता है।",
                            proof = "📖 शास्त्र प्रमाण: गरुड़ पुराण एवं पाराशर स्मृति"
                        )
                    }

                    item(key = "shuddhi_2") {
                        ScripturalRuleCard(
                            title = "२. तामसिक भोजन या अनिवार्य औषधि (दवा) सेवन पर शुद्धि व क्षमा",
                            body = "यदि अस्वस्थता, चिकित्सा या किसी अपरिहार्य स्थिति में तामसिक अंश (लहसुन, प्याज आदि) अथवा कोई औषधि/दवा लेनी पड़ जाए, तो इसे अपराध मानकर पूजा पूर्णतः बंद न करें। हाथ-मुख प्रक्षालन (कुल्ला) कर 'ॐ अपवित्रः पवित्रो वा सर्वावस्थां गतोऽपि वा। यः स्मरेत्पुण्डरीकाक्षं स बाह्याभ्यन्तरः शुचिः॥' मंत्र से आत्मशुद्धि एवं क्षमा प्रार्थना कर मानस पूजन करें।",
                            proof = "📖 शास्त्र प्रमाण: पद्मपुराण (उत्तरखण्ड) एवं मनुस्मृति (आपद्धर्म)"
                        )
                    }

                    item(key = "shuddhi_3") {
                        ScripturalRuleCard(
                            title = "३. यात्रा व रोग अवस्था में संक्षिप्त पूजा मर्यादा",
                            body = "यात्रा में या रोगग्रस्त होने पर शरीर असमर्थ हो तो बिना स्नान या आसन के भी शुद्ध हृदय से केवल इष्ट मंत्र जप और 'तात्कालिक क्षमा प्रार्थना' पूर्ण फलदायी मानी गई है। भाव और श्रद्धा ही पूजा का मुख्य आधार है।",
                            proof = "📖 शास्त्र प्रमाण: श्रीमद्भगवद्गीता (९.२६) एवं पद्मपुराण"
                        )
                    }
                }

                item { Spacer(modifier = Modifier.height(14.dp)) }
            }
        }
    }
}

@Composable
private fun ScripturalRuleCard(
    title: String,
    body: String,
    proof: String
) {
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
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
            ) {
                Text(
                    text = proof,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
