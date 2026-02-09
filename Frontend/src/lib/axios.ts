import axios, { AxiosError, InternalAxiosRequestConfig } from 'axios'
import { useAuthStore } from '@/store/authStore'
import type { ApiResponse } from '@/types/api.types'

/**
 * Axios instance với base configuration
 */
export const api = axios.create({
    baseURL: '/api', // Sử dụng Vite proxy
    timeout: 30000,
    headers: {
        'Content-Type': 'application/json',
    },
})

/**
 * Request Interceptor
 * Tự động attach JWT token vào mỗi request
 */
api.interceptors.request.use(
    (config: InternalAxiosRequestConfig) => {
        const { accessToken } = useAuthStore.getState()

        if (accessToken && config.headers) {
            config.headers.Authorization = `Bearer ${accessToken}`
        }

        return config
    },
    (error: AxiosError) => {
        return Promise.reject(error)
    }
)

/**
 * Response Interceptor
 * Xử lý response và auto refresh token khi expired
 */
api.interceptors.response.use(
    (response) => {
        // Return data directly nếu có
        return response.data
    },
    async (error: AxiosError<ApiResponse>) => {
        const originalRequest = error.config

        // Nếu token expired (401) và chưa retry
        if (
            error.response?.status === 401 &&
            originalRequest &&
            !originalRequest.headers?.['X-Retry']
        ) {
            try {
                const { refreshToken } = useAuthStore.getState()

                if (!refreshToken) {
                    // Không có refresh token, logout
                    useAuthStore.getState().logout()
                    window.location.href = '/login'
                    return Promise.reject(error)
                }

                // Call refresh token API
                const response = await axios.post<ApiResponse<{
                    accessToken: string
                    refreshToken: string
                }>>('/api/auth/refresh', {
                    refreshToken,
                })

                const { accessToken: newAccessToken, refreshToken: newRefreshToken } = response.data.data

                // Update tokens trong store
                useAuthStore.setState({
                    accessToken: newAccessToken,
                    refreshToken: newRefreshToken,
                })

                // Retry original request với token mới
                if (originalRequest.headers) {
                    originalRequest.headers.Authorization = `Bearer ${newAccessToken}`
                    originalRequest.headers['X-Retry'] = 'true'
                }

                return api(originalRequest)
            } catch (refreshError) {
                // Refresh token failed, logout
                useAuthStore.getState().logout()
                window.location.href = '/login'
                return Promise.reject(refreshError)
            }
        }

        // Return error message từ API response
        const errorMessage = error.response?.data?.message || 'Đã có lỗi xảy ra'
        return Promise.reject(new Error(errorMessage))
    }
)

export default api
