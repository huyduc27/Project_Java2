package vn.vaccination.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import vn.vaccination.model.User;
import vn.vaccination.model.User.UserRole;
import vn.vaccination.service.UserService;

import java.util.List;
import java.util.Optional;

/**
 * Controller cho màn hình quản lý người dùng
 */
public class UserManagementController {
    @FXML
    private TextField searchField;
    
    @FXML
    private TableView<User> userTable;
    
    @FXML
    private TableColumn<User, String> idColumn;
    
    @FXML
    private TableColumn<User, String> usernameColumn;
    
    @FXML
    private TableColumn<User, String> fullNameColumn;
    
    @FXML
    private TableColumn<User, String> emailColumn;
    
    @FXML
    private TableColumn<User, String> phoneColumn;
    
    @FXML
    private TableColumn<User, String> roleColumn;
    
    @FXML
    private TableColumn<User, String> statusColumn;
    
    @FXML
    private TableColumn<User, Void> actionColumn;
    
    @FXML
    private Label totalUsersLabel;
    
    private final UserService userService;
    private ObservableList<User> userList;
    
    public UserManagementController() {
        this.userService = new UserService();
    }
    
    @FXML
    public void initialize() {
        setupTableColumns();
        loadUsers();
    }
    
    /**
     * Thiết lập các cột trong bảng
     */
    private void setupTableColumns() {
        idColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(String.valueOf(data.getValue().getId())));
        
        usernameColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getUsername()));
        
        fullNameColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getFullName()));
        
        emailColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getEmail()));
        
        phoneColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getPhoneNumber()));
        
        roleColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getRoleDisplayName()));
        
        statusColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().isActive() ? "Hoạt động" : "Khóa"));
        
        // Action column with Edit and Delete buttons
        actionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button editButton = new Button("✏️ Sửa");
            private final Button deleteButton = new Button("🗑️ Xóa");
            private final Button resetPwdButton = new Button("🔑 Reset MK");
            private final HBox buttons = new HBox(5, editButton, deleteButton, resetPwdButton);
            
            {
                editButton.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    handleEdit(user);
                });
                
                deleteButton.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    handleDelete(user);
                });
                
                resetPwdButton.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    handleResetPassword(user);
                });
                
                editButton.getStyleClass().add("edit-button");
                deleteButton.getStyleClass().add("delete-button");
                resetPwdButton.getStyleClass().add("secondary-button");
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : buttons);
            }
        });
    }
    
    /**
     * Load danh sách người dùng
     */
    private void loadUsers() {
        List<User> users = userService.getAllUsers();
        userList = FXCollections.observableArrayList(users);
        userTable.setItems(userList);
        totalUsersLabel.setText(String.valueOf(users.size()));
    }
    
    /**
     * Xử lý thêm người dùng mới
     */
    @FXML
    private void handleAdd() {
        Dialog<User> dialog = createUserDialog(null);
        Optional<User> result = dialog.showAndWait();
        
        result.ifPresent(user -> {
            if (userService.addUser(user)) {
                showSuccess("Thêm người dùng thành công!");
                loadUsers();
            } else {
                showError("Không thể thêm người dùng. Username có thể đã tồn tại.");
            }
        });
    }
    
    /**
     * Xử lý sửa thông tin người dùng
     */
    private void handleEdit(User user) {
        Dialog<User> dialog = createUserDialog(user);
        Optional<User> result = dialog.showAndWait();
        
        result.ifPresent(updatedUser -> {
            updatedUser.setId(user.getId());
            if (userService.updateUser(updatedUser)) {
                showSuccess("Cập nhật người dùng thành công!");
                loadUsers();
            } else {
                showError("Không thể cập nhật người dùng.");
            }
        });
    }
    
    /**
     * Xử lý xóa người dùng
     */
    private void handleDelete(User user) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận xóa");
        alert.setHeaderText("Xóa người dùng: " + user.getFullName());
        alert.setContentText("Bạn có chắc chắn muốn xóa người dùng này?\nHành động này không thể hoàn tác.");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                if (userService.deleteUser(user.getId())) {
                    showSuccess("Xóa người dùng thành công!");
                    loadUsers();
                } else {
                    showError("Không thể xóa người dùng.");
                }
            }
        });
    }
    
    /**
     * Xử lý reset mật khẩu
     */
    private void handleResetPassword(User user) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Reset mật khẩu");
        dialog.setHeaderText("Reset mật khẩu cho: " + user.getFullName());
        dialog.setContentText("Mật khẩu mới:");
        
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(newPassword -> {
            if (newPassword.length() < 6) {
                showError("Mật khẩu phải có ít nhất 6 ký tự!");
                return;
            }
            
            if (userService.resetPassword(user.getId(), newPassword)) {
                showSuccess("Reset mật khẩu thành công!");
            } else {
                showError("Không thể reset mật khẩu.");
            }
        });
    }
    
    /**
     * Xử lý tìm kiếm
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText().trim();
        List<User> users = userService.searchUsers(keyword);
        userList = FXCollections.observableArrayList(users);
        userTable.setItems(userList);
        totalUsersLabel.setText(String.valueOf(users.size()));
    }
    
    /**
     * Xử lý làm mới
     */
    @FXML
    private void handleRefresh() {
        searchField.clear();
        loadUsers();
    }
    
    /**
     * Tạo dialog thêm/sửa người dùng
     */
    private Dialog<User> createUserDialog(User existingUser) {
        Dialog<User> dialog = new Dialog<>();
        dialog.setTitle(existingUser == null ? "Thêm người dùng mới" : "Sửa thông tin người dùng");
        dialog.setHeaderText(null);
        
        // Set button types
        ButtonType saveButtonType = new ButtonType("Lưu", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
        
        // Create form
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        if (existingUser != null) {
            usernameField.setText(existingUser.getUsername());
        }
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password (để trống nếu không đổi)");
        
        TextField fullNameField = new TextField();
        fullNameField.setPromptText("Họ và tên");
        if (existingUser != null) {
            fullNameField.setText(existingUser.getFullName());
        }
        
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        if (existingUser != null) {
            emailField.setText(existingUser.getEmail());
        }
        
        TextField phoneField = new TextField();
        phoneField.setPromptText("Số điện thoại");
        if (existingUser != null) {
            phoneField.setText(existingUser.getPhoneNumber());
        }
        
        ComboBox<UserRole> roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll(UserRole.values());
        roleComboBox.setConverter(new javafx.util.StringConverter<UserRole>() {
            @Override
            public String toString(UserRole role) {
                return role != null ? role.getDisplayName() : "";
            }
            
            @Override
            public UserRole fromString(String string) {
                return null;
            }
        });
        if (existingUser != null) {
            roleComboBox.setValue(existingUser.getRole());
        } else {
            roleComboBox.setValue(UserRole.RECEPTIONIST);
        }
        
        CheckBox activeCheckBox = new CheckBox("Hoạt động");
        activeCheckBox.setSelected(existingUser == null || existingUser.isActive());
        
        grid.add(new Label("Username:"), 0, 0);
        grid.add(usernameField, 1, 0);
        
        if (existingUser == null) {
            grid.add(new Label("Password:"), 0, 1);
            grid.add(passwordField, 1, 1);
        }
        
        grid.add(new Label("Họ và tên:"), 0, 2);
        grid.add(fullNameField, 1, 2);
        grid.add(new Label("Email:"), 0, 3);
        grid.add(emailField, 1, 3);
        grid.add(new Label("Số điện thoại:"), 0, 4);
        grid.add(phoneField, 1, 4);
        grid.add(new Label("Vai trò:"), 0, 5);
        grid.add(roleComboBox, 1, 5);
        grid.add(new Label("Trạng thái:"), 0, 6);
        grid.add(activeCheckBox, 1, 6);
        
        dialog.getDialogPane().setContent(grid);
        
        // Convert result
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                User user = existingUser != null ? existingUser : new User();
                user.setUsername(usernameField.getText().trim());
                
                if (existingUser == null) {
                    user.setPassword(passwordField.getText());
                } else if (existingUser.getPassword() != null) {
                    user.setPassword(existingUser.getPassword());
                }
                
                user.setFullName(fullNameField.getText().trim());
                user.setEmail(emailField.getText().trim());
                user.setPhoneNumber(phoneField.getText().trim());
                user.setRole(roleComboBox.getValue());
                user.setActive(activeCheckBox.isSelected());
                
                // Validate
                if (user.getUsername().isEmpty() || user.getFullName().isEmpty()) {
                    showError("Username và Họ tên không được để trống!");
                    return null;
                }
                
                if (existingUser == null && (user.getPassword() == null || user.getPassword().isEmpty())) {
                    showError("Password không được để trống khi thêm mới!");
                    return null;
                }
                
                return user;
            }
            return null;
        });
        
        return dialog;
    }
    
    /**
     * Hiển thị thông báo thành công
     */
    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thành công");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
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

