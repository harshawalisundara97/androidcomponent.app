package com.androidcomp.app.features.networking.customstyles2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.androidcomp.app.core.ui.CodeBlock
import com.androidcomp.app.domain.model.CodeLanguage
import com.androidcomp.app.domain.model.CodeSample

@Composable
fun NetworkingStyles2Showcase(state: NetworkingStyles2State, viewModel: NetworkingStyles2ViewModel) {
    Column(Modifier.fillMaxWidth()) {
        StyleRow(
            "1. API Request/Response Timeline Log",
            "A terminal-style rolling log of recent requests and their status.",
            { ApiTimelineLogDemo(state.timelineLogs, viewModel::appendLogEntry) },
            timelineLogCode
        )
        StyleRow(
            "2. WebSocket Live Connection Pulse",
            "A status dot with expanding pulse rings while the socket is connected.",
            { WebSocketPulseDemo(state.wsConnected, viewModel::toggleWebSocket) },
            webSocketPulseCode
        )
        StyleRow(
            "3. Offline Queue Sync Badge",
            "A badge counter that animates down to zero as queued requests sync.",
            { OfflineQueueSyncBadgeDemo(state.queuePending, viewModel::syncOneQueueItem) },
            queueSyncCode
        )
        StyleRow(
            "4. Bandwidth Usage Sparkline Card",
            "Animated vertical bars visualizing recent throughput samples.",
            { BandwidthSparklineDemo(state.bandwidthSamples, viewModel::refreshBandwidth) },
            bandwidthCode
        )
        StyleRow(
            "5. Request Waterfall Chart",
            "Sequential animated segments for DNS, Connect, TLS, TTFB, and Download phases.",
            { RequestWaterfallDemo(state.waterfallRunId, viewModel::rerunWaterfall) },
            waterfallCode
        )
    }
}

@Composable
private fun StyleRow(title: String, description: String, content: @Composable () -> Unit, code: String) {
    Column(Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
        Text(title, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
        Text(
            description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 2.dp, bottom = 10.dp)
        )
        Column(Modifier.padding(bottom = 10.dp)) {
            content()
        }
        CodeBlock(CodeSample(language = CodeLanguage.COMPOSE, code = code))
    }
}

private val timelineLogCode = """
    val logs = remember { mutableStateListOf<String>() }
    Button(onClick = { logs.add(nextLogLine()) }) { Text("Simulate Request") }
    Surface(color = Color(0xFF0F172A), shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.animateContentSize()) {
            logs.asReversed().forEach { Text(it, color = statusColor(it)) }
        }
    }
""".trimIndent()

private val webSocketPulseCode = """
    val transition = rememberInfiniteTransition()
    val pulse by transition.animateFloat(0f, 1f, infiniteRepeatable(tween(1400)))
    Box {
        if (connected) Box(Modifier.size((16 + pulse * 32).dp).background(color.copy(alpha = 1f - pulse)))
        Box(Modifier.size(14.dp).background(color, CircleShape))
    }
""".trimIndent()

private val queueSyncCode = """
    val progress by animateFloatAsState((5 - pending) / 5f)
    Box(Modifier.size(56.dp).clip(CircleShape).background(badgeColor)) { Text("${'$'}pending") }
    Box(Modifier.fillMaxWidth().height(6.dp).background(track)) {
        Box(Modifier.fillMaxWidth(progress).height(6.dp).background(active))
    }
""".trimIndent()

private val bandwidthCode = """
    Row(verticalAlignment = Alignment.Bottom) {
        samples.forEach { v ->
            val height by animateFloatAsState(v)
            Box(Modifier.width(14.dp).height((60 * height).dp).background(Color(0xFF2563EB)))
        }
    }
""".trimIndent()

private val waterfallCode = """
    phases.forEachIndexed { index, (label, color) ->
        val widthFraction by animateFloatAsState(
            targetValue = 0.3f + index * 0.15f,
            animationSpec = tween(600, delayMillis = index * 150)
        )
        Row {
            Text(label)
            Box(Modifier.fillMaxWidth().height(10.dp).background(track)) {
                Box(Modifier.fillMaxWidth(widthFraction).height(10.dp).background(color))
            }
        }
    }
""".trimIndent()
