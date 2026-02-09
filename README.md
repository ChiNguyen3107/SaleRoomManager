# Room Rental Management System

Hệ thống quản lý cho thuê phòng trọ hiện đại, được xây dựng với kiến trúc Fullstack: **Spring Boot Backend** + **React TypeScript Frontend**.

## 📋 Tổng Quan

Hệ thống cung cấp giải pháp toàn diện cho việc quản lý cho thuê phòng trọ, bao gồm:

- 🏢 Quản lý tòa nhà và phòng trọ
- 📝 Đăng tin cho thuê
- 👥 Quản lý người dùng (Admin, Owner, Sale, Tenant)
- 📄 Quản lý hợp đồng
- 💰 Quản lý hóa đơn và thanh toán
- 🔐 Authentication & Authorization với JWT

## 🛠 Tech Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: MySQL 8.0+
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA (Hibernate)

### Frontend
- **Framework**: React 19
- **Language**: TypeScript
- **Build Tool**: Vite
- **Styling**: TailwindCSS
- **State Management**: Zustand
- **Data Fetching**: TanStack Query v5
- **Form Handling**: React Hook Form + Zod
- **UI Components**: Radix UI

## 📁 Cấu Trúc Dự Án

```
SaleRoomManager/
├── Backend/                 # Spring Boot API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/rental/api/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── model/
│   │   │   │   ├── repository/
│   │   │   │   ├── security/
│   │   │   │   └── service/
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── schema.sql
│   │   └── test/
│   ├── pom.xml
│   └── README.md
│
└── Frontend/                # React TypeScript App
    ├── src/
    │   ├── components/
    │   ├── pages/
    │   ├── services/
    │   ├── store/
    │   ├── hooks/
    │   ├── types/
    │   ├── lib/
    │   ├── App.tsx
    │   ├── main.tsx
    │   └── index.css
    ├── package.json
    ├── vite.config.ts
    ├── tailwind.config.js
    └── README.md
```

## 🚀 Quick Start

### Prerequisites

- Java 17+
- Maven 3.6+
- Node.js 18+
- MySQL 8.0+

### 1. Setup Database

```sql
CREATE DATABASE room_rental_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Hoặc chạy script SQL:

```bash
mysql -u root -p < Backend/src/main/resources/schema.sql
```

### 2. Setup Backend

```bash
cd Backend

# Cập nhật database credentials trong application.properties
# spring.datasource.username=root
# spring.datasource.password=your_password

# Build và chạy
mvn clean install
mvn spring-boot:run
```

Backend sẽ chạy tại: `http://localhost:8081`

### 3. Setup Frontend

```bash
cd Frontend

# Cài đặt dependencies
npm install

# Chạy dev server
npm run dev
```

Frontend sẽ chạy tại: `http://localhost:5173`

## 🗄 Database Schema

Hệ thống bao gồm 8 bảng chính:

1. **users** - Quản lý người dùng với 4 roles (ADMIN, OWNER, SALE, TENANT)
2. **buildings** - Thông tin tòa nhà/khu trọ
3. **rooms** - Chi tiết phòng trọ
4. **room_postings** - Tin đăng cho thuê
5. **rental_requests** - Yêu cầu thuê/xem phòng
6. **tenant_profiles** - Hồ sơ người thuê
7. **contracts** - Hợp đồng thuê phòng
8. **invoices** - Hóa đơn thanh toán

## 🔐 Authentication

### Default Admin Account

```
Email: admin@rental.com
Password: admin123
```

### JWT Tokens

- **Access Token**: 15 phút
- **Refresh Token**: 30 ngày

### User Roles

- **ADMIN**: Quản trị viên hệ thống
- **OWNER**: Chủ nhà/Chủ tòa nhà
- **SALE**: Nhân viên kinh doanh
- **TENANT**: Người thuê phòng

## 📡 API Endpoints

### Public Endpoints
- `POST /api/auth/login` - Đăng nhập
- `POST /api/auth/register` - Đăng ký
- `POST /api/auth/refresh` - Refresh token

### Protected Endpoints
- `/api/admin/**` - ADMIN only
- `/api/owner/**` - OWNER, ADMIN
- `/api/sale/**` - SALE, ADMIN
- `/api/tenant/**` - TENANT, ADMIN

## 🎨 Design System

### Color Theme
- **Primary**: Blue (`hsl(217 91% 60%)`)
- **Dark Mode**: Supported

### Responsive Design
- Mobile-first approach
- Breakpoints: sm, md, lg, xl, 2xl

## 📚 Documentation

- [Backend README](./Backend/README.md) - Chi tiết về Backend API
- [Frontend README](./Frontend/README.md) - Chi tiết về Frontend App

## 🧪 Testing

### Backend
```bash
cd Backend
mvn test
```

### Frontend
```bash
cd Frontend
npm run lint
```

## 🔧 Development

### Backend Hot Reload
Spring Boot DevTools được cấu hình để tự động reload.

### Frontend HMR
Vite cung cấp Hot Module Replacement tự động.

## 📝 API Response Format

Tất cả API responses follow format chuẩn:

```json
{
  "success": true,
  "message": "Success message",
  "data": { ... }
}
```

## 🤝 Contributing

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is private and proprietary.

## 👥 Team

- **Developer**: Your Name
- **Email**: your.email@example.com

## 🙏 Acknowledgments

- Spring Boot Team
- React Team
- TailwindCSS Team
- All open-source contributors

---

**Built with ❤️ using Spring Boot & React**
