package com.rental.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Entity RoomPosting - Tin đăng cho thuê phòng
 * (Chuyển đổi từ JobPosting trong Recruitment System)
 */
@Entity
@Table(name = "room_postings")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal deposit;

    @Column(nullable = false)
    private Double area;

    @Column(nullable = false)
    private Integer maxOccupants;

    @Column(columnDefinition = "TEXT")
    private String requirements; // Yêu cầu người thuê

    @Column(columnDefinition = "TEXT")
    private String facilities; // Tiện nghi

    @Column(columnDefinition = "TEXT")
    private String images; // JSON string array

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PostingStatus status;

    @Column(nullable = false)
    private LocalDateTime availableFrom; // Ngày có thể vào ở

    @Column
    private LocalDateTime expiresAt; // Ngày hết hạn tin đăng

    @Column(nullable = false)
    private Integer viewCount = 0;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "building_id", nullable = false)
    private Building building;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    @OneToMany(mappedBy = "roomPosting", cascade = CascadeType.ALL)
    private Set<RentalRequest> rentalRequests = new HashSet<>();

    /**
     * Enum trạng thái tin đăng
     */
    public enum PostingStatus {
        DRAFT, // Bản nháp
        ACTIVE, // Đang hiển thị
        EXPIRED, // Hết hạn
        RENTED, // Đã cho thuê
        CLOSED // Đã đóng
    }
}
