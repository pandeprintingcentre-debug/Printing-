package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.FilterFrames
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.AppLanguage
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.i18n.UiStrings
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.DeepBronzeGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.util.IntentHelpers
import com.example.viewmodel.DeliveryMode
import kotlin.math.roundToInt

enum class CustomPrintJobType(
    val titleEn: String,
    val titleHi: String,
    val defaultSize: String,
    val basePrice: Int
) {
    PDF_ANY_PAGES("Custom PDF / Document (Any Pages)", "कस्टम PDF / फाइल प्रिंट (कितने भी पेज)", "A4", 2),
    PLAIN_PHOTO("Plain Photo Print", "सादा फोटो प्रिंट", "4×6 Inches", 30),
    FRAME_PHOTO("Photo Print for Frame", "फ्रेम के लिए फोटो प्रिंट", "8×10 Inches", 249),
    CUSTOM_DESIGN_FILE("Custom Poster / Card File", "कस्टम पोस्टर / कार्ड प्रिंट", "12×18 Inches", 90)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomPrintScreen(
    settings: StoreSettingsEntity,
    initialDeliveryMode: DeliveryMode,
    language: AppLanguage,
    strings: UiStrings,
    onBack: () -> Unit,
    onProceedToCheckout: (
        title: String,
        printOptionType: String,
        selectedSize: String,
        pageCount: Int,
        copies: Int,
        unitPrice: Int,
        photoUri: String,
        pdfUri: String,
        pdfName: String,
        instructions: String,
        deliveryMode: DeliveryMode,
        roadRouteDetails: String,
        distanceKm: Int
    ) -> Unit,
    onWhatsAppClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isHi = language == AppLanguage.HINDI

    var selectedJobType by remember { mutableStateOf(CustomPrintJobType.PDF_ANY_PAGES) }
    var selectedSize by remember(selectedJobType) { mutableStateOf(selectedJobType.defaultSize) }
    var isColorPrint by remember { mutableStateOf(false) }
    var paperFinish by remember { mutableStateOf("Standard 75 GSM / Glossy") }
    var bindingOption by remember { mutableStateOf("Loose / No Binding") }

    var uploadedPhotoUri by remember { mutableStateOf("") }
    var uploadedPdfUri by remember { mutableStateOf("") }
    var uploadedPdfName by remember { mutableStateOf("") }
    var pageCountText by remember { mutableStateOf("1") }
    var copies by remember { mutableIntStateOf(1) }
    var printNote by remember { mutableStateOf("") }

    var chosenDeliveryMode by remember(initialDeliveryMode) { mutableStateOf(initialDeliveryMode) }
    var distanceKm by remember { mutableIntStateOf(12) }
    var roadRouteDetails by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            val (saved, _) = IntentHelpers.copyUriToAppStorage(context, uri, "custom_photo")
            uploadedPhotoUri = saved
            errorMsg = null
            if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES && uploadedPdfUri.isBlank()) {
                selectedJobType = CustomPrintJobType.PLAIN_PHOTO
            }
        }
    }

    val pdfOrFilePicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            val detectedPages = IntentHelpers.getPdfPageCount(context, uri)
            val (saved, name) = IntentHelpers.copyUriToAppStorage(context, uri, "custom_file")
            uploadedPdfUri = saved
            uploadedPdfName = name
            if (detectedPages > 0) {
                pageCountText = detectedPages.toString()
            }
            errorMsg = null
        }
    }

    val hasAnyUpload = uploadedPhotoUri.isNotBlank() || uploadedPdfUri.isNotBlank()
    val parsedPages = (pageCountText.toIntOrNull() ?: 1).coerceAtLeast(1)

    val unitEstimatedPrice = remember(selectedJobType, selectedSize, isColorPrint, parsedPages, bindingOption) {
        when (selectedJobType) {
            CustomPrintJobType.PDF_ANY_PAGES -> {
                val perPage = if (isColorPrint) 8 else 2
                val bindFee = when {
                    bindingOption.contains("Spiral", ignoreCase = true) -> 40
                    bindingOption.contains("Hard", ignoreCase = true) -> 120
                    else -> 0
                }
                (parsedPages * perPage + bindFee).coerceAtLeast(10)
            }
            CustomPrintJobType.PLAIN_PHOTO -> {
                when {
                    selectedSize.contains("8×12") || selectedSize.contains("A4") -> 80
                    selectedSize.contains("8×10") -> 65
                    selectedSize.contains("5×7") -> 45
                    else -> 30
                }
            }
            CustomPrintJobType.FRAME_PHOTO -> {
                when {
                    selectedSize.contains("12×18") -> 499
                    selectedSize.contains("8×12") -> 349
                    selectedSize.contains("8×10") -> 249
                    else -> 199
                }
            }
            CustomPrintJobType.CUSTOM_DESIGN_FILE -> {
                if (isColorPrint) 140 else 90
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top Bar
        Surface(color = ObsidianBlack, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("custom_print_back_btn")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = PureWhite)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.customPrintTitle,
                        color = BrightGold,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.customPrintSub,
                        color = PureWhite.copy(alpha = 0.78f),
                        fontSize = 11.sp
                    )
                }
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Step 1: Select Custom Print Option
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.65f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (isHi) "1. क्या प्रिंट कराना है चुनें" else "1. Select Custom Print Type",
                        style = MaterialTheme.typography.titleMedium
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CustomPrintJobType.entries.forEach { job ->
                            val selected = selectedJobType == job
                            FilterChip(
                                selected = selected,
                                onClick = { selectedJobType = job },
                                label = {
                                    Text(
                                        text = if (isHi) job.titleHi else job.titleEn,
                                        fontSize = 12.sp,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = when (job) {
                                            CustomPrintJobType.PDF_ANY_PAGES -> Icons.Filled.PictureAsPdf
                                            CustomPrintJobType.PLAIN_PHOTO -> Icons.Filled.PhotoLibrary
                                            CustomPrintJobType.FRAME_PHOTO -> Icons.Filled.FilterFrames
                                            CustomPrintJobType.CUSTOM_DESIGN_FILE -> Icons.Filled.Description
                                        },
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ObsidianBlack,
                                    selectedLabelColor = BrightGold,
                                    selectedLeadingIconColor = BrightGold
                                ),
                                modifier = Modifier.testTag("custom_job_${job.name}")
                            )
                        }
                    }
                }
            }

            // Step 2: Upload Photo or Any-Page PDF File
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, if (hasAnyUpload) EmeraldSuccess else BrightGold)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (isHi) "2. अपनी फाइल (PDF) या सादा / फ्रेम फोटो अपलोड करें" else "2. Upload Photo or PDF File (Any Page Count)",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = if (isHi)
                            "कितने भी पेज की PDF हो या फ्रेम/सादा फोटो — यहाँ अपलोड करें और तुरंत 50 KM 1-घंटे या ऑल-इंडिया डिलीवरी चुनें।"
                        else
                            "Upload any-page PDF, plain photo, or frame photo — then choose 1-Hour (<50 KM) or All-India delivery right away.",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { pdfOrFilePicker.launch(arrayOf("application/pdf", "image/*", "*/*")) },
                            colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("custom_upload_pdf_btn")
                        ) {
                            Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (uploadedPdfName.isBlank()) strings.uploadAnyPagesPdf else "PDF ✓",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        OutlinedButton(
                            onClick = { photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                            border = BorderStroke(1.2.dp, DeepBronzeGold),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("custom_upload_photo_btn")
                        ) {
                            Icon(Icons.Filled.PhotoLibrary, contentDescription = null, tint = DeepBronzeGold, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (uploadedPhotoUri.isBlank()) strings.uploadPlainPhoto else "Photo Added ✓",
                                fontSize = 11.sp,
                                color = DeepBronzeGold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    if (uploadedPdfName.isNotBlank()) {
                        Surface(
                            color = EmeraldSuccess.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(uploadedPdfName, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text(
                                        text = if (isHi) "अनुमानित पेज: $parsedPages (आप नीचे पेज संख्या बदल सकते हैं)" else "Detected / Set Pages: $parsedPages (editable below)",
                                        fontSize = 11.sp,
                                        color = EmeraldSuccess
                                    )
                                }
                            }
                        }
                    }

                    if (uploadedPhotoUri.isNotBlank()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AsyncImage(
                                model = uploadedPhotoUri,
                                contentDescription = "Uploaded Photo Preview",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(10.dp))
                            )
                            Text(
                                text = if (isHi) "फोटो प्रिंट के लिए तैयार है ✓" else "Photo ready for custom printing ✓",
                                fontSize = 12.sp,
                                color = EmeraldSuccess,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    // Instant Delivery Option Panel RIGHT ON UPLOAD!
                    AnimatedVisibility(visible = hasAnyUpload || chosenDeliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM) {
                        Surface(
                            color = ObsidianBlack,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.2.dp, BrightGold),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Bolt, contentDescription = null, tint = BrightGold, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isHi)
                                            "फाइल अपलोड ऑप्शन: तुरंत डिलीवरी मोड चुनें"
                                        else
                                            "Quick Upload Delivery Selector",
                                        color = BrightGold,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                }

                                if (settings.is1Hour50KmDeliveryEnabled) {
                                    QuickDeliveryChipRow(
                                        selected = chosenDeliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM,
                                        icon = Icons.Filled.DirectionsCar,
                                        title = strings.express1Hour50Km,
                                        subtitle = "₹${settings.oneHour50KmDeliveryCharge} · ${strings.express1Hour50KmSub}",
                                        onClick = { chosenDeliveryMode = DeliveryMode.EXPRESS_1HOUR_50KM }
                                    )
                                }

                                if (settings.isAllIndiaDeliveryEnabled) {
                                    QuickDeliveryChipRow(
                                        selected = chosenDeliveryMode == DeliveryMode.ALL_INDIA,
                                        icon = Icons.Filled.Public,
                                        title = strings.allIndiaDelivery,
                                        subtitle = "₹${settings.allIndiaDeliveryCharge} · ${strings.allIndiaAnywhereSub}",
                                        onClick = { chosenDeliveryMode = DeliveryMode.ALL_INDIA }
                                    )
                                }

                                QuickDeliveryChipRow(
                                    selected = chosenDeliveryMode == DeliveryMode.LOCAL,
                                    icon = Icons.Filled.LocalShipping,
                                    title = strings.localDelivery,
                                    subtitle = "₹${settings.localDeliveryCharge} · ${settings.estimatedLocalDays}",
                                    onClick = { chosenDeliveryMode = DeliveryMode.LOCAL }
                                )

                                // Road / Route Option for Nearby <50 KM 1-Hour Delivery
                                if (chosenDeliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM) {
                                    HorizontalDivider(color = BrightGold.copy(alpha = 0.3f))
                                    Text(
                                        text = if (isHi)
                                            "रोड / रास्ता विवरण (आसपास 50 KM में 1 घंटे डिलीवरी के लिए):"
                                        else
                                            "Road / Route Details (Nearby <${settings.maxExpressRadiusKm} KM 1-Hour Dispatch):",
                                        color = PureWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "${strings.distanceKmLabel}: $distanceKm KM",
                                        color = BrightGold,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Slider(
                                        value = distanceKm.toFloat(),
                                        onValueChange = { distanceKm = it.roundToInt().coerceIn(1, settings.maxExpressRadiusKm) },
                                        valueRange = 1f..settings.maxExpressRadiusKm.toFloat(),
                                        colors = SliderDefaults.colors(
                                            thumbColor = BrightGold,
                                            activeTrackColor = BrightGold
                                        )
                                    )
                                    OutlinedTextField(
                                        value = roadRouteDetails,
                                        onValueChange = { roadRouteDetails = it },
                                        label = { Text(strings.roadRouteLabel, fontSize = 11.sp) },
                                        placeholder = { Text(if (isHi) "जैसे: बलदेव रोड, मथुरा हाईवे, बस स्टैंड के पास" else "e.g., Baldeo Road, NH-19 Highway, Near Bus Stand") },
                                        singleLine = false,
                                        minLines = 2,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("custom_road_route_input")
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Step 3: Print Specs, Any Page Count & Custom Instructions ("ऐसे-ऐसे करके बनाना है")
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (isHi) "3. प्रिंट सेटिंग्स और नीचे नोट लिखें (कैसे बनाना है)" else "3. Print Specifications & Instructions Note",
                        style = MaterialTheme.typography.titleMedium
                    )

                    if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) {
                        OutlinedTextField(
                            value = pageCountText,
                            onValueChange = { pageCountText = it.filter { ch -> ch.isDigit() } },
                            label = { Text(strings.totalPagesLabel) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("custom_page_count_input")
                        )
                    }

                    // Size chips
                    val sizeChoices = when (selectedJobType) {
                        CustomPrintJobType.PDF_ANY_PAGES -> listOf("A4", "A3", "Legal", "A5")
                        CustomPrintJobType.PLAIN_PHOTO -> listOf("4×6 Inches", "5×7 Inches", "8×10 Inches", "8×12 Inches", "A4")
                        CustomPrintJobType.FRAME_PHOTO -> listOf("5×7 Inches", "8×10 Inches", "8×12 Inches", "12×18 Inches")
                        CustomPrintJobType.CUSTOM_DESIGN_FILE -> listOf("A4", "12×18 Inches", "18×24 Inches", "Custom Size")
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        sizeChoices.forEach { sz ->
                            FilterChip(
                                selected = selectedSize == sz,
                                onClick = { selectedSize = sz },
                                label = { Text(sz, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ObsidianBlack,
                                    selectedLabelColor = BrightGold
                                )
                            )
                        }
                    }

                    // Color vs B&W
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !isColorPrint,
                            onClick = { isColorPrint = false },
                            label = { Text(if (isHi) "ब्लैक एंड व्हाइट (₹2/पेज)" else "B&W Print", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ObsidianBlack, selectedLabelColor = BrightGold)
                        )
                        FilterChip(
                            selected = isColorPrint,
                            onClick = { isColorPrint = true },
                            label = { Text(if (isHi) "फुल कलर HD (₹8/पेज)" else "Full Color HD", fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ObsidianBlack, selectedLabelColor = BrightGold)
                        )
                    }

                    if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Loose / No Binding", "Spiral Binding (+₹40)", "Hardbound (+₹120)").forEach { b ->
                                FilterChip(
                                    selected = bindingOption == b,
                                    onClick = { bindingOption = b },
                                    label = { Text(b, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = ObsidianBlack, selectedLabelColor = BrightGold)
                                )
                            }
                        }
                    }

                    // Copies row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(if (isHi) "कॉपी की संख्या:" else "Number of Copies / Sets:", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { if (copies > 1) copies-- }) {
                                Icon(Icons.Filled.Remove, contentDescription = "Decrease copies")
                            }
                            Text("$copies", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                            IconButton(onClick = { copies++ }) {
                                Icon(Icons.Filled.Add, contentDescription = "Increase copies")
                            }
                        }
                    }

                    // Quick Note Preset Chips
                    Text(
                        text = if (isHi) "नीचे नोट लिखें (ऐसे-ऐसे करके बनाना है):" else "Print Note / Instructions (How to Make / Print):",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = DeepBronzeGold
                    )
                    val quickHints = if (isHi) {
                        listOf("दोनों तरफ प्रिंट", "फ्रेम के लिए फोटो प्रिंट", "लेमिनेशन भी करें", "ग्लॉसी फोटो पेपर", "स्पाइरल बाइंडिंग")
                    } else {
                        listOf("Double-side print", "Print for photo frame", "Add lamination", "Glossy photo paper", "Spiral bind")
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        quickHints.forEach { hint ->
                            Surface(
                                onClick = {
                                    printNote = if (printNote.isBlank()) hint else "$printNote, $hint"
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                border = BorderStroke(0.8.dp, ChampagneGold)
                            ) {
                                Text(
                                    text = "+ $hint",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = printNote,
                        onValueChange = { printNote = it },
                        label = {
                            Text(
                                if (isHi) "नोट: हमें बताएं कि कैसे प्रिंट / फ्रेम बनाना है" else "Note: Describe exactly how to print or frame this"
                            )
                        },
                        placeholder = {
                            Text(
                                if (isHi)
                                    "जैसे: फोटो को 8×10 फ्रेम में लगा दें, या पेज 1-20 रंगीन और बाकी B&W प्रिंट करें..."
                                else
                                    "e.g., Print photo & mount in 8×10 frame, or print all PDF pages double-sided with spiral bind..."
                            )
                        },
                        minLines = 3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_print_note_input")
                    )
                }
            }

            // Summary & Proceed Card
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
                border = BorderStroke(1.dp, BrightGold)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = if (isHi) "अनुमानित प्रिंट शुल्क" else "Estimated Print Price",
                            color = PureWhite.copy(alpha = 0.85f),
                            fontSize = 13.sp
                        )
                        Text(
                            text = "₹${unitEstimatedPrice * copies}",
                            color = BrightGold,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp
                        )
                    }
                    Text(
                        text = if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) {
                            "${parsedPages} Pages × $copies Copies · ${if (isColorPrint) "Color" else "B&W"} · $selectedSize"
                        } else {
                            "${if (isHi) selectedJobType.titleHi else selectedJobType.titleEn} · $selectedSize × $copies"
                        },
                        color = PureWhite.copy(alpha = 0.78f),
                        fontSize = 11.sp
                    )
                    val deliverySummary = when (chosenDeliveryMode) {
                        DeliveryMode.EXPRESS_1HOUR_50KM -> "⚡ 1-Hour Express (<50 KM · ${distanceKm} KM) +₹${settings.oneHour50KmDeliveryCharge}"
                        DeliveryMode.ALL_INDIA -> "🇮🇳 All-India Parcel Delivery +₹${settings.allIndiaDeliveryCharge}"
                        else -> "🏠 Local Delivery +₹${settings.localDeliveryCharge}"
                    }
                    Text(deliverySummary, color = BrightGold, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            if (errorMsg != null) {
                Text(errorMsg!!, color = CrimsonError, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = {
                    if (!hasAnyUpload && printNote.isBlank()) {
                        errorMsg = if (isHi) {
                            "कृपया अपनी फोटो या PDF फाइल अपलोड करें या नीचे प्रिंट निर्देश लिखें।"
                        } else {
                            "Please upload a photo/PDF file or write your print instructions note."
                        }
                        return@Button
                    }
                    val title = buildString {
                        append(if (isHi) selectedJobType.titleHi else selectedJobType.titleEn)
                        if (uploadedPdfName.isNotBlank()) append(" (${uploadedPdfName.take(20)})")
                    }
                    val fullInstructions = buildString {
                        append(if (isColorPrint) "Color" else "B&W")
                        append(" | Size: $selectedSize")
                        if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) {
                            append(" | Pages: $parsedPages | $bindingOption")
                        }
                        if (printNote.isNotBlank()) append("\nNote: ${printNote.trim()}")
                    }
                    onProceedToCheckout(
                        title,
                        selectedJobType.titleEn,
                        selectedSize,
                        if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) parsedPages else 0,
                        copies,
                        unitEstimatedPrice,
                        uploadedPhotoUri,
                        uploadedPdfUri,
                        uploadedPdfName,
                        fullInstructions,
                        chosenDeliveryMode,
                        roadRouteDetails.trim(),
                        if (chosenDeliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM) distanceKm else 0
                    )
                },
                colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(vertical = 15.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("custom_print_proceed_btn")
            ) {
                Icon(Icons.Filled.Print, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isHi) "प्रिंट ऑर्डर कन्फर्म / चेकआउट पर जाएं" else "Continue to Delivery & Checkout",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
            }

            OutlinedButton(
                onClick = {
                    val msg = buildString {
                        append("Hello Pandey Printing Center,\nI want a Custom Print Order:\n")
                        append("• Type: ${selectedJobType.titleEn}\n")
                        append("• Size: $selectedSize | Copies: $copies\n")
                        if (selectedJobType == CustomPrintJobType.PDF_ANY_PAGES) append("• Total Pages: $parsedPages\n")
                        if (uploadedPdfName.isNotBlank()) append("• File: $uploadedPdfName\n")
                        append("• Delivery: ${chosenDeliveryMode.key}\n")
                        if (roadRouteDetails.isNotBlank()) append("• Road/Route (${distanceKm} KM): $roadRouteDetails\n")
                        if (printNote.isNotBlank()) append("• Note: $printNote\n")
                    }
                    onWhatsAppClick(msg)
                },
                border = BorderStroke(1.5.dp, EmeraldSuccess),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Chat, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("${strings.whatsappOrder} (9286507062)", color = EmeraldSuccess, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun QuickDeliveryChipRow(
    selected: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) BrightGold.copy(alpha = 0.18f) else PureWhite.copy(alpha = 0.06f),
        border = BorderStroke(1.dp, if (selected) BrightGold else PureWhite.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(selected = selected, onClick = onClick)
            Icon(icon, contentDescription = null, tint = BrightGold, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = PureWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = PureWhite.copy(alpha = 0.78f), fontSize = 10.sp)
            }
        }
    }
}
