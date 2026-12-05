package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FilterFrames
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.entity.ProductCategory
import com.example.data.local.entity.ProductEntity
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CharcoalElevated
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnyxSurface
import com.example.ui.theme.PureWhite

@Composable
fun ProductVisual(
    product: ProductEntity,
    modifier: Modifier = Modifier,
    showDetailsOverlay: Boolean = true
) {
    if (product.customImageUri.isNotBlank()) {
        Box(modifier = modifier.clip(RoundedCornerShape(12.dp))) {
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
        ProductCategory.PHOTO_FRAMES -> PhotoFrameVisual(product, modifier, showDetailsOverlay)
        ProductCategory.STATIONERY -> StationeryVisual(product, modifier)
        ProductCategory.NOTEBOOKS_BOOKS -> NotebookBookVisual(product, modifier)
        ProductCategory.BANNER_PRINTING -> BannerVisual(product, modifier)
    }
}

@Composable
private fun PhotoFrameVisual(
    product: ProductEntity,
    modifier: Modifier,
    showDetailsOverlay: Boolean
) {
    val frameColor = when (product.imageKey) {
        "frame_wood", "frame_family" -> Color(0xFF5D3A1A)
        "frame_metal", "frame_anniversary" -> ChampagneGold
        "frame_acrylic" -> Color(0xFFD6E4F0)
        "frame_heart" -> Color(0xFF8E1B2B)
        "frame_led" -> BrightGold
        else -> ObsidianBlack
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF26262E), ObsidianBlack)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_cat_photo_frames),
            contentDescription = null,
            alpha = 0.25f,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Studio frame render
        Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            val w = size.width
            val h = size.height
            if (product.imageKey == "frame_led") {
                drawRoundRect(
                    color = BrightGold.copy(alpha = 0.35f),
                    topLeft = Offset(2f, 2f),
                    size = Size(w - 4f, h - 4f),
                    cornerRadius = CornerRadius(14f, 14f),
                    style = Stroke(width = 16f)
                )
            }
            drawRoundRect(
                color = frameColor,
                topLeft = Offset(8f, 8f),
                size = Size(w - 16f, h - 16f),
                cornerRadius = CornerRadius(10f, 10f),
                style = Stroke(width = 14f)
            )
            drawRoundRect(
                color = PureWhite.copy(alpha = 0.92f),
                topLeft = Offset(18f, 18f),
                size = Size(w - 36f, h - 36f),
                cornerRadius = CornerRadius(4f, 4f)
            )
            drawRoundRect(
                color = ChampagneGold.copy(alpha = 0.55f),
                topLeft = Offset(26f, 26f),
                size = Size(w - 52f, h - 52f),
                cornerRadius = CornerRadius(2f, 2f),
                style = Stroke(width = 2.5f)
            )
        }

        val centerIcon = when (product.imageKey) {
            "frame_heart", "frame_couple" -> Icons.Filled.Favorite
            "frame_collage" -> Icons.Filled.GridView
            "frame_digital" -> Icons.Filled.Tv
            "frame_led" -> Icons.Filled.AutoAwesome
            "frame_birthday", "frame_anniversary" -> Icons.Filled.Celebration
            else -> Icons.Filled.FilterFrames
        }

        Icon(
            imageVector = centerIcon,
            contentDescription = product.name,
            tint = ObsidianBlack.copy(alpha = 0.78f),
            modifier = Modifier.size(30.dp)
        )

        if (showDetailsOverlay && product.sizeLabel.isNotBlank()) {
            Surface(
                color = ObsidianBlack.copy(alpha = 0.85f),
                shape = RoundedCornerShape(6.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(6.dp)
                    .border(0.7.dp, ChampagneGold.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
            ) {
                Text(
                    text = product.sizeLabel,
                    color = BrightGold,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun StationeryVisual(product: ProductEntity, modifier: Modifier) {
    val icon = when (product.imageKey) {
        "pen_fountain", "pen_gel", "pen_ball" -> Icons.Filled.Create
        "pencil_wood", "pencil_mech", "highlighter", "marker", "sketch_pen" -> Icons.Filled.Edit
        "ruler", "geometry_box" -> Icons.Filled.Straighten
        "scissors" -> Icons.Filled.ContentCut
        "folder" -> Icons.Filled.FolderOpen
        "art_supplies" -> Icons.Filled.Palette
        "school_kit" -> Icons.Filled.School
        "sticky_notes" -> Icons.Filled.Description
        else -> Icons.Filled.PushPin
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1A1A20), ObsidianBlack)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_cat_stationery),
            contentDescription = null,
            alpha = 0.28f,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(ObsidianBlack.copy(alpha = 0.78f))
                .border(1.5.dp, ChampagneGold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = product.name,
                tint = BrightGold,
                modifier = Modifier.size(30.dp)
            )
        }
        Surface(
            color = ObsidianBlack.copy(alpha = 0.86f),
            shape = RoundedCornerShape(6.dp),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(6.dp)
        ) {
            Text(
                text = product.subCategory,
                color = PureWhite,
                fontSize = 9.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun NotebookBookVisual(product: ProductEntity, modifier: Modifier) {
    val coverColor = when {
        product.imageKey.contains("hindi") -> Color(0xFF6B241C)
        product.imageKey.contains("english") -> Color(0xFF1D334A)
        product.imageKey.contains("maths") -> Color(0xFF1E3D2F)
        product.imageKey.contains("drawing") || product.imageKey.contains("activity") -> Color(0xFF3E294D)
        product.imageKey.contains("practical") -> Color(0xFF28303D)
        else -> OnyxSurface
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF3EFE6)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_cat_notebooks),
            contentDescription = null,
            alpha = 0.22f,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Book / Notebook Cover Silhouette
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 14.dp)
                .clip(RoundedCornerShape(topEnd = 10.dp, bottomEnd = 10.dp, topStart = 3.dp, bottomStart = 3.dp))
                .background(coverColor)
                .border(
                    1.dp,
                    ChampagneGold.copy(alpha = 0.7f),
                    RoundedCornerShape(topEnd = 10.dp, bottomEnd = 10.dp, topStart = 3.dp, bottomStart = 3.dp)
                )
        ) {
            // Spine highlight
            Box(
                modifier = Modifier
                    .width(9.dp)
                    .fillMaxSize()
                    .background(ChampagneGold.copy(alpha = 0.85f))
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 8.dp, top = 10.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = when {
                        product.imageKey.contains("practical") -> Icons.Filled.Science
                        product.imageKey.contains("drawing") -> Icons.Filled.Brush
                        product.imageKey.startsWith("book_") -> Icons.Filled.MenuBook
                        else -> Icons.Filled.Book
                    },
                    contentDescription = product.name,
                    tint = BrightGold,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = product.subCategory.uppercase(),
                    color = PureWhite,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (product.pageCount > 0) {
                    Text(
                        text = "${product.pageCount} Pages",
                        color = BrightGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun BannerVisual(product: ProductEntity, modifier: Modifier) {
    val accent = when (product.imageKey) {
        "banner_birthday" -> Color(0xFFE5A93C)
        "banner_wedding" -> Color(0xFFB8860B)
        "banner_shop" -> Color(0xFFD4AF37)
        "banner_tuition", "banner_school" -> Color(0xFF4BA3C3)
        "banner_festival" -> Color(0xFFE87A3E)
        else -> BrightGold
    }

    val wFt = if (product.widthFeet > 0) product.widthFeet else 4.0
    val hFt = if (product.heightFeet > 0) product.heightFeet else 2.0
    val wLabel = if (wFt % 1.0 == 0.0) "${wFt.toInt()}" else "$wFt"
    val hLabel = if (hFt % 1.0 == 0.0) "${hFt.toInt()}" else "$hFt"

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(ObsidianBlack, CharcoalElevated)
                )
            )
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        // Flex Banner Blueprint Mockup with Grommets
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(86.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF191920), Color(0xFF282214))
                    )
                )
                .border(1.5.dp, accent, RoundedCornerShape(6.dp))
                .padding(8.dp)
        ) {
            // 4 brass corner grommets
            listOf(
                Alignment.TopStart,
                Alignment.TopEnd,
                Alignment.BottomStart,
                Alignment.BottomEnd
            ).forEach { align ->
                Box(
                    modifier = Modifier
                        .align(align)
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(accent)
                )
            }
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${wLabel}×${hLabel} FEET",
                    color = accent,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${(wFt * 12).toInt()}×${(hFt * 12).toInt()} INCHES",
                    color = PureWhite.copy(alpha = 0.85f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = product.subCategory,
                    color = PureWhite.copy(alpha = 0.65f),
                    fontSize = 9.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
