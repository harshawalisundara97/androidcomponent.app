package com.androidcomp.app.features.progress.customstyles2

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

/** 1. Multi-color Gradient Ring */
@Composable
fun GradientRingProgressDemo(percent: Int, onAdvance: () -> Unit) {
    val animatedPercent by animateIntAsState(percent, label = "gradientPercent")
    val sweep by animateFloatAsState(percent / 100f, label = "gradientSweep")
    val brushColors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.primary
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(120.dp)) {
            Canvas(Modifier.size(120.dp)) {
                val stroke = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                drawArc(
                    color = Color.LightGray.copy(alpha = 0.3f),
                    startAngle = -90f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = stroke
                )
                drawArc(
                    brush = Brush.sweepGradient(brushColors),
                    startAngle = -90f,
                    sweepAngle = 360f * sweep,
                    useCenter = false,
                    style = stroke
                )
            }
            Text("$animatedPercent%", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onAdvance) { Text("Advance") }
    }
}

/** 2. Milestone / Checkpoint Progress Bar */
@Composable
fun MilestoneProgressBarDemo(step: Int, onAdvance: () -> Unit) {
    val milestones = listOf("Ordered", "Packed", "Shipped", "Delivered")
    val animatedFraction by animateFloatAsState(step / (milestones.size - 1).toFloat(), label = "milestoneFraction")

    Column {
        Box(Modifier.fillMaxWidth().height(6.dp)) {
            Canvas(Modifier.fillMaxWidth().height(6.dp)) {
                drawLine(
                    color = Color.LightGray.copy(alpha = 0.4f),
                    start = Offset(0f, size.height / 2f),
                    end = Offset(size.width, size.height / 2f),
                    strokeWidth = size.height,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Color(0xFF2E7D32),
                    start = Offset(0f, size.height / 2f),
                    end = Offset(size.width * animatedFraction, size.height / 2f),
                    strokeWidth = size.height,
                    cap = StrokeCap.Round
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            milestones.forEachIndexed { index, label ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Surface(
                        shape = CircleShape,
                        color = if (index <= step) Color(0xFF2E7D32) else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (index <= step) {
                                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                            } else {
                                Icon(Icons.Outlined.Flag, contentDescription = null, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                    Text(label, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onAdvance) { Text("Next milestone") }
    }
}

/** 3. Download-style Progress with Speed/ETA */
@Composable
fun DownloadProgressDemo(percent: Int, running: Boolean, onToggle: () -> Unit) {
    val animatedFraction by animateFloatAsState(percent / 100f, label = "downloadFraction")
    val etaSeconds = if (running) ((100 - percent) / 7) * 1 else 0

    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row {
                Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("app-release.apk", style = MaterialTheme.typography.bodyMedium)
            }
            Text("$percent%", style = MaterialTheme.typography.bodyMedium)
        }
        Spacer(Modifier.height(6.dp))
        Box(Modifier.fillMaxWidth().height(8.dp)) {
            Canvas(Modifier.fillMaxWidth().height(8.dp)) {
                drawLine(
                    color = Color.LightGray.copy(alpha = 0.35f),
                    start = Offset(0f, size.height / 2f),
                    end = Offset(size.width, size.height / 2f),
                    strokeWidth = size.height,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Color(0xFF1565C0),
                    start = Offset(0f, size.height / 2f),
                    end = Offset(size.width * animatedFraction, size.height / 2f),
                    strokeWidth = size.height,
                    cap = StrokeCap.Round
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(
            if (running) "2.4 MB/s · ETA ${etaSeconds}s" else if (percent >= 100) "Complete" else "Paused",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onToggle) { Text(if (running) "Cancel" else "Start download") }
    }
}

/** 4. Radial Dots-Orbit Loader */
@Composable
fun DotsOrbitLoaderDemo(running: Boolean, onToggle: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "orbit")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing)),
        label = "orbitAngle"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(80.dp)) {
            val dotCount = 8
            repeat(dotCount) { index ->
                val dotAngle = if (running) angle + (index * 360f / dotCount) else index * 360f / dotCount
                val radians = Math.toRadians(dotAngle.toDouble())
                val radius = 30.dp
                val alpha = 0.3f + 0.7f * (index.toFloat() / dotCount)
                Box(
                    Modifier
                        .size(10.dp)
                        .then(
                            Modifier.offset2(
                                x = (radius.value * cos(radians)).dp,
                                y = (radius.value * sin(radians)).dp
                            )
                        )
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary.copy(alpha = alpha),
                        modifier = Modifier.size(10.dp)
                    ) {}
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = onToggle) { Text(if (running) "Pause" else "Resume") }
    }
}

private fun Modifier.offset2(x: androidx.compose.ui.unit.Dp, y: androidx.compose.ui.unit.Dp): Modifier =
    this.then(Modifier.absoluteOffset(x = x, y = y))

/** 5. Animated Percentage Counter Card */
@Composable
fun AnimatedCounterCardDemo(percent: Int, onBump: () -> Unit) {
    val animatedPercent by animateIntAsState(percent, animationSpec = tween(600), label = "counterPercent")

    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.width(180.dp).height(120.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(16.dp))
            Text(
                "$animatedPercent%",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Profile complete",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onBump) { Text("Add info") }
        }
    }
}
