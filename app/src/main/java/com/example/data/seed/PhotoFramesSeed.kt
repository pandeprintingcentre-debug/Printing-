package com.example.data.seed

import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity

object PhotoFramesSeed {
    fun getProducts(): List<ProductEntity> = listOf(
        // 1-4: LED Light Photo Frames
        pf("LED Light", "Auric Halo Warm LED Frame", "ऑरिक हेलो एलईडी फ्रेम",
            "Warm ambient golden LED border illuminates portraits with soft studio glow and touch dimmer switch.",
            "8×10 Inches", 899, 599, 28, "frame_led", featured = true, custom = true),
        pf("LED Light", "Crystal Edge Backlit Memory Frame", "क्रिस्टल एज बैकलिट फ्रेम",
            "Edge-lit optical acrylic panel mounted on matte obsidian base with USB-C powered warm daylight strip.",
            "6×8 Inches", 749, 499, 34, "frame_led", custom = true),
        pf("LED Light", "Noir Shadowbox LED Display Frame", "नॉयर शैडोबॉक्स एलईडी फ्रेम",
            "Deep recessed black frame featuring concealed perimeter LEDs ideal for wedding portraits and keepsakes.",
            "10×12 Inches", 1299, 899, 18, "frame_led", featured = true, custom = true),
        pf("LED Light", "Moonlit Arch Illuminated Photo Frame", "मूनलिट आर्च एलईडी फ्रेम",
            "Curved arch silhouette with warm-white diffused backlighting and solid walnut desk cradle.",
            "5×7 Inches", 699, 449, 40, "frame_led", custom = true),

        // 5-7: Non-LED Photo Frames
        pf("Non-LED", "Matte Onyx Classic Matte-Board Frame", "मैट ऑनिक्स क्लासिक फ्रेम",
            "Minimalist satin-black frame with acid-free ivory passe-partout mat and anti-glare glass front.",
            "8×12 Inches", 549, 349, 50, "frame_classic", custom = false),
        pf("Non-LED", "Gallery Ivory Wide-Bevel Frame", "गैलरी आइवरी वाइड-बेवेल फ्रेम",
            "Crisp white museum-style moulding with recessed inner gold fillet for crisp monochrome prints.",
            "12×18 Inches", 899, 629, 24, "frame_classic", custom = false),
        pf("Non-LED", "Archival Flat-Profile Matte Frame", "आर्काइवल फ्लैट-प्रोफाइल फ्रेम",
            "Slim flush-edge non-LED picture frame crafted for clean studio walls and certificate displays.",
            "A4 (8.3×11.7 Inches)", 499, 319, 62, "frame_classic", custom = false),

        // 8-11: Wooden Photo Frames
        pf("Wooden", "Royal Sheesham Carved Heritage Frame", "रॉयल शीशम नक्काशीदार फ्रेम",
            "Hand-rubbed Indian rosewood frame featuring fine brass corner inlays and Velvet-backed easel.",
            "8×10 Inches", 999, 699, 22, "frame_wood", featured = true, custom = true),
        pf("Wooden", "Nordic Teak Natural Grain Frame", "नॉर्डिक टीक नेचुरल ग्रेन फ्रेम",
            "Warm honey-teak timber frame showcasing organic wood grain with shatter-resistant clear acrylic.",
            "6×8 Inches", 599, 399, 45, "frame_wood", custom = false),
        pf("Wooden", "Smoked Walnut Chamfered Frame", "स्मोक्ड वॉलनट शैम्फर्ड फ्रेम",
            "Deep espresso walnut moulding with bevelled gold inner lip for rich portrait contrast.",
            "11×14 Inches", 1149, 799, 19, "frame_wood", custom = true),
        pf("Wooden", "Rustic Mango Wood Distressed Frame", "रस्टिक मैंगो वुड फ्रेम",
            "Artisanal weathered wood border suited for candid travel photography and earthy living spaces.",
            "5×7 Inches", 479, 299, 38, "frame_wood", custom = false),

        // 12-14: Metal Photo Frames
        pf("Metal", "Brushed Champagne Gold Brass Frame", "ब्रश्ड शैम्पेन गोल्ड फ्रेम",
            "Precision-mitered anodized aluminium frame finished in lustrous champagne gold with suede backing.",
            "8×10 Inches", 849, 579, 30, "frame_metal", featured = true, custom = false),
        pf("Metal", "Anodized Stealth Black Aluminium Frame", "स्टेल्थ ब्लैक मेटल फ्रेम",
            "Ultra-thin 6mm brushed black metal profile engineered for modern corporate and home galleries.",
            "12×16 Inches", 1099, 749, 26, "frame_metal", custom = false),
        pf("Metal", "Silver Chrome Mirror-Bevel Frame", "सिल्वर क्रोम मिरर फ्रेम",
            "Polished stainless steel trim frame with velvet kickstand for formal family portraits.",
            "5×7 Inches", 649, 429, 35, "frame_metal", custom = false),

        // 15-17: Acrylic Photo Frames
        pf("Acrylic", "Frameless Magnetic Crystal Block", "फ्रेमलेस मैग्नेटिक एक्रिलिक ब्लॉक",
            "20mm thick diamond-polished clear acrylic block held by four neodymium corner magnets.",
            "5×7 Inches", 799, 549, 32, "frame_acrylic", featured = true, custom = true),
        pf("Acrylic", "Floating Glass-Look Wall Acrylic", "फ्लोटिंग वॉल एक्रिलिक फ्रेम",
            "Dual-pane clear cast acrylic mounted on brushed gold brass standoffs for floating wall appeal.",
            "12×18 Inches", 1499, 1049, 15, "frame_acrylic", custom = true),
        pf("Acrylic", "UV Printed Gloss Acrylic Plaque", "यूवी प्रिंटेड ग्लॉस एक्रिलिक प्लाक",
            "Direct HD UV-cured photo print fused onto shatterproof 5mm acrylic with polished edges.",
            "8×12 Inches", 949, 649, 27, "frame_acrylic", custom = true),

        // 18-21: Collage Photo Frames
        pf("Collage", "Grand Eight-Window Memory Grid", "एट-विंडो मेमोरी कोलाज फ्रेम",
            "Interlocking 8-photo black gallery collage holding both 4×6 and 5×7 snapshots in one unified frame.",
            "18×24 Inches", 1799, 1249, 16, "frame_collage", featured = true, custom = true),
        pf("Collage", "Five-Panel Panoramic Story Collage", "फाइव-पैनल स्टोरी कोलाज फ्रेम",
            "Horizontal stepped 5-aperture collage in matte ebony wood with gold-accented inner mat cutouts.",
            "10×22 Inches", 1399, 949, 20, "frame_collage", custom = true),
        pf("Collage", "Quad Square Minimalist Collage", "क्वाड स्क्वायर कोलाज फ्रेम",
            "Clean 2×2 symmetrical square layout designed for milestone Polaroid-style square prints.",
            "12×12 Inches", 899, 599, 29, "frame_collage", custom = true),
        pf("Collage", "Twelve-Month Milestone Collage Board", "ट्वेल्व-मंथ माइलस्टोन कोलाज",
            "Twelve dedicated monthly slots with engraved month tags celebrating a baby's first year.",
            "16×20 Inches", 1599, 1099, 14, "frame_collage", custom = true),

        // 22-24: Couple Photo Frames
        pf("Couple", "Forever Together Silhouette Couple Frame", "फॉरएवर टुगेदर कपल फ्रेम",
            "Dual-tone matte black and gold couple portrait frame with laser-cut golden motif border.",
            "8×10 Inches", 899, 599, 33, "frame_couple", custom = true),
        pf("Couple", "Mr & Mrs Metallic Foil Portrait Frame", "मिस्टर एंड मिसेज कपल फ्रेम",
            "Ivory linen mat stamped with gold leaf calligraphy framing a crisp 6×8 couple print.",
            "8×10 Inches", 949, 649, 25, "frame_couple", custom = true),
        pf("Couple", "Infinity Knot Romantic Desk Frame", "इंफिनिटी नॉट रोमांटिक फ्रेम",
            "Sculpted golden infinity emblem cradling a glossy couple portrait for bedside tables.",
            "6×8 Inches", 799, 529, 31, "frame_couple", custom = true),

        // 25-27: Family Photo Frames
        pf("Family", "Heritage Family Tree Six-Photo Frame", "फैमिली ट्री सिक्स-फोटो फ्रेम",
            "Warm walnut and gold wall collage arranged beneath a raised metallic family tree crest.",
            "16×20 Inches", 1699, 1199, 17, "frame_family", featured = true, custom = true),
        pf("Family", "Generations Wide Living-Room Frame", "जनरेशंस लिविंग-रूम फ्रेम",
            "Extra-wide 14×20 gallery frame built for large festive and multi-generation family portraits.",
            "14×20 Inches", 1599, 1099, 12, "frame_family", custom = true),
        pf("Family", "Home Sweet Home Triple Portrait Frame", "होम स्वीट होम ट्रिपल फ्रेम",
            "Three side-by-side hinged tabletop frames in dark espresso finish with brushed brass hinges.",
            "15×7 Inches", 999, 679, 24, "frame_family", custom = true),

        // 28-30: Heart Shape Frames
        pf("Heart Shape", "Crimson & Gold Heart Mirror Frame", "हार्ट मिरर फोटो फ्रेम",
            "Precision-cut heart aperture bordered with metallic gold trim and warm internal LED accents.",
            "8×8 Inches", 849, 569, 36, "frame_heart", custom = true),
        pf("Heart Shape", "Twin Heart Interlocked Tabletop Frame", "ट्विन हार्ट इंटरलॉक्ड फ्रेम",
            "Two overlapping heart cutouts designed to showcase partner portraits side by side.",
            "10×6 Inches", 749, 499, 28, "frame_heart", custom = true),
        pf("Heart Shape", "Crystal Heart Engraved Photo Plaque", "क्रिस्टल हार्ट फोटो प्लाक",
            "Bevelled heart-shaped clear acrylic standee with high-gloss custom photo lamination.",
            "6×6 Inches", 699, 459, 42, "frame_heart", custom = true),

        // 31-33: Tabletop Frames
        pf("Tabletop", "Executive Velvet-Back Desk Frame", "एग्जीक्यूटिव डेस्क फ्रेम",
            "Weighted matte black easel frame crafted for office desks, study tables, and reception counters.",
            "5×7 Inches", 449, 289, 55, "frame_tabletop", custom = false),
        pf("Tabletop", "Swivel Double-Sided Brass Stand Frame", "स्विवेल डबल-साइडेड ब्रास फ्रेम",
            "360-degree rotating antique brass frame holding two back-to-back photographs upright.",
            "4×6 Inches", 699, 469, 30, "frame_tabletop", custom = false),
        pf("Tabletop", "Minimalist Wooden Block Photo Holder", "वुडन ब्लॉक फोटो होल्डर",
            "Slotted solid beechwood pedestal block supporting thick mounted matte prints without glass.",
            "6×8 Inches", 399, 249, 48, "frame_tabletop", custom = false),

        // 34-36: Wall Hanging Frames
        pf("Wall Hanging", "Museum Gallery Oversized Wall Frame", "म्यूजियम गैलरी वॉल फ्रेम",
            "Reinforced D-ring steel hanging hardware with heavy-duty engineered wood border for feature walls.",
            "18×24 Inches", 1899, 1349, 11, "frame_wall", custom = false),
        pf("Wall Hanging", "Trio Staircase Wall Frame Set (3 Pcs)", "ट्रायो स्टेयरकेस वॉल सेट",
            "Coordinated 3-piece vertical hanging set in satin black with crisp white archival mats.",
            "3 × (8×10 Inches)", 1499, 999, 22, "frame_wall", custom = false),
        pf("Wall Hanging", "Panoramic Landscape Wall Frame", "पैनोरमिक लैंडस्केप वॉल फ्रेम",
            "Wide 12×30 horizontal frame tailored for temple photography, skylines, and panoramic group shots.",
            "12×30 Inches", 1999, 1449, 10, "frame_wall", custom = true),

        // 37-40: Digital Photo Frames
        pf("Digital", "AuraView 10-Inch IPS Wi-Fi Digital Frame", "ऑराव्यू 10-इंच डिजिटल फ्रेम",
            "1280×800 IPS touchscreen digital frame with 16GB internal memory, auto-rotate, and slideshow timer.",
            "10.1 Inches", 5499, 4299, 9, "frame_digital", featured = true, custom = false),
        pf("Digital", "SmartGlass 7-Inch Acrylic Video Frame", "स्मार्टग्लास 7-इंच वीडियो फ्रेम",
            "Rechargeable clear-acrylic motion frame playing HD video clips and ambient photo loops via USB-C.",
            "7 Inches", 3499, 2699, 14, "frame_digital", custom = false),
        pf("Digital", "Lumina 8-Inch Matte Wood Digital Frame", "ल्यूमिना 8-इंच डिजिटल फ्रेम",
            "Digital slideshow screen nestled inside a real oak surround with motion-sensor wake.",
            "8 Inches", 4299, 3299, 12, "frame_digital", custom = false),
        pf("Digital", "Chronos Desk Clock & Photo Display", "क्रोनोस डेस्क क्लॉक फोटो फ्रेम",
            "Compact bedside digital photo display with perpetual calendar, alarm clock, and warm night mode.",
            "5 Inches", 2499, 1899, 18, "frame_digital", custom = false),

        // 41-44: Customised Photo Frames
        pf("Customised", "Spotify-Style Scannable Song Frame", "स्पॉटिफाई स्टाइल सॉन्ग फ्रेम",
            "Custom photo print featuring your chosen song title, artist bar, and custom caption on glossy acrylic.",
            "8×10 Inches", 799, 529, 45, "frame_custom", custom = true),
        pf("Customised", "Nameplate & Monogram Engraved Frame", "नेमप्लेट मोनोग्राम फ्रेम",
            "Laser-engraved golden brass nameplate attached beneath your personalised high-resolution portrait.",
            "10×12 Inches", 1099, 749, 30, "frame_custom", custom = true),
        pf("Customised", "Oil-Paint Effect Canvas Framed Print", "ऑयल-पेंट इफेक्ट कैनवास फ्रेम",
            "Your uploaded photograph digitally finished in textured oil brushwork and stretched in floating black frame.",
            "12×18 Inches", 1699, 1199, 20, "frame_custom", custom = true),
        pf("Customised", "Magazine Cover Edition Custom Frame", "मैगजीन कवर कस्टम फ्रेम",
            "Custom editorial magazine cover layout printed in 300 GSM lustre paper inside a sleek gold-edge frame.",
            "8×12 Inches", 849, 579, 35, "frame_custom", custom = true),

        // 45-47: Birthday Photo Frames
        pf("Birthday", "Golden Crown Birthday Wish Frame", "गोल्डन क्राउन बर्थडे फ्रेम",
            "Festive black-and-gold birthday frame printed with custom age milestone, wishes, and confetti foil.",
            "8×10 Inches", 749, 499, 40, "frame_birthday", custom = true),
        pf("Birthday", "Starlight Birthday Collage Keepsake", "स्टारलाइट बर्थडे कोलाज फ्रेम",
            "Multi-photo birthday memory board displaying five candid celebration shots with custom date plaque.",
            "12×16 Inches", 1199, 829, 25, "frame_birthday", custom = true),
        pf("Birthday", "Kids Cartoon Castle Birthday Frame", "किड्स कार्टून कैसल बर्थडे फ्रेम",
            "Vibrant rounded-corner tabletop birthday frame with custom child name banner and glossy lamination.",
            "6×8 Inches", 599, 399, 38, "frame_birthday", custom = true),

        // 48-50: Anniversary Photo Frames
        pf("Anniversary", "Silver & Gold Jubilee Milestone Frame", "जुबली माइलस्टोन एनिवर्सरी फ्रेम",
            "Elegant anniversary frame engraved with wedding year, couple names, and 25th/50th golden crest.",
            "10×12 Inches", 1199, 849, 24, "frame_anniversary", custom = true),
        pf("Anniversary", "Then & Now Dual-Year Wedding Frame", "देन एंड नाउ वेडिंग फ्रेम",
            "Side-by-side double aperture frame contrasting wedding day portrait with current anniversary photo.",
            "12×8 Inches", 999, 699, 27, "frame_anniversary", custom = true),
        pf("Anniversary", "Eternal Rose Gold Anniversary Frame", "इटरनल रोज गोल्ड एनिवर्सरी फ्रेम",
            "Warm metallic rose-gold fillet border with personalized anniversary quote etched on crystal mat.",
            "8×10 Inches", 899, 619, 31, "frame_anniversary", custom = true)
    )

    private fun pf(
        subCategory: String,
        name: String,
        nameHi: String,
        description: String,
        size: String,
        mrp: Int,
        sellingPrice: Int,
        stock: Int,
        imageKey: String,
        featured: Boolean = false,
        custom: Boolean = false
    ) = ProductEntity(
        category = ProductCategory.PHOTO_FRAMES.key,
        subCategory = subCategory,
        name = name,
        nameHi = nameHi,
        description = description,
        sizeLabel = size,
        mrp = mrp,
        sellingPrice = sellingPrice,
        stock = stock,
        imageKey = imageKey,
        isFeatured = featured,
        isCustomizable = custom
    )
}
