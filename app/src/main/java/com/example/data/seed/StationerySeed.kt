package com.example.data.seed

import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity

object StationerySeed {
    fun getProducts(): List<ProductEntity> = listOf(
        // 1-3: Ball Pens
        st("Ball Pens", "Pandey Glide 0.7mm Blue Ball Pen (Pack of 10)", "पांडे ग्लाइड 0.7mm बॉल पेन (10 पैक)",
            "Smudge-free low-viscosity oil ink ballpoint pens with ribbed rubber grip for effortless exam writing.",
            150, 99, 120, "pen_ball", featured = true),
        st("Ball Pens", "Obsidian Executive Twist Ballpoint Pen", "ऑब्सीडियन ट्विस्ट बॉल पेन",
            "Weighted matte black metal barrel with gold clip and smooth German-refillable medium point.",
            399, 279, 45, "pen_ball", featured = true),
        st("Ball Pens", "Scholar Black & Red Checking Pen Trio", "स्कॉलर चेकिंग बॉल पेन सेट",
            "Precision 0.5mm fine-tip ball pens (2 Black, 1 Red) ideal for teachers, accounts, and office ledgers.",
            90, 65, 95, "pen_ball"),

        // 4-6: Gel Pens
        st("Gel Pens", "VelvetInk 0.5mm Waterproof Gel Pen (Set of 5)", "वेल्वेटइंक वाटरप्रूफ जेल पेन (5 सेट)",
            "Quick-drying archival pigment gel ink that resists feathering on standard notebook paper.",
            125, 89, 110, "pen_gel"),
        st("Gel Pens", "Shimmer Gold & Silver Calligraphy Gel Duo", "गोल्ड और सिल्वर कैलीग्राफी जेल पेन",
            "Opaque metallic 0.8mm gel rollers formulated to shine vividly on black wedding cards and craft sheets.",
            140, 99, 60, "pen_gel"),
        st("Gel Pens", "ClickGel Retractable Comfort Grip (Pack of 6)", "क्लिकजेल रिट्रैक्टेबल पेन (6 पैक)",
            "Click-top smooth gel pens in rich cobalt blue with ergonomic cushioned sleeve.",
            180, 129, 85, "pen_gel"),

        // 7-9: Fountain Pens
        st("Fountain Pens", "Maharaja Gold-Nib Signature Fountain Pen", "महाराजा गोल्ड-निब फाउंटेन पेन",
            "Classic lacquered black barrel fitted with 24k gold-plated iridium fine nib and brass ink converter.",
            799, 549, 25, "pen_fountain", featured = true),
        st("Fountain Pens", "Calligrapher Broad-Nib Fountain Set", "कैलीग्राफर फाउंटेन पेन सेट",
            "Includes 1.1mm, 1.5mm italic nibs and 6 royal blue ink cartridges inside a velvet presentation box.",
            649, 449, 20, "pen_fountain"),
        st("Fountain Pens", "Student Smooth-Flow Cartridge Fountain Pen", "स्टूडेंट कार्ट्रिज फाउंटेन पेन",
            "Lightweight transparent-grip fountain pen promoting clean handwriting posture for school students.",
            220, 149, 70, "pen_fountain"),

        // 10-12: Pencils
        st("Pencils", "GraphiteDark 2B Extra-Smooth Pencils (Box of 10)", "ग्रेफाइटडार्क 2B पेंसिल बॉक्स (10)",
            "Break-resistant bonded dark lead cedarwood pencils with integrated soft latex-free erasers.",
            90, 65, 140, "pencil_wood"),
        st("Pencils", "Artist Shading Graphite Pencils (6B to 2H, 12 Pcs)", "आर्टिस्ट शेडिंग पेंसिल सेट (12 पीस)",
            "Full tonal range from crisp 2H drafting lines to velvety 6B charcoal-like portrait shading.",
            320, 229, 40, "pencil_wood"),
        st("Pencils", "TriGrip Triangular Beginner HB Pencils (Pack of 12)", "ट्रायग्रिप एचबी पेंसिल पैक (12)",
            "Ergonomic three-sided barrel designed for young learners mastering finger grip and neat strokes.",
            110, 79, 90, "pencil_wood"),

        // 13-15: Mechanical Pencils
        st("Mechanical Pencils", "ProDraft 0.5mm Metal Clutch Mechanical Pencil", "प्रोड्राफ्ट 0.5mm मैकेनिकल पेंसिल",
            "Knurled brass grip and fixed 4mm drafting sleeve for architectural rulers and technical diagrams.",
            249, 179, 55, "pencil_mech"),
        st("Mechanical Pencils", "ShakeLead 0.7mm Cushion-Tip Mechanical Pencil", "शेकलीड 0.7mm मैकेनिकल पेंसिल",
            "Spring-cushioned tip prevents lead snapping under heavy writing pressure; includes 2 lead tubes.",
            150, 109, 75, "pencil_mech"),
        st("Mechanical Pencils", "2.0mm Clutch Lead Holder with Pointer", "2.0mm क्लच लीड होल्डर",
            "Heavy-duty 2mm carpenter/sketch lead holder featuring built-in cap sharpener.",
            199, 139, 42, "pencil_mech"),

        // 16-17: Erasers
        st("Erasers", "DustFree Super-Clean Vinyl Erasers (Pack of 5)", "डस्टफ्री विनाइल इरेज़र (5 पैक)",
            "Leaves paper spotless without tearing fibres; dust rolls neatly into a single strip.",
            60, 42, 160, "eraser"),
        st("Erasers", "Artist Kneaded Putty Eraser in Storage Case", "आर्टिस्ट नीडेड पुट्टी इरेज़र",
            "Malleable charcoal and graphite lifting eraser for highlights in portrait sketching.",
            95, 69, 50, "eraser"),

        // 18-19: Sharpeners
        st("Sharpeners", "Dual-Hole Metal Blade Canister Sharpener", "डुअल-होल मेटल शार्पनर",
            "German high-carbon steel blades for standard and jumbo pencils with spill-proof shavings tub.",
            85, 59, 100, "sharpener"),
        st("Sharpeners", "Desk Crank Helical Steel Pencil Sharpener", "डेस्क क्रैंक स्टील शार्पनर",
            "Rotary table-clamp sharpener delivering needle-sharp points in three effortless turns.",
            449, 319, 22, "sharpener"),

        // 20-21: Rulers
        st("Rulers", "Precision Brushed Stainless Steel Ruler (30 cm)", "स्टेनलेस स्टील रूलर (30 सेमी)",
            "Etched millimeter and inch markings that never fade, with cork non-slip underside.",
            120, 85, 90, "ruler"),
        st("Rulers", "Shatterproof Clear Acrylic Scale Set (15cm + 30cm)", "क्लियर एक्रिलिक स्केल सेट",
            "Crystal-clear bevelled metric and imperial rulers for geometry and clean margin lining.",
            70, 49, 130, "ruler"),

        // 22-24: Geometry Boxes
        st("Geometry Boxes", "Archimedes Gold-Edition Brass Compass Box", "आर्किमिडीज गोल्ड ज्योमेट्री बॉक्स",
            "Self-centering die-cast compass, divider, 180° protractor, set squares, and scale in matte black tin.",
            299, 219, 65, "geometry_box", featured = true),
        st("Geometry Boxes", "ExamPro Transparent Pouch Geometry Kit", "एग्जामप्रो ट्रांसपेरेंट ज्योमेट्री किट",
            "Exam-hall compliant clear zippered pouch housing calibrated plastic drafting instruments.",
            199, 139, 80, "geometry_box"),
        st("Geometry Boxes", "Engineering Gear-Head Precision Compass Set", "इंजीनियरिंग प्रिसिजन कम्पास सेट",
            "Micro-adjustment wheel compass with extension bar for large-radius technical circles.",
            499, 349, 28, "geometry_box"),

        // 25-26: Highlighters
        st("Highlighters", "Pastel Chisel-Tip Study Highlighters (Set of 6)", "पेस्टल स्टडी हाइलाइटर (6 सेट)",
            "Soft non-bleeding pastel hues (Amber, Mint, Peach, Sky, Lilac, Rose) for textbooks and notes.",
            180, 129, 88, "highlighter"),
        st("Highlighters", "Neon Fluorescent Chisel Highlighters (Pack of 5)", "नियोन फ्लोरोसेंट हाइलाइटर (5 पैक)",
            "High-visibility yellow, green, pink, orange, and blue quick-dry chisel tips.",
            150, 99, 105, "highlighter"),

        // 27-29: Markers
        st("Markers", "Permanent Chisel Bullet Marker Black (Box of 10)", "परमानेंट मार्कर ब्लैक (10 बॉक्स)",
            "Waterproof xylene-free ink marking cartons, plastic, CDs, and laminated flex effortlessly.",
            250, 179, 72, "marker"),
        st("Markers", "Whiteboard Refillable Dry-Erase Markers (Set of 4)", "व्हाइटबोर्ड ड्राई-इरेज़ मार्कर (4 सेट)",
            "Low-odor vibrant Black, Blue, Red, and Green markers that wipe clean without ghosting.",
            160, 115, 95, "marker"),
        st("Markers", "Twin-Tip Alcohol Art Illustration Markers (24 Shades)", "ट्विन-टिप अल्कोहल आर्ट मार्कर (24 शेड्स)",
            "Broad chisel and fine bullet dual nibs for architectural rendering and comic illustration.",
            999, 699, 19, "marker"),

        // 30-31: Sketch Pens
        st("Sketch Pens", "Vibrant Washable Fibre-Tip Sketch Pens (24 Pack)", "वॉशेबल स्केच पेन (24 पैक)",
            "Rich pigment water-based sketch pens with ventilated safety caps for school projects.",
            140, 95, 115, "sketch_pen"),
        st("Sketch Pens", "Brush-Tip Watercolour Calligraphy Pens (12 Pack)", "ब्रश-टिप वॉटरकलर पेन (12 पैक)",
            "Flexible nylon brush nibs ideal for hand-lettering, mandala borders, and soft washes.",
            299, 209, 48, "sketch_pen"),

        // 32-33: Sticky Notes
        st("Sticky Notes", "Classic Canary & Ivory Sticky Note Cube (400 Sheets)", "स्टिकी नोट क्यूब (400 शीट्स)",
            "3×3 inch strong-adhesive repositionable sticky notes with clean flat lay.",
            120, 85, 110, "sticky_notes"),
        st("Sticky Notes", "Neon Page-Flag Index Tabs & Ruler Bookmark", "नियोन पेज-फ्लैग इंडेक्स टैब्स",
            "200 translucent PET arrow flags mounted on a clip-in binder ruler for chapter indexing.",
            95, 65, 125, "sticky_notes"),

        // 34-35: Paper Clips
        st("Paper Clips", "Gold-Plated Vinyl & Steel Paper Clips (200 Pcs)", "गोल्ड-प्लेटेड पेपर क्लिप्स (200 पीस)",
            "33mm rust-proof paper clips neatly packed in a magnetic dispenser jar.",
            99, 69, 90, "paper_clips"),
        st("Paper Clips", "Heavy-Duty Black Binder Clips Assorted (36 Pcs)", "ब्लैक बाइंडर क्लिप्स (36 पीस)",
            "Tempered steel clamp clips in 19mm, 25mm, and 32mm widths for thick project reports.",
            149, 105, 78, "paper_clips"),

        // 36-37: Staplers
        st("Staplers", "No.10 Full-Metal Office Stapler + 1000 Pins", "फुल-मेटल स्टेपलर + 1000 पिन्स",
            "Jam-free all-steel stapler punching up to 20 sheets cleanly with built-in staple remover.",
            199, 139, 64, "stapler"),
        st("Staplers", "Heavy-Duty 24/6 Long-Arm Booklet Stapler", "लॉन्ग-आर्म बुकलेट स्टेपलर",
            "Adjustable 300mm throat depth ideal for center-stitching brochures, calendars, and menus.",
            699, 499, 18, "stapler"),

        // 38-39: Glue Sticks
        st("Glue Sticks", "Non-Toxic Washable PVA Glue Sticks (Pack of 4, 15g)", "वॉशेबल पीवीए ग्लू स्टिक (4 पैक)",
            "Smooth wrinkle-free paper adhesive ideal for scrapbooks, charts, and school craft projects.",
            140, 99, 130, "glue_stick"),
        st("Glue Sticks", "Crystal Clear Craft Liquid Adhesive Bottle (100ml)", "क्रिस्टल क्लियर क्राफ्ट ग्लू (100ml)",
            "Precision nozzle liquid glue drying completely transparent for cardstock and sequins.",
            90, 65, 85, "glue_stick"),

        // 40-41: Scissors
        st("Scissors", "8-Inch Titanium-Coated Tailor & Craft Scissors", "टाइटेनियम-कोटेड क्राफ्ट कैंची",
            "Contoured soft-grip handle with razor-sharp stainless blades slicing paper, card, and ribbon.",
            220, 159, 55, "scissors"),
        st("Scissors", "Round-Tip Safe Kids Craft Scissors", "किड्स सेफ्टी क्राफ्ट कैंची",
            "Blunt safety tip steel blades sized for small hands learning paper cutting.",
            75, 52, 90, "scissors"),

        // 42-44: Files and Folders
        st("Files and Folders", "Executive A4 Zippered Leatherette Document Portfolio", "एग्जीक्यूटिव लेदरेट डॉक्यूमेंट फोल्डर",
            "Matte black textured zipper file featuring 20 clear leaf sleeves, card slots, and pen loop.",
            499, 349, 38, "folder", featured = true),
        st("Files and Folders", "A4 Expanding 12-Pocket Accordion File Organiser", "12-पॉकेट अकॉर्डियन फाइल ऑर्गनाइज़र",
            "Water-resistant polypropylene document wallet with color-coded index labels and snap clasp.",
            299, 209, 52, "folder"),
        st("Files and Folders", "Clear Button-Lock Certificate Folders (Pack of 10)", "बटन-लॉक सर्टिफिकेट फोल्डर (10 पैक)",
            "Heavy 180-micron frosted envelopes keeping A4 marksheets and prints crease-free.",
            180, 125, 110, "folder"),

        // 45-47: Art Supplies
        st("Art Supplies", "12-Tube Artist Acrylic Colour Studio Box", "आर्टिस्ट एक्रिलिक कलर बॉक्स (12 ट्यूब)",
            "Rich-pigment satin acrylic paints (12ml tubes) suitable for canvas, wood frames, and paper.",
            349, 249, 44, "art_supplies"),
        st("Art Supplies", "Fine Sable Detail Paint Brush Set (10 Brushes)", "फाइन पेंट ब्रश सेट (10 ब्रश)",
            "Round, flat, filbert, and liner synthetic sable brushes with matte black lacquered handles.",
            249, 169, 60, "art_supplies"),
        st("Art Supplies", "24-Shade Soft Oil Pastels with Blending Stump", "24-शेड सॉफ्ट ऑयल पेस्टल्स",
            "Creamy hexagonal pastels delivering smooth gradients for school art competitions.",
            160, 115, 75, "art_supplies"),

        // 48-50: School Stationery Kits
        st("School Stationery Kits", "Complete Primary School Starter Kit (14 Items)", "प्राइमरी स्कूल स्टार्टर किट (14 आइटम)",
            "Includes pencils, sharpener, eraser, ruler, crayons, glue stick, safety scissors, and pencil pouch.",
            399, 279, 50, "school_kit", featured = true),
        st("School Stationery Kits", "Board Exam Essentials Transparent Pouch Combo", "बोर्ड एग्जाम एसेंशियल कॉम्बो",
            "Clear exam pouch stocked with 3 blue/black ball pens, geometry box, 30cm scale, and HB pencil.",
            349, 249, 65, "school_kit"),
        st("School Stationery Kits", "Deluxe Gift Hamper Stationery Box (Black & Gold)", "डीलक्स गिफ्ट स्टेशनरी बॉक्स",
            "Curated presentation box featuring metal ball pen, hardcover pocket pad, brass scale, and clips.",
            799, 549, 30, "school_kit", featured = true)
    )

    private fun st(
        subCategory: String,
        name: String,
        nameHi: String,
        description: String,
        mrp: Int,
        sellingPrice: Int,
        stock: Int,
        imageKey: String,
        featured: Boolean = false
    ) = ProductEntity(
        category = ProductCategory.STATIONERY.key,
        subCategory = subCategory,
        name = name,
        nameHi = nameHi,
        description = description,
        sizeLabel = "Standard Pack",
        mrp = mrp,
        sellingPrice = sellingPrice,
        stock = stock,
        imageKey = imageKey,
        isFeatured = featured,
        isCustomizable = false
    )
}
