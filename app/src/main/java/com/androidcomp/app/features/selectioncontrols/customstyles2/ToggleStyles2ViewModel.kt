package com.androidcomp.app.features.selectioncontrols.customstyles2

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ToggleStyles2ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(ToggleStyles2State())
    val state: StateFlow<ToggleStyles2State> = _state.asStateFlow()

    fun setIosSwitch(checked: Boolean) {
        _state.value = _state.value.copy(iosSwitch = checked)
    }

    fun setLabelInside(checked: Boolean) {
        _state.value = _state.value.copy(labelInside = checked)
    }

    fun setCheckboxChip(checked: Boolean) {
        _state.value = _state.value.copy(checkboxChip = checked)
    }

    fun setGradientFill(checked: Boolean) {
        _state.value = _state.value.copy(gradientFill = checked)
    }

    fun setSegmentedSelection(index: Int) {
        _state.value = _state.value.copy(segmentedSelection = index)
    }
}
