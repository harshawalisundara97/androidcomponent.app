package com.androidcomp.app.features.maps.customstyles2

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

/** 1. Animated Route Path Drawing — a dashed line progressively draws itself between two pins. */
@Composable
fun AnimatedRoutePathDemo(trigger: Int, onRedraw: () -> Unit) {
    val progress by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(1200, easing = LinearEasing),
        label = "routeProgress"
    )
    Column(Modifier.fillMaxWidth()) {
        Button(onClick = onRedraw) { Text("Redraw Route") }
        Box(
            Modifier
                .fillMaxWidth()
                .height(140.dp)
                .padding(top = 12.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFFE8F0FE))
        ) {
            key2(trigger) {
                val animatedProgress by animateFloatAsState(
                    targetValue = 1f,
                    animationSpec = tween(1200, easing = LinearEasing),
                    label = "routeDraw"
                )
                Canvas(Modifier.fillMaxWidth().height(140.dp)) {
                    val start = Offset(size.width * 0.15f, size.height * 0.75f)
                    val end = Offset(size.width * 0.85f, size.height * 0.2f)
                    val current = Offset(
                        start.x + (end.x - start.x) * animatedProgress,
                        start.y + (end.y - start.y) * animatedProgress
                    )
                    drawLine(Color(0xFF2563EB), start, current, strokeWidth = 6f, cap = StrokeCap.Round)
                    drawCircle(Color(0xFF16A34A), radius = 10f, center = start)
                    drawCircle(Color(0xFFEF4444), radius = 10f, center = end)
                }
            }
        }
    }
}

/** 2. Cluster Marker Expand on Tap — a single numbered cluster marker fans out into individual pins. */
@Composable
fun ClusterMarkerExpandDemo(expanded: Boolean, onToggle: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(20.dp)).background(Color(0xFFEFF6FF)),
        contentAlignment = Alignment.Center
    ) {
        if (!expanded) {
            Box(
                Modifier.size(48.dp).clip(CircleShape).background(Color(0xFF2563EB)).padding(0.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("6", color = Color.White, style = MaterialTheme.typography.titleMedium)
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                repeat(3) {
                    Icon(Icons.Outlined.LocationOn, contentDescription = null, tint = Color(0xFFEF4444), modifier = Modifier.size(28.dp))
                }
            }
        }
    }
    Button(onClick = onToggle, modifier = Modifier.padding(top = 10.dp)) {
        Text(if (expanded) "Collapse Cluster" else "Expand Cluster")
    }
}

/** 3. Bottom Sheet Place Detail Card — tapping a pin reveals a sliding place-detail card over the map. */
@Composable
fun PlaceDetailSheetDemo(visible: Boolean, onShow: () -> Unit, onDismiss: () -> Unit) {
    Column(Modifier.fillMaxWidth()) {
        Button(onClick = onShow) { Text("Tap Pin") }
        Box(
            Modifier.fillMaxWidth().height(160.dp).padding(top = 12.dp).clip(RoundedCornerShape(20.dp)).background(Color(0xFFE8F0FE))
        ) {
            androidx.compose.animation.AnimatedVisibility(
                visible = visible,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut(),
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                Surface(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp), color = Color.White) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text("Blue Bottle Coffee", style = MaterialTheme.typography.titleSmall)
                        Row(Modifier.padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Star, contentDescription = null, tint = Color(0xFFF59E0B), modifier = Modifier.size(16.dp))
                            Text(" 4.6 · 0.3 mi away", color = Color(0xFF6B7280), style = MaterialTheme.typography.bodySmall)
                        }
                        Button(onClick = onDismiss, modifier = Modifier.padding(top = 10.dp)) { Text("Close") }
                    }
                }
            }
        }
    }
}

/** 4. Pulsing User Location Marker — a "you are here" dot with a slow-breathing radius ring. */
@Composable
fun PulsingUserLocationDemo(active: Boolean, onToggle: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "userPulse")
    val pulse by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1600, easing = LinearEasing), RepeatMode.Restart),
        label = "userPulseRadius"
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(60.dp), contentAlignment = Alignment.Center) {
            if (active) {
                Box(Modifier.size((20 + pulse * 36).dp).clip(CircleShape).background(Color(0xFF2563EB).copy(alpha = (1f - pulse) * 0.35f)))
            }
            Box(Modifier.size(16.dp).clip(CircleShape).background(Color(0xFF2563EB)))
        }
        Button(onClick = onToggle, modifier = Modifier.padding(start = 12.dp)) {
            Text(if (active) "Stop Sharing" else "Share Location")
        }
    }
}

/** 5. Map Style Switcher Chips — a segmented chip row to switch between Light/Dark/Terrain map styles. */
@Composable
fun MapStyleSwitcherChipsDemo(selected: String, onSelect: (String) -> Unit) {
    val styles = listOf("Light", "Dark", "Terrain")
    Column(Modifier.fillMaxWidth()) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            styles.forEach { style ->
                FilterChip(
                    selected = selected == style,
                    onClick = { onSelect(style) },
                    label = { Text(style) },
                    leadingIcon = { Icon(Icons.Outlined.Map, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Color(0xFF2563EB), selectedLabelColor = Color.White)
                )
            }
        }
        Box(
            Modifier.fillMaxWidth().height(100.dp).padding(top = 12.dp).clip(RoundedCornerShape(16.dp)).background(
                when (selected) {
                    "Dark" -> Color(0xFF1F2937)
                    "Terrain" -> Color(0xFFD9E8D0)
                    else -> Color(0xFFE8F0FE)
                }
            )
        )
    }
}

@Composable
private fun key2(key: Any?, block: @Composable () -> Unit) {
    androidx.compose.runtime.key(key) { block() }
}
