package com.example.cas.data.local

import android.content.Context
import android.content.SharedPreferences


/*
* Local data Source để Lưu/Đọc token từ SharedPreferences
* giống như context ??!
* */


class AuthLocalDataSource (context: Context){
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "auth_prefs" //Tên tùy chọn
        private const val KEY_TOKEN = "token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USERNAME = "username"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }


    /**
     * Lưu token sau khi đăng nhập thành công
     * */

    fun saveToken (token:String){
        sharedPreferences.edit()
            .putString(KEY_TOKEN,token)
            .putBoolean(KEY_IS_LOGGED_IN,true)
            .apply()
    }


    /*
    * Lưu thông tin người dùng
    * */

    fun saveUserInfo(userId: String, username: String){
        sharedPreferences.edit()
            .putString(KEY_USER_ID,userId)
            .putString(KEY_USERNAME,username)
            .apply()
    }


    /*
    * Lấy token
    * */

    fun getToken(): String? {
        return sharedPreferences.getString(KEY_TOKEN,null)
    }


    /*
    * Kiem tra dang nhap hay chuya
    * */

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN,false)
                && getToken()!= null
    }


    /*
    * lấy UserId
    * */

    fun getUserId(): String? {
        return sharedPreferences.getString(KEY_USER_ID,null)
    }


    /*
    * Lấy username
    * */

    fun getUserName(): String? {
        return sharedPreferences.getString(KEY_USERNAME, "")
    }


    /*
    * Xóa tất cả dữ liệu đăng nhập
    * */

    fun clearAuthData(){
        sharedPreferences.edit()
            .remove(KEY_TOKEN)
            .remove(KEY_USER_ID)
            .remove(KEY_USERNAME)
            .putBoolean(KEY_IS_LOGGED_IN,false)
            .apply()
    }


}


