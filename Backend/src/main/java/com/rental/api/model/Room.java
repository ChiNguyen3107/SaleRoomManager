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
 * Entity Room - Chi tiết phòng trọ
 */
@Entity
@Table(name = "rooms")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String roomNumber;

    @Column(nullable = false)
    private Integer floor;

    @Column(nullable = false)
    private Double area; // Diện tích (m²)

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price; // Giá thuê/tháng

    @Column(precision = 10, scale = 2)
    private BigDecimal deposit; // Tiền đặt cọc

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoomStatus status;

    @Column(nullable = false)
    private Integer maxOccupants; // Số người tối đa

    @Column(columnDefinition = "TEXT")
    private String description;

    // Tiện nghi trong phòng
    @Column(columnDefinition = "TEXT")
    private String facilities; // JSON string: ["Bed", "Air Conditioner", "Wardrobe"]

    @Column(columnDefinition = "TEXT")
    private String images; // JSON string: ["url1", "url2", "url3"]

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

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private Set<RoomPosting> roomPostings = new HashSet<>();

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private Set<Contract> contracts = new HashSet<>();

    /**
     * Enum trạng thái phòng
     */
    public enum RoomStatus {
        AVAILABLE, // Còn trống
        OCCUPIED, // Đã cho thuê
        MAINTENANCE, // Đang bảo trì
        RESERVED // Đã đặt cọc
    }
}
