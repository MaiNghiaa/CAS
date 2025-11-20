# 🔐 Thử Thách: Tạo Hệ Thống Đăng Nhập (Authentication) Cho App CAS

Tài liệu này sẽ hướng dẫn bạn từng bước tạo một hệ thống đăng nhập hoàn chỉnh với MVVM (Model-View-ViewModel) architecture, yêu cầu người dùng phải đăng nhập trước khi truy cập vào app.

---

## 📖 Bảng Thuật Ngữ & Ký Hiệu Viết Tắt

**Tra cứu nhanh các thuật ngữ và ký hiệu được sử dụng trong tài liệu:**

### 🏗️ Kiến Trúc & Pattern
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **MVVM** | Model-View-ViewModel | Kiến trúc phần mềm chia thành 3 lớp: Model (Dữ liệu), View (Giao diện), ViewModel (Logic) |
| **DTO** | Data Transfer Object | Đối tượng chuyển dữ liệu giữa các lớp |
| **API** | Application Programming Interface | Giao diện lập trình ứng dụng - cách ứng dụng giao tiếp với server |
| **UI** | User Interface | Giao diện người dùng - phần người dùng nhìn thấy và tương tác |

### 🌐 Công Nghệ & Giao Thức
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **HTTP** | HyperText Transfer Protocol | Giao thức truyền siêu văn bản - cách gửi/nhận dữ liệu qua mạng |
| **HTTPS** | HyperText Transfer Protocol Secure | HTTP có mã hóa bảo mật |
| **JSON** | JavaScript Object Notation | Định dạng dữ liệu dạng text, dễ đọc và parse |
| **XML** | eXtensible Markup Language | Ngôn ngữ đánh dấu mở rộng - dùng cho layout Android |
| **URL** | Uniform Resource Locator | Địa chỉ định vị tài nguyên trên internet (ví dụ: https://api.com) |

### 📱 Android Components
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **Activity** | Activity | Màn hình trong Android app |
| **Context** | Context | Ngữ cảnh - cung cấp thông tin về môi trường ứng dụng |
| **Intent** | Intent | Ý định - dùng để chuyển màn hình hoặc gửi dữ liệu |
| **ViewModel** | ViewModel | Lớp xử lý logic, quản lý dữ liệu cho UI |
| **LiveData** | LiveData | Dữ liệu có thể quan sát - tự động cập nhật UI khi thay đổi |
| **SharedPreferences** | Shared Preferences | Lưu trữ chia sẻ - lưu dữ liệu nhỏ (token, settings) |

### 💻 Lập Trình
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **suspend** | Suspend Function | Hàm tạm dừng - hàm bất đồng bộ trong Kotlin |
| **Coroutine** | Coroutine | Lập trình bất đồng bộ - chạy code không block UI |
| **Result** | Result Type | Kiểu kết quả - trả về Success hoặc Failure |
| **State** | State | Trạng thái - trạng thái hiện tại của UI (Loading, Success, Error) |
| **Instance** | Instance | Thể hiện - một đối tượng cụ thể của class |
| **Permission** | Permission | Quyền - quyền truy cập tài nguyên hệ thống (internet, camera...) |

### 🔐 Authentication & Security
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **Auth** | Authentication | Xác thực - xác minh danh tính người dùng |
| **Token** | Token | Mã thông báo - chuỗi ký tự dùng để xác thực |
| **Login** | Login | Đăng nhập - xác thực để truy cập hệ thống |
| **Logout** | Logout | Đăng xuất - kết thúc phiên làm việc |
| **Session** | Session | Phiên làm việc - khoảng thời gian người dùng đăng nhập |

### 📊 Dữ Liệu & Lưu Trữ
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **ID** | Identifier | Định danh - mã duy nhất để nhận diện |
| **Repository** | Repository | Kho lưu trữ - lớp xử lý logic dữ liệu |
| **DataSource** | Data Source | Nguồn dữ liệu - nơi lấy/lưu dữ liệu |
| **Local** | Local | Cục bộ - lưu trữ trên thiết bị |
| **Remote** | Remote | Từ xa - lưu trữ trên server |

### 🎨 UI Components
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **EditText** | Edit Text | Ô nhập văn bản |
| **Button** | Button | Nút bấm |
| **TextView** | Text View | Hiển thị văn bản |
| **ProgressBar** | Progress Bar | Thanh tiến trình - hiển thị đang tải |
| **Toast** | Toast | Thông báo ngắn hiện trên màn hình |

### 🔧 Kỹ Thuật
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **Handler** | Handler | Bộ xử lý - xử lý message và runnable |
| **Looper** | Looper | Vòng lặp - quản lý message queue |
| **Interceptor** | Interceptor | Bộ chặn - chặn và xử lý request/response |
| **Converter** | Converter | Bộ chuyển đổi - chuyển đổi định dạng dữ liệu |
| **Factory** | Factory | Nhà máy - tạo đối tượng |

### 📝 Khác
| Ký Hiệu | Tên Đầy Đủ | Ý Nghĩa |
|---------|------------|---------|
| **Sealed Class** | Sealed Class | Lớp niêm phong - lớp có số lượng con hạn chế |
| **Companion Object** | Companion Object | Đối tượng đồng hành - object thuộc về class |
| **apply()** | Apply Function | Áp dụng - thực thi block code và trả về đối tượng |
| **commit()** | Commit Function | Cam kết - lưu dữ liệu ngay lập tức |
| **timeout** | Timeout | Hết thời gian - thời gian chờ tối đa |

---

## 🎯 Mục Tiêu Thử Thách

Tạo một hệ thống đăng nhập với các tính năng:
- ✅ Màn hình đăng nhập (Login Screen)
- ✅ Kiểm tra trạng thái đăng nhập khi mở app
- ✅ Lưu token/session sau khi đăng nhập thành công
- ✅ Chuyển hướng tự động: Chưa đăng nhập → Login Screen, Đã đăng nhập → Main Screen
- ✅ Logout chức năng
- ✅ Sử dụng MVVM (Model-View-ViewModel) architecture

---

## 📋 Kiến Trúc Tổng Quan

```
┌─────────────────┐
│  SplashActivity │  (Kiểm tra đăng nhập)
└────────┬────────┘
         │
         ├─ Chưa đăng nhập → LoginActivity
         │
         └─ Đã đăng nhập → MainActivity
         
┌─────────────────┐
│  LoginActivity  │  (Màn hình đăng nhập)
└────────┬────────┘
         │
         ├─ Login thành công → Lưu token → MainActivity
         │
         └─ Login thất bại → Hiển thị lỗi
```

---

## 🏗️ Cấu Trúc File Cần Tạo

```
app/src/main/java/com/example/cas/
├── data/ (Dữ Liệu)
│   ├── api/ (API)
│   │   └── dto/ (Data Transfer Object - Đối Tượng Chuyển Dữ Liệu)
│   │       ├── LoginRequestDto.kt      # Dữ liệu gửi lên
│   │       └── LoginResponseDto.kt    # Dữ liệu nhận về
│   ├── local/ (Cục Bộ)
│   │   └── AuthLocalDataSource.kt    # Lưu token vào SharedPreferences
│   └── repository/ (Kho Lưu Trữ)
│       └── AuthRepository.kt          # Xử lý logic đăng nhập
│
├── api/ (API)
│   └── AuthApiService.kt             # API endpoint (Điểm Cuối API) đăng nhập
│
├── ui/ (Giao Diện Người Dùng)
│   ├── activity/ (Hoạt Động)
│   │   ├── SplashActivity.kt         # Màn hình kiểm tra đăng nhập
│   │   ├── LoginActivity.kt           # Màn hình đăng nhập
│   │   └── MainActivity.kt            # Màn hình chính (sau khi đăng nhập)
│   └── viewmodel/ (Mô Hình Xem)
│       └── LoginViewModel.kt          # ViewModel xử lý logic
│
└── domain/ (Miền)
    └── model/ (Mô Hình)
        └── User.kt                    # Domain model (Mô Hình Miền) User
```

---

## 📝 Bước 1: Tạo DTO (Data Transfer Object - Đối Tượng Chuyển Dữ Liệu)

### 1.1. LoginRequestDto.kt

**File:** `data/api/dto/LoginRequestDto.kt`

```kotlin
package com.example.cas.data.api.dto

/**
 * DTO cho request đăng nhập
 */
data class LoginRequestDto(
    val username: String,
    val password: String
)
```

### 1.2. LoginResponseDto.kt

**File:** `data/api/dto/LoginResponseDto.kt`

```kotlin
package com.example.cas.data.api.dto

/**
 * DTO cho response đăng nhập
 */
data class LoginResponseDto(
    val success: Boolean,
    val message: String? = null,
    val data: UserDataDto? = null
)

data class UserDataDto(
    val id: String,
    val username: String,
    val email: String,
    val token: String,
    val refreshToken: String? = null
)
```

**Giải thích:**
- `LoginRequestDto` (Login Request Data Transfer Object): Dữ liệu gửi lên server (username, password)
- `LoginResponseDto` (Login Response Data Transfer Object): Dữ liệu nhận về từ server (token, user info)

---

## 🌐 Bước 2: Tạo API Service (Dịch Vụ API)

### 2.1. AuthApiService.kt

**File:** `api/AuthApiService.kt`

```kotlin
package com.example.cas.api

import com.example.cas.data.api.dto.LoginRequestDto
import com.example.cas.data.api.dto.LoginResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * API (Application Programming Interface - Giao Diện Lập Trình Ứng Dụng) Service cho Authentication (Xác Thực)
 */
interface AuthApiService {
    
    /**
     * Đăng nhập
     * @param request (Yêu Cầu) Username và password
     * @return Response (Phản Hồi) chứa token và thông tin user
     */
    @POST("/api/auth/login") // POST (Gửi Dữ Liệu) HTTP Method
    suspend fun login( // suspend (Tạm Dừng) - Hàm bất đồng bộ
        @Body request: LoginRequestDto // @Body (Trong Thân Request)
    ): Response<LoginResponseDto>
}
```

### 2.2. Cập Nhật ApiClient.kt

**File:** `api/ApiClient.kt` (API Client - Khách Hàng API) (Nếu chưa có, tạo mới)

```kotlin
package com.example.cas.api

import okhttp3.OkHttpClient // OkHttp Client (Khách Hàng HTTP)
import okhttp3.logging.HttpLoggingInterceptor // HTTP (HyperText Transfer Protocol - Giao Thức Truyền Siêu Văn Bản) Logging Interceptor (Bộ Chặn Ghi Nhật Ký)
import retrofit2.Retrofit // Retrofit (Thư Viện Gọi API)
import retrofit2.converter.gson.GsonConverterFactory // Gson (Google JSON - JavaScript Object Notation) Converter Factory (Nhà Máy Chuyển Đổi)
import java.util.concurrent.TimeUnit // TimeUnit (Đơn Vị Thời Gian)

object ApiClient {
    
    // Base URL (URL - Uniform Resource Locator - Định Vị Tài Nguyên Thống Nhất Cơ Sở) của API - THAY ĐỔI THEO API CỦA BẠN
    private const val BASE_URL = "https://your-api.com" // HTTPS (HyperText Transfer Protocol Secure - Giao Thức Truyền Siêu Văn Bản An Toàn)
    
    // Tạo OkHttpClient (Khách Hàng HTTP) với logging (Ghi Nhật Ký)
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(30, TimeUnit.SECONDS) // Thời Gian Kết Nối
        .readTimeout(30, TimeUnit.SECONDS) // Thời Gian Đọc
        .build()
    
    // Tạo Retrofit instance (Thể Hiện Retrofit)
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create()) // Nhà Máy Chuyển Đổi Gson
        .build()
    
    // Tạo Auth API service instance (Thể Hiện Dịch Vụ API Xác Thực)
    val authApiService: AuthApiService = retrofit.create(AuthApiService::class.java)
}
```

**Lưu ý:** Thay `BASE_URL` (URL Cơ Sở) bằng URL (Uniform Resource Locator) API thực tế của bạn!

---

## 💾 Bước 3: Tạo Local Data Source (Nguồn Dữ Liệu Cục Bộ - Lưu Token)

### 3.1. AuthLocalDataSource.kt

**File:** `data/local/AuthLocalDataSource.kt`

```kotlin
package com.example.cas.data.local

import android.content.Context // Context (Ngữ Cảnh)
import android.content.SharedPreferences // SharedPreferences (Lưu Trữ Chia Sẻ)

/**
 * Local Data Source để lưu/đọc token từ SharedPreferences
 */
class AuthLocalDataSource(context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    
    companion object { // Companion Object (Đối Tượng Đồng Hành)
        private const val PREF_NAME = "auth_prefs" // Preference Name (Tên Tùy Chọn)
        private const val KEY_TOKEN = "token" // Key (Khóa) Token
        private const val KEY_USER_ID = "user_id" // Key User ID (Định Danh Người Dùng)
        private const val KEY_USERNAME = "username" // Key Username (Tên Người Dùng)
        private const val KEY_IS_LOGGED_IN = "is_logged_in" // Key Is Logged In (Đã Đăng Nhập)
    }
    
    /**
     * Lưu token sau khi đăng nhập thành công
     */
    fun saveToken(token: String) {
        sharedPreferences.edit()
            .putString(KEY_TOKEN, token)
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .apply()
    }
    
    /**
     * Lưu thông tin user
     */
    fun saveUserInfo(userId: String, username: String) {
        sharedPreferences.edit()
            .putString(KEY_USER_ID, userId)
            .putString(KEY_USERNAME, username)
            .apply()
    }
    
    /**
     * Lấy token
     */
    fun getToken(): String? {
        return sharedPreferences.getString(KEY_TOKEN, null)
    }
    
    /**
     * Kiểm tra đã đăng nhập chưa
     */
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false) 
            && getToken() != null
    }
    
    /**
     * Lấy user ID
     */
    fun getUserId(): String? {
        return sharedPreferences.getString(KEY_USER_ID, null)
    }
    
    /**
     * Lấy username
     */
    fun getUsername(): String? {
        return sharedPreferences.getString(KEY_USERNAME, "")
    }
    
    /**
     * Xóa tất cả dữ liệu đăng nhập (Logout)
     */
    fun clearAuthData() {
        sharedPreferences.edit()
            .remove(KEY_TOKEN)
            .remove(KEY_USER_ID)
            .remove(KEY_USERNAME)
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .apply()
    }
}
```

**Giải thích:**
- Dùng `SharedPreferences` (Shared Preferences - Lưu Trữ Chia Sẻ) để lưu token và thông tin user
- Các hàm: `saveToken()` (Lưu Token), `isLoggedIn()` (Kiểm Tra Đã Đăng Nhập), `clearAuthData()` (Xóa Dữ Liệu Đăng Nhập)

---

## 🔄 Bước 4: Tạo Repository

### 4.1. AuthRepository.kt

**File:** `data/repository/AuthRepository.kt`

```kotlin
package com.example.cas.data.repository

import com.example.cas.api.ApiClient
import com.example.cas.data.api.dto.LoginRequestDto
import com.example.cas.data.local.AuthLocalDataSource

/**
 * Repository (Kho Lưu Trữ) xử lý logic đăng nhập
 */
class AuthRepository(
    private val localDataSource: AuthLocalDataSource // Nguồn Dữ Liệu Cục Bộ Xác Thực
) {
    
    /**
     * Đăng nhập
     * @return Result (Kết Quả) chứa success (Thành Công)/error (Lỗi)
     */
    suspend fun login(username: String, password: String): Result<Unit> {
        return try {
            // Tạo request
            val request = LoginRequestDto(username, password)
            
            // Gọi API
            val response = ApiClient.authApiService.login(request)
            
            // Kiểm tra kết quả
            if (response.isSuccessful) { // Thành Công
                val body = response.body() // Thân Phản Hồi
                
                if (body != null && body.success && body.data != null) {
                    // Lưu token và thông tin user
                    val userData = body.data
                    localDataSource.saveToken(userData.token)
                    localDataSource.saveUserInfo(userData.id, userData.username)
                    
                    Result.success(Unit) // Thành Công
                } else {
                    // Lỗi từ server (Máy Chủ)
                    val errorMessage = body?.message ?: "Đăng nhập thất bại"
                    Result.failure(Exception(errorMessage))
                }
            } else {
                // Lỗi HTTP (HTTP Status Code - Mã Trạng Thái HTTP: 400 Bad Request, 401 Unauthorized, 500 Internal Server Error, v.v.)
                val errorMessage = response.errorBody()?.string() // Error Body (Thân Lỗi)
                    ?: "Lỗi đăng nhập (${response.code()})" // Response Code (Mã Phản Hồi)
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) { // Bắt Ngoại Lệ
            // Lỗi kết nối (mạng, timeout - Hết Thời Gian)
            Result.failure(Exception("Lỗi kết nối: ${e.message}"))
        }
    }
    
    /**
     * Kiểm tra đã đăng nhập chưa
     */
    fun isLoggedIn(): Boolean {
        return localDataSource.isLoggedIn()
    }
    
    /**
     * Đăng xuất
     */
    fun logout() {
        localDataSource.clearAuthData()
    }
    
    /**
     * Lấy token hiện tại
     */
    fun getToken(): String? {
        return localDataSource.getToken()
    }
}
```

---

## 🧠 Bước 5: Tạo ViewModel (Mô Hình Xem - Xử Lý Logic)

### 5.1. LoginViewModel.kt

**File:** `ui/viewmodel/LoginViewModel.kt`

```kotlin
package com.example.cas.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cas.data.local.AuthLocalDataSource
import com.example.cas.data.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepository(
        AuthLocalDataSource(android.app.Application().applicationContext)
    )
) : ViewModel() {
    
    // State (Trạng Thái) cho Login
    private val _loginState = MutableLiveData<LoginUiState>() // LiveData Có Thể Thay Đổi
    val loginState: LiveData<LoginUiState> = _loginState // LiveData Chỉ Đọc
    
    /**
     * Đăng nhập
     */
    fun login(username: String, password: String) {
        // Validate input (Xác Thực Đầu Vào)
        if (username.isBlank() || password.isBlank()) {
            _loginState.value = LoginUiState.Error("Vui lòng nhập đầy đủ thông tin")
            return
        }
        
        // Set loading state (Đặt Trạng Thái Đang Tải)
        _loginState.value = LoginUiState.Loading
        
        // Gọi API trong coroutine (Coroutine - Lập Trình Bất Đồng Bộ)
        viewModelScope.launch { // Khởi Chạy Coroutine
            val result = authRepository.login(username, password)
            
            // Xử lý kết quả
            result.onSuccess { // Khi Thành Công
                _loginState.value = LoginUiState.Success
            }.onFailure { error -> // Khi Thất Bại
                _loginState.value = LoginUiState.Error(error.message ?: "Đăng nhập thất bại")
            }
        }
    }
    
    /**
     * Reset login state (Đặt Lại Trạng Thái Đăng Nhập)
     */
    fun resetLoginState() {
        _loginState.value = LoginUiState.Initial // Ban Đầu
    }
    
    /**
     * Kiểm tra đã đăng nhập chưa
     */
    fun isLoggedIn(): Boolean {
        return authRepository.isLoggedIn()
    }
}

// UI States (Trạng Thái Giao Diện) cho Login
sealed class LoginUiState { // Lớp Sealed (Lớp Niêm Phong)
    object Initial : LoginUiState() // Ban Đầu
    object Loading : LoginUiState() // Đang Tải
    object Success : LoginUiState() // Thành Công
    data class Error(val message: String) : LoginUiState() // Lỗi
}
```

**Lưu ý:** Cần fix cách khởi tạo `AuthLocalDataSource` (Auth Local Data Source). Xem phần "Fix Application Context (Ngữ Cảnh Ứng Dụng)" ở dưới.

---

## 🎨 Bước 6: Tạo SplashActivity (Màn Hình Khởi Động - Kiểm Tra Đăng Nhập)

### 6.1. SplashActivity.kt

**File:** `ui/activity/SplashActivity.kt`

```kotlin
package com.example.cas.ui.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.cas.R
import com.example.cas.data.local.AuthLocalDataSource

/**
 * Splash Screen - Kiểm tra trạng thái đăng nhập
 */
class SplashActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        // Kiểm tra đăng nhập
        val authLocalDataSource = AuthLocalDataSource(this)
        
        // Delay (Trì Hoãn) 1 giây để hiển thị splash screen (Màn Hình Khởi Động)
        Handler(Looper.getMainLooper()).postDelayed({ // Handler (Bộ Xử Lý) - Trì Hoãn
            if (authLocalDataSource.isLoggedIn()) { // Đã Đăng Nhập
                // Đã đăng nhập → Chuyển đến MainActivity
                navigateToMain()
            } else { // Chưa Đăng Nhập
                // Chưa đăng nhập → Chuyển đến LoginActivity
                navigateToLogin()
            }
            finish() // Đóng SplashActivity
        }, 1000) // 1 giây (1000 milliseconds)
    }
    
    private fun navigateToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }
    
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }
}
```

### 6.2. Layout: activity_splash.xml

**File:** `res/layout/activity_splash.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#FFFFFF">

    <TextView
        android:id="@+id/tvAppName"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="CAS App"
        android:textSize="32sp"
        android:textStyle="bold"
        android:textColor="#000000"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />

    <ProgressBar
        android:id="@+id/progressBar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="32dp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tvAppName" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## 🔐 Bước 7: Tạo LoginActivity (Màn Hình Đăng Nhập)

### 7.1. LoginActivity.kt

**File:** `ui/activity/LoginActivity.kt`

```kotlin
package com.example.cas.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.cas.R
import com.example.cas.ui.viewmodel.LoginUiState
import com.example.cas.ui.viewmodel.LoginViewModel

class LoginActivity : AppCompatActivity() {
    
    private val viewModel: LoginViewModel by viewModels()
    
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var progressBar: ProgressBar
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        
        // Tìm views
        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        progressBar = findViewById(R.id.progressBar)
        
        // Setup click listener
        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()
            
            // Gọi ViewModel để đăng nhập
            viewModel.login(username, password)
        }
        
        // Quan sát (observe) login state (Trạng Thái Đăng Nhập)
        viewModel.loginState.observe(this) { state -> // Quan Sát LiveData
            when (state) { // Khi Trạng Thái
                is LoginUiState.Initial -> { // Ban Đầu
                    // Trạng thái ban đầu
                    progressBar.visibility = android.view.View.GONE // Ẩn
                    btnLogin.isEnabled = true // Bật Nút
                }
                is LoginUiState.Loading -> { // Đang Tải
                    // Đang loading
                    progressBar.visibility = android.view.View.VISIBLE // Hiện
                    btnLogin.isEnabled = false // Tắt Nút
                }
                is LoginUiState.Success -> { // Thành Công
                    // Đăng nhập thành công
                    progressBar.visibility = android.view.View.GONE
                    btnLogin.isEnabled = true
                    
                    Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show() // Hiện Thông Báo
                    
                    // Chuyển đến MainActivity
                    navigateToMain()
                    
                    // Reset state (Đặt Lại Trạng Thái)
                    viewModel.resetLoginState()
                }
                is LoginUiState.Error -> { // Lỗi
                    // Lỗi
                    progressBar.visibility = android.view.View.GONE
                    btnLogin.isEnabled = true
                    
                    Toast.makeText(this, "Lỗi: ${state.message}", Toast.LENGTH_LONG).show()
                    
                    // Reset state
                    viewModel.resetLoginState()
                }
            }
        }
    }
    
    private fun navigateToMain() { // Điều Hướng Đến Màn Hình Chính
        val intent = Intent(this, MainActivity::class.java) // Intent (Ý Định)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK // Cờ Intent
        startActivity(intent) // Bắt Đầu Hoạt Động
        finish() // Đóng LoginActivity
    }
}
```

### 7.2. Layout: activity_login.xml

**File:** `res/layout/activity_login.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="24dp"
    android:background="#FFFFFF">

    <TextView
        android:id="@+id/tvTitle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Đăng Nhập"
        android:textSize="28sp"
        android:textStyle="bold"
        android:textColor="#000000"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toTopOf="@id/etUsername"
        android:layout_marginBottom="48dp" />

    <EditText
        android:id="@+id/etUsername"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:hint="Tên đăng nhập"
        android:inputType="text"
        android:padding="16dp"
        android:background="@android:drawable/edit_text"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toBottomOf="parent"
        android:layout_marginTop="100dp" />

    <EditText
        android:id="@+id/etPassword"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:hint="Mật khẩu"
        android:inputType="textPassword"
        android:padding="16dp"
        android:layout_marginTop="16dp"
        android:background="@android:drawable/edit_text"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/etUsername" />

    <Button
        android:id="@+id/btnLogin"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:text="Đăng Nhập"
        android:textSize="16sp"
        android:textStyle="bold"
        android:layout_marginTop="32dp"
        android:padding="16dp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/etPassword" />

    <ProgressBar
        android:id="@+id/progressBar"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:visibility="gone"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/btnLogin" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## 🏠 Bước 8: Tạo MainActivity (Màn Hình Chính)

