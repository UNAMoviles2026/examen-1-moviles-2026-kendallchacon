package com.moviles.examenmoviles.model

import androidx.annotation.DrawableRes

data class CoworkingSpace(
    val id: String,
    val name: String,
    val location: String,
    val pricePerHour: Double,
    val capacity: Int,
    val isAvailable: Boolean,
    val description: String,
    @DrawableRes val imageRes: Int
)
