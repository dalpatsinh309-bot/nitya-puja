package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.model.Sampradaya
import com.example.model.ThemeMode

/**
 * Cultural color palette family derived automatically from the user's chosen Sampradaya.
 */
enum class CulturalPaletteFamily(val labelHindi: String) {
    SHAIVA_SMARTA("शैव / स्मार्त (भगवा, विभूति व चंदन)"),
    VAISHNAVA("वैष्णव (पीताम्बर, तुलसी व तिलक लाल)"),
    SHAKTA("शाक्त / देवी (कुमकुम, मैरून व हल्दी)"),
    GANAPATYA_SURYA("गाणपत्य / सूर्य (सिंदूर व टेराकोटा)"),
    SANT_SATVIK("संत परंपरा (सात्त्विक श्वेत व आकाश स्वर्ण)")
}

fun Sampradaya.culturalPaletteFamily(): CulturalPaletteFamily = when (this) {
    Sampradaya.SMARTA_SHANKAR,
    Sampradaya.SHAIVA -> CulturalPaletteFamily.SHAIVA_SMARTA

    Sampradaya.VAISHNAVA,
    Sampradaya.VALMIKI_PARAMPARA -> CulturalPaletteFamily.VAISHNAVA

    Sampradaya.SHAKTA,
    Sampradaya.MATA_SHABARI_PARAMPARA -> CulturalPaletteFamily.SHAKTA

    Sampradaya.GANAPATYA,
    Sampradaya.VISHWAKARMA_PARAMPARA -> CulturalPaletteFamily.GANAPATYA_SURYA

    else -> CulturalPaletteFamily.SANT_SATVIK
}

// 1. Shaiva / Shankaracharya Smarta — Sacred Saffron, Vibhuti Ash-White & Sandalwood Gold
private val ShaivaLightColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = Color.White,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = TempleGold,
    onSecondary = Color.White,
    secondaryContainer = GoldContainer,
    onSecondaryContainer = OnGoldContainer,
    tertiary = KumkumMaroon,
    onTertiary = Color.White,
    tertiaryContainer = KumkumContainer,
    onTertiaryContainer = OnKumkumContainer,
    background = ParchmentBackground,
    onBackground = SacredInk,
    surface = ParchmentSurface,
    onSurface = SacredInk,
    surfaceVariant = ParchmentSurfaceVariant,
    onSurfaceVariant = SacredInkMuted,
    outline = ParchmentOutline,
    outlineVariant = ParchmentOutline.copy(alpha = 0.6f)
)

private val ShaivaDarkColorScheme = darkColorScheme(
    primary = SandhyaPrimary,
    onPrimary = Color(0xFF3E1200),
    primaryContainer = SandhyaPrimaryContainer,
    onPrimaryContainer = SandhyaOnPrimaryContainer,
    secondary = SandhyaGold,
    onSecondary = Color(0xFF322200),
    secondaryContainer = SandhyaGoldContainer,
    onSecondaryContainer = SandhyaOnGoldContainer,
    tertiary = SandhyaTertiary,
    onTertiary = Color(0xFF440B08),
    tertiaryContainer = SandhyaTertiaryContainer,
    onTertiaryContainer = SandhyaOnTertiaryContainer,
    background = SandhyaBackground,
    onBackground = SandhyaInk,
    surface = SandhyaSurface,
    onSurface = SandhyaInk,
    surfaceVariant = SandhyaSurfaceVariant,
    onSurfaceVariant = SandhyaInkMuted,
    outline = SandhyaOutline,
    outlineVariant = SandhyaOutline.copy(alpha = 0.6f)
)

// 2. Vaishnava / Ram-Krishna Bhakti — Pitambara Yellow, Tulsi Green & Tilak Red
private val VaishnavaLightColorScheme = lightColorScheme(
    primary = Color(0xFF8C6400),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE69A),
    onPrimaryContainer = Color(0xFF2D1E00),
    secondary = Color(0xFF2C6B3B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDEFD3),
    onSecondaryContainer = Color(0xFF0A2A12),
    tertiary = Color(0xFFA62924),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFDAD6),
    onTertiaryContainer = Color(0xFF410002),
    background = Color(0xFFFEF9EC),
    onBackground = Color(0xFF211B10),
    surface = Color(0xFFFFFDF7),
    onSurface = Color(0xFF211B10),
    surfaceVariant = Color(0xFFF2E8CC),
    onSurfaceVariant = Color(0xFF564B32),
    outline = Color(0xFFD5C59A),
    outlineVariant = Color(0xFFD5C59A).copy(alpha = 0.6f)
)

