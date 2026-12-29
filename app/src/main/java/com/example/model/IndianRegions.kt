package com.example.model

/**
 * Geographic grouping for India's 28 States and 8 Union Territories.
 */
enum class RegionZone(val hindiLabel: String, val englishLabel: String) {
    NORTH("उत्तर भारत", "North"),
    WEST("पश्चिम भारत", "West"),
    CENTRAL("मध्य भारत", "Central"),
    EAST("पूर्व भारत", "East"),
    SOUTH("दक्षिण भारत", "South"),
    NORTH_EAST("पूर्वोत्तर भारत (अष्टलक्ष्मी)", "North-East"),
    UNION_TERRITORY("केंद्र शासित प्रदेश", "Union Territories");

    val displayHeader: String
        get() = "$hindiLabel ($englishLabel)"
}

/**
 * Authentic traditional regional Panchang & Samvat systems of India.
 */
enum class RegionalPanchangSystem(
    val systemKey: String,
    val labelHindi: String,
    val labelEnglish: String,
    val isAmantaLunar: Boolean,
    val descriptionHindi: String
) {
    PURNIMANTA_VIKRAM(
        systemKey = "पूर्णिमान्त प्रणाली",
        labelHindi = "पूर्णिमान्त विक्रम संवत्",
        labelEnglish = "Purnimanta Vikram Samvat",
        isAmantaLunar = false,
        descriptionHindi = "मास पूर्णिमा को समाप्त होता है (उत्तर, मध्य एवं पूर्वी भारत परंपरा)।"
    ),
    AMANTA_VIKRAM_SHAKA(
        systemKey = "अमान्त प्रणाली",
        labelHindi = "अमान्त विक्रम / शक संवत्",
        labelEnglish = "Amanta Vikram / Shaka Samvat",
        isAmantaLunar = true,
        descriptionHindi = "मास अमावस्या को समाप्त होता है (महाराष्ट्र, गुजरात, गोवा, कर्नाटक, आंध्र, तेलंगाना)।"
    ),
    BANGABDA(
        systemKey = "बङ्गाब्द (बंगाली पञ्जिका)",
        labelHindi = "बङ्गाब्द (बंगाली पञ्जिका)",
        labelEnglish = "Bangabda (Bengali Panjika)",
        isAmantaLunar = true,
        descriptionHindi = "सौर मेष संक्रांति (पोहेला बैसाख) से नववर्ष आरंभ (पश्चिम बंगाल, त्रिपुरा, बराक घाटी असम)।"
    ),
    BHASKARABDA(
        systemKey = "भास्कराब्द (असमिया पञ्जिका)",
        labelHindi = "भास्कराब्द (असमिया पञ्जिका)",
        labelEnglish = "Bhaskarabda / Assamese Panjika",
        isAmantaLunar = true,
        descriptionHindi = "सौर बोहाग बिहू / मेष संक्रांति से नववर्ष आरंभ (असम एवं पूर्वोत्तर राज्य)।"
    ),
    KOLLAM_ERA(
        systemKey = "कोल्लम् वर्ष (मलयालम)",
        labelHindi = "कोल्लम् वर्ष (मलयालम पञ्चाङ्गम्)",
        labelEnglish = "Kollam Era (Malayalam)",
        isAmantaLunar = true,
        descriptionHindi = "सौर सिंह संक्रांति (चिंगम् १) से नववर्ष आरंभ (केरल एवं लक्षद्वीप)।"
    ),
    TAMIL_PANCHANGAM(
        systemKey = "तमिळ पञ्चाङ्गम्",
        labelHindi = "तमिळ पञ्चाङ्गम् (सौर नववर्ष)",
        labelEnglish = "Tamil Panchangam",
        isAmantaLunar = true,
        descriptionHindi = "सौर चिथिरै पुत्ताण्डु (मेष संक्रांति) से ६०-वर्षीय संवत्सर क्रम (तमिलनाडु एवं पुडुचेरी)।"
    );

    val displayLabel: String
        get() = "$labelHindi ($labelEnglish)"
}

/**
 * Metadata for each of India's 28 States and 8 Union Territories (36 total).
 */
