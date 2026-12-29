package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.TilakStyle
import com.example.ui.theme.TempleGoldBright

@Composable
fun TilakDiagram(
    tilakStyle: TilakStyle,
    modifier: Modifier = Modifier
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val surfaceVariantColor = MaterialTheme.colorScheme.surfaceVariant
    val bgTop = Color(0xFF4A1B0C)
    val bgBottom = Color(0xFF280D06)
    val bhasmaWhite = Color(0xFFF6F2E9)
    val gopichandanYellow = Color(0xFFF6C453)
    val kumkumRed = Color(0xFFD32F2F)
    val kumkumGlow = Color(0xFFFF8A65)

    Canvas(
        modifier = modifier
            .size(64.dp)
            .clip(RoundedCornerShape(16.dp))
            .semantics { contentDescription = "तिलक चित्र: ${tilakStyle.label}" }
    ) {
        drawRoundRect(
            brush = Brush.verticalGradient(listOf(bgTop, bgBottom)),
            cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx())
        )
        drawRoundRect(
            color = TempleGoldBright.copy(alpha = 0.45f),
            style = Stroke(width = 1.5.dp.toPx()),
            cornerRadius = CornerRadius(16.dp.toPx(), 16.dp.toPx())
        )

        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // Subtle halo behind tilak
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(TempleGoldBright.copy(alpha = 0.22f), Color.Transparent),
                center = Offset(cx, cy),
                radius = w * 0.45f
            )
        )

        when (tilakStyle) {
            TilakStyle.SHAIVA_TRIPUNDRA -> {
                val barYs = listOf(h * 0.34f, h * 0.50f, h * 0.66f)
                barYs.forEach { y ->
                    val path = Path().apply {
                        moveTo(w * 0.20f, y + 2f)
                        quadraticTo(cx, y - 3f, w * 0.80f, y + 2f)
                    }
                    drawPath(
                        path = path,
                        color = bhasmaWhite,
                        style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
            }
            TilakStyle.SMARTA_TRIPUNDRA_BINDU -> {
                val barYs = listOf(h * 0.34f, h * 0.50f, h * 0.66f)
                barYs.forEach { y ->
                    val path = Path().apply {
                        moveTo(w * 0.20f, y + 2f)
                        quadraticTo(cx, y - 3f, w * 0.80f, y + 2f)
                    }
                    drawPath(
                        path = path,
                        color = bhasmaWhite,
                        style = Stroke(width = 3.8.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
                // Central Kumkum Bindu
                drawCircle(
                    color = kumkumGlow.copy(alpha = 0.35f),
                    radius = w * 0.14f,
                    center = Offset(cx, h * 0.50f)
                )
                drawCircle(
                    color = kumkumRed,
                    radius = w * 0.095f,
                    center = Offset(cx, h * 0.50f)
                )
            }
            TilakStyle.VAISHNAVA_URDHVAPUNDRA -> {
                val uPath = Path().apply {
                    moveTo(w * 0.34f, h * 0.20f)
                    lineTo(w * 0.34f, h * 0.66f)
                    quadraticTo(cx, h * 0.82f, w * 0.66f, h * 0.66f)
                    lineTo(w * 0.66f, h * 0.20f)
                }
                drawPath(
                    path = uPath,
                    color = gopichandanYellow,
                    style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                )
                // Central Shri Kumkum vertical stroke
                drawLine(
                    color = kumkumRed,
                    start = Offset(cx, h * 0.25f),
                    end = Offset(cx, h * 0.68f),
                    strokeWidth = 3.5.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
            TilakStyle.SHAKTA_KUMKUM_BINDU -> {
                drawCircle(
                    color = TempleGoldBright.copy(alpha = 0.4f),
                    radius = w * 0.27f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.6.dp.toPx())
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xFFFF5252), kumkumRed, Color(0xFF7F0000)),
                        center = Offset(cx, cy),
                        radius = w * 0.20f
                    ),
                    radius = w * 0.19f,
                    center = Offset(cx, cy)
                )
                // Crescent mark below bindu (Tripura Sundari motif)
                val arcRect = Size(w * 0.34f, h * 0.16f)
                drawArc(
                    color = bhasmaWhite.copy(alpha = 0.85f),
                    startAngle = 15f,
                    sweepAngle = 150f,
                    useCenter = false,
                    topLeft = Offset(cx - arcRect.width / 2f, cy + h * 0.14f),
                    size = arcRect,
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )
            }
            TilakStyle.SANT_SHWETA_TILAK -> {
                // Clean white sandalwood vertical tilak + gentle bindu
                drawLine(
                    color = bhasmaWhite,
                    start = Offset(cx, h * 0.22f),
                    end = Offset(cx, h * 0.72f),
                    strokeWidth = 5.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawCircle(
                    color = TempleGoldBright.copy(alpha = 0.45f),
                    radius = w * 0.085f,
                    center = Offset(cx, h * 0.56f)
                )
                drawCircle(
                    color = bhasmaWhite,
                    radius = w * 0.055f,
                    center = Offset(cx, h * 0.56f)
                )
            }
            TilakStyle.JAIN_KESAR_CHANDAN -> {
                // Warm kesar & sandalwood vertical tilak with sacred saffron bindu
                val kesarOrange = Color(0xFFFF8F00)
                drawLine(
                    color = gopichandanYellow,
                    start = Offset(cx, h * 0.22f),
                    end = Offset(cx, h * 0.72f),
                    strokeWidth = 5.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawCircle(
                    color = kesarOrange.copy(alpha = 0.45f),
                    radius = w * 0.13f,
                    center = Offset(cx, h * 0.52f)
                )
                drawCircle(
                    color = kesarOrange,
                    radius = w * 0.085f,
                    center = Offset(cx, h * 0.52f)
                )
            }
            TilakStyle.SIKH_KESARI_NISHAN -> {
                // Kesari Nishan / sacred golden-saffron emblem with radiant halo
                val kesari = Color(0xFFFF9800)
                drawCircle(
                    color = kesari.copy(alpha = 0.85f),
                    radius = w * 0.26f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.4.dp.toPx())
                )
                drawLine(
                    color = kesari,
                    start = Offset(cx, h * 0.20f),
                    end = Offset(cx, h * 0.80f),
                    strokeWidth = 4.2.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawArc(
                    color = TempleGoldBright,
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(w * 0.22f, h * 0.30f),
                    size = Size(w * 0.56f, h * 0.44f),
                    style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
                )
            }
        }

        // Keep compiler clean on unused palette locals if needed
        if (false) {
            drawRect(color = primaryColor.copy(alpha = 0f), size = Size(1f, 1f))
            drawRect(color = surfaceVariantColor.copy(alpha = 0f), size = Size(1f, 1f))
        }
    }
}

@Composable
fun TilakPreviewStrip(
    tilakStyle: TilakStyle,
    sampradayaLabel: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("tilak_preview_strip"),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TilakDiagram(tilakStyle = tilakStyle)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = "$sampradayaLabel · ${tilakStyle.label}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = tilakStyle.howToApply,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ManasPujaBanner(
    isManasPujaMode: Boolean,
    onToggleMode: ((Boolean) -> Unit)? = null,
    onOpenShuddhiGuide: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("manas_puja_banner"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isManasPujaMode) {
                MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
            }
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = if (isManasPujaMode) {
                MaterialTheme.colorScheme.error.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (isManasPujaMode) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.SelfImprovement,
                        contentDescription = null,
                        tint = if (isManasPujaMode) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.primary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isManasPujaMode) {
                            "मानस पूजा मोड सक्रिय (सूतक / अशौच)"
                        } else {
                            "सूतक / अशौच मानस पूजा मोड"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isManasPujaMode) {
                            "मूर्ति, दीपक व सामग्री स्पर्श न करें — केवल मानसिक स्मरण एवं श्लोक पाठ करें।"
                        } else {
                            "जन्म/मरण सूतक या अस्वस्थता में भौतिक पूजा बंद कर मानसिक पूजा हेतु ऑन करें"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (onToggleMode != null) {
                    Switch(
                        checked = isManasPujaMode,
                        onCheckedChange = onToggleMode,
                        modifier = Modifier.testTag("switch_manas_puja_mode")
                    )
                }
            }

            AnimatedVisibility(
                visible = isManasPujaMode || onOpenShuddhiGuide != null,
                enter = fadeIn() + expandVertically(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)),
                exit = fadeOut() + shrinkVertically()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isManasPujaMode) {
                        Text(
                            text = "📖 शास्त्र नियम: अशौच में मानस ध्यान सर्वोत्तम है।",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                    if (onOpenShuddhiGuide != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedButton(
                            onClick = onOpenShuddhiGuide,
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("btn_open_shuddhi_guide")
                        ) {
                            Text("सूतक व शुद्धि नियम पढ़ें")
                        }
                    }
                }
            }
        }
    }
}
