package vn.vaccination.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import vn.vaccination.model.Person;
import vn.vaccination.model.Vaccine;
import vn.vaccination.model.VaccinationRecord;
import vn.vaccination.service.PersonService;
import vn.vaccination.service.VaccineService;
import vn.vaccination.service.VaccinationRecordService;

import java.time.LocalDate;

/**
 * Controller cho màn hình quản lý hồ sơ tiêm chủng
 */
public class RecordManagementController {

    @FXML
    private TableView<VaccinationRecord> recordTable;

    @FXML
    private TableColumn<VaccinationRecord, Integer> idColumn;

    @FXML
    private TableColumn<VaccinationRecord, String> personNameColumn;

    @FXML
    private TableColumn<VaccinationRecord, String> vaccineNameColumn;

    @FXML
    private TableColumn<VaccinationRecord, Integer> doseNumberColumn;

    @FXML
    private TableColumn<VaccinationRecord, LocalDate> vaccinationDateColumn;

    @FXML
    private TableColumn<VaccinationRecord, String> vaccinationSiteColumn;

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<Person> personComboBox;

    @FXML
    private ComboBox<Vaccine> vaccineComboBox;

    @FXML
    private Spinner<Integer> doseNumberSpinner;

    @FXML
    private DatePicker vaccinationDatePicker;

    @FXML
    private TextField vaccinationSiteField;

    @FXML
    private TextField vaccinatorField;

    @FXML
    private TextField lotNumberField;

    @FXML
    private DatePicker expiryDatePicker;

    @FXML
    private TextArea sideEffectsArea;

    @FXML
    private DatePicker nextDoseDatePicker;

    @FXML
    private TextArea notesArea;

    private final VaccinationRecordService recordService;
    private final PersonService personService;
    private final VaccineService vaccineService;
    private final ObservableList<VaccinationRecord> recordList;
    private VaccinationRecord selectedRecord;

    public RecordManagementController() {
        this.recordService = new VaccinationRecordService();
        this.personService = new PersonService();
        this.vaccineService = new VaccineService();
        this.recordList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupSpinner();
        loadComboBoxData();
        loadRecords();
        setupTableSelection();
    }

    /**
     * Thiết lập bảng
     */
    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        personNameColumn.setCellValueFactory(new PropertyValueFactory<>("personName"));
        vaccineNameColumn.setCellValueFactory(new PropertyValueFactory<>("vaccineName"));
        doseNumberColumn.setCellValueFactory(new PropertyValueFactory<>("doseNumber"));
        vaccinationDateColumn.setCellValueFactory(new PropertyValueFactory<>("vaccinationDate"));
        vaccinationSiteColumn.setCellValueFactory(new PropertyValueFactory<>("vaccinationSite"));

        recordTable.setItems(recordList);
    }

    /**
     * Thiết lập Spinner
     */
    private void setupSpinner() {
        doseNumberSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
    }

    /**
     * Load dữ liệu cho ComboBox
     */
    private void loadComboBoxData() {
        personComboBox.setItems(FXCollections.observableArrayList(personService.getAllPersons()));
        vaccineComboBox.setItems(FXCollections.observableArrayList(vaccineService.getActiveVaccines()));

        // Custom cell factory để hiển thị tên
        personComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Person item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getFullName() + " (" + item.getCitizenId() + ")");
                }
            }
        });
        personComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Person item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getFullName() + " (" + item.getCitizenId() + ")");
                }
            }
        });

        vaccineComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Vaccine item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName() + " (" + item.getCode() + ")");
                }
            }
        });
        vaccineComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Vaccine item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName() + " (" + item.getCode() + ")");
                }
            }
        });
    }

    /**
     * Thiết lập sự kiện chọn hàng trong bảng
     */
    private void setupTableSelection() {
        recordTable.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                if (newValue != null) {
                    showRecordDetails(newValue);
                }
            }
        );
    }

    /**
     * Load danh sách hồ sơ tiêm chủng
     */
    private void loadRecords() {
        recordList.clear();
        recordList.addAll(recordService.getAllRecords());
    }

    /**
     * Hiển thị chi tiết hồ sơ
     */
    private void showRecordDetails(VaccinationRecord record) {
        selectedRecord = record;
        
        // Tìm và set person
        Person person = personService.getPersonById(record.getPersonId());
        personComboBox.setValue(person);
        
        // Tìm và set vaccine
        Vaccine vaccine = vaccineService.getVaccineById(record.getVaccineId());
        vaccineComboBox.setValue(vaccine);
        
        doseNumberSpinner.getValueFactory().setValue(record.getDoseNumber());
        vaccinationDatePicker.setValue(record.getVaccinationDate());
        vaccinationSiteField.setText(record.getVaccinationSite());
        vaccinatorField.setText(record.getVaccinator());
        lotNumberField.setText(record.getLotNumber());
        expiryDatePicker.setValue(record.getExpiryDate());
        sideEffectsArea.setText(record.getSideEffects());
        nextDoseDatePicker.setValue(record.getNextDoseDate());
        notesArea.setText(record.getNotes());
    }

    /**
     * Tìm kiếm hồ sơ
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText();
        recordList.clear();
        recordList.addAll(recordService.searchRecords(keyword));
    }

    /**
     * Thêm mới hồ sơ
     */
    @FXML
    private void handleAdd() {
        clearForm();
        selectedRecord = null;
    }

    /**
     * Lưu hồ sơ
     */
    @FXML
    private void handleSave() {
        try {
            VaccinationRecord record = getRecordFromForm();
            
            boolean success;
            if (selectedRecord == null) {
                // Thêm mới
                success = recordService.addRecord(record);
            } else {
                // Cập nhật
                record.setId(selectedRecord.getId());
                success = recordService.updateRecord(record);
            }

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", 
                    selectedRecord == null ? "Thêm hồ sơ thành công!" : "Cập nhật hồ sơ thành công!");
                loadRecords();
                clearForm();
                selectedRecord = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể lưu hồ sơ!");
            }
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", e.getMessage());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", "Đã xảy ra lỗi: " + e.getMessage());
        }
    }

    /**
     * Xóa hồ sơ
     */
    @FXML
    private void handleDelete() {
        VaccinationRecord selected = recordTable.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Cảnh báo", "Vui lòng chọn hồ sơ cần xóa!");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận");
        confirmAlert.setHeaderText("Xóa hồ sơ tiêm chủng");
        confirmAlert.setContentText("Bạn có chắc chắn muốn xóa hồ sơ này?");

        if (confirmAlert.showAndWait().get() == ButtonType.OK) {
            if (recordService.deleteRecord(selected.getId())) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", "Xóa hồ sơ thành công!");
                loadRecords();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể xóa hồ sơ!");
            }
        }
    }

    /**
     * Hủy bỏ
     */
    @FXML
    private void handleCancel() {
        clearForm();
        selectedRecord = null;
    }

    /**
     * Lấy thông tin VaccinationRecord từ form
     */
    private VaccinationRecord getRecordFromForm() {
        VaccinationRecord record = new VaccinationRecord();
        
        Person person = personComboBox.getValue();
        if (person != null) {
            record.setPersonId(person.getId());
        }
        
        Vaccine vaccine = vaccineComboBox.getValue();
        if (vaccine != null) {
            record.setVaccineId(vaccine.getId());
        }
        
        record.setDoseNumber(doseNumberSpinner.getValue());
        record.setVaccinationDate(vaccinationDatePicker.getValue());
        record.setVaccinationSite(vaccinationSiteField.getText());
        record.setVaccinator(vaccinatorField.getText());
        record.setLotNumber(lotNumberField.getText());
        record.setExpiryDate(expiryDatePicker.getValue());
        record.setSideEffects(sideEffectsArea.getText());
        record.setNextDoseDate(nextDoseDatePicker.getValue());
        record.setNotes(notesArea.getText());
        
        return record;
    }

    /**
     * Xóa form
     */
    private void clearForm() {
        personComboBox.setValue(null);
        vaccineComboBox.setValue(null);
        doseNumberSpinner.getValueFactory().setValue(1);
        vaccinationDatePicker.setValue(null);
        vaccinationSiteField.clear();
        vaccinatorField.clear();
        lotNumberField.clear();
        expiryDatePicker.setValue(null);
        sideEffectsArea.clear();
        nextDoseDatePicker.setValue(null);
        notesArea.clear();
        recordTable.getSelectionModel().clearSelection();
    }

    /**
     * Hiển thị thông báo
     */
    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}

