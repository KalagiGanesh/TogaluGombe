package com.example.togalugombe.model

import java.io.Serializable

data class Puppet(
    val nameResId: Int,
    val roleResId: Int,
    val descriptionResId: Int,
    val symbolismResId: Int,
    val detailedExplanationResId: Int,
    val imageResId: Int
) : Serializable