package com.example.cas.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient{
    private const val BASE_URL = "https://your-api.com"


    //Tạo OKHttpClient với Logging (Ghi nhat ky)
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(30, TimeUnit.SECONDS) //Thời gian kết nối
        .readTimeout(30, TimeUnit.SECONDS) //Thời gian đọc
        .build()

    //Tạo Retrofit instance (Thể hiện Retrofit)
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create()) //Nha may chuyển đổi JSON
        .build()


    //Tao Auth api Service instance ( The hien Dich vu API Xac thuc)

    val authApiService: AuthApiService = retrofit.create(AuthApiService::class.java)
}