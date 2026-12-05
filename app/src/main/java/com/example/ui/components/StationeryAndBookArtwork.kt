package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.StrokeCap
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
fun StationeryStudioArtwork(product: ProductEntity, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(PureWhite)
            .border(1.dp, Color(0xFFE6E2D6), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
            val w = size.width
            val h = size.height
            // Soft studio floor shadow
            drawOval(
                color = Color(0x18000000),
                topLeft = Offset(w * 0.14f, h * 0.82f),
                size = Size(w * 0.72f, h * 0.12f)
            )

            when (product.imageKey) {
                "pen_ball", "pen_gel" -> {
                    val bodyCol = if (product.imageKey == "pen_gel") Color(0xFF1565C0) else Color(0xFF1E293B)
                    val accentCol = if (product.imageKey == "pen_gel") Color(0xFF42A5F5) else ChampagneGold
                    // Pen 1
                    drawLine(bodyCol, Offset(w * 0.18f, h * 0.80f), Offset(w * 0.76f, h * 0.18f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
                    drawLine(accentCol, Offset(w * 0.56f, h * 0.40f), Offset(w * 0.78f, h * 0.16f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFB0BEC5), Offset(w * 0.13f, h * 0.85f), Offset(w * 0.21f, h * 0.77f), strokeWidth = w * 0.04f, cap = StrokeCap.Round)
                    // Pen 2 parallel
                    drawLine(Color(0xFF0D47A1), Offset(w * 0.34f, h * 0.84f), Offset(w * 0.86f, h * 0.28f), strokeWidth = w * 0.08f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFE2E8F0), Offset(w * 0.29f, h * 0.88f), Offset(w * 0.36f, h * 0.81f), strokeWidth = w * 0.035f, cap = StrokeCap.Round)
                }

                "pen_fountain" -> {
                    // Matte black barrel with gold bands and pointed nib
                    drawLine(ObsidianBlack, Offset(w * 0.26f, h * 0.74f), Offset(w * 0.82f, h * 0.18f), strokeWidth = w * 0.12f, cap = StrokeCap.Round)
                    drawLine(ChampagneGold, Offset(w * 0.46f, h * 0.54f), Offset(w * 0.52f, h * 0.48f), strokeWidth = w * 0.13f)
                    val nib = Path().apply {
                        moveTo(w * 0.12f, h * 0.88f)
                        lineTo(w * 0.22f, h * 0.68f)
                        lineTo(w * 0.32f, h * 0.78f)
                        close()
                    }
                    drawPath(nib, BrightGold)
                    drawLine(ObsidianBlack, Offset(w * 0.12f, h * 0.88f), Offset(w * 0.24f, h * 0.76f), strokeWidth = 2f)
                }

                "pencil_wood" -> {
                    val cols = listOf(Color(0xFFFFB300), Color(0xFFE53935), Color(0xFF1E88E5))
                    cols.forEachIndexed { idx, col ->
                        val offsetX = idx * w * 0.18f
                        drawLine(col, Offset(w * 0.18f + offsetX, h * 0.78f), Offset(w * 0.50f + offsetX, h * 0.20f), strokeWidth = w * 0.08f)
                        // Wood cone + lead tip
                        drawLine(Color(0xFFF5D0A9), Offset(w * 0.14f + offsetX, h * 0.85f), Offset(w * 0.18f + offsetX, h * 0.78f), strokeWidth = w * 0.06f, cap = StrokeCap.Round)
                        drawCircle(Color(0xFF212121), radius = 3.5f, center = Offset(w * 0.13f + offsetX, h * 0.87f))
                        // Pink eraser top
                        drawCircle(Color(0xFFF48FB1), radius = w * 0.042f, center = Offset(w * 0.52f + offsetX, h * 0.18f))
                    }
                }

                "pencil_mech" -> {
                    drawLine(Color(0xFF37474F), Offset(w * 0.22f, h * 0.78f), Offset(w * 0.78f, h * 0.22f), strokeWidth = w * 0.09f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFB0BEC5), Offset(w * 0.22f, h * 0.78f), Offset(w * 0.36f, h * 0.64f), strokeWidth = w * 0.095f)
                    drawLine(Color(0xFF78909C), Offset(w * 0.14f, h * 0.86f), Offset(w * 0.22f, h * 0.78f), strokeWidth = 3f)
                    drawLine(BrightGold, Offset(w * 0.64f, h * 0.32f), Offset(w * 0.80f, h * 0.16f), strokeWidth = 3f)
                }

                "eraser" -> {
                    // White vinyl block eraser with blue cardboard sleeve
                    drawRoundRect(
                        color = Color(0xFFF8FAFC),
                        topLeft = Offset(w * 0.16f, h * 0.34f),
                        size = Size(w * 0.68f, h * 0.36f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    drawRoundRect(
                        color = Color(0xFFCBD5E1),
                        topLeft = Offset(w * 0.16f, h * 0.34f),
                        size = Size(w * 0.68f, h * 0.36f),
                        cornerRadius = CornerRadius(8f, 8f),
                        style = Stroke(width = 2.5f)
                    )
                    drawRoundRect(
                        color = Color(0xFF1565C0),
                        topLeft = Offset(w * 0.36f, h * 0.33f),
                        size = Size(w * 0.44f, h * 0.38f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )
                }

                "sharpener" -> {
                    // Metal/blue canister sharpener with blade
                    drawRoundRect(
                        color = Color(0xFF0288D1),
                        topLeft = Offset(w * 0.24f, h * 0.22f),
                        size = Size(w * 0.52f, h * 0.58f),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                    drawRoundRect(
                        color = Color(0xFFE2E8F0),
                        topLeft = Offset(w * 0.24f, h * 0.22f),
                        size = Size(w * 0.52f, h * 0.20f),
                        cornerRadius = CornerRadius(10f, 10f)
                    )
                    drawCircle(ObsidianBlack, radius = w * 0.08f, center = Offset(w * 0.50f, h * 0.32f))
                }

                "ruler" -> {
                    // Steel / clear scale with tick markings
                    drawRoundRect(
                        color = Color(0xFFCFD8DC),
                        topLeft = Offset(w * 0.10f, h * 0.34f),
                        size = Size(w * 0.80f, h * 0.28f),
                        cornerRadius = CornerRadius(4f, 4f)
                    )
                    drawRoundRect(
                        color = Color(0xFF607D8B),
                        topLeft = Offset(w * 0.10f, h * 0.34f),
                        size = Size(w * 0.80f, h * 0.28f),
                        cornerRadius = CornerRadius(4f, 4f),
                        style = Stroke(width = 2f)
                    )
                    for (i in 1..12) {
                        val x = w * 0.12f + (w * 0.76f) * (i / 13f)
                        val tickH = if (i % 3 == 0) h * 0.14f else h * 0.08f
                        drawLine(ObsidianBlack, Offset(x, h * 0.34f), Offset(x, h * 0.34f + tickH), strokeWidth = 2f)
                    }
                }

                "geometry_box" -> {
                    // Open tin box with compass + protractor + set square
                    drawRoundRect(ObsidianBlack, Offset(w * 0.12f, h * 0.20f), Size(w * 0.76f, h * 0.58f), CornerRadius(10f, 10f))
                    drawRoundRect(ChampagneGold, Offset(w * 0.12f, h * 0.20f), Size(w * 0.76f, h * 0.58f), CornerRadius(10f, 10f), style = Stroke(3f))
                    // Protractor arc
                    drawArc(BrightGold, 180f, 180f, false, Offset(w * 0.22f, h * 0.44f), Size(w * 0.34f, h * 0.26f), style = Stroke(4f))
                    // Compass V-legs
                    drawLine(PureWhite, Offset(w * 0.70f, h * 0.28f), Offset(w * 0.60f, h * 0.68f), strokeWidth = 4f)
                    drawLine(PureWhite, Offset(w * 0.70f, h * 0.28f), Offset(w * 0.80f, h * 0.68f), strokeWidth = 4f)
                }

                "highlighter", "marker", "sketch_pen" -> {
                    val palette = when (product.imageKey) {
                        "highlighter" -> listOf(Color(0xFFFFEE58), Color(0xFFA5D6A7), Color(0xFFF48FB1), Color(0xFF81D4FA))
                        "sketch_pen" -> listOf(Color(0xFFE53935), Color(0xFFFB8C00), Color(0xFFFDD835), Color(0xFF43A047), Color(0xFF1E88E5), Color(0xFF8E24AA))
                        else -> listOf(ObsidianBlack, Color(0xFF1565C0), Color(0xFFC62828), Color(0xFF2E7D32))
                    }
                    val count = palette.size
                    val barW = (w * 0.72f) / count
                    palette.forEachIndexed { idx, col ->
                        val left = w * 0.14f + idx * barW + 2f
                        drawRoundRect(col, Offset(left, h * 0.24f), Size(barW - 4f, h * 0.54f), CornerRadius(6f, 6f))
                        drawRoundRect(ObsidianBlack, Offset(left + 2f, h * 0.16f), Size(barW - 8f, h * 0.10f), CornerRadius(3f, 3f))
                    }
                }

                "sticky_notes" -> {
                    drawRoundRect(Color(0xFFFBC02D), Offset(w * 0.24f, h * 0.24f), Size(w * 0.56f, h * 0.56f), CornerRadius(6f, 6f))
                    drawRoundRect(Color(0xFFFFEB3B), Offset(w * 0.20f, h * 0.18f), Size(w * 0.56f, h * 0.56f), CornerRadius(6f, 6f))
                    // Lines on sticky note
                    for (i in 1..3) {
                        val y = h * (0.28f + i * 0.11f)
                        drawLine(Color(0x44000000), Offset(w * 0.26f, y), Offset(w * 0.68f, y), strokeWidth = 2f)
                    }
                }

                "paper_clips" -> {
                    // Large binder clip + gold paper clips
                    drawRoundRect(ObsidianBlack, Offset(w * 0.30f, h * 0.42f), Size(w * 0.40f, h * 0.30f), CornerRadius(6f, 6f))
                    drawCircle(Color(0xFF90A4AE), radius = w * 0.10f, center = Offset(w * 0.42f, h * 0.34f), style = Stroke(3.5f))
                    drawCircle(Color(0xFF90A4AE), radius = w * 0.10f, center = Offset(w * 0.58f, h * 0.34f), style = Stroke(3.5f))
                    drawRoundRect(ChampagneGold, Offset(w * 0.16f, h * 0.26f), Size(w * 0.12f, h * 0.42f), CornerRadius(12f, 12f), style = Stroke(4f))
                    drawRoundRect(ChampagneGold, Offset(w * 0.72f, h * 0.26f), Size(w * 0.12f, h * 0.42f), CornerRadius(12f, 12f), style = Stroke(4f))
                }

                "stapler" -> {
                    // Side profile black & steel stapler
                    drawRoundRect(Color(0xFF455A64), Offset(w * 0.14f, h * 0.62f), Size(w * 0.72f, h * 0.14f), CornerRadius(8f, 8f))
                    val arm = Path().apply {
                        moveTo(w * 0.16f, h * 0.56f)
                        lineTo(w * 0.80f, h * 0.34f)
                        lineTo(w * 0.84f, h * 0.48f)
                        lineTo(w * 0.20f, h * 0.64f)
                        close()
                    }
                    drawPath(arm, ObsidianBlack)
                    drawCircle(ChampagneGold, radius = 5f, center = Offset(w * 0.80f, h * 0.56f))
                }

                "glue_stick" -> {
                    // Upright glue stick cylinder
                    drawRoundRect(Color(0xFFECEFF1), Offset(w * 0.36f, h * 0.30f), Size(w * 0.28f, h * 0.50f), CornerRadius(6f, 6f))
                    drawRoundRect(Color(0xFF1565C0), Offset(w * 0.36f, h * 0.42f), Size(w * 0.28f, h * 0.24f), CornerRadius(2f, 2f))
                    drawRoundRect(Color(0xFFFFB300), Offset(w * 0.37f, h * 0.16f), Size(w * 0.26f, h * 0.16f), CornerRadius(6f, 6f))
                    drawRoundRect(Color(0xFFFFB300), Offset(w * 0.35f, h * 0.74f), Size(w * 0.30f, h * 0.08f), CornerRadius(4f, 4f))
                }

                "scissors" -> {
                    // Two crossed steel blades + black/gold loops
                    drawLine(Color(0xFF90A4AE), Offset(w * 0.20f, h * 0.20f), Offset(w * 0.68f, h * 0.62f), strokeWidth = 8f, cap = StrokeCap.Round)
                    drawLine(Color(0xFFB0BEC5), Offset(w * 0.20f, h * 0.64f), Offset(w * 0.68f, h * 0.26f), strokeWidth = 8f, cap = StrokeCap.Round)
                    drawCircle(ObsidianBlack, radius = 4f, center = Offset(w * 0.44f, h * 0.43f))
                    drawCircle(ObsidianBlack, radius = w * 0.11f, center = Offset(w * 0.74f, h * 0.68f), style = Stroke(8f))
                    drawCircle(ChampagneGold, radius = w * 0.10f, center = Offset(w * 0.74f, h * 0.24f), style = Stroke(8f))
                }

                "folder" -> {
                    // Black zippered / button-lock portfolio with papers inside
                    drawRoundRect(ObsidianBlack, Offset(w * 0.18f, h * 0.18f), Size(w * 0.64f, h * 0.66f), CornerRadius(10f, 10f))
                    drawRoundRect(PureWhite, Offset(w * 0.24f, h * 0.14f), Size(w * 0.50f, h * 0.14f), CornerRadius(3f, 3f))
                    drawRoundRect(ChampagneGold, Offset(w * 0.18f, h * 0.32f), Size(w * 0.64f, h * 0.52f), CornerRadius(10f, 10f), style = Stroke(2.5f))
                    drawCircle(BrightGold, radius = 5f, center = Offset(w * 0.50f, h * 0.42f))
                }

                "art_supplies" -> {
                    // Wooden palette with vibrant colour blobs + brush
                    drawOval(Color(0xFFD7B899), Offset(w * 0.14f, h * 0.24f), Size(w * 0.72f, h * 0.54f))
                    listOf(
                        Color(0xFFE53935) to Offset(w * 0.30f, h * 0.38f),
                        Color(0xFFFDD835) to Offset(w * 0.48f, h * 0.34f),
                        Color(0xFF1E88E5) to Offset(w * 0.66f, h * 0.42f),
                        Color(0xFF43A047) to Offset(w * 0.60f, h * 0.60f)
                    ).forEach { (c, p) -> drawCircle(c, radius = w * 0.065f, center = p) }
                    drawLine(ObsidianBlack, Offset(w * 0.22f, h * 0.74f), Offset(w * 0.78f, h * 0.24f), strokeWidth = 5f, cap = StrokeCap.Round)
                }

                else -> {
                    // School Stationery Kit Pouch
                    drawRoundRect(Color(0xFFE3F2FD), Offset(w * 0.14f, h * 0.24f), Size(w * 0.72f, h * 0.54f), CornerRadius(12f, 12f))
                    drawRoundRect(ObsidianBlack, Offset(w * 0.14f, h * 0.24f), Size(w * 0.72f, h * 0.54f), CornerRadius(12f, 12f), style = Stroke(3f))
                    drawLine(Color(0xFFFFB300), Offset(w * 0.26f, h * 0.68f), Offset(w * 0.42f, h * 0.34f), strokeWidth = 8f, cap = StrokeCap.Round)
                    drawLine(Color(0xFF1565C0), Offset(w * 0.44f, h * 0.68f), Offset(w * 0.58f, h * 0.34f), strokeWidth = 8f, cap = StrokeCap.Round)
                    drawRoundRect(Color(0xFF43A047), Offset(w * 0.62f, h * 0.38f), Size(w * 0.16f, h * 0.30f), CornerRadius(4f, 4f))
                }
            }
        }
    }
}

@Composable
fun NotebookBookStudioArtwork(product: ProductEntity, modifier: Modifier = Modifier) {
    val coverColor = when {
        product.imageKey.contains("hindi") -> Color(0xFF8E241E)
        product.imageKey.contains("english") -> Color(0xFF1B4965)
        product.imageKey.contains("maths") -> Color(0xFF1E5631)
        product.imageKey.contains("drawing") || product.imageKey.contains("activity") -> Color(0xFF5B2C6F)
        product.imageKey.contains("practical") -> Color(0xFF2C3E50)
        product.imageKey.contains("kids") || product.imageKey.contains("story") -> Color(0xFFB75D18)
        product.imageKey.contains("gk") -> Color(0xFF0E4D64)
        else -> Color(0xFF16161B)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(PureWhite)
            .border(1.dp, Color(0xFFE6E2D6), RoundedCornerShape(10.dp)),
        contentAlignment = Alignment.Center
    ) {
        // If it's a ruled/grid notebook, show crisp open page ruling preview on white!
        if (product.imageKey in listOf("notebook_single", "notebook_fourline", "notebook_square", "notebook_practical")) {
            Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                val w = size.width
                val h = size.height
                // Open book cover shadow + crisp white pages
                drawRoundRect(coverColor, Offset(2f, 4f), Size(w - 4f, h - 8f), CornerRadius(6f, 6f))
                drawRoundRect(PureWhite, Offset(8f, 8f), Size(w - 16f, h - 16f), CornerRadius(4f, 4f))
                drawLine(Color(0xFFCBD5E1), Offset(w * 0.5f, 8f), Offset(w * 0.5f, h - 8f), strokeWidth = 2f)

                when (product.imageKey) {
                    "notebook_single" -> {
                        drawLine(Color(0xFFE53935), Offset(w * 0.20f, 10f), Offset(w * 0.20f, h - 10f), strokeWidth = 2f)
                        for (i in 1..6) {
                            val y = h * (0.16f + i * 0.11f)
                            drawLine(Color(0xFF64B5F6), Offset(10f, y), Offset(w - 10f, y), strokeWidth = 1.5f)
                        }
                    }
                    "notebook_fourline" -> {
                        for (g in 0..2) {
                            val baseY = h * (0.20f + g * 0.26f)
                            drawLine(Color(0xFFE53935), Offset(10f, baseY), Offset(w - 10f, baseY), strokeWidth = 1.5f)
                            drawLine(Color(0xFF1E88E5), Offset(10f, baseY + 6f), Offset(w - 10f, baseY + 6f), strokeWidth = 1.3f)
                            drawLine(Color(0xFF1E88E5), Offset(10f, baseY + 12f), Offset(w - 10f, baseY + 12f), strokeWidth = 1.3f)
                            drawLine(Color(0xFFE53935), Offset(10f, baseY + 18f), Offset(w - 10f, baseY + 18f), strokeWidth = 1.5f)
                        }
                    }
                    "notebook_square" -> {
                        val step = (w - 20f) / 6f
                        var x = 10f
                        while (x <= w - 10f) {
                            drawLine(Color(0xFF81D4FA), Offset(x, 10f), Offset(x, h - 10f), strokeWidth = 1.2f)
                            x += step
                        }
                        var y = 10f
                        while (y <= h - 10f) {
                            drawLine(Color(0xFF81D4FA), Offset(10f, y), Offset(w - 10f, y), strokeWidth = 1.2f)
                            y += step
                        }
                    }
                    "notebook_practical" -> {
                        // Left blank diagram (triangle), Right ruled lines
                        val tri = Path().apply {
                            moveTo(w * 0.28f, h * 0.30f)
                            lineTo(w * 0.16f, h * 0.68f)
                            lineTo(w * 0.40f, h * 0.68f)
                            close()
                        }
                        drawPath(tri, Color(0xFF1E88E5), style = Stroke(2.5f))
                        for (i in 1..6) {
                            val y = h * (0.16f + i * 0.11f)
                            drawLine(Color(0xFF64B5F6), Offset(w * 0.54f, y), Offset(w - 12f, y), strokeWidth = 1.5f)
                        }
                    }
                }
            }
            return@Box
        }

        // 3D Standing Book / Spiral / Hardcover Mockup
        androidx.compose.foundation.layout.BoxWithConstraints(
            modifier = Modifier.fillMaxSize()
        ) {
            val isCompact = maxWidth < 72.dp || maxHeight < 72.dp
            val hPad = if (isCompact) 6.dp else 16.dp
            val vPad = if (isCompact) 4.dp else 10.dp
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = hPad, vertical = vPad)
            ) {
                // White page block edge on right
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 5.dp, top = 3.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFE5E0D5))
                )
                // Front Book Cover
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(end = 4.dp, bottom = 3.dp)
                        .clip(RoundedCornerShape(topEnd = 9.dp, bottomEnd = 9.dp, topStart = 3.dp, bottomStart = 3.dp))
                        .background(coverColor)
                        .border(1.dp, ChampagneGold, RoundedCornerShape(topEnd = 9.dp, bottomEnd = 9.dp, topStart = 3.dp, bottomStart = 3.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .width(if (isCompact) 4.dp else 7.dp)
                            .fillMaxHeight()
                            .background(ChampagneGold)
                    )
                    if (product.imageKey == "notebook_spiral") {
                        Canvas(modifier = Modifier.fillMaxHeight().width(if (isCompact) 8.dp else 12.dp)) {
                            for (i in 1..6) {
                                drawCircle(Color(0xFFE2E8F0), radius = if (isCompact) 2f else 3.5f, center = Offset(if (isCompact) 3f else 5f, size.height * (i / 7f)))
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = if (isCompact) 6.dp else 12.dp, end = 4.dp, top = if (isCompact) 4.dp else 8.dp, bottom = if (isCompact) 3.dp else 6.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = when {
                                product.imageKey.contains("hindi") -> "हिंदी"
                                product.imageKey.contains("english") -> "ENG"
                                product.imageKey.contains("maths") -> "MATH"
                                product.imageKey.contains("kids") -> "ABC"
                                product.imageKey.contains("gk") -> "GK"
                                else -> product.subCategory.take(if (isCompact) 4 else 8).uppercase()
                            },
                            color = BrightGold,
                            fontSize = if (isCompact) 8.sp else 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            maxLines = 1
                        )
                        if (!isCompact) {
                            Text(
                                text = product.subCategory,
                                color = PureWhite,
                                fontSize = 8.sp,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (product.pageCount > 0) {
                                Surface(color = BrightGold, shape = RoundedCornerShape(4.dp)) {
                                    Text(
                                        text = "${product.pageCount}p",
                                        color = ObsidianBlack,
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
