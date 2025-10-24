package vn.vaccination.service;

import vn.vaccination.dao.AppointmentDAO;
import vn.vaccination.model.Appointment;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class để xử lý business logic cho Appointment
 */
public class AppointmentService {
    private final AppointmentDAO appointmentDAO;

    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
    }

    /**
     * Thêm lịch hẹn mới
     */
    public boolean addAppointment(Appointment appointment) {
        // Validate dữ liệu
        if (!validateAppointment(appointment)) {
            return false;
        }

        // Đặt trạng thái mặc định nếu chưa có
        if (appointment.getStatus() == null || appointment.getStatus().trim().isEmpty()) {
            appointment.setStatus("SCHEDULED");
        }

        return appointmentDAO.insert(appointment);
    }

    /**
     * Cập nhật lịch hẹn
     */
    public boolean updateAppointment(Appointment appointment) {
        // Validate dữ liệu
        if (!validateAppointment(appointment)) {
            return false;
        }

        return appointmentDAO.update(appointment);
    }

    /**
     * Xóa lịch hẹn
     */
    public boolean deleteAppointment(int id) {
        return appointmentDAO.delete(id);
    }

    /**
     * Lấy tất cả lịch hẹn
     */
    public List<Appointment> getAllAppointments() {
        return appointmentDAO.findAll();
    }

    /**
     * Tìm lịch hẹn theo ID
     */
    public Appointment getAppointmentById(int id) {
        return appointmentDAO.findById(id);
    }

    /**
     * Lấy lịch hẹn của một người
     */
    public List<Appointment> getAppointmentsByPerson(int personId) {
        return appointmentDAO.findByPersonId(personId);
    }

    /**
     * Lấy lịch hẹn theo ngày
     */
    public List<Appointment> getAppointmentsByDate(LocalDate date) {
        return appointmentDAO.findByDate(date);
    }

    /**
     * Lấy lịch hẹn theo trạng thái
     */
    public List<Appointment> getAppointmentsByStatus(String status) {
        return appointmentDAO.findByStatus(status);
    }

    /**
     * Tìm kiếm lịch hẹn
     */
    public List<Appointment> searchAppointments(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllAppointments();
        }
        return appointmentDAO.search(keyword.trim());
    }

    /**
     * Lấy tổng số lịch hẹn
     */
    public int getTotalAppointments() {
        return appointmentDAO.getCount();
    }

    /**
     * Đếm số lịch hẹn theo trạng thái
     */
    public int getCountByStatus(String status) {
        return appointmentDAO.getCountByStatus(status);
    }

    /**
     * Cập nhật trạng thái lịch hẹn
     */
    public boolean updateAppointmentStatus(int id, String status) {
        Appointment appointment = appointmentDAO.findById(id);
        if (appointment != null) {
            appointment.setStatus(status);
            return appointmentDAO.update(appointment);
        }
        return false;
    }

    /**
     * Hoàn thành lịch hẹn
     */
    public boolean completeAppointment(int id) {
        return updateAppointmentStatus(id, "COMPLETED");
    }

    /**
     * Hủy lịch hẹn
     */
    public boolean cancelAppointment(int id) {
        return updateAppointmentStatus(id, "CANCELLED");
    }

    /**
     * Validate dữ liệu appointment
     */
    private boolean validateAppointment(Appointment appointment) {
        if (appointment == null) {
            throw new IllegalArgumentException("Thông tin lịch hẹn không được để trống!");
        }

        if (appointment.getPersonId() <= 0) {
            throw new IllegalArgumentException("Vui lòng chọn người dân!");
        }

        if (appointment.getVaccineId() <= 0) {
            throw new IllegalArgumentException("Vui lòng chọn vắc xin!");
        }

        if (appointment.getAppointmentDate() == null) {
            throw new IllegalArgumentException("Ngày hẹn không được để trống!");
        }

        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Ngày hẹn không được là ngày trong quá khứ!");
        }

        if (appointment.getAppointmentTime() == null) {
            throw new IllegalArgumentException("Giờ hẹn không được để trống!");
        }

        if (appointment.getLocation() == null || appointment.getLocation().trim().isEmpty()) {
            throw new IllegalArgumentException("Địa điểm không được để trống!");
        }

        if (appointment.getDoseNumber() <= 0) {
            throw new IllegalArgumentException("Số mũi tiêm phải lớn hơn 0!");
        }

        return true;
    }
}