data class IndianRegion(
    val code: String,
    val englishName: String,
    val hindiName: String,
    val sanskritName: String,
    val zone: RegionZone,
    val isUnionTerritory: Boolean,
    val panchangSystem: RegionalPanchangSystem,
    val defaultCityHindi: String,
    val sampleCities: List<String>,
    val regionalNote: String = ""
) {
    val displayLabel: String
        get() = "$hindiName ($englishName)"

    val searchIndex: String
        get() = "$hindiName $englishName $sanskritName $code ${zone.hindiLabel} ${zone.englishLabel} ${panchangSystem.labelHindi} ${panchangSystem.labelEnglish}".lowercase()
}

/**
 * Complete, offline master registry of all 28 States and 8 Union Territories of India
 * with authentic Sanskrit names, regional Panchang systems, and city mappings for Sankalpa.
 */
object IndianRegions {

    val allRegions: List<IndianRegion> = listOf(
        // ==================== NORTH (5 States) ====================
        IndianRegion(
            code = "HP",
            englishName = "Himachal Pradesh",
            hindiName = "हिमाचल प्रदेश",
            sanskritName = "हिमाचल",
            zone = RegionZone.NORTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "शिमला",
            sampleCities = listOf("शिमला", "कांगड़ा", "कुल्लू", "मंडी", "धर्मशाला", "सोलन", "ऊना", "चंबा")
        ),
        IndianRegion(
            code = "UK",
            englishName = "Uttarakhand",
            hindiName = "उत्तराखंड",
            sanskritName = "उत्तराखण्ड",
            zone = RegionZone.NORTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "देहरादून",
            sampleCities = listOf("देहरादून", "हरिद्वार", "ऋषिकेश", "नैनीताल", "अल्मोड़ा", "चमोली", "उत्तराकाशी", "पिथौरागढ़")
        ),
        IndianRegion(
            code = "PB",
            englishName = "Punjab",
            hindiName = "पंजाब",
            sanskritName = "पञ्चनद (पंजाब)",
            zone = RegionZone.NORTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "अमृतसर",
            sampleCities = listOf("अमृतसर", "लुधियाना", "जालंधर", "पटियाला", "बठिंडा", "मोहाली", "होशियारपुर", "गुरदासपुर"),
            regionalNote = "नानकशाही व विक्रमी पंचांग परंपरा"
        ),
        IndianRegion(
            code = "HR",
            englishName = "Haryana",
            hindiName = "हरियाणा",
            sanskritName = "हरियाणा",
            zone = RegionZone.NORTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "कुरुक्षेत्र",
            sampleCities = listOf("कुरुक्षेत्र", "गुरुग्राम", "फरीदाबाद", "करनाल", "रोहतक", "हिसार", "अंबाला", "पानीपत")
        ),
        IndianRegion(
            code = "UP",
            englishName = "Uttar Pradesh",
            hindiName = "उत्तर प्रदेश",
            sanskritName = "उत्तरप्रदेश",
            zone = RegionZone.NORTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "वाराणसी (काशी)",
            sampleCities = listOf("वाराणसी (काशी)", "अयोध्या", "प्रयागराज", "मथुरा", "लखनऊ", "कानपुर", "गोरखपुर", "आगरा", "मेरठ")
        ),

        // ==================== WEST (4 States) ====================
        IndianRegion(
            code = "RJ",
            englishName = "Rajasthan",
            hindiName = "राजस्थान",
            sanskritName = "राजस्थान",
            zone = RegionZone.WEST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "उदयपुर",
            sampleCities = listOf("जयपुर", "उदयपुर", "जोधपुर", "चित्तौड़गढ़", "जैसलमेर", "बीकानेर", "अजमेर", "कोटा", "बाड़मेर")
        ),
        IndianRegion(
            code = "GJ",
            englishName = "Gujarat",
            hindiName = "गुजरात",
            sanskritName = "गुर्जर",
            zone = RegionZone.WEST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "अहमदाबाद",
            sampleCities = listOf("अहमदाबाद", "द्वारका", "सोमनाथ", "सूरत", "वडोदरा", "राजकोट", "भावनगर", "जामनगर", "भुज"),
            regionalNote = "गुजराती विक्रम संवत् कार्तिक शुक्ल प्रतिपदा से आरंभ होता है"
        ),
        IndianRegion(
            code = "MH",
            englishName = "Maharashtra",
            hindiName = "महाराष्ट्र",
            sanskritName = "महाराष्ट्र",
            zone = RegionZone.WEST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "पुणे",
            sampleCities = listOf("मुंबई", "पुणे", "नागपुर", "नासिक", "छत्रपति संभाजीनगर", "कोल्हापुर", "सतारा", "सोलापुर", "शिर्डी")
        ),
        IndianRegion(
            code = "GA",
            englishName = "Goa",
            hindiName = "गोवा",
            sanskritName = "गोमन्तक",
            zone = RegionZone.WEST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "पणजी",
            sampleCities = listOf("पणजी", "मडगांव", "वास्को", "पोंडा", "म्हापसा")
        ),

        // ==================== CENTRAL (2 States) ====================
        IndianRegion(
            code = "MP",
            englishName = "Madhya Pradesh",
            hindiName = "मध्य प्रदेश",
            sanskritName = "मध्यप्रदेश",
            zone = RegionZone.CENTRAL,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "उज्जैन (अवन्तिका)",
            sampleCities = listOf("उज्जैन (अवन्तिका)", "इंदौर", "भोपाल", "जबलपुर", "ग्वालियर", "ओंकारेश्वर", "सतना", "रीवा", "सागर")
        ),
        IndianRegion(
            code = "CG",
            englishName = "Chhattisgarh",
            hindiName = "छत्तीसगढ़",
            sanskritName = "छत्तीसगढ़",
            zone = RegionZone.CENTRAL,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "रायपुर",
            sampleCities = listOf("रायपुर", "बिलासपुर", "दुर्ग", "भिलाई", "राजनांदगांव", "जगदलपुर", "रतनपुर", "कोरबा")
        ),

        // ==================== EAST (4 States) ====================
        IndianRegion(
            code = "BR",
            englishName = "Bihar",
            hindiName = "बिहार",
            sanskritName = "विहार (मगध-मिथिला)",
            zone = RegionZone.EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "पटना (पाटलिपुत्र)",
            sampleCities = listOf("पटना (पाटलिपुत्र)", "गया", "दरभंगा", "मुजफ्फरपुर", "भागलपुर", "मधुबनी", "नालंदा", "बक्सर")
        ),
        IndianRegion(
            code = "JH",
            englishName = "Jharkhand",
            hindiName = "झारखंड",
            sanskritName = "झारखण्ड",
            zone = RegionZone.EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "देवघर",
            sampleCities = listOf("रांची", "देवघर", "जमशेदपुर", "धनबाद", "बोकारो", "हजारीबाग", "दुमका", "गिरिडीह")
        ),
        IndianRegion(
            code = "WB",
            englishName = "West Bengal",
            hindiName = "पश्चिम बंगाल",
            sanskritName = "वङ्ग",
            zone = RegionZone.EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BANGABDA,
            defaultCityHindi = "कोलकाता",
            sampleCities = listOf("कोलकाता", "नवद्वीप", "हावड़ा", "सिलीगुड़ी", "दुर्गापुर", "बर्धमान", "दार्जीलिंग", "तारापीठ"),
            regionalNote = "पोहेला बैसाख (मेष संक्रांति) से बङ्गाब्द नववर्ष"
        ),
        IndianRegion(
            code = "OD",
            englishName = "Odisha",
            hindiName = "ओडिशा",
            sanskritName = "उत्कल",
            zone = RegionZone.EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "पुरी (श्रीक्षेत्र)",
            sampleCities = listOf("पुरी (श्रीक्षेत्र)", "भुवनेश्वर", "कटक", "संबलपुर", "राउरकेला", "कोणार्क", "बरहमपुर", "बालासोर"),
            regionalNote = "उत्कल पञ्जिका (पूर्णिमान्त एवं सौर संक्रांति समन्वय)"
        ),

        // ==================== SOUTH (5 States) ====================
        IndianRegion(
            code = "KA",
            englishName = "Karnataka",
            hindiName = "कर्नाटक",
            sanskritName = "कर्णाटक",
            zone = RegionZone.SOUTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "बेंगलुरु",
            sampleCities = listOf("बेंगलुरु", "मैसूरु", "उडुपी", "शृंगेरी", "मंगलुरु", "हुब्बल्ली", "बेलगावी", "धर्मस्थल")
        ),
        IndianRegion(
            code = "KL",
            englishName = "Kerala",
            hindiName = "केरल",
            sanskritName = "केरल",
            zone = RegionZone.SOUTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.KOLLAM_ERA,
            defaultCityHindi = "तिरुवनंतपुरम",
            sampleCities = listOf("तिरुवनंतपुरम", "कोच्चि", "कोझिकोड", "गुरुवायूर", "त्रिशूर", "कोल्लम", "मदुरै-सीमा", "कन्नूर"),
            regionalNote = "मलयालम कोल्लम् वर्ष (चिंगम् १ / सिंह संक्रांति से)"
        ),
        IndianRegion(
            code = "TN",
            englishName = "Tamil Nadu",
            hindiName = "तमिलनाडु",
            sanskritName = "द्रविड (तमिळनाडु)",
            zone = RegionZone.SOUTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.TAMIL_PANCHANGAM,
            defaultCityHindi = "चेन्नई",
            sampleCities = listOf("चेन्नई", "मदुरै", "कांचीपुरम", "रामेश्वरम", "तंजावुर", "कोयंबटूर", "तिरुचिरापल्ली", "चिदंबरम"),
            regionalNote = "सौर तमिळ पञ्चाङ्गम् (चिथिरै पुत्ताण्डु से)"
        ),
        IndianRegion(
            code = "AP",
            englishName = "Andhra Pradesh",
            hindiName = "आंध्र प्रदेश",
            sanskritName = "आन्ध्र",
            zone = RegionZone.SOUTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "तिरुपति",
            sampleCities = listOf("तिरुपति", "विजयवाड़ा", "विशाखापत्तनम", "श्रीशैलम", "गुंटूर", "राजमहेंद्रवरम", "अमरावती", "काकीनाडा")
        ),
        IndianRegion(
            code = "TS",
            englishName = "Telangana",
            hindiName = "तेलंगाना",
            sanskritName = "तैलङ्ग",
            zone = RegionZone.SOUTH,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "हैदराबाद",
            sampleCities = listOf("हैदराबाद", "वारंगल", "भद्राचलम", "करीमनगर", "निजामाबाद", "यादाद्रि", "खम्मम")
        ),

        // ==================== NORTH-EAST (8 States) ====================
        IndianRegion(
            code = "AS",
            englishName = "Assam",
            hindiName = "असम",
            sanskritName = "कामरूप (असम)",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "गुवाहाटी",
            sampleCities = listOf("गुवाहाटी", "सिलचर (बराक घाटी)", "डिब्रूगढ़", "जोरहाट", "तेजपुर", "माजुली", "करीमगंज (बराक घाटी)", "हैलाकांडी (बराक घाटी)"),
            regionalNote = "ब्रह्मपुत्र घाटी में भास्कराब्द; बराक घाटी (सिलचर/करीमगंज/हैलाकांडी) में बङ्गाब्द स्वतः लागू"
        ),
        IndianRegion(
            code = "AR",
            englishName = "Arunachal Pradesh",
            hindiName = "अरुणाचल प्रदेश",
            sanskritName = "अरुणाचल",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "ईटानगर",
            sampleCities = listOf("ईटानगर", "तवांग", "परशुराम कुंड", "पासीघाट", "जीरो", "बोमडिला")
        ),
        IndianRegion(
            code = "MN",
            englishName = "Manipur",
            hindiName = "मणिपुर",
            sanskritName = "मणिपुर",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "इंफाल",
            sampleCities = listOf("इंफाल", "विष्णुपुर", "चुराचांदपुर", "थौबल", "उखरुल")
        ),
        IndianRegion(
            code = "ML",
            englishName = "Meghalaya",
            hindiName = "मेघालय",
            sanskritName = "मेघालय",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "शिलांग",
            sampleCities = listOf("शिलांग", "तुरा", "चेरापूंजी", "जोवाई", "नोंगपोह")
        ),
        IndianRegion(
            code = "MZ",
            englishName = "Mizoram",
            hindiName = "मिजोरम",
            sanskritName = "मिजोरम",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "आइजोल",
            sampleCities = listOf("आइजोल", "लुंगलेई", "चम्फाई", "कोलासिब")
        ),
        IndianRegion(
            code = "NL",
            englishName = "Nagaland",
            hindiName = "नागालैंड",
            sanskritName = "नागालैण्ड",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "कोहिमा",
            sampleCities = listOf("कोहिमा", "दीमापुर", "मोकोकचुंग", "वोखा")
        ),
        IndianRegion(
            code = "TR",
            englishName = "Tripura",
            hindiName = "त्रिपुरा",
            sanskritName = "त्रिपुरा",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BANGABDA,
            defaultCityHindi = "अगरतला",
            sampleCities = listOf("अगरतला", "उदयपुर (माताबाड़ी)", "धर्मनगर", "कैलाशहर", "अम्बासा"),
            regionalNote = "त्रिपुरा में बङ्गाब्द / त्रिपुराब्द पञ्जिका परंपरा"
        ),
        IndianRegion(
            code = "SK",
            englishName = "Sikkim",
            hindiName = "सिक्किम",
            sanskritName = "सिक्किम",
            zone = RegionZone.NORTH_EAST,
            isUnionTerritory = false,
            panchangSystem = RegionalPanchangSystem.BHASKARABDA,
            defaultCityHindi = "गंगटोक",
            sampleCities = listOf("गंगटोक", "नामची", "पेलिंग", "मंगन", "ग्यालशिंग")
        ),

        // ==================== UNION TERRITORIES (8 UTs) ====================
        IndianRegion(
            code = "DL",
            englishName = "Delhi NCT",
            hindiName = "दिल्ली",
            sanskritName = "इन्द्रप्रस्थ (दिल्ली)",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "नई दिल्ली",
            sampleCities = listOf("नई दिल्ली", "पुरानी दिल्ली", "द्वारका", "रोहिणी", "शाहदरा", "महरौली")
        ),
        IndianRegion(
            code = "JK",
            englishName = "Jammu and Kashmir",
            hindiName = "जम्मू और कश्मीर",
            sanskritName = "जम्बू-कश्मीर",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "जम्मू",
            sampleCities = listOf("जम्मू", "कटरा (वैष्णो देवी)", "श्रीनगर", "उधमपुर", "अनंतनाग", "सांबा", "कठुआ")
        ),
        IndianRegion(
            code = "LA",
            englishName = "Ladakh",
            hindiName = "लद्दाख",
            sanskritName = "लद्दाख",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "लेह",
            sampleCities = listOf("लेह", "कारगिल", "नुब्रा", "ज़ांस्कर")
        ),
        IndianRegion(
            code = "CH",
            englishName = "Chandigarh",
            hindiName = "चंडीगढ़",
            sanskritName = "चण्डीगढ़",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "चंडीगढ़",
            sampleCities = listOf("चंडीगढ़", "मनीमाजरा")
        ),
        IndianRegion(
            code = "PY",
            englishName = "Puducherry",
            hindiName = "पुडुचेरी",
            sanskritName = "पुडुचेरी",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.TAMIL_PANCHANGAM,
            defaultCityHindi = "पुडुचेरी",
            sampleCities = listOf("पुडुचेरी", "कराइकल", "माहे", "यनम")
        ),
        IndianRegion(
            code = "DN",
            englishName = "Dadra and Nagar Haveli and Daman and Diu",
            hindiName = "दादरा और नगर हवेली तथा दमन और दीव",
            sanskritName = "दादरा-नगरहवेली-दमन-दीव",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.AMANTA_VIKRAM_SHAKA,
            defaultCityHindi = "सिलवासा",
            sampleCities = listOf("सिलवासा", "दमन", "दीव")
        ),
        IndianRegion(
            code = "AN",
            englishName = "Andaman and Nicobar Islands",
            hindiName = "अंडमान और निकोबार द्वीप समूह",
            sanskritName = "अण्डमान-निकोबार द्वीपसमूह",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.PURNIMANTA_VIKRAM,
            defaultCityHindi = "श्री विजय पुरम (पोर्ट ब्लेयर)",
            sampleCities = listOf("श्री विजय पुरम (पोर्ट ब्लेयर)", "स्वराज द्वीप", "कार निकोबार", "दिगलीपुर")
        ),
        IndianRegion(
            code = "LD",
            englishName = "Lakshadweep",
            hindiName = "लक्षद्वीप",
            sanskritName = "लक्षद्वीप",
            zone = RegionZone.UNION_TERRITORY,
            isUnionTerritory = true,
            panchangSystem = RegionalPanchangSystem.KOLLAM_ERA,
            defaultCityHindi = "कवरत्ती",
            sampleCities = listOf("कवरत्ती", "अगत्ती", "मिनिकॉय", "अंद्रोत")
        )
    )