private val VaishnavaDarkColorScheme = darkColorScheme(
    primary = Color(0xFFF2C84B),
    onPrimary = Color(0xFF3A2800),
    primaryContainer = Color(0xFF594000),
    onPrimaryContainer = Color(0xFFFFE69A),
    secondary = Color(0xFF8AD69B),
    onSecondary = Color(0xFF073915),
    secondaryContainer = Color(0xFF1D4F29),
    onSecondaryContainer = Color(0xFFCDEFD3),
    tertiary = Color(0xFFFFB4AB),
    onTertiary = Color(0xFF5E0D0B),
    tertiaryContainer = Color(0xFF7D1B17),
    onTertiaryContainer = Color(0xFFFFDAD6),
    background = Color(0xFF16130C),
    onBackground = Color(0xFFF4ECDA),
    surface = Color(0xFF201C12),
    onSurface = Color(0xFFF4ECDA),
    surfaceVariant = Color(0xFF2E281B),
    onSurfaceVariant = Color(0xFFD0C4A5),
    outline = Color(0xFF574E38),
    outlineVariant = Color(0xFF574E38).copy(alpha = 0.6f)
)

// 3. Shakta / Devi Upasana — Kumkum Crimson, Deep Maroon & Haldi Gold
private val ShaktaLightColorScheme = lightColorScheme(
    primary = Color(0xFF9C1627),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9DC),
    onPrimaryContainer = Color(0xFF3E000A),
    secondary = Color(0xFF8E6300),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE6A5),
    onSecondaryContainer = Color(0xFF2E1E00),
    tertiary = Color(0xFF5D1323),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFADAE0),
    onTertiaryContainer = Color(0xFF3B0311),
    background = Color(0xFFFDF5F3),
    onBackground = Color(0xFF261214),
    surface = Color(0xFFFFFBFB),
    onSurface = Color(0xFF261214),
    surfaceVariant = Color(0xFFF4E2E1),
    onSurfaceVariant = Color(0xFF5C4041),
    outline = Color(0xFFDABEC0),
    outlineVariant = Color(0xFFDABEC0).copy(alpha = 0.6f)
)

private val ShaktaDarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF8F9B),
    onPrimary = Color(0xFF4D0310),
    primaryContainer = Color(0xFF730C1D),
    onPrimaryContainer = Color(0xFFFFD9DC),
    secondary = Color(0xFFF2C95C),
    onSecondary = Color(0xFF382600),
    secondaryContainer = Color(0xFF593D00),
    onSecondaryContainer = Color(0xFFFFE6A5),
    tertiary = Color(0xFFF0B4BF),
    onTertiary = Color(0xFF440A18),
    tertiaryContainer = Color(0xFF611628),
    onTertiaryContainer = Color(0xFFFADAE0),
    background = Color(0xFF190E10),
    onBackground = Color(0xFFF6E7E7),
    surface = Color(0xFF241618),
    onSurface = Color(0xFFF6E7E7),
    surfaceVariant = Color(0xFF332023),
    onSurfaceVariant = Color(0xFFD4BABB),
    outline = Color(0xFF5C4044),
    outlineVariant = Color(0xFF5C4044).copy(alpha = 0.6f)
)

// 4. Ganapatya / Surya — Sindoor Orange & Terracotta
private val GanapatyaLightColorScheme = lightColorScheme(
    primary = Color(0xFFC23A0C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBCE),
    onPrimaryContainer = Color(0xFF400D00),
    secondary = Color(0xFF8C4A27),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDEC9),
    onSecondaryContainer = Color(0xFF331200),
    tertiary = Color(0xFF8B6508),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE8AD),
    onTertiaryContainer = Color(0xFF2E1E00),
    background = Color(0xFFFEF6F0),
    onBackground = Color(0xFF25160E),
    surface = Color(0xFFFFFBF8),
    onSurface = Color(0xFF25160E),
    surfaceVariant = Color(0xFFF6E4D7),
    onSurfaceVariant = Color(0xFF5E4738),
    outline = Color(0xFFDEC3B0),
    outlineVariant = Color(0xFFDEC3B0).copy(alpha = 0.6f)
)

private val GanapatyaDarkColorScheme = darkColorScheme(
    primary = Color(0xFFFF966B),
    onPrimary = Color(0xFF491000),
    primaryContainer = Color(0xFF752105),
    onPrimaryContainer = Color(0xFFFFDBCE),
    secondary = Color(0xFFF0B28F),
    onSecondary = Color(0xFF431A03),
    secondaryContainer = Color(0xFF632E11),
    onSecondaryContainer = Color(0xFFFFDEC9),
    tertiary = Color(0xFFEEC65D),
    onTertiary = Color(0xFF352400),
    tertiaryContainer = Color(0xFF573B00),
    onTertiaryContainer = Color(0xFFFFE8AD),
    background = Color(0xFF18100B),
    onBackground = Color(0xFFF6EAE1),
    surface = Color(0xFF231812),
    onSurface = Color(0xFFF6EAE1),
    surfaceVariant = Color(0xFF322219),
    onSurfaceVariant = Color(0xFFD5BEB0),
    outline = Color(0xFF5B4234),
    outlineVariant = Color(0xFF5B4234).copy(alpha = 0.6f)
)

// 5. Sant Traditions (Satnami, Kabir Panth, Ravidas, etc.) — Pure Satvik White & Sky Gold
private val SantLightColorScheme = lightColorScheme(
    primary = Color(0xFF285F8A),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD3E7FA),
    onPrimaryContainer = Color(0xFF0A2942),
    secondary = Color(0xFF8A6B1A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF7E7BA),
    onSecondaryContainer = Color(0xFF302300),
    tertiary = Color(0xFF3B6B6A),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCDE9E8),
    onTertiaryContainer = Color(0xFF082D2D),
    background = Color(0xFFF8FAFC),
    onBackground = Color(0xFF141D26),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF141D26),
    surfaceVariant = Color(0xFFEAF0F6),
    onSurfaceVariant = Color(0xFF475666),
    outline = Color(0xFFC5D2DF),
    outlineVariant = Color(0xFFC5D2DF).copy(alpha = 0.6f)
)

private val SantDarkColorScheme = darkColorScheme(
    primary = Color(0xFF8EC5F0),
    onPrimary = Color(0xFF062C47),
    primaryContainer = Color(0xFF14466C),
    onPrimaryContainer = Color(0xFFD3E7FA),
    secondary = Color(0xFFE8C868),
    onSecondary = Color(0xFF352600),
    secondaryContainer = Color(0xFF553F06),
    onSecondaryContainer = Color(0xFFF7E7BA),
    tertiary = Color(0xFF93D0CE),
    onTertiary = Color(0xFF053332),
    tertiaryContainer = Color(0xFF194D4C),
    onTertiaryContainer = Color(0xFFCDE9E8),
    background = Color(0xFF0E141A),
    onBackground = Color(0xFFE6EDF4),
    surface = Color(0xFF161F28),
    onSurface = Color(0xFFE6EDF4),
    surfaceVariant = Color(0xFF212D38),
    onSurfaceVariant = Color(0xFFB7C5D3),
    outline = Color(0xFF425263),
    outlineVariant = Color(0xFF425263).copy(alpha = 0.6f)
)

fun sampradayaColorScheme(
    sampradaya: Sampradaya,
    darkTheme: Boolean
): ColorScheme = when (sampradaya.culturalPaletteFamily()) {
    CulturalPaletteFamily.SHAIVA_SMARTA -> if (darkTheme) ShaivaDarkColorScheme else ShaivaLightColorScheme
    CulturalPaletteFamily.VAISHNAVA -> if (darkTheme) VaishnavaDarkColorScheme else VaishnavaLightColorScheme
    CulturalPaletteFamily.SHAKTA -> if (darkTheme) ShaktaDarkColorScheme else ShaktaLightColorScheme
    CulturalPaletteFamily.GANAPATYA_SURYA -> if (darkTheme) GanapatyaDarkColorScheme else GanapatyaLightColorScheme
    CulturalPaletteFamily.SANT_SATVIK -> if (darkTheme) SantDarkColorScheme else SantLightColorScheme
}

val NityaPujaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NityaPujaTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    sampradaya: Sampradaya = Sampradaya.SMARTA_SHANKAR,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val colorScheme = sampradayaColorScheme(sampradaya = sampradaya, darkTheme = darkTheme)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NityaPujaTypography,
        shapes = NityaPujaShapes,
        content = content
    )
}
