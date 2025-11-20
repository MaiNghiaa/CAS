package com.example.cas.data.api.dto


/**
 * DTO cho requests đ-> Dữ liệu gửi lên
 * (Data Transfer Objects)
 */

data class LoginRequestDto (
    val username: String,
    val password: String
)