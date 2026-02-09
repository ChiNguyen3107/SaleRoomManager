import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import type { AuthState, AuthResponse, User } from '@/types/auth.types'

/**
 * Auth Store - Quản lý authentication state
 * Sử dụng Zustand với persist middleware để lưu vào localStorage
 */
export const useAuthStore = create<AuthState>()(
    persist(
        (set) => ({
            user: null,
            accessToken: null,
            refreshToken: null,
            isAuthenticated: false,

            /**
             * Set authentication data sau khi login thành công
             */
            setAuth: (data: AuthResponse) => {
                set({
                    user: data.user,
                    accessToken: data.accessToken,
                    refreshToken: data.refreshToken,
                    isAuthenticated: true,
                })
            },

            /**
             * Logout - Clear tất cả auth data
             */
            logout: () => {
                set({
                    user: null,
                    accessToken: null,
                    refreshToken: null,
                    isAuthenticated: false,
                })
            },

            /**
             * Update user info
             */
            updateUser: (user: User) => {
                set({ user })
            },
        }),
        {
            name: 'auth-storage', // Key trong localStorage
            partialize: (state) => ({
                user: state.user,
                accessToken: state.accessToken,
                refreshToken: state.refreshToken,
                isAuthenticated: state.isAuthenticated,
            }),
        }
    )
)
