-- ============================================
-- Room Rental Management System - Database Schema
-- ============================================

-- Tạo database nếu chưa tồn tại
CREATE DATABASE IF NOT EXISTS room_rental_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE room_rental_db;

-- ============================================
-- TABLE: users
-- ============================================
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20),
    avatar VARCHAR(500),
    role ENUM('ADMIN', 'OWNER', 'SALE', 'TENANT') NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: buildings
-- ============================================
CREATE TABLE IF NOT EXISTS buildings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    address VARCHAR(500) NOT NULL,
    district VARCHAR(100),
    city VARCHAR(100),
    image_url VARCHAR(500),
    contact_phone VARCHAR(20),
    contact_email VARCHAR(100),
    amenities TEXT COMMENT 'JSON array of amenities',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    owner_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_owner (owner_id),
    INDEX idx_city (city),
    INDEX idx_is_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: rooms
-- ============================================
CREATE TABLE IF NOT EXISTS rooms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(50) NOT NULL,
    floor INT NOT NULL,
    area DOUBLE NOT NULL COMMENT 'Area in square meters',
    price DECIMAL(10, 2) NOT NULL COMMENT 'Monthly rent',
    deposit DECIMAL(10, 2) COMMENT 'Deposit amount',
    status ENUM('AVAILABLE', 'OCCUPIED', 'MAINTENANCE', 'RESERVED') NOT NULL,
    max_occupants INT NOT NULL,
    description TEXT,
    facilities TEXT COMMENT 'JSON array of facilities',
    images TEXT COMMENT 'JSON array of image URLs',
    building_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (building_id) REFERENCES buildings(id) ON DELETE CASCADE,
    INDEX idx_building (building_id),
    INDEX idx_status (status),
    INDEX idx_price (price)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: room_postings
-- ============================================
CREATE TABLE IF NOT EXISTS room_postings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    deposit DECIMAL(10, 2),
    area DOUBLE NOT NULL,
    max_occupants INT NOT NULL,
    requirements TEXT COMMENT 'Tenant requirements',
    facilities TEXT COMMENT 'JSON array of facilities',
    images TEXT COMMENT 'JSON array of image URLs',
    status ENUM('DRAFT', 'ACTIVE', 'EXPIRED', 'RENTED', 'CLOSED') NOT NULL,
    available_from DATETIME NOT NULL,
    expires_at DATETIME,
    view_count INT NOT NULL DEFAULT 0,
    building_id BIGINT NOT NULL,
    room_id BIGINT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (building_id) REFERENCES buildings(id) ON DELETE CASCADE,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE SET NULL,
    INDEX idx_building (building_id),
    INDEX idx_room (room_id),
    INDEX idx_status (status),
    INDEX idx_price (price),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: rental_requests
-- ============================================
CREATE TABLE IF NOT EXISTS rental_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    message TEXT,
    viewing_date DATETIME,
    status ENUM('PENDING', 'VIEWING', 'APPROVED', 'REJECTED', 'CANCELLED', 'CONTRACTED') NOT NULL,
    owner_note TEXT,
    tenant_id BIGINT NOT NULL,
    room_posting_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (tenant_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (room_posting_id) REFERENCES room_postings(id) ON DELETE CASCADE,
    INDEX idx_tenant (tenant_id),
    INDEX idx_room_posting (room_posting_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: tenant_profiles
-- ============================================
CREATE TABLE IF NOT EXISTS tenant_profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_card_number VARCHAR(20),
    date_of_birth DATE,
    gender ENUM('MALE', 'FEMALE', 'OTHER'),
    current_address VARCHAR(500),
    occupation VARCHAR(100),
    workplace VARCHAR(200),
    emergency_contact VARCHAR(100),
    emergency_phone VARCHAR(20),
    additional_info TEXT,
    user_id BIGINT NOT NULL UNIQUE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: contracts
-- ============================================
CREATE TABLE IF NOT EXISTS contracts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    contract_number VARCHAR(50) NOT NULL UNIQUE,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    monthly_rent DECIMAL(10, 2) NOT NULL,
    deposit DECIMAL(10, 2) NOT NULL,
    electricity_price DECIMAL(10, 2),
    water_price DECIMAL(10, 2),
    service_charge DECIMAL(10, 2),
    payment_day INT NOT NULL COMMENT 'Day of month (1-31)',
    terms TEXT,
    document_url VARCHAR(500),
    status ENUM('DRAFT', 'ACTIVE', 'EXPIRED', 'TERMINATED', 'CANCELLED') NOT NULL,
    room_id BIGINT NOT NULL,
    tenant_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (room_id) REFERENCES rooms(id) ON DELETE CASCADE,
    FOREIGN KEY (tenant_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_room (room_id),
    INDEX idx_tenant (tenant_id),
    INDEX idx_status (status),
    INDEX idx_contract_number (contract_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLE: invoices
-- ============================================
CREATE TABLE IF NOT EXISTS invoices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    invoice_number VARCHAR(50) NOT NULL UNIQUE,
    billing_month DATE NOT NULL,
    due_date DATE NOT NULL,
    room_rent DECIMAL(10, 2) NOT NULL,
    electricity_cost DECIMAL(10, 2),
    electricity_usage INT COMMENT 'kWh',
    water_cost DECIMAL(10, 2),
    water_usage INT COMMENT 'm³',
    service_charge DECIMAL(10, 2),
    other_charges DECIMAL(10, 2),
    other_charges_note TEXT,
    total_amount DECIMAL(10, 2) NOT NULL,
    paid_amount DECIMAL(10, 2),
    status ENUM('PENDING', 'PARTIAL', 'PAID', 'OVERDUE', 'CANCELLED') NOT NULL,
    paid_at DATETIME,
    payment_method VARCHAR(50),
    note TEXT,
    contract_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (contract_id) REFERENCES contracts(id) ON DELETE CASCADE,
    INDEX idx_contract (contract_id),
    INDEX idx_status (status),
    INDEX idx_billing_month (billing_month),
    INDEX idx_invoice_number (invoice_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- SAMPLE DATA (Optional - for testing)
-- ============================================

-- Insert Admin User (password: admin123)
INSERT INTO users (email, password, full_name, role, is_active, email_verified) VALUES
('admin@rental.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System Admin', 'ADMIN', TRUE, TRUE);

-- Note: Password được hash bằng BCrypt
-- admin123 -> $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
