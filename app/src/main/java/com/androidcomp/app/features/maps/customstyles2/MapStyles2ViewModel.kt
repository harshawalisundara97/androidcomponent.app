package com.androidcomp.app.features.maps.customstyles2

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MapStyles2ViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(MapStyles2State())
    val state: StateFlow<MapStyles2State> = _state.asStateFlow()

    fun redrawRoute() {
        _state.value = _state.value.copy(routeDrawTrigger = _state.value.routeDrawTrigger + 1)
    }

    fun toggleCluster() {
        _state.value = _state.value.copy(clusterExpanded = !_state.value.clusterExpanded)
    }

    fun showPlaceSheet() {
        _state.value = _state.value.copy(placeSheetVisible = true)
    }

    fun hidePlaceSheet() {
        _state.value = _state.value.copy(placeSheetVisible = false)
    }

    fun toggleUserPulse() {
        _state.value = _state.value.copy(userPulseActive = !_state.value.userPulseActive)
    }

    fun selectMapStyle(style: String) {
        _state.value = _state.value.copy(selectedMapStyle = style)
    }
}
