package vn.vaccination.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import vn.vaccination.model.Payment;
import vn.vaccination.model.Payment.PaymentMethod;
import vn.vaccination.model.Payment.PaymentStatus;
import vn.vaccination.model.Person;
import vn.vaccination.service.PaymentService;
import vn.vaccination.service.PersonService;
import vn.vaccination.service.UserService;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * Controller cho màn hình quản lý thanh toán
 */
public class PaymentManagementController {
    @FXML
    private TextField searchField;
    
    @FXML
    private TableView<Payment> paymentTable;
    
    @FXML
    private TableColumn<Payment, String> idColumn;
    
    @FXML
    private TableColumn<Payment, String> invoiceColumn;
    
    @FXML
    private TableColumn<Payment, String> dateColumn;
    
    @FXML
    private TableColumn<Payment, String> personColumn;
    
    @FXML
    private TableColumn<Payment, String> amountColumn;
    
    @FXML
    private TableColumn<Payment, String> methodColumn;
    
    @FXML
    private TableColumn<Payment, String> statusColumn;
    
    @FXML
    private TableColumn<Payment, String> cashierColumn;
    
    @FXML
    private TableColumn<Payment, Void> actionColumn;
    
    @FXML
    private Label totalPaymentsLabel;
    
    @FXML
    private Label todayRevenueLabel;
    
    @FXML
    private Label monthRevenueLabel;
    
    @FXML
    private Label totalRevenueLabel;
    
    private final PaymentService paymentService;
    private final PersonService personService;
    private ObservableList<Payment> paymentList;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    public PaymentManagementController() {
        this.paymentService = new PaymentService();
        this.personService = new PersonService();
    }
    
    @FXML
    public void initialize() {
        setupTableColumns();
        loadPayments();
        loadStatistics();
    }
    
    /**
     * Thiết lập các cột trong bảng
     */
    private void setupTableColumns() {
        idColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(String.valueOf(data.getValue().getId())));
        
        invoiceColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getInvoiceNumber()));
        
        dateColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getPaymentDate() != null ? 
                data.getValue().getPaymentDate().format(DATE_FORMATTER) : ""));
        
        personColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getPersonName()));
        
        amountColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getFormattedAmount()));
        
        methodColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getPaymentMethodDisplay()));
        
        statusColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getStatusDisplay()));
        
        cashierColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getCashierName()));
        
        // Action column
        actionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button viewButton = new Button("👁️ Xem");
            private final Button deleteButton = new Button("🗑️ Xóa");
            private final HBox buttons = new HBox(5, viewButton, deleteButton);
            
            {
                viewButton.setOnAction(event -> {
                    Payment payment = getTableView().getItems().get(getIndex());
                    handleView(payment);
                });
                
                deleteButton.setOnAction(event -> {
                    Payment payment = getTableView().getItems().get(getIndex());
                    handleDelete(payment);
                });
                
                viewButton.getStyleClass().add("view-button");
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
     * Load danh sách thanh toán
     */
    private void loadPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        paymentList = FXCollections.observableArrayList(payments);
        paymentTable.setItems(paymentList);
        totalPaymentsLabel.setText(String.valueOf(payments.size()));
    }
    
    /**
     * Load thống kê doanh thu
     */
    private void loadStatistics() {
        double todayRevenue = paymentService.getTodayRevenue();
        double monthRevenue = paymentService.getThisMonthRevenue();
        double totalRevenue = paymentService.getTotalRevenue();
        
        todayRevenueLabel.setText(String.format("%,.0f đ", todayRevenue));
        monthRevenueLabel.setText(String.format("%,.0f đ", monthRevenue));
        totalRevenueLabel.setText(String.format("%,.0f đ", totalRevenue));
    }
    
    /**
     * Xử lý thêm thanh toán mới
     */
    @FXML
    private void handleAdd() {
        Dialog<Payment> dialog = createPaymentDialog(null);
        Optional<Payment> result = dialog.showAndWait();
        
        result.ifPresent(payment -> {
            // Set cashier ID từ current user
            if (UserService.getCurrentUser() != null) {
                payment.setCashierId(UserService.getCurrentUser().getId());
            }
            
            if (paymentService.addPayment(payment)) {
                showSuccess("Ghi nhận thanh toán thành công!");
                loadPayments();
                loadStatistics();
            } else {
                showError("Không thể ghi nhận thanh toán.");
            }
        });
    }
    
    /**
     * Xử lý xem chi tiết thanh toán
     */
    private void handleView(Payment payment) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Chi tiết thanh toán");
        alert.setHeaderText("Hóa đơn: " + payment.getInvoiceNumber());
        
        StringBuilder content = new StringBuilder();
        content.append("Khách hàng: ").append(payment.getPersonName()).append("\n");
        content.append("Số tiền: ").append(payment.getFormattedAmount()).append("\n");
        content.append("Phương thức: ").append(payment.getPaymentMethodDisplay()).append("\n");
        content.append("Ngày thanh toán: ").append(payment.getPaymentDate().format(DATE_FORMATTER)).append("\n");
        content.append("Thu ngân: ").append(payment.getCashierName()).append("\n");
        content.append("Trạng thái: ").append(payment.getStatusDisplay()).append("\n");
        
        if (payment.getDescription() != null && !payment.getDescription().isEmpty()) {
            content.append("\nMô tả: ").append(payment.getDescription());
        }
        
        alert.setContentText(content.toString());
        alert.showAndWait();
    }
    
    /**
     * Xử lý xóa thanh toán
     */
    private void handleDelete(Payment payment) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận xóa");
        alert.setHeaderText("Xóa thanh toán: " + payment.getInvoiceNumber());
        alert.setContentText("Bạn có chắc chắn muốn xóa thanh toán này?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                if (paymentService.deletePayment(payment.getId())) {
                    showSuccess("Xóa thanh toán thành công!");
                    loadPayments();
                    loadStatistics();
                } else {
                    showError("Không thể xóa thanh toán.");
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
        List<Payment> payments = paymentService.searchPayments(keyword);
        paymentList = FXCollections.observableArrayList(payments);
        paymentTable.setItems(paymentList);
        totalPaymentsLabel.setText(String.valueOf(payments.size()));
    }
    
    /**
     * Xử lý làm mới
     */
    @FXML
    private void handleRefresh() {
        searchField.clear();
        loadPayments();
        loadStatistics();
    }
    
    /**
     * Tạo dialog thêm thanh toán
     */
    private Dialog<Payment> createPaymentDialog(Payment existingPayment) {
        Dialog<Payment> dialog = new Dialog<>();
        dialog.setTitle("Ghi nhận thanh toán");
        dialog.setHeaderText(null);
        
        ButtonType saveButtonType = new ButtonType("Lưu", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
        
        // Person selection
        ComboBox<Person> personComboBox = new ComboBox<>();
        List<Person> persons = personService.getAllPersons();
        personComboBox.getItems().addAll(persons);
        personComboBox.setConverter(new javafx.util.StringConverter<Person>() {
            @Override
            public String toString(Person person) {
                return person != null ? person.getFullName() + " - " + person.getCitizenId() : "";
            }
            
            @Override
            public Person fromString(String string) {
                return null;
            }
        });
        
        TextField amountField = new TextField();
        amountField.setPromptText("Số tiền");
        
        ComboBox<PaymentMethod> methodComboBox = new ComboBox<>();
        methodComboBox.getItems().addAll(PaymentMethod.values());
        methodComboBox.setValue(PaymentMethod.CASH);
        methodComboBox.setConverter(new javafx.util.StringConverter<PaymentMethod>() {
            @Override
            public String toString(PaymentMethod method) {
                return method != null ? method.getDisplayName() : "";
            }
            
            @Override
            public PaymentMethod fromString(String string) {
                return null;
            }
        });
        
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Mô tả (không bắt buộc)");
        descriptionArea.setPrefRowCount(3);
        
        grid.add(new Label("Khách hàng:"), 0, 0);
        grid.add(personComboBox, 1, 0);
        grid.add(new Label("Số tiền:"), 0, 1);
        grid.add(amountField, 1, 1);
        grid.add(new Label("Phương thức:"), 0, 2);
        grid.add(methodComboBox, 1, 2);
        grid.add(new Label("Mô tả:"), 0, 3);
        grid.add(descriptionArea, 1, 3);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    Person selectedPerson = personComboBox.getValue();
                    if (selectedPerson == null) {
                        showError("Vui lòng chọn khách hàng!");
                        return null;
                    }
                    
                    double amount = Double.parseDouble(amountField.getText().trim());
                    if (amount <= 0) {
                        showError("Số tiền phải lớn hơn 0!");
                        return null;
                    }
                    
                    Payment payment = new Payment();
                    payment.setPersonId(selectedPerson.getId());
                    payment.setAmount(amount);
                    payment.setPaymentMethod(methodComboBox.getValue());
                    payment.setDescription(descriptionArea.getText().trim());
                    payment.setStatus(PaymentStatus.COMPLETED);
                    
                    return payment;
                    
                } catch (NumberFormatException e) {
                    showError("Số tiền không hợp lệ!");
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

