package com.androidcomp.app.features.progress.customstyles2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProgressStyles2ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ProgressStyles2State())
    val state: StateFlow<ProgressStyles2State> = _state.asStateFlow()

    private var downloadJob: Job? = null

    fun increaseGradientRing() {
        val next = (_state.value.gradientRingPercent + 15).coerceAtMost(100)
        _state.value = _state.value.copy(gradientRingPercent = if (next >= 100) 0 else next)
    }

    fun advanceMilestone() {
        val next = (_state.value.milestoneStep + 1).coerceAtMost(4)
        _state.value = _state.value.copy(milestoneStep = if (_state.value.milestoneStep >= 4) 0 else next)
    }

    fun toggleDownload() {
        if (_state.value.downloadRunning) {
            downloadJob?.cancel()
            _state.value = _state.value.copy(downloadRunning = false)
            return
        }
        _state.value = _state.value.copy(downloadRunning = true, downloadPercent = 0)
        downloadJob = viewModelScope.launch {
            while (_state.value.downloadPercent < 100) {
                delay(180)
                val next = (_state.value.downloadPercent + 7).coerceAtMost(100)
                _state.value = _state.value.copy(downloadPercent = next)
            }
            _state.value = _state.value.copy(downloadRunning = false)
        }
    }

    fun toggleOrbit() {
        _state.value = _state.value.copy(orbitRunning = !_state.value.orbitRunning)
    }

    fun bumpCounter() {
        val next = (_state.value.counterPercent + 8).coerceAtMost(100)
        _state.value = _state.value.copy(counterPercent = if (next >= 100) 0 else next)
    }
}
