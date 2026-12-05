package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.CartDao
import com.example.data.local.dao.OrderDao
import com.example.data.local.dao.ProductDao
import com.example.data.local.dao.StoreConfigDao
import com.example.data.local.entity.CartItemEntity
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.OrderEntity
import com.example.data.local.entity.OrderItemEntity
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.data.seed.BannerPrintingSeed
import com.example.data.seed.NotebooksBooksSeed
import com.example.data.seed.PhotoFramesSeed
import com.example.data.seed.StationerySeed
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Database(
    entities = [
        ProductEntity::class,
        CartItemEntity::class,
        OrderEntity::class,
        OrderItemEntity::class,
        PromoBannerEntity::class,
        CategoryConfigEntity::class,
        StoreSettingsEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun orderDao(): OrderDao
    abstract fun storeConfigDao(): StoreConfigDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        private val seedMutex = Mutex()

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pandey_printing_center.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }

        suspend fun ensureSeeded(db: AppDatabase) {
            seedMutex.withLock {
                val productDao = db.productDao()
                val configDao = db.storeConfigDao()

                if (productDao.getProductCount() == 0) {
                    val allProducts = buildList {
                        addAll(PhotoFramesSeed.getProducts())
                        addAll(StationerySeed.getProducts())
                        addAll(NotebooksBooksSeed.getProducts())
                        addAll(BannerPrintingSeed.getProducts())
                    }
                    productDao.insertAll(allProducts)
                }

                if (configDao.getSettings() == null) {
                    // Notice: No fake bank details; all banking/UPI fields start blank until Admin enters real info.
                    configDao.saveSettings(StoreSettingsEntity(id = 1))
                }

                // Seed category configs and promo banners if missing
                val existingCategories = listOf(
                    CategoryConfigEntity(
                        categoryKey = ProductCategory.PHOTO_FRAMES.key,
                        titleEn = "Photo Frames",
                        titleHi = "फोटो फ्रेम्स",
                        subtitleEn = "50+ LED, Wooden, Acrylic & Custom Frames",
                        subtitleHi = "एलईडी, लकड़ी, एक्रिलिक और कस्टम फ्रेम",
                        isVisible = true,
                        sortOrder = 1
                    ),
                    CategoryConfigEntity(
                        categoryKey = ProductCategory.STATIONERY.key,
                        titleEn = "Stationery",
                        titleHi = "स्टेशनरी",
                        subtitleEn = "50+ Pens, Geometry, Files & School Kits",
                        subtitleHi = "पेन, ज्योमेट्री, फाइलें और स्कूल किट",
                        isVisible = true,
                        sortOrder = 2
                    ),
                    CategoryConfigEntity(
                        categoryKey = ProductCategory.NOTEBOOKS_BOOKS.key,
                        titleEn = "Notebooks & Books",
                        titleHi = "नोटबुक और किताबें",
                        subtitleEn = "50+ Registers, Workbooks & Study Guides",
                        subtitleHi = "रजिस्टर, वर्कबुक और अध्ययन पुस्तकें",
                        isVisible = true,
                        sortOrder = 3
                    ),
                    CategoryConfigEntity(
                        categoryKey = ProductCategory.BANNER_PRINTING.key,
                        titleEn = "Banner Printing",
                        titleHi = "बैनर प्रिंटिंग",
                        subtitleEn = "50+ Sizes in Ft/In · Custom Photo & Flex",
                        subtitleHi = "फीट/इंच में 50+ साइज · कस्टम फोटो और फ्लेक्स",
                        isVisible = true,
                        sortOrder = 4
                    )
                )
                configDao.insertCategoryConfigs(existingCategories)
            }
        }
    }
}
