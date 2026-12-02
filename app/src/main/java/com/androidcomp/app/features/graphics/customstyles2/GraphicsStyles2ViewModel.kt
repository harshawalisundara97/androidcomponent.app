package com.androidcomp.app.features.graphics.customstyles2

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class GraphicsStyles2ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(GraphicsStyles2State())
    val state: StateFlow<GraphicsStyles2State> = _state.asStateFlow()

    fun randomizeBezier() {
        val points = List(7) { Random.nextFloat() * 80f + 10f }
        _state.value = _state.value.copy(bezierPoints = points)
    }

    fun addSignaturePoint(x: Float, y: Float) {
        _state.value = _state.value.copy(signaturePath = _state.value.signaturePath + (x to y))
    }

    fun clearSignature() {
        _state.value = _state.value.copy(signaturePath = emptyList())
    }

    fun updateGradientHue(hue: Float) {
        _state.value = _state.value.copy(gradientHue = hue)
    }

    fun randomizeHeatmap() {
        val values = List(35) { Random.nextInt(0, 5) }
        _state.value = _state.value.copy(heatmapValues = values)
    }
}
