# 🏗️ Hướng Dẫn Khởi Tạo Cấu Trúc MVVM Trong Android

Tài liệu này sẽ hướng dẫn bạn từng bước cách setup một cấu trúc MVVM hoàn chỉnh trong Android project từ đầu.

---

## 📋 Mục Lục

1. [Tổng Quan MVVM](#tổng-quan-mvvm)
2. [Bước 1: Thêm Dependencies](#bước-1-thêm-dependencies)
3. [Bước 2: Tạo Cấu Trúc Thư Mục](#bước-2-tạo-cấu-trúc-thư-mục)
4. [Bước 3: Setup API Layer](#bước-3-setup-api-layer)
5. [Bước 4: Setup Repository Layer](#bước-4-setup-repository-layer)
6. [Bước 5: Setup ViewModel Layer](#bước-5-setup-viewmodel-layer)
7. [Bước 6: Setup UI Layer (Activity/Fragment)](#bước-6-setup-ui-layer)
8. [Ví Dụ Hoàn Chỉnh](#ví-dụ-hoàn-chỉnh)

---

## 🎯 Tổng Quan MVVM

**MVVM** = **Model** - **View** - **ViewModel**

```
┌─────────────┐
│    View     │  (Activity/Fragment - UI)
│  (Activity) │
└──────┬──────┘
       │ observe
       ↓
┌─────────────┐
│  ViewModel  │  (Logic xử lý, quản lý state)
└──────┬──────┘
       │ gọi
       ↓
┌─────────────┐
│ Repository  │  (Xử lý dữ liệu)
└──────┬──────┘
       │ gọi
       ↓
┌─────────────┐
│  API/DB     │  (Nguồn dữ liệu)
└─────────────┘
```

**Lợi ích:**
- ✅ Tách biệt logic và UI
- ✅ Dễ test
- ✅ Dễ maintain
- ✅ Code có tổ chức

---

## 📦 Bước 1: Thêm Dependencies

### File: `app/build.gradle.kts`

```kotlin
dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    
    // ViewModel & LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.activity:activity-ktx:1.8.2")
    
    // Coroutines (Async programming)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    
    // Retrofit (Gọi API)
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    
    // Gson (Parse JSON)
    implementation("com.google.code.gson:gson:2.10.1")
}
```

**Giải thích:**
- **lifecycle-viewmodel-ktx**: ViewModel và LiveData
- **kotlinx-coroutines**: Async programming
- **retrofit**: Gọi HTTP API
- **gson**: Convert JSON ↔ Object

---

## 🧠 Cách Nhớ Dependencies (Mẹo Học Thuộc)

### 1. **Nhóm Theo Chức Năng** (Dễ nhớ nhất!)

```
📱 Core Android (Luôn cần)
   → core-ktx, appcompat

🧠 ViewModel & LiveData (MVVM)
   → lifecycle-viewmodel-ktx
   → lifecycle-livedata-ktx
   → activity-ktx

⚡ Coroutines (Async)
   → kotlinx-coroutines-android
   → kotlinx-coroutines-core

🌐 Retrofit (API)
   → retrofit2:retrofit
   → retrofit2:converter-gson
   → okhttp3:logging-interceptor

📄 Gson (JSON)
   → gson
```

### 2. **Quy Tắc Đặt Tên** (Giúp đoán được tên)

- **AndroidX**: `androidx.[package].[name]-ktx`
  - Ví dụ: `androidx.lifecycle.viewmodel-ktx`
  
- **KotlinX**: `org.jetbrains.kotlinx:kotlinx-[name]`
  - Ví dụ: `kotlinx-coroutines-android`
  
- **Square (Retrofit)**: `com.squareup.[library]:[name]`
  - Ví dụ: `com.squareup.retrofit2:retrofit`
  
- **Google**: `com.google.code.[name]`
  - Ví dụ: `com.google.code.gson`

### 3. **Công Thức Nhớ**

```
MVVM = ViewModel + LiveData + Activity
API = Retrofit + Converter + Interceptor
Async = Coroutines (android + core)
```

### 4. **Mẹo Thực Tế**

✅ **Không cần nhớ version số** - Android Studio tự suggest version mới nhất
✅ **Nhớ pattern, không nhớ chi tiết** - Biết tên library là đủ
✅ **Dùng Android Studio** - Gõ tên library, IDE sẽ suggest

---

## ⚡ Cách Thêm Nhanh Dependencies

### Cách 1: Dùng Project Structure Dialog ⭐ (Dễ nhất cho người mới!)

1. **Mở Project Structure:**
   - **File → Project Structure** (hoặc `Ctrl+Alt+Shift+S` / `Cmd+;` trên Mac)
   - Hoặc click vào icon **"Project Structure"** trên toolbar

2. **Chọn module:**
   - Bên trái: Chọn **"app"** (hoặc module bạn muốn thêm dependencies)

3. **Chọn Dependencies tab:**
   - Bên trên: Click tab **"Dependencies"**

4. **Thêm dependency:**
   - Click dấu **"+"** ở trên cùng
   - Chọn **"Library Dependency"**
   - Gõ tên library (ví dụ: `retrofit`)
   - Chọn version từ danh sách
   - Click **"Add"**

5. **Apply & Sync:**
   - Click **"Apply"** → **"OK"**
   - Android Studio tự động sync Gradle

**Ví dụ:**
- Gõ `retrofit` → Chọn `com.squareup.retrofit2:retrofit:2.9.0`
- Gõ `lifecycle` → Chọn `androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0`

**Ưu điểm:**
- ✅ UI trực quan, dễ dùng
- ✅ Tự động suggest version
- ✅ Không cần nhớ cú pháp
- ✅ Xem được tất cả dependencies hiện có

### Cách 2: Dùng Android Studio Dependency Assistant (Trong build.gradle.kts)

1. **Mở file `build.gradle.kts`**
2. **Click vào tab "Dependencies"** ở trên cùng (bên cạnh "Code")
3. **Click dấu "+"** → Search library name
4. **Chọn version** → Click "Add"
5. **Sync Gradle**

**Ví dụ:**
- Gõ "retrofit" → Chọn `retrofit2:retrofit`
- Gõ "lifecycle" → Chọn `lifecycle-viewmodel-ktx`

### Cách 2: Copy Template Nhanh (Nhanh nhất!)

**Tạo file template:** `dependencies_template.txt`

```kotlin
// MVVM Dependencies Template - Copy vào build.gradle.kts

dependencies {
    // Core Android
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    
    // ViewModel & LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.activity:activity-ktx:1.8.2")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    
    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    
    // Gson
    implementation("com.google.code.gson:gson:2.10.1")
}
```

**Cách dùng:**
1. Copy toàn bộ block trên
2. Paste vào `build.gradle.kts` trong `dependencies { }`
3. Sync Gradle

### Cách 3: Dùng Live Template (Android Studio)

1. **File → Settings → Editor → Live Templates**
2. **Tạo template mới:**
   - Abbreviation: `mvvm`
   - Description: "MVVM Dependencies"
   - Template text: (Paste code trên)
3. **Gõ `mvvm` + Tab** → Tự động insert!

### Cách 4: Dùng Snippet Extension

**Tạo file:** `.idea/liveTemplates/MVVM.xml`

```xml
<templateSet group="Android">
  <template name="mvvm-deps" value="// MVVM Dependencies&#10;implementation(&quot;androidx.lifecycle:lifecycle-viewmodel-ktx:$VERSION$&quot;)&#10;implementation(&quot;androidx.lifecycle:lifecycle-livedata-ktx:$VERSION$&quot;)&#10;implementation(&quot;org.jetbrains.kotlinx:kotlinx-coroutines-android:$VERSION$&quot;)&#10;implementation(&quot;com.squareup.retrofit2:retrofit:$VERSION$&quot;)" description="MVVM Dependencies" toReformat="false" toShortenFQNames="true">
    <variable name="VERSION" expression="" defaultValue="" alwaysStopAt="true" />
  </template>
</templateSet>
```

---

## 📋 Checklist Dependencies Theo Feature

### ✅ Feature Cơ Bản (Chỉ UI)
```kotlin
implementation("androidx.core:core-ktx")
implementation("androidx.appcompat:appcompat")
```

### ✅ Feature MVVM (UI + Logic)
```kotlin
// Thêm vào trên
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx")
implementation("androidx.lifecycle:lifecycle-livedata-ktx")
implementation("androidx.activity:activity-ktx")
```

### ✅ Feature Async (Gọi API)
```kotlin
// Thêm vào trên
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core")
```

### ✅ Feature API (HTTP Request)
```kotlin
// Thêm vào trên
implementation("com.squareup.retrofit2:retrofit")
implementation("com.squareup.retrofit2:converter-gson")
implementation("com.squareup.okhttp3:logging-interceptor")
implementation("com.google.code.gson:gson")
```

---

## 🎯 Mẹo Nhớ Theo Tình Huống

### Khi nào cần dependency nào?

| Tình huống | Cần dependency nào? |
|------------|---------------------|
| Làm UI đơn giản | `core-ktx`, `appcompat` |
| Dùng ViewModel | `lifecycle-viewmodel-ktx` |
| Dùng LiveData | `lifecycle-livedata-ktx` |
| Gọi API | `retrofit`, `converter-gson` |
| Làm async | `kotlinx-coroutines-android` |
| Parse JSON | `gson` hoặc `converter-gson` |

### Quy Tắc Vàng:

```
1. Core Android → Luôn cần
2. ViewModel → Khi có logic phức tạp
3. Coroutines → Khi gọi API/DB
4. Retrofit → Khi gọi HTTP API
5. Gson → Khi parse JSON
```

---

## 💡 Pro Tips

1. **Không cần nhớ version** - Android Studio tự suggest
2. **Dùng Dependency Assistant** - Nhanh và chính xác nhất
3. **Tạo template file** - Copy/paste khi cần
4. **Nhớ pattern, không nhớ chi tiết** - Biết tên library là đủ
5. **Google khi quên** - "android mvvm dependencies" → Tìm ngay

---

## 🔗 Tài Liệu Tham Khảo Nhanh

- **AndroidX Libraries**: https://developer.android.com/jetpack/androidx/versions
- **Retrofit**: https://square.github.io/retrofit/
- **Coroutines**: https://kotlinlang.org/docs/coroutines-overview.html

**Tip:** Bookmark các link trên để tra cứu nhanh!

---

## 📁 Bước 2: Tạo Cấu Trúc Thư Mục

Tạo các package và thư mục sau:

```
app/src/main/java/com/example/yourapp/
├── api/                          # API Layer
│   ├── ApiClient.kt             # Retrofit client
│   └── YourApiService.kt        # API endpoints
│
├── data/                        # Data Layer
│   ├── api/
│   │   └── dto/                 # Data Transfer Objects
│   │       ├── RequestDto.kt
│   │       └── ResponseDto.kt
│   └── repository/
│       └── YourRepository.kt    # Repository implementation
│
├── domain/                      # Domain Layer (Optional)
│   └── model/
│       └── YourModel.kt         # Domain models
│
└── ui/                          # UI Layer
    └── viewmodel/
        └── YourViewModel.kt     # ViewModel
```

**Cách tạo:**
1. Right-click vào package `com.example.yourapp`
2. New → Package
3. Đặt tên theo cấu trúc trên

---

## 🌐 Bước 3: Setup API Layer

### 3.1. Tạo DTO (Data Transfer Object)

**File:** `data/api/dto/UserRequestDto.kt`

```kotlin
package com.example.yourapp.data.api.dto

data class UserRequestDto(
    val username: String,
    val password: String
)
```

**File:** `data/api/dto/UserResponseDto.kt`

```kotlin
package com.example.yourapp.data.api.dto

data class UserResponseDto(
    val id: String,
    val username: String,
    val email: String,
    val token: String
)
```

**Giải thích:**
- DTO = Data Transfer Object
- Dùng để chuyển đổi JSON ↔ Object
- RequestDto: Dữ liệu gửi lên server
- ResponseDto: Dữ liệu nhận từ server

### 3.2. Tạo API Service Interface

**File:** `api/YourApiService.kt`

```kotlin
package com.example.yourapp.api

import com.example.yourapp.data.api.dto.UserRequestDto
import com.example.yourapp.data.api.dto.UserResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface YourApiService {
    
    // GET request - Lấy dữ liệu
    @GET("/api/users")
    suspend fun getUsers(): Response<List<UserResponseDto>>
    
    // POST request - Gửi dữ liệu
    @POST("/api/login")
    suspend fun login(
        @Body request: UserRequestDto
    ): Response<UserResponseDto>
}
```

**Giải thích:**
- `@GET`, `@POST`: HTTP method
- `suspend`: Hàm async (phải gọi trong coroutine)
- `@Body`: Dữ liệu trong body của request
- `Response<T>`: Response từ server

### 3.3. Tạo ApiClient (Retrofit Client)

**File:** `api/ApiClient.kt`

```kotlin
package com.example.yourapp.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    
    // Base URL của API
    private const val BASE_URL = "https://your-api.com"
    
    // Tạo OkHttpClient với logging
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY  // Log request/response
        })
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
    
    // Tạo Retrofit instance
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    // Tạo API service instance
    val yourApiService: YourApiService = retrofit.create(YourApiService::class.java)
}
```

**Giải thích:**
- `BASE_URL`: URL gốc của API
- `OkHttpClient`: HTTP client với logging
- `Retrofit`: Tạo API service từ interface
- `GsonConverterFactory`: Convert JSON ↔ Object

---

## 🔄 Bước 4: Setup Repository Layer

**File:** `data/repository/YourRepository.kt`

```kotlin
package com.example.yourapp.data.repository

import com.example.yourapp.api.ApiClient
import com.example.yourapp.data.api.dto.UserRequestDto
import com.example.yourapp.data.api.dto.UserResponseDto

class YourRepository {
    
    /**
     * Login user
     * @return Result chứa UserResponseDto nếu thành công, hoặc Exception nếu lỗi
     */
    suspend fun login(request: UserRequestDto): Result<UserResponseDto> {
        return try {
            // Gọi API
            val response = ApiClient.yourApiService.login(request)
            
            // Kiểm tra kết quả
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response body is null"))
                }
            } else {
                // Lỗi từ server (400, 401, 500, v.v.)
                val errorMessage = response.errorBody()?.string() 
                    ?: "Unknown error (${response.code()})"
                Result.failure(Exception(errorMessage))
            }
        } catch (e: Exception) {
            // Lỗi kết nối (mạng, timeout, v.v.)
            Result.failure(Exception("Connection error: ${e.message}"))
        }
    }
    
    /**
     * Get list of users
     */
    suspend fun getUsers(): Result<List<UserResponseDto>> {
        return try {
            val response = ApiClient.yourApiService.getUsers()
            
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Response body is null"))
                }
            } else {
                Result.failure(Exception("Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Connection error: ${e.message}"))
        }
    }
}
```

**Giải thích:**
- Repository xử lý logic dữ liệu
- Gọi API qua ApiClient
- Xử lý response và error
- Trả về `Result<T>` (Success hoặc Failure)

---

## 🧠 Bước 5: Setup ViewModel Layer

**File:** `ui/viewmodel/YourViewModel.kt`

```kotlin
package com.example.yourapp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yourapp.data.api.dto.UserRequestDto
import com.example.yourapp.data.api.dto.UserResponseDto
import com.example.yourapp.data.repository.YourRepository
import kotlinx.coroutines.launch

class YourViewModel(
    private val repository: YourRepository = YourRepository()
) : ViewModel() {
    
    // State cho Login
    private val _loginState = MutableLiveData<LoginUiState>()
    val loginState: LiveData<LoginUiState> = _loginState
    
    // State cho Users List
    private val _usersState = MutableLiveData<UsersUiState>()
    val usersState: LiveData<UsersUiState> = _usersState
    
    /**
     * Login function
     */
    fun login(username: String, password: String) {
        // Set loading state
        _loginState.value = LoginUiState.Loading
        
        // Gọi API trong coroutine
        viewModelScope.launch {
            val request = UserRequestDto(username, password)
            val result = repository.login(request)
            
            // Xử lý kết quả
            result.onSuccess { user ->
                _loginState.value = LoginUiState.Success(user)
            }.onFailure { error ->
                _loginState.value = LoginUiState.Error(error.message ?: "Unknown error")
            }
        }
    }
    
    /**
     * Get users list
     */
    fun getUsers() {
        _usersState.value = UsersUiState.Loading
        
        viewModelScope.launch {
            val result = repository.getUsers()
            
            result.onSuccess { users ->
                _usersState.value = UsersUiState.Success(users)
            }.onFailure { error ->
                _usersState.value = UsersUiState.Error(error.message ?: "Unknown error")
            }
        }
    }
    
    /**
     * Reset login state
     */
    fun resetLoginState() {
        _loginState.value = LoginUiState.Initial
    }
}

// UI States cho Login
sealed class LoginUiState {
    object Initial : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val user: UserResponseDto) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

// UI States cho Users List
sealed class UsersUiState {
    object Initial : UsersUiState()
    object Loading : UsersUiState()
    data class Success(val users: List<UserResponseDto>) : UsersUiState()
    data class Error(val message: String) : UsersUiState()
}
```

**Giải thích:**
- `ViewModel`: Quản lý logic và state
- `MutableLiveData`: State có thể thay đổi (private)
- `LiveData`: State chỉ đọc (public)
- `viewModelScope.launch`: Chạy coroutine
- `sealed class`: Định nghĩa các state có thể có

---

## 🎨 Bước 6: Setup UI Layer (Activity)

**File:** `ui/activity/LoginActivity.kt`

```kotlin
package com.example.yourapp.ui.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.example.yourapp.R
import com.example.yourapp.ui.viewmodel.LoginUiState
import com.example.yourapp.ui.viewmodel.YourViewModel

class LoginActivity : AppCompatActivity() {
    
    // Khởi tạo ViewModel
    private val viewModel: YourViewModel by viewModels()
    
    // UI Components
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
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()
            
            if (username.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            // Gọi ViewModel
            viewModel.login(username, password)
        }
        
        // Quan sát (observe) login state
        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginUiState.Initial -> {
                    // Trạng thái ban đầu - không làm gì
                    progressBar.visibility = android.view.View.GONE
                    btnLogin.isEnabled = true
                }
                is LoginUiState.Loading -> {
                    // Đang loading
                    progressBar.visibility = android.view.View.VISIBLE
                    btnLogin.isEnabled = false
                }
                is LoginUiState.Success -> {
                    // Thành công
                    progressBar.visibility = android.view.View.GONE
                    btnLogin.isEnabled = true
                    Toast.makeText(this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
                    
                    // Lưu user info hoặc chuyển màn hình
                    // saveUserInfo(state.user)
                    // navigateToHome()
                    
                    // Reset state
                    viewModel.resetLoginState()
                }
                is LoginUiState.Error -> {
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
}
```

**Giải thích:**
- `by viewModels()`: Tự động tạo ViewModel
- `observe()`: Quan sát thay đổi của LiveData
- `when`: Xử lý các state khác nhau
- UI tự động update khi state thay đổi

---

## 📝 Ví Dụ Hoàn Chỉnh: Feature "Get Users List"

### 1. API Service

```kotlin
@GET("/api/users")
suspend fun getUsers(): Response<List<UserResponseDto>>
```

### 2. Repository

```kotlin
suspend fun getUsers(): Result<List<UserResponseDto>> {
    return try {
        val response = ApiClient.yourApiService.getUsers()
        if (response.isSuccessful && response.body() != null) {
            Result.success(response.body()!!)
        } else {
            Result.failure(Exception("Error: ${response.code()}"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}
```

### 3. ViewModel

```kotlin
fun getUsers() {
    _usersState.value = UsersUiState.Loading
    viewModelScope.launch {
        repository.getUsers()
            .onSuccess { users ->
                _usersState.value = UsersUiState.Success(users)
            }
            .onFailure { error ->
                _usersState.value = UsersUiState.Error(error.message ?: "Unknown error")
            }
    }
}
```

### 4. Activity

```kotlin
viewModel.usersState.observe(this) { state ->
    when (state) {
        is UsersUiState.Loading -> showLoading()
        is UsersUiState.Success -> showUsers(state.users)
        is UsersUiState.Error -> showError(state.message)
    }
}
```

---

## ✅ Checklist Setup MVVM

- [ ] **1. Thêm dependencies** vào `build.gradle.kts`
  - Lifecycle (ViewModel, LiveData)
  - Coroutines
  - Retrofit
  - Gson

- [ ] **2. Tạo cấu trúc thư mục**
  - `api/` - API layer
  - `data/api/dto/` - DTOs
  - `data/repository/` - Repositories
  - `ui/viewmodel/` - ViewModels

- [ ] **3. Setup API Layer**
  - Tạo DTOs (Request, Response)
  - Tạo API Service interface
  - Tạo ApiClient

- [ ] **4. Setup Repository**
  - Tạo Repository class
  - Implement các hàm gọi API
  - Xử lý error và trả về Result

- [ ] **5. Setup ViewModel**
  - Tạo ViewModel class
  - Tạo LiveData states
  - Implement các hàm gọi Repository
  - Xử lý Success/Failure

- [ ] **6. Setup Activity/Fragment**
  - Khởi tạo ViewModel
  - Observe LiveData states
  - Update UI dựa trên state
  - Xử lý user interactions

---

## 🎓 Best Practices

### 1. Naming Convention

```kotlin
// DTOs
UserRequestDto, UserResponseDto

// Repository
UserRepository

// ViewModel
UserViewModel

// UI States
LoginUiState, UsersUiState
```

### 2. Error Handling

```kotlin
// Luôn xử lý lỗi
try {
    // API call
} catch (e: Exception) {
    Result.failure(e)
}
```

### 3. State Management

```kotlin
// Private MutableLiveData
private val _state = MutableLiveData<State>()

// Public LiveData
val state: LiveData<State> = _state
```

### 4. Coroutines

```kotlin
// Luôn dùng viewModelScope
viewModelScope.launch {
    // API call
}
```

---

## 🚀 Quick Start Template

### Tạo Feature Mới (5 bước)

1. **DTO**: Tạo RequestDto và ResponseDto
2. **API Service**: Thêm endpoint vào interface
3. **Repository**: Viết hàm gọi API
4. **ViewModel**: Viết hàm và state
5. **Activity**: Observe state và update UI

---

## 📚 Tài Liệu Tham Khảo

- [Android Architecture Components](https://developer.android.com/topic/architecture)
- [Retrofit Documentation](https://square.github.io/retrofit/)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [LiveData Guide](https://developer.android.com/topic/libraries/architecture/livedata)

---

## ❓ FAQ

**Q: Tại sao dùng Repository?**
A: Repository tách biệt logic dữ liệu, có thể đổi từ API sang Database mà không ảnh hưởng ViewModel.

**Q: Khi nào dùng suspend function?**
A: Khi gọi API, database, hoặc bất kỳ thao tác async nào.

**Q: LiveData vs Flow?**
A: LiveData đơn giản hơn, Flow mạnh mẽ hơn. Dự án này dùng LiveData.

**Q: Làm sao test ViewModel?**
A: Dùng Mock Repository và test các state.

---

Chúc bạn setup thành công! 🎉

