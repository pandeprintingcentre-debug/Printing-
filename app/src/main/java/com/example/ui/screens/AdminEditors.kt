package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepBronzeGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.util.IntentHelpers

@Composable
fun ProductEditorDialog(
    initialProduct: ProductEntity?,
    onDismiss: () -> Unit,
    onSave: (ProductEntity) -> Unit
) {
    val context = LocalContext.current
    var category by remember { mutableStateOf(initialProduct?.category ?: ProductCategory.PHOTO_FRAMES.key) }
    var subCategory by remember { mutableStateOf(initialProduct?.subCategory ?: "Customised") }
    var name by remember { mutableStateOf(initialProduct?.name ?: "") }
    var nameHi by remember { mutableStateOf(initialProduct?.nameHi ?: "") }
    var description by remember { mutableStateOf(initialProduct?.description ?: "") }
    var sizeLabel by remember { mutableStateOf(initialProduct?.sizeLabel ?: "") }
    var pageCountText by remember { mutableStateOf(if ((initialProduct?.pageCount ?: 0) > 0) initialProduct!!.pageCount.toString() else "") }
    var mrpText by remember { mutableStateOf(initialProduct?.mrp?.toString() ?: "") }
    var priceText by remember { mutableStateOf(initialProduct?.sellingPrice?.toString() ?: "") }
    var stockText by remember { mutableStateOf(initialProduct?.stock?.toString() ?: "25") }
    var customImageUri by remember { mutableStateOf(initialProduct?.customImageUri ?: "") }
    var isFeatured by remember { mutableStateOf(initialProduct?.isFeatured ?: false) }
    var isCustomizable by remember { mutableStateOf(initialProduct?.isCustomizable ?: (category == ProductCategory.BANNER_PRINTING.key || category == ProductCategory.PHOTO_FRAMES.key)) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        if (uri != null) {
            val (saved, _) = IntentHelpers.copyUriToAppStorage(context, uri, "prod_img")
            customImageUri = saved
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (initialProduct == null) "Add New Product" else "Edit Product",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Category", style = MaterialTheme.typography.labelMedium)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    ProductCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = category == cat.key,
                            onClick = { category = cat.key },
                            label = { Text(cat.name.replace("_", " "), fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ObsidianBlack,
                                selectedLabelColor = BrightGold
                            )
                        )
                    }
                }
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Product Name (English)") }, singleLine = true)
                OutlinedTextField(value = nameHi, onValueChange = { nameHi = it }, label = { Text("Product Name (Hindi optional)") }, singleLine = true)
                OutlinedTextField(value = subCategory, onValueChange = { subCategory = it }, label = { Text("Sub-Category") }, singleLine = true)
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Description") }, minLines = 2)
                OutlinedTextField(value = sizeLabel, onValueChange = { sizeLabel = it }, label = { Text("Size (e.g. 8×10 Inches or 4×2 Feet)") }, singleLine = true)
                if (category == ProductCategory.NOTEBOOKS_BOOKS.key) {
                    OutlinedTextField(
                        value = pageCountText,
                        onValueChange = { pageCountText = it.filter { c -> c.isDigit() } },
                        label = { Text("Page Count") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = mrpText,
                        onValueChange = { mrpText = it.filter { c -> c.isDigit() } },
                        label = { Text("MRP (₹)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = priceText,
                        onValueChange = { priceText = it.filter { c -> c.isDigit() } },
                        label = { Text("Selling (₹)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                OutlinedTextField(
                    value = stockText,
                    onValueChange = { stockText = it.filter { c -> c.isDigit() } },
                    label = { Text("Stock Quantity") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                OutlinedButton(
                    onClick = { imagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.PhotoLibrary, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (customImageUri.isBlank()) "Upload Product Image" else "Change Product Image ✓")
                }
                if (customImageUri.isNotBlank()) {
                    AsyncImage(
                        model = customImageUri,
                        contentDescription = "Product image preview",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(72.dp).clip(RoundedCornerShape(8.dp))
                    )
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Featured on Home", fontSize = 13.sp)
                    Switch(checked = isFeatured, onCheckedChange = { isFeatured = it })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Allow Design Upload", fontSize = 13.sp)
                    Switch(checked = isCustomizable, onCheckedChange = { isCustomizable = it })
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val mrp = mrpText.toIntOrNull() ?: 100
                    val selling = priceText.toIntOrNull() ?: mrp
                    val stock = stockText.toIntOrNull() ?: 10
                    val defaultKey = when (ProductCategory.fromKey(category)) {
                        ProductCategory.PHOTO_FRAMES -> "frame_custom"
                        ProductCategory.STATIONERY -> "pen_ball"
                        ProductCategory.NOTEBOOKS_BOOKS -> "notebook_single"
                        ProductCategory.BANNER_PRINTING -> "banner_custom"
                    }
                    if (name.isNotBlank()) {
                        onSave(
                            (initialProduct ?: ProductEntity(
                                category = category,
                                subCategory = subCategory,
                                name = name,
                                description = description,
                                mrp = mrp,
                                sellingPrice = selling,
                                stock = stock,
                                imageKey = defaultKey
                            )).copy(
                                category = category,
                                subCategory = subCategory.ifBlank { "General" },
                                name = name.trim(),
                                nameHi = nameHi.trim(),
                                description = description.trim(),
                                sizeLabel = sizeLabel.trim(),
                                pageCount = pageCountText.toIntOrNull() ?: 0,
                                mrp = mrp,
                                sellingPrice = selling,
                                stock = stock,
                                customImageUri = customImageUri,
                                isFeatured = isFeatured,
                                isCustomizable = isCustomizable
                            )
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold)
            ) {
                Text("Save Product")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun AdminPaymentSettingsSection(
    settings: StoreSettingsEntity,
    onSaveSettings: (StoreSettingsEntity) -> Unit
) {
    val context = LocalContext.current
    var upiId by remember(settings.upiId) { mutableStateOf(settings.upiId) }
    var qrUri by remember(settings.qrCodeImageUri) { mutableStateOf(settings.qrCodeImageUri) }
    var holderName by remember(settings.accountHolderName) { mutableStateOf(settings.accountHolderName) }
    var bankName by remember(settings.bankName) { mutableStateOf(settings.bankName) }
    var accountNumber by remember(settings.accountNumber) { mutableStateOf(settings.accountNumber) }
    var ifscCode by remember(settings.ifscCode) { mutableStateOf(settings.ifscCode) }
    var showBankPublicly by remember(settings.showBankDetailsPublicly) { mutableStateOf(settings.showBankDetailsPublicly) }
    var codEnabled by remember(settings.isCodEnabled) { mutableStateOf(settings.isCodEnabled) }
    var savedBanner by remember { mutableStateOf(false) }

    val qrPicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        if (uri != null) {
            val (saved, _) = IntentHelpers.copyUriToAppStorage(context, uri, "qr_code")
            qrUri = saved
        }
    }

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Payment & Bank Details (Admin Editable)", style = MaterialTheme.typography.titleMedium)
            Text(
                text = "Enter actual business UPI / Bank details below. Private bank details are hidden on Checkout unless explicitly enabled.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            OutlinedTextField(
                value = upiId,
                onValueChange = { upiId = it },
                label = { Text("UPI ID (e.g. yourname@upi)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedButton(
                onClick = { qrPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.QrCode2, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (qrUri.isBlank()) "Upload Payment QR Code" else "Change Payment QR Code ✓")
            }
            if (qrUri.isNotBlank()) {
                AsyncImage(
                    model = qrUri,
                    contentDescription = "Admin QR Code",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(130.dp).clip(RoundedCornerShape(10.dp))
                )
            }

            OutlinedTextField(
                value = holderName,
                onValueChange = { holderName = it },
                label = { Text("Bank Account Holder Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = bankName,
                onValueChange = { bankName = it },
                label = { Text("Bank Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = accountNumber,
                onValueChange = { accountNumber = it },
                label = { Text("Account Number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = ifscCode,
                onValueChange = { ifscCode = it.uppercase() },
                label = { Text("IFSC Code") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Display Bank Details Publicly", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    Text("Only show Account No. & IFSC on Checkout when ON", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = showBankPublicly, onCheckedChange = { showBankPublicly = it })
            }

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Enable Cash on Delivery (COD)", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                Switch(checked = codEnabled, onCheckedChange = { codEnabled = it })
            }

            if (savedBanner) {
                Text("✓ Payment details saved securely", color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }

            Button(
                onClick = {
                    onSaveSettings(
                        settings.copy(
                            upiId = upiId.trim(),
                            qrCodeImageUri = qrUri,
                            accountHolderName = holderName.trim(),
                            bankName = bankName.trim(),
                            accountNumber = accountNumber.trim(),
                            ifscCode = ifscCode.trim(),
                            showBankDetailsPublicly = showBankPublicly,
                            isCodEnabled = codEnabled
                        )
                    )
                    savedBanner = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Save Payment Details", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AdminDeliveryAndStoreSection(
    settings: StoreSettingsEntity,
    promoBanners: List<PromoBannerEntity>,
    categoryConfigs: List<CategoryConfigEntity>,
    onSaveSettings: (StoreSettingsEntity) -> Unit,
    onSavePromoBanner: (PromoBannerEntity) -> Unit,
    onUpdateCategoryConfig: (CategoryConfigEntity) -> Unit,
    onChangeAdminPin: (String, String, (Boolean) -> Unit) -> Unit
) {
    var localFee by remember(settings.localDeliveryCharge) { mutableStateOf(settings.localDeliveryCharge.toString()) }
    var freeThreshold by remember(settings.freeLocalDeliveryThreshold) { mutableStateOf(settings.freeLocalDeliveryThreshold.toString()) }
    var allIndiaEnabled by remember(settings.isAllIndiaDeliveryEnabled) { mutableStateOf(settings.isAllIndiaDeliveryEnabled) }
    var allIndiaFee by remember(settings.allIndiaDeliveryCharge) { mutableStateOf(settings.allIndiaDeliveryCharge.toString()) }
    var localDays by remember(settings.estimatedLocalDays) { mutableStateOf(settings.estimatedLocalDays) }
    var allIndiaDays by remember(settings.estimatedAllIndiaDays) { mutableStateOf(settings.estimatedAllIndiaDays) }
    var tenMinAvailable by remember(settings.is10MinDeliveryAvailable) { mutableStateOf(settings.is10MinDeliveryAvailable) }
    var tenMinConfirmed by remember(settings.tenMinDeliveryConfirmedByAdmin) { mutableStateOf(settings.tenMinDeliveryConfirmedByAdmin) }
    var tenMinFee by remember(settings.tenMinDeliveryCharge) { mutableStateOf(settings.tenMinDeliveryCharge.toString()) }
    var oneHourEnabled by remember(settings.is1Hour50KmDeliveryEnabled) { mutableStateOf(settings.is1Hour50KmDeliveryEnabled) }
    var oneHourFee by remember(settings.oneHour50KmDeliveryCharge) { mutableStateOf(settings.oneHour50KmDeliveryCharge.toString()) }
    var oneHourRadius by remember(settings.maxExpressRadiusKm) { mutableStateOf(settings.maxExpressRadiusKm.toString()) }
    var storeAddr by remember(settings.storeAddress) { mutableStateOf(settings.storeAddress) }
    var savedDeliveryNotice by remember { mutableStateOf(false) }

    var currentPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var pinFeedback by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Delivery Management Card
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Delivery Charges, 1-Hour (<50 KM) & Express Control", style = MaterialTheme.typography.titleMedium)

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = localFee,
                        onValueChange = { localFee = it.filter { c -> c.isDigit() } },
                        label = { Text("Local Charge (₹)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = freeThreshold,
                        onValueChange = { freeThreshold = it.filter { c -> c.isDigit() } },
                        label = { Text("Free Above (₹)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                OutlinedTextField(value = localDays, onValueChange = { localDays = it }, label = { Text("Local ETA Label") }, singleLine = true, modifier = Modifier.fillMaxWidth())

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("1-Hour Express Delivery (<50 KM)", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("Road delivery within 1 hour up to 50 KM", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = oneHourEnabled, onCheckedChange = { oneHourEnabled = it })
                }
                if (oneHourEnabled) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = oneHourFee,
                            onValueChange = { oneHourFee = it.filter { c -> c.isDigit() } },
                            label = { Text("1-Hour Charge (₹)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = oneHourRadius,
                            onValueChange = { oneHourRadius = it.filter { c -> c.isDigit() } },
                            label = { Text("Radius (KM)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Enable All India Delivery", fontWeight = FontWeight.SemiBold)
                    Switch(checked = allIndiaEnabled, onCheckedChange = { allIndiaEnabled = it })
                }
                if (allIndiaEnabled) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = allIndiaFee,
                            onValueChange = { allIndiaFee = it.filter { c -> c.isDigit() } },
                            label = { Text("All India Fee (₹)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = allIndiaDays,
                            onValueChange = { allIndiaDays = it },
                            label = { Text("All India ETA") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("10-Min Delivery (<50 KM) Operational", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("Only active for customers when BOTH toggles are confirmed", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(checked = tenMinAvailable, onCheckedChange = { tenMinAvailable = it })
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Admin Confirm 10-Min Dispatch", fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = DeepBronzeGold)
                    Switch(checked = tenMinConfirmed, onCheckedChange = { tenMinConfirmed = it })
                }
                OutlinedTextField(
                    value = tenMinFee,
                    onValueChange = { tenMinFee = it.filter { c -> c.isDigit() } },
                    label = { Text("10-Min Express Charge (₹)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = storeAddr,
                    onValueChange = { storeAddr = it },
                    label = { Text("Store Address") },
                    modifier = Modifier.fillMaxWidth()
                )

                if (savedDeliveryNotice) {
                    Text("✓ Delivery & store settings updated", color = EmeraldSuccess, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }

                Button(
                    onClick = {
                        onSaveSettings(
                            settings.copy(
                                localDeliveryCharge = localFee.toIntOrNull() ?: 40,
                                freeLocalDeliveryThreshold = freeThreshold.toIntOrNull() ?: 499,
                                isAllIndiaDeliveryEnabled = allIndiaEnabled,
                                allIndiaDeliveryCharge = allIndiaFee.toIntOrNull() ?: 99,
                                estimatedLocalDays = localDays.ifBlank { "1–2 Days" },
                                estimatedAllIndiaDays = allIndiaDays.ifBlank { "4–6 Days" },
                                is10MinDeliveryAvailable = tenMinAvailable,
                                tenMinDeliveryConfirmedByAdmin = tenMinConfirmed,
                                tenMinDeliveryCharge = tenMinFee.toIntOrNull() ?: 79,
                                is1Hour50KmDeliveryEnabled = oneHourEnabled,
                                oneHour50KmDeliveryCharge = oneHourFee.toIntOrNull() ?: 59,
                                maxExpressRadiusKm = (oneHourRadius.toIntOrNull() ?: 50).coerceIn(5, 100),
                                storeAddress = storeAddr.trim()
                            )
                        )
                        savedDeliveryNotice = true
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Delivery & Store Settings", fontWeight = FontWeight.Bold)
                }
            }
        }

        // Category Visibility Management
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Manage Categories", style = MaterialTheme.typography.titleMedium)
                categoryConfigs.forEach { cat ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(cat.titleEn, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text(cat.subtitleEn, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = cat.isVisible,
                            onCheckedChange = { onUpdateCategoryConfig(cat.copy(isVisible = it)) }
                        )
                    }
                }
            }
        }

        // Promo Banners Toggle
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Manage Home Promo Banners", style = MaterialTheme.typography.titleMedium)
                promoBanners.forEach { promo ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(promo.titleEn, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text(promo.badgeText, fontSize = 11.sp, color = DeepBronzeGold)
                        }
                        Switch(
                            checked = promo.isActive,
                            onCheckedChange = { onSavePromoBanner(promo.copy(isActive = it)) }
                        )
                    }
                }
            }
        }

        // Change Admin PIN
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Security · Change Admin PIN", style = MaterialTheme.typography.titleMedium)
                OutlinedTextField(
                    value = currentPin,
                    onValueChange = { currentPin = it },
                    label = { Text("Current PIN") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = newPin,
                    onValueChange = { newPin = it },
                    label = { Text("New PIN (min 4 digits)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                if (pinFeedback.isNotBlank()) {
                    Text(pinFeedback, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = DeepBronzeGold)
                }
                OutlinedButton(
                    onClick = {
                        onChangeAdminPin(currentPin, newPin) { ok ->
                            pinFeedback = if (ok) {
                                currentPin = ""
                                newPin = ""
                                "✓ Admin PIN updated successfully"
                            } else {
                                "Current PIN incorrect or new PIN too short"
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update Admin PIN")
                }
            }
        }
    }
}
