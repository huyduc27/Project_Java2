package vn.vaccination.service;

import vn.vaccination.dao.UserDAO;
import vn.vaccination.model.User;
import vn.vaccination.model.User.UserRole;

import java.util.List;
import java.util.Optional;

/**
 * Service class để xử lý business logic cho User
 */
public class UserService {
    private final UserDAO userDAO;
    private static User currentUser;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Đăng nhập
     */
    public Optional<User> login(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            return Optional.empty();
        }
        
        Optional<User> userOpt = userDAO.login(username, password);
        userOpt.ifPresent(user -> currentUser = user);
        return userOpt;
    }

    /**
     * Đăng xuất
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Lấy user hiện tại
     */
    public static User getCurrentUser() {
        return currentUser;
    }

    /**
     * Kiểm tra đã đăng nhập
     */
    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Kiểm tra quyền
     */
    public static boolean hasPermission(String permission) {
        return currentUser != null && currentUser.hasPermission(permission);
    }

    /**
     * Thêm user mới
     */
    public boolean addUser(User user) {
        // Validate
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            System.err.println("Username không được để trống");
            return false;
        }
        
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            System.err.println("Password không được để trống");
            return false;
        }
        
        if (user.getFullName() == null || user.getFullName().isBlank()) {
            System.err.println("Họ tên không được để trống");
            return false;
        }
        
        if (user.getRole() == null) {
            System.err.println("Role không được để trống");
            return false;
        }
        
        // Kiểm tra username trùng
        if (userDAO.isUsernameExists(user.getUsername(), null)) {
            System.err.println("Username đã tồn tại");
            return false;
        }
        
        return userDAO.addUser(user);
    }

    /**
     * Cập nhật user
     */
    public boolean updateUser(User user) {
        // Validate
        if (user.getId() <= 0) {
            System.err.println("User ID không hợp lệ");
            return false;
        }
        
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            System.err.println("Username không được để trống");
            return false;
        }
        
        if (user.getFullName() == null || user.getFullName().isBlank()) {
            System.err.println("Họ tên không được để trống");
            return false;
        }
        
        if (user.getRole() == null) {
            System.err.println("Role không được để trống");
            return false;
        }
        
        // Kiểm tra username trùng (trừ chính user này)
        if (userDAO.isUsernameExists(user.getUsername(), user.getId())) {
            System.err.println("Username đã tồn tại");
            return false;
        }
        
        return userDAO.updateUser(user);
    }

    /**
     * Xóa user
     */
    public boolean deleteUser(int userId) {
        if (currentUser != null && currentUser.getId() == userId) {
            System.err.println("Không thể xóa tài khoản đang đăng nhập");
            return false;
        }
        
        return userDAO.deleteUser(userId);
    }

    /**
     * Lấy user theo ID
     */
    public Optional<User> getUserById(int userId) {
        return userDAO.getUserById(userId);
    }

    /**
     * Lấy user theo username
     */
    public Optional<User> getUserByUsername(String username) {
        return userDAO.getUserByUsername(username);
    }

    /**
     * Lấy tất cả users
     */
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    /**
     * Lấy users theo role
     */
    public List<User> getUsersByRole(UserRole role) {
        return userDAO.getUsersByRole(role);
    }

    /**
     * Tìm kiếm users
     */
    public List<User> searchUsers(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllUsers();
        }
        return userDAO.searchUsers(keyword);
    }

    /**
     * Đổi mật khẩu
     */
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        if (newPassword == null || newPassword.length() < 6) {
            System.err.println("Mật khẩu mới phải có ít nhất 6 ký tự");
            return false;
        }
        
        // Verify old password
        Optional<User> userOpt = getUserById(userId);
        if (userOpt.isEmpty()) {
            System.err.println("User không tồn tại");
            return false;
        }
        
        User user = userOpt.get();
        if (!user.getPassword().equals(oldPassword)) {
            System.err.println("Mật khẩu cũ không đúng");
            return false;
        }
        
        return userDAO.changePassword(userId, newPassword);
    }

    /**
     * Reset mật khẩu (cho admin)
     */
    public boolean resetPassword(int userId, String newPassword) {
        if (newPassword == null || newPassword.length() < 6) {
            System.err.println("Mật khẩu mới phải có ít nhất 6 ký tự");
            return false;
        }
        
        return userDAO.changePassword(userId, newPassword);
    }
}

