package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MonoFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Resolution-independent Jetpack Compose vector renderer for sharp spatial,
 * matrix, geometric, and numerical IQ puzzles.
 */
@Composable
fun IqVisualDiagram(
    visualSpec: String,
    modifier: Modifier = Modifier
) {
    val surfaceColor = MaterialTheme.colorScheme.surfaceContainer
    val borderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val onSurface = MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(surfaceColor)
            .border(1.dp, borderColor, RoundedCornerShape(18.dp))
            .padding(14.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            visualSpec.startsWith("MATRIX_SHAPES:") -> {
                val rule = visualSpec.removePrefix("MATRIX_SHAPES:")
                RavenMatrix3x3(
                    rule = rule,
                    primary = primary,
                    secondary = secondary,
                    onSurface = onSurface,
                    cellBg = MaterialTheme.colorScheme.surface
                )
            }
            visualSpec.startsWith("SEQ_ROTATE:") -> {
                val angles = visualSpec.removePrefix("SEQ_ROTATE:")
                    .split(",").mapNotNull { it.trim().toFloatOrNull() }
                RotationSequenceDiagram(angles, primary, secondary, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("SEQ_POLYGONS:") -> {
                val sides = visualSpec.removePrefix("SEQ_POLYGONS:")
                    .split(",").mapNotNull { it.trim().toIntOrNull() }
                PolygonSequenceDiagram(sides, primary, secondary, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("GRID_DOT_MOVE:") -> {
                val positions = visualSpec.removePrefix("GRID_DOT_MOVE:")
                    .split(",").mapNotNull { it.trim().toIntOrNull() }
                GridDotSequenceDiagram(positions, primary, secondary, onSurface, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("PYRAMID_NUM:") -> {
                val values = visualSpec.removePrefix("PYRAMID_NUM:").split(",")
                NumberPyramidDiagram(values, primary, secondary, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("CLOCK_ANGLES:") -> {
                val times = visualSpec.removePrefix("CLOCK_ANGLES:").split(",")
                ClockSequenceDiagram(times, primary, secondary, onSurface, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("FRACTION_WHEEL:") -> {
                val fracs = visualSpec.removePrefix("FRACTION_WHEEL:").split(",")
                FractionWheelDiagram(fracs, primary, secondary, onSurface, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("CUBE_NET:") -> {
                CubeNetDiagram(primary, secondary, onSurface, MaterialTheme.colorScheme.surface)
            }
            visualSpec.startsWith("MIRROR_SHAPE:") -> {
                MirrorReflectionDiagram(primary, secondary, onSurface, MaterialTheme.colorScheme.surface)
            }
            else -> {
                Text(
                    text = visualSpec,
                    style = MaterialTheme.typography.bodyMedium,
                    color = onSurface
                )
            }
        }
    }
}

@Composable
private fun RavenMatrix3x3(
    rule: String,
    primary: Color,
    secondary: Color,
    onSurface: Color,
    cellBg: Color
) {
    Column(
        modifier = Modifier.widthIn(max = 264.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        for (row in 0..2) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (col in 0..2) {
                    val isQuestionMark = (row == 2 && col == 2)
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isQuestionMark) secondary.copy(alpha = 0.16f) else cellBg)
                            .border(
                                width = if (isQuestionMark) 2.dp else 1.dp,
                                color = if (isQuestionMark) secondary else onSurface.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isQuestionMark) {
                            Text(
                                text = "?",
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp,
                                color = secondary
                            )
                        } else {
                            Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                                drawMatrixCell(rule, row, col, primary, secondary, onSurface)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawMatrixCell(
    rule: String,
    row: Int,
    col: Int,
    primary: Color,
    secondary: Color,
    onSurface: Color
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = min(size.width, size.height) * 0.38f

    when (rule) {
        "LATIN_SQUARE" -> {
            // 0 = Circle, 1 = Square, 2 = Triangle -> missing (2,2) = Square (1)
            val shapeId = (row + col) % 3
            val color = when (shapeId) {
                0 -> primary
                1 -> secondary
                else -> onSurface
            }
            drawBasicShape(shapeId, cx, cy, r, color, fillMode = 2)
        }
        "LATIN_REV" -> {
            // Row 0: Sq, Tri, Cir | Row 1: Tri, Cir, Sq | Row 2: Cir, Sq, ? (Tri=2)
            val shapeId = (row + col + 1) % 3
            val color = when (shapeId) {
                0 -> primary
                1 -> secondary
                else -> onSurface
            }
            drawBasicShape(shapeId, cx, cy, r, color, fillMode = 2)
        }
        "COUNT_ADD" -> {
            // Row 0: 1, 2, 3 | Row 1: 2, 3, 5 | Row 2: 3, 4, ? (7)
            val count = when {
                row == 0 && col == 0 -> 1
                row == 0 && col == 1 -> 2
                row == 0 && col == 2 -> 3
                row == 1 && col == 0 -> 2
                row == 1 && col == 1 -> 3
                row == 1 && col == 2 -> 5
                row == 2 && col == 0 -> 3
                else -> 4
            }
            drawDotCluster(count, primary)
        }
        "COUNT_SUB" -> {
            // Col 1 - Col 2 = Col 3 | Row 0: 5, 2, 3 | Row 1: 5, 1, 4 | Row 2: 4, 2, ? (2)
            val count = when {
                row == 0 && col == 0 -> 5
                row == 0 && col == 1 -> 2
                row == 0 && col == 2 -> 3
                row == 1 && col == 0 -> 5
                row == 1 && col == 1 -> 1
                row == 1 && col == 2 -> 4
                row == 2 && col == 0 -> 4
                else -> 2
            }
            drawDotCluster(count, secondary)
        }
        "FILL_CYCLE" -> {
            // Row 0: Circle, Row 1: Square, Row 2: Triangle; Col 0: Outline, Col 1: Half, Col 2: Solid
            drawBasicShape(shapeId = row, cx = cx, cy = cy, r = r, color = primary, fillMode = col)
        }
        "FILL_CYCLE_REV" -> {
            // Row 0: Triangle, Row 1: Circle, Row 2: Square; Col 0: Solid, Col 1: Half, Col 2: Outline
            val shapeId = (row + 2) % 3
            drawBasicShape(shapeId = shapeId, cx = cx, cy = cy, r = r, color = secondary, fillMode = 2 - col)
        }
        "ROTATE_CW" -> {
            val angle = ((row + col) * 90f) % 360f
            drawBoldArrow(angle, primary)
        }
        "ROTATE_CCW" -> {
            // -90 deg per step: Row 0: 0, 270, 180 | Row 1: 270, 180, 90 | Row 2: 180, 90, ? (0=Up)
            val angle = (360f - ((row + col) * 90f) % 360f) % 360f
            drawBoldArrow(angle, secondary)
        }
        "NESTED_SCALE" -> {
            val rings = row + col + 1
            val maxR = min(size.width, size.height) * 0.44f
            for (i in 1..rings) {
                val radius = maxR * (i.toFloat() / rings.toFloat())
                drawCircle(
                    color = if (i % 2 == 0) secondary else primary,
                    radius = radius,
                    center = Offset(cx, cy),
                    style = Stroke(width = 2.6.dp.toPx())
                )
            }
        }
        "XOR_GRID", "OR_GRID", "AND_GRID" -> {
            val masks = when (rule) {
                "OR_GRID" -> arrayOf(
                    intArrayOf(0b0001, 0b0010, 0b0011), // TL OR TR = Top 2
                    intArrayOf(0b0100, 0b1000, 0b1100), // BL OR BR = Bottom 2
                    intArrayOf(0b0001, 0b1000, 0b1001)  // TL OR BR = Main diagonal
                )
                "AND_GRID" -> arrayOf(
                    intArrayOf(0b0011, 0b0101, 0b0001), // (TL,TR) AND (TL,BL) = TL
                    intArrayOf(0b1100, 0b1010, 0b1000), // (BL,BR) AND (TR,BR) = BR
                    intArrayOf(0b0111, 0b1110, 0b0110)  // (TL,TR,BL) AND (TR,BL,BR) = TR+BL (anti-diag)
                )
                else -> arrayOf(
                    intArrayOf(0b0011, 0b0101, 0b0110),
                    intArrayOf(0b1100, 0b0110, 0b1010),
                    intArrayOf(0b1001, 0b0011, 0b1010)
                )
            }
            val mask = masks[row][col]
            val halfW = size.width / 2f
            val halfH = size.height / 2f
            val pad = 3.dp.toPx()
            val cells = listOf(
                Offset(0f, 0f),
                Offset(halfW, 0f),
                Offset(0f, halfH),
                Offset(halfW, halfH)
            )
            cells.forEachIndexed { idx, offset ->
                val filled = ((mask shr idx) and 1) == 1
                drawRoundRect(
                    color = if (filled) primary else onSurface.copy(alpha = 0.12f),
                    topLeft = Offset(offset.x + pad, offset.y + pad),
                    size = Size(halfW - pad * 2, halfH - pad * 2),
                    cornerRadius = CornerRadius(4.dp.toPx())
                )
            }
        }
    }
}

private fun DrawScope.drawBasicShape(
    shapeId: Int,
    cx: Float,
    cy: Float,
    r: Float,
    color: Color,
    fillMode: Int // 0 = outline, 1 = half, 2 = solid
) {
    val stroke = Stroke(width = 3.dp.toPx(), join = StrokeJoin.Round)
    when (shapeId) {
        0 -> { // Circle
            if (fillMode == 2) {
                drawCircle(color = color, radius = r, center = Offset(cx, cy))
            } else {
                if (fillMode == 1) {
                    drawArc(
                        color = color,
                        startAngle = 90f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(cx - r, cy - r),
                        size = Size(r * 2, r * 2)
                    )
                }
                drawCircle(color = color, radius = r, center = Offset(cx, cy), style = stroke)
            }
        }
        1 -> { // Square
            val topLeft = Offset(cx - r, cy - r)
            val rectSize = Size(r * 2, r * 2)
            if (fillMode == 2) {
                drawRoundRect(color = color, topLeft = topLeft, size = rectSize, cornerRadius = CornerRadius(5.dp.toPx()))
            } else {
                if (fillMode == 1) {
                    drawRect(color = color, topLeft = topLeft, size = Size(r, r * 2))
                }
                drawRoundRect(color = color, topLeft = topLeft, size = rectSize, cornerRadius = CornerRadius(5.dp.toPx()), style = stroke)
            }
        }
        else -> { // Triangle
            val fullPath = Path().apply {
                moveTo(cx, cy - r)
                lineTo(cx + r, cy + r * 0.88f)
                lineTo(cx - r, cy + r * 0.88f)
                close()
            }
            if (fillMode == 2) {
                drawPath(fullPath, color = color)
            } else {
                if (fillMode == 1) {
                    val halfPath = Path().apply {
                        moveTo(cx, cy - r)
                        lineTo(cx, cy + r * 0.88f)
                        lineTo(cx - r, cy + r * 0.88f)
                        close()
                    }
                    drawPath(halfPath, color = color)
                }
                drawPath(fullPath, color = color, style = stroke)
            }
        }
    }
}

private fun DrawScope.drawDotCluster(count: Int, color: Color) {
    val w = size.width
    val h = size.height
    val dotR = min(w, h) * 0.11f
    val coords: List<Offset> = when (count) {
        1 -> listOf(Offset(w * 0.5f, h * 0.5f))
        2 -> listOf(Offset(w * 0.3f, h * 0.5f), Offset(w * 0.7f, h * 0.5f))
        3 -> listOf(Offset(w * 0.5f, h * 0.25f), Offset(w * 0.28f, h * 0.72f), Offset(w * 0.72f, h * 0.72f))
        4 -> listOf(
            Offset(w * 0.3f, h * 0.3f), Offset(w * 0.7f, h * 0.3f),
            Offset(w * 0.3f, h * 0.7f), Offset(w * 0.7f, h * 0.7f)
        )
        else -> listOf(
            Offset(w * 0.28f, h * 0.28f), Offset(w * 0.72f, h * 0.28f),
            Offset(w * 0.5f, h * 0.5f),
            Offset(w * 0.28f, h * 0.72f), Offset(w * 0.72f, h * 0.72f)
        )
    }
    coords.forEach { pt -> drawCircle(color = color, radius = dotR, center = pt) }
}

private fun DrawScope.drawBoldArrow(angleDeg: Float, color: Color) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val r = min(size.width, size.height) * 0.36f
    rotate(degrees = angleDeg, pivot = Offset(cx, cy)) {
        drawLine(
            color = color,
            start = Offset(cx, cy + r),
            end = Offset(cx, cy - r * 0.6f),
            strokeWidth = 4.dp.toPx(),
            cap = StrokeCap.Round
        )
        val head = Path().apply {
            moveTo(cx, cy - r)
            lineTo(cx + r * 0.58f, cy - r * 0.15f)
            lineTo(cx - r * 0.58f, cy - r * 0.15f)
            close()
        }
        drawPath(head, color = color)
    }
}

@Composable
private fun RotationSequenceDiagram(
    angles: List<Float>,
    primary: Color,
    secondary: Color,
    tileBg: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        angles.forEach { angle ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tileBg)
                    .border(1.dp, primary.copy(alpha = 0.28f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    drawCircle(
                        color = primary.copy(alpha = 0.12f),
                        radius = min(size.width, size.height) * 0.45f,
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                    drawBoldArrow(angle, primary)
                }
            }
        }
        QuestionTile(secondary = secondary, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun PolygonSequenceDiagram(
    sidesList: List<Int>,
    primary: Color,
    secondary: Color,
    tileBg: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        sidesList.forEach { sides ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tileBg)
                    .border(1.dp, primary.copy(alpha = 0.28f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(10.dp)) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val r = min(size.width, size.height) * 0.42f
                    val path = Path()
                    for (i in 0 until sides) {
                        val theta = -PI / 2.0 + (2.0 * PI * i / sides)
                        val x = cx + (r * cos(theta)).toFloat()
                        val y = cy + (r * sin(theta)).toFloat()
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()
                    drawPath(path, color = primary.copy(alpha = 0.20f))
                    drawPath(path, color = primary, style = Stroke(width = 2.6.dp.toPx(), join = StrokeJoin.Round))
                }
            }
        }
        QuestionTile(secondary = secondary, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun GridDotSequenceDiagram(
    positions: List<Int>,
    primary: Color,
    secondary: Color,
    onSurface: Color,
    tileBg: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        positions.forEach { pos ->
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tileBg)
                    .border(1.dp, onSurface.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val stepX = size.width / 3f
                    val stepY = size.height / 3f
                    for (i in 1..2) {
                        drawLine(
                            color = onSurface.copy(alpha = 0.25f),
                            start = Offset(stepX * i, 0f),
                            end = Offset(stepX * i, size.height),
                            strokeWidth = 1.dp.toPx()
                        )
                        drawLine(
                            color = onSurface.copy(alpha = 0.25f),
                            start = Offset(0f, stepY * i),
                            end = Offset(size.width, stepY * i),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                    val r = pos / 3
                    val c = pos % 3
                    drawCircle(
                        color = primary,
                        radius = min(stepX, stepY) * 0.34f,
                        center = Offset(c * stepX + stepX / 2f, r * stepY + stepY / 2f)
                    )
                }
            }
        }
        QuestionTile(secondary = secondary, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun NumberPyramidDiagram(
    values: List<String>,
    primary: Color,
    secondary: Color,
    tileBg: Color
) {
    // Expects 6 values: [top, r2a, r2b, r3a, r3b, r3c]
    val v = values + List((6 - values.size).coerceAtLeast(0)) { "" }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PyramidCell(v[0], isHighlight = v[0] == "?", primary = primary, secondary = secondary, bg = tileBg)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PyramidCell(v[1], isHighlight = false, primary = primary, secondary = secondary, bg = tileBg)
            PyramidCell(v[2], isHighlight = false, primary = primary, secondary = secondary, bg = tileBg)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PyramidCell(v[3], isHighlight = false, primary = primary, secondary = secondary, bg = tileBg)
            PyramidCell(v[4], isHighlight = false, primary = primary, secondary = secondary, bg = tileBg)
            PyramidCell(v[5], isHighlight = false, primary = primary, secondary = secondary, bg = tileBg)
        }
    }
}

@Composable
private fun PyramidCell(
    text: String,
    isHighlight: Boolean,
    primary: Color,
    secondary: Color,
    bg: Color
) {
    Box(
        modifier = Modifier
            .size(width = 72.dp, height = 46.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (isHighlight) secondary.copy(alpha = 0.18f) else bg)
            .border(
                width = if (isHighlight) 2.dp else 1.2.dp,
                color = if (isHighlight) secondary else primary.copy(alpha = 0.4f),
                shape = RoundedCornerShape(10.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontFamily = MonoFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = if (isHighlight) secondary else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ClockSequenceDiagram(
    times: List<String>,
    primary: Color,
    secondary: Color,
    onSurface: Color,
    tileBg: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        times.forEach { t ->
            val parts = t.split(":")
            val hour = parts.getOrNull(0)?.toIntOrNull() ?: 12
            val minute = parts.getOrNull(1)?.toIntOrNull() ?: 0
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(tileBg)
                        .border(1.dp, onSurface.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                        val cx = size.width / 2f
                        val cy = size.height / 2f
                        val r = min(size.width, size.height) * 0.45f
                        drawCircle(
                            color = onSurface.copy(alpha = 0.35f),
                            radius = r,
                            center = Offset(cx, cy),
                            style = Stroke(width = 2.dp.toPx())
                        )
                        // 12 tick marks
                        for (i in 0 until 12) {
                            val rad = (i * 30.0 - 90.0) * PI / 180.0
                            val start = Offset(cx + (r * 0.84f * cos(rad)).toFloat(), cy + (r * 0.84f * sin(rad)).toFloat())
                            val end = Offset(cx + (r * cos(rad)).toFloat(), cy + (r * sin(rad)).toFloat())
                            drawLine(onSurface.copy(alpha = 0.45f), start, end, strokeWidth = 1.4.dp.toPx())
                        }
                        // Hour hand
                        val hourAngle = (((hour % 12) + minute / 60f) * 30f - 90f) * PI / 180.0
                        drawLine(
                            color = onSurface,
                            start = Offset(cx, cy),
                            end = Offset(cx + (r * 0.52f * cos(hourAngle)).toFloat(), cy + (r * 0.52f * sin(hourAngle)).toFloat()),
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        // Minute hand
                        val minAngle = (minute * 6f - 90f) * PI / 180.0
                        drawLine(
                            color = primary,
                            start = Offset(cx, cy),
                            end = Offset(cx + (r * 0.76f * cos(minAngle)).toFloat(), cy + (r * 0.76f * sin(minAngle)).toFloat()),
                            strokeWidth = 2.2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawCircle(color = secondary, radius = 3.dp.toPx(), center = Offset(cx, cy))
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = t,
                    fontFamily = MonoFontFamily,
                    fontSize = 11.sp,
                    color = onSurface.copy(alpha = 0.75f)
                )
            }
        }
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            QuestionTile(secondary = secondary, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(4.dp))
            Text(
                text = "?:??",
                fontFamily = MonoFontFamily,
                fontSize = 11.sp,
                color = secondary
            )
        }
    }
}

@Composable
private fun FractionWheelDiagram(
    fractions: List<String>,
    primary: Color,
    secondary: Color,
    onSurface: Color,
    tileBg: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        fractions.forEach { frac ->
            val parts = frac.split("/")
            val num = parts.getOrNull(0)?.toIntOrNull() ?: 1
            val den = (parts.getOrNull(1)?.toIntOrNull() ?: 8).coerceAtLeast(1)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tileBg)
                    .border(1.dp, onSurface.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val r = min(size.width, size.height) * 0.44f
                    val sliceAngle = 360f / den
                    drawArc(
                        color = primary.copy(alpha = 0.85f),
                        startAngle = -90f,
                        sweepAngle = num * sliceAngle,
                        useCenter = true,
                        topLeft = Offset(cx - r, cy - r),
                        size = Size(r * 2, r * 2)
                    )
                    for (i in 0 until den) {
                        val rad = (i * sliceAngle - 90f) * PI / 180.0
                        drawLine(
                            color = onSurface.copy(alpha = 0.45f),
                            start = Offset(cx, cy),
                            end = Offset(cx + (r * cos(rad)).toFloat(), cy + (r * sin(rad)).toFloat()),
                            strokeWidth = 1.2.dp.toPx()
                        )
                    }
                    drawCircle(
                        color = onSurface.copy(alpha = 0.65f),
                        radius = r,
                        center = Offset(cx, cy),
                        style = Stroke(width = 2.dp.toPx())
                    )
                }
            }
        }
        QuestionTile(secondary = secondary, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun CubeNetDiagram(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    tileBg: Color
) {
    // Classic unfolded cross net:
    //      [1]
    //  [2] [3] [4]
    //      [5]
    //      [6]
    val grid = listOf(
        listOf(null, "1", null),
        listOf("2", "3", "4"),
        listOf(null, "5", null),
        listOf(null, "6", null)
    )
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        grid.forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                row.forEach { label ->
                    if (label == null) {
                        Spacer(Modifier.size(44.dp))
                    } else {
                        val isTarget = label == "2"
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isTarget) secondary.copy(alpha = 0.22f) else tileBg)
                                .border(
                                    width = if (isTarget) 2.dp else 1.2.dp,
                                    color = if (isTarget) secondary else primary.copy(alpha = 0.55f),
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                fontFamily = MonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = if (isTarget) secondary else onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MirrorReflectionDiagram(
    primary: Color,
    secondary: Color,
    onSurface: Color,
    tileBg: Color
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(128.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(tileBg)
            .border(1.dp, onSurface.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val midX = size.width / 2f
            // Vertical dashed mirror axis
            drawLine(
                color = secondary,
                start = Offset(midX, 4.dp.toPx()),
                end = Offset(midX, size.height - 4.dp.toPx()),
                strokeWidth = 2.5.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
            )
            // Left F-flag shape
            val leftCenter = midX * 0.5f
            val h = size.height * 0.68f
            val topY = (size.height - h) / 2f
            val stemX = leftCenter - 18.dp.toPx()
            val strokeW = 7.dp.toPx()
            // Vertical stem
            drawLine(primary, Offset(stemX, topY), Offset(stemX, topY + h), strokeWidth = strokeW, cap = StrokeCap.Round)
            // Top arm pointing right
            drawLine(primary, Offset(stemX, topY), Offset(stemX + 42.dp.toPx(), topY), strokeWidth = strokeW, cap = StrokeCap.Round)
            // Mid arm pointing right
            drawLine(primary, Offset(stemX, topY + h * 0.45f), Offset(stemX + 28.dp.toPx(), topY + h * 0.45f), strokeWidth = strokeW, cap = StrokeCap.Round)
            // Small amber dot on top arm tip
            drawCircle(secondary, radius = 5.dp.toPx(), center = Offset(stemX + 42.dp.toPx(), topY))
        }
        Box(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 36.dp)
                .size(52.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(secondary.copy(alpha = 0.16f))
                .border(1.8.dp, secondary, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "?",
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp,
                color = secondary,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun QuestionTile(secondary: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(secondary.copy(alpha = 0.16f))
            .border(2.dp, secondary, RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "?",
            fontFamily = MonoFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp,
            color = secondary
        )
    }
}
