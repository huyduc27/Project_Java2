package vn.vaccination.dao;

import vn.vaccination.model.MedicalRecord;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO class để thao tác với bảng medical_record
 */
public class MedicalRecordDAO {
    private final Connection connection;

    public MedicalRecordDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm hồ sơ bệnh án mới
     */
    public boolean addMedicalRecord(MedicalRecord record) {
        String sql = """
            INSERT INTO medical_record (person_id, doctor_id, visit_date, diagnosis, symptoms, 
                treatment, allergies, chronic_diseases, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, record.getPersonId());
            pstmt.setInt(2, record.getDoctorId());
            pstmt.setString(3, record.getVisitDate().toString());
            pstmt.setString(4, record.getDiagnosis());
            pstmt.setString(5, record.getSymptoms());
            pstmt.setString(6, record.getTreatment());
            pstmt.setString(7, record.getAllergies());
            pstmt.setString(8, record.getChronicDiseases());
            pstmt.setString(9, record.getNotes());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm medical record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật hồ sơ bệnh án
     */
    public boolean updateMedicalRecord(MedicalRecord record) {
        String sql = """
            UPDATE medical_record 
            SET person_id = ?, doctor_id = ?, visit_date = ?, diagnosis = ?, symptoms = ?, 
                treatment = ?, allergies = ?, chronic_diseases = ?, notes = ?, updated_at = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, record.getPersonId());
            pstmt.setInt(2, record.getDoctorId());
            pstmt.setString(3, record.getVisitDate().toString());
            pstmt.setString(4, record.getDiagnosis());
            pstmt.setString(5, record.getSymptoms());
            pstmt.setString(6, record.getTreatment());
            pstmt.setString(7, record.getAllergies());
            pstmt.setString(8, record.getChronicDiseases());
            pstmt.setString(9, record.getNotes());
            pstmt.setString(10, LocalDateTime.now().toString());
            pstmt.setInt(11, record.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật medical record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa hồ sơ bệnh án
     */
    public boolean deleteMedicalRecord(int recordId) {
        String sql = "DELETE FROM medical_record WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, recordId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa medical record: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lấy hồ sơ bệnh án theo ID
     */
    public Optional<MedicalRecord> getMedicalRecordById(int recordId) {
        String sql = """
            SELECT mr.*, p.full_name as person_name, u.full_name as doctor_name
            FROM medical_record mr
            LEFT JOIN person p ON mr.person_id = p.id
            LEFT JOIN user u ON mr.doctor_id = u.id
            WHERE mr.id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, recordId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(extractMedicalRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy medical record: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Lấy hồ sơ bệnh án theo person
     */
    public List<MedicalRecord> getMedicalRecordsByPerson(int personId) {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = """
            SELECT mr.*, p.full_name as person_name, u.full_name as doctor_name
            FROM medical_record mr
            LEFT JOIN person p ON mr.person_id = p.id
            LEFT JOIN user u ON mr.doctor_id = u.id
            WHERE mr.person_id = ?
            ORDER BY mr.visit_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy medical records: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Lấy hồ sơ bệnh án theo doctor
     */
    public List<MedicalRecord> getMedicalRecordsByDoctor(int doctorId) {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = """
            SELECT mr.*, p.full_name as person_name, u.full_name as doctor_name
            FROM medical_record mr
            LEFT JOIN person p ON mr.person_id = p.id
            LEFT JOIN user u ON mr.doctor_id = u.id
            WHERE mr.doctor_id = ?
            ORDER BY mr.visit_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, doctorId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy medical records: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Lấy tất cả hồ sơ bệnh án
     */
    public List<MedicalRecord> getAllMedicalRecords() {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = """
            SELECT mr.*, p.full_name as person_name, u.full_name as doctor_name
            FROM medical_record mr
            LEFT JOIN person p ON mr.person_id = p.id
            LEFT JOIN user u ON mr.doctor_id = u.id
            ORDER BY mr.visit_date DESC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy tất cả medical records: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Tìm kiếm hồ sơ bệnh án
     */
    public List<MedicalRecord> searchMedicalRecords(String keyword) {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = """
            SELECT mr.*, p.full_name as person_name, u.full_name as doctor_name
            FROM medical_record mr
            LEFT JOIN person p ON mr.person_id = p.id
            LEFT JOIN user u ON mr.doctor_id = u.id
            WHERE p.full_name LIKE ? OR mr.diagnosis LIKE ? OR mr.symptoms LIKE ?
            ORDER BY mr.visit_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                records.add(extractMedicalRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm medical records: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Extract MedicalRecord object from ResultSet
     */
    private MedicalRecord extractMedicalRecordFromResultSet(ResultSet rs) throws SQLException {
        MedicalRecord record = new MedicalRecord();
        record.setId(rs.getInt("id"));
        record.setPersonId(rs.getInt("person_id"));
        record.setDoctorId(rs.getInt("doctor_id"));
        
        String visitDate = rs.getString("visit_date");
        if (visitDate != null) {
            record.setVisitDate(LocalDate.parse(visitDate));
        }
        
        record.setDiagnosis(rs.getString("diagnosis"));
        record.setSymptoms(rs.getString("symptoms"));
        record.setTreatment(rs.getString("treatment"));
        record.setAllergies(rs.getString("allergies"));
        record.setChronicDiseases(rs.getString("chronic_diseases"));
        record.setNotes(rs.getString("notes"));
        
        String createdAt = rs.getString("created_at");
        if (createdAt != null) {
            record.setCreatedAt(LocalDateTime.parse(createdAt.replace(" ", "T")));
        }
        
        String updatedAt = rs.getString("updated_at");
        if (updatedAt != null) {
            record.setUpdatedAt(LocalDateTime.parse(updatedAt.replace(" ", "T")));
        }
        
        // Set display names
        record.setPersonName(rs.getString("person_name"));
        record.setDoctorName(rs.getString("doctor_name"));
        
        return record;
    }
}

