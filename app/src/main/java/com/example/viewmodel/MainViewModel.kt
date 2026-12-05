package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.AppLanguage
import com.example.data.local.SavedCustomerProfile
import com.example.data.local.UserPreferencesManager
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.OrderItemEntity
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

enum class ProductSortOption {
    FEATURED,
    PRICE_LOW_HIGH,
    PRICE_HIGH_LOW,
    HIGHEST_DISCOUNT
}

enum class DeliveryMode(val key: String) {
    LOCAL("LOCAL"),
    ALL_INDIA("ALL_INDIA"),
    EXPRESS_10MIN("EXPRESS_10MIN")
}

enum class PaymentMethodOption(val key: String) {
    UPI("UPI"),
    QR_CODE("QR_CODE"),
    BANK_TRANSFER("BANK_TRANSFER"),
    COD("COD")
}

object OrderStatuses {
    const val PLACED = "PLACED"
    const val DESIGN_VERIFIED = "DESIGN_VERIFIED"
    const val PRINTING = "PRINTING"
    const val OUT_FOR_DELIVERY = "OUT_FOR_DELIVERY"
    const val DELIVERED = "DELIVERED"
    const val CANCELLED = "CANCELLED"

    val all = listOf(PLACED, DESIGN_VERIFIED, PRINTING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED)
}

data class CustomerSummary(
    val name: String,
    val mobile: String,
    val address: String,
    val cityPincode: String,
    val orderCount: Int,
    val totalSpend: Int,
    val lastOrderAt: Long
)

class MainViewModel @JvmOverloads constructor(
    application: Application,
    private val repository: StoreRepository = StoreRepository(AppDatabase.getInstance(application)),
    private val prefs: UserPreferencesManager = UserPreferencesManager(application)
) : AndroidViewModel(application) {

    private val _isStoreReady = MutableStateFlow(false)
    val isStoreReady: StateFlow<Boolean> = _isStoreReady.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _selectedSubCategory = MutableStateFlow("ALL")
    val selectedSubCategory: StateFlow<String> = _selectedSubCategory.asStateFlow()

    private val _sortOption = MutableStateFlow(ProductSortOption.FEATURED)
    val sortOption: StateFlow<ProductSortOption> = _sortOption.asStateFlow()

    private val _isAdminAuthenticated = MutableStateFlow(false)
    val isAdminAuthenticated: StateFlow<Boolean> = _isAdminAuthenticated.asStateFlow()

    private val _adminAuthError = MutableStateFlow<String?>(null)
    val adminAuthError: StateFlow<String?> = _adminAuthError.asStateFlow()

    private val _lastPlacedOrderNumber = MutableStateFlow<String?>(null)
    val lastPlacedOrderNumber: StateFlow<String?> = _lastPlacedOrderNumber.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeStore()
            _isStoreReady.value = true
        }
    }

    val language: StateFlow<AppLanguage> = prefs.languageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppLanguage.ENGLISH)

    val isDarkMode: StateFlow<Boolean> = prefs.darkModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val isAdminPinConfigured: StateFlow<Boolean> = prefs.isAdminPinConfiguredFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val savedCustomerProfile: StateFlow<SavedCustomerProfile> = prefs.savedCustomerInfoFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SavedCustomerProfile())

    val allProducts: StateFlow<List<ProductEntity>> = repository.allProducts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val categoryConfigs: StateFlow<List<CategoryConfigEntity>> = repository.categoryConfigs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val promoBanners: StateFlow<List<PromoBannerEntity>> = repository.promoBanners
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cartItems: StateFlow<List<CartItemEntity>> = repository.cartItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allOrders: StateFlow<List<OrderEntity>> = repository.allOrders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allOrderItems: StateFlow<List<OrderItemEntity>> = repository.allOrderItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val storeSettings: StateFlow<StoreSettingsEntity> = repository.storeSettings
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StoreSettingsEntity())

    val filteredProducts: StateFlow<List<ProductEntity>> = combine(
        allProducts,
        _searchQuery,
        _selectedCategory,
        _selectedSubCategory,
        _sortOption
    ) { products, query, cat, subCat, sort ->
        val q = query.trim().lowercase(Locale.ROOT)
        val filtered = products.filter { p ->
            val matchCat = cat == null || p.category == cat
            val matchSub = subCat == "ALL" || p.subCategory == subCat
            val matchQuery = q.isEmpty() ||
                p.name.lowercase(Locale.ROOT).contains(q) ||
                p.nameHi.lowercase(Locale.ROOT).contains(q) ||
                p.subCategory.lowercase(Locale.ROOT).contains(q) ||
                p.description.lowercase(Locale.ROOT).contains(q) ||
                p.sizeLabel.lowercase(Locale.ROOT).contains(q)
            matchCat && matchSub && matchQuery
        }
        when (sort) {
            ProductSortOption.FEATURED -> filtered.sortedByDescending { it.isFeatured }
            ProductSortOption.PRICE_LOW_HIGH -> filtered.sortedBy { it.sellingPrice }
            ProductSortOption.PRICE_HIGH_LOW -> filtered.sortedByDescending { it.sellingPrice }
            ProductSortOption.HIGHEST_DISCOUNT -> filtered.sortedByDescending { it.discountPercent }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customerDirectory: StateFlow<List<CustomerSummary>> = allOrders.combine(allProducts) { orders, _ ->
        orders.groupBy { it.mobileNumber.trim() }
            .values
            .mapNotNull { list ->
                val latest = list.maxByOrNull { it.createdAt } ?: return@mapNotNull null
                CustomerSummary(
                    name = latest.customerName,
                    mobile = latest.mobileNumber,
                    address = latest.fullAddress,
                    cityPincode = latest.cityPincode,
                    orderCount = list.size,
                    totalSpend = list.sumOf { it.totalPayable },
                    lastOrderAt = latest.createdAt
                )
            }
            .sortedByDescending { it.lastOrderAt }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleLanguage() {
        viewModelScope.launch { prefs.toggleLanguage() }
    }

    fun toggleDarkMode() {
        viewModelScope.launch { prefs.setDarkMode(!isDarkMode.value) }
    }

    fun setSearchQuery(q: String) {
        _searchQuery.value = q
    }

    fun selectCategory(categoryKey: String?) {
        _selectedCategory.value = categoryKey
        _selectedSubCategory.value = "ALL"
    }

    fun selectSubCategory(sub: String) {
        _selectedSubCategory.value = sub
    }

    fun setSortOption(option: ProductSortOption) {
        _sortOption.value = option
    }

    fun addToCart(
        product: ProductEntity,
        quantity: Int,
        selectedSize: String,
        customWidthFt: String = "",
        customHeightFt: String = "",
        selectedMaterial: String = "",
        selectedQuality: String = "",
        unitPriceOverride: Int? = null,
        designPhotoUri: String = "",
        designPdfUri: String = "",
        designPdfName: String = "",
        customInstructions: String = ""
    ) {
        viewModelScope.launch {
            val price = unitPriceOverride ?: product.sellingPrice
            repository.addToCart(
                CartItemEntity(
                    productId = product.id,
                    productName = product.name,
                    category = product.category,
                    unitMrp = maxOf(product.mrp, price),
                    unitPrice = price,
                    quantity = quantity.coerceAtLeast(1),
                    selectedSize = selectedSize,
                    customWidthFt = customWidthFt,
                    customHeightFt = customHeightFt,
                    selectedMaterial = selectedMaterial,
                    selectedQuality = selectedQuality,
                    designPhotoUri = designPhotoUri,
                    designPdfUri = designPdfUri,
                    designPdfName = designPdfName,
                    customInstructions = customInstructions,
                    imageKey = product.imageKey,
                    customImageUri = product.customImageUri
                )
            )
        }
    }

    fun updateCartQuantity(item: CartItemEntity, newQty: Int) {
        viewModelScope.launch {
            repository.updateCartItem(item.copy(quantity = newQty))
        }
    }

    fun removeFromCart(id: Long) {
        viewModelScope.launch { repository.removeCartItem(id) }
    }

    fun calculateDeliveryCharge(
        subtotal: Int,
        mode: DeliveryMode,
        settings: StoreSettingsEntity
    ): Int = when (mode) {
        DeliveryMode.LOCAL -> if (subtotal >= settings.freeLocalDeliveryThreshold) 0 else settings.localDeliveryCharge
        DeliveryMode.ALL_INDIA -> settings.allIndiaDeliveryCharge
        DeliveryMode.EXPRESS_10MIN -> settings.tenMinDeliveryCharge
    }

    fun computeEstimatedDeliveryDate(mode: DeliveryMode, settings: StoreSettingsEntity): String {
        val cal = Calendar.getInstance()
        val fmt = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
        return when (mode) {
            DeliveryMode.EXPRESS_10MIN -> "Within 10–25 mins (Today, <50 KM)"
            DeliveryMode.LOCAL -> {
                cal.add(Calendar.DAY_OF_YEAR, 2)
                "${settings.estimatedLocalDays} (By ${fmt.format(cal.time)})"
            }
            DeliveryMode.ALL_INDIA -> {
                cal.add(Calendar.DAY_OF_YEAR, 5)
                "${settings.estimatedAllIndiaDays} (By ${fmt.format(cal.time)})"
            }
        }
    }

    fun placeOrderFromCart(
        customerName: String,
        mobileNumber: String,
        fullAddress: String,
        cityPincode: String,
        deliveryMode: DeliveryMode,
        paymentMethod: PaymentMethodOption,
        paymentScreenshotUri: String,
        customInstructions: String,
        attachedPhotoUri: String,
        attachedPdfUri: String,
        attachedPdfName: String,
        itemsToOrder: List<CartItemEntity>,
        clearCartAfter: Boolean,
        onOrderCreated: (String) -> Unit
    ) {
        viewModelScope.launch {
            val settings = storeSettings.value
            val totalMrp = itemsToOrder.sumOf { it.unitMrp * it.quantity }
            val subtotal = itemsToOrder.sumOf { it.unitPrice * it.quantity }
            val deliveryFee = calculateDeliveryCharge(subtotal, deliveryMode, settings)
            val totalPayable = subtotal + deliveryFee
            val orderNum = "PPC-${System.currentTimeMillis().toString().takeLast(6)}"
            val eta = computeEstimatedDeliveryDate(deliveryMode, settings)
            val summary = itemsToOrder.joinToString(", ") { "${it.productName} ×${it.quantity}" }
            val paymentStatus = if (paymentMethod == PaymentMethodOption.COD) "COD_PENDING" else "PENDING_VERIFICATION"

            val order = OrderEntity(
                orderNumber = orderNum,
                customerName = customerName.trim(),
                mobileNumber = mobileNumber.trim(),
                fullAddress = fullAddress.trim(),
                cityPincode = cityPincode.trim(),
                itemsSummary = summary,
                totalMrp = totalMrp,
                subtotal = subtotal,
                deliveryCharge = deliveryFee,
                totalPayable = totalPayable,
                deliveryMode = deliveryMode.key,
                estimatedDeliveryDate = eta,
                paymentMethod = paymentMethod.key,
                paymentStatus = paymentStatus,
                paymentScreenshotUri = paymentScreenshotUri,
                orderStatus = OrderStatuses.PLACED,
                customInstructions = customInstructions.trim(),
                attachedPhotoUri = attachedPhotoUri,
                attachedPdfUri = attachedPdfUri,
                attachedPdfName = attachedPdfName
            )

            val orderItems = itemsToOrder.map {
                OrderItemEntity(
                    orderId = 0,
                    productId = it.productId,
                    productName = it.productName,
                    category = it.category,
                    quantity = it.quantity,
                    unitPrice = it.unitPrice,
                    selectedSize = it.selectedSize,
                    selectedMaterial = it.selectedMaterial,
                    selectedQuality = it.selectedQuality,
                    customDimensions = if (it.customWidthFt.isNotBlank() && it.customHeightFt.isNotBlank()) {
                        "${it.customWidthFt}×${it.customHeightFt} Ft"
                    } else "",
                    designPhotoUri = it.designPhotoUri.ifBlank { attachedPhotoUri },
                    designPdfUri = it.designPdfUri.ifBlank { attachedPdfUri },
                    customInstructions = it.customInstructions.ifBlank { customInstructions }
                )
            }

            repository.placeOrder(order, orderItems, clearCartAfter)
            prefs.saveCustomerProfile(customerName.trim(), mobileNumber.trim(), fullAddress.trim(), cityPincode.trim())
            _lastPlacedOrderNumber.value = orderNum
            onOrderCreated(orderNum)
        }
    }

    fun clearLastPlacedOrder() {
        _lastPlacedOrderNumber.value = null
    }

    // --- Admin Authentication & Controls ---
    fun authenticateAdmin(pin: String) {
        viewModelScope.launch {
            val ok = prefs.verifyOrSetAdminPin(pin)
            if (ok) {
                _isAdminAuthenticated.value = true
                _adminAuthError.value = null
            } else {
                _adminAuthError.value = "Invalid Admin PIN (minimum 4 digits)"
            }
        }
    }

    fun logoutAdmin() {
        _isAdminAuthenticated.value = false
        _adminAuthError.value = null
    }

    fun changeAdminPin(currentPin: String, newPin: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val ok = prefs.changeAdminPin(currentPin, newPin)
            onResult(ok)
        }
    }

    fun saveProduct(product: ProductEntity) {
        viewModelScope.launch {
            if (product.id == 0L) repository.addProduct(product) else repository.updateProduct(product)
        }
    }

    fun deleteProduct(productId: Long) {
        viewModelScope.launch { repository.deleteProduct(productId) }
    }

    fun updateOrderStatus(orderId: Long, status: String) {
        viewModelScope.launch { repository.updateOrderStatus(orderId, status) }
    }

    fun updatePaymentStatus(orderId: Long, status: String) {
        viewModelScope.launch { repository.updatePaymentStatus(orderId, status) }
    }

    fun updateOrderEta(orderId: Long, eta: String) {
        viewModelScope.launch { repository.updateEstimatedDelivery(orderId, eta) }
    }

    fun saveStoreSettings(settings: StoreSettingsEntity) {
        viewModelScope.launch { repository.saveStoreSettings(settings) }
    }

    fun savePromoBanner(banner: PromoBannerEntity) {
        viewModelScope.launch { repository.savePromoBanner(banner) }
    }

    fun deletePromoBanner(id: Long) {
        viewModelScope.launch { repository.deletePromoBanner(id) }
    }

    fun updateCategoryConfig(config: CategoryConfigEntity) {
        viewModelScope.launch { repository.updateCategoryConfig(config) }
    }

    fun buildWhatsAppMessageForCart(items: List<CartItemEntity>, total: Int): String {
        val lines = items.joinToString("\n") {
            "• ${it.productName} (${it.selectedSize}) × ${it.quantity} = ₹${it.unitPrice * it.quantity}"
        }
        return "Hello Pandey Printing Center,\nI want to place an order:\n$lines\nTotal: ₹$total"
    }

    fun buildWhatsAppMessageForProduct(product: ProductEntity, qty: Int, size: String, instructions: String): String {
        return buildString {
            append("Hello Pandey Printing Center,\nI want to order:\n")
            append("• ${product.name}\n")
            append("• Size: $size\n")
            append("• Quantity: $qty\n")
            append("• Price: ₹${product.sellingPrice} each\n")
            if (instructions.isNotBlank()) append("• Notes: $instructions\n")
        }
    }

    fun getBannerCalculatedPrice(
        baseProduct: ProductEntity,
        customWidthFt: Double?,
        customHeightFt: Double?,
        material: String,
        quality: String
    ): Int {
        val w = customWidthFt?.takeIf { it > 0.0 } ?: baseProduct.widthFeet.takeIf { it > 0.0 } ?: 1.0
        val h = customHeightFt?.takeIf { it > 0.0 } ?: baseProduct.heightFeet.takeIf { it > 0.0 } ?: 1.0
        val baseArea = (baseProduct.widthFeet * baseProduct.heightFeet).takeIf { it > 0.0 } ?: 1.0
        val ratio = (w * h) / baseArea

        val matMultiplier = when {
            material.contains("Star Flex", ignoreCase = true) -> 1.25
            material.contains("Blackout", ignoreCase = true) -> 1.40
            material.contains("Backlit", ignoreCase = true) -> 1.65
            material.contains("Canvas", ignoreCase = true) -> 1.85
            else -> 1.0
        }
        val qualMultiplier = when {
            quality.contains("1440", ignoreCase = true) -> 1.15
            quality.contains("2880", ignoreCase = true) || quality.contains("Eco", ignoreCase = true) -> 1.35
            else -> 1.0
        }
        return (baseProduct.sellingPrice * ratio * matMultiplier * qualMultiplier).toInt().coerceAtLeast(50)
    }

    fun getCategoryTitle(catKey: String, lang: AppLanguage): String {
        val cfg = categoryConfigs.value.firstOrNull { it.categoryKey == catKey }
        if (cfg != null) return if (lang == AppLanguage.HINDI) cfg.titleHi else cfg.titleEn
        return when (ProductCategory.fromKey(catKey)) {
            ProductCategory.PHOTO_FRAMES -> if (lang == AppLanguage.HINDI) "फोटो फ्रेम्स" else "Photo Frames"
            ProductCategory.STATIONERY -> if (lang == AppLanguage.HINDI) "स्टेशनरी" else "Stationery"
            ProductCategory.NOTEBOOKS_BOOKS -> if (lang == AppLanguage.HINDI) "नोटबुक और किताबें" else "Notebooks & Books"
            ProductCategory.BANNER_PRINTING -> if (lang == AppLanguage.HINDI) "बैनर प्रिंटिंग" else "Banner Printing"
        }
    }
}
