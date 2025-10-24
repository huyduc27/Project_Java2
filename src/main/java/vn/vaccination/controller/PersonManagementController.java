package vn.vaccination.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import vn.vaccination.model.Person;
import vn.vaccination.service.PersonService;

import java.time.LocalDate;

/**
 * Controller cho màn hình quản lý người dân
 */
public class PersonManagementController {

    @FXML
    private TableView<Person> personTable;

    @FXML
    private TableColumn<Person, Integer> idColumn;

    @FXML
    private TableColumn<Person, String> citizenIdColumn;

    @FXML
    private TableColumn<Person, String> fullNameColumn;

    @FXML
    private TableColumn<Person, LocalDate> dateOfBirthColumn;

    @FXML
    private TableColumn<Person, String> genderColumn;

    @FXML
    private TableColumn<Person, String> phoneColumn;

    @FXML
    private TextField searchField;

    @FXML
    private TextField citizenIdField;

    @FXML
    private TextField fullNameField;

    @FXML
    private DatePicker dateOfBirthPicker;

    @FXML
    private ComboBox<String> genderComboBox;

    @FXML
    private TextField phoneField;

    @FXML
    private TextField emailField;

    @FXML
    private TextArea addressArea;

    @FXML
    private TextField occupationField;

    @FXML
    private TextField healthInsuranceField;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    private final PersonService personService;
    private final ObservableList<Person> personList;
    private Person selectedPerson;

    public PersonManagementController() {
        this.personService = new PersonService();
        this.personList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupGenderComboBox();
        loadPersons();
        setupTableSelection();
    }

    /**
     * Thiết lập bảng
     */
    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        citizenIdColumn.setCellValueFactory(new PropertyValueFactory<>("citizenId"));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        dateOfBirthColumn.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        personTable.setItems(personList);
    }

    /**
     * Thiết lập ComboBox giới tính
     */
    private void setupGenderComboBox() {
        genderComboBox.setItems(FXCollections.observableArrayList("Nam", "Nữ", "Khác"));
    }

    /**
     * Thiết lập sự kiện chọn hàng trong bảng
     */
    private void setupTableSelection() {
        personTable.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                if (newValue != null) {
                    showPersonDetails(newValue);
                }
            }
        );
    }

    /**
     * Load danh sách người dân
     */
    private void loadPersons() {
        personList.clear();
        personList.addAll(personService.getAllPersons());
    }

    /**
     * Hiển thị chi tiết người dân
     */
    private void showPersonDetails(Person person) {
        selectedPerson = person;
        
        citizenIdField.setText(person.getCitizenId());
        fullNameField.setText(person.getFullName());
        dateOfBirthPicker.setValue(person.getDateOfBirth());
        genderComboBox.setValue(person.getGender());
        phoneField.setText(person.getPhoneNumber());
        emailField.setText(person.getEmail());
        addressArea.setText(person.getAddress());
        occupationField.setText(person.getOccupation());
        healthInsuranceField.setText(person.getHealthInsuranceNumber());
    }

    /**
     * Tìm kiếm người dân
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText();
        personList.clear();
        personList.addAll(personService.searchPersons(keyword));
    }

    /**
     * Thêm mới người dân
     */
    @FXML
    private void handleAdd() {
        clearForm();
        selectedPerson = null;
    }

    /**
     * Lưu thông tin người dân
     */
    @FXML
    private void handleSave() {
        try {
            Person person = getPersonFromForm();
            
            boolean success;
            if (selectedPerson == null) {
                // Thêm mới
                success = personService.addPerson(person);
            } else {
                // Cập nhật
                person.setId(selectedPerson.getId());
                success = personService.updatePerson(person);
            }

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", 
                    selectedPerson == null ? "Thêm người dân thành công!" : "Cập nhật người dân thành công!");
                loadPersons();
                clearForm();
                selectedPerson = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể lưu thông tin người dân!");
            }
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", e.getMessage());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", "Đã xảy ra lỗi: " + e.getMessage());
        }
    }

    /**
     * Xóa người dân
     */
    @FXML
    private void handleDelete() {
        Person selected = personTable.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Cảnh báo", "Vui lòng chọn người dân cần xóa!");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận");
        confirmAlert.setHeaderText("Xóa người dân");
        confirmAlert.setContentText("Bạn có chắc chắn muốn xóa người dân này?");

        if (confirmAlert.showAndWait().get() == ButtonType.OK) {
            if (personService.deletePerson(selected.getId())) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", "Xóa người dân thành công!");
                loadPersons();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể xóa người dân!");
            }
        }
    }

    /**
     * Hủy bỏ
     */
    @FXML
    private void handleCancel() {
        clearForm();
        selectedPerson = null;
    }

    /**
     * Lấy thông tin Person từ form
     */
    private Person getPersonFromForm() {
        Person person = new Person();
        person.setCitizenId(citizenIdField.getText());
        person.setFullName(fullNameField.getText());
        person.setDateOfBirth(dateOfBirthPicker.getValue());
        person.setGender(genderComboBox.getValue());
        person.setPhoneNumber(phoneField.getText());
        person.setEmail(emailField.getText());
        person.setAddress(addressArea.getText());
        person.setOccupation(occupationField.getText());
        person.setHealthInsuranceNumber(healthInsuranceField.getText());
        return person;
    }

    /**
     * Xóa form
     */
    private void clearForm() {
        citizenIdField.clear();
        fullNameField.clear();
        dateOfBirthPicker.setValue(null);
        genderComboBox.setValue(null);
        phoneField.clear();
        emailField.clear();
        addressArea.clear();
        occupationField.clear();
        healthInsuranceField.clear();
        personTable.getSelectionModel().clearSelection();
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

