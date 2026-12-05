package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class ProductCategory(val key: String) {
    PHOTO_FRAMES("PHOTO_FRAMES"),
    STATIONERY("STATIONERY"),
    NOTEBOOKS_BOOKS("NOTEBOOKS_BOOKS"),
    BANNER_PRINTING("BANNER_PRINTING");

    companion object {
        fun fromKey(key: String): ProductCategory =
            entries.firstOrNull { it.key == key } ?: PHOTO_FRAMES
    }
}

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val subCategory: String,
    val name: String,
    val nameHi: String = "",
    val description: String,
    val sizeLabel: String = "",
    val widthFeet: Double = 0.0,
    val heightFeet: Double = 0.0,
    val pageCount: Int = 0,
    val materialOptions: String = "",
    val qualityOptions: String = "",
    val mrp: Int,
    val sellingPrice: Int,
    val stock: Int,
    val imageKey: String,
    val customImageUri: String = "",
    val isFeatured: Boolean = false,
    val isCustomizable: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    val discountPercent: Int
        get() = if (mrp > sellingPrice && mrp > 0) ((mrp - sellingPrice) * 100) / mrp else 0
}

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: Long,
    val productName: String,
    val category: String,
    val unitMrp: Int,
    val unitPrice: Int,
    val quantity: Int,
    val selectedSize: String,
    val customWidthFt: String = "",
    val customHeightFt: String = "",
    val selectedMaterial: String = "",
    val selectedQuality: String = "",
    val designPhotoUri: String = "",
    val designPdfUri: String = "",
    val designPdfName: String = "",
    val customInstructions: String = "",
    val imageKey: String = "",
    val customImageUri: String = "",
    val pageCount: Int = 0,
    val printOptionType: String = "",
    val roadRouteDetails: String = ""
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderNumber: String,
    val customerName: String,
    val mobileNumber: String,
    val fullAddress: String,
    val cityPincode: String,
    val itemsSummary: String,
    val totalMrp: Int,
    val subtotal: Int,
    val deliveryCharge: Int,
    val totalPayable: Int,
    val deliveryMode: String,
    val estimatedDeliveryDate: String,
    val paymentMethod: String,
    val paymentStatus: String,
    val paymentScreenshotUri: String = "",
    val orderStatus: String,
    val customInstructions: String = "",
    val attachedPhotoUri: String = "",
    val attachedPdfUri: String = "",
    val attachedPdfName: String = "",
    val roadRouteDetails: String = "",
    val expressDistanceKm: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "order_items")
data class OrderItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val orderId: Long,
    val productId: Long,
    val productName: String,
    val category: String,
    val quantity: Int,
    val unitPrice: Int,
    val selectedSize: String,
    val selectedMaterial: String = "",
    val selectedQuality: String = "",
    val customDimensions: String = "",
    val designPhotoUri: String = "",
    val designPdfUri: String = "",
    val customInstructions: String = ""
)

@Entity(tableName = "promo_banners")
data class PromoBannerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val badgeText: String,
    val targetCategory: String,
    val isActive: Boolean = true
)

@Entity(tableName = "category_configs")
data class CategoryConfigEntity(
    @PrimaryKey val categoryKey: String,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val isVisible: Boolean = true,
    val sortOrder: Int
)

@Entity(tableName = "store_settings")
data class StoreSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val upiId: String = "",
    val qrCodeImageUri: String = "",
    val accountHolderName: String = "",
    val bankName: String = "",
    val accountNumber: String = "",
    val ifscCode: String = "",
    val showBankDetailsPublicly: Boolean = false,
    val isCodEnabled: Boolean = true,
    val localDeliveryCharge: Int = 40,
    val freeLocalDeliveryThreshold: Int = 499,
    val isAllIndiaDeliveryEnabled: Boolean = true,
    val allIndiaDeliveryCharge: Int = 99,
    val estimatedLocalDays: String = "1–2 Days",
    val estimatedAllIndiaDays: String = "4–6 Days",
    val is10MinDeliveryAvailable: Boolean = false,
    val tenMinDeliveryConfirmedByAdmin: Boolean = false,
    val tenMinDeliveryCharge: Int = 79,
    val is1Hour50KmDeliveryEnabled: Boolean = true,
    val oneHour50KmDeliveryCharge: Int = 59,
    val maxExpressRadiusKm: Int = 50,
    val businessPhone: String = "9286507062",
    val businessWhatsapp: String = "9286507062",
    val storeAddress: String = "Pandey Printing Center, Main Market"
)
