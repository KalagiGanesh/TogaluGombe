package com.example.togalugombe.model

data class Epic(
    val titleResId: Int,
    val subtitleResId: Int,
    val durationResId: Int,
    val iconResId: Int,
    val heroResId: Int,
    val isLive: Boolean = true
)
