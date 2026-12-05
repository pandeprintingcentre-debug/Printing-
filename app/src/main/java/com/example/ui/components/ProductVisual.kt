package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.ui.theme.PureWhite

@Composable
fun ProductVisual(
    product: ProductEntity,
    modifier: Modifier = Modifier,
    showDetailsOverlay: Boolean = true
) {
    if (product.customImageUri.isNotBlank()) {
        Box(
            modifier = modifier
                .clip(RoundedCornerShape(10.dp))
                .background(PureWhite)
                .border(1.dp, Color(0xFFE6E2D6), RoundedCornerShape(10.dp))
        ) {
            AsyncImage(
                model = product.customImageUri,
                contentDescription = product.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        return
    }

    when (ProductCategory.fromKey(product.category)) {
        ProductCategory.PHOTO_FRAMES -> PhotoFrameStudioArtwork(product, modifier, showDetailsOverlay)
        ProductCategory.STATIONERY -> StationeryStudioArtwork(product, modifier)
        ProductCategory.NOTEBOOKS_BOOKS -> NotebookBookStudioArtwork(product, modifier)
        ProductCategory.BANNER_PRINTING -> BannerStudioArtwork(product, modifier, showDetailsOverlay)
    }
}

@Composable
fun CategoryThumbnailVisual(
    category: String,
    imageKey: String,
    customImageUri: String,
    title: String,
    sizeOrMeta: String = "",
    modifier: Modifier = Modifier
) {
    val parsedDims = parseDimensionsFeet(sizeOrMeta)
    val parsedPages = Regex("(\\d+)\\s*(?:p|pages?)", RegexOption.IGNORE_CASE)
        .find(sizeOrMeta)?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 0

    val synthetic = ProductEntity(
        category = category,
        subCategory = title.take(20),
        name = title,
        description = "",
        sizeLabel = sizeOrMeta,
        pageCount = parsedPages,
        widthFeet = parsedDims?.first ?: 0.0,
        heightFeet = parsedDims?.second ?: 0.0,
        mrp = 0,
        sellingPrice = 0,
        stock = 1,
        imageKey = imageKey,
        customImageUri = customImageUri
    )
    ProductVisual(product = synthetic, modifier = modifier, showDetailsOverlay = false)
}

private fun parseDimensionsFeet(text: String): Pair<Double, Double>? {
    val match = Regex("(\\d+(?:\\.\\d+)?)\\s*[x×]\\s*(\\d+(?:\\.\\d+)?)").find(text) ?: return null
    val w = match.groupValues[1].toDoubleOrNull() ?: return null
    val h = match.groupValues[2].toDoubleOrNull() ?: return null
    return w to h
}
