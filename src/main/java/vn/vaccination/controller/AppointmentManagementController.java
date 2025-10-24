package vn.vaccination.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import vn.vaccination.model.Appointment;
import vn.vaccination.model.Person;
import vn.vaccination.model.Vaccine;
import vn.vaccination.service.AppointmentService;
import vn.vaccination.service.PersonService;
import vn.vaccination.service.VaccineService;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Controller cho màn hình quản lý lịch hẹn
 */
public class AppointmentManagementController {

    @FXML
    private TableView<Appointment> appointmentTable;

    @FXML
    private TableColumn<Appointment, Integer> idColumn;

    @FXML
    private TableColumn<Appointment, String> personNameColumn;

    @FXML
    private TableColumn<Appointment, String> vaccineNameColumn;

    @FXML
    private TableColumn<Appointment, LocalDate> dateColumn;

    @FXML
    private TableColumn<Appointment, LocalTime> timeColumn;

    @FXML
    private TableColumn<Appointment, String> locationColumn;

    @FXML
    private TableColumn<Appointment, String> statusColumn;

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<Person> personComboBox;

    @FXML
    private ComboBox<Vaccine> vaccineComboBox;

    @FXML
    private DatePicker appointmentDatePicker;

    @FXML
    private Spinner<Integer> hourSpinner;

    @FXML
    private Spinner<Integer> minuteSpinner;

    @FXML
    private TextField locationField;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private Spinner<Integer> doseNumberSpinner;

    @FXML
    private TextArea notesArea;

    private final AppointmentService appointmentService;
    private final PersonService personService;
    private final VaccineService vaccineService;
    private final ObservableList<Appointment> appointmentList;
    private Appointment selectedAppointment;

    public AppointmentManagementController() {
        this.appointmentService = new AppointmentService();
        this.personService = new PersonService();
        this.vaccineService = new VaccineService();
        this.appointmentList = FXCollections.observableArrayList();
    }

    @FXML
    public void initialize() {
        setupTable();
        setupSpinners();
        setupStatusComboBox();
        loadComboBoxData();
        loadAppointments();
        setupTableSelection();
    }

