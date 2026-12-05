package com.example.data.seed

import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import kotlin.math.roundToInt

object BannerPrintingSeed {
    private const val MATERIALS = "Normal Flex 240 GSM,Star Flex 340 GSM,Blackout Vinyl,Backlit Flex,Matte Canvas Banner"
    private const val QUALITIES = "Standard 720 DPI,HD 1440 DPI,Ultra-HD Eco-Solvent 2880 DPI"

    fun getProducts(): List<ProductEntity> {
        val specs = listOf(
            // 10 explicitly requested sizes: 1x1, 2x1, 3x2, 4x2, 5x2, 6x3, 8x4, 10x4, 12x5, 15x5
            BannerSpec("Birthday Banners", "Mini Square Birthday Welcome Banner", "मिनी स्क्वायर बर्थडे बैनर",
                "Compact square birthday flex ideal for cake tables and home entry doors with brass eyelets.", 1.0, 1.0, "banner_birthday", true),
            BannerSpec("Happy Birthday Banners", "Classic Strip Happy Birthday Banner", "क्लासिक हैप्पी बर्थडे बैनर",
                "Crisp horizontal Happy Birthday banner with photo collage space and vibrant gold-black theme.", 2.0, 1.0, "banner_birthday", false),
            BannerSpec("Shop Opening Banners", "Grand Opening Ribbon-Cut Shop Banner", "ग्रैंड ओपनिंग शॉप बैनर",
                "High-visibility storefront opening banner engineered with weatherproof UV-resistant inks.", 3.0, 2.0, "banner_shop", true),
            BannerSpec("Business Advertisement Banners", "Street-Front Business Promo Flex", "बिजनेस प्रोमो फ्लेक्स बैनर",
                "Sharp typography advertisement banner built for showrooms, clinics, and service outlets.", 4.0, 2.0, "banner_business", false),
            BannerSpec("Tuition Class Banners", "Coaching & Tuition Admission Banner", "कोचिंग एडमिशन बैनर",
                "Clean academic layout highlighting batch timings, faculty highlights, and contact number.", 5.0, 2.0, "banner_tuition", true),
            BannerSpec("School Event Banners", "Annual Day & Sports Stage Backdrop", "स्कूल एनुअल डे स्टेज बैनर",
                "Wide school stage backdrop with non-glare matte finish for crisp stage photography.", 6.0, 3.0, "banner_school", true),
            BannerSpec("Wedding Banners", "Shubh Vivah Royal Welcome Backdrop", "शुभ विवाह रॉयल वेलकम बैनर",
                "Regal black-gold or floral wedding gate welcome banner with couple names and venue crest.", 8.0, 4.0, "banner_wedding", true),
            BannerSpec("Promotional Banners", "Mega Sale & Festival Offer Hoarding", "मेगा सेल प्रमोशनल होर्डिंग",
                "Bold commercial offer hoarding designed for main-road storefronts and showroom facades.", 10.0, 4.0, "banner_promo", false),
            BannerSpec("Political Event Banners", "Public Rally & Manch Mega Backdrop", "पब्लिक रैली मंच मेगा बैनर",
                "Reinforced heavy-duty stage flex built with double-hemmed borders for outdoor rallies.", 12.0, 5.0, "banner_political", false),
            BannerSpec("Custom Photo Banners", "Panoramic Giant Event & Brand Banner", "पैनोरमिक जायंट कस्टम बैनर",
                "Extra-long 15-foot seamless outdoor flex banner printed at crisp outdoor viewing density.", 15.0, 5.0, "banner_custom", true),

            // 40 additional distinct size combinations (Total = 50 distinct sizes)
            BannerSpec("Custom Photo Banners", "Tabletop Photo Standee Flex Print", "टेबलटॉप फोटो स्टैंडी बैनर",
                "Compact 1.5×1 ft custom photo print ready for tabletop stands and gift hampers.", 1.5, 1.0, "banner_custom", false),
            BannerSpec("Birthday Banners", "First Milestone Cake-Table Banner", "फर्स्ट माइलस्टोन केक-टेबल बैनर",
                "Tailored 2×1.5 ft birthday poster with glossy photo reproduction for kids parties.", 2.0, 1.5, "banner_birthday", false),
            BannerSpec("Happy Birthday Banners", "Square Photo Collage Birthday Flex", "स्क्वायर कोलाज बर्थडे फ्लेक्स",
                "2×2 ft balanced square birthday wall banner showcasing 6 family photos and wishes.", 2.0, 2.0, "banner_birthday", false),
            BannerSpec("Shop Opening Banners", "Boutique Counter Launch Placard", "बुटीक काउंटर लॉन्च बैनर",
                "2.5×1.5 ft crisp indoor vinyl banner highlighting opening day discounts.", 2.5, 1.5, "banner_shop", false),
            BannerSpec("Business Advertisement Banners", "Balcony & Pole Tie-Up Ad Strip", "बालकनी और पोल एड स्ट्रिप",
                "3×1 ft narrow horizontal strip banner ideal for railings, poles, and shop lintels.", 3.0, 1.0, "banner_business", false),
            BannerSpec("Tuition Class Banners", "Subject Batch Schedule Flex Board", "सब्जेक्ट बैच शेड्यूल फ्लेक्स",
                "3×1.5 ft compact coaching board for classroom doors and notice corridors.", 3.0, 1.5, "banner_tuition", false),
            BannerSpec("Anniversary Banners", "Golden Jubilee Couple Wall Banner", "गोल्डन जुबली एनिवर्सरी बैनर",
                "3×3 ft symmetrical square anniversary backdrop with metallic gold ring motifs.", 3.0, 3.0, "banner_anniversary", true),
            BannerSpec("Festival Banners", "Diwali & Navratri Gate Strip Banner", "दीवाली और नवरात्रि गेट बैनर",
                "4×1.5 ft festive greeting banner with warm diya motifs and sponsor logo strip.", 4.0, 1.5, "banner_festival", false),
            BannerSpec("School Event Banners", "Science Exhibition Booth Backdrop", "साइंस एग्जिबिशन बूथ बैनर",
                "4×3 ft crisp exhibition backdrop sized for standard school display stalls.", 4.0, 3.0, "banner_school", false),
            BannerSpec("Wedding Banners", "Haldi & Mehndi Courtyard Square Backdrop", "हल्दी और मेहंदी कोटयार्ड बैनर",
                "4×4 ft rich floral-textured vinyl backdrop resistant to outdoor sunlight.", 4.0, 4.0, "banner_wedding", false),
            BannerSpec("Birthday Banners", "Grand Living-Room Balloon Arch Backdrop", "लिविंग-रूम बर्थडे बैकड्रॉप",
                "5×3 ft medium wall banner designed to sit behind party balloon arches.", 5.0, 3.0, "banner_birthday", false),
            BannerSpec("Anniversary Banners", "Silver & Pearl Celebration Stage Flex", "सिल्वर जुबली स्टेज फ्लेक्स",
                "5×4 ft portrait-friendly indoor celebration banner with satin low-glare finish.", 5.0, 4.0, "banner_anniversary", false),
            BannerSpec("Shop Opening Banners", "Wide Shutter-Top Inauguration Banner", "शटर-टॉप उद्घाटन बैनर",
                "6×2 ft wide shop shutter banner featuring bold brand calligraphy and opening offers.", 6.0, 2.0, "banner_shop", false),
            BannerSpec("Business Advertisement Banners", "Showroom Fascia Display Flex", "शोरूम फेशिया डिस्प्ले फ्लेक्स",
                "6×4 ft high-contrast outdoor business board built for iron frames.", 6.0, 4.0, "banner_business", false),
            BannerSpec("Custom Photo Banners", "Studio Group Portrait Event Backdrop", "स्टूडियो ग्रुप पोर्ट्रेट बैकड्रॉप",
                "6×5 ft heavy star-flex photo wall minimizing flash reflection during group shoots.", 6.0, 5.0, "banner_custom", false),
            BannerSpec("Tuition Class Banners", "Toppers Felicitation & Result Banner", "टॉपर्स रिजल्ट फेलिसिटेशन बैनर",
                "7×3 ft wide merit-list banner displaying student topper portraits and scores.", 7.0, 3.0, "banner_tuition", false),
            BannerSpec("Festival Banners", "Holi Milan & Cultural Fest Banner", "होली मिलन और सांस्कृतिक उत्सव बैनर",
                "7×4 ft vivid multi-colour festival banner with reinforced wind-slit option.", 7.0, 4.0, "banner_festival", false),
            BannerSpec("Promotional Banners", "Clearance Road-Side Streamer Banner", "क्लियरेंस रोड-साइड बैनर",
                "8×2 ft long horizontal banner ideal for shop awnings and boundary walls.", 8.0, 2.0, "banner_promo", false),
            BannerSpec("School Event Banners", "Welcome New Academic Session Gate Flex", "नया शैक्षणिक सत्र स्वागत बैनर",
                "8×3 ft crisp campus entrance banner built for all-season outdoor hanging.", 8.0, 3.0, "banner_school", false),
            BannerSpec("Wedding Banners", "Sangeet Night Gala Stage Backdrop", "संगीत नाइट गाला स्टेज बैकड्रॉप",
                "8×5 ft grand stage backdrop printed in deep black & shimmering gold tones.", 8.0, 5.0, "banner_wedding", false),
            BannerSpec("Custom Photo Banners", "Large Family Reunion Photo Wall", "फैमिली रीयूनियन फोटो वॉल",
                "8×6 ft monumental photo collage wall printed at ultra-sharp indoor DPI.", 8.0, 6.0, "banner_custom", false),
            BannerSpec("Political Event Banners", "Ward Sabha & Jan Sampark Strip", "वार्ड सभा और जन संपर्क बैनर",
                "9×3 ft durable flex banner with brass grommets every 18 inches.", 9.0, 3.0, "banner_political", false),
            BannerSpec("Business Advertisement Banners", "Highway Service Point Board Flex", "हाईवे सर्विस पॉइंट बोर्ड फ्लेक्स",
                "9×4 ft high-opacity blackout flex preventing backside frame shadow.", 9.0, 4.0, "banner_business", false),
            BannerSpec("Promotional Banners", "Grand Festive Bazaar Fascia Strip", "ग्रैंड फेस्टिव बाजार बैनर",
                "10×2 ft long storefront ribbon banner for market complexes.", 10.0, 2.0, "banner_promo", false),
            BannerSpec("Shop Opening Banners", "Showroom Opening Grand Fascia Banner", "शोरूम ओपनिंग ग्रैंड बैनर",
                "10×3 ft wide high-visibility launch banner with custom business logo.", 10.0, 3.0, "banner_shop", false),
            BannerSpec("Anniversary Banners", "Banquet Hall Reception Stage Backdrop", "बैंक्वेट हॉल रिसेप्शन बैकड्रॉप",
                "10×5 ft seamless wide stage banner crafted for large banquet halls.", 10.0, 5.0, "banner_anniversary", false),
            BannerSpec("Wedding Banners", "Royal Mandap & Reception Selfie Wall", "रॉयल मंडप सेल्फी वॉल बैनर",
                "10×6 ft premium blackout star-flex backdrop with rich velvet-like print depth.", 10.0, 6.0, "banner_wedding", false),
            BannerSpec("Festival Banners", "Ganesh & Durga Puja Pandal Header", "गणेश और दुर्गा पूजा पंडाल बैनर",
                "12×3 ft weather-sealed pandal entrance arch banner.", 12.0, 3.0, "banner_festival", false),
            BannerSpec("Tuition Class Banners", "IIT-JEE & Board Exam Rankers Hoarding", "जेईई और बोर्ड रैंकर्स होर्डिंग",
                "12×4 ft outdoor coaching hoarding with crisp portrait colour accuracy.", 12.0, 4.0, "banner_tuition", false),
            BannerSpec("School Event Banners", "Annual Sports Meet Ground Backdrop", "स्पोर्ट्स मीट ग्राउंड बैकड्रॉप",
                "12×6 ft heavy-duty open-ground banner with perimeter rope-hem reinforcement.", 12.0, 6.0, "banner_school", false),
            BannerSpec("Custom Photo Banners", "Auditorium Mega Stage Photo Wall", "ऑडिटोरियम मेगा स्टेज वॉल",
                "12×8 ft monumental stage backdrop with zero-crease roll packaging.", 12.0, 8.0, "banner_custom", false),
            BannerSpec("Promotional Banners", "Mall Atrium & Showroom Mega Banner", "मॉल और शोरूम मेगा बैनर",
                "14×4 ft wide commercial promotional banner with bold high-contrast graphics.", 14.0, 4.0, "banner_promo", false),
            BannerSpec("Political Event Banners", "District Sammelan Main Stage Flex", "जिला सम्मेलन मुख्य मंच फ्लेक्स",
                "14×5 ft reinforced outdoor conference backdrop with rich ink saturation.", 14.0, 5.0, "banner_political", false),
            BannerSpec("Shop Opening Banners", "Multi-Storey Showroom Launch Banner", "मल्टी-स्टोरी शोरूम लॉन्च बैनर",
                "15×3 ft extra-long building facade opening banner.", 15.0, 3.0, "banner_shop", false),
            BannerSpec("Business Advertisement Banners", "Highway Billboard Commercial Flex", "हाईवे बिलबोर्ड कमर्शियल फ्लेक्स",
                "15×4 ft UV-stabilized outdoor billboard flex engineered for 24-month durability.", 15.0, 4.0, "banner_business", false),
            BannerSpec("Happy Birthday Banners", "Lawn Party Giant Birthday Backdrop", "लॉन पार्टी जायंट बर्थडे बैनर",
                "16×4 ft panoramic outdoor birthday celebration banner.", 16.0, 4.0, "banner_birthday", false),
            BannerSpec("Festival Banners", "Mela & Dussehra Ground Main Arch", "मेला और दशहरा ग्राउंड मेन आर्च",
                "16×6 ft massive festival gate banner with double-stitched border loops.", 16.0, 6.0, "banner_festival", false),
            BannerSpec("Wedding Banners", "Grand Baraat Welcome Gate Hoarding", "ग्रैंड बारात वेलकम गेट होर्डिंग",
                "18×6 ft ceremonial wedding entrance hoarding with gold-ornamented typography.", 18.0, 6.0, "banner_wedding", false),
            BannerSpec("Political Event Banners", "State Rally Stage Overhead Banner", "स्टेट रैली स्टेज ओवरहेड बैनर",
                "20×5 ft colossal rally stage banner built from tear-resistant heavy flex.", 20.0, 5.0, "banner_political", false),
            BannerSpec("Promotional Banners", "Grand Commercial Unipole Hoarding", "ग्रैंड कमर्शियल यूनिपोल होर्डिंग",
                "20×8 ft flagship outdoor unipole flex hoarding for maximum highway visibility.", 20.0, 8.0, "banner_promo", false)
        )

        return specs.mapIndexed { idx, s ->
            val wIn = (s.wFt * 12).roundToInt()
            val hIn = (s.hFt * 12).roundToInt()
            val wStr = formatDim(s.wFt)
            val hStr = formatDim(s.hFt)
            val sizeLabel = "${wStr}×${hStr} Feet (${wIn}×${hIn} Inches)"
            val sqFt = s.wFt * s.hFt
            val selling = (sqFt * 28.0).roundToInt().coerceAtLeast(89)
            val mrp = (selling * 1.35).roundToInt()
            ProductEntity(
                category = ProductCategory.BANNER_PRINTING.key,
                subCategory = s.subCategory,
                name = "${s.title} (${wStr}×${hStr} Ft)",
                nameHi = "${s.titleHi} (${wStr}×${hStr} फीट)",
                description = "${s.desc} Exact dimensions: ${wStr}×${hStr} Feet (${wIn}×${hIn} Inches). Upload your photo/PDF or customize dimensions.",
                sizeLabel = sizeLabel,
                widthFeet = s.wFt,
                heightFeet = s.hFt,
                materialOptions = MATERIALS,
                qualityOptions = QUALITIES,
                mrp = mrp,
                sellingPrice = selling,
                stock = 999 - (idx % 20) * 5,
                imageKey = s.imageKey,
                isFeatured = s.featured,
                isCustomizable = true
            )
        }
    }

    private fun formatDim(value: Double): String =
        if (value % 1.0 == 0.0) value.toInt().toString() else value.toString()

    private data class BannerSpec(
        val subCategory: String,
        val title: String,
        val titleHi: String,
        val desc: String,
        val wFt: Double,
        val hFt: Double,
        val imageKey: String,
        val featured: Boolean
    )
}
