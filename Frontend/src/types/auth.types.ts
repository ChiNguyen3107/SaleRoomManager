/**
 * User Role Enum
 */
export enum UserRole {
    ADMIN = 'ADMIN',
    OWNER = 'OWNER',
    SALE = 'SALE',
    TENANT = 'TENANT',
}

/**
 * User Interface
 */
export interface User {
    id: number
    email: string
    fullName: string
    phoneNumber?: string
    avatar?: string
    role: UserRole
    isActive: boolean
    emailVerified: boolean
}

/**
 * Login Request
 */
export interface LoginRequest {
    email: string
    password: string
}

/**
 * Register Request
 */
export interface RegisterRequest {
    email: string
    password: string
    fullName: string
    phoneNumber?: string
    role: UserRole
}

/**
 * Auth Response
 */
export interface AuthResponse {
    accessToken: string
    refreshToken: string
    tokenType: string
    user: User
}

/**
 * Auth State
 */
export interface AuthState {
    user: User | null
    accessToken: string | null
    refreshToken: string | null
    isAuthenticated: boolean

    // Actions
    setAuth: (data: AuthResponse) => void
    logout: () => void
    updateUser: (user: User) => void
}
