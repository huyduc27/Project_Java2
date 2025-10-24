package vn.vaccination.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import vn.vaccination.model.User;
import vn.vaccination.service.StatisticsService;
import vn.vaccination.service.UserService;

import java.io.IOException;
import java.util.Map;

/**
 * Controller cho màn hình chính
 */
public class MainController {

    @FXML
    private StackPane contentArea;

    @FXML
    private Label totalPersonsLabel;

    @FXML
    private Label totalVaccinesLabel;

    @FXML
    private Label totalRecordsLabel;

    @FXML
    private Label scheduledAppointmentsLabel;

    @FXML
    private Label currentUserLabel;

    @FXML
    private Button btnPersonManagement;

    @FXML
    private Button btnVaccineManagement;

    @FXML
    private Button btnRecordManagement;

    @FXML
    private Button btnAppointmentManagement;

    @FXML
    private Button btnUserManagement;

    @FXML
    private Button btnMedicalRecords;

    @FXML
    private Button btnPayment;

    @FXML
    private Button btnInventory;

    private final StatisticsService statisticsService;

    public MainController() {
        this.statisticsService = new StatisticsService();
    }

    @FXML
    public void initialize() {
        loadDashboard();
        updateUIBasedOnRole();
    }

    /**
     * Cập nhật UI dựa trên role của user
     */
    private void updateUIBasedOnRole() {
        User currentUser = UserService.getCurrentUser();
        if (currentUser == null) return;
        
        // Hiển thị tên và role
        if (currentUserLabel != null) {
            currentUserLabel.setText(currentUser.getFullName() + " (" + currentUser.getRoleDisplayName() + ")");
        }
        
        User.UserRole role = currentUser.getRole();
        
        // Quản lý người dân - Lễ tân, Admin
        setButtonVisibility(btnPersonManagement, 
            role == User.UserRole.RECEPTIONIST || 
            role == User.UserRole.ADMIN);
        
        // Quản lý vắc xin - Quản kho, Admin
        setButtonVisibility(btnVaccineManagement, 
            role == User.UserRole.WAREHOUSE_MANAGER || 
            role == User.UserRole.ADMIN);
        
        // Hồ sơ tiêm chủng - Điều dưỡng, Bác sĩ, Khách hàng (xem của mình), Admin
        setButtonVisibility(btnRecordManagement, 
            role == User.UserRole.NURSE || 
            role == User.UserRole.DOCTOR || 
            role == User.UserRole.CUSTOMER ||
            role == User.UserRole.ADMIN);
        
        // Lịch hẹn - Lễ tân, Khách hàng (đặt lịch online), Admin
        setButtonVisibility(btnAppointmentManagement, 
            role == User.UserRole.RECEPTIONIST || 
            role == User.UserRole.CUSTOMER ||
            role == User.UserRole.ADMIN);
        
        // Quản lý người dùng - Chỉ Admin
        setButtonVisibility(btnUserManagement, 
            role == User.UserRole.ADMIN);
        
        // Hồ sơ bệnh án - Bác sĩ, Admin
        setButtonVisibility(btnMedicalRecords, 
            role == User.UserRole.DOCTOR || 
            role == User.UserRole.ADMIN);
        
        // Thanh toán - Thu ngân, Admin
        setButtonVisibility(btnPayment, 
            role == User.UserRole.CASHIER || 
            role == User.UserRole.ADMIN);
        
        // Báo cáo tồn kho (Inventory Management) - Quản kho có thể xem báo cáo qua menu này, Admin
        setButtonVisibility(btnInventory, 
            role == User.UserRole.WAREHOUSE_MANAGER || 
            role == User.UserRole.ADMIN);
    }
    
    /**
     * Helper method để set visibility và managed property
     */
    private void setButtonVisibility(Button button, boolean visible) {
        if (button != null) {
            button.setVisible(visible);
            button.setManaged(visible);
        }
    }

    /**
     * Load trang dashboard (tổng quan)
     */
    @FXML
    private void loadDashboard() {
        loadStatistics();
    }

    /**
     * Load thống kê
     */
    private void loadStatistics() {
        Map<String, Integer> stats = statisticsService.getOverviewStatistics();
        
        if (totalPersonsLabel != null) {
            totalPersonsLabel.setText(String.valueOf(stats.getOrDefault("totalPersons", 0)));
        }
        if (totalVaccinesLabel != null) {
            totalVaccinesLabel.setText(String.valueOf(stats.getOrDefault("totalVaccines", 0)));
        }
        if (totalRecordsLabel != null) {
            totalRecordsLabel.setText(String.valueOf(stats.getOrDefault("totalRecords", 0)));
        }
        if (scheduledAppointmentsLabel != null) {
            scheduledAppointmentsLabel.setText(String.valueOf(stats.getOrDefault("scheduledAppointments", 0)));
        }
    }

    /**
     * Mở màn hình quản lý người dân
     */
    @FXML
    private void showPersonManagement() {
        loadView("/vn/vaccination/view/PersonManagement.fxml");
    }

    /**
     * Mở màn hình quản lý vắc xin
     */
    @FXML
    private void showVaccineManagement() {
        loadView("/vn/vaccination/view/VaccineManagement.fxml");
    }

    /**
     * Mở màn hình quản lý hồ sơ tiêm chủng
     */
    @FXML
    private void showRecordManagement() {
        loadView("/vn/vaccination/view/RecordManagement.fxml");
    }

    /**
     * Mở màn hình quản lý lịch hẹn
     */
    @FXML
    private void showAppointmentManagement() {
        loadView("/vn/vaccination/view/AppointmentManagement.fxml");
    }

    /**
     * Mở màn hình quản lý người dùng (Admin only)
     */
    @FXML
    private void showUserManagement() {
        loadView("/vn/vaccination/view/UserManagement.fxml");
    }

    /**
     * Mở màn hình quản lý hồ sơ bệnh án (Doctor)
     */
    @FXML
    private void showMedicalRecordManagement() {
        loadView("/vn/vaccination/view/MedicalRecordManagement.fxml");
    }

    /**
     * Mở màn hình thanh toán (Cashier)
     */
    @FXML
    private void showPaymentManagement() {
        loadView("/vn/vaccination/view/PaymentManagement.fxml");
    }

    /**
     * Mở màn hình quản lý kho (Warehouse Manager)
     */
    @FXML
    private void showInventoryManagement() {
        loadView("/vn/vaccination/view/InventoryManagement.fxml");
    }

    /**
     * Đăng xuất
     */
    @FXML
    private void handleLogout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận đăng xuất");
        alert.setHeaderText(null);
        alert.setContentText("Bạn có chắc chắn muốn đăng xuất?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // Logout
                    UserService userService = new UserService();
                    userService.logout();
                    
                    // Load login screen
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/vn/vaccination/view/Login.fxml"));
                    Parent root = loader.load();
                    
                    Stage stage = (Stage) contentArea.getScene().getWindow();
                    Scene scene = new Scene(root, 500, 700);
                    stage.setScene(scene);
                    stage.setTitle("Đăng nhập - Hệ thống Quản lý Tiêm chủng");
                    stage.setResizable(false);
                    stage.centerOnScreen();
                    
                } catch (IOException e) {
                    showError("Lỗi khi đăng xuất: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Load view vào content area
     */
    private void loadView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent view = loader.load();
            contentArea.getChildren().clear();
            contentArea.getChildren().add(view);
        } catch (IOException e) {
            System.err.println("Lỗi load view: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Hiển thị thông báo lỗi
     */
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Lỗi");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