### 8.1. MainActivity.kt

**File:** `ui/activity/MainActivity.kt`

```kotlin
package com.example.cas.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.cas.R
import com.example.cas.data.local.AuthLocalDataSource

class MainActivity : AppCompatActivity() {
    
    private lateinit var tvWelcome: TextView
    private lateinit var btnLogout: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // Tìm views
        tvWelcome = findViewById(R.id.tvWelcome)
        btnLogout = findViewById(R.id.btnLogout)
        
        // Hiển thị thông tin user
        val authLocalDataSource = AuthLocalDataSource(this)
        val username = authLocalDataSource.getUsername()
        tvWelcome.text = "Xin chào, $username!"
        
        // Logout
        btnLogout.setOnClickListener {
            logout()
        }
    }
    
    private fun logout() {
        val authLocalDataSource = AuthLocalDataSource(this)
        authLocalDataSource.clearAuthData()
        
        // Chuyển về LoginActivity
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
```

### 8.2. Layout: activity_main.xml

**File:** `res/layout/activity_main.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="24dp">

    <TextView
        android:id="@+id/tvWelcome"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Xin chào!"
        android:textSize="24sp"
        android:textStyle="bold"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintBottom_toTopOf="@id/btnLogout"
        android:layout_marginBottom="32dp" />

    <Button
        android:id="@+id/btnLogout"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:text="Đăng Xuất"
        android:textSize="16sp"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tvWelcome"
        app:layout_constraintBottom_toBottomOf="parent" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

---

## ⚙️ Bước 9: Cấu Hình AndroidManifest.xml

### 9.1. Cập Nhật AndroidManifest.xml

**File:** `AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <!-- Thêm permission (Quyền) internet nếu gọi API -->
    <uses-permission android:name="android.permission.INTERNET" /> <!-- Internet Permission (Quyền Internet) -->
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" /> <!-- Access Network State Permission (Quyền Truy Cập Trạng Thái Mạng) -->

    <application
        android:allowBackup="true"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.CAS"
        tools:targetApi="31">
        
        <!-- SplashActivity là launcher activity (Hoạt Động Khởi Chạy) -->
        <activity
            android:name=".ui.activity.SplashActivity"
            android:exported="true"> <!-- Exported (Xuất Khẩu) -->
            <intent-filter> <!-- Intent Filter (Bộ Lọc Intent) -->
                <action android:name="android.intent.action.MAIN" /> <!-- MAIN Action (Hành Động Chính) -->
                <category android:name="android.intent.category.LAUNCHER" /> <!-- LAUNCHER Category (Danh Mục Khởi Chạy) -->
            </intent-filter>
        </activity>
        
        <!-- LoginActivity -->
        <activity
            android:name=".ui.activity.LoginActivity"
            android:exported="false"
            android:screenOrientation="portrait" />
        
        <!-- MainActivity -->
        <activity
            android:name=".ui.activity.MainActivity"
            android:exported="false"
            android:screenOrientation="portrait" />
            
    </application>

