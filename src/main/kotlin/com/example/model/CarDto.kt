package com.example.model

import kotlinx.serialization.Serializable

@Serializable
data class CarDto(
    val id: Int = 0,
    val ownerId: String = "",
    val brand: String,
    val model: String,
    val year: Int,
    val mileage: Int,
    val works: String = "",
    val doneWorks: String = "",
    val comment: String = "",
    val isReady: Boolean = false
)