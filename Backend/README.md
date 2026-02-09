# Room Rental Management System - Backend

Backend API cho hệ thống quản lý cho thuê phòng trọ, được xây dựng với Spring Boot 3.2.0, Java 17 và MySQL.

## 🛠 Công Nghệ Sử Dụng

- **Framework**: Spring Boot 3.2.0
- **Java Version**: 17
- **Build Tool**: Maven
- **Database**: MySQL 8.0+
- **Security**: Spring Security + JWT (JJWT 0.12.3)
- **ORM**: Spring Data JPA (Hibernate)

## 📋 Yêu Cầu Hệ Thống

- Java 17 hoặc cao hơn
- Maven 3.6+
- MySQL 8.0+
- IDE: IntelliJ IDEA / Eclipse / VS Code (khuyến nghị IntelliJ IDEA)

## 🚀 Cài Đặt và Chạy

### 1. Clone Repository

```bash
cd d:\Projects\SaleRoomManager\Backend
```

### 2. Cấu Hình Database

Tạo database MySQL:

```sql
CREATE DATABASE room_rental_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Hoặc chạy script SQL có sẵn:

```bash
mysql -u root -p < src/main/resources/schema.sql
```

### 3. Cấu Hình Application

Mở file `src/main/resources/application.properties` và cập nhật thông tin database:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/room_rental_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 4. Build và Chạy

```bash
# Build project
mvn clean install

# Chạy application
mvn spring-boot:run
```

Application sẽ chạy tại: `http://localhost:8081`

## 📁 Cấu Trúc Dự Án

```
Backend/
├── src/
│   ├── main/
│   │   ├── java/com/rental/api/
│   │   │   ├── config/          # Configuration classes
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/      # REST Controllers
│   │   │   │   └── BaseController.java
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── ApiResponse.java
│   │   │   │   ├── AuthResponse.java
│   │   │   │   └── LoginRequest.java
│   │   │   ├── model/           # Entity classes
│   │   │   │   ├── User.java
│   │   │   │   ├── Building.java
│   │   │   │   ├── Room.java
│   │   │   │   ├── RoomPosting.java
│   │   │   │   ├── RentalRequest.java
│   │   │   │   ├── TenantProfile.java
│   │   │   │   ├── Contract.java
│   │   │   │   └── Invoice.java
│   │   │   ├── repository/      # JPA Repositories
│   │   │   │   └── UserRepository.java
│   │   │   ├── security/        # Security & JWT
│   │   │   │   ├── JwtUtil.java
│   │   │   │   └── JwtAuthenticationFilter.java
│   │   │   ├── service/         # Business Logic
│   │   │   │   └── CustomUserDetailsService.java
│   │   │   └── RoomRentalApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── schema.sql
│   └── test/
├── pom.xml
└── README.md
```

## 🗄 Database Schema

Hệ thống bao gồm 8 bảng chính:

1. **users** - Quản lý người dùng (ADMIN, OWNER, SALE, TENANT)
2. **buildings** - Thông tin tòa nhà/khu trọ
3. **rooms** - Chi tiết phòng trọ
4. **room_postings** - Tin đăng cho thuê
5. **rental_requests** - Yêu cầu thuê/xem phòng
6. **tenant_profiles** - Hồ sơ người thuê
7. **contracts** - Hợp đồng thuê phòng
8. **invoices** - Hóa đơn thanh toán

## 🔐 Authentication & Authorization

### JWT Token

- **Access Token**: 15 phút
- **Refresh Token**: 30 ngày

### User Roles

- **ADMIN**: Quản trị viên hệ thống
- **OWNER**: Chủ nhà/Chủ tòa nhà
- **SALE**: Nhân viên kinh doanh
- **TENANT**: Người thuê phòng

### API Endpoints

#### Public Endpoints
- `POST /api/auth/login` - Đăng nhập
- `POST /api/auth/register` - Đăng ký
- `GET /api/public/**` - Public resources

#### Protected Endpoints
- `/api/admin/**` - ADMIN only
- `/api/owner/**` - OWNER, ADMIN
- `/api/sale/**` - SALE, ADMIN
- `/api/tenant/**` - TENANT, ADMIN

## 🧪 Testing

```bash
# Run tests
mvn test

# Run tests with coverage
mvn test jacoco:report
```

## 📝 API Response Format

Tất cả API responses đều follow format chuẩn:

```json
{
  "success": true,
  "message": "Success message",
  "data": { ... }
}
```

## 🔧 Development

### Hot Reload

Spring Boot DevTools đã được cấu hình để tự động reload khi có thay đổi code.

### Logging

Log level có thể điều chỉnh trong `application.properties`:

```properties
logging.level.com.rental.api=DEBUG
```

## 📚 Dependencies Chính

- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Security
- Spring Boot Starter Validation
- MySQL Connector
- JJWT (JWT Library)
- Lombok

## 🤝 Contributing

1. Tạo branch mới: `git checkout -b feature/your-feature`
2. Commit changes: `git commit -m 'Add some feature'`
3. Push to branch: `git push origin feature/your-feature`
4. Submit pull request

## 📄 License

This project is private and proprietary.

## 👥 Contact

- Developer: Your Name
- Email: your.email@example.com
