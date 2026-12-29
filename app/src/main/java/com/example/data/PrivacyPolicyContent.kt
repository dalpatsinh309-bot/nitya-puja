package com.example.data

data class PrivacyPolicySection(
    val id: String,
    val number: Int,
    val title: String,
    val hindiSummary: String,
    val bodyParagraphs: List<String> = emptyList(),
    val bullets: List<PrivacyPolicyBullet> = emptyList()
)

data class PrivacyPolicyBullet(
    val heading: String,
    val text: String
)

object PrivacyPolicyContent {
    const val APP_TITLE: String = "Privacy Policy for Nitya Puja (नित्य पूजा)"
    const val EFFECTIVE_DATE: String = "December 2026"
    const val EFFECTIVE_DATE_HINDI: String = "दिसंबर २०२६"
    const val DEVELOPER_NAME: String = "Nitya Puja App Team (नित्य पूजा)"
    const val DEVELOPER_LOCATION: String = "India"
    const val CONTACT_EMAIL_PLACEHOLDER: String = "[अपना ईमेल पता यहाँ लिखें]"

    const val CURRENT_BUILD_OFFLINE_NOTE: String =
        "वर्तमान संस्करण की स्थिति: यह ऐप अभी बिना INTERNET अनुमति (Zero Internet Permission) के 100% ऑफ़लाइन संचालित होता है और इसमें अभी कोई सक्रिय विज्ञापन SDK नहीं जुड़ा है। भविष्य में Google AdMob जोड़े जाने पर उपरोक्त नीति लागू होगी।"

    val sections: List<PrivacyPolicySection> = listOf(
        PrivacyPolicySection(
            id = "introduction",
            number = 1,
            title = "1. Introduction",
            hindiSummary = "परिचय — आपकी व्यक्तिगत व पारिवारिक जानकारी की सुरक्षा हमारी प्राथमिकता है।",
            bodyParagraphs = listOf(
                "Welcome to Nitya Puja (नित्य पूजा). We respect your privacy and are committed to protecting your personal and family information. This Privacy Policy explains how information is handled when you use our mobile application."
            )
        ),
        PrivacyPolicySection(
            id = "local_storage",
            number = 2,
            title = "2. Information Collection and Local Storage",
            hindiSummary = "डेटा संग्रह व 100% स्थानीय (ऑफ़लाइन) स्टोरेज — आपका डेटा केवल आपके फ़ोन में ही रहता है।",
            bullets = listOf(
                PrivacyPolicyBullet(
                    heading = "Personal & Family Profile Data",
                    text = "To generate personalized Sankalpa mantras, Panchang details, and family Tithi reminders, the app allows you to enter details such as your Name, Gotra, State/City, Guru/Ishta Devta, Kuldevta/Kuldevi, and ancestral lineage (Vanshavali)."
                ),
                PrivacyPolicyBullet(
                    heading = "100% Local Storage",
                    text = "All personal, family, and spiritual details you enter are stored locally on your own device (Local Storage). We do not upload, sell, rent, or store your personal or family data on any external cloud server."
                ),
                PrivacyPolicyBullet(
                    heading = "Location Information",
                    text = "Approximate location or user-selected city/state is used solely to calculate accurate local Indian Standard Time (IST) Panchang, sunrise/sunset timings, and regional festivals."
                )
            )
        ),
        PrivacyPolicySection(
            id = "ads_third_party",
            number = 3,
            title = "3. Third-Party Services & Advertisements (Google AdMob)",
            hindiSummary = "तृतीय-पक्ष सेवाएँ व विज्ञापन (Google AdMob) — भविष्य में निःशुल्क सेवा हेतु संभावित विज्ञापन।",
            bullets = listOf(
                PrivacyPolicyBullet(
                    heading = "Free Access",
                    text = "To keep the app free for all devotees, we may display advertisements provided by Google AdMob."
                ),
                PrivacyPolicyBullet(
                    heading = "Advertising Data & Control",
                    text = "Google AdMob may collect device identifiers (such as Advertising ID) and basic usage data in accordance with Google’s Privacy Policy to show relevant ads. You can manage your ad preferences through your Google Account settings."
                )
            )
        ),
        PrivacyPolicySection(
            id = "audio_tts",
            number = 4,
            title = "4. Audio & Text-to-Speech (TTS)",
            hindiSummary = "ऑडियो व टेक्स्ट-टू-स्पीच — आपकी कोई भी वॉइस रिकॉर्डिंग संग्रहीत नहीं की जाती।",
            bullets = listOf(
                PrivacyPolicyBullet(
                    heading = "Built-in Device TTS",
                    text = "The app uses your device’s built-in Text-to-Speech (TTS) engine to recite Sanskrit shlokas and Hindi meanings. No voice recordings of the user are collected or stored."
                )
            )
        ),
        PrivacyPolicySection(
            id = "children_privacy",
            number = 5,
            title = "5. Children’s Privacy (Bal Sanskar Kendra)",
            hindiSummary = "बाल गोपनीयता (बाल संस्कार केंद्र) — अभिभावकों के मार्गदर्शन में सुरक्षित सांस्कृतिक शिक्षा।",
            bullets = listOf(
                PrivacyPolicyBullet(
                    heading = "Family-Safe Learning",
                    text = "Our 'Bal Sanskar Kendra' section is designed for educational and cultural learning under parental guidance. We do not knowingly collect any personally identifiable information from children online."
                )
            )
        ),
        PrivacyPolicySection(
            id = "data_deletion",
            number = 6,
            title = "6. Data Deletion & User Control",
            hindiSummary = "डेटा हटाना व पूर्ण नियंत्रण — आप कभी भी अपनी जानकारी बदल या मिटा सकते हैं।",
            bullets = listOf(
                PrivacyPolicyBullet(
                    heading = "Full User Control",
                    text = "Since all your profile data is stored locally on your phone, you have full control over it. You can edit or delete your information at any time within the app or by clearing the app data/uninstalling the app."
                )
            )
        ),
        PrivacyPolicySection(
            id = "contact_us",
            number = 7,
            title = "7. Contact Us",
            hindiSummary = "संपर्क सूत्र — किसी भी प्रश्न या सुझाव हेतु नीचे दिए गए विवरण पर संपर्क करें।",
            bodyParagraphs = listOf(
                "If you have any questions or suggestions regarding this Privacy Policy or the Nitya Puja app, please contact us at:"
            ),
            bullets = listOf(
                PrivacyPolicyBullet(heading = "Developer / Publisher", text = DEVELOPER_NAME),
                PrivacyPolicyBullet(heading = "Location", text = DEVELOPER_LOCATION),
                PrivacyPolicyBullet(heading = "Email", text = CONTACT_EMAIL_PLACEHOLDER)
            )
        )
    )

    fun fullPlainText(contactEmail: String = CONTACT_EMAIL_PLACEHOLDER): String = buildString {
        appendLine(APP_TITLE)
        appendLine("Effective Date: $EFFECTIVE_DATE")
        appendLine()
        sections.forEach { section ->
            appendLine(section.title)
            section.bodyParagraphs.forEach { paragraph ->
                appendLine(paragraph)
            }
            section.bullets.forEach { bullet ->
                val text = if (bullet.heading == "Email") contactEmail else bullet.text
                if (section.number == 7) {
                    appendLine("• ${bullet.heading}: $text")
                } else {
                    appendLine("• ${bullet.heading}: $text")
                }
            }
            appendLine()
        }
    }.trim()
}
