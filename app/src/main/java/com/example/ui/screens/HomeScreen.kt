package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Print
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AppLanguage
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.data.local.entity.PromoBannerEntity
import com.example.data.local.entity.StoreSettingsEntity
import com.example.ui.components.ProductRowCard
import com.example.ui.i18n.UiStrings
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepBronzeGold
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite

import com.example.viewmodel.DeliveryMode

@Composable
fun HomeScreen(
    products: List<ProductEntity>,
    filteredProducts: List<ProductEntity>,
    searchQuery: String,
    categories: List<CategoryConfigEntity>,
    promoBanners: List<PromoBannerEntity>,
    settings: StoreSettingsEntity,
    language: AppLanguage,
    strings: UiStrings,
    onCategoryClick: (String) -> Unit,
    onProductClick: (ProductEntity) -> Unit,
    onQuickAddClick: (ProductEntity) -> Unit,
    onWhatsAppClick: () -> Unit,
    onCallClick: () -> Unit,
    onOpenDirectOrder: () -> Unit,
    onOpenCustomPrint: (DeliveryMode) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 800.dp

        if (searchQuery.isNotBlank()) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Text(
                        text = "${filteredProducts.size} results for \"$searchQuery\"",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                if (filteredProducts.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = if (language == AppLanguage.HINDI) "कोई उत्पाद नहीं मिला" else "No matching products found",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (language == AppLanguage.HINDI) "कस्टम प्रिंट ऑर्डर के लिए व्हाट्सएप करें: 9286507062" else "Try another keyword or place a custom print request on WhatsApp 9286507062.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(filteredProducts, key = { it.id }) { product ->
                        ProductRowCard(
                            product = product,
                            language = language,
                            strings = strings,
                            onProductClick = onProductClick,
                            onQuickAddClick = onQuickAddClick
                        )
                    }
                }
            }
            return@BoxWithConstraints
        }

        val visibleCats = categories.filter { it.isVisible }

        LazyColumn(
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Luxury Studio Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .height(210.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(ObsidianBlack)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_banner),
                        contentDescription = "Pandey Printing Center Studio",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        ObsidianBlack.copy(alpha = 0.92f),
                                        ObsidianBlack.copy(alpha = 0.65f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(color = BrightGold, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = if (language == AppLanguage.HINDI) "200+ प्रीमियम उत्पाद" else "200+ STUDIO PRODUCTS",
                                color = ObsidianBlack,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Column {
                            Text(
                                text = strings.appName,
                                style = MaterialTheme.typography.headlineMedium,
                                color = PureWhite
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (language == AppLanguage.HINDI)
                                    "कस्टम फोटो फ्रेम, स्टेशनरी, किताबें और एचडी फ्लेक्स बैनर प्रिंटिंग"
                                else
                                    "Custom Photo Frames, Stationery, Books & HD Flex Banner Printing",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.85f),
                                maxLines = 2
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = onOpenDirectOrder,
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BrightGold,
                                    contentColor = ObsidianBlack
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("hero_custom_order_btn")
                            ) {
                                Icon(Icons.Filled.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.orderNow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Surface(
                                onClick = onWhatsAppClick,
                                color = ObsidianBlack.copy(alpha = 0.8f),
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, BrightGold),
                                modifier = Modifier.testTag("hero_whatsapp_btn")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Filled.Chat, contentDescription = null, tint = EmeraldSuccess, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("9286507062", color = PureWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            // Delivery & Trust Status Strip
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (settings.is1Hour50KmDeliveryEnabled) {
                        item {
                            DeliveryBadgeChip(
                                icon = Icons.Filled.DirectionsCar,
                                title = if (language == AppLanguage.HINDI) "1-घंटे डिलीवरी (<50 KM)" else "1-Hr Road Express (<50 KM)",
                                subtitle = if (language == AppLanguage.HINDI) "फाइल / फोटो अपलोड करें · ₹${settings.oneHour50KmDeliveryCharge}" else "Upload File/Photo · ₹${settings.oneHour50KmDeliveryCharge}",
                                highlightGold = true
                            )
                        }
                    }
                    item {
                        DeliveryBadgeChip(
                            icon = Icons.Filled.LocalShipping,
                            title = if (language == AppLanguage.HINDI) "लोकल डिलीवरी ₹${settings.localDeliveryCharge}" else "Local Delivery ₹${settings.localDeliveryCharge}",
                            subtitle = if (language == AppLanguage.HINDI) "₹${settings.freeLocalDeliveryThreshold}+ पर फ्री" else "Free above ₹${settings.freeLocalDeliveryThreshold}"
                        )
                    }
                    if (settings.isAllIndiaDeliveryEnabled) {
                        item {
                            DeliveryBadgeChip(
                                icon = Icons.Filled.Public,
                                title = if (language == AppLanguage.HINDI) "ऑल इंडिया डिलीवरी" else "All India Shipping",
                                subtitle = "${settings.estimatedAllIndiaDays} · ₹${settings.allIndiaDeliveryCharge}"
                            )
                        }
                    }
                    if (settings.is10MinDeliveryAvailable && settings.tenMinDeliveryConfirmedByAdmin) {
                        item {
                            DeliveryBadgeChip(
                                icon = Icons.Filled.Bolt,
                                title = if (language == AppLanguage.HINDI) "10-मिनट डिलीवरी (<50 KM)" else "10-Min Express (<50 KM)",
                                subtitle = if (language == AppLanguage.HINDI) "एडमिन द्वारा सक्रिय" else "Live & Confirmed by Admin",
                                highlightGold = true
                            )
                        }
                    }
                }
            }

            // 3 Featured Print & Delivery Action Cards (50KM 1-Hour, Custom Photo/PDF Print, All-India Delivery)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (language == AppLanguage.HINDI) "विशेष प्रिंटिंग और डिलीवरी सेवाएं" else "Express Printing & Delivery Options",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    // Card 1: 50 KM 1-Hour Express File Upload & Road Delivery
                    ServiceHighlightCard(
                        icon = Icons.Filled.DirectionsCar,
                        badge = if (language == AppLanguage.HINDI) "50 KM · 1 घंटे में डिलीवरी" else "1-HOUR ROAD EXPRESS (<50 KM)",
                        title = if (language == AppLanguage.HINDI) "फाइल अपलोड करें — 1 घंटे में घर/रोड पर डिलीवरी" else "Upload Any-Page PDF or Photo for 1-Hour Delivery",
                        subtitle = if (language == AppLanguage.HINDI)
                            "कितने भी पेज की PDF या फ्रेम फोटो डालें, नीचे नोट व रोड/रास्ता लिखें — 50 किमी के अंदर 1 घंटे में डिलीवरी।"
                        else
                            "Upload multi-page PDF or photo, add print notes & road landmark — delivered within 1 hour up to 50 KM.",
                        ctaLabel = if (language == AppLanguage.HINDI) "फाइल अपलोड & 1-घंटे ऑर्डर" else "Upload File & Book 1-Hr",
                        highlightDark = true,
                        onClick = { onOpenCustomPrint(DeliveryMode.EXPRESS_1HOUR_50KM) },
                        modifier = Modifier.testTag("home_card_50km_1hr")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        // Card 2: Custom Photo / PDF Print
                        ServiceHighlightCard(
                            icon = Icons.Filled.PictureAsPdf,
                            badge = if (language == AppLanguage.HINDI) "सादा फोटो / PDF प्रिंट" else "CUSTOM PHOTO & PDF",
                            title = if (language == AppLanguage.HINDI) "कस्टम फोटो और फाइल प्रिंट" else "Custom Photo & File Print",
                            subtitle = if (language == AppLanguage.HINDI) "सादा फोटो, फ्रेम फोटो या PDF प्रिंट मनपसंद नोट्स के साथ" else "Plain photo, frame print or multi-page PDF with custom notes",
                            ctaLabel = if (language == AppLanguage.HINDI) "प्रिंट कराएं" else "Print Now",
                            highlightDark = false,
                            onClick = { onOpenCustomPrint(DeliveryMode.LOCAL) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_card_custom_print")
                        )

                        // Card 3: All-India Delivery
                        ServiceHighlightCard(
                            icon = Icons.Filled.Public,
                            badge = if (language == AppLanguage.HINDI) "पूरे भारत में डिलीवरी" else "ALL INDIA PARCEL",
                            title = if (language == AppLanguage.HINDI) "इंडिया में कहीं भी मंगाएं" else "Deliver Anywhere in India",
                            subtitle = if (language == AppLanguage.HINDI) "कस्टमाइज फोटो, फ्रेम व फाइल पूरे भारत में कूरियर से" else "Ship custom prints, frames & books across India",
                            ctaLabel = if (language == AppLanguage.HINDI) "ऑर्डर करें" else "Ship India",
                            highlightDark = false,
                            onClick = { onOpenCustomPrint(DeliveryMode.ALL_INDIA) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_card_all_india")
                        )
                    }
                }
            }

            // 4 Core Product Categories With Studio Images
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        text = strings.shopByCategory,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val catRows = visibleCats.chunked(if (isWide) 4 else 2)
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        catRows.forEach { rowCats ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowCats.forEach { cat ->
                                    val count = products.count { it.category == cat.categoryKey }
                                    CategoryShowcaseCard(
                                        config = cat,
                                        productCount = count,
                                        language = language,
                                        onClick = { onCategoryClick(cat.categoryKey) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                repeat((if (isWide) 4 else 2) - rowCats.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Active Promo Banners
            val activePromos = promoBanners.filter { it.isActive }
            if (activePromos.isNotEmpty()) {
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(activePromos) { promo ->
                            Surface(
                                onClick = { onCategoryClick(promo.targetCategory) },
                                shape = RoundedCornerShape(16.dp),
                                color = ObsidianBlack,
                                border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.55f)),
                                modifier = Modifier.width(280.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Surface(color = ChampagneGold.copy(alpha = 0.2f), shape = RoundedCornerShape(6.dp)) {
                                        Text(
                                            text = promo.badgeText,
                                            color = BrightGold,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = if (language == AppLanguage.HINDI) promo.titleHi else promo.titleEn,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = PureWhite,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = if (language == AppLanguage.HINDI) promo.subtitleHi else promo.subtitleEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.72f),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Separate Dedicated Column / Section for EACH Category with Photo in front of every product
            val categoryGroups = visibleCats.map { cfg ->
                cfg to products.filter { it.category == cfg.categoryKey }.take(4)
            }

            if (isWide) {
                val pairedColumns = categoryGroups.chunked(2)
                items(pairedColumns) { pair ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        pair.forEach { (cfg, catProducts) ->
                            CategoryColumnSection(
                                config = cfg,
                                totalInCategory = products.count { it.category == cfg.categoryKey },
                                products = catProducts,
                                language = language,
                                strings = strings,
                                onViewAll = { onCategoryClick(cfg.categoryKey) },
                                onProductClick = onProductClick,
                                onQuickAddClick = onQuickAddClick,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            } else {
                items(categoryGroups, key = { it.first.categoryKey }) { (cfg, catProducts) ->
                    CategoryColumnSection(
                        config = cfg,
                        totalInCategory = products.count { it.category == cfg.categoryKey },
                        products = catProducts,
                        language = language,
                        strings = strings,
                        onViewAll = { onCategoryClick(cfg.categoryKey) },
                        onProductClick = onProductClick,
                        onQuickAddClick = onQuickAddClick,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            // Business Contact Strip at Bottom of Home
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = ObsidianBlack),
                    border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (language == AppLanguage.HINDI) "सीधे ऑर्डर या कस्टम प्रिंट के लिए संपर्क करें" else "Need Bulk Printing or Custom Design Help?",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Pandey Printing Center · +91 9286507062",
                            style = MaterialTheme.typography.bodySmall,
                            color = BrightGold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = onWhatsAppClick,
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldSuccess, contentColor = PureWhite),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.whatsappOrder, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = onCallClick,
                                colors = ButtonDefaults.buttonColors(containerColor = BrightGold, contentColor = ObsidianBlack),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(strings.callNow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryColumnSection(
    config: CategoryConfigEntity,
    totalInCategory: Int,
    products: List<ProductEntity>,
    language: AppLanguage,
    strings: UiStrings,
    onViewAll: () -> Unit,
    onProductClick: (ProductEntity) -> Unit,
    onQuickAddClick: (ProductEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Column Header with Category Title & View All
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (language == AppLanguage.HINDI) config.titleHi else config.titleEn,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (language == AppLanguage.HINDI) config.subtitleHi else config.subtitleEn,
                        fontSize = 11.sp,
                        color = DeepBronzeGold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Surface(
                    onClick = onViewAll,
                    color = ObsidianBlack,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(0.8.dp, BrightGold)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == AppLanguage.HINDI) "सभी $totalInCategory" else "All $totalInCategory",
                            color = BrightGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = BrightGold,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }

            // Product Rows inside this Category Column (Photo directly in front of every product)
            products.forEach { product ->
                ProductRowCard(
                    product = product,
                    language = language,
                    strings = strings,
                    onProductClick = onProductClick,
                    onQuickAddClick = onQuickAddClick
                )
            }
        }
    }
}

@Composable
private fun CategoryShowcaseCard(
    config: CategoryConfigEntity,
    productCount: Int,
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val drawableId = when (ProductCategory.fromKey(config.categoryKey)) {
        ProductCategory.PHOTO_FRAMES -> R.drawable.img_cat_photo_frames
        ProductCategory.STATIONERY -> R.drawable.img_cat_stationery
        ProductCategory.NOTEBOOKS_BOOKS -> R.drawable.img_cat_notebooks
        ProductCategory.BANNER_PRINTING -> R.drawable.img_hero_banner
    }

    Card(
        modifier = modifier
            .height(140.dp)
            .clickable(onClick = onClick)
            .testTag("category_card_${config.categoryKey}"),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, ChampagneGold.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = drawableId),
                contentDescription = config.titleEn,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianBlack.copy(alpha = 0.25f),
                                ObsidianBlack.copy(alpha = 0.90f)
                            )
                        )
                    )
            )
            Surface(
                color = BrightGold,
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            ) {
                Text(
                    text = "$productCount+",
                    color = ObsidianBlack,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = if (language == AppLanguage.HINDI) config.titleHi else config.titleEn,
                    style = MaterialTheme.typography.titleMedium,
                    color = PureWhite,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (language == AppLanguage.HINDI) config.subtitleHi else config.subtitleEn,
                    fontSize = 10.sp,
                    color = BrightGold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun DeliveryBadgeChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    highlightGold: Boolean = false
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (highlightGold) ObsidianBlack else MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, if (highlightGold) BrightGold else MaterialTheme.colorScheme.outline),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (highlightGold) BrightGold else DeepBronzeGold,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (highlightGold) PureWhite else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    color = if (highlightGold) BrightGold else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ServiceHighlightCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    badge: String,
    title: String,
    subtitle: String,
    ctaLabel: String,
    highlightDark: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (highlightDark) ObsidianBlack else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.2.dp, if (highlightDark) BrightGold else ChampagneGold.copy(alpha = 0.7f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    color = if (highlightDark) BrightGold else ObsidianBlack,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (highlightDark) ObsidianBlack else BrightGold,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = badge,
                            color = if (highlightDark) ObsidianBlack else BrightGold,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1
                        )
                    }
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = if (highlightDark) PureWhite else MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = if (highlightDark) PureWhite.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = ctaLabel,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (highlightDark) BrightGold else DeepBronzeGold
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = if (highlightDark) BrightGold else DeepBronzeGold,
                    modifier = Modifier.size(13.dp)
                )
            }
        }
    }
}
