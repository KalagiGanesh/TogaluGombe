package com.example.togalugombe.model

data class Scene(
    val titleResId: Int,
    val descriptionResId: Int,
    val imageResId: Int,
    val detailedStoryResId: Int,
    val significanceResId: Int,
    val playName: String = "Ramayana"
)
