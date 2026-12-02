package com.androidcomp.app.features.graphics.customstyles2

data class DonutSlice(val label: String, val value: Float, val color: Long)

data class GraphicsStyles2State(
    val donutSlices: List<DonutSlice> = listOf(
        DonutSlice("Photos", 42f, 0xFF1E88E5),
        DonutSlice("Videos", 28f, 0xFF43A047),
        DonutSlice("Docs", 18f, 0xFFFB8C00),
        DonutSlice("Other", 12f, 0xFF8E24AA)
    ),
    val bezierPoints: List<Float> = listOf(20f, 55f, 30f, 80f, 45f, 60f, 90f),
    val signaturePath: List<Pair<Float, Float>> = emptyList(),
    val gradientHue: Float = 0.55f,
    val heatmapValues: List<Int> = List(35) { (it * 7 % 5) }
)
