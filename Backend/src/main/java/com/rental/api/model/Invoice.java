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

/**
 * Entity Invoice - Hóa đơn thanh toán
 */
@Entity
@Table(name = "invoices")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String invoiceNumber; // Số hóa đơn

    @Column(nullable = false)
    private LocalDate billingMonth; // Tháng thanh toán

    @Column(nullable = false)
    private LocalDate dueDate; // Hạn thanh toán

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal roomRent; // Tiền thuê phòng

    @Column(precision = 10, scale = 2)
    private BigDecimal electricityCost; // Tiền điện

    @Column
    private Integer electricityUsage; // Số điện sử dụng (kWh)

    @Column(precision = 10, scale = 2)
    private BigDecimal waterCost; // Tiền nước

    @Column
    private Integer waterUsage; // Số nước sử dụng (m³)

    @Column(precision = 10, scale = 2)
    private BigDecimal serviceCharge; // Phí dịch vụ

    @Column(precision = 10, scale = 2)
    private BigDecimal otherCharges; // Phí khác

    @Column(columnDefinition = "TEXT")
    private String otherChargesNote; // Ghi chú phí khác

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount; // Tổng tiền

    @Column(precision = 10, scale = 2)
    private BigDecimal paidAmount; // Số tiền đã thanh toán

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PaymentStatus status;

    @Column
    private LocalDateTime paidAt; // Ngày thanh toán

    @Column(length = 50)
    private String paymentMethod; // Phương thức thanh toán

    @Column(columnDefinition = "TEXT")
    private String note; // Ghi chú

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    /**
     * Enum trạng thái thanh toán
     */
    public enum PaymentStatus {
        PENDING, // Chờ thanh toán
        PARTIAL, // Thanh toán một phần
        PAID, // Đã thanh toán
        OVERDUE, // Quá hạn
        CANCELLED // Đã hủy
    }
}
