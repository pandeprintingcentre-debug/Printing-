package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.AppLanguage
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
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
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductDetailScreen(
    product: ProductEntity,
    language: AppLanguage,
    strings: UiStrings,
    calculateBannerPrice: (ProductEntity, Double?, Double?, String, String) -> Int,
    onBack: () -> Unit,
    onAddToCart: (
        qty: Int,
        size: String,
        customW: String,
        customH: String,
        material: String,
        quality: String,
        unitPrice: Int,
        photoUri: String,
        pdfUri: String,
        pdfName: String,
        instructions: String
    ) -> Unit,
    onOrderNow: (
        qty: Int,
        size: String,
        customW: String,
        customH: String,
        material: String,
        quality: String,
        unitPrice: Int,
        photoUri: String,
        pdfUri: String,
        pdfName: String,
        instructions: String
    ) -> Unit,
    onWhatsAppProduct: (qty: Int, size: String, instructions: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isBanner = product.category == ProductCategory.BANNER_PRINTING.key
    val isCustomEligible = product.isCustomizable || isBanner || product.category == ProductCategory.PHOTO_FRAMES.key

    val materials = remember(product.materialOptions) {
        product.materialOptions.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    }
    val qualities = remember(product.qualityOptions) {
        product.qualityOptions.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    }

    var quantity by remember { mutableIntStateOf(1) }
    var selectedMaterial by remember(product.id) { mutableStateOf(materials.firstOrNull() ?: "") }
    var selectedQuality by remember(product.id) { mutableStateOf(qualities.firstOrNull() ?: "") }
    var useCustomDimensions by remember { mutableStateOf(false) }
    var customWidthFt by remember { mutableStateOf(if (product.widthFeet > 0) product.widthFeet.toString() else "") }
    var customHeightFt by remember { mutableStateOf(if (product.heightFeet > 0) product.heightFeet.toString() else "") }
    var photoUri by remember { mutableStateOf("") }
    var pdfUri by remember { mutableStateOf("") }
    var pdfName by remember { mutableStateOf("") }
    var instructions by remember { mutableStateOf("") }
    var addedNotice by remember { mutableStateOf(false) }

    val photoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            val (savedUri, _) = IntentHelpers.copyUriToAppStorage(context, uri, "design_photo")
            photoUri = savedUri
        }
    }

    val pdfPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            val (savedUri, name) = IntentHelpers.copyUriToAppStorage(context, uri, "design_pdf")
            pdfUri = savedUri
            pdfName = name
        }
    }

    val computedW = customWidthFt.toDoubleOrNull()
    val computedH = customHeightFt.toDoubleOrNull()
    val effectiveSize = if (isBanner && useCustomDimensions && computedW != null && computedH != null && computedW > 0 && computedH > 0) {
        val wIn = (computedW * 12).roundToInt()
        val hIn = (computedH * 12).roundToInt()
        "${customWidthFt}×${customHeightFt} Feet (${wIn}×${hIn} Inches)"
    } else {
        product.sizeLabel
    }

    val liveUnitPrice = if (isBanner) {
        calculateBannerPrice(
            product,
            if (useCustomDimensions) computedW else null,
            if (useCustomDimensions) computedH else null,
            selectedMaterial,
            selectedQuality
        )
    } else {
        product.sellingPrice
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 28.dp)
    ) {
        // Back bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("detail_back_button")) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = product.subCategory,
                style = MaterialTheme.typography.titleMedium,
                color = DeepBronzeGold
            )
        }

        // Visual Preview
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(220.dp)
        ) {
            ProductVisual(
                product = product,
                modifier = Modifier.fillMaxSize(),
                showDetailsOverlay = true
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = if (language == AppLanguage.HINDI && product.nameHi.isNotBlank()) product.nameHi else product.name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Price Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "₹$liveUnitPrice",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                if (product.mrp > liveUnitPrice) {
                    Text(
                        text = "${strings.mrp} ₹${product.mrp}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textDecoration = TextDecoration.LineThrough
                    )
                    Surface(color = ObsidianBlack, shape = RoundedCornerShape(6.dp)) {
                        Text(
                            text = "${((product.mrp - liveUnitPrice) * 100 / product.mrp)}% ${strings.off}",
                            color = BrightGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            val stockText = if (product.stock > 0) "${strings.inStock}: ${product.stock}" else strings.outOfStock
            Text(
                text = stockText,
                color = if (product.stock > 0) EmeraldSuccess else CrimsonError,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Size & Pages metadata card
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    if (effectiveSize.isNotBlank()) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(strings.sizeLabel, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text(effectiveSize, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                    if (product.pageCount > 0) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(strings.pagesLabel, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("${product.pageCount} Pages", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Banner Options: Material, Quality, Custom Dimensions
            if (isBanner) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(strings.materialOption, style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    materials.forEach { mat ->
                        FilterChip(
                            selected = selectedMaterial == mat,
                            onClick = { selectedMaterial = mat },
                            label = { Text(mat, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ObsidianBlack,
                                selectedLabelColor = BrightGold
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(strings.printQuality, style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    qualities.forEach { qual ->
                        FilterChip(
                            selected = selectedQuality == qual,
                            onClick = { selectedQuality = qual },
                            label = { Text(qual, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ObsidianBlack,
                                selectedLabelColor = BrightGold
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(strings.customDimensions, style = MaterialTheme.typography.titleSmall)
                            Switch(
                                checked = useCustomDimensions,
                                onCheckedChange = { useCustomDimensions = it }
                            )
                        }
                        if (useCustomDimensions) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedTextField(
                                    value = customWidthFt,
                                    onValueChange = { customWidthFt = it },
                                    label = { Text(strings.widthFeet) },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = customHeightFt,
                                    onValueChange = { customHeightFt = it },
                                    label = { Text(strings.heightFeet) },
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (computedW != null && computedH != null && computedW > 0 && computedH > 0) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "= ${(computedW * 12).roundToInt()}×${(computedH * 12).roundToInt()} Inches · Estimated ₹$liveUnitPrice/banner",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = DeepBronzeGold
                                )
                            }
                        }
                    }
                }
            }

            // Design Upload & Custom Instructions (for Banners & Custom Frames)
            if (isCustomEligible) {
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = if (language == AppLanguage.HINDI) "अपनी डिज़ाइन / फोटो अपलोड करें" else "Upload Design, Photo or PDF",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = {
                            photoPicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.PhotoLibrary, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.uploadPhoto, fontSize = 11.sp, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { pdfPicker.launch(arrayOf("application/pdf")) },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(strings.uploadPdf, fontSize = 11.sp, maxLines = 1)
                    }
                }

                if (photoUri.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(
                            model = photoUri,
                            contentDescription = "Uploaded Design",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Photo attached", fontSize = 12.sp, color = EmeraldSuccess, fontWeight = FontWeight.SemiBold)
                    }
                }
                if (pdfUri.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.AttachFile, contentDescription = null, tint = DeepBronzeGold, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("PDF: $pdfName", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = DeepBronzeGold)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = instructions,
                    onValueChange = { instructions = it },
                    label = { Text(strings.customInstructions) },
                    placeholder = { Text("Name on frame/banner, date, colour preference...") },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(12.dp))

            // Quantity & Subtotal
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Quantity", style = MaterialTheme.typography.titleMedium)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { if (quantity > 1) quantity-- }) {
                        Icon(Icons.Filled.Remove, contentDescription = "Decrease quantity")
                    }
                    Text(
                        text = "$quantity",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                    IconButton(onClick = { if (quantity < product.stock.coerceAtLeast(1)) quantity++ }) {
                        Icon(Icons.Filled.Add, contentDescription = "Increase quantity")
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (addedNotice) {
                Surface(
                    color = EmeraldSuccess.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {
                    Text(
                        text = "✓ ${strings.addedToCart}",
                        color = EmeraldSuccess,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = {
                        onAddToCart(
                            quantity, effectiveSize,
                            if (useCustomDimensions) customWidthFt else "",
                            if (useCustomDimensions) customHeightFt else "",
                            selectedMaterial, selectedQuality, liveUnitPrice,
                            photoUri, pdfUri, pdfName, instructions
                        )
                        addedNotice = true
                    },
                    enabled = product.stock > 0,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, ObsidianBlack),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("detail_add_to_cart_btn")
                ) {
                    Icon(Icons.Filled.AddShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.addToCart, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        onOrderNow(
                            quantity, effectiveSize,
                            if (useCustomDimensions) customWidthFt else "",
                            if (useCustomDimensions) customHeightFt else "",
                            selectedMaterial, selectedQuality, liveUnitPrice,
                            photoUri, pdfUri, pdfName, instructions
                        )
                    },
                    enabled = product.stock > 0,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ObsidianBlack,
                        contentColor = BrightGold
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("detail_order_now_btn")
                ) {
                    Icon(Icons.Filled.ShoppingBag, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(strings.orderNow, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = { onWhatsAppProduct(quantity, effectiveSize, instructions) },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = EmeraldSuccess,
                    contentColor = PureWhite
                ),
                contentPadding = PaddingValues(vertical = 13.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("detail_whatsapp_order_btn")
            ) {
                Icon(Icons.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("${strings.whatsappOrder} (9286507062)", fontWeight = FontWeight.Bold)
            }
        }
    }
}
