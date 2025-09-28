# Cấu hình Security cho Personnel Management System

## Tổng quan
Đã thiết lập thành công cấu hình security với logic **trang index = trang login** mà không cần kiểm tra token ở controller level.

## 🏗️ Kiến trúc Security

### 1. **SecurityConfig.java**
- **Public Endpoints**: `/`, `/web/login`, `/web/`, `/auth/login`, `/auth/logout`, static resources
- **JWT Authentication**: Sử dụng OAuth2 Resource Server với custom JWT decoder
- **Cookie-based Auth**: Token được lưu trong cookie `access_token` với HttpOnly=true
- **Security Filter Chain**: Có logging và JWT Token Cookie Filter

### 2. **JwtAuthenticationEntryPoint.java**
- **Web Requests**: Redirect đến `/web/login` nếu chưa xác thực
- **API Requests**: Trả về 401 JSON response
- **Logging**: Ghi log các truy cập không được phép

### 3. **JwtTokenCookieFilter.java**
- **Token Extraction**: Lấy token từ cookie `access_token`
- **Header Injection**: Tự động thêm `Authorization: Bearer <token>` vào request
- **Fallback**: Nếu không có token trong cookie, tiếp tục filter chain

## 🎯 Logic Controllers

### **HomeController** (`/`)
```java
@GetMapping("/")
public String index() {
    // Kiểm tra authentication từ SecurityContext
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    
    if (authenticated) {
        return "redirect:/web/dashboard";  // Đã đăng nhập → Dashboard
    } else {
        return "redirect:/web/login";      // Chưa đăng nhập → Login
    }
}
```

### **WebController** (`/web/*`)
```java
@GetMapping({"/", "/login"})
public String loginPage() {
    // Kiểm tra authentication
    if (authenticated) {
        return "redirect:/web/dashboard";  // Đã đăng nhập → Dashboard
    } else {
        return "login";                    // Chưa đăng nhập → Hiển thị form login
    }
}

@GetMapping("/dashboard")
public String dashboard() {
    // Kiểm tra authentication
    if (!authenticated) {
        return "redirect:/web/login";      // Chưa đăng nhập → Login
    } else {
        return "dashboard";                // Đã đăng nhập → Dashboard
    }
}
```

### **AuthenticationController** (`/auth/*`)
- **API Endpoints**: Chỉ xử lý API calls
- **POST /auth/login**: Xử lý đăng nhập và trả về JSON
- **POST /auth/logout**: Xử lý đăng xuất
- **POST /auth/change-password**: Đổi mật khẩu

## 🔄 Flow hoạt động

### **Trường hợp 1: User chưa đăng nhập**
```
1. User truy cập "/" 
2. HomeController kiểm tra authentication → false
3. Redirect đến "/web/login"
4. WebController kiểm tra authentication → false  
5. Hiển thị trang login
6. User nhập thông tin và submit
7. POST "/web/login" → AuthenticationService.login()
8. JWT token được tạo và lưu vào cookie
9. Redirect đến "/web/dashboard"
10. WebController kiểm tra authentication → true
11. Hiển thị dashboard
```

### **Trường hợp 2: User đã đăng nhập**
```
1. User truy cập "/"
2. HomeController kiểm tra authentication → true
3. Redirect đến "/web/dashboard"
4. WebController kiểm tra authentication → true
5. Hiển thị dashboard
```

### **Trường hợp 3: User truy cập trực tiếp dashboard**
```
1. User truy cập "/web/dashboard"
2. WebController kiểm tra authentication
3. Nếu true → Hiển thị dashboard
4. Nếu false → Redirect đến "/web/login"
```

## 🛡️ Bảo mật

### **JWT Token Management**
- **Generation**: Tạo khi đăng nhập thành công
- **Storage**: Lưu trong cookie `access_token` với HttpOnly=true
- **Validation**: Tự động validate bởi Spring Security
- **Expiration**: 24 giờ (có thể cấu hình)

### **Authentication Flow**
- **Cookie-based**: Token được lưu trong cookie, không cần gửi qua header
- **Automatic**: JwtTokenCookieFilter tự động inject token vào request
- **Transparent**: Controller không cần xử lý token manually

### **Authorization**
- **Public Endpoints**: Không cần xác thực
- **Protected Endpoints**: Tự động redirect đến login nếu chưa xác thực
- **Role-based**: Có thể mở rộng với @PreAuthorize

## 📁 Cấu trúc Files

```
src/main/java/com/concentrix/hiringdata/
├── config/
│   ├── SecurityConfig.java              # Cấu hình Spring Security
│   ├── JwtAuthenticationEntryPoint.java # Xử lý unauthorized access
│   ├── JwtTokenCookieFilter.java        # Lấy token từ cookie
│   └── CustomJwtDecoder.java           # Decode JWT token
├── controller/
│   ├── HomeController.java              # Xử lý "/" với logic kiểm tra auth
│   ├── WebController.java               # Xử lý "/web/*" với logic kiểm tra auth
│   └── AuthenticationController.java    # API endpoints "/auth/*"
```

## 🚀 Cách sử dụng

### **1. Khởi động ứng dụng**
```bash
mvn spring-boot:run
```

### **2. Truy cập ứng dụng**
- **URL**: `http://localhost:8080`
- **Behavior**: Tự động redirect dựa trên trạng thái đăng nhập

### **3. Test các trường hợp**
- **Chưa đăng nhập**: `/` → `/web/login`
- **Đã đăng nhập**: `/` → `/web/dashboard`
- **Truy cập trực tiếp**: `/web/dashboard` → kiểm tra auth

## ✅ Lợi ích

1. **User Experience**: Trang index tự động hiển thị nội dung phù hợp
2. **Security**: Không cần kiểm tra token ở controller level
3. **Maintainability**: Logic authentication tập trung ở Security layer
4. **Flexibility**: Dễ dàng thêm/mở rộng các endpoint
5. **Performance**: Không có overhead từ việc kiểm tra token manual

## 🔧 Cấu hình Database

- **MySQL**: `localhost:3306/personnel_db`
- **Username**: `admin`
- **Password**: `admin`
- **Admin User**: `admin_ams@concentrix.com` / `Admin@1234`

---

**Trạng thái**: ✅ Hoàn thành
**Ngày tạo**: $(date)
**Phiên bản**: 2.0.0
