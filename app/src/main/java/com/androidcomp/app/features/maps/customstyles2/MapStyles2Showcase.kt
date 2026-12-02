package com.androidcomp.app.features.maps.customstyles2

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
fun MapStyles2Showcase(state: MapStyles2State, viewModel: MapStyles2ViewModel) {
    Column(Modifier.fillMaxWidth()) {
        StyleRow(
            "1. Animated Route Path Drawing",
            "A route line progressively draws itself from origin to destination pin.",
            { AnimatedRoutePathDemo(state.routeDrawTrigger, viewModel::redrawRoute) },
            routePathCode
        )
        StyleRow(
            "2. Cluster Marker Expand on Tap",
            "A numbered cluster marker fans out into individual pins when tapped.",
            { ClusterMarkerExpandDemo(state.clusterExpanded, viewModel::toggleCluster) },
            clusterCode
        )
        StyleRow(
            "3. Bottom Sheet Place Detail Card",
            "Tapping a pin slides up a place-detail card over the map.",
            { PlaceDetailSheetDemo(state.placeSheetVisible, viewModel::showPlaceSheet, viewModel::hidePlaceSheet) },
            placeSheetCode
        )
        StyleRow(
            "4. Pulsing User Location Marker",
            "A 'you are here' dot with a slow-breathing radius ring, like live location sharing.",
            { PulsingUserLocationDemo(state.userPulseActive, viewModel::toggleUserPulse) },
            userPulseCode
        )
        StyleRow(
            "5. Map Style Switcher Chips",
            "A segmented chip row for switching between Light, Dark, and Terrain map styles.",
            { MapStyleSwitcherChipsDemo(state.selectedMapStyle, viewModel::selectMapStyle) },
            styleSwitcherCode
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

private val routePathCode = """
    val progress by animateFloatAsState(1f, tween(1200, easing = LinearEasing))
    Canvas(Modifier.fillMaxWidth().height(140.dp)) {
        val current = lerp(start, end, progress)
        drawLine(routeColor, start, current, strokeWidth = 6f, cap = StrokeCap.Round)
        drawCircle(originColor, radius = 10f, center = start)
        drawCircle(destColor, radius = 10f, center = end)
    }
""".trimIndent()

private val clusterCode = """
    if (!expanded) {
        Box(Modifier.size(48.dp).clip(CircleShape).background(clusterColor)) { Text("6") }
    } else {
        Row { repeat(3) { Icon(Icons.Outlined.LocationOn, contentDescription = null) } }
    }
""".trimIndent()

private val placeSheetCode = """
    AnimatedVisibility(
        visible = sheetVisible,
        enter = expandVertically() + fadeIn(),
        exit = shrinkVertically() + fadeOut()
    ) {
        Surface(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)) {
            Column { Text(placeName); Text("${'$'}rating · ${'$'}distance away") }
        }
    }
""".trimIndent()

private val userPulseCode = """
    val transition = rememberInfiniteTransition()
    val pulse by transition.animateFloat(0f, 1f, infiniteRepeatable(tween(1600)))
    Box {
        Box(Modifier.size((20 + pulse * 36).dp).background(accent.copy(alpha = 1f - pulse), CircleShape))
        Box(Modifier.size(16.dp).background(accent, CircleShape))
    }
""".trimIndent()

private val styleSwitcherCode = """
    Row {
        listOf("Light", "Dark", "Terrain").forEach { style ->
            FilterChip(
                selected = selected == style,
                onClick = { onSelect(style) },
                label = { Text(style) }
            )
        }
    }
""".trimIndent()
