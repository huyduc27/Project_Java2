package vn.vaccination.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import vn.vaccination.model.Vaccine;
import vn.vaccination.service.VaccineService;

/**
 * Controller cho màn hình quản lý vắc xin
 */
public class VaccineManagementController {

    @FXML
    private TableView<Vaccine> vaccineTable;

    @FXML
    private TableColumn<Vaccine, Integer> idColumn;

    @FXML
    private TableColumn<Vaccine, String> codeColumn;

    @FXML
    private TableColumn<Vaccine, String> nameColumn;

    @FXML
    private TableColumn<Vaccine, String> manufacturerColumn;

    @FXML
    private TableColumn<Vaccine, String> preventDiseaseColumn;

    @FXML
    private TableColumn<Vaccine, Integer> dosesColumn;

    @FXML
    private TextField searchField;

    @FXML
    private TextField codeField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField manufacturerField;

    @FXML
    private TextField originField;

    @FXML
    private TextField preventDiseaseField;

    @FXML
    private Spinner<Integer> dosesSpinner;

    @FXML
    private Spinner<Integer> intervalSpinner;

    @FXML
    private TextField ageGroupField;

    @FXML
    private TextField priceField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private CheckBox activeCheckBox;

    private final VaccineService vaccineService;
    private final ObservableList<Vaccine> vaccineList;
    private Vaccine selectedVaccine;

    public VaccineManagementController() {
        this.vaccineService = new VaccineService();
        this.vaccineList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupSpinners();
        loadVaccines();
        setupTableSelection();
    }

    /**
     * Thiết lập bảng
     */
    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        codeColumn.setCellValueFactory(new PropertyValueFactory<>("code"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        manufacturerColumn.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        preventDiseaseColumn.setCellValueFactory(new PropertyValueFactory<>("preventDisease"));
        dosesColumn.setCellValueFactory(new PropertyValueFactory<>("numberOfDoses"));

        vaccineTable.setItems(vaccineList);
    }

    /**
     * Thiết lập Spinners
     */
    private void setupSpinners() {
        dosesSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
        intervalSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 365, 0));
    }

    /**
     * Thiết lập sự kiện chọn hàng trong bảng
     */
    private void setupTableSelection() {
        vaccineTable.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                if (newValue != null) {
                    showVaccineDetails(newValue);
                }
            }
        );
    }

    /**
     * Load danh sách vắc xin
     */
    private void loadVaccines() {
        vaccineList.clear();
        vaccineList.addAll(vaccineService.getAllVaccines());
    }

    /**
     * Hiển thị chi tiết vắc xin
     */
    private void showVaccineDetails(Vaccine vaccine) {
        selectedVaccine = vaccine;
        
        codeField.setText(vaccine.getCode());
        nameField.setText(vaccine.getName());
        manufacturerField.setText(vaccine.getManufacturer());
        originField.setText(vaccine.getOrigin());
        preventDiseaseField.setText(vaccine.getPreventDisease());
        dosesSpinner.getValueFactory().setValue(vaccine.getNumberOfDoses());
        intervalSpinner.getValueFactory().setValue(vaccine.getDosageInterval());
        ageGroupField.setText(vaccine.getAgeGroup());
        priceField.setText(String.valueOf(vaccine.getPrice()));
        descriptionArea.setText(vaccine.getDescription());
        activeCheckBox.setSelected(vaccine.isActive());
    }

    /**
     * Tìm kiếm vắc xin
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText();
        vaccineList.clear();
        vaccineList.addAll(vaccineService.searchVaccines(keyword));
    }

    /**
     * Thêm mới vắc xin
     */
    @FXML
    private void handleAdd() {
        clearForm();
        selectedVaccine = null;
    }

    /**
     * Lưu thông tin vắc xin
     */
    @FXML
    private void handleSave() {
        try {
            Vaccine vaccine = getVaccineFromForm();
            
            boolean success;
            if (selectedVaccine == null) {
                // Thêm mới
                System.out.println("Đang thêm vaccine: " + vaccine.getName());
                success = vaccineService.addVaccine(vaccine);
                System.out.println("Kết quả thêm vaccine: " + success);
            } else {
                // Cập nhật
                vaccine.setId(selectedVaccine.getId());
                System.out.println("Đang cập nhật vaccine ID: " + vaccine.getId());
                success = vaccineService.updateVaccine(vaccine);
                System.out.println("Kết quả cập nhật vaccine: " + success);
            }

            // Luôn refresh table để đảm bảo dữ liệu mới nhất
            loadVaccines();

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", 
                    selectedVaccine == null ? "Thêm vắc xin thành công!" : "Cập nhật vắc xin thành công!");
                clearForm();
                selectedVaccine = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể lưu thông tin vắc xin. Vui lòng kiểm tra console để biết chi tiết.");
            }
        } catch (IllegalArgumentException e) {
            // Refresh table vì có thể đã insert thành công trước khi có exception
            loadVaccines();
            showAlert(Alert.AlertType.WARNING, "Cảnh báo", e.getMessage());
            System.err.println("Validation error: " + e.getMessage());
        } catch (Exception e) {
            // Refresh table vì có thể đã insert thành công trước khi có exception
            loadVaccines();
            showAlert(Alert.AlertType.ERROR, "Lỗi", "Đã xảy ra lỗi: " + e.getMessage());
            System.err.println("Exception in handleSave:");
            e.printStackTrace();
        }
    }

    /**
     * Xóa vắc xin
     */
    @FXML
    private void handleDelete() {
        Vaccine selected = vaccineTable.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Cảnh báo", "Vui lòng chọn vắc xin cần xóa!");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận");
        confirmAlert.setHeaderText("Xóa vắc xin");
        confirmAlert.setContentText("Bạn có chắc chắn muốn xóa vắc xin này?");

        if (confirmAlert.showAndWait().get() == ButtonType.OK) {
            if (vaccineService.deleteVaccine(selected.getId())) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", "Xóa vắc xin thành công!");
                loadVaccines();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể xóa vắc xin!");
            }
        }
    }

    /**
     * Hủy bỏ
     */
    @FXML
    private void handleCancel() {
        clearForm();
        selectedVaccine = null;
    }

    /**
     * Lấy thông tin Vaccine từ form
     */
    private Vaccine getVaccineFromForm() {
        Vaccine vaccine = new Vaccine();
        vaccine.setCode(codeField.getText());
        vaccine.setName(nameField.getText());
        vaccine.setManufacturer(manufacturerField.getText());
        vaccine.setOrigin(originField.getText());
        vaccine.setPreventDisease(preventDiseaseField.getText());
        vaccine.setNumberOfDoses(dosesSpinner.getValue());
        vaccine.setDosageInterval(intervalSpinner.getValue());
        vaccine.setAgeGroup(ageGroupField.getText());
        
        try {
            vaccine.setPrice(Double.parseDouble(priceField.getText()));
        } catch (NumberFormatException e) {
            vaccine.setPrice(0);
        }
        
        vaccine.setDescription(descriptionArea.getText());
        vaccine.setActive(activeCheckBox.isSelected());
        
        return vaccine;
    }

    /**
     * Xóa form
     */
    private void clearForm() {
        codeField.clear();
        nameField.clear();
        manufacturerField.clear();
        originField.clear();
        preventDiseaseField.clear();
        dosesSpinner.getValueFactory().setValue(1);
        intervalSpinner.getValueFactory().setValue(0);
        ageGroupField.clear();
        priceField.clear();
        descriptionArea.clear();
        activeCheckBox.setSelected(true);
        vaccineTable.getSelectionModel().clearSelection();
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

