package com.rental.api.dto;

import com.rental.api.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO cho Login/Auth Response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
    private UserDTO user;

    /**
     * DTO cho User info (không bao gồm password)
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserDTO {
        private Long id;
        private String email;
        private String fullName;
        private String phoneNumber;
        private String avatar;
        private User.UserRole role;
        private Boolean isActive;
        private Boolean emailVerified;

        /**
         * Chuyển từ User entity sang UserDTO
         */
        public static UserDTO fromEntity(User user) {
            return new UserDTO(
                    user.getId(),
                    user.getEmail(),
                    user.getFullName(),
                    user.getPhoneNumber(),
                    user.getAvatar(),
                    user.getRole(),
                    user.getIsActive(),
                    user.getEmailVerified());
        }
    }
}
