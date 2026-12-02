package com.androidcomp.app.features.graphics.customstyles2

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

/** 1. Donut chart with legend, custom-drawn arcs. */
@Composable
fun DonutChartLegendDemo(slices: List<DonutSlice>) {
    val total = slices.sumOf { it.value.toDouble() }.toFloat().coerceAtLeast(1f)
    Row(verticalAlignment = Alignment.CenterVertically) {
        Canvas(Modifier.size(110.dp)) {
            var startAngle = -90f
            val strokeWidth = 26f
            slices.forEach { slice ->
                val sweep = (slice.value / total) * 360f
                drawArc(
                    color = Color(slice.color),
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(width = strokeWidth)
                )
                startAngle += sweep
            }
        }
        Column(Modifier.padding(start = 16.dp)) {
            slices.forEach { slice ->
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
                    Box(Modifier.size(10.dp).clip(RoundedCornerShape(50)).background(Color(slice.color)))
                    Text(
                        "${slice.label} ${slice.value.toInt()}%",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    }
}

/** 2. Animated bezier curve line chart. */
@Composable
fun AnimatedBezierChartDemo(points: List<Float>, onRandomize: () -> Unit) {
    val animatedProgress by animateFloatAsState(targetValue = 1f, animationSpec = tween(700), label = "bezier")
    Column {
        Canvas(Modifier.fillMaxWidth().height(100.dp)) {
            if (points.size < 2) return@Canvas
            val stepX = size.width / (points.size - 1)
            val maxVal = points.max().coerceAtLeast(1f)
            val path = Path()
            points.forEachIndexed { index, value ->
                val x = index * stepX
                val y = size.height - (value / maxVal) * size.height
                if (index == 0) path.moveTo(x, y) else {
                    val prevX = (index - 1) * stepX
                    val midX = (prevX + x) / 2
                    path.cubicTo(midX, path.getBounds().bottom, midX, y, x, y)
                }
            }
            drawPath(path, color = Color(0xFF1E88E5), style = Stroke(width = 5f))
        }
        Button(onClick = onRandomize, modifier = Modifier.padding(top = 8.dp)) { Text("Randomize Curve") }
    }
}

/** 3. Hand-drawn signature capture pad. */
@Composable
fun SignaturePadDemo(path: List<Pair<Float, Float>>, onAddPoint: (Float, Float) -> Unit, onClear: () -> Unit) {
    Column {
        Box(
            Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .pointerInput(Unit) {
                    detectDragGestures { change, _ ->
                        onAddPoint(change.position.x, change.position.y)
                    }
                }
        ) {
            Canvas(Modifier.fillMaxWidth().height(120.dp)) {
                if (path.size < 2) return@Canvas
                val drawn = Path()
                drawn.moveTo(path[0].first, path[0].second)
                path.drop(1).forEach { (x, y) -> drawn.lineTo(x, y) }
                drawPath(drawn, color = Color(0xFF37474F), style = Stroke(width = 4f))
            }
        }
        Button(onClick = onClear, modifier = Modifier.padding(top = 8.dp)) { Text("Clear Signature") }
    }
}

/** 4. Color gradient picker wheel. */
@Composable
fun GradientPickerWheelDemo(hue: Float, onHueChange: (Float) -> Unit) {
    Column {
        Canvas(Modifier.size(100.dp)) {
            val radius = size.minDimension / 2
            for (angle in 0 until 360 step 2) {
                val rad = Math.toRadians(angle.toDouble())
                val color = Color.hsv(angle.toFloat(), 1f, 1f)
                drawLine(
                    color = color,
                    start = center,
                    end = Offset(
                        center.x + (radius * cos(rad)).toFloat(),
                        center.y + (radius * sin(rad)).toFloat()
                    ),
                    strokeWidth = 4f
                )
            }
            val selectedRad = Math.toRadians((hue * 360).toDouble())
            drawCircle(
                color = Color.hsv(hue * 360, 1f, 1f),
                radius = 8f,
                center = Offset(
                    center.x + (radius * 0.7f * cos(selectedRad)).toFloat(),
                    center.y + (radius * 0.7f * sin(selectedRad)).toFloat()
                )
            )
        }
        Slider(value = hue, onValueChange = onHueChange, modifier = Modifier.padding(top = 8.dp))
    }
}

/** 5. Custom-drawn calendar heatmap (GitHub-style contribution grid). */
@Composable
fun CalendarHeatmapDemo(values: List<Int>, onRandomize: () -> Unit) {
    val colors = listOf(
        Color(0xFFEBEDF0), Color(0xFFC6E48B), Color(0xFF7BC96F), Color(0xFF239A3B), Color(0xFF196127)
    )
    Column {
        Column {
            values.chunked(7).forEach { week ->
                Row {
                    week.forEach { level ->
                        Box(
                            Modifier
                                .padding(1.dp)
                                .size(14.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(colors[level.coerceIn(0, colors.size - 1)])
                        )
                    }
                }
            }
        }
        Button(onClick = onRandomize, modifier = Modifier.padding(top = 8.dp)) { Text("Randomize Activity") }
    }
}
