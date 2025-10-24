package vn.vaccination;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vn.vaccination.dao.DatabaseConnection;

/**
 * Main Application class cho hệ thống quản lý tiêm chủng
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Khởi tạo database
            DatabaseConnection.getInstance();
            
            // Load Login screen
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vn/vaccination/view/Login.fxml"));
            Parent root = loader.load();
            
            // Tạo scene
            Scene scene = new Scene(root, 500, 700);
            
            // Thiết lập stage
            primaryStage.setTitle("Đăng nhập - Hệ thống Quản lý Tiêm chủng");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();
            
            System.out.println("Ứng dụng đã khởi động thành công!");
            
        } catch (Exception e) {
            System.err.println("Lỗi khởi động ứng dụng: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        // Đóng kết nối database khi thoát ứng dụng
        DatabaseConnection.getInstance().closeConnection();
        System.out.println("Ứng dụng đã đóng!");
    }

    public static void main(String[] args) {
        launch(args);
    }
}