    val statesOnly: List<IndianRegion> = allRegions.filter { !it.isUnionTerritory }
    val unionTerritoriesOnly: List<IndianRegion> = allRegions.filter { it.isUnionTerritory }

    fun groupedRegions(): List<Pair<RegionZone, List<IndianRegion>>> =
        RegionZone.entries.mapNotNull { zone ->
            val items = allRegions.filter { it.zone == zone }
            if (items.isEmpty()) null else zone to items
        }

    fun search(query: String): List<IndianRegion> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return allRegions
        return allRegions.filter { it.searchIndex.contains(trimmed) }
    }

    /**
     * Resolves a user-saved state string (Hindi, English, legacy alias, or combined display label)
     * to its canonical [IndianRegion].
     */
    fun findRegion(rawState: String): IndianRegion? {
        val trimmed = rawState.trim()
        if (trimmed.isEmpty()) return null
        val lower = trimmed.lowercase()

        // Exact matches first
        allRegions.firstOrNull {
            it.hindiName.equals(trimmed, ignoreCase = true) ||
                it.englishName.equals(trimmed, ignoreCase = true) ||
                it.displayLabel.equals(trimmed, ignoreCase = true) ||
                it.sanskritName.equals(trimmed, ignoreCase = true) ||
                it.code.equals(trimmed, ignoreCase = true)
        }?.let { return it }

        // Common legacy aliases present in older profiles or catalogs
        val aliasCode = when {
            lower.contains("मध्यप्रदेश") || lower.contains("मध्य प्रदेश") || lower.contains("madhya") -> "MP"
            lower.contains("छत्तीसगढ़") || lower.contains("छत्तीसगढ") || lower.contains("chhattisgarh") -> "CG"
            lower.contains("उत्तरप्रदेश") || lower.contains("उत्तर प्रदेश") || lower.contains("uttar pradesh") -> "UP"
            lower.contains("उत्तराखंड") || lower.contains("उत्तराखण्ड") || lower.contains("uttarakhand") -> "UK"
            lower.contains("ओडिशा") || lower.contains("उत्कल") || lower.contains("odisha") || lower.contains("orissa") -> "OD"
            lower.contains("आंध्र") || lower.contains("आन्ध्र") || lower.contains("andhra") -> "AP"
            lower.contains("तेलंगाना") || lower.contains("तैलंग") || lower.contains("telangana") -> "TS"
            lower.contains("जम्मू") || lower.contains("कश्मीर") || lower.contains("jammu") || lower.contains("kashmir") -> "JK"
            lower.contains("बंगाल") || lower.contains("bengal") -> "WB"
            lower.contains("दादरा") || lower.contains("दमन") || lower.contains("dadra") || lower.contains("daman") -> "DN"
            lower.contains("अंडमान") || lower.contains("अण्डमान") || lower.contains("andaman") -> "AN"
            lower.contains("लक्षद्वीप") || lower.contains("lakshadweep") -> "LD"
            lower.contains("पुडुचेरी") || lower.contains("पांडिचेरी") || lower.contains("puducherry") || lower.contains("pondicherry") -> "PY"
            lower.contains("दिल्ली") || lower.contains("इन्द्रप्रस्थ") || lower.contains("delhi") -> "DL"
            lower.contains("लद्दाख") || lower.contains("ladakh") -> "LA"
            lower.contains("चंडीगढ़") || lower.contains("चण्डीगढ़") || lower.contains("chandigarh") -> "CH"
            lower.contains("पंजाब / हरियाणा") -> "PB"
            else -> null
        }
        if (aliasCode != null) {
            return allRegions.firstOrNull { it.code == aliasCode }
        }

        // Substring fallback (prefer longest match so "अरुणाचल प्रदेश" beats partial names)
        return allRegions
            .sortedByDescending { it.hindiName.length }
            .firstOrNull {
                lower.contains(it.hindiName.lowercase()) ||
                    lower.contains(it.englishName.lowercase())
            }
    }

    /**
     * Resolves the authentic regional Panchang system for a State/UT (and optional city,
     * supporting Barak Valley of Assam using Bangabda / Bengali Panjika).
     */
    fun getPanchangSystemForLocation(rawState: String, rawCity: String = ""): RegionalPanchangSystem {
        val region = findRegion(rawState) ?: return RegionalPanchangSystem.PURNIMANTA_VIKRAM
        if (region.code == "AS") {
            val cityLower = rawCity.trim().lowercase()
            if (cityLower.contains("बराक") ||
                cityLower.contains("सिलचर") ||
                cityLower.contains("करीमगंज") ||
                cityLower.contains("हैलाकांडी") ||
                cityLower.contains("barak") ||
                cityLower.contains("silchar") ||
                cityLower.contains("karimganj") ||
                cityLower.contains("hailakandi")
            ) {
                return RegionalPanchangSystem.BANGABDA
            }
        }
        return region.panchangSystem
    }

    /**
     * Returns clean Sanskrit province name for Vedic Sankalpa recitation.
     */
    fun sanskritStateName(rawState: String): String {
        val trimmed = rawState.trim()
        if (trimmed.isEmpty()) return "भारतवर्ष"
        return findRegion(trimmed)?.sanskritName ?: trimmed
    }

    /**
     * Returns Sanskritized city/district name for Sankalpa recitation where known,
     * preserving custom user-entered villages/towns cleanly.
     */
    fun sanskritCityName(rawCity: String): String {
        val trimmed = rawCity.trim()
        if (trimmed.isEmpty()) return "पुण्य"
        val lower = trimmed.lowercase()
        val mapped = citySanskritMap.entries.firstOrNull { (key, _) ->
            lower == key.lowercase()
        }?.value
        return mapped ?: trimmed
    }

    private val citySanskritMap: Map<String, String> = mapOf(
        "varanasi" to "वाराणसी (काशी)",
        "banaras" to "काशी",
        "ayodhya" to "अयोध्या",
        "prayagraj" to "प्रयागराज",
        "allahabad" to "प्रयागराज",
        "mathura" to "मथुरा",
        "ujjain" to "उज्जयिनी (अवन्तिका)",
        "indore" to "इन्दौर",
        "bhopal" to "भोपाल",
        "raipur" to "रायपुर",
        "durg" to "दुर्ग",
        "kumhari" to "कुम्हारी (दुर्ग)",
        "bilaspur" to "बिलासपुर",
        "jaipur" to "जयपुर",
        "udaipur" to "उदयपुर",
        "jodhpur" to "जोधपुर",
        "ahmedabad" to "अहमदाबाद (कर्णावती)",
        "dwarka" to "द्वारका",
        "somnath" to "सोमनाथ",
        "mumbai" to "मुम्बई",
        "pune" to "पुणे (पुण्यपत्तन)",
        "nashik" to "नासिक",
        "nagpur" to "नागपुर",
        "kolkata" to "कोलकाता",
        "calcutta" to "कोलकाता",
        "puri" to "पुरी (श्रीक्षेत्र)",
        "bhubaneswar" to "भुवनेश्वर",
        "patna" to "पाटलिपुत्र (पटना)",
        "gaya" to "गया",
        "ranchi" to "रांची",
        "deoghar" to "देवघर",
        "guwahati" to "गुवाहाटी (प्राग्ज्योतिषपुर)",
        "silchar" to "सिलचर (बराक घाटी)",
        "agartala" to "अगरतला",
        "imphal" to "इंफाल",
        "shillong" to "शिलांग",
        "aizawl" to "आइजोल",
        "kohima" to "कोहिमा",
        "itanagar" to "ईटानगर",
        "gangtok" to "गंगटोक",
        "bengaluru" to "बेंगलुरु",
        "bangalore" to "बेंगलुरु",
        "mysuru" to "मैसूरु",
        "chennai" to "चेन्नई",
        "madurai" to "मदुरै",
        "kanchipuram" to "कांचीपुरम",
        "rameswaram" to "रामेश्वरम्",
        "hyderabad" to "भाग्यनगर (हैदराबाद)",
        "tirupati" to "तिरुपति",
        "thiruvananthapuram" to "तिरुवनन्तपुरम",
        "kochi" to "कोच्चि",
        "delhi" to "इन्द्रप्रस्थ (दिल्ली)",
        "new delhi" to "इन्द्रप्रस्थ (नवदिल्ली)",
        "jammu" to "जम्बू",
        "srinagar" to "श्रीनगर",
        "leh" to "लेह",
        "chandigarh" to "चण्डीगढ़",
        "puducherry" to "पुडुचेरी",
        "panaji" to "पणजी",
        "shimla" to "शिमला",
        "dehradun" to "देहरादून",
        "haridwar" to "हरिद्वार",
        "rishikesh" to "ऋषिकेश",
        "amritsar" to "अमृतसर",
        "kurukshetra" to "कुरुक्षेत्र",
        "silvassa" to "सिलवासा",
        "daman" to "दमन",
        "diu" to "दीव",
        "port blair" to "श्री विजय पुरम",
        "kavaratti" to "कवरत्ती"
    )
}
