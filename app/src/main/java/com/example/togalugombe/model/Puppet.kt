package com.example.togalugombe.model

import java.io.Serializable

data class Puppet(
    val name: String,
    val role: String,
    val description: String,
    val symbolism: String,
    val imageResId: Int   // ✅ changed
) : Serializable