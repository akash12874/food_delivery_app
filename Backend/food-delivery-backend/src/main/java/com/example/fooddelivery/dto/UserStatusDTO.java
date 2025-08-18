package com.example.fooddelivery.dto;

public class UserStatusDTO {
    private Long userId;
    private String email;
    private String role;
    private String isVerified;

    public UserStatusDTO() {}

    public UserStatusDTO(Long userId, String email, String role, String isVerified) {
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.isVerified = isVerified;
    }

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getIsVerified() { return isVerified; }
    public void setIsVerified(String isVerified) { this.isVerified = isVerified; }
}
