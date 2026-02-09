import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { useAuthStore } from '@/store/authStore'

/**
 * Main App Component
 * Quản lý routing và authentication
 */
function App() {
    const { user } = useAuthStore()

    return (
        <BrowserRouter>
            <div className="min-h-screen bg-background">
                <Routes>
                    {/* Public Routes */}
                    <Route path="/" element={<HomePage />} />
                    <Route path="/login" element={<LoginPage />} />
                    <Route path="/register" element={<RegisterPage />} />

                    {/* Protected Routes - Sẽ implement sau */}
                    <Route
                        path="/dashboard"
                        element={
                            user ? <DashboardPage /> : <Navigate to="/login" replace />
                        }
                    />

                    {/* 404 Page */}
                    <Route path="*" element={<NotFoundPage />} />
                </Routes>
            </div>
        </BrowserRouter>
    )
}

// Placeholder Components - Sẽ implement sau
function HomePage() {
    return (
        <div className="flex items-center justify-center min-h-screen">
            <div className="text-center">
                <h1 className="text-4xl font-bold text-primary mb-4">
                    Room Rental Management System
                </h1>
                <p className="text-muted-foreground mb-8">
                    Hệ thống quản lý cho thuê phòng trọ hiện đại
                </p>
                <div className="space-x-4">
                    <a
                        href="/login"
                        className="inline-block px-6 py-3 bg-primary text-primary-foreground rounded-lg hover:opacity-90 transition"
                    >
                        Đăng nhập
                    </a>
                    <a
                        href="/register"
                        className="inline-block px-6 py-3 border border-primary text-primary rounded-lg hover:bg-primary/10 transition"
                    >
                        Đăng ký
                    </a>
                </div>
            </div>
        </div>
    )
}

function LoginPage() {
    return (
        <div className="flex items-center justify-center min-h-screen">
            <div className="w-full max-w-md p-8 bg-card rounded-lg shadow-lg">
                <h2 className="text-2xl font-bold mb-6">Đăng nhập</h2>
                <p className="text-muted-foreground">Login form sẽ được implement sau</p>
            </div>
        </div>
    )
}

function RegisterPage() {
    return (
        <div className="flex items-center justify-center min-h-screen">
            <div className="w-full max-w-md p-8 bg-card rounded-lg shadow-lg">
                <h2 className="text-2xl font-bold mb-6">Đăng ký</h2>
                <p className="text-muted-foreground">Register form sẽ được implement sau</p>
            </div>
        </div>
    )
}

function DashboardPage() {
    const { user } = useAuthStore()
    return (
        <div className="p-8">
            <h1 className="text-3xl font-bold mb-4">Dashboard</h1>
            <p className="text-muted-foreground">
                Xin chào, {user?.fullName}! Role: {user?.role}
            </p>
        </div>
    )
}

function NotFoundPage() {
    return (
        <div className="flex items-center justify-center min-h-screen">
            <div className="text-center">
                <h1 className="text-6xl font-bold text-primary mb-4">404</h1>
                <p className="text-xl text-muted-foreground mb-8">Trang không tồn tại</p>
                <a
                    href="/"
                    className="inline-block px-6 py-3 bg-primary text-primary-foreground rounded-lg hover:opacity-90 transition"
                >
                    Về trang chủ
                </a>
            </div>
        </div>
    )
}

export default App
