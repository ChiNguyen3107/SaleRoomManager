# Room Rental Management System - Frontend

Frontend application cho hệ thống quản lý cho thuê phòng trọ, được xây dựng với React 19, TypeScript và Vite.

## 🛠 Công Nghệ Sử Dụng

- **Framework**: React 19
- **Language**: TypeScript
- **Build Tool**: Vite
- **Styling**: TailwindCSS
- **State Management**: Zustand
- **Data Fetching**: TanStack Query v5
- **Form Handling**: React Hook Form + Zod
- **UI Components**: Radix UI
- **Icons**: Lucide React
- **Notifications**: Sonner

## 📋 Yêu Cầu Hệ Thống

- Node.js 18+ hoặc cao hơn
- npm 9+ hoặc yarn/pnpm
- Backend API đang chạy tại `http://localhost:8081`

## 🚀 Cài Đặt và Chạy

### 1. Cài Đặt Dependencies

```bash
cd d:\Projects\SaleRoomManager\Frontend
npm install
```

### 2. Chạy Development Server

```bash
npm run dev
```

Application sẽ chạy tại: `http://localhost:5173`

### 3. Build cho Production

```bash
npm run build
```

Build output sẽ nằm trong thư mục `dist/`

### 4. Preview Production Build

```bash
npm run preview
```

## 📁 Cấu Trúc Dự Án

```
Frontend/
├── public/              # Static assets
├── src/
│   ├── components/      # Reusable UI components
│   ├── pages/           # Page components
│   ├── services/        # API service functions
│   ├── store/           # Zustand stores
│   │   └── authStore.ts # Authentication state
│   ├── hooks/           # Custom React hooks
│   ├── types/           # TypeScript type definitions
│   │   ├── auth.types.ts
│   │   └── api.types.ts
│   ├── lib/             # Utility functions
│   │   ├── axios.ts     # Axios instance với interceptors
│   │   ├── queryClient.ts
│   │   └── utils.ts
│   ├── App.tsx          # Main app component
│   ├── main.tsx         # Entry point
│   └── index.css        # Global styles
├── index.html
├── package.json
├── tsconfig.json
├── vite.config.ts
├── tailwind.config.js
└── README.md
```

## 🎨 Design System

### Color Theme

- **Primary**: Blue (`hsl(217 91% 60%)`)
- **Background**: White / Dark (`hsl(0 0% 100%)` / `hsl(222.2 84% 4.9%)`)
- **Foreground**: Dark / White

### Dark Mode

Dark mode được hỗ trợ thông qua class `dark` trên root element.

```tsx
// Toggle dark mode
document.documentElement.classList.toggle('dark')
```

## 🔐 Authentication

### Auth Store (Zustand)

```tsx
import { useAuthStore } from '@/store/authStore'

function Component() {
  const { user, isAuthenticated, setAuth, logout } = useAuthStore()
  
  // Use auth state...
}
```

### API Calls với Axios

```tsx
import api from '@/lib/axios'

// GET request
const response = await api.get('/endpoint')

// POST request
const response = await api.post('/endpoint', data)

// JWT token tự động được attach vào headers
```

### Protected Routes

```tsx
import { Navigate } from 'react-router-dom'
import { useAuthStore } from '@/store/authStore'

function ProtectedRoute({ children }) {
  const { isAuthenticated } = useAuthStore()
  
  if (!isAuthenticated) {
    return <Navigate to="/login" replace />
  }
  
  return children
}
```

## 📡 API Integration

### Base URL

API base URL được cấu hình trong `vite.config.ts`:

```ts
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8081',
      changeOrigin: true,
    },
  },
}
```

### API Response Format

Tất cả API responses follow format:

```ts
{
  success: boolean
  message: string
  data: T
}
```

## 🧪 Development

### Hot Module Replacement (HMR)

Vite cung cấp HMR tự động. Code changes sẽ được reflect ngay lập tức.

### TypeScript

Project sử dụng strict mode TypeScript. Tất cả code phải type-safe.

### Linting

```bash
npm run lint
```

## 📦 Dependencies Chính

- **react**: ^19.0.0
- **react-router-dom**: ^6.21.0
- **zustand**: ^4.4.7
- **@tanstack/react-query**: ^5.14.2
- **axios**: ^1.6.2
- **react-hook-form**: ^7.49.2
- **zod**: ^3.22.4
- **tailwindcss**: ^3.3.6
- **lucide-react**: ^0.294.0
- **sonner**: ^1.2.3

## 🛣 Routing

- `/` - Home page
- `/login` - Login page
- `/register` - Register page
- `/dashboard` - Dashboard (Protected)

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
