package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cake
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.entity.ProductEntity
import com.example.ui.theme.BrightGold
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite

@Composable
fun PhotoFrameStudioArtwork(
    product: ProductEntity,
    modifier: Modifier = Modifier,
    showDetailsOverlay: Boolean = true
) {
    val outerColor = when (product.imageKey) {
        "frame_wood", "frame_family" -> Color(0xFF6B4226)
        "frame_metal", "frame_anniversary" -> ChampagneGold
        "frame_acrylic" -> Color(0xFFBBD7EE)
        "frame_heart" -> Color(0xFFB71C1C)
        "frame_led" -> BrightGold
        "frame_birthday" -> Color(0xFFE65100)
        else -> ObsidianBlack
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(PureWhite)
            .border(1.dp, Color(0xFFE6E2D6), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
            val w = size.width
            val h = size.height

            // Soft drop shadow
            drawRoundRect(
                color = Color(0x1F000000),
                topLeft = Offset(6f, 8f),
                size = Size(w - 8f, h - 10f),
                cornerRadius = CornerRadius(10f, 10f)
            )

            when (product.imageKey) {
                "frame_heart" -> {
                    val heart = Path().apply {
                        moveTo(w * 0.50f, h * 0.86f)
                        cubicTo(w * 0.10f, h * 0.60f, w * 0.08f, h * 0.22f, w * 0.30f, h * 0.16f)
                        cubicTo(w * 0.42f, h * 0.14f, w * 0.50f, h * 0.24f, w * 0.50f, h * 0.30f)
                        cubicTo(w * 0.50f, h * 0.24f, w * 0.58f, h * 0.14f, w * 0.70f, h * 0.16f)
                        cubicTo(w * 0.92f, h * 0.22f, w * 0.90f, h * 0.60f, w * 0.50f, h * 0.86f)
                        close()
                    }
                    drawPath(heart, outerColor)
                    drawPath(heart, BrightGold, style = Stroke(width = 5f))
                }

                "frame_collage" -> {
                    drawRoundRect(ObsidianBlack, Offset(2f, 2f), Size(w - 6f, h - 6f), CornerRadius(8f, 8f))
                    val colors = listOf(Color(0xFF90CAF9), Color(0xFFFFCC80), Color(0xFFA5D6A7), Color(0xFFCE93D8))
                    val gap = 6f
                    val cw = (w - 22f - gap) / 2f
                    val ch = (h - 22f - gap) / 2f
                    for (r in 0..1) {
                        for (c in 0..1) {
                            val idx = r * 2 + c
                            drawRoundRect(
                                colors[idx],
                                Offset(10f + c * (cw + gap), 10f + r * (ch + gap)),
                                Size(cw, ch),
                                CornerRadius(3f, 3f)
                            )
                        }
                    }
                }

                else -> {
                    // LED warm golden halo
                    if (product.imageKey == "frame_led") {
                        drawRoundRect(
                            color = BrightGold.copy(alpha = 0.48f),
                            topLeft = Offset(0f, 0f),
                            size = Size(w - 2f, h - 2f),
                            cornerRadius = CornerRadius(12f, 12f),
                            style = Stroke(width = 12f)
                        )
                    }
                    // Frame moulding
                    drawRoundRect(outerColor, Offset(4f, 4f), Size(w - 10f, h - 10f), CornerRadius(8f, 8f))
                    // White passe-partout mat
                    drawRoundRect(PureWhite, Offset(12f, 12f), Size(w - 26f, h - 26f), CornerRadius(3f, 3f))
                    // Realistic Scenic / Portrait Photo inside frame
                    val photoTop = 18f
                    val photoH = h - 38f
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF4FC3F7), Color(0xFFFFE082), Color(0xFF2E7D32))
                        ),
                        topLeft = Offset(18f, photoTop),
                        size = Size(w - 38f, photoH),
                        cornerRadius = CornerRadius(2f, 2f)
                    )
                    // Sun & mountain / couple silhouette inside photo
                    drawCircle(Color(0xFFFFF59D), radius = w * 0.08f, center = Offset(w * 0.66f, h * 0.34f))
                    val hill = Path().apply {
                        moveTo(18f, photoTop + photoH)
                        lineTo(w * 0.42f, h * 0.46f)
                        lineTo(w * 0.64f, h * 0.62f)
                        lineTo(w * 0.80f, h * 0.48f)
                        lineTo(w - 20f, photoTop + photoH)
                        close()
                    }
                    drawPath(hill, Color(0xFF1B5E20).copy(alpha = 0.85f))
                }
            }
        }

        if (product.imageKey == "frame_digital") {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(ObsidianBlack.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = BrightGold, modifier = Modifier.size(16.dp))
            }
        }

        if (showDetailsOverlay && product.sizeLabel.isNotBlank()) {
            Surface(
                color = ObsidianBlack.copy(alpha = 0.88f),
                shape = RoundedCornerShape(5.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(4.dp)
            ) {
                Text(
                    text = product.sizeLabel,
                    color = BrightGold,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun BannerStudioArtwork(
    product: ProductEntity,
    modifier: Modifier = Modifier,
    showDetailsOverlay: Boolean = true
) {
    val themePalette = when (product.imageKey) {
        "banner_birthday" -> listOf(Color(0xFF4A148C), Color(0xFF880E4F)) to BrightGold
        "banner_wedding", "banner_anniversary" -> listOf(Color(0xFF5D101D), Color(0xFF28050A)) to BrightGold
        "banner_shop" -> listOf(Color(0xFF0D47A1), Color(0xFF002171)) to BrightGold
        "banner_tuition", "banner_school" -> listOf(Color(0xFF004D40), Color(0xFF00251A)) to Color(0xFFFFD54F)
        "banner_festival" -> listOf(Color(0xFFBF360C), Color(0xFF7F0000)) to BrightGold
        "banner_political" -> listOf(Color(0xFFE65100), Color(0xFF1B5E20)) to PureWhite
        else -> listOf(ObsidianBlack, Color(0xFF282214)) to BrightGold
    }
    val (bgCols, accent) = themePalette

    val themeIcon = when (product.imageKey) {
        "banner_birthday" -> Icons.Filled.Cake
        "banner_wedding", "banner_anniversary" -> Icons.Filled.Celebration
        "banner_shop" -> Icons.Filled.Storefront
        "banner_tuition", "banner_school" -> Icons.Filled.School
        "banner_promo", "banner_business", "banner_political" -> Icons.Filled.Campaign
        else -> Icons.Filled.PhotoCamera
    }

    val wFt = if (product.widthFeet > 0) product.widthFeet else 4.0
    val hFt = if (product.heightFeet > 0) product.heightFeet else 2.0
    val wLabel = if (wFt % 1.0 == 0.0) "${wFt.toInt()}" else "$wFt"
    val hLabel = if (hFt % 1.0 == 0.0) "${hFt.toInt()}" else "$hFt"

    val paddingDp = if (showDetailsOverlay) 7.dp else 4.dp
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(PureWhite)
            .border(1.dp, Color(0xFFE6E2D6), RoundedCornerShape(10.dp))
            .padding(paddingDp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Printed Flex Banner Poster Preview with Brass Grommets
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Brush.linearGradient(colors = bgCols))
                    .border(1.5.dp, accent, RoundedCornerShape(6.dp))
                    .padding(if (showDetailsOverlay) 6.dp else 3.dp)
            ) {
                listOf(Alignment.TopStart, Alignment.TopEnd, Alignment.BottomStart, Alignment.BottomEnd).forEach { align ->
                    Box(
                        modifier = Modifier
                            .align(align)
                            .size(if (showDetailsOverlay) 5.dp else 3.dp)
                            .clip(CircleShape)
                            .background(accent)
                    )
                }
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        themeIcon,
                        contentDescription = product.name,
                        tint = accent,
                        modifier = Modifier.size(if (showDetailsOverlay) 18.dp else 14.dp)
                    )
                    if (showDetailsOverlay) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = product.subCategory.uppercase(),
                            color = PureWhite,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        Text(
                            text = "${wLabel}×${hLabel}",
                            color = PureWhite,
                            fontSize = 7.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                    }
                }
            }
            if (showDetailsOverlay) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${wLabel}×${hLabel} Ft (${(wFt * 12).toInt()}×${(hFt * 12).toInt()} In)",
                    color = ObsidianBlack,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1
                )
            }
        }
    }
}
