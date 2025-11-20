package com.example.cas.api

import com.example.cas.data.api.dto.LoginRequestDto
import com.example.cas.data.api.dto.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST


//API (Application Programming Interface)

interface AuthApiService{

/*
* Login
* @param request Username & Password
* return Response
* */

    @POST("/api/auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<LoginResponseDto>
}