    /**
     * Thiết lập bảng
     */
    private void setupTable() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        personNameColumn.setCellValueFactory(new PropertyValueFactory<>("personName"));
        vaccineNameColumn.setCellValueFactory(new PropertyValueFactory<>("vaccineName"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        appointmentTable.setItems(appointmentList);
    }

    /**
     * Thiết lập Spinners
     */
    private void setupSpinners() {
        hourSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 8));
        minuteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        doseNumberSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
    }

    /**
     * Thiết lập ComboBox trạng thái
     */
    private void setupStatusComboBox() {
        statusComboBox.setItems(FXCollections.observableArrayList(
            "SCHEDULED", "COMPLETED", "CANCELLED", "NO_SHOW"
        ));
        statusComboBox.setValue("SCHEDULED");
    }

    /**
     * Load dữ liệu cho ComboBox
     */
    private void loadComboBoxData() {
        personComboBox.setItems(FXCollections.observableArrayList(personService.getAllPersons()));
        vaccineComboBox.setItems(FXCollections.observableArrayList(vaccineService.getActiveVaccines()));

        // Custom cell factory cho person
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

        // Custom cell factory cho vaccine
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
        appointmentTable.getSelectionModel().selectedItemProperty().addListener(
            (observable, oldValue, newValue) -> {
                if (newValue != null) {
                    showAppointmentDetails(newValue);
                }
            }
        );
    }

    /**
     * Load danh sách lịch hẹn
     */
    private void loadAppointments() {
        appointmentList.clear();
        appointmentList.addAll(appointmentService.getAllAppointments());
    }

    /**
     * Hiển thị chi tiết lịch hẹn
     */
    private void showAppointmentDetails(Appointment appointment) {
        selectedAppointment = appointment;
        
        // Tìm và set person
        Person person = personService.getPersonById(appointment.getPersonId());
        personComboBox.setValue(person);
        
        // Tìm và set vaccine
        Vaccine vaccine = vaccineService.getVaccineById(appointment.getVaccineId());
        vaccineComboBox.setValue(vaccine);
        
        appointmentDatePicker.setValue(appointment.getAppointmentDate());
        
        if (appointment.getAppointmentTime() != null) {
            hourSpinner.getValueFactory().setValue(appointment.getAppointmentTime().getHour());
            minuteSpinner.getValueFactory().setValue(appointment.getAppointmentTime().getMinute());
        }
        
        locationField.setText(appointment.getLocation());
        statusComboBox.setValue(appointment.getStatus());
        doseNumberSpinner.getValueFactory().setValue(appointment.getDoseNumber());
        notesArea.setText(appointment.getNotes());
    }

    /**
     * Tìm kiếm lịch hẹn
     */
    @FXML
    private void handleSearch() {
        String keyword = searchField.getText();
        appointmentList.clear();
        appointmentList.addAll(appointmentService.searchAppointments(keyword));
    }

    /**
     * Thêm mới lịch hẹn
     */
    @FXML
    private void handleAdd() {
        clearForm();
        selectedAppointment = null;
    }

    /**
     * Lưu lịch hẹn
     */
    @FXML
    private void handleSave() {
        try {
            Appointment appointment = getAppointmentFromForm();
            
            boolean success;
            if (selectedAppointment == null) {
                // Thêm mới
                success = appointmentService.addAppointment(appointment);
            } else {
                // Cập nhật
                appointment.setId(selectedAppointment.getId());
                success = appointmentService.updateAppointment(appointment);
            }

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", 
                    selectedAppointment == null ? "Thêm lịch hẹn thành công!" : "Cập nhật lịch hẹn thành công!");
                loadAppointments();
                clearForm();
                selectedAppointment = null;
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể lưu lịch hẹn!");
            }
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", e.getMessage());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Lỗi", "Đã xảy ra lỗi: " + e.getMessage());
        }
    }

    /**
     * Xóa lịch hẹn
     */
    @FXML
    private void handleDelete() {
        Appointment selected = appointmentTable.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Cảnh báo", "Vui lòng chọn lịch hẹn cần xóa!");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Xác nhận");
        confirmAlert.setHeaderText("Xóa lịch hẹn");
        confirmAlert.setContentText("Bạn có chắc chắn muốn xóa lịch hẹn này?");

        if (confirmAlert.showAndWait().get() == ButtonType.OK) {
            if (appointmentService.deleteAppointment(selected.getId())) {
                showAlert(Alert.AlertType.INFORMATION, "Thành công", "Xóa lịch hẹn thành công!");
                loadAppointments();
                clearForm();
            } else {
                showAlert(Alert.AlertType.ERROR, "Lỗi", "Không thể xóa lịch hẹn!");
            }
        }
    }

    /**
     * Hủy bỏ
     */
    @FXML
    private void handleCancel() {
        clearForm();
        selectedAppointment = null;
    }

    /**
     * Lấy thông tin Appointment từ form
     */
    private Appointment getAppointmentFromForm() {
        Appointment appointment = new Appointment();
        
        Person person = personComboBox.getValue();
        if (person != null) {
            appointment.setPersonId(person.getId());
        }
        
        Vaccine vaccine = vaccineComboBox.getValue();
        if (vaccine != null) {
            appointment.setVaccineId(vaccine.getId());
        }
        
        appointment.setAppointmentDate(appointmentDatePicker.getValue());
        
        int hour = hourSpinner.getValue();
        int minute = minuteSpinner.getValue();
        appointment.setAppointmentTime(LocalTime.of(hour, minute));
        
        appointment.setLocation(locationField.getText());
        appointment.setStatus(statusComboBox.getValue());
        appointment.setDoseNumber(doseNumberSpinner.getValue());
        appointment.setNotes(notesArea.getText());
        
        return appointment;
    }

    /**
     * Xóa form
     */
    private void clearForm() {
        personComboBox.setValue(null);
        vaccineComboBox.setValue(null);
        appointmentDatePicker.setValue(null);
        hourSpinner.getValueFactory().setValue(8);
        minuteSpinner.getValueFactory().setValue(0);
        locationField.clear();
        statusComboBox.setValue("SCHEDULED");
        doseNumberSpinner.getValueFactory().setValue(1);
        notesArea.clear();
        appointmentTable.getSelectionModel().clearSelection();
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

