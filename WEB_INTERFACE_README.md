# Hiring Data Management - Web Interface

## Tổng quan

Dự án đã được mở rộng để hỗ trợ giao diện web theo quy chuẩn Spring MVC với Thymeleaf template engine.

## Cấu trúc giao diện

### 1. Controllers
- **HomeController**: Xử lý root path và redirect
- **WebController**: Xử lý các trang web chính (login, dashboard, logout)
- **AuthenticationController**: API endpoints cho authentication

### 2. Templates (Thymeleaf)
- **login.html**: Trang đăng nhập với giao diện hiện đại
- **dashboard.html**: Trang dashboard chính với thống kê và biểu đồ
- **layout.html**: Template chung cho các trang

### 3. Static Resources
- **css/style.css**: CSS tùy chỉnh cho toàn bộ ứng dụng
- **js/app.js**: JavaScript chung và utilities
- **js/dashboard.js**: JavaScript cho dashboard

## Tính năng chính

### Trang đăng nhập (`/web/login`)
- Giao diện responsive với Bootstrap 5
- Form validation với Thymeleaf
- Toggle hiển thị mật khẩu
- Thông báo lỗi/thành công
- Thiết kế hiện đại với gradient background

### Trang Dashboard (`/web/dashboard`)
- Thống kê tổng quan với cards
- Biểu đồ xu hướng ứng tuyển (Chart.js)
- Biểu đồ phân bố phòng ban (Doughnut chart)
- Timeline hoạt động gần đây
- Danh sách vị trí hot
- Navigation bar với dropdown user menu

### Bảo mật
- Tích hợp với Spring Security
- JWT authentication với cookie
- Role-based access control
- Redirect tự động dựa trên trạng thái đăng nhập

## Cấu hình

### Dependencies đã thêm
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
```

### Cấu hình Thymeleaf
```yaml
spring:
  thymeleaf:
    prefix: classpath:/templates/
    suffix: .html
    mode: HTML
    encoding: UTF-8
    cache: false
```

### Security Configuration
- Public endpoints bao gồm `/web/login`, `/web/`, static resources
- JWT authentication cho các trang protected
- Cookie-based token storage

## Cách sử dụng

### 1. Chạy ứng dụng
```bash
mvn spring-boot:run
```

### 2. Truy cập giao diện
- **Trang chủ**: http://localhost:8080/
- **Đăng nhập**: http://localhost:8080/web/login
- **Dashboard**: http://localhost:8080/web/dashboard (cần đăng nhập)

### 3. API Documentation
- **Swagger UI**: http://localhost:8080/swagger-ui.html

## Tính năng nâng cao

### JavaScript Features
- **Utils**: Các utility functions (toast, format, debounce)
- **FormValidation**: Validation helpers
- **API**: HTTP request helpers
- **Dashboard**: Real-time updates simulation

### CSS Features
- Responsive design
- Modern gradient backgrounds
- Smooth animations
- Custom scrollbar
- Loading states

### Thymeleaf Features
- Template inheritance
- Form binding
- Conditional rendering
- Internationalization ready

## Mở rộng

### Thêm trang mới
1. Tạo method trong `WebController` hoặc controller mới
2. Tạo template HTML trong `src/main/resources/templates/`
3. Cập nhật navigation nếu cần

### Thêm tính năng
1. Tạo service layer cho business logic
2. Tạo DTO cho data transfer
3. Cập nhật security configuration nếu cần

## Lưu ý

- Đảm bảo MongoDB đang chạy trước khi start ứng dụng
- Cấu hình JWT key trong `application.yaml`
- Static resources được serve từ `/static/` directory
- Templates sử dụng UTF-8 encoding

## Troubleshooting

### Lỗi thường gặp
1. **404 Not Found**: Kiểm tra mapping URL và template path
2. **Template không load**: Kiểm tra Thymeleaf configuration
3. **CSS/JS không load**: Kiểm tra static resource mapping
4. **Authentication fail**: Kiểm tra JWT configuration và database

### Debug
- Enable debug logging cho Thymeleaf
- Kiểm tra browser console cho JavaScript errors
- Sử dụng Spring Boot Actuator để monitor
