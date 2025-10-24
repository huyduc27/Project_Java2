package vn.vaccination.model;

import java.time.LocalDateTime;

/**
 * Model class cho User (Người dùng hệ thống)
 */
public class User {
    private int id;
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phoneNumber;
    private UserRole role;
    private Integer personId;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLogin;

    public enum UserRole {
        ADMIN("Quản trị viên"),
        DOCTOR("Bác sĩ"),
        NURSE("Điều dưỡng"),
        RECEPTIONIST("Lễ tân"),
        CASHIER("Thu ngân"),
        WAREHOUSE_MANAGER("Quản kho"),
        CUSTOMER("Khách hàng");

        private final String displayName;

        UserRole(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }

        public static UserRole fromString(String role) {
            return UserRole.valueOf(role);
        }
    }

    // Constructors
    public User() {
        this.isActive = true;
    }

    public User(String username, String password, String fullName, UserRole role) {
        this();
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public Integer getPersonId() {
        return personId;
    }

    public void setPersonId(Integer personId) {
        this.personId = personId;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getRoleDisplayName() {
        return role != null ? role.getDisplayName() : "";
    }

    public boolean hasPermission(String permission) {
        if (role == null) return false;
        
        return switch (permission) {
            case "MANAGE_USERS" -> role == UserRole.ADMIN;
            case "MANAGE_MEDICAL_RECORDS" -> role == UserRole.DOCTOR || role == UserRole.ADMIN;
            case "MANAGE_VACCINATION" -> role == UserRole.NURSE || role == UserRole.DOCTOR || role == UserRole.ADMIN;
            case "MANAGE_APPOINTMENTS" -> role == UserRole.RECEPTIONIST || role == UserRole.ADMIN;
            case "MANAGE_PAYMENTS" -> role == UserRole.CASHIER || role == UserRole.ADMIN;
            case "MANAGE_INVENTORY" -> role == UserRole.WAREHOUSE_MANAGER || role == UserRole.ADMIN;
            case "VIEW_REPORTS" -> role == UserRole.ADMIN || role == UserRole.CASHIER || role == UserRole.WAREHOUSE_MANAGER;
            default -> false;
        };
    }

    @Override
    public String toString() {
        return fullName + " (" + (role != null ? role.getDisplayName() : "") + ")";
    }
}

