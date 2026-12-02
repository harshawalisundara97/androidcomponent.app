package com.androidcomp.app.features.networking.customstyles2

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import kotlin.random.Random

@HiltViewModel
class NetworkingStyles2ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(NetworkingStyles2State())
    val state: StateFlow<NetworkingStyles2State> = _state.asStateFlow()

    private val samplePaths = listOf(
        "GET /api/user" to 200, "POST /api/orders" to 201, "GET /api/feed" to 200,
        "PUT /api/profile" to 200, "GET /api/prices" to 404, "DELETE /api/cache" to 204
    )

    fun appendLogEntry() {
        val (path, code) = samplePaths.random()
        val ms = Random.nextInt(40, 480)
        val entry = "$path — $code ${if (code < 300) "OK" else "ERR"} (${ms}ms)"
        val updated = (_state.value.timelineLogs + entry).takeLast(6)
        _state.value = _state.value.copy(timelineLogs = updated)
    }

    fun toggleWebSocket() {
        _state.value = _state.value.copy(wsConnected = !_state.value.wsConnected)
    }

    fun syncOneQueueItem() {
        val current = _state.value.queuePending
        if (current > 0) {
            _state.value = _state.value.copy(queuePending = current - 1)
        } else {
            _state.value = _state.value.copy(queuePending = 5)
        }
    }

    fun refreshBandwidth() {
        _state.value = _state.value.copy(bandwidthSamples = List(7) { Random.nextFloat().coerceIn(0.1f, 1f) })
    }

    fun rerunWaterfall() {
        _state.value = _state.value.copy(waterfallRunId = _state.value.waterfallRunId + 1)
    }
}
