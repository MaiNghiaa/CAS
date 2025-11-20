package com.example.cas.data.api.dto

//DTO
data class LoginResponseDto(
    val success: Boolean,
    val message: String? = null,
    val data: UserDataDTO? = null
)

data class UserDataDTO(
    val id: String,
    val username: String,
    val email: String,
    val token:String,
    val refreshToken: String? = null,
)

