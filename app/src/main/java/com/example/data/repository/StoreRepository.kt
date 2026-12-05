package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.OrderItemEntity
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class StoreRepository(private val db: AppDatabase) {
    private val productDao = db.productDao()
    private val cartDao = db.cartDao()
    private val orderDao = db.orderDao()
    private val configDao = db.storeConfigDao()

    suspend fun initializeStore() {
        AppDatabase.ensureSeeded(db)
        val existingPromos = configDao.observePromoBanners().first()
        if (existingPromos.isEmpty()) {
            configDao.insertPromoBanners(
                listOf(
                    PromoBannerEntity(
                        titleEn = "Custom Flex & Event Banners",
                        titleHi = "कस्टम फ्लेक्स और इवेंट बैनर",
                        subtitleEn = "50+ sizes in Feet & Inches · Upload photo or PDF design",
                        subtitleHi = "फीट और इंच में 50+ साइज · अपनी फोटो या PDF अपलोड करें",
                        badgeText = "ULTRA-HD PRINT",
                        targetCategory = ProductCategory.BANNER_PRINTING.key,
                        isActive = true
                    ),
                    PromoBannerEntity(
                        titleEn = "Signature LED & Wooden Frames",
                        titleHi = "एलईडी और वुडन फोटो फ्रेम",
                        subtitleEn = "Handcrafted frames for couples, families, birthdays & gifts",
                        subtitleHi = "कपल, फैमिली, बर्थडे और एनिवर्सरी के लिए खास फ्रेम",
                        badgeText = "UP TO 35% OFF",
                        targetCategory = ProductCategory.PHOTO_FRAMES.key,
                        isActive = true
                    ),
                    PromoBannerEntity(
                        titleEn = "School Stationery & Notebooks",
                        titleHi = "स्कूल स्टेशनरी और नोटबुक्स",
                        subtitleEn = "Bulk registers, workbooks, pens & exam essentials",
                        subtitleHi = "रजिस्टर, वर्कबुक, पेन और परीक्षा सामग्री",
                        badgeText = "READY STOCK",
                        targetCategory = ProductCategory.NOTEBOOKS_BOOKS.key,
                        isActive = true
                    )
                )
            )
        }
    }

    val allProducts: Flow<List<ProductEntity>> = productDao.observeAllProducts()
    val cartItems: Flow<List<CartItemEntity>> = cartDao.observeCart()
    val allOrders: Flow<List<OrderEntity>> = orderDao.observeAllOrders()
    val allOrderItems: Flow<List<OrderItemEntity>> = orderDao.observeAllOrderItems()
    val promoBanners: Flow<List<PromoBannerEntity>> = configDao.observePromoBanners()
    val categoryConfigs: Flow<List<CategoryConfigEntity>> = configDao.observeCategoryConfigs()
    val storeSettings: Flow<StoreSettingsEntity> = configDao.observeSettings().map {
        it ?: StoreSettingsEntity(id = 1)
    }

    fun observeProductsByCategory(category: String): Flow<List<ProductEntity>> =
        productDao.observeByCategory(category)

    fun observeProductById(id: Long): Flow<ProductEntity?> =
        productDao.observeProductById(id)

    fun observeOrderItems(orderId: Long): Flow<List<OrderItemEntity>> =
        orderDao.observeOrderItems(orderId)

    suspend fun addProduct(product: ProductEntity): Long = productDao.insertProduct(product)

    suspend fun updateProduct(product: ProductEntity) = productDao.updateProduct(product)

    suspend fun deleteProduct(productId: Long) = productDao.deleteProductById(productId)

    suspend fun addToCart(item: CartItemEntity) {
        cartDao.insertCartItem(item)
    }

    suspend fun updateCartItem(item: CartItemEntity) {
        if (item.quantity <= 0) {
            cartDao.deleteCartItemById(item.id)
        } else {
            cartDao.updateCartItem(item)
        }
    }

    suspend fun removeCartItem(id: Long) = cartDao.deleteCartItemById(id)

    suspend fun clearCart() = cartDao.clearCart()

    suspend fun placeOrder(
        order: OrderEntity,
        items: List<OrderItemEntity>,
        clearCartAfter: Boolean
    ): Long {
        val id = orderDao.placeOrderWithItems(order, items)
        items.forEach { item ->
            if (item.productId > 0) {
                productDao.decrementStock(item.productId, item.quantity)
            }
        }
        if (clearCartAfter) {
            cartDao.clearCart()
        }
        return id
    }

    suspend fun updateOrder(order: OrderEntity) = orderDao.updateOrder(order)

    suspend fun updateOrderStatus(orderId: Long, status: String) =
        orderDao.updateOrderStatus(orderId, status)

    suspend fun updatePaymentStatus(orderId: Long, paymentStatus: String) =
        orderDao.updatePaymentStatus(orderId, paymentStatus)

    suspend fun updateEstimatedDelivery(orderId: Long, eta: String) =
        orderDao.updateEstimatedDelivery(orderId, eta)

    suspend fun saveStoreSettings(settings: StoreSettingsEntity) =
        configDao.saveSettings(settings.copy(id = 1))

    suspend fun savePromoBanner(banner: PromoBannerEntity): Long =
        configDao.savePromoBanner(banner)

    suspend fun deletePromoBanner(id: Long) =
        configDao.deletePromoBanner(id)

    suspend fun updateCategoryConfig(config: CategoryConfigEntity) =
        configDao.updateCategoryConfig(config)
}
