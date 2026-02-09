package com.rental.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entity TenantProfile - Hồ sơ người thuê
 * (Chuyển đổi từ Profile trong Recruitment System)
 */
@Entity
@Table(name = "tenant_profiles")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TenantProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 20)
    private String idCardNumber; // CMND/CCCD

    @Column
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Gender gender;

    @Column(length = 500)
    private String currentAddress;

    @Column(length = 100)
    private String occupation; // Nghề nghiệp

    @Column(length = 200)
    private String workplace; // Nơi làm việc

    @Column(length = 100)
    private String emergencyContact; // Người liên hệ khẩn cấp

    @Column(length = 20)
    private String emergencyPhone;

    @Column(columnDefinition = "TEXT")
    private String additionalInfo; // Thông tin bổ sung

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    /**
     * Enum giới tính
     */
    public enum Gender {
        MALE,
        FEMALE,
        OTHER
    }
}
