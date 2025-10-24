package vn.vaccination.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import vn.vaccination.model.Inventory;
import vn.vaccination.model.Inventory.InventoryStatus;
import vn.vaccination.model.Vaccine;
import vn.vaccination.service.InventoryService;
import vn.vaccination.service.UserService;
import vn.vaccination.service.VaccineService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * Controller cho màn hình quản lý tồn kho
 */
public class InventoryManagementController {
    @FXML
    private TextField searchField;
    
    @FXML
    private ComboBox<String> filterComboBox;
    
    @FXML
    private TableView<Inventory> inventoryTable;
    
    @FXML
    private TableColumn<Inventory, String> idColumn;
    
    @FXML
    private TableColumn<Inventory, String> vaccineCodeColumn;
    
    @FXML
    private TableColumn<Inventory, String> vaccineNameColumn;
    
    @FXML
    private TableColumn<Inventory, String> lotNumberColumn;
    
    @FXML
    private TableColumn<Inventory, String> quantityColumn;
    
    @FXML
    private TableColumn<Inventory, String> expiryDateColumn;
    
    @FXML
    private TableColumn<Inventory, String> supplierColumn;
    
    @FXML
    private TableColumn<Inventory, String> storageColumn;
    
    @FXML
    private TableColumn<Inventory, String> statusColumn;
    
    @FXML
    private TableColumn<Inventory, Void> actionColumn;
    
    @FXML
    private Label totalLotsLabel;
    
    @FXML
    private Label totalQuantityLabel;
    
    @FXML
    private VBox warningBox;
    
    @FXML
    private TextArea warningArea;
    
    private final InventoryService inventoryService;
    private final VaccineService vaccineService;
    private ObservableList<Inventory> inventoryList;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public InventoryManagementController() {
        this.inventoryService = new InventoryService();
        this.vaccineService = new VaccineService();
    }
    
    @FXML
    public void initialize() {
        setupFilterComboBox();
        setupTableColumns();
        loadInventory();
        checkWarnings();
    }
    
    /**
     * Thiết lập filter combo box
     */
    private void setupFilterComboBox() {
        filterComboBox.getItems().addAll(
            "Tất cả",
            "Khả dụng",
            "Sắp hết",
            "Hết hàng",
            "Sắp hết hạn",
            "Hết hạn"
        );
        filterComboBox.setValue("Tất cả");
    }
    
    /**
     * Thiết lập các cột trong bảng
     */
    private void setupTableColumns() {
        idColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(String.valueOf(data.getValue().getId())));
        
        vaccineCodeColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getVaccineCode()));
        
        vaccineNameColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getVaccineName()));
        
        lotNumberColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getLotNumber()));
        
        quantityColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(String.valueOf(data.getValue().getQuantity())));
        
        expiryDateColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getExpiryDate() != null ? 
                data.getValue().getExpiryDate().format(DATE_FORMATTER) : ""));
        
        supplierColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getSupplier()));
        
        storageColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getStorageLocation()));
        
        statusColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getStatusDisplay()));
        
        // Action column
        actionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button viewButton = new Button("👁️ Xem");
            private final Button exportButton = new Button("📤 Xuất");
            private final Button editButton = new Button("✏️ Sửa");
            private final Button deleteButton = new Button("🗑️ Xóa");
            private final HBox buttons = new HBox(5, viewButton, exportButton, editButton, deleteButton);
            
            {
                viewButton.setOnAction(event -> {
                    Inventory inventory = getTableView().getItems().get(getIndex());
                    handleView(inventory);
                });
                
                exportButton.setOnAction(event -> {
                    Inventory inventory = getTableView().getItems().get(getIndex());
                    handleExport(inventory);
                });
                
                editButton.setOnAction(event -> {
                    Inventory inventory = getTableView().getItems().get(getIndex());
                    handleEdit(inventory);
                });
                
                deleteButton.setOnAction(event -> {
                    Inventory inventory = getTableView().getItems().get(getIndex());
                    handleDelete(inventory);
                });
                
                viewButton.getStyleClass().add("view-button");
                exportButton.getStyleClass().add("secondary-button");
                editButton.getStyleClass().add("edit-button");
                deleteButton.getStyleClass().add("delete-button");
            }
            
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : buttons);
            }
        });
    }
    
    /**
     * Load danh sách tồn kho
     */
    private void loadInventory() {
        List<Inventory> inventories = inventoryService.getAllInventory();
        inventoryList = FXCollections.observableArrayList(inventories);
        inventoryTable.setItems(inventoryList);
        
        totalLotsLabel.setText(String.valueOf(inventories.size()));
        
        int totalQuantity = inventories.stream().mapToInt(Inventory::getQuantity).sum();
        totalQuantityLabel.setText(String.valueOf(totalQuantity));
    }
    
    /**
     * Kiểm tra cảnh báo tồn kho
     */
    private void checkWarnings() {
        List<String> warnings = inventoryService.getInventoryWarnings();
        
        if (!warnings.isEmpty()) {
            warningBox.setVisible(true);
            warningBox.setManaged(true);
            warningArea.setText(String.join("\n", warnings));
        }
    }
    
    /**
     * Xử lý nhập kho
     */
    @FXML
    private void handleImport() {
        Dialog<Inventory> dialog = createInventoryDialog(null);
        Optional<Inventory> result = dialog.showAndWait();
        
        result.ifPresent(inventory -> {
            if (inventoryService.addInventory(inventory)) {
                showSuccess("Nhập kho thành công!");
                loadInventory();
                checkWarnings();
            } else {
                showError("Không thể nhập kho.");
            }
        });
    }
    
    /**
     * Xử lý xem chi tiết
     */
    private void handleView(Inventory inventory) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Chi tiết tồn kho");
        alert.setHeaderText(inventory.getVaccineName() + " - Lô " + inventory.getLotNumber());
        
        StringBuilder content = new StringBuilder();
        content.append("Mã vaccine: ").append(inventory.getVaccineCode()).append("\n");
        content.append("Số lượng: ").append(inventory.getQuantity()).append("\n");
        content.append("Ngày nhập: ").append(inventory.getImportDate() != null ? 
            inventory.getImportDate().format(DATE_FORMATTER) : "").append("\n");
        content.append("Ngày hết hạn: ").append(inventory.getExpiryDate() != null ? 
            inventory.getExpiryDate().format(DATE_FORMATTER) : "").append("\n");
        content.append("Nhà cung cấp: ").append(inventory.getSupplier() != null ? inventory.getSupplier() : "").append("\n");
        content.append("Vị trí lưu trữ: ").append(inventory.getStorageLocation() != null ? inventory.getStorageLocation() : "").append("\n");
        content.append("Giá nhập: ").append(inventory.getFormattedPrice()).append("\n");
        content.append("Trạng thái: ").append(inventory.getStatusDisplay()).append("\n");
        
        if (inventory.getNotes() != null && !inventory.getNotes().isEmpty()) {
            content.append("\nGhi chú: ").append(inventory.getNotes());
        }
        
        alert.setContentText(content.toString());
        alert.showAndWait();
    }
    
    /**
     * Xử lý xuất kho
     */
    private void handleExport(Inventory inventory) {
        if (inventory.getQuantity() == 0) {
            showError("Không thể xuất kho vì số lượng = 0!");
            return;
        }
        
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Xuất kho");
        dialog.setHeaderText("Xuất kho: " + inventory.getVaccineName() + " - Lô " + inventory.getLotNumber());
        dialog.setContentText("Số lượng xuất (Còn " + inventory.getQuantity() + "):");
        
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(quantityStr -> {
            try {
                int quantity = Integer.parseInt(quantityStr);
                
                if (quantity <= 0) {
                    showError("Số lượng phải lớn hơn 0!");
                    return;
                }
                
                if (quantity > inventory.getQuantity()) {
                    showError("Số lượng xuất vượt quá tồn kho!");
                    return;
                }
                
                int userId = UserService.getCurrentUser() != null ? 
                    UserService.getCurrentUser().getId() : 1;
                
                if (inventoryService.exportInventory(inventory.getId(), quantity, userId, null, "Xuất kho thủ công")) {
                    showSuccess("Xuất kho thành công!");
                    loadInventory();
                    checkWarnings();
                } else {
                    showError("Không thể xuất kho.");
                }
                
            } catch (NumberFormatException e) {
                showError("Số lượng không hợp lệ!");
            }
        });
    }
    
    /**
     * Xử lý sửa thông tin tồn kho
     */
    private void handleEdit(Inventory inventory) {
        Dialog<Inventory> dialog = createInventoryDialog(inventory);
        Optional<Inventory> result = dialog.showAndWait();
        
        result.ifPresent(updatedInventory -> {
            updatedInventory.setId(inventory.getId());
            if (inventoryService.updateInventory(updatedInventory)) {
                showSuccess("Cập nhật tồn kho thành công!");
                loadInventory();
                checkWarnings();
            } else {
                showError("Không thể cập nhật tồn kho.");
            }
        });
    }
    
    /**
     * Xử lý xóa tồn kho
     */
    private void handleDelete(Inventory inventory) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận xóa");
        alert.setHeaderText("Xóa tồn kho: " + inventory.getVaccineName() + " - Lô " + inventory.getLotNumber());
        alert.setContentText("Bạn có chắc chắn muốn xóa?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                if (inventoryService.deleteInventory(inventory.getId())) {
                    showSuccess("Xóa tồn kho thành công!");
                    loadInventory();
                    checkWarnings();
                } else {
                    showError("Không thể xóa tồn kho.");
                }
            }
        });
    }
    
    /**
     * Xử lý tìm kiếm
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText().trim();
        List<Inventory> inventories = inventoryService.searchInventory(keyword);
        inventoryList = FXCollections.observableArrayList(inventories);
        inventoryTable.setItems(inventoryList);
        totalLotsLabel.setText(String.valueOf(inventories.size()));
    }
    
    /**
     * Xử lý filter
     */
    @FXML
    private void handleFilter() {
        String filter = filterComboBox.getValue();
        List<Inventory> inventories;
        
        switch (filter) {
            case "Khả dụng" -> inventories = inventoryService.getAllInventory().stream()
                .filter(i -> i.getStatus() == InventoryStatus.AVAILABLE)
                .toList();
            case "Sắp hết" -> inventories = inventoryService.getLowStockInventory(10);
            case "Hết hàng" -> inventories = inventoryService.getAllInventory().stream()
                .filter(i -> i.getQuantity() == 0)
                .toList();
            case "Sắp hết hạn" -> inventories = inventoryService.getExpiringSoonInventory(90);
            case "Hết hạn" -> inventories = inventoryService.getAllInventory().stream()
                .filter(Inventory::isExpired)
                .toList();
            default -> inventories = inventoryService.getAllInventory();
        }
        
        inventoryList = FXCollections.observableArrayList(inventories);
        inventoryTable.setItems(inventoryList);
        totalLotsLabel.setText(String.valueOf(inventories.size()));
    }
    
    /**
     * Xử lý làm mới
     */
    @FXML
    private void handleRefresh() {
        searchField.clear();
        filterComboBox.setValue("Tất cả");
        loadInventory();
        checkWarnings();
    }
    
    /**
     * Xử lý báo cáo tồn kho
     */
    @FXML
    private void handleReport() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Báo cáo tồn kho");
        alert.setHeaderText("Tổng quan tồn kho");
        
        List<Inventory> allInventory = inventoryService.getAllInventory();
        int totalLots = allInventory.size();
        int totalQuantity = allInventory.stream().mapToInt(Inventory::getQuantity).sum();
        int lowStock = inventoryService.getLowStockInventory(10).size();
        int expiringSoon = inventoryService.getExpiringSoonInventory(90).size();
        
        StringBuilder content = new StringBuilder();
        content.append("Tổng số lô: ").append(totalLots).append("\n");
        content.append("Tổng số lượng: ").append(totalQuantity).append("\n");
        content.append("Lô sắp hết: ").append(lowStock).append("\n");
        content.append("Lô sắp hết hạn: ").append(expiringSoon).append("\n");
        
        alert.setContentText(content.toString());
        alert.showAndWait();
    }
    
    /**
     * Tạo dialog nhập/sửa tồn kho
     */
    private Dialog<Inventory> createInventoryDialog(Inventory existingInventory) {
        Dialog<Inventory> dialog = new Dialog<>();
        dialog.setTitle(existingInventory == null ? "Nhập kho mới" : "Sửa thông tin tồn kho");
        dialog.setHeaderText(null);
        
        ButtonType saveButtonType = new ButtonType("Lưu", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        // Vaccine selection
        ComboBox<Vaccine> vaccineComboBox = new ComboBox<>();
        List<Vaccine> vaccines = vaccineService.getAllVaccines();
        vaccineComboBox.getItems().addAll(vaccines);
        vaccineComboBox.setConverter(new javafx.util.StringConverter<Vaccine>() {
            @Override
            public String toString(Vaccine vaccine) {
                return vaccine != null ? vaccine.getCode() + " - " + vaccine.getName() : "";
            }
            
            @Override
            public Vaccine fromString(String string) {
                return null;
            }
        });
        
        TextField lotNumberField = new TextField();
        lotNumberField.setPromptText("Số lô");
        
        TextField quantityField = new TextField();
        quantityField.setPromptText("Số lượng");
        
        DatePicker expiryDatePicker = new DatePicker();
        expiryDatePicker.setPromptText("Ngày hết hạn");
        
        TextField supplierField = new TextField();
        supplierField.setPromptText("Nhà cung cấp");
        
        TextField storageField = new TextField();
        storageField.setPromptText("Vị trí lưu trữ");
        
        TextField priceField = new TextField();
        priceField.setPromptText("Giá nhập");
        
        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Ghi chú");
        notesArea.setPrefRowCount(2);
        
        if (existingInventory != null) {
            // Load existing data
            for (Vaccine v : vaccines) {
                if (v.getId() == existingInventory.getVaccineId()) {
                    vaccineComboBox.setValue(v);
                    break;
                }
            }
            lotNumberField.setText(existingInventory.getLotNumber());
            quantityField.setText(String.valueOf(existingInventory.getQuantity()));
            expiryDatePicker.setValue(existingInventory.getExpiryDate());
            supplierField.setText(existingInventory.getSupplier());
            storageField.setText(existingInventory.getStorageLocation());
            priceField.setText(String.valueOf(existingInventory.getImportPrice()));
            notesArea.setText(existingInventory.getNotes());
        }
        
        grid.add(new Label("Vaccine:"), 0, 0);
        grid.add(vaccineComboBox, 1, 0);
        grid.add(new Label("Số lô:"), 0, 1);
        grid.add(lotNumberField, 1, 1);
        grid.add(new Label("Số lượng:"), 0, 2);
        grid.add(quantityField, 1, 2);
        grid.add(new Label("Ngày hết hạn:"), 0, 3);
        grid.add(expiryDatePicker, 1, 3);
        grid.add(new Label("Nhà cung cấp:"), 0, 4);
        grid.add(supplierField, 1, 4);
        grid.add(new Label("Vị trí lưu trữ:"), 0, 5);
        grid.add(storageField, 1, 5);
        grid.add(new Label("Giá nhập:"), 0, 6);
        grid.add(priceField, 1, 6);
        grid.add(new Label("Ghi chú:"), 0, 7);
        grid.add(notesArea, 1, 7);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    Vaccine selectedVaccine = vaccineComboBox.getValue();
                    if (selectedVaccine == null) {
                        showError("Vui lòng chọn vaccine!");
                        return null;
                    }
                    
                    String lotNumber = lotNumberField.getText().trim();
                    if (lotNumber.isEmpty()) {
                        showError("Số lô không được để trống!");
                        return null;
                    }
                    
                    int quantity = Integer.parseInt(quantityField.getText().trim());
                    LocalDate expiryDate = expiryDatePicker.getValue();
                    
                    if (expiryDate == null) {
                        showError("Vui lòng chọn ngày hết hạn!");
                        return null;
                    }
                    
                    double price = 0;
                    if (!priceField.getText().trim().isEmpty()) {
                        price = Double.parseDouble(priceField.getText().trim());
                    }
                    
                    Inventory inventory = new Inventory();
                    inventory.setVaccineId(selectedVaccine.getId());
                    inventory.setLotNumber(lotNumber);
                    inventory.setQuantity(quantity);
                    inventory.setExpiryDate(expiryDate);
                    inventory.setSupplier(supplierField.getText().trim());
                    inventory.setStorageLocation(storageField.getText().trim());
                    inventory.setImportPrice(price);
                    inventory.setNotes(notesArea.getText().trim());
                    
                    return inventory;
                    
                } catch (NumberFormatException e) {
                    showError("Số lượng hoặc giá nhập không hợp lệ!");
                    return null;
                }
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

