package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlin.math.roundToInt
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
import com.example.data.local.SavedCustomerProfile
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.components.CategoryThumbnailVisual
import com.example.ui.components.ProductVisual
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
import com.example.viewmodel.PaymentMethodOption

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartAndCheckoutScreen(
    cartItems: List<CartItemEntity>,
    allProducts: List<ProductEntity>,
    settings: StoreSettingsEntity,
    savedProfile: SavedCustomerProfile,
    lastPlacedOrderNumber: String?,
    language: AppLanguage,
    strings: UiStrings,
    preferredDeliveryMode: DeliveryMode? = null,
    draftRoadRoute: String = "",
    draftDistanceKm: Int = 10,
    calculateDeliveryCharge: (Int, DeliveryMode, StoreSettingsEntity) -> Int,
    computeEstimatedDelivery: (DeliveryMode, StoreSettingsEntity) -> String,
    onUpdateCartQuantity: (CartItemEntity, Int) -> Unit,
    onRemoveCartItem: (Long) -> Unit,
    onOpenCustomPrint: () -> Unit = {},
    onPlaceOrder: (
        customerName: String,
        mobile: String,
        address: String,
        cityPincode: String,
        deliveryMode: DeliveryMode,
        roadRouteDetails: String,
        expressDistanceKm: Int,
        paymentMethod: PaymentMethodOption,
        paymentScreenshotUri: String,
        customInstructions: String,
        attachedPhotoUri: String,
        attachedPdfUri: String,
        attachedPdfName: String,
        items: List<CartItemEntity>,
        clearCartAfter: Boolean
    ) -> Unit,
    onTrackOrdersClick: () -> Unit,
    onDismissConfirmation: () -> Unit,
    onBrowseCatalogClick: () -> Unit,
    onWhatsAppOrderClick: (List<CartItemEntity>, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    var customerName by remember { mutableStateOf(savedProfile.name) }
    var mobileNumber by remember { mutableStateOf(savedProfile.mobile) }
    var fullAddress by remember { mutableStateOf(savedProfile.address) }
    var cityPincode by remember { mutableStateOf(savedProfile.cityPincode) }

    LaunchedEffect(savedProfile) {
        if (customerName.isBlank() && savedProfile.name.isNotBlank()) customerName = savedProfile.name
        if (mobileNumber.isBlank() && savedProfile.mobile.isNotBlank()) mobileNumber = savedProfile.mobile
        if (fullAddress.isBlank() && savedProfile.address.isNotBlank()) fullAddress = savedProfile.address
        if (cityPincode.isBlank() && savedProfile.cityPincode.isNotBlank()) cityPincode = savedProfile.cityPincode
    }

    // Direct Order Form support when cart is empty (Product Selection dropdown)
    var selectedDirectProduct by remember(allProducts) { mutableStateOf(allProducts.firstOrNull()) }
    var directQty by remember { mutableIntStateOf(1) }
    var directSize by remember(selectedDirectProduct) { mutableStateOf(selectedDirectProduct?.sizeLabel ?: "") }
    var productDropdownExpanded by remember { mutableStateOf(false) }

    var deliveryMode by remember(preferredDeliveryMode) {
        mutableStateOf(preferredDeliveryMode ?: DeliveryMode.LOCAL)
    }
    var roadRouteDetails by remember(draftRoadRoute) { mutableStateOf(draftRoadRoute) }
    var expressDistanceKm by remember(draftDistanceKm) { mutableIntStateOf(draftDistanceKm.coerceIn(1, 50)) }
    var paymentMethod by remember { mutableStateOf(PaymentMethodOption.UPI) }
    var paymentScreenshotUri by remember { mutableStateOf("") }
    var attachedPhotoUri by remember { mutableStateOf("") }
    var attachedPdfUri by remember { mutableStateOf("") }
    var attachedPdfName by remember { mutableStateOf("") }
    var detectedPdfPages by remember { mutableIntStateOf(0) }
    var customInstructions by remember { mutableStateOf("") }
    var formError by remember { mutableStateOf<String?>(null) }

    val screenshotPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            val (saved, _) = IntentHelpers.copyUriToAppStorage(context, uri, "payment_ss")
            paymentScreenshotUri = saved
        }
    }

    val orderPhotoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            val (saved, _) = IntentHelpers.copyUriToAppStorage(context, uri, "order_photo")
            attachedPhotoUri = saved
        }
    }

    val orderPdfPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            val pages = IntentHelpers.getPdfPageCount(context, uri)
            val (saved, name) = IntentHelpers.copyUriToAppStorage(context, uri, "order_pdf")
            attachedPdfUri = saved
            attachedPdfName = name
            detectedPdfPages = pages
        }
    }

    if (lastPlacedOrderNumber != null) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
                border = BorderStroke(1.5.dp, BrightGold),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = EmeraldSuccess,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = strings.orderConfirmed,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BrightGold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Order ID: $lastPlacedOrderNumber",
                        style = MaterialTheme.typography.titleMedium,
                        color = PureWhite
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == AppLanguage.HINDI)
                            "आपका ऑर्डर और प्रिंट विवरण डेटाबेस में सुरक्षित हो गया है।"
                        else
                            "Your order, delivery details & payment info have been saved.",
                        style = MaterialTheme.typography.bodySmall,
                        color = PureWhite.copy(alpha = 0.78f)
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Button(
                        onClick = {
                            onDismissConfirmation()
                            onTrackOrdersClick()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BrightGold, contentColor = ObsidianBlack),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(strings.trackOrders, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            onDismissConfirmation()
                            onBrowseCatalogClick()
                        },
                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Continue Shopping", color = PureWhite)
                    }
                }
            }
        }
        return
    }

    val effectiveItems: List<CartItemEntity> = if (cartItems.isNotEmpty()) {
        cartItems
    } else {
        selectedDirectProduct?.let { p ->
            listOf(
                CartItemEntity(
                    id = 0,
                    productId = p.id,
                    productName = p.name,
                    category = p.category,
                    unitMrp = p.mrp,
                    unitPrice = p.sellingPrice,
                    quantity = directQty,
                    selectedSize = directSize.ifBlank { p.sizeLabel },
                    imageKey = p.imageKey,
                    customImageUri = p.customImageUri
                )
            )
        } ?: emptyList()
    }

    val subtotal = effectiveItems.sumOf { it.unitPrice * it.quantity }
    val deliveryCharge = calculateDeliveryCharge(subtotal, deliveryMode, settings)
    val totalPayable = subtotal + deliveryCharge
    val etaText = computeEstimatedDelivery(deliveryMode, settings)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (cartItems.isNotEmpty()) "${strings.cart} (${cartItems.size}) & ${strings.checkoutTitle}" else strings.checkoutTitle,
            style = MaterialTheme.typography.headlineSmall
        )

        // Shortcut to Custom Photo / Any-Page PDF Print Studio
        Surface(
            onClick = onOpenCustomPrint,
            shape = RoundedCornerShape(14.dp),
            color = ObsidianBlack,
            border = BorderStroke(1.dp, BrightGold),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("checkout_open_custom_print_btn")
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(Icons.Filled.Print, contentDescription = null, tint = BrightGold, modifier = Modifier.size(22.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = strings.customPrintTitle,
                        color = BrightGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Text(
                        text = strings.customPrintSub,
                        color = PureWhite.copy(alpha = 0.8f),
                        fontSize = 11.sp
                    )
                }
            }
        }

        // Cart Items or Direct Product Selector
        if (cartItems.isNotEmpty()) {
            cartItems.forEach { item ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryThumbnailVisual(
                                category = item.category,
                                imageKey = item.imageKey,
                                customImageUri = item.customImageUri,
                                title = item.productName,
                                sizeOrMeta = item.selectedSize,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.productName, style = MaterialTheme.typography.titleSmall)
                                if (item.selectedSize.isNotBlank()) {
                                    Text("${strings.sizeLabel}: ${item.selectedSize}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                if (item.selectedMaterial.isNotBlank()) {
                                    Text("${item.selectedMaterial} · ${item.selectedQuality}", fontSize = 11.sp, color = DeepBronzeGold)
                                }
                                if (item.designPhotoUri.isNotBlank() || item.designPdfName.isNotBlank()) {
                                    Text(
                                        text = buildString {
                                            if (item.designPhotoUri.isNotBlank()) append("✓ Photo ")
                                            if (item.designPdfName.isNotBlank()) append("✓ ${item.designPdfName}")
                                        },
                                        fontSize = 11.sp,
                                        color = EmeraldSuccess,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            IconButton(onClick = { onRemoveCartItem(item.id) }) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = "Remove item", tint = CrimsonError)
                            }
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("₹${item.unitPrice * item.quantity}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = { onUpdateCartQuantity(item, item.quantity - 1) }) {
                                    Icon(Icons.Filled.Remove, contentDescription = "Decrease")
                                }
                                Text("${item.quantity}", fontWeight = FontWeight.Bold)
                                IconButton(onClick = { onUpdateCartQuantity(item, item.quantity + 1) }) {
                                    Icon(Icons.Filled.Add, contentDescription = "Increase")
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Direct Order Product Picker
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.6f))
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Direct Product / Printing Order Form",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepBronzeGold
                    )
                    ExposedDropdownMenuBox(
                        expanded = productDropdownExpanded,
                        onExpandedChange = { productDropdownExpanded = it }
                    ) {
                        OutlinedTextField(
                            value = selectedDirectProduct?.name ?: "Select Product",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Product Selection") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = productDropdownExpanded) },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = productDropdownExpanded,
                            onDismissRequest = { productDropdownExpanded = false }
                        ) {
                            allProducts.forEach { prod ->
                                DropdownMenuItem(
                                    leadingIcon = {
                                        ProductVisual(
                                            product = prod,
                                            modifier = Modifier.size(40.dp),
                                            showDetailsOverlay = false
                                        )
                                    },
                                    text = { Text("${prod.name} (₹${prod.sellingPrice})") },
                                    onClick = {
                                        selectedDirectProduct = prod
                                        directSize = prod.sizeLabel
                                        productDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    selectedDirectProduct?.let { prod ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ProductVisual(
                                product = prod,
                                modifier = Modifier.size(64.dp),
                                showDetailsOverlay = false
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(prod.name, style = MaterialTheme.typography.titleSmall)
                                Text("₹${prod.sellingPrice} · ${prod.subCategory}", fontSize = 12.sp, color = DeepBronzeGold)
                            }
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(
                            value = directSize,
                            onValueChange = { directSize = it },
                            label = { Text("Size / Custom Dimensions") },
                            modifier = Modifier.weight(1f)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { if (directQty > 1) directQty-- }) {
                                Icon(Icons.Filled.Remove, contentDescription = "Decrease")
                            }
                            Text("$directQty", fontWeight = FontWeight.Bold)
                            IconButton(onClick = { directQty++ }) {
                                Icon(Icons.Filled.Add, contentDescription = "Increase")
                            }
                        }
                    }
                }
            }
        }

        // Customer Details Section
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("1. Customer & Delivery Details", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = customerName,
                    onValueChange = { customerName = it },
                    label = { Text(strings.customerName) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("checkout_name_input")
                )
                OutlinedTextField(
                    value = mobileNumber,
                    onValueChange = { mobileNumber = it.filter { ch -> ch.isDigit() }.take(10) },
                    label = { Text(strings.mobileNumber) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("checkout_mobile_input")
                )
                OutlinedTextField(
                    value = fullAddress,
                    onValueChange = { fullAddress = it },
                    label = { Text(strings.fullAddress) },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth().testTag("checkout_address_input")
                )
                OutlinedTextField(
                    value = cityPincode,
                    onValueChange = { cityPincode = it },
                    label = { Text(strings.cityPincode) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("checkout_pincode_input")
                )
            }
        }

        // Design Photo / PDF & Custom Instructions
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("2. Upload Design Photo / PDF (Any Pages) & Notes", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { orderPhotoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.PhotoLibrary, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (attachedPhotoUri.isBlank()) strings.uploadPhoto else "Photo Added ✓", fontSize = 11.sp)
                    }
                    OutlinedButton(
                        onClick = { orderPdfPicker.launch(arrayOf("application/pdf", "image/*")) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when {
                                attachedPdfName.isBlank() -> strings.uploadPdf
                                detectedPdfPages > 0 -> "PDF (${detectedPdfPages}p) ✓"
                                else -> "PDF Added ✓"
                            },
                            fontSize = 11.sp
                        )
                    }
                }
                if (attachedPhotoUri.isNotBlank() || attachedPdfUri.isNotBlank()) {
                    Surface(
                        color = ObsidianBlack,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BrightGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = if (language == AppLanguage.HINDI)
                                    "फ़ाइल अपलोड हो गई ✓ — तुरंत डिलीवरी ऑप्शन चुनें:"
                                else
                                    "File Uploaded ✓ — Pick Delivery Speed Instantly:",
                                color = BrightGold,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (settings.is1Hour50KmDeliveryEnabled) {
                                    FilterChip(
                                        selected = deliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM,
                                        onClick = { deliveryMode = DeliveryMode.EXPRESS_1HOUR_50KM },
                                        label = { Text("1-Hr (<50 KM)", fontSize = 11.sp) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BrightGold,
                                            selectedLabelColor = ObsidianBlack,
                                            labelColor = PureWhite
                                        )
                                    )
                                }
                                if (settings.isAllIndiaDeliveryEnabled) {
                                    FilterChip(
                                        selected = deliveryMode == DeliveryMode.ALL_INDIA,
                                        onClick = { deliveryMode = DeliveryMode.ALL_INDIA },
                                        label = { Text("All India", fontSize = 11.sp) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BrightGold,
                                            selectedLabelColor = ObsidianBlack,
                                            labelColor = PureWhite
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
                OutlinedTextField(
                    value = customInstructions,
                    onValueChange = { customInstructions = it },
                    label = { Text(strings.customInstructions) },
                    placeholder = {
                        Text(
                            if (language == AppLanguage.HINDI)
                                "लिखें कि फोटो या PDF फाइल को कैसे प्रिंट/फ्रेम बनाना है..."
                            else
                                "Write exact notes on how to print or frame your uploaded file..."
                        )
                    },
                    minLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Delivery Mode Selection
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("3. ${strings.deliveryMethod}", style = MaterialTheme.typography.titleMedium)

                if (settings.is1Hour50KmDeliveryEnabled) {
                    DeliveryOptionRow(
                        selected = deliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM,
                        enabled = true,
                        title = strings.express1Hour50Km,
                        subtitle = "${strings.express1Hour50KmSub} · ₹${settings.oneHour50KmDeliveryCharge}",
                        onClick = { deliveryMode = DeliveryMode.EXPRESS_1HOUR_50KM }
                    )
                    if (deliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM) {
                        Surface(
                            color = ObsidianBlack.copy(alpha = 0.05f),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, DeepBronzeGold.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "${strings.distanceKmLabel}: $expressDistanceKm KM",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBronzeGold
                                )
                                Slider(
                                    value = expressDistanceKm.toFloat(),
                                    onValueChange = {
                                        expressDistanceKm = it.roundToInt().coerceIn(1, settings.maxExpressRadiusKm)
                                    },
                                    valueRange = 1f..settings.maxExpressRadiusKm.toFloat(),
                                    colors = SliderDefaults.colors(
                                        thumbColor = ObsidianBlack,
                                        activeTrackColor = BrightGold
                                    )
                                )
                                OutlinedTextField(
                                    value = roadRouteDetails,
                                    onValueChange = { roadRouteDetails = it },
                                    label = { Text(strings.roadRouteLabel, fontSize = 11.sp) },
                                    placeholder = {
                                        Text(
                                            if (language == AppLanguage.HINDI)
                                                "जैसे: बलदेव रोड / मथुरा रोड / नजदीकी पेट्रोल पंप"
                                            else
                                                "e.g., Main Road / Highway / Near Landmark"
                                        )
                                    },
                                    minLines = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("checkout_road_route_input")
                                )
                            }
                        }
                    }
                }

                DeliveryOptionRow(
                    selected = deliveryMode == DeliveryMode.LOCAL,
                    enabled = true,
                    title = strings.localDelivery,
                    subtitle = "${settings.estimatedLocalDays} · ₹${settings.localDeliveryCharge} (Free ≥ ₹${settings.freeLocalDeliveryThreshold})",
                    onClick = { deliveryMode = DeliveryMode.LOCAL }
                )

                if (settings.isAllIndiaDeliveryEnabled) {
                    DeliveryOptionRow(
                        selected = deliveryMode == DeliveryMode.ALL_INDIA,
                        enabled = true,
                        title = strings.allIndiaDelivery,
                        subtitle = "${strings.allIndiaAnywhereSub} · ${settings.estimatedAllIndiaDays} · ₹${settings.allIndiaDeliveryCharge}",
                        onClick = { deliveryMode = DeliveryMode.ALL_INDIA }
                    )
                }

                val can10Min = settings.is10MinDeliveryAvailable && settings.tenMinDeliveryConfirmedByAdmin
                DeliveryOptionRow(
                    selected = deliveryMode == DeliveryMode.EXPRESS_10MIN,
                    enabled = can10Min,
                    title = strings.express10Min,
                    subtitle = if (can10Min) "${strings.express10MinSub} · ₹${settings.tenMinDeliveryCharge}" else strings.express10MinUnavailable,
                    onClick = { if (can10Min) deliveryMode = DeliveryMode.EXPRESS_10MIN }
                )

                Text(
                    text = "Estimated Delivery: $etaText",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepBronzeGold
                )
            }
        }

        // Payment Options & Admin-Configured Payment Details
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.65f))
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("4. ${strings.paymentMethod}", style = MaterialTheme.typography.titleMedium)

                PaymentOptionRow(paymentMethod == PaymentMethodOption.UPI, strings.upiPayment) {
                    paymentMethod = PaymentMethodOption.UPI
                }
                PaymentOptionRow(paymentMethod == PaymentMethodOption.QR_CODE, strings.qrCodePayment) {
                    paymentMethod = PaymentMethodOption.QR_CODE
                }
                PaymentOptionRow(paymentMethod == PaymentMethodOption.BANK_TRANSFER, strings.bankTransfer) {
                    paymentMethod = PaymentMethodOption.BANK_TRANSFER
                }
                if (settings.isCodEnabled) {
                    PaymentOptionRow(paymentMethod == PaymentMethodOption.COD, strings.cashOnDelivery) {
                        paymentMethod = PaymentMethodOption.COD
                    }
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                // Show payment details on checkout page respecting privacy rule
                when (paymentMethod) {
                    PaymentMethodOption.UPI -> {
                        if (settings.upiId.isNotBlank()) {
                            Surface(
                                color = ObsidianBlack,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text("UPI ID", fontSize = 10.sp, color = BrightGold)
                                        Text(settings.upiId, color = PureWhite, fontWeight = FontWeight.Bold)
                                    }
                                    IconButton(onClick = { IntentHelpers.copyToClipboard(context, "UPI ID", settings.upiId) }) {
                                        Icon(Icons.Filled.ContentCopy, contentDescription = "Copy UPI ID", tint = BrightGold)
                                    }
                                }
                            }
                        } else {
                            Text(
                                text = "UPI ID not configured yet by Admin. Please contact 9286507062 or choose Cash on Delivery.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    PaymentMethodOption.QR_CODE -> {
                        if (settings.qrCodeImageUri.isNotBlank()) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                AsyncImage(
                                    model = settings.qrCodeImageUri,
                                    contentDescription = "Payment QR Code",
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .size(180.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                )
                                if (settings.upiId.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("UPI: ${settings.upiId}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.QrCode2, contentDescription = null, tint = DeepBronzeGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Payment QR Code not uploaded yet by Admin. Contact 9286507062 on WhatsApp.",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    PaymentMethodOption.BANK_TRANSFER -> {
                        // Never display private banking information publicly unless explicitly enabled by the admin.
                        if (settings.showBankDetailsPublicly && settings.accountNumber.isNotBlank()) {
                            Surface(
                                color = ObsidianBlack,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("Bank Transfer Details", color = BrightGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    Text("Holder: ${settings.accountHolderName}", color = PureWhite, fontSize = 13.sp)
                                    Text("Bank: ${settings.bankName}", color = PureWhite, fontSize = 13.sp)
                                    Text("A/C No: ${settings.accountNumber}", color = PureWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                    Text("IFSC: ${settings.ifscCode}", color = BrightGold, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else {
                            Text(
                                text = "Bank account details are private and only shown when enabled by Admin. Please use UPI/QR or WhatsApp 9286507062.",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    PaymentMethodOption.COD -> {
                        Text(
                            text = "Pay ₹$totalPayable in cash or UPI upon delivery.",
                            fontSize = 12.sp,
                            color = EmeraldSuccess,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                if (paymentMethod != PaymentMethodOption.COD) {
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(
                        onClick = { screenshotPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.ReceiptLong, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            if (paymentScreenshotUri.isBlank()) strings.uploadPaymentScreenshot else "Payment Screenshot Attached ✓",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    if (paymentScreenshotUri.isNotBlank()) {
                        AsyncImage(
                            model = paymentScreenshotUri,
                            contentDescription = "Payment Screenshot",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(90.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                    }
                }
            }
        }

        // Order Summary Card
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
            border = BorderStroke(1.dp, BrightGold)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                SummaryRow("Subtotal (${effectiveItems.sumOf { it.quantity }} items)", "₹$subtotal", PureWhite)
                SummaryRow("Delivery Charge", if (deliveryCharge == 0) "FREE" else "₹$deliveryCharge", BrightGold)
                HorizontalDivider(color = PureWhite.copy(alpha = 0.2f), modifier = Modifier.padding(vertical = 4.dp))
                SummaryRow("Total Payable", "₹$totalPayable", BrightGold, isBold = true)
            }
        }

        if (formError != null) {
            Text(
                text = formError!!,
                color = CrimsonError,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp
            )
        }

        Button(
            onClick = {
                when {
                    effectiveItems.isEmpty() -> formError = "Please select at least one product."
                    customerName.isBlank() -> formError = "Please enter customer name."
                    mobileNumber.length != 10 -> formError = "Please enter a valid 10-digit mobile number."
                    fullAddress.isBlank() -> formError = "Please enter full delivery address."
                    else -> {
                        formError = null
                        onPlaceOrder(
                            customerName,
                            mobileNumber,
                            fullAddress,
                            cityPincode,
                            deliveryMode,
                            roadRouteDetails,
                            if (deliveryMode == DeliveryMode.EXPRESS_1HOUR_50KM) expressDistanceKm else 0,
                            paymentMethod,
                            paymentScreenshotUri,
                            customInstructions,
                            attachedPhotoUri,
                            attachedPdfUri,
                            attachedPdfName,
                            effectiveItems,
                            cartItems.isNotEmpty()
                        )
                    }
                }
            },
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("place_order_submit_btn")
        ) {
            Icon(Icons.Filled.ShoppingBag, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("${strings.placeOrder} · ₹$totalPayable", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
        }

        OutlinedButton(
            onClick = { onWhatsAppOrderClick(effectiveItems, totalPayable) },
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.5.dp, EmeraldSuccess),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("${strings.whatsappOrder} (9286507062)", color = EmeraldSuccess, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun DeliveryOptionRow(
    selected: Boolean,
    enabled: Boolean,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(10.dp),
        color = if (selected) ObsidianBlack.copy(alpha = 0.06f) else MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, if (selected) DeepBronzeGold else MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(selected = selected, onClick = onClick, enabled = enabled)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp,
                    color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PaymentOptionRow(selected: Boolean, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(text = title, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal, fontSize = 14.sp)
    }
}

@Composable
private fun SummaryRow(label: String, value: String, color: androidx.compose.ui.graphics.Color, isBold: Boolean = false) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = PureWhite.copy(alpha = 0.85f), fontSize = if (isBold) 15.sp else 13.sp, fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal)
        Text(value, color = color, fontSize = if (isBold) 16.sp else 13.sp, fontWeight = FontWeight.Bold)
    }
}
