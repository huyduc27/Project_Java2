package vn.vaccination.dao;

import vn.vaccination.model.User;
import vn.vaccination.model.User.UserRole;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO class để thao tác với bảng user
 */
public class UserDAO {
    private final Connection connection;

    public UserDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Đăng nhập
     */
    public Optional<User> login(String username, String password) {
        String sql = "SELECT * FROM user WHERE username = ? AND password = ? AND is_active = 1";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                User user = extractUserFromResultSet(rs);
                // Update last login
                updateLastLogin(user.getId());
                return Optional.of(user);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đăng nhập: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Cập nhật thời gian đăng nhập cuối
     */
    private void updateLastLogin(int userId) {
        String sql = "UPDATE user SET last_login = ? WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, LocalDateTime.now().toString());
            pstmt.setInt(2, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật last login: " + e.getMessage());
        }
    }

    /**
     * Thêm user mới
     */
    public boolean addUser(User user) {
        String sql = """
            INSERT INTO user (username, password, full_name, email, phone_number, role, person_id, is_active)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getFullName());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getPhoneNumber());
            pstmt.setString(6, user.getRole().name());
            
            if (user.getPersonId() != null) {
                pstmt.setInt(7, user.getPersonId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }
            
            pstmt.setInt(8, user.isActive() ? 1 : 0);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật thông tin user
     */
    public boolean updateUser(User user) {
        String sql = """
            UPDATE user 
            SET username = ?, password = ?, full_name = ?, email = ?, phone_number = ?, 
                role = ?, person_id = ?, is_active = ?, updated_at = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getFullName());
            pstmt.setString(4, user.getEmail());
            pstmt.setString(5, user.getPhoneNumber());
            pstmt.setString(6, user.getRole().name());
            
            if (user.getPersonId() != null) {
                pstmt.setInt(7, user.getPersonId());
            } else {
                pstmt.setNull(7, Types.INTEGER);
            }
            
            pstmt.setInt(8, user.isActive() ? 1 : 0);
            pstmt.setString(9, LocalDateTime.now().toString());
            pstmt.setInt(10, user.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa user (soft delete - đặt is_active = 0)
     */
    public boolean deleteUser(int userId) {
        String sql = "UPDATE user SET is_active = 0, updated_at = ? WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, LocalDateTime.now().toString());
            pstmt.setInt(2, userId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lấy user theo ID
     */
    public Optional<User> getUserById(int userId) {
        String sql = "SELECT * FROM user WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy user: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Lấy user theo username
     */
    public Optional<User> getUserByUsername(String username) {
        String sql = "SELECT * FROM user WHERE username = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy user: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Lấy tất cả users
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM user ORDER BY created_at DESC";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách users: " + e.getMessage());
        }
        
        return users;
    }

    /**
     * Lấy users theo role
     */
    public List<User> getUsersByRole(UserRole role) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM user WHERE role = ? AND is_active = 1 ORDER BY full_name";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, role.name());
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy users theo role: " + e.getMessage());
        }
        
        return users;
    }

    /**
     * Tìm kiếm users
     */
    public List<User> searchUsers(String keyword) {
        List<User> users = new ArrayList<>();
        String sql = """
            SELECT * FROM user 
            WHERE (username LIKE ? OR full_name LIKE ? OR email LIKE ?)
            ORDER BY full_name
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm users: " + e.getMessage());
        }
        
        return users;
    }

    /**
     * Kiểm tra username đã tồn tại chưa
     */
    public boolean isUsernameExists(String username, Integer excludeUserId) {
        String sql = excludeUserId != null 
            ? "SELECT COUNT(*) FROM user WHERE username = ? AND id != ?"
            : "SELECT COUNT(*) FROM user WHERE username = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            if (excludeUserId != null) {
                pstmt.setInt(2, excludeUserId);
            }
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi kiểm tra username: " + e.getMessage());
        }
        
        return false;
    }

    /**
     * Đổi mật khẩu
     */
    public boolean changePassword(int userId, String newPassword) {
        String sql = "UPDATE user SET password = ?, updated_at = ? WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, newPassword);
            pstmt.setString(2, LocalDateTime.now().toString());
            pstmt.setInt(3, userId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi đổi mật khẩu: " + e.getMessage());
            return false;
        }
    }

    /**
     * Extract User object from ResultSet
     */
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhoneNumber(rs.getString("phone_number"));
        user.setRole(UserRole.valueOf(rs.getString("role")));
        
        int personId = rs.getInt("person_id");
        if (!rs.wasNull()) {
            user.setPersonId(personId);
        }
        
        user.setActive(rs.getInt("is_active") == 1);
        
        String createdAt = rs.getString("created_at");
        if (createdAt != null) {
            user.setCreatedAt(LocalDateTime.parse(createdAt.replace(" ", "T")));
        }
        
        String updatedAt = rs.getString("updated_at");
        if (updatedAt != null) {
            user.setUpdatedAt(LocalDateTime.parse(updatedAt.replace(" ", "T")));
        }
        
        String lastLogin = rs.getString("last_login");
        if (lastLogin != null) {
            user.setLastLogin(LocalDateTime.parse(lastLogin.replace(" ", "T")));
        }
        
        return user;
    }
}