</manifest>
```

**Quan trọng:** `SplashActivity` phải là launcher activity (Hoạt Động Khởi Chạy - màn hình đầu tiên khi mở app)!

---

## 🔧 Bước 10: Fix Application Context (Sửa Ngữ Cảnh Ứng Dụng)

### 10.1. Tạo Application Class (Lớp Ứng Dụng)

**File:** `CASApplication.kt`

```kotlin
package com.example.cas

import android.app.Application

class CASApplication : Application() {
    
    companion object {
        lateinit var instance: CASApplication
            private set
    }
    
    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
```

### 10.2. Cập Nhật AndroidManifest.xml

Thêm vào `<application>` tag:

```xml
<application
    android:name=".CASApplication"
    ...>
```

### 10.3. Cập Nhật LoginViewModel.kt (ViewModel Đăng Nhập)

```kotlin
class LoginViewModel(
    private val authRepository: AuthRepository = AuthRepository(
        AuthLocalDataSource(CASApplication.instance)
    )
) : ViewModel() {
    // ...
}
```

---

## ✅ Checklist Hoàn Thành

- [ ] **Bước 1**: Tạo DTOs (LoginRequestDto, LoginResponseDto)
- [ ] **Bước 2**: Tạo API Service (AuthApiService, ApiClient)
- [ ] **Bước 3**: Tạo Local Data Source (AuthLocalDataSource)
- [ ] **Bước 4**: Tạo Repository (AuthRepository)
- [ ] **Bước 5**: Tạo ViewModel (LoginViewModel)
- [ ] **Bước 6**: Tạo SplashActivity
- [ ] **Bước 7**: Tạo LoginActivity + Layout
- [ ] **Bước 8**: Tạo MainActivity + Layout
- [ ] **Bước 9**: Cấu hình AndroidManifest.xml
- [ ] **Bước 10**: Fix Application Context
- [ ] **Bước 11**: Test đăng nhập
- [ ] **Bước 12**: Test logout

---

## 🧪 Cách Test

### Test Case 1: Chưa đăng nhập
1. Xóa app → Cài lại
2. Mở app → Phải chuyển đến LoginActivity

### Test Case 2: Đăng nhập thành công
1. Nhập username/password đúng
2. Click "Đăng Nhập"
3. Phải chuyển đến MainActivity
4. Token phải được lưu

### Test Case 3: Đăng nhập thất bại
1. Nhập username/password sai
2. Click "Đăng Nhập"
3. Phải hiển thị lỗi
4. Vẫn ở LoginActivity

### Test Case 4: Đã đăng nhập
1. Đăng nhập thành công
2. Đóng app
3. Mở lại app → Phải chuyển thẳng đến MainActivity (bỏ qua Login)

### Test Case 5: Logout
1. Ở MainActivity, click "Đăng Xuất"
2. Phải chuyển về LoginActivity
3. Token phải bị xóa

---

## 🎓 Kiến Thức Quan Trọng

### 1. SharedPreferences (Lưu Trữ Chia Sẻ)
- Lưu dữ liệu nhỏ (token, settings - cài đặt)
- Dữ liệu tồn tại sau khi đóng app
- Không dùng cho dữ liệu lớn

### 2. Intent Flags (Cờ Intent)
```kotlin
intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
```
- `FLAG_ACTIVITY_NEW_TASK` (Cờ Tạo Task Mới): Tạo task mới
- `FLAG_ACTIVITY_CLEAR_TASK` (Cờ Xóa Task Cũ): Xóa task cũ
- Dùng khi logout để không thể quay lại màn hình cũ

### 3. Application Context (Ngữ Cảnh Ứng Dụng)
- Dùng để truy cập context trong ViewModel
- Không dùng Activity context trong ViewModel (gây memory leak - rò rỉ bộ nhớ)

---

## 🐛 Troubleshooting

### Lỗi: "Unresolved reference: Application" (Không Tìm Thấy Tham Chiếu Application)
- Thêm `import android.app.Application`

### Lỗi: "Cannot find Application class" (Không Tìm Thấy Lớp Application)
- Kiểm tra AndroidManifest.xml có `android:name=".CASApplication"`

### Lỗi: "Network error" (Lỗi Mạng)
- Kiểm tra BASE_URL (Base URL - URL Cơ Sở) trong ApiClient
- Kiểm tra INTERNET permission (Internet Permission - Quyền Internet) trong AndroidManifest.xml (Android Manifest XML - Tệp Kê Khai Android)

### Token không được lưu
- Kiểm tra SharedPreferences key (Khóa Lưu Trữ)
- Kiểm tra `apply()` (Áp Dụng) hoặc `commit()` (Cam Kết)

---

## 🚀 Bước Tiếp Theo (Nâng Cao)

1. **Refresh Token** (Refresh Token - Làm Mới Token): Tự động refresh token khi hết hạn
2. **Biometric Authentication** (Biometric Authentication - Xác Thực Sinh Trắc Học): Đăng nhập bằng vân tay
3. **Remember Me** (Remember Me - Nhớ Tôi): Lưu username
4. **Forgot Password** (Forgot Password - Quên Mật Khẩu): Quên mật khẩu
5. **Auto Login** (Auto Login - Tự Động Đăng Nhập): Tự động đăng nhập nếu token còn hợp lệ

---

Chúc bạn hoàn thành thử thách! 🎉

