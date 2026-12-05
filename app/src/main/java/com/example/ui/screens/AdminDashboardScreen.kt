package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.components.ProductVisual
import com.example.ui.i18n.UiStrings
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CrimsonError
import com.example.ui.theme.DeepBronzeGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.util.IntentHelpers
import com.example.viewmodel.CustomerSummary
import com.example.viewmodel.OrderStatuses

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdminDashboardScreen(
    isAuthenticated: Boolean,
    isPinConfigured: Boolean,
    authError: String?,
    products: List<ProductEntity>,
    orders: List<OrderEntity>,
    customers: List<CustomerSummary>,
    settings: StoreSettingsEntity,
    promoBanners: List<PromoBannerEntity>,
    categoryConfigs: List<CategoryConfigEntity>,
    strings: UiStrings,
    onLogin: (String) -> Unit,
    onLogout: () -> Unit,
    onSaveProduct: (ProductEntity) -> Unit,
    onDeleteProduct: (Long) -> Unit,
    onUpdateOrderStatus: (Long, String) -> Unit,
    onUpdatePaymentStatus: (Long, String) -> Unit,
    onUpdateOrderEta: (Long, String) -> Unit,
    onSaveSettings: (StoreSettingsEntity) -> Unit,
    onSavePromoBanner: (PromoBannerEntity) -> Unit,
    onUpdateCategoryConfig: (CategoryConfigEntity) -> Unit,
    onChangeAdminPin: (String, String, (Boolean) -> Unit) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    if (!isAuthenticated) {
        var pinInput by remember { mutableStateOf("") }
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(24.dp),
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
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AdminPanelSettings,
                        contentDescription = null,
                        tint = BrightGold,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(strings.adminLoginTitle, style = MaterialTheme.typography.headlineSmall, color = PureWhite)
                    Text(
                        text = if (isPinConfigured)
                            "Enter your secure Admin PIN to manage products, prices, orders & bank details."
                        else
                            "First-time setup: Choose a secure 4+ digit Admin PIN to protect your store dashboard.",
                        style = MaterialTheme.typography.bodySmall,
                        color = PureWhite.copy(alpha = 0.78f)
                    )
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { pinInput = it.filter { ch -> ch.isDigit() }.take(8) },
                        label = { Text(if (isPinConfigured) "Admin PIN" else "Create Admin PIN (min 4 digits)") },
                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = BrightGold) },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_pin_input")
                    )
                    if (authError != null) {
                        Text(authError, color = CrimsonError, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = { onLogin(pinInput) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrightGold, contentColor = ObsidianBlack),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_login_submit_btn")
                    ) {
                        Text(if (isPinConfigured) "Unlock Admin Panel" else "Set PIN & Enter Dashboard", fontWeight = FontWeight.ExtraBold)
                    }
                }
            }
        }
        return
    }

    var activeTab by remember { mutableIntStateOf(0) }
    var editingProduct by remember { mutableStateOf<ProductEntity?>(null) }
    var showAddProductDialog by remember { mutableStateOf(false) }
    var productSearch by remember { mutableStateOf("") }
    var orderFilter by remember { mutableStateOf("ALL") }

    val tabs = listOf("Overview", "Products", "Orders", "Customers", "Payments", "Delivery & Store")

    if (showAddProductDialog || editingProduct != null) {
        ProductEditorDialog(
            initialProduct = editingProduct,
            onDismiss = {
                showAddProductDialog = false
                editingProduct = null
            },
            onSave = { saved ->
                onSaveProduct(saved)
                showAddProductDialog = false
                editingProduct = null
            }
        )
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Admin Header Strip
        Surface(color = ObsidianBlack, contentColor = PureWhite) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(strings.adminDashboard, style = MaterialTheme.typography.titleMedium, color = BrightGold)
                OutlinedButton(
                    onClick = onLogout,
                    border = BorderStroke(1.dp, BrightGold.copy(alpha = 0.5f)),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Lock Admin", tint = BrightGold, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Lock", color = PureWhite, fontSize = 11.sp)
                }
            }
        }

        ScrollableTabRow(
            selectedTabIndex = activeTab,
            containerColor = MaterialTheme.colorScheme.surface,
            edgePadding = 12.dp
        ) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = activeTab == idx,
                    onClick = { activeTab = idx },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (activeTab == idx) FontWeight.Bold else FontWeight.Normal,
                            fontSize = 13.sp
                        )
                    }
                )
            }
        }

        when (activeTab) {
            0 -> {
                // Overview Tab
                val totalSales = orders.filter { it.orderStatus != OrderStatuses.CANCELLED }.sumOf { it.totalPayable }
                val pendingCount = orders.count { it.orderStatus != OrderStatuses.DELIVERED && it.orderStatus != OrderStatuses.CANCELLED }
                val completedCount = orders.count { it.orderStatus == OrderStatuses.DELIVERED }
                val lowStock = products.filter { it.stock <= 10 }

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            MetricTile(strings.totalSales, "₹$totalSales", BrightGold, Modifier.weight(1f))
                            MetricTile(strings.totalProducts, "${products.size}", PureWhite, Modifier.weight(1f))
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            MetricTile(strings.pendingOrders, "$pendingCount", AmberWarning, Modifier.weight(1f))
                            MetricTile(strings.completedOrders, "$completedCount", EmeraldSuccess, Modifier.weight(1f))
                        }
                    }
                    item {
                        Text("Low Stock Alerts (${lowStock.size})", style = MaterialTheme.typography.titleMedium)
                    }
                    if (lowStock.isEmpty()) {
                        item {
                            Text("All ${products.size} products have healthy stock levels.", fontSize = 13.sp, color = EmeraldSuccess)
                        }
                    } else {
                        items(lowStock.take(15)) { p ->
                            Card(shape = RoundedCornerShape(10.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ProductVisual(
                                        product = p,
                                        modifier = Modifier.size(52.dp),
                                        showDetailsOverlay = false
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(p.name, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                                        Text("Stock left: ${p.stock}", color = CrimsonError, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    TextButton(onClick = { editingProduct = p }) { Text("Edit") }
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                // Products Management Tab
                val list = products.filter {
                    productSearch.isBlank() || it.name.contains(productSearch, ignoreCase = true) || it.subCategory.contains(productSearch, ignoreCase = true)
                }
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = productSearch,
                            onValueChange = { productSearch = it },
                            label = { Text("Filter ${products.size} products") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        Button(
                            onClick = { showAddProductDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.testTag("admin_add_product_btn")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = "Add product")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add")
                        }
                    }
                    LazyColumn(
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(list, key = { it.id }) { prod ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    ProductVisual(
                                        product = prod,
                                        modifier = Modifier.size(58.dp),
                                        showDetailsOverlay = false
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(prod.name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                        Text("${prod.category} · ${prod.subCategory}", fontSize = 11.sp, color = DeepBronzeGold)
                                        Text("MRP ₹${prod.mrp} → ₹${prod.sellingPrice} · Stock ${prod.stock}", fontSize = 12.sp)
                                    }
                                    Row {
                                        IconButton(onClick = { editingProduct = prod }) {
                                            Icon(Icons.Filled.Edit, contentDescription = "Edit ${prod.name}")
                                        }
                                        IconButton(onClick = { onDeleteProduct(prod.id) }) {
                                            Icon(Icons.Filled.Delete, contentDescription = "Delete ${prod.name}", tint = CrimsonError)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            2 -> {
                // Orders Management Tab
                val filteredOrders = when (orderFilter) {
                    "PENDING" -> orders.filter { it.orderStatus != OrderStatuses.DELIVERED && it.orderStatus != OrderStatuses.CANCELLED }
                    "COMPLETED" -> orders.filter { it.orderStatus == OrderStatuses.DELIVERED }
                    else -> orders
                }
                LazyColumn(
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("ALL" to "All (${orders.size})", "PENDING" to "Pending", "COMPLETED" to "Completed").forEach { (key, label) ->
                                FilterChip(
                                    selected = orderFilter == key,
                                    onClick = { orderFilter = key },
                                    label = { Text(label, fontSize = 12.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = ObsidianBlack,
                                        selectedLabelColor = BrightGold
                                    )
                                )
                            }
                        }
                    }

                    if (filteredOrders.isEmpty()) {
                        item { Text("No orders in this filter yet.", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    } else {
                        items(filteredOrders, key = { it.id }) { order ->
                            var etaDraft by remember(order.id, order.estimatedDeliveryDate) { mutableStateOf(order.estimatedDeliveryDate) }
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.55f))
                            ) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text("${order.orderNumber} · ${order.customerName}", fontWeight = FontWeight.Bold)
                                        Text("₹${order.totalPayable}", fontWeight = FontWeight.ExtraBold, color = DeepBronzeGold)
                                    }
                                    Text("📞 ${order.mobileNumber} · ${order.fullAddress}, ${order.cityPincode}", fontSize = 12.sp)
                                    Text("Delivery: ${order.deliveryMode.replace("_", " ")} · ${order.estimatedDeliveryDate}", fontSize = 11.sp, color = DeepBronzeGold, fontWeight = FontWeight.SemiBold)
                                    if (order.roadRouteDetails.isNotBlank()) {
                                        Text("Road/Route (${if (order.expressDistanceKm > 0) "${order.expressDistanceKm} KM" else "<50 KM"}): ${order.roadRouteDetails}", fontSize = 11.sp, color = EmeraldSuccess, fontWeight = FontWeight.SemiBold)
                                    }
                                    Text("Items: ${order.itemsSummary}", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                    if (order.customInstructions.isNotBlank()) {
                                        Text("Instructions: ${order.customInstructions}", fontSize = 12.sp, color = DeepBronzeGold)
                                    }

                                    // Attachments inspection
                                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                        if (order.attachedPhotoUri.isNotBlank()) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("Design Photo", fontSize = 10.sp)
                                                AsyncImage(
                                                    model = order.attachedPhotoUri,
                                                    contentDescription = "Customer Design",
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(8.dp))
                                                )
                                            }
                                        }
                                        if (order.paymentScreenshotUri.isNotBlank()) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("Payment Proof", fontSize = 10.sp)
                                                AsyncImage(
                                                    model = order.paymentScreenshotUri,
                                                    contentDescription = "Payment Screenshot",
                                                    contentScale = ContentScale.Crop,
                                                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(8.dp))
                                                )
                                            }
                                        }
                                        if (order.attachedPdfUri.isNotBlank()) {
                                            OutlinedButton(onClick = { IntentHelpers.openFileUri(context, order.attachedPdfUri, "application/pdf") }) {
                                                Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(order.attachedPdfName.ifBlank { "Open PDF" }, fontSize = 11.sp)
                                            }
                                        }
                                    }

                                    Text("Order Status", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        OrderStatuses.all.forEach { st ->
                                            FilterChip(
                                                selected = order.orderStatus == st,
                                                onClick = { onUpdateOrderStatus(order.id, st) },
                                                label = { Text(st.replace("_", " "), fontSize = 10.sp) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = ObsidianBlack,
                                                    selectedLabelColor = BrightGold
                                                )
                                            )
                                        }
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        listOf("PENDING_VERIFICATION", "PAID", "VERIFIED").forEach { pst ->
                                            FilterChip(
                                                selected = order.paymentStatus == pst,
                                                onClick = { onUpdatePaymentStatus(order.id, pst) },
                                                label = { Text(pst.replace("_", " "), fontSize = 10.sp) }
                                            )
                                        }
                                    }

                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        OutlinedTextField(
                                            value = etaDraft,
                                            onValueChange = { etaDraft = it },
                                            label = { Text("Estimated Delivery Date") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Button(
                                            onClick = { onUpdateOrderEta(order.id, etaDraft) },
                                            colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack, contentColor = BrightGold)
                                        ) {
                                            Text("Update", fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            3 -> {
                // Customers Directory Tab
                LazyColumn(
                    contentPadding = PaddingValues(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (customers.isEmpty()) {
                        item { Text("Customers will appear here automatically after orders are placed.") }
                    } else {
                        items(customers) { c ->
                            Card(shape = RoundedCornerShape(12.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(c.name, fontWeight = FontWeight.Bold)
                                        Text("${c.mobile} · ${c.cityPincode}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text("${c.orderCount} Orders · Total Spend ₹${c.totalSpend}", fontSize = 12.sp, color = DeepBronzeGold, fontWeight = FontWeight.SemiBold)
                                    }
                                    Row {
                                        IconButton(onClick = { IntentHelpers.dialBusinessNumber(context, c.mobile) }) {
                                            Icon(Icons.Filled.Call, contentDescription = "Call customer")
                                        }
                                        IconButton(onClick = { IntentHelpers.openWhatsAppOrder(context, c.mobile, "Hello ${c.name}, regarding your order at Pandey Printing Center:") }) {
                                            Icon(Icons.Filled.Chat, contentDescription = "WhatsApp customer", tint = EmeraldSuccess)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            4 -> {
                // Payments Configuration Tab
                LazyColumn(contentPadding = PaddingValues(14.dp), modifier = Modifier.fillMaxSize()) {
                    item {
                        AdminPaymentSettingsSection(settings = settings, onSaveSettings = onSaveSettings)
                    }
                }
            }

            5 -> {
                // Delivery, Categories, Banners & Security Tab
                LazyColumn(contentPadding = PaddingValues(14.dp), modifier = Modifier.fillMaxSize()) {
                    item {
                        AdminDeliveryAndStoreSection(
                            settings = settings,
                            promoBanners = promoBanners,
                            categoryConfigs = categoryConfigs,
                            onSaveSettings = onSaveSettings,
                            onSavePromoBanner = onSavePromoBanner,
                            onUpdateCategoryConfig = onUpdateCategoryConfig,
                            onChangeAdminPin = onChangeAdminPin
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricTile(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ObsidianBlack,
        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.5f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(label, fontSize = 11.sp, color = PureWhite.copy(alpha = 0.72f))
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = valueColor)
        }
    }
}
