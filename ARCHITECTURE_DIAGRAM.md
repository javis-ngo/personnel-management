# Kiến trúc hệ thống Hiring Data Management

## Sơ đồ tổng quan

```mermaid
graph TB
    subgraph "Client Layer"
        A[Web Browser]
        B[Mobile App]
        C[API Client]
    end
    
    subgraph "Presentation Layer"
        D[WebController]
        E[AuthenticationController]
        F[HomeController]
    end
    
    subgraph "Template Engine"
        G[Thymeleaf Templates]
        H[Static Resources]
    end
    
    subgraph "Business Layer"
        I[AuthenticationService]
        J[AccountService]
        K[ValidationService]
    end
    
    subgraph "Data Layer"
        L[AccountRepository]
        M[InvalidTokenRepository]
        N[MongoDB]
    end
    
    subgraph "Security Layer"
        O[Spring Security]
        P[JWT Token Filter]
        Q[Password Encoder]
    end
    
    A --> D
    A --> G
    B --> E
    C --> E
    
    D --> I
    E --> I
    F --> D
    
    G --> H
    
    I --> L
    I --> M
    J --> L
    K --> I
    
    L --> N
    M --> N
    
    O --> P
    P --> Q
    O --> D
    O --> E
```

## Luồng xử lý đăng nhập

```mermaid
sequenceDiagram
    participant U as User
    participant W as WebController
    participant A as AuthenticationService
    participant R as AccountRepository
    participant S as Spring Security
    participant DB as MongoDB
    
    U->>W: GET /web/login
    W->>U: Return login page
    
    U->>W: POST /web/login (credentials)
    W->>A: login(credentials)
    A->>R: findByUsername(username)
    R->>DB: Query account
    DB->>R: Return account
    R->>A: Account data
    A->>A: Validate password
    A->>A: Generate JWT token
    A->>W: LoginResponse with token
    W->>W: Set cookie with token
    W->>U: Redirect to dashboard
    
    U->>W: GET /web/dashboard
    W->>S: Check authentication
    S->>S: Validate JWT token
    S->>W: Authentication success
    W->>U: Return dashboard page
```

## Cấu trúc thư mục

```
src/main/
├── java/com/concentrix/hiringdata/
│   ├── controller/
│   │   ├── AuthenticationController.java (API)
│   │   ├── WebController.java (Web UI)
│   │   └── HomeController.java (Root)
│   ├── service/
│   │   └── AuthenticationService.java
│   ├── model/
│   │   └── Account.java
│   ├── config/
│   │   └── SecurityConfig.java
│   └── dto/
│       ├── request/
│       └── response/
└── resources/
    ├── templates/
    │   ├── login.html
    │   ├── dashboard.html
    │   └── layout.html
    ├── static/
    │   ├── css/style.css
    │   └── js/
    │       ├── app.js
    │       └── dashboard.js
    └── application.yaml
```

## Công nghệ sử dụng

### Backend
- **Spring Boot 3.5.6**: Framework chính
- **Spring MVC**: Web framework
- **Spring Security**: Authentication & Authorization
- **Spring Data MongoDB**: Database access
- **Thymeleaf**: Template engine
- **JWT**: Token-based authentication

### Frontend
- **Bootstrap 5**: CSS framework
- **Font Awesome**: Icons
- **Chart.js**: Data visualization
- **Vanilla JavaScript**: Client-side logic

### Database
- **MongoDB**: NoSQL database
- **Reactive MongoDB**: Asynchronous data access

## Tính năng chính

### 1. Authentication System
- JWT-based authentication
- Cookie-based token storage
- Role-based access control (ADMIN, HR, PS)
- Password encryption với BCrypt

### 2. Web Interface
- Responsive design
- Modern UI/UX
- Real-time data updates
- Interactive charts và statistics

### 3. API Integration
- RESTful API endpoints
- Swagger documentation
- JSON response format
- Error handling

### 4. Security Features
- CSRF protection
- XSS prevention
- Secure cookie settings
- Input validation

## Mở rộng trong tương lai

### 1. Thêm tính năng
- Quản lý ứng viên
- Quản lý vị trí tuyển dụng
- Báo cáo thống kê
- Email notifications

### 2. Cải thiện UI/UX
- Dark mode
- Multi-language support
- Advanced filtering
- Export functionality

### 3. Performance
- Caching layer
- Database optimization
- CDN integration
- Lazy loading
