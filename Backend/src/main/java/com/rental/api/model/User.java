package com.rental.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity User - Quản lý thông tin người dùng
 * Roles: ADMIN, OWNER (Chủ nhà), SALE (Nhân viên kinh doanh), TENANT (Người
 * thuê)
 */
@Entity
@Table(name = "users")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(length = 20)
    private String phoneNumber;

    @Column(length = 500)
    private String avatar;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UserRole role;

    @Column(nullable = false)
    private Boolean isActive = true;

    @Column(nullable = false)
    private Boolean emailVerified = false;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private Set<Building> buildings = new HashSet<>();

    @OneToMany(mappedBy = "tenant", cascade = CascadeType.ALL)
    private Set<RentalRequest> rentalRequests = new HashSet<>();

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private TenantProfile tenantProfile;

    /**
     * Enum định nghĩa các vai trò trong hệ thống
     */
    public enum UserRole {
        ADMIN, // Quản trị viên hệ thống
        OWNER, // Chủ nhà/Chủ tòa nhà
        SALE, // Nhân viên kinh doanh
        TENANT // Người thuê phòng
    }
}
