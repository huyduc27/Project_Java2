package vn.vaccination.dao;

import vn.vaccination.model.Appointment;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class để quản lý dữ liệu Appointment
 */
public class AppointmentDAO {
    private final Connection connection;

    public AppointmentDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm lịch hẹn mới
     */
    public boolean insert(Appointment appointment) {
        String sql = """
            INSERT INTO appointment (person_id, vaccine_id, appointment_date, appointment_time,
                location, status, dose_number, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, appointment.getPersonId());
            pstmt.setInt(2, appointment.getVaccineId());
            pstmt.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            pstmt.setTime(4, Time.valueOf(appointment.getAppointmentTime()));
            pstmt.setString(5, appointment.getLocation());
            pstmt.setString(6, appointment.getStatus());
            pstmt.setInt(7, appointment.getDoseNumber());
            pstmt.setString(8, appointment.getNotes());
            
            int affected = pstmt.executeUpdate();
            
            if (affected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        appointment.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thêm appointment: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật lịch hẹn
     */
    public boolean update(Appointment appointment) {
        String sql = """
            UPDATE appointment SET person_id = ?, vaccine_id = ?, appointment_date = ?,
                appointment_time = ?, location = ?, status = ?, dose_number = ?, notes = ?,
                updated_at = CURRENT_TIMESTAMP
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, appointment.getPersonId());
            pstmt.setInt(2, appointment.getVaccineId());
            pstmt.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            pstmt.setTime(4, Time.valueOf(appointment.getAppointmentTime()));
            pstmt.setString(5, appointment.getLocation());
            pstmt.setString(6, appointment.getStatus());
            pstmt.setInt(7, appointment.getDoseNumber());
            pstmt.setString(8, appointment.getNotes());
            pstmt.setInt(9, appointment.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật appointment: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa lịch hẹn
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM appointment WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa appointment: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy tất cả lịch hẹn
     */
    public List<Appointment> findAll() {
        List<Appointment> appointments = new ArrayList<>();
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            ORDER BY a.appointment_date DESC, a.appointment_time DESC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                appointments.add(extractAppointmentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách appointment: " + e.getMessage());
        }
        
        return appointments;
    }

    /**
     * Tìm lịch hẹn theo ID
     */
    public Appointment findById(int id) {
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            WHERE a.id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractAppointmentFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm appointment: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * Lấy lịch hẹn theo person ID
     */
    public List<Appointment> findByPersonId(int personId) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            WHERE a.person_id = ?
            ORDER BY a.appointment_date DESC, a.appointment_time DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    appointments.add(extractAppointmentFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy appointment: " + e.getMessage());
        }
        
        return appointments;
    }

    /**
     * Lấy lịch hẹn theo ngày
     */
    public List<Appointment> findByDate(LocalDate date) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            WHERE a.appointment_date = ?
            ORDER BY a.appointment_time
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(date));
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    appointments.add(extractAppointmentFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy appointment theo ngày: " + e.getMessage());
        }
        
        return appointments;
    }

    /**
     * Lấy lịch hẹn theo trạng thái
     */
    public List<Appointment> findByStatus(String status) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            WHERE a.status = ?
            ORDER BY a.appointment_date, a.appointment_time
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    appointments.add(extractAppointmentFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy appointment theo status: " + e.getMessage());
        }
        
        return appointments;
    }

    /**
     * Tìm kiếm lịch hẹn
     */
    public List<Appointment> search(String keyword) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = """
            SELECT a.*, p.full_name as person_name, p.phone_number as person_phone, v.name as vaccine_name
            FROM appointment a
            JOIN person p ON a.person_id = p.id
            JOIN vaccine v ON a.vaccine_id = v.id
            WHERE p.full_name LIKE ? OR v.name LIKE ? OR a.location LIKE ?
            ORDER BY a.appointment_date DESC, a.appointment_time DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    appointments.add(extractAppointmentFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm appointment: " + e.getMessage());
        }
        
        return appointments;
    }

    /**
     * Lấy tổng số lịch hẹn
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM appointment";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm appointment: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Đếm số lịch hẹn theo trạng thái
     */
    public int getCountByStatus(String status) {
        String sql = "SELECT COUNT(*) FROM appointment WHERE status = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, status);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm appointment: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Extract Appointment object từ ResultSet
     */
    private Appointment extractAppointmentFromResultSet(ResultSet rs) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setId(rs.getInt("id"));
        appointment.setPersonId(rs.getInt("person_id"));
        appointment.setVaccineId(rs.getInt("vaccine_id"));
        
        Date appDate = rs.getDate("appointment_date");
        if (appDate != null) {
            appointment.setAppointmentDate(appDate.toLocalDate());
        }
        
        Time appTime = rs.getTime("appointment_time");
        if (appTime != null) {
            appointment.setAppointmentTime(appTime.toLocalTime());
        }
        
        appointment.setLocation(rs.getString("location"));
        appointment.setStatus(rs.getString("status"));
        appointment.setDoseNumber(rs.getInt("dose_number"));
        appointment.setNotes(rs.getString("notes"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            appointment.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        Timestamp updatedAt = rs.getTimestamp("updated_at");
        if (updatedAt != null) {
            appointment.setUpdatedAt(updatedAt.toLocalDateTime());
        }
        
        // Thông tin bổ sung
        appointment.setPersonName(rs.getString("person_name"));
        appointment.setVaccineName(rs.getString("vaccine_name"));
        appointment.setPersonPhone(rs.getString("person_phone"));
        
        return appointment;
    }
}

