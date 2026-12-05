package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AppLanguage
import com.example.data.local.entity.CategoryConfigEntity
import com.example.data.local.entity.ProductEntity
import com.example.ui.components.ProductGridCard
import com.example.ui.components.ProductRowCard
import com.example.ui.i18n.UiStrings
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.viewmodel.ProductSortOption

@Composable
fun CatalogScreen(
    allProducts: List<ProductEntity>,
    filteredProducts: List<ProductEntity>,
    categories: List<CategoryConfigEntity>,
    selectedCategory: String?,
    selectedSubCategory: String,
    sortOption: ProductSortOption,
    language: AppLanguage,
    strings: UiStrings,
    onSelectCategory: (String?) -> Unit,
    onSelectSubCategory: (String) -> Unit,
    onSortChange: (ProductSortOption) -> Unit,
    onProductClick: (ProductEntity) -> Unit,
    onQuickAddClick: (ProductEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleCats = categories.filter { it.isVisible }
    val tabKeys = listOf<String?>(null) + visibleCats.map { it.categoryKey }
    val selectedIndex = tabKeys.indexOf(selectedCategory).coerceAtLeast(0)
    var useRowLayout by remember { mutableStateOf(true) }

    val subCategories = listOf("ALL") + allProducts
        .filter { selectedCategory == null || it.category == selectedCategory }
        .map { it.subCategory }
        .distinct()

    Column(modifier = modifier.fillMaxSize()) {
        // Category Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedIndex,
            containerColor = ObsidianBlack,
            contentColor = PureWhite,
            edgePadding = 12.dp,
            indicator = { tabPositions ->
                if (selectedIndex < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedIndex]),
                        color = BrightGold,
                        height = 3.dp
                    )
                }
            }
        ) {
            tabKeys.forEachIndexed { idx, key ->
                val label = if (key == null) {
                    "${strings.allProducts} (${allProducts.size})"
                } else {
                    val cfg = visibleCats.firstOrNull { it.categoryKey == key }
                    val title = if (language == AppLanguage.HINDI) cfg?.titleHi ?: key else cfg?.titleEn ?: key
                    val count = allProducts.count { it.category == key }
                    "$title ($count)"
                }
                Tab(
                    selected = idx == selectedIndex,
                    onClick = { onSelectCategory(key) },
                    text = {
                        Text(
                            text = label,
                            fontWeight = if (idx == selectedIndex) FontWeight.Bold else FontWeight.Normal,
                            color = if (idx == selectedIndex) BrightGold else PureWhite.copy(alpha = 0.78f),
                            fontSize = 13.sp
                        )
                    },
                    modifier = Modifier.testTag("catalog_tab_${key ?: "ALL"}")
                )
            }
        }

        // Sub-category filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(subCategories) { sub ->
                val selected = sub == selectedSubCategory
                FilterChip(
                    selected = selected,
                    onClick = { onSelectSubCategory(sub) },
                    label = {
                        Text(
                            text = if (sub == "ALL") (if (language == AppLanguage.HINDI) "सभी" else "All Types") else sub,
                            fontSize = 12.sp
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ObsidianBlack,
                        selectedLabelColor = BrightGold
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = MaterialTheme.colorScheme.outline,
                        selectedBorderColor = ChampagneGold
                    )
                )
            }
        }

        // Sort + Count + Layout Toggle Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${filteredProducts.size} ${if (language == AppLanguage.HINDI) "उत्पाद" else "items"}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    val sorts = listOf(
                        ProductSortOption.FEATURED to (if (language == AppLanguage.HINDI) "विशेष" else "Featured"),
                        ProductSortOption.PRICE_LOW_HIGH to (if (language == AppLanguage.HINDI) "कम कीमत" else "Price ↑"),
                        ProductSortOption.PRICE_HIGH_LOW to (if (language == AppLanguage.HINDI) "ज्यादा कीमत" else "Price ↓"),
                        ProductSortOption.HIGHEST_DISCOUNT to (if (language == AppLanguage.HINDI) "अधिक छूट" else "Top Deal")
                    )
                    items(sorts) { (opt, label) ->
                        val active = opt == sortOption
                        Surface(
                            onClick = { onSortChange(opt) },
                            shape = RoundedCornerShape(8.dp),
                            color = if (active) ObsidianBlack else MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, if (active) BrightGold else MaterialTheme.colorScheme.outline)
                        ) {
                            Text(
                                text = label,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (active) BrightGold else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
                IconButton(
                    onClick = { useRowLayout = !useRowLayout },
                    modifier = Modifier.size(34.dp)
                ) {
                    Icon(
                        imageVector = if (useRowLayout) Icons.Filled.GridView else Icons.AutoMirrored.Filled.ViewList,
                        contentDescription = "Toggle list or grid view",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            if (useRowLayout) {
                val rowCols = if (maxWidth >= 800.dp) 2 else 1
                val rows = filteredProducts.chunked(rowCols)
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(rows) { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { product ->
                                ProductRowCard(
                                    product = product,
                                    language = language,
                                    strings = strings,
                                    onProductClick = onProductClick,
                                    onQuickAddClick = onQuickAddClick,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            repeat(rowCols - rowItems.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                val columns = when {
                    maxWidth >= 900.dp -> 4
                    maxWidth >= 600.dp -> 3
                    else -> 2
                }
                val rows = filteredProducts.chunked(columns)
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(rows) { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { product ->
                                ProductGridCard(
                                    product = product,
                                    language = language,
                                    strings = strings,
                                    onProductClick = onProductClick,
                                    onQuickAddClick = onQuickAddClick,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            repeat(columns - rowItems.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }
    }
}
