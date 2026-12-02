package com.androidcomp.app.features.progress.customstyles2

data class ProgressStyles2State(
    val gradientRingPercent: Int = 45,
    val milestoneStep: Int = 1,
    val downloadPercent: Int = 0,
    val downloadRunning: Boolean = false,
    val orbitRunning: Boolean = true,
    val counterPercent: Int = 68
)
