package com.example.model

import kotlinx.serialization.Serializable

@Serializable
data class ServiceDto(

    val id: Int = 0,

    val carId: Int,

    val title: String,

    val serviceDate: String,

    val mileage: Int,

    val price: Int,

    val comment: String
)