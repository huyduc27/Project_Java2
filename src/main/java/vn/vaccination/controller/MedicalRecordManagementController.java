package vn.vaccination.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import vn.vaccination.model.MedicalRecord;
import vn.vaccination.model.Person;
import vn.vaccination.service.MedicalRecordService;
import vn.vaccination.service.PersonService;
import vn.vaccination.service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

/**
 * Controller cho màn hình quản lý hồ sơ bệnh án
 */
public class MedicalRecordManagementController {
    @FXML
    private TextField searchField;
    
    @FXML
    private TableView<MedicalRecord> medicalRecordTable;
    
    @FXML
    private TableColumn<MedicalRecord, String> idColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> visitDateColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> personColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> doctorColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> symptomsColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> diagnosisColumn;
    
    @FXML
    private TableColumn<MedicalRecord, String> treatmentColumn;
    
    @FXML
    private TableColumn<MedicalRecord, Void> actionColumn;
    
    @FXML
    private Label totalRecordsLabel;
    
    private final MedicalRecordService medicalRecordService;
    private final PersonService personService;
    private ObservableList<MedicalRecord> medicalRecordList;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public MedicalRecordManagementController() {
        this.medicalRecordService = new MedicalRecordService();
        this.personService = new PersonService();
    }
    
    @FXML
    public void initialize() {
        setupTableColumns();
        loadMedicalRecords();
    }
    
    /**
     * Thiết lập các cột trong bảng
     */
    private void setupTableColumns() {
        idColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(String.valueOf(data.getValue().getId())));
        
        visitDateColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getVisitDate() != null ? 
                data.getValue().getVisitDate().format(DATE_FORMATTER) : ""));
        
        personColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getPersonName()));
        
        doctorColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getDoctorName()));
        
        symptomsColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getSymptoms()));
        
        diagnosisColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getDiagnosis()));
        
        treatmentColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getTreatment()));
        
        // Action column
        actionColumn.setCellFactory(param -> new TableCell<>() {
            private final Button viewButton = new Button("👁️ Xem");
            private final Button editButton = new Button("✏️ Sửa");
            private final Button deleteButton = new Button("🗑️ Xóa");
            private final HBox buttons = new HBox(5, viewButton, editButton, deleteButton);
            
            {
                viewButton.setOnAction(event -> {
                    MedicalRecord record = getTableView().getItems().get(getIndex());
                    handleView(record);
                });
                
                editButton.setOnAction(event -> {
                    MedicalRecord record = getTableView().getItems().get(getIndex());
                    handleEdit(record);
                });
                
                deleteButton.setOnAction(event -> {
                    MedicalRecord record = getTableView().getItems().get(getIndex());
                    handleDelete(record);
                });
                
                viewButton.getStyleClass().add("view-button");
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
     * Load danh sách hồ sơ bệnh án
     */
    private void loadMedicalRecords() {
        List<MedicalRecord> records = medicalRecordService.getAllMedicalRecords();
        medicalRecordList = FXCollections.observableArrayList(records);
        medicalRecordTable.setItems(medicalRecordList);
        totalRecordsLabel.setText(String.valueOf(records.size()));
    }
    
    /**
     * Xử lý thêm hồ sơ bệnh án mới
     */
    @FXML
    private void handleAdd() {
        Dialog<MedicalRecord> dialog = createMedicalRecordDialog(null);
        Optional<MedicalRecord> result = dialog.showAndWait();
        
        result.ifPresent(record -> {
            // Set doctor ID từ current user
            if (UserService.getCurrentUser() != null) {
                record.setDoctorId(UserService.getCurrentUser().getId());
            }
            
            if (medicalRecordService.addMedicalRecord(record)) {
                showSuccess("Thêm hồ sơ bệnh án thành công!");
                loadMedicalRecords();
            } else {
                showError("Không thể thêm hồ sơ bệnh án.");
            }
        });
    }
    
    /**
     * Xử lý xem chi tiết hồ sơ bệnh án
     */
    private void handleView(MedicalRecord record) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Chi tiết hồ sơ bệnh án");
        alert.setHeaderText("Bệnh nhân: " + record.getPersonName());
        
        StringBuilder content = new StringBuilder();
        content.append("Ngày khám: ").append(record.getVisitDate().format(DATE_FORMATTER)).append("\n");
        content.append("Bác sĩ: ").append(record.getDoctorName()).append("\n\n");
        
        content.append("TRIỆU CHỨNG:\n");
        content.append(record.getSymptoms() != null ? record.getSymptoms() : "Không có").append("\n\n");
        
        content.append("CHẨN ĐOÁN:\n");
        content.append(record.getDiagnosis() != null ? record.getDiagnosis() : "Không có").append("\n\n");
        
        content.append("ĐIỀU TRỊ:\n");
        content.append(record.getTreatment() != null ? record.getTreatment() : "Không có").append("\n\n");
        
        if (record.getAllergies() != null && !record.getAllergies().isEmpty()) {
            content.append("DỊ ỨNG:\n").append(record.getAllergies()).append("\n\n");
        }
        
        if (record.getChronicDiseases() != null && !record.getChronicDiseases().isEmpty()) {
            content.append("BỆNH MÃN TÍNH:\n").append(record.getChronicDiseases()).append("\n\n");
        }
        
        if (record.getNotes() != null && !record.getNotes().isEmpty()) {
            content.append("GHI CHÚ:\n").append(record.getNotes());
        }
        
        alert.setContentText(content.toString());
        alert.showAndWait();
    }
    
    /**
     * Xử lý sửa hồ sơ bệnh án
     */
    private void handleEdit(MedicalRecord record) {
        Dialog<MedicalRecord> dialog = createMedicalRecordDialog(record);
        Optional<MedicalRecord> result = dialog.showAndWait();
        
        result.ifPresent(updatedRecord -> {
            updatedRecord.setId(record.getId());
            updatedRecord.setDoctorId(record.getDoctorId());
            if (medicalRecordService.updateMedicalRecord(updatedRecord)) {
                showSuccess("Cập nhật hồ sơ bệnh án thành công!");
                loadMedicalRecords();
            } else {
                showError("Không thể cập nhật hồ sơ bệnh án.");
            }
        });
    }
    
    /**
     * Xử lý xóa hồ sơ bệnh án
     */
    private void handleDelete(MedicalRecord record) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Xác nhận xóa");
        alert.setHeaderText("Xóa hồ sơ bệnh án: " + record.getPersonName());
        alert.setContentText("Bạn có chắc chắn muốn xóa?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                if (medicalRecordService.deleteMedicalRecord(record.getId())) {
                    showSuccess("Xóa hồ sơ bệnh án thành công!");
                    loadMedicalRecords();
                } else {
                    showError("Không thể xóa hồ sơ bệnh án.");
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
        List<MedicalRecord> records = medicalRecordService.searchMedicalRecords(keyword);
        medicalRecordList = FXCollections.observableArrayList(records);
        medicalRecordTable.setItems(medicalRecordList);
        totalRecordsLabel.setText(String.valueOf(records.size()));
    }
    
    /**
     * Xử lý làm mới
     */
    @FXML
    private void handleRefresh() {
        searchField.clear();
        loadMedicalRecords();
    }
    
    /**
     * Tạo dialog thêm/sửa hồ sơ bệnh án
     */
    private Dialog<MedicalRecord> createMedicalRecordDialog(MedicalRecord existingRecord) {
        Dialog<MedicalRecord> dialog = new Dialog<>();
        dialog.setTitle(existingRecord == null ? "Thêm hồ sơ bệnh án mới" : "Sửa hồ sơ bệnh án");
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
        
        DatePicker visitDatePicker = new DatePicker();
        visitDatePicker.setValue(LocalDate.now());
        
        TextArea symptomsArea = new TextArea();
        symptomsArea.setPromptText("Triệu chứng");
        symptomsArea.setPrefRowCount(3);
        
        TextArea diagnosisArea = new TextArea();
        diagnosisArea.setPromptText("Chẩn đoán");
        diagnosisArea.setPrefRowCount(3);
        
        TextArea treatmentArea = new TextArea();
        treatmentArea.setPromptText("Điều trị");
        treatmentArea.setPrefRowCount(3);
        
        TextField allergiesField = new TextField();
        allergiesField.setPromptText("Dị ứng (nếu có)");
        
        TextField chronicField = new TextField();
        chronicField.setPromptText("Bệnh mãn tính (nếu có)");
        
        TextArea notesArea = new TextArea();
        notesArea.setPromptText("Ghi chú");
        notesArea.setPrefRowCount(2);
        
        if (existingRecord != null) {
            // Load existing data
            for (Person p : persons) {
                if (p.getId() == existingRecord.getPersonId()) {
                    personComboBox.setValue(p);
                    break;
                }
            }
            visitDatePicker.setValue(existingRecord.getVisitDate());
            symptomsArea.setText(existingRecord.getSymptoms());
            diagnosisArea.setText(existingRecord.getDiagnosis());
            treatmentArea.setText(existingRecord.getTreatment());
            allergiesField.setText(existingRecord.getAllergies());
            chronicField.setText(existingRecord.getChronicDiseases());
            notesArea.setText(existingRecord.getNotes());
        }
        
        grid.add(new Label("Bệnh nhân:"), 0, 0);
        grid.add(personComboBox, 1, 0);
        grid.add(new Label("Ngày khám:"), 0, 1);
        grid.add(visitDatePicker, 1, 1);
        grid.add(new Label("Triệu chứng:"), 0, 2);
        grid.add(symptomsArea, 1, 2);
        grid.add(new Label("Chẩn đoán:"), 0, 3);
        grid.add(diagnosisArea, 1, 3);
        grid.add(new Label("Điều trị:"), 0, 4);
        grid.add(treatmentArea, 1, 4);
        grid.add(new Label("Dị ứng:"), 0, 5);
        grid.add(allergiesField, 1, 5);
        grid.add(new Label("Bệnh mãn tính:"), 0, 6);
        grid.add(chronicField, 1, 6);
        grid.add(new Label("Ghi chú:"), 0, 7);
        grid.add(notesArea, 1, 7);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                Person selectedPerson = personComboBox.getValue();
                if (selectedPerson == null) {
                    showError("Vui lòng chọn bệnh nhân!");
                    return null;
                }
                
                LocalDate visitDate = visitDatePicker.getValue();
                if (visitDate == null) {
                    showError("Vui lòng chọn ngày khám!");
                    return null;
                }
                
                MedicalRecord record = new MedicalRecord();
                record.setPersonId(selectedPerson.getId());
                record.setVisitDate(visitDate);
                record.setSymptoms(symptomsArea.getText().trim());
                record.setDiagnosis(diagnosisArea.getText().trim());
                record.setTreatment(treatmentArea.getText().trim());
                record.setAllergies(allergiesField.getText().trim());
                record.setChronicDiseases(chronicField.getText().trim());
                record.setNotes(notesArea.getText().trim());
                
                return record;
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

