package com.androidcomp.app.features.networking.customstyles2

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** 1. API Request/Response Timeline Log — appends a new request/response line each tap, newest on top. */
@Composable
fun ApiTimelineLogDemo(logs: List<String>, onAppend: () -> Unit) {
    Column(Modifier.fillMaxWidth()) {
        Button(onClick = onAppend) { Text("Simulate Request") }
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFF0F172A),
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp).animateContentSize()
        ) {
            Column(Modifier.padding(14.dp)) {
                logs.asReversed().forEach { line ->
                    val isError = line.contains("ERR")
                    Text(
                        line,
                        color = if (isError) Color(0xFFF87171) else Color(0xFF6EE7B7),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }
    }
}

/** 2. WebSocket Live Connection Pulse — a status dot with expanding concentric rings while connected. */
@Composable
fun WebSocketPulseDemo(connected: Boolean, onToggle: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "wsPulse")
    val pulse by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1400, easing = LinearEasing), RepeatMode.Restart),
        label = "pulseRadius"
    )
    val dotColor by animateColorAsState(if (connected) Color(0xFF22C55E) else Color(0xFF9CA3AF), label = "dotColor")

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(48.dp), contentAlignment = Alignment.Center) {
            if (connected) {
                Box(
                    Modifier
                        .size((16 + pulse * 32).dp)
                        .clip(CircleShape)
                        .background(dotColor.copy(alpha = (1f - pulse) * 0.4f))
                )
            }
            Box(Modifier.size(14.dp).clip(CircleShape).background(dotColor))
        }
        Column(Modifier.padding(start = 12.dp)) {
            Text(if (connected) "Connected" else "Disconnected", style = MaterialTheme.typography.bodyMedium)
            Text("wss://api.example.com/live", color = Color(0xFF6B7280), style = MaterialTheme.typography.bodySmall)
        }
        Button(onClick = onToggle, modifier = Modifier.padding(start = 16.dp)) {
            Text(if (connected) "Disconnect" else "Connect")
        }
    }
}

/** 3. Offline Queue Sync Badge Counter — a badge that counts down as queued requests sync one by one. */
@Composable
fun OfflineQueueSyncBadgeDemo(pending: Int, onSyncOne: () -> Unit) {
    val progress by animateFloatAsState(
        targetValue = if (pending == 0) 1f else (5 - pending) / 5f,
        label = "queueProgress"
    )
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier.size(56.dp).clip(CircleShape).background(Color(0xFFEFF6FF)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                if (pending == 0) "✓" else "$pending",
                color = if (pending == 0) Color(0xFF22C55E) else Color(0xFF2563EB),
                style = MaterialTheme.typography.titleMedium
            )
        }
        Column(Modifier.padding(start = 14.dp).width(140.dp)) {
            Text(if (pending == 0) "All synced" else "$pending items queued", style = MaterialTheme.typography.bodyMedium)
            Box(
                Modifier.fillMaxWidth().height(6.dp).padding(top = 6.dp).clip(RoundedCornerShape(3.dp)).background(Color(0xFFE5E7EB))
            ) {
                Box(
                    Modifier.fillMaxWidth(progress).height(6.dp).clip(RoundedCornerShape(3.dp)).background(Color(0xFF2563EB))
                )
            }
        }
        Button(onClick = onSyncOne, modifier = Modifier.padding(start = 12.dp)) {
            Text(if (pending == 0) "Reset" else "Sync One")
        }
    }
}

/** 4. Bandwidth Usage Sparkline Card — animated vertical bars representing recent throughput samples. */
@Composable
fun BandwidthSparklineDemo(samples: List<Float>, onRefresh: () -> Unit) {
    Surface(shape = RoundedCornerShape(20.dp), color = Color(0xFFF9FAFB), border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF2F2F2))) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Bandwidth", style = MaterialTheme.typography.bodyMedium)
                OutlinedButton(onClick = onRefresh) { Text("Refresh") }
            }
            Row(
                Modifier.fillMaxWidth().height(60.dp).padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                samples.forEach { v ->
                    val height by animateFloatAsState(targetValue = v, label = "barHeight")
                    Box(
                        Modifier
                            .width(14.dp)
                            .height((60 * height).dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFF2563EB))
                    )
                }
            }
        }
    }
}

/** 5. Request Waterfall Chart — horizontal segments animating in sequence for DNS/Connect/TLS/TTFB/Download. */
@Composable
fun RequestWaterfallDemo(runId: Int, onRerun: () -> Unit) {
    val phases = listOf(
        "DNS" to Color(0xFF60A5FA),
        "Connect" to Color(0xFFA78BFA),
        "TLS" to Color(0xFFF472B6),
        "TTFB" to Color(0xFFFBBF24),
        "Download" to Color(0xFF34D399)
    )
    Column(Modifier.fillMaxWidth()) {
        Button(onClick = onRerun) { Text("Rerun Request") }
        Column(Modifier.fillMaxWidth().padding(top = 12.dp)) {
            phases.forEachIndexed { index, (label, color) ->
                key(runId, index) {
                    val widthFraction by animateFloatAsState(
                        targetValue = 0.3f + index * 0.15f,
                        animationSpec = tween(600, delayMillis = index * 150),
                        label = "waterfallWidth"
                    )
                    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(label, style = MaterialTheme.typography.bodySmall, modifier = Modifier.width(70.dp))
                        Box(Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)).background(Color(0xFFF2F2F2))) {
                            Box(Modifier.fillMaxWidth(widthFraction).height(10.dp).clip(RoundedCornerShape(5.dp)).background(color))
                        }
                    }
                }
            }
        }
    }
}
