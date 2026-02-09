/**
 * Generic API Response
 */
export interface ApiResponse<T = unknown> {
    success: boolean
    message: string
    data: T
}

/**
 * Pagination Info
 */
export interface PaginationInfo {
    page: number
    pageSize: number
    totalPages: number
    totalItems: number
}

/**
 * Paginated Response
 */
export interface PaginatedResponse<T> {
    items: T[]
    pagination: PaginationInfo
}

/**
 * Error Response
 */
export interface ErrorResponse {
    success: false
    message: string
    errors?: Record<string, string[]>
}
