package com.example.data.seed

import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity

object NotebooksBooksSeed {
    fun getProducts(): List<ProductEntity> = listOf(
        // 1-3: Single Line Notebooks
        nb("Single Line", "Scholar Crown Single Line Register (180 Pages)", "स्कॉलर क्राउन सिंगल लाइन रजिस्टर",
            "70 GSM bright ivory maplitho paper with crisp 8mm single-line ruling and stitched lay-flat spine.",
            "24 × 18 cm", 180, 95, 68, 120, "notebook_single", featured = true),
        nb("Single Line", "Campus Pro Single Line Class Copy (120 Pages)", "कैंपस प्रो सिंगल लाइन कॉपी",
            "Lightweight everyday school single-line copy with laminated moisture-resistant black-gold cover.",
            "21 × 15 cm", 120, 60, 45, 160, "notebook_single"),
        nb("Single Line", "Mega Ledger Single Line Jumbo Book (360 Pages)", "मेगा लेजर सिंगल लाइन जम्बो बुक",
            "Extra-thick 360-page single-ruled register built for coaching institutes and full-year subjects.",
            "29.7 × 21 cm", 360, 210, 155, 75, "notebook_single"),

        // 4-5: Four Line Notebooks
        nb("Four Line", "Handwriting Master Four-Line Copy (100 Pages)", "हैंडराइटिंग मास्टर फोर-लाइन कॉपी",
            "Precision red-and-blue four-line ruling helping primary learners master English cursive proportions.",
            "24 × 18 cm", 100, 65, 48, 130, "notebook_fourline"),
        nb("Four Line", "Nursery Jumbo Four-Line Practice Book (160 Pages)", "नर्सरी जम्बो फोर-लाइन प्रैक्टिस बुक",
            "Extra-wide 14mm four-line spacing on thick 80 GSM tear-resistant sheets for neat eraser use.",
            "24 × 18 cm", 160, 95, 69, 95, "notebook_fourline"),

        // 6-7: Square Line Notebooks
        nb("Square Line", "MathGrid 1cm Square Line Notebook (120 Pages)", "मैथग्रिड स्क्वायर लाइन नोटबुक",
            "Clean 10mm square box grid for arithmetic sums, place value columns, and primary maths homework.",
            "24 × 18 cm", 120, 70, 52, 110, "notebook_square"),
        nb("Square Line", "Fine 5mm Maths & Graph Square Register (180 Pages)", "फाइन 5mm स्क्वायर मैथ्स रजिस्टर",
            "Sharp 5mm micro-grid square pages suited for algebra tables, geometry sketches, and Sudoku.",
            "29.7 × 21 cm", 180, 120, 89, 80, "notebook_square"),

        // 8-10: Drawing Books
        nb("Drawing Books", "ArtStudio Heavy Cartridge Drawing Book (64 Pages)", "आर्टस्टूडियो कार्ट्रिज ड्रॉइंग बुक",
            "140 GSM toothy white cartridge sheets handling pencil shading, oil pastels, and poster colours.",
            "28 × 35 cm", 64, 150, 105, 85, "book_drawing", featured = true),
        nb("Drawing Books", "Landscape Spiral Sketchpad A4 (80 Pages)", "लैंडस्केप स्पाइरल स्केचपैड A4",
            "Perforated acid-free 130 GSM drawing sheets bound with twin black wire coil and rigid backing.",
            "21 × 29.7 cm (A4)", 80, 180, 129, 65, "book_drawing"),
        nb("Drawing Books", "Little Painter Blank Craft & Drawing Book (48 Pages)", "लिटिल पेंटर क्राफ्ट ड्रॉइंग बुक",
            "Smooth unruled ivory sheets interleaved with butter paper to keep pastel artwork clean.",
            "22 × 28 cm", 48, 80, 58, 120, "book_drawing"),

        // 11-13: Practical Notebooks
        nb("Practical Notebooks", "Physics & Chemistry Hardbound Lab Practical (160 Pages)", "फिजिक्स केमिस्ट्री प्रैक्टिकल बुक",
            "Alternating single-line observation sheets and blank diagram pages with lab certificate index.",
            "28 × 22 cm", 160, 130, 95, 90, "notebook_practical", featured = true),
        nb("Practical Notebooks", "Biology Botany Interleaved Practical File (140 Pages)", "बायोलॉजी इंटरलीव्ड प्रैक्टिकल फाइल",
            "Smooth tracing-friendly blank sheets paired with ruled observation pages for high school practicals.",
            "28 × 22 cm", 140, 120, 88, 75, "notebook_practical"),
        nb("Practical Notebooks", "Graph & Engineering Practical Record Book (120 Pages)", "ग्राफ और इंजीनियरिंग प्रैक्टिकल बुक",
            "Includes millimeter graph sheets, ruled calculation pages, and laminated hardcover binding.",
            "29.7 × 21 cm", 120, 140, 99, 60, "notebook_practical"),

        // 14-15: Long Notebooks
        nb("Long Notebooks", "Executive Crown Long Register (240 Pages)", "एग्जीक्यूटिव क्राउन लॉन्ग रजिस्टर",
            "Tall foolscap long format loved by college students for uninterrupted lecture note-taking.",
            "31 × 19 cm", 240, 135, 99, 110, "notebook_long", featured = true),
        nb("Long Notebooks", "College Value Long Notebook Pack of 3 (172 Pages Each)", "कॉलेज वैल्यू लॉन्ग नोटबुक (3 पैक)",
            "Set of three 172-page long single-line notebooks with 68 GSM high-brightness eco-friendly paper.",
            "31 × 19 cm", 516, 285, 210, 70, "notebook_long"),

        // 16-17: Small Notebooks
        nb("Small Notebooks", "Pocket Memo Field Notebook (96 Pages)", "पॉकेट मेमो फील्ड नोटबुक",
            "Compact shirt-pocket size diary with rounded corners and stitched soft cover for quick lists.",
            "14 × 9 cm", 96, 55, 39, 140, "notebook_small"),
        nb("Small Notebooks", "Mini Vocab & Formula Revision Pad (120 Pages)", "मिनी वोकैब और फॉर्मूला पैड",
            "Compact B6 study pad ideal for flashcards, daily expenses, and travel checklists.",
            "17 × 12 cm", 120, 65, 45, 115, "notebook_small"),

        // 18-19: A4 Notebooks
        nb("A4 Notebooks", "Pandey Gold-Edge A4 Subject Notebook (200 Pages)", "पांडे गोल्ड-एज A4 नोटबुक",
            "Full A4 international sizing with micro-perforated 80 GSM pages and black-gold luxury jacket.",
            "29.7 × 21 cm (A4)", 200, 175, 129, 85, "notebook_a4", featured = true),
        nb("A4 Notebooks", "Unruled A4 Sketch & Mind-Map Journal (160 Pages)", "अनरूल्ड A4 माइंड-मैप जर्नल",
            "Crisp blank A4 sheets crafted for flowcharts, architecture notes, and visual brainstorming.",
            "29.7 × 21 cm (A4)", 160, 160, 119, 65, "notebook_a4"),

        // 20-21: A5 Notebooks
        nb("A5 Notebooks", "Obsidian Dot-Grid A5 Bullet Journal (192 Pages)", "ऑब्सीडियन डॉट-ग्रिड A5 जर्नल",
            "100 GSM cream archival paper with subtle 5mm dot matrix, ribbon bookmark, and elastic band.",
            "21 × 14.8 cm (A5)", 192, 299, 219, 55, "notebook_a5", featured = true),
        nb("A5 Notebooks", "Classic Ruled A5 Daily Planner Notebook (160 Pages)", "क्लासिक रूल्ड A5 डेली प्लानर",
            "Portable A5 desk notebook featuring date header lines and back-pocket receipt sleeve.",
            "21 × 14.8 cm (A5)", 160, 199, 149, 75, "notebook_a5"),

        // 22-24: Spiral Notebooks
        nb("Spiral Notebooks", "Five-Subject Divider Spiral Register (300 Pages)", "5-सब्जेक्ट डिवाइडर स्पाइरल रजिस्टर",
            "Heavy twin-wire spiral notebook divided into 5 colour-tabbed sections for semester courses.",
            "29.7 × 21 cm (A4)", 300, 260, 189, 70, "notebook_spiral", featured = true),
        nb("Spiral Notebooks", "Matte Black Wire-O A5 Spiral Pad (180 Pages)", "मैट ब्लैक वायर-ओ A5 स्पाइरल पैड",
            "360-degree foldback spiral pad with sturdy polypropylene frosted covers.",
            "21 × 14.8 cm (A5)", 180, 140, 99, 95, "notebook_spiral"),
        nb("Spiral Notebooks", "Executive Conference Spiral Legal Pad (150 Pages)", "कॉन्फ्रेंस स्पाइरल लीगल पैड",
            "Top-bound spiral pad with left margin rule designed for meetings and courtroom notes.",
            "27 × 20 cm", 150, 155, 115, 60, "notebook_spiral"),

        // 25-26: Hardcover Notebooks
        nb("Hardcover Notebooks", "Royal Gold-Foiled Leatherette Hardcover Diary (240 Pages)", "रॉयल गोल्ड हार्डकवर डायरी",
            "Smyth-sewn vegan leatherette hardcover notebook with gilded page corners and pen loop.",
            "21 × 14.8 cm (A5)", 240, 399, 289, 45, "notebook_hardcover", featured = true),
        nb("Hardcover Notebooks", "Board-Bound Account & Register Book (400 Pages)", "बोर्ड-बाउंड अकाउंट रजिस्टर (400 पेज)",
            "Cloth-reinforced spine hardcover ledger numbered sequentially for shop accounts and stock logs.",
            "32 × 20 cm", 400, 320, 239, 50, "notebook_hardcover"),

        // 27-28: Softcover Notebooks
        nb("Softcover Notebooks", "FlexiCraft Matte Softcover Writing Book (140 Pages)", "फ्लेक्सीक्राफ्ट सॉफ्टकवर बुक",
            "Flexible 300 GSM velvet-touch soft cover with smooth fountain-pen friendly 75 GSM sheets.",
            "24 × 18 cm", 140, 110, 79, 100, "notebook_softcover"),
        nb("Softcover Notebooks", "Kraft Minimalist Softcover Trio (3 × 80 Pages)", "क्राफ्ट सॉफ्टकवर ट्रायो (3 पैक)",
            "Pack of 3 saddle-stitched recycled kraft softcover notebooks for essays and quick drafts.",
            "21 × 14.8 cm", 240, 165, 119, 85, "notebook_softcover"),

        // 29-31: School Workbooks
        nb("School Workbooks", "Primary Cursive & Print Practice Workbook", "प्राइमरी कर्सिव राइटिंग वर्कबुक",
            "Step-by-step tracing strokes, capital/small letters, and sentence copying exercises.",
            "28 × 21 cm", 80, 120, 89, 90, "book_workbook"),
        nb("School Workbooks", "Class 5 Mental Ability & Olympiad Workbook", "क्लास 5 मेंटल एबिलिटी वर्कबुक",
            "Logical reasoning, patterns, puzzles, and sample test papers with complete answer key.",
            "28 × 21 cm", 128, 195, 145, 65, "book_workbook"),
        nb("School Workbooks", "Junior Science Diagrams & Lab Workbook", "जूनियर साइंस डायग्राम वर्कबुक",
            "Guided labelled diagrams, experiment worksheets, and concept check quizzes for Classes 6–8.",
            "28 × 21 cm", 112, 175, 129, 70, "book_workbook"),

        // 32-34: Hindi Books
        nb("Hindi Books", "Saral Hindi Vyakaran Evam Rachna (Grammar)", "सरल हिंदी व्याकरण एवं रचना",
            "Complete Hindi grammar covering Sandhi, Samas, Muhavare, letter writing, and essays.",
            "24 × 18 cm", 224, 240, 179, 60, "book_hindi", featured = true),
        nb("Hindi Books", "Akshar Gyan Varnamala & Matra Abhyas Pustak", "अक्षर ज्ञान वर्णमाला एवं मात्रा अभ्यास",
            "Illustrated Hindi Swar-Vyanjan primer with step-by-step matra reading and writing practice.",
            "28 × 21 cm", 72, 110, 79, 105, "book_hindi"),
        nb("Hindi Books", "Premchand Shreshtha Kahani Sangrah (Hindi Stories)", "प्रेमचंद श्रेष्ठ कहानी संग्रह",
            "Curated classic Hindi short stories in crisp Devanagari typography for school & home libraries.",
            "21 × 14 cm", 192, 195, 139, 55, "book_hindi"),

        // 35-37: English Books
        nb("English Books", "Essential English Grammar & Composition Guide", "एसेंशियल इंग्लिश ग्रामर गाइड",
            "Practical reference covering tenses, active-passive voice, comprehension, and formal letters.",
            "24 × 18 cm", 256, 260, 195, 62, "book_english", featured = true),
        nb("English Books", "Phonics & Sight-Words Early Reader Book", "फोनिक्स एंड साइट-वर्ड्स रीडर",
            "Structured phonetic sound blends, rhyming sentences, and colourful reading fluency exercises.",
            "25 × 19 cm", 88, 150, 109, 80, "book_english"),
        nb("English Books", "Everyday Spoken English & Vocabulary Builder", "स्पोकन इंग्लिश वोकैबुलरी बिल्डर",
            "Bilingual Hindi-English conversational dialogues, 1500 daily phrases, and pronunciation tips.",
            "22 × 14 cm", 208, 220, 159, 75, "book_english"),

        // 38-40: Mathematics Books
        nb("Mathematics Books", "Vedic Mathematics Fast Calculation Handbook", "वैदिक गणित फास्ट कैलकुलेशन बुक",
            "16 Sutras explained with solved shortcuts for rapid multiplication, squares, and competitive exams.",
            "24 × 18 cm", 176, 225, 165, 68, "book_maths", featured = true),
        nb("Mathematics Books", "Tables 1 to 30 & Number Magic Practice Book", "पहाड़े 1 से 30 और नंबर मैजिक बुक",
            "Clear multiplication tables, Roman numerals, fractions chart, and daily speed-drill sheets.",
            "24 × 18 cm", 64, 90, 65, 120, "book_maths"),
        nb("Mathematics Books", "High School Formulae & Geometry Compendium", "हाई स्कूल मैथ्स फॉर्मूला कम्पेन्डियम",
            "Pocket-friendly compendium of algebra identities, trigonometry ratios, mensuration, and theorems.",
            "20 × 13 cm", 144, 160, 115, 85, "book_maths"),

        // 41-43: Activity Books
        nb("Activity Books", "365 Brain Teasers, Mazes & Dot-to-Dot Book", "365 ब्रेन टीज़र्स एक्टिविटी बुक",
            "Screen-free daily puzzle challenges boosting concentration, observation, and fine motor skills.",
            "28 × 21 cm", 120, 180, 129, 72, "book_activity"),
        nb("Activity Books", "Origami Paper Folding & Craft Activity Kit Book", "ओरिगामी पेपर क्राफ्ट एक्टिविटी बुक",
            "Step-by-step folding diagrams with 30 tear-out patterned origami sheets inside.",
            "24 × 24 cm", 84, 199, 145, 55, "book_activity"),
        nb("Activity Books", "Mandala & Geometric Mindfulness Colouring Book", "मंडला कलरिंग एक्टिविटी बुक",
            "Single-sided 120 GSM mandala pages preventing marker bleed-through for relaxing art therapy.",
            "28 × 21 cm", 64, 195, 139, 60, "book_activity"),

        // 44-46: Kids Learning Books
        nb("Kids Learning Books", "My First Wipe-Clean ABC & 123 Board Book", "माई फर्स्ट वाइप-क्लीन ABC 123 बुक",
            "Laminated glossy board pages with dry-erase marker for endless alphabet and number tracing.",
            "24 × 18 cm", 28, 220, 159, 65, "book_kids", featured = true),
        nb("Kids Learning Books", "All-in-One Bilingual Picture Encyclopaedia (Hindi-Eng)", "ऑल-इन-वन हिंदी-इंग्लिश पिक्चर बुक",
            "Fruits, vegetables, animals, vehicles, body parts, and festivals in Hindi and English.",
            "28 × 21 cm", 48, 140, 99, 95, "book_kids"),
        nb("Kids Learning Books", "Good Habits, Manners & Moral Values Picture Book", "गुड हैबिट्स एंड मॉरल वैल्यूज़ बुक",
            "Engaging illustrated everyday stories teaching cleanliness, sharing, safety, and honesty.",
            "25 × 19 cm", 40, 120, 85, 80, "book_kids"),

        // 47-48: Story Books
        nb("Story Books", "Panchatantra Illustrated Moral Stories Collection", "पंचतंत्र सचित्र नैतिक कहानियां",
            "30 timeless Panchatantra fables retold in simple, vivid language with classic artwork.",
            "24 × 18 cm", 112, 180, 129, 70, "book_story"),
        nb("Story Books", "Akbar-Birbal & Tenali Raman Wit Tales (Hardbound)", "अकबर-बीरबल और तेनालीराम की कहानियां",
            "Humorous tales of wisdom and quick thinking printed on thick matte pages.",
            "22 × 14 cm", 160, 240, 175, 52, "book_story"),

        // 49-50: General Knowledge Books
        nb("General Knowledge Books", "India & World Current General Knowledge Yearbook", "इंडिया एंड वर्ल्ड जीके ईयरबुक",
            "Comprehensive facts on geography, constitution, science inventions, sports, and heritage.",
            "24 × 18 cm", 240, 260, 189, 66, "book_gk", featured = true),
        nb("General Knowledge Books", "Junior Quizzer 1000+ Questions & Answers Book", "जूनियर क्विज़र 1000+ प्रश्न-उत्तर बुक",
            "Topic-wise rapid-fire quiz questions on space, wildlife, history, and computers for students.",
            "22 × 14 cm", 144, 175, 125, 78, "book_gk")
    )

    private fun nb(
        subCategory: String,
        name: String,
        nameHi: String,
        description: String,
        size: String,
        pages: Int,
        mrp: Int,
        sellingPrice: Int,
        stock: Int,
        imageKey: String,
        featured: Boolean = false
    ) = ProductEntity(
        category = ProductCategory.NOTEBOOKS_BOOKS.key,
        subCategory = subCategory,
        name = name,
        nameHi = nameHi,
        description = description,
        sizeLabel = size,
        pageCount = pages,
        mrp = mrp,
        sellingPrice = sellingPrice,
        stock = stock,
        imageKey = imageKey,
        isFeatured = featured,
        isCustomizable = false
    )
}
