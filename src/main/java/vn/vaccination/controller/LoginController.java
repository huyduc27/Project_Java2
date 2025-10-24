package vn.vaccination.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import vn.vaccination.model.User;
import vn.vaccination.service.UserService;

import java.io.IOException;
import java.util.Optional;

/**
 * Controller cho màn hình đăng nhập
 */
public class LoginController {
    @FXML
    private TextField usernameField;
    
    @FXML
    private PasswordField passwordField;
    
    @FXML
    private Label errorLabel;
    
    private final UserService userService;
    
    public LoginController() {
        this.userService = new UserService();
    }
    
    @FXML
    public void initialize() {
        // Add Enter key handler
        passwordField.setOnAction(event -> handleLogin());
    }
    
    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        
        // Validate
        if (username.isEmpty() || password.isEmpty()) {
            showError("Vui lòng nhập đầy đủ thông tin đăng nhập");
            return;
        }
        
        // Attempt login
        Optional<User> userOpt = userService.login(username, password);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            System.out.println("Đăng nhập thành công: " + user.getFullName() + " - " + user.getRoleDisplayName());
            
            // Navigate to main screen
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/vn/vaccination/view/Main.fxml"));
                Parent root = loader.load();
                
                Stage stage = (Stage) usernameField.getScene().getWindow();
                Scene scene = new Scene(root, 1200, 800);
                stage.setScene(scene);
                stage.setTitle("Hệ thống Quản lý Tiêm chủng - " + user.getFullName());
                
            } catch (IOException e) {
                showError("Lỗi khi chuyển màn hình: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            showError("Tên đăng nhập hoặc mật khẩu không đúng!");
            passwordField.clear();
        }
    }
    
    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}

