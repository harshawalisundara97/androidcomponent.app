package com.androidcomp.app.features.maps.customstyles2

data class MapStyles2State(
    val routeDrawTrigger: Int = 0,
    val clusterExpanded: Boolean = false,
    val placeSheetVisible: Boolean = false,
    val userPulseActive: Boolean = true,
    val selectedMapStyle: String = "Light"
)
