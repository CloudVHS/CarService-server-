package com.example.model

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val uid: String,
    val name: String = "",
    val age: Int = 0,
    val position: String = "",
    val address: String = "",
    val darkTheme: Boolean = false
)