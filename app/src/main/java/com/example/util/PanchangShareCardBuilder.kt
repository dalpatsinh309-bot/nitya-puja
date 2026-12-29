package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.FileProvider
import com.example.model.UserProfile
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

data class DailyShloka(
    val sanskrit: String,
    val meaningHindi: String,
    val source: String
)

object PanchangShareCardBuilder {

    private val shlokas = listOf(
        // Sunday (Valmiki Ramayana Mahatmya — Maharshi Valmiki & Sri Rama)
        DailyShloka(
            sanskrit = "कूजन्तं रामरामेति मधुरं मधुराक्षरम्।\nआरुह्य कविताशाखां वन्दे वाल्मीकिकोकिलम्॥",
            meaningHindi = "काव्यरूपी शाखा पर बैठकर 'राम-राम' का मधुर कूजन करने वाले आदिकवि कोकिलरूप महर्षि वाल्मीकि जी को सादर प्रणाम।",
            source = "वाल्मीकि रामायण माहात्म्य"
        ),
        // Monday (Siva Stuti — Traditional)
        DailyShloka(
            sanskrit = "कर्पूरगौरं करुणावतारं\nसंसारसारं भुजगेन्द्रहारम्।\nसदा बसन्तं हृदयारविन्दे\nभवं भवानीसहितं नमामि॥",
            meaningHindi = "कपूर के समान उज्ज्वल, करुणा के अवतार भगवान शिव और माता भवानी को मैं हृदय में नमस्कार करता हूँ।",
            source = "यजुर्वेद / पारम्परिक शिव स्तुति"
        ),
        // Tuesday (Adhyatma Ramayana — Shabari-Rama Samvad)
        DailyShloka(
            sanskrit = "पुंस्त्वे स्त्रीत्वे विशेषो वा जातिनामाश्रमादयः।\nन कारणं मद्भजने भक्तिरेव हि कारणम्॥",
            meaningHindi = "पुरुष या स्त्री, जाति, नाम अथवा आश्रम—कुछ भी भगवद्भक्ति में बाधा नहीं; केवल निष्कपट भक्ति ही एकमात्र कारण है।",
            source = "अध्यात्म रामायण (अरण्यकाण्ड १०.२०)"
        ),
        // Wednesday (Ganesh Vandana — Narada Purana tradition)
        DailyShloka(
            sanskrit = "वक्रतुण्ड महाकाय सूर्यकोटि समप्रभ।\nनिर्विघ्नं कुरु मे देव सर्वकार्येषु सर्वदा॥",
            meaningHindi = "करोड़ों सूर्यों के समान तेजस्वी भगवान गणेश! मेरे सभी शुभ कार्यों को सदैव निर्विघ्न पूर्ण करें।",
            source = "गणेश वन्दना (पौराणिक परंपरा)"
        ),
        // Thursday (Sri Guru Gita — Skanda Purana)
        DailyShloka(
            sanskrit = "गुरुर्ब्रह्मा गुरुर्विष्णुः गुरुर्देवो महेश्वरः।\nगुरुः साक्षात् परं ब्रह्म तस्मै श्रीगुरवे नमः॥",
            meaningHindi = "गुरु ही ब्रह्मा, विष्णु और महेश हैं; साक्षात् परब्रह्म स्वरूप उन श्री सद्गुरुदेव को कोटि-कोटि नमन।",
            source = "श्रीगुरुगीता (स्कन्दपुराण)"
        ),
        // Friday (Durga Saptashati — Markandeya Purana 11.10)
        DailyShloka(
            sanskrit = "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके।\nशरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते॥",
            meaningHindi = "समस्त मंगलों का मंगल करने वाली, सभी मनोरथ सिद्ध करने वाली माँ नारायणी को बारम्बार नमस्कार है।",
            source = "दुर्गा सप्तशती (मार्कण्डेय पुराण ११.१०)"
        ),
        // Saturday (Srimad Bhagavata Mahapurana 1.19.33 — Sant & Bhakta Samman)
        DailyShloka(
            sanskrit = "येषां संस्मरणात् पुंसां सद्यः शुद्ध्यन्ति वै गृहाः।\nकिं पुनर्दर्शनस्पर्शपादशौचासनादिभिः॥",
            meaningHindi = "जिन पूज्य संतों और भक्तों के स्मरण मात्र से घर तुरंत पवित्र हो जाते हैं, उनके दर्शन और सत्कार से कितना अधिक कल्याण होता है!",
            source = "श्रीमद्भागवत महापुराण (१.१९.३३)"
        )
    )

    fun shlokaForToday(calendar: Calendar = SadhanaAndReminderUtils.istCalendar()): DailyShloka {
        val index = (calendar.get(Calendar.DAY_OF_WEEK) - Calendar.SUNDAY).coerceIn(0, shlokas.lastIndex)
        return shlokas[index]
    }

    fun formattedIstDateLabel(calendar: Calendar = SadhanaAndReminderUtils.istCalendar()): String {
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val month = SadhanaAndReminderUtils.hindiMonthName(calendar.get(Calendar.MONTH))
        val year = calendar.get(Calendar.YEAR)
        return "$day $month $year"
    }

    fun buildShareText(
        panchang: PanchangInfo,
        profile: UserProfile,
        dateLabel: String = formattedIstDateLabel(),
        shloka: DailyShloka = shlokaForToday()
    ): String = buildString {
        appendLine("॥ श्री गणेशाय नमः ॥")
        appendLine("🌅 *आज का शुभ पंचांग* ($dateLabel)")
        appendLine("━━━━━━━━━━━━━━━━")
        appendLine("📅 *संवत्सर:* ${panchang.samvatsaraName}")
        appendLine("🗓 *विक्रम संवत्:* ${panchang.vikramSamvat} | *शक संवत्:* ${panchang.shakaSamvatsara}")
        appendLine("🌙 *मास:* ${panchang.lunarMonth}")
        appendLine("🌓 *पक्ष:* ${panchang.paksha}")
        appendLine("✨ *तिथि:* ${panchang.tithi}")
        appendLine("☀️ *वार:* ${panchang.vara}")
        appendLine("⭐ *नक्षत्र:* ${panchang.nakshatra}")
        appendLine("🔱 *योग:* ${panchang.yoga} | *करण:* ${panchang.karana}")
        appendLine("━━━━━━━━━━━━━━━━")
        appendLine("🕉 *आज का पावन श्लोक*")
        appendLine(shloka.sanskrit)
        appendLine()
        appendLine("*भावार्थ:* ${shloka.meaningHindi}")
        appendLine("— ${shloka.source}")
        appendLine()
        if (profile.city.isNotBlank() || profile.state.isNotBlank()) {
            val loc = listOf(profile.city, profile.state).filter { it.isNotBlank() }.joinToString(", ")
            appendLine("📍 क्षेत्र: $loc")
        }
        append("🙏 *आपका दिन शुभ एवं मंगलमय हो!* (नित्य पूजा ऐप)")
    }

    fun shareText(
        context: Context,
        panchang: PanchangInfo,
        profile: UserProfile,
        dateLabel: String = formattedIstDateLabel(),
        shloka: DailyShloka = shlokaForToday()
    ) {
        val text = buildShareText(panchang, profile, dateLabel, shloka)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "आज का शुभ पंचांग - $dateLabel")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        val chooser = Intent.createChooser(intent, "आज का शुभ पंचांग शेयर करें").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(chooser)
    }

    fun shareImageCard(
        context: Context,
        panchang: PanchangInfo,
        profile: UserProfile,
        dateLabel: String = formattedIstDateLabel(),
        shloka: DailyShloka = shlokaForToday()
    ) {
        val shareText = buildShareText(panchang, profile, dateLabel, shloka)
        runCatching {
            val bitmap = renderPanchangBitmap(panchang, profile, dateLabel, shloka)
            val cacheFolder = File(context.cacheDir, "shared_panchang").apply { mkdirs() }
            val imageFile = File(cacheFolder, "shubh_panchang.png")
            FileOutputStream(imageFile).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 95, out)
            }
            bitmap.recycle()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                imageFile
            )
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, shareText)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(intent, "पंचांग कार्ड शेयर करें").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
        }.onFailure {
            shareText(context, panchang, profile, dateLabel, shloka)
        }
    }

    private fun renderPanchangBitmap(
        panchang: PanchangInfo,
        profile: UserProfile,
        dateLabel: String,
        shloka: DailyShloka
    ): Bitmap {
        val width = 1080
        val height = 1350
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Warm saffron-to-parchment sacred gradient background
        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, 0f, height.toFloat(),
                intArrayOf(
                    Color.rgb(122, 28, 12),
                    Color.rgb(176, 62, 16),
                    Color.rgb(255, 244, 224),
                    Color.rgb(255, 236, 204)
                ),
                floatArrayOf(0f, 0.24f, 0.28f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        // Outer ornamental gold border
        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.rgb(214, 162, 48)
            strokeWidth = 10f
        }
        canvas.drawRoundRect(RectF(28f, 28f, width - 28f, height - 28f), 40f, 40f, borderPaint)

        val innerBorderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.argb(130, 214, 162, 48)
            strokeWidth = 3f
        }
        canvas.drawRoundRect(RectF(46f, 46f, width - 46f, height - 46f), 32f, 32f, innerBorderPaint)

        // Header text on deep maroon-saffron band
        val omPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(255, 226, 138)
            textSize = 44f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        canvas.drawText("॥ श्री गणेशाय नमः ॥", width / 2f, 124f, omPaint)

        val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(255, 248, 230)
            textSize = 68f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("आज का शुभ पंचांग", width / 2f, 216f, titlePaint)

        val datePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(255, 220, 150)
            textSize = 36f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("$dateLabel · भारतीय मानक समय (IST)", width / 2f, 280f, datePaint)

        // White-gold rounded Panchang card panel
        val cardRect = RectF(72f, 396f, width - 72f, 820f)
        val cardFill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(255, 252, 244)
        }
        val cardStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            color = Color.rgb(218, 165, 58)
            strokeWidth = 4f
        }
        canvas.drawRoundRect(cardRect, 28f, 28f, cardFill)
        canvas.drawRoundRect(cardRect, 28f, 28f, cardStroke)

        val rows = listOf(
            "संवत्सर" to "${panchang.samvatsaraName} · वि.सं. ${panchang.vikramSamvat}",
            "मास / पक्ष" to "${panchang.lunarMonth} · ${panchang.paksha}",
            "तिथि" to panchang.tithi,
            "वार" to panchang.vara,
            "नक्षत्र" to panchang.nakshatra,
            "योग / करण" to "${panchang.yoga} · ${panchang.karana}"
        )

        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(142, 48, 12)
            textSize = 32f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val valuePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(52, 32, 16)
            textSize = 32f
        }
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.argb(60, 178, 122, 40)
            strokeWidth = 2f
        }

        var rowY = 468f
        rows.forEachIndexed { idx, (label, value) ->
            canvas.drawText(label, 112f, rowY, labelPaint)
            canvas.drawText(value.take(40), 340f, rowY, valuePaint)
            if (idx < rows.lastIndex) {
                canvas.drawLine(108f, rowY + 20f, width - 108f, rowY + 20f, dividerPaint)
            }
            rowY += 66f
        }

        // Shloka Card Panel
        val shlokaRect = RectF(72f, 860f, width - 72f, 1212f)
        val shlokaFill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(255, 241, 212)
        }
        canvas.drawRoundRect(shlokaRect, 28f, 28f, shlokaFill)
        canvas.drawRoundRect(shlokaRect, 28f, 28f, cardStroke)

        val shlokaHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(142, 34, 14)
            textSize = 30f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        canvas.drawText("॥ आज का पावन श्लोक ॥", width / 2f, 916f, shlokaHeaderPaint)

        val sanskritPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(88, 24, 12)
            textSize = 32f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
        }
        val shlokaLayout = StaticLayout.Builder
            .obtain(shloka.sanskrit, 0, shloka.sanskrit.length, sanskritPaint, width - 220)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(6f, 1.15f)
            .build()
        canvas.save()
        canvas.translate(110f, 940f)
        shlokaLayout.draw(canvas)
        canvas.restore()

        val meaningTop = 960f + shlokaLayout.height
        val meaningPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(74, 48, 26)
            textSize = 26f
        }
        val meaningText = "${shloka.meaningHindi} (${shloka.source})"
        val meaningLayout = StaticLayout.Builder
            .obtain(meaningText, 0, meaningText.length, meaningPaint, width - 220)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(4f, 1.12f)
            .build()
        canvas.save()
        canvas.translate(110f, meaningTop.coerceAtMost(1110f))
        meaningLayout.draw(canvas)
        canvas.restore()

        // Footer blessing
        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(122, 42, 16)
            textSize = 28f
            textAlign = Paint.Align.CENTER
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
        }
        val locationSuffix = listOf(profile.city, profile.state)
            .filter { it.isNotBlank() }
            .joinToString(", ")
            .let { if (it.isNotBlank()) " · $it" else "" }
        canvas.drawText(
            "🙏 आपका दिन शुभ हो · नित्य पूजा ऐप$locationSuffix",
            width / 2f,
            1280f,
            footerPaint
        )

        return bitmap
    }
}
