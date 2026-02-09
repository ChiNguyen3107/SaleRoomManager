package com.rental.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main Application Class cho Room Rental Management System
 * 
 * @SpringBootApplication: Kết hợp @Configuration, @EnableAutoConfiguration, @ComponentScan
 * @EnableJpaAuditing: Bật tính năng tự động cập nhật createdAt, updatedAt
 */
@SpringBootApplication
@EnableJpaAuditing
public class RoomRentalApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoomRentalApiApplication.class, args);
        System.out.println("=================================================");
        System.out.println("🚀 Room Rental API đang chạy tại: http://localhost:8081");
        System.out.println("📚 API Documentation: http://localhost:8081/api");
        System.out.println("=================================================");
    }
}
