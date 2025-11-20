package com.example.cas.repository

import com.example.cas.api.ApiClient
import com.example.cas.data.api.dto.LoginRequestDto
import com.example.cas.data.local.AuthLocalDataSource


/*
*  Repository (Kho lưu trữ) xử lý logic đăng nhập
* */

class AuthRespository(
    private val localDataSource: AuthLocalDataSource //Nguồn dữ liệu Cục bộ xác thực
) {

    /*
    * Đăng nhập
    * @return Result (Kết quả) Chứa access (Thành công)/error (Lỗi)
    * */

    suspend fun login(username: String, password: String): Result<Unit> {
        return try {
            //Tạo request
            val request = LoginRequestDto(username, password)

            //Gọi API
            val response = ApiClient.authApiService.login(request)

            //Kiểm tra kết quả
            if (response.isSuccessful) {
                val body = response.body()

                if(body != null && body.success && body.data != null){
                    //Lưu token va thông tin user
                    val userData = body.data
                    localDataSource.saveToken(userData.token)
                    localDataSource.saveUserInfo(userData.id,userData.username)

                    Result.success(Unit)
                } else{
                    //Lỗi Từ server(Máy chủ)
                    val errorMessage = body?.message ?: "Đăng nhập thất bại"
                    Result.failure(java.lang.Exception(errorMessage))
                }
            }else{
                //Lỗi http

                val errorMessage = response.errorBody()?.string()
                    ?: "Lỗi đăng nhập (${response.code()})"
                Result.failure(java.lang.Exception(errorMessage))
            }


        }catch (e: Exception){
            Result.failure(Exception("Lỗi kết nối,${e.message}"))
        }

    }

}