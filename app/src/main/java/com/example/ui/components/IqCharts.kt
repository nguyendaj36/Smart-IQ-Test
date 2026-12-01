package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.TestAttemptEntity
import com.example.data.model.AppLanguage
import com.example.data.model.IqTopic
import com.example.ui.theme.MonoFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun IqScoreGauge(
    iqScore: Int,
    tierLabel: String,
    modifier: Modifier = Modifier
) {
    var animatedStart by remember { mutableStateOf(false) }
    LaunchedEffect(iqScore) { animatedStart = true }

    val normalized = ((iqScore - 70f) / 80f).coerceIn(0.05f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = if (animatedStart) normalized else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "iqGauge"
    )
    val animatedNumber = (70 + (iqScore - 70) * (animatedProgress / normalized.coerceAtLeast(0.01f))).roundToInt()

    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val trackColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)

    Box(
        modifier = modifier.size(width = 230.dp, height = 175.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(14.dp)) {
            val strokeW = 16.dp.toPx()
            val arcSize = Size(size.width, size.width)
            val topLeft = Offset(0f, 6.dp.toPx())

            // Background track arc (220 degrees)
            drawArc(
                color = trackColor,
                startAngle = 160f,
                sweepAngle = 220f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
            // Gradient progress arc
            drawArc(
                brush = Brush.sweepGradient(
                    colors = listOf(primary, tertiary, secondary, primary)
                ),
                startAngle = 160f,
                sweepAngle = 220f * animatedProgress,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeW, cap = StrokeCap.Round)
            )
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 26.dp)
        ) {
            Text(
                text = "IQ",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = animatedNumber.toString(),
                fontFamily = MonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 48.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = tierLabel,
                style = MaterialTheme.typography.labelLarge,
                color = primary
            )
        }
    }
}

@Composable
fun IqTrendLineChart(
    attempts: List<TestAttemptEntity>,
    modifier: Modifier = Modifier
) {
    val chronological = remember(attempts) { attempts.take(12).reversed() }
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)

    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .padding(horizontal = 8.dp, vertical = 12.dp)
        ) {
            if (chronological.isEmpty()) return@Canvas

            val minIq = 70f
            val maxIq = 150f
            val chartW = size.width
            val chartH = size.height

            // Horizontal reference lines (80, 100, 120, 140)
            listOf(80f, 100f, 120f, 140f).forEach { refIq ->
                val y = chartH * (1f - (refIq - minIq) / (maxIq - minIq))
                drawLine(
                    color = gridColor,
                    start = Offset(0f, y),
                    end = Offset(chartW, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            val points = chronological.mapIndexed { idx, attempt ->
                val x = if (chronological.size == 1) {
                    chartW / 2f
                } else {
                    chartW * (idx.toFloat() / (chronological.size - 1).toFloat())
                }
                val normY = ((attempt.iqScore - minIq) / (maxIq - minIq)).coerceIn(0f, 1f)
                val y = chartH * (1f - normY)
                Offset(x, y)
            }

            if (points.size >= 2) {
                val fillPath = Path().apply {
                    moveTo(points.first().x, chartH)
                    points.forEach { lineTo(it.x, it.y) }
                    lineTo(points.last().x, chartH)
                    close()
                }
                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(primary.copy(alpha = 0.28f), Color.Transparent)
                    )
                )

                val linePath = Path().apply {
                    moveTo(points.first().x, points.first().y)
                    for (i in 1 until points.size) {
                        val prev = points[i - 1]
                        val curr = points[i]
                        val midX = (prev.x + curr.x) / 2f
                        cubicTo(midX, prev.y, midX, curr.y, curr.x, curr.y)
                    }
                }
                drawPath(
                    path = linePath,
                    color = primary,
                    style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
                )
            }

            points.forEachIndexed { idx, pt ->
                val isLast = idx == points.lastIndex
                drawCircle(
                    color = if (isLast) secondary else primary,
                    radius = if (isLast) 6.dp.toPx() else 4.5.dp.toPx(),
                    center = pt
                )
                drawCircle(
                    color = Color.White,
                    radius = if (isLast) 2.5.dp.toPx() else 2.dp.toPx(),
                    center = pt
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "IQ 70–150",
                style = MaterialTheme.typography.labelSmall,
                color = onSurfaceVariant
            )
            if (chronological.isNotEmpty()) {
                Text(
                    text = "Min ${chronological.minOf { it.iqScore }} • Max ${chronological.maxOf { it.iqScore }}",
                    style = MaterialTheme.typography.labelSmall,
                    color = primary
                )
            }
        }
    }
}

@Composable
fun CognitiveRadarChart(
    topicAccuracies: Map<IqTopic, Float>, // 0f..1f
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val topics = IqTopic.entries
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val gridColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.30f)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Canvas(
            modifier = Modifier
                .size(210.dp)
                .padding(14.dp)
        ) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val maxR = min(size.width, size.height) * 0.45f
            val n = topics.size

            // 4 concentric hexagonal web rings
            for (level in 1..4) {
                val r = maxR * (level / 4f)
                val ring = Path()
                for (i in 0 until n) {
                    val angle = -PI / 2.0 + (2.0 * PI * i / n)
                    val x = cx + (r * cos(angle)).toFloat()
                    val y = cy + (r * sin(angle)).toFloat()
                    if (i == 0) ring.moveTo(x, y) else ring.lineTo(x, y)
                }
                ring.close()
                drawPath(ring, color = gridColor, style = Stroke(width = 1.dp.toPx()))
            }

            // Spokes
            for (i in 0 until n) {
                val angle = -PI / 2.0 + (2.0 * PI * i / n)
                drawLine(
                    color = gridColor,
                    start = Offset(cx, cy),
                    end = Offset(cx + (maxR * cos(angle)).toFloat(), cy + (maxR * sin(angle)).toFloat()),
                    strokeWidth = 1.dp.toPx()
                )
            }

            // User data polygon
            val dataPath = Path()
            val vertices = mutableListOf<Offset>()
            for (i in 0 until n) {
                val value = (topicAccuracies[topics[i]] ?: 0f).coerceIn(0.08f, 1f)
                val angle = -PI / 2.0 + (2.0 * PI * i / n)
                val x = cx + (maxR * value * cos(angle)).toFloat()
                val y = cy + (maxR * value * sin(angle)).toFloat()
                val pt = Offset(x, y)
                vertices.add(pt)
                if (i == 0) dataPath.moveTo(x, y) else dataPath.lineTo(x, y)
            }
            dataPath.close()
            drawPath(dataPath, color = primary.copy(alpha = 0.25f))
            drawPath(dataPath, color = primary, style = Stroke(width = 2.6.dp.toPx()))

            vertices.forEachIndexed { idx, pt ->
                drawCircle(
                    color = topics[idx].accentColor,
                    radius = 4.5.dp.toPx(),
                    center = pt
                )
                drawCircle(
                    color = secondary.copy(alpha = 0.35f),
                    radius = 7.dp.toPx(),
                    center = pt,
                    style = Stroke(width = 1.dp.toPx())
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        // Compact 2-column legend with exact accuracy percentages
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            topics.chunked(2).forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    pair.forEach { topic ->
                        val pct = ((topicAccuracies[topic] ?: 0f) * 100f).roundToInt()
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Canvas(modifier = Modifier.size(9.dp)) {
                                    drawCircle(color = topic.accentColor)
                                }
                                Text(
                                    text = "  ${topic.label(language)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = "$pct%",
                                style = MaterialTheme.typography.labelSmall,
                                color = topic.accentColor
                            )
                        }
                    }
                }
            }
        }
    }
}
