package com.rental.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity Contract - Hợp đồng thuê phòng
 */
@Entity
@Table(name = "contracts")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String contractNumber; // Số hợp đồng

    @Column(nullable = false)
    private LocalDate startDate; // Ngày bắt đầu

    @Column(nullable = false)
    private LocalDate endDate; // Ngày kết thúc

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyRent; // Tiền thuê hàng tháng

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal deposit; // Tiền đặt cọc

    @Column(precision = 10, scale = 2)
    private BigDecimal electricityPrice; // Giá điện/kWh

    @Column(precision = 10, scale = 2)
    private BigDecimal waterPrice; // Giá nước/m³

    @Column(precision = 10, scale = 2)
    private BigDecimal serviceCharge; // Phí dịch vụ

    @Column(nullable = false)
    private Integer paymentDay; // Ngày thanh toán hàng tháng (1-31)

    @Column(columnDefinition = "TEXT")
    private String terms; // Điều khoản hợp đồng

    @Column(length = 500)
    private String documentUrl; // Link file hợp đồng đã ký

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ContractStatus status;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private User tenant;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private Set<Invoice> invoices = new HashSet<>();

    /**
     * Enum trạng thái hợp đồng
     */
    public enum ContractStatus {
        DRAFT, // Bản nháp
        ACTIVE, // Đang hiệu lực
        EXPIRED, // Hết hạn
        TERMINATED, // Đã chấm dứt
        CANCELLED // Đã hủy
    }
}
