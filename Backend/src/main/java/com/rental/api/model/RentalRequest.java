package com.rental.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Entity RentalRequest - Yêu cầu thuê phòng/đặt lịch xem phòng
 * (Chuyển đổi từ Application trong Recruitment System)
 */
@Entity
@Table(name = "rental_requests")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RentalRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String message; // Lời nhắn từ người thuê

    @Column
    private LocalDateTime viewingDate; // Ngày hẹn xem phòng

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RequestStatus status;

    @Column(columnDefinition = "TEXT")
    private String ownerNote; // Ghi chú từ chủ nhà

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id", nullable = false)
    private User tenant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_posting_id", nullable = false)
    private RoomPosting roomPosting;

    /**
     * Enum trạng thái yêu cầu
     */
    public enum RequestStatus {
        PENDING,        // Chờ xử lý
        VIEWING,        // Đã hẹn xem phòng
        APPROVED,       // Chấp nhận
        REJECTED,       // Từ chối
        CANCELLED,      // Người thuê hủy
        CONTRACTED      // Đã ký hợp đồng
    }
}
