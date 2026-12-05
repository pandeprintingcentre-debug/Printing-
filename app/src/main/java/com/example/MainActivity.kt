package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.components.BrandTopHeader
import com.example.ui.i18n.AppStrings
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.CartAndCheckoutScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.ContactAndSupportScreen
import com.example.ui.screens.CustomPrintScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OrdersAndTrackingScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PandeyPrintingTheme
import com.example.ui.theme.PureWhite
import com.example.util.IntentHelpers
import com.example.viewmodel.DeliveryMode
import com.example.viewmodel.MainViewModel
import kotlinx.coroutines.launch

object AppRoutes {
    const val HOME = "home"
    const val CATALOG = "catalog"
    const val CART = "cart"
    const val ORDERS = "orders"
    const val CONTACT = "contact"
    const val ADMIN = "admin"
    const val PRODUCT_DETAIL = "product/{productId}"
    const val CUSTOM_PRINT = "custom_print"

    fun productDetail(productId: Long): String = "product/$productId"
}

private data class NavDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()

            PandeyPrintingTheme(darkTheme = isDarkMode) {
                PandeyPrintingApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun PandeyPrintingApp(viewModel: MainViewModel) {
    val context = LocalContext.current
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val isStoreReady by viewModel.isStoreReady.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val isDarkMode by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedSubCategory by viewModel.selectedSubCategory.collectAsStateWithLifecycle()
    val sortOption by viewModel.sortOption.collectAsStateWithLifecycle()

    val allProducts by viewModel.allProducts.collectAsStateWithLifecycle()
    val filteredProducts by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val categories by viewModel.categoryConfigs.collectAsStateWithLifecycle()
    val promoBanners by viewModel.promoBanners.collectAsStateWithLifecycle()
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val orders by viewModel.allOrders.collectAsStateWithLifecycle()
    val customers by viewModel.customerDirectory.collectAsStateWithLifecycle()
    val settings by viewModel.storeSettings.collectAsStateWithLifecycle()
    val savedProfile by viewModel.savedCustomerProfile.collectAsStateWithLifecycle()
    val lastPlacedOrderNumber by viewModel.lastPlacedOrderNumber.collectAsStateWithLifecycle()
    val preferredDeliveryMode by viewModel.preferredDeliveryMode.collectAsStateWithLifecycle()
    val draftRoadRoute by viewModel.draftRoadRoute.collectAsStateWithLifecycle()
    val draftDistanceKm by viewModel.draftDistanceKm.collectAsStateWithLifecycle()

    val isAdminAuthenticated by viewModel.isAdminAuthenticated.collectAsStateWithLifecycle()
    val isAdminPinConfigured by viewModel.isAdminPinConfigured.collectAsStateWithLifecycle()
    val adminAuthError by viewModel.adminAuthError.collectAsStateWithLifecycle()

    val strings = AppStrings.get(language)
    val totalCartCount = cartItems.sumOf { it.quantity }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: AppRoutes.HOME

    val navItems = listOf(
        NavDestination(AppRoutes.HOME, strings.home, Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        NavDestination(AppRoutes.CATALOG, strings.categories, Icons.Filled.Category, Icons.Outlined.Category, "nav_catalog"),
        NavDestination(AppRoutes.CART, strings.cart, Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart, "nav_cart"),
        NavDestination(AppRoutes.ORDERS, strings.orders, Icons.Filled.ReceiptLong, Icons.Outlined.ReceiptLong, "nav_orders"),
        NavDestination(AppRoutes.CONTACT, strings.contact, Icons.Filled.SupportAgent, Icons.Outlined.SupportAgent, "nav_contact"),
        NavDestination(AppRoutes.ADMIN, strings.admin, Icons.Filled.AdminPanelSettings, Icons.Outlined.AdminPanelSettings, "nav_admin")
    )

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val showTopHeader = currentRoute == AppRoutes.HOME || currentRoute == AppRoutes.CATALOG

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                if (showTopHeader) {
                    Surface(color = ObsidianBlack) {
                        Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
                            BrandTopHeader(
                                strings = strings,
                                language = language,
                                isDarkMode = isDarkMode,
                                searchQuery = searchQuery,
                                onSearchChange = viewModel::setSearchQuery,
                                onToggleLanguage = viewModel::toggleLanguage,
                                onToggleTheme = viewModel::toggleDarkMode,
                                onCallClick = { IntentHelpers.dialBusinessNumber(context, settings.businessPhone) },
                                onWhatsAppClick = {
                                    IntentHelpers.openWhatsAppOrder(
                                        context,
                                        settings.businessWhatsapp,
                                        "Hello Pandey Printing Center, I would like to place an order."
                                    )
                                }
                            )
                        }
                    }
                } else {
                    Surface(color = ObsidianBlack) {
                        Box(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars))
                    }
                }
            },
            bottomBar = {
                if (!useRail && currentRoute != AppRoutes.PRODUCT_DETAIL && currentRoute != AppRoutes.CUSTOM_PRINT) {
                    NavigationBar(
                        containerColor = ObsidianBlack,
                        contentColor = PureWhite,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        navItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = {
                                    if (item.route == AppRoutes.CART && totalCartCount > 0) {
                                        BadgedBox(badge = {
                                            Badge(containerColor = BrightGold, contentColor = ObsidianBlack) {
                                                Text("$totalCartCount", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                            }
                                        }) {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        }
                                    } else {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    }
                                },
                                label = {
                                    Text(
                                        text = item.label,
                                        fontSize = 10.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = BrightGold,
                                    indicatorColor = BrightGold,
                                    unselectedIconColor = PureWhite.copy(alpha = 0.7f),
                                    unselectedTextColor = PureWhite.copy(alpha = 0.7f)
                                ),
                                modifier = Modifier.testTag(item.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            if (!isStoreReady) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = BrightGold)
                        Text(
                            text = "Loading Pandey Printing Center...",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = ObsidianBlack,
                            contentColor = PureWhite
                        ) {
                            navItems.forEach { item ->
                                val selected = currentRoute == item.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(item.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = { Text(item.label, fontSize = 10.sp) },
                                    modifier = Modifier.testTag(item.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.HOME,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(AppRoutes.HOME) {
                            HomeScreen(
                                products = allProducts,
                                filteredProducts = filteredProducts,
                                searchQuery = searchQuery,
                                categories = categories,
                                promoBanners = promoBanners,
                                settings = settings,
                                language = language,
                                strings = strings,
                                onCategoryClick = { catKey ->
                                    viewModel.selectCategory(catKey)
                                    navigateTopLevel(AppRoutes.CATALOG)
                                },
                                onProductClick = { product ->
                                    navController.navigate(AppRoutes.productDetail(product.id))
                                },
                                onQuickAddClick = { product ->
                                    if (product.isCustomizable) {
                                        navController.navigate(AppRoutes.productDetail(product.id))
                                    } else {
                                        viewModel.addToCart(product, 1, product.sizeLabel)
                                        scope.launch {
                                            snackbarHostState.showSnackbar("${product.name} ${strings.addedToCart}")
                                        }
                                    }
                                },
                                onWhatsAppClick = {
                                    IntentHelpers.openWhatsAppOrder(
                                        context,
                                        settings.businessWhatsapp,
                                        "Hello Pandey Printing Center, I want to place a printing/product order."
                                    )
                                },
                                onCallClick = { IntentHelpers.dialBusinessNumber(context, settings.businessPhone) },
                                onOpenDirectOrder = { navigateTopLevel(AppRoutes.CART) },
                                onOpenCustomPrint = { mode ->
                                    viewModel.setPreferredDeliveryPreference(mode)
                                    navController.navigate(AppRoutes.CUSTOM_PRINT)
                                }
                            )
                        }

                        composable(AppRoutes.CUSTOM_PRINT) {
                            CustomPrintScreen(
                                settings = settings,
                                initialDeliveryMode = preferredDeliveryMode ?: DeliveryMode.EXPRESS_1HOUR_50KM,
                                language = language,
                                strings = strings,
                                onBack = { navController.popBackStack() },
                                onProceedToCheckout = { title, type, size, pages, copies, unitPrice, pUri, pdfUri, pdfName, instr, mode, road, distKm ->
                                    viewModel.addCustomPrintToCart(
                                        title = title,
                                        printOptionType = type,
                                        selectedSize = size,
                                        pageCount = pages,
                                        copies = copies,
                                        unitPrice = unitPrice,
                                        photoUri = pUri,
                                        pdfUri = pdfUri,
                                        pdfName = pdfName,
                                        instructions = instr,
                                        preferredMode = mode,
                                        roadRouteDetails = road,
                                        distanceKm = distKm
                                    )
                                    navController.popBackStack()
                                    navigateTopLevel(AppRoutes.CART)
                                },
                                onWhatsAppClick = { msg ->
                                    IntentHelpers.openWhatsAppOrder(
                                        context,
                                        settings.businessWhatsapp,
                                        msg
                                    )
                                }
                            )
                        }

                        composable(AppRoutes.CATALOG) {
                            CatalogScreen(
                                allProducts = allProducts,
                                filteredProducts = filteredProducts,
                                categories = categories,
                                selectedCategory = selectedCategory,
                                selectedSubCategory = selectedSubCategory,
                                sortOption = sortOption,
                                language = language,
                                strings = strings,
                                onSelectCategory = viewModel::selectCategory,
                                onSelectSubCategory = viewModel::selectSubCategory,
                                onSortChange = viewModel::setSortOption,
                                onProductClick = { product ->
                                    navController.navigate(AppRoutes.productDetail(product.id))
                                },
                                onQuickAddClick = { product ->
                                    if (product.isCustomizable) {
                                        navController.navigate(AppRoutes.productDetail(product.id))
                                    } else {
                                        viewModel.addToCart(product, 1, product.sizeLabel)
                                        scope.launch {
                                            snackbarHostState.showSnackbar("${product.name} ${strings.addedToCart}")
                                        }
                                    }
                                }
                            )
                        }

                        composable(
                            route = AppRoutes.PRODUCT_DETAIL,
                            arguments = listOf(navArgument("productId") { type = NavType.LongType })
                        ) { entry ->
                            val productId = entry.arguments?.getLong("productId") ?: 0L
                            val product = allProducts.firstOrNull { it.id == productId }
                            if (product != null) {
                                ProductDetailScreen(
                                    product = product,
                                    language = language,
                                    strings = strings,
                                    calculateBannerPrice = viewModel::getBannerCalculatedPrice,
                                    onBack = { navController.popBackStack() },
                                    onAddToCart = { qty, size, cW, cH, mat, qual, price, pUri, pdfUri, pdfName, instr ->
                                        viewModel.addToCart(
                                            product = product,
                                            quantity = qty,
                                            selectedSize = size,
                                            customWidthFt = cW,
                                            customHeightFt = cH,
                                            selectedMaterial = mat,
                                            selectedQuality = qual,
                                            unitPriceOverride = price,
                                            designPhotoUri = pUri,
                                            designPdfUri = pdfUri,
                                            designPdfName = pdfName,
                                            customInstructions = instr
                                        )
                                    },
                                    onOrderNow = { qty, size, cW, cH, mat, qual, price, pUri, pdfUri, pdfName, instr ->
                                        viewModel.addToCart(
                                            product = product,
                                            quantity = qty,
                                            selectedSize = size,
                                            customWidthFt = cW,
                                            customHeightFt = cH,
                                            selectedMaterial = mat,
                                            selectedQuality = qual,
                                            unitPriceOverride = price,
                                            designPhotoUri = pUri,
                                            designPdfUri = pdfUri,
                                            designPdfName = pdfName,
                                            customInstructions = instr
                                        )
                                        navigateTopLevel(AppRoutes.CART)
                                    },
                                    onWhatsAppProduct = { qty, size, instr ->
                                        IntentHelpers.openWhatsAppOrder(
                                            context,
                                            settings.businessWhatsapp,
                                            viewModel.buildWhatsAppMessageForProduct(product, qty, size, instr)
                                        )
                                    }
                                )
                            } else {
                                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text("Product not found")
                                }
                            }
                        }

                        composable(AppRoutes.CART) {
                            CartAndCheckoutScreen(
                                cartItems = cartItems,
                                allProducts = allProducts,
                                settings = settings,
                                savedProfile = savedProfile,
                                lastPlacedOrderNumber = lastPlacedOrderNumber,
                                language = language,
                                strings = strings,
                                preferredDeliveryMode = preferredDeliveryMode,
                                draftRoadRoute = draftRoadRoute,
                                draftDistanceKm = draftDistanceKm,
                                calculateDeliveryCharge = viewModel::calculateDeliveryCharge,
                                computeEstimatedDelivery = viewModel::computeEstimatedDeliveryDate,
                                onUpdateCartQuantity = viewModel::updateCartQuantity,
                                onRemoveCartItem = viewModel::removeFromCart,
                                onOpenCustomPrint = { navController.navigate(AppRoutes.CUSTOM_PRINT) },
                                onPlaceOrder = { name, mob, addr, pin, delMode, roadRoute, distKm, payMethod, ssUri, instr, pUri, pdfUri, pdfName, items, clear ->
                                    viewModel.placeOrderFromCart(
                                        customerName = name,
                                        mobileNumber = mob,
                                        fullAddress = addr,
                                        cityPincode = pin,
                                        deliveryMode = delMode,
                                        roadRouteDetails = roadRoute,
                                        expressDistanceKm = distKm,
                                        paymentMethod = payMethod,
                                        paymentScreenshotUri = ssUri,
                                        customInstructions = instr,
                                        attachedPhotoUri = pUri,
                                        attachedPdfUri = pdfUri,
                                        attachedPdfName = pdfName,
                                        itemsToOrder = items,
                                        clearCartAfter = clear,
                                        onOrderCreated = {}
                                    )
                                },
                                onTrackOrdersClick = { navigateTopLevel(AppRoutes.ORDERS) },
                                onDismissConfirmation = viewModel::clearLastPlacedOrder,
                                onBrowseCatalogClick = { navigateTopLevel(AppRoutes.CATALOG) },
                                onWhatsAppOrderClick = { items, total ->
                                    IntentHelpers.openWhatsAppOrder(
                                        context,
                                        settings.businessWhatsapp,
                                        viewModel.buildWhatsAppMessageForCart(items, total)
                                    )
                                }
                            )
                        }

                        composable(AppRoutes.ORDERS) {
                            OrdersAndTrackingScreen(
                                orders = orders,
                                language = language,
                                strings = strings
                            )
                        }

                        composable(AppRoutes.CONTACT) {
                            ContactAndSupportScreen(
                                settings = settings,
                                language = language,
                                strings = strings
                            )
                        }

                        composable(AppRoutes.ADMIN) {
                            AdminDashboardScreen(
                                isAuthenticated = isAdminAuthenticated,
                                isPinConfigured = isAdminPinConfigured,
                                authError = adminAuthError,
                                products = allProducts,
                                orders = orders,
                                customers = customers,
                                settings = settings,
                                promoBanners = promoBanners,
                                categoryConfigs = categories,
                                strings = strings,
                                onLogin = viewModel::authenticateAdmin,
                                onLogout = viewModel::logoutAdmin,
                                onSaveProduct = viewModel::saveProduct,
                                onDeleteProduct = viewModel::deleteProduct,
                                onUpdateOrderStatus = viewModel::updateOrderStatus,
                                onUpdatePaymentStatus = viewModel::updatePaymentStatus,
                                onUpdateOrderEta = viewModel::updateOrderEta,
                                onSaveSettings = viewModel::saveStoreSettings,
                                onSavePromoBanner = viewModel::savePromoBanner,
                                onUpdateCategoryConfig = viewModel::updateCategoryConfig,
                                onChangeAdminPin = viewModel::changeAdminPin
                            )
                        }
                    }
                }
            }
        }
    }
}
