package com.androidcomp.app.features.networking.customstyles2

data class NetworkingStyles2State(
    val timelineLogs: List<String> = listOf("GET /api/user — 200 OK (128ms)"),
    val wsConnected: Boolean = true,
    val queuePending: Int = 5,
    val bandwidthSamples: List<Float> = listOf(0.2f, 0.5f, 0.3f, 0.8f, 0.4f, 0.6f, 0.9f),
    val waterfallRunId: Int = 0
)
