package vn.vaccination.dao;

import vn.vaccination.model.VaccinationRecord;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class để quản lý dữ liệu VaccinationRecord
 */
public class VaccinationRecordDAO {
    private final Connection connection;

    public VaccinationRecordDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm hồ sơ tiêm chủng mới
     */
    public boolean insert(VaccinationRecord record) {
        String sql = """
            INSERT INTO vaccination_record (person_id, vaccine_id, dose_number, 
                vaccination_date, vaccination_site, vaccinator, lot_number, expiry_date,
                side_effects, next_dose_date, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, record.getPersonId());
            pstmt.setInt(2, record.getVaccineId());
            pstmt.setInt(3, record.getDoseNumber());
            pstmt.setDate(4, Date.valueOf(record.getVaccinationDate()));
            pstmt.setString(5, record.getVaccinationSite());
            pstmt.setString(6, record.getVaccinator());
            pstmt.setString(7, record.getLotNumber());
            pstmt.setDate(8, record.getExpiryDate() != null ? Date.valueOf(record.getExpiryDate()) : null);
            pstmt.setString(9, record.getSideEffects());
            pstmt.setDate(10, record.getNextDoseDate() != null ? Date.valueOf(record.getNextDoseDate()) : null);
            pstmt.setString(11, record.getNotes());
            
            int affected = pstmt.executeUpdate();
            
            if (affected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        record.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thêm vaccination record: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật hồ sơ tiêm chủng
     */
    public boolean update(VaccinationRecord record) {
        String sql = """
            UPDATE vaccination_record SET person_id = ?, vaccine_id = ?, dose_number = ?,
                vaccination_date = ?, vaccination_site = ?, vaccinator = ?, lot_number = ?,
                expiry_date = ?, side_effects = ?, next_dose_date = ?, notes = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, record.getPersonId());
            pstmt.setInt(2, record.getVaccineId());
            pstmt.setInt(3, record.getDoseNumber());
            pstmt.setDate(4, Date.valueOf(record.getVaccinationDate()));
            pstmt.setString(5, record.getVaccinationSite());
            pstmt.setString(6, record.getVaccinator());
            pstmt.setString(7, record.getLotNumber());
            pstmt.setDate(8, record.getExpiryDate() != null ? Date.valueOf(record.getExpiryDate()) : null);
            pstmt.setString(9, record.getSideEffects());
            pstmt.setDate(10, record.getNextDoseDate() != null ? Date.valueOf(record.getNextDoseDate()) : null);
            pstmt.setString(11, record.getNotes());
            pstmt.setInt(12, record.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật vaccination record: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa hồ sơ tiêm chủng
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM vaccination_record WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa vaccination record: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy tất cả hồ sơ tiêm chủng
     */
    public List<VaccinationRecord> findAll() {
        List<VaccinationRecord> records = new ArrayList<>();
        String sql = """
            SELECT vr.*, p.full_name as person_name, v.name as vaccine_name
            FROM vaccination_record vr
            JOIN person p ON vr.person_id = p.id
            JOIN vaccine v ON vr.vaccine_id = v.id
            ORDER BY vr.vaccination_date DESC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                records.add(extractRecordFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách vaccination record: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Tìm hồ sơ tiêm chủng theo ID
     */
    public VaccinationRecord findById(int id) {
        String sql = """
            SELECT vr.*, p.full_name as person_name, v.name as vaccine_name
            FROM vaccination_record vr
            JOIN person p ON vr.person_id = p.id
            JOIN vaccine v ON vr.vaccine_id = v.id
            WHERE vr.id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractRecordFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm vaccination record: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * Lấy hồ sơ tiêm chủng theo person ID
     */
    public List<VaccinationRecord> findByPersonId(int personId) {
        List<VaccinationRecord> records = new ArrayList<>();
        String sql = """
            SELECT vr.*, p.full_name as person_name, v.name as vaccine_name
            FROM vaccination_record vr
            JOIN person p ON vr.person_id = p.id
            JOIN vaccine v ON vr.vaccine_id = v.id
            WHERE vr.person_id = ?
            ORDER BY vr.vaccination_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    records.add(extractRecordFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy vaccination record: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Lấy hồ sơ tiêm chủng theo vaccine ID
     */
    public List<VaccinationRecord> findByVaccineId(int vaccineId) {
        List<VaccinationRecord> records = new ArrayList<>();
        String sql = """
            SELECT vr.*, p.full_name as person_name, v.name as vaccine_name
            FROM vaccination_record vr
            JOIN person p ON vr.person_id = p.id
            JOIN vaccine v ON vr.vaccine_id = v.id
            WHERE vr.vaccine_id = ?
            ORDER BY vr.vaccination_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, vaccineId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    records.add(extractRecordFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy vaccination record: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Tìm kiếm hồ sơ tiêm chủng
     */
    public List<VaccinationRecord> search(String keyword) {
        List<VaccinationRecord> records = new ArrayList<>();
        String sql = """
            SELECT vr.*, p.full_name as person_name, v.name as vaccine_name
            FROM vaccination_record vr
            JOIN person p ON vr.person_id = p.id
            JOIN vaccine v ON vr.vaccine_id = v.id
            WHERE p.full_name LIKE ? OR v.name LIKE ? OR vr.vaccination_site LIKE ?
            ORDER BY vr.vaccination_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    records.add(extractRecordFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm vaccination record: " + e.getMessage());
        }
        
        return records;
    }

    /**
     * Lấy tổng số hồ sơ tiêm chủng
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM vaccination_record";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm vaccination record: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Lấy số lượng mũi đã tiêm của một người cho một vắc xin
     */
    public int getDoseCount(int personId, int vaccineId) {
        String sql = "SELECT COUNT(*) FROM vaccination_record WHERE person_id = ? AND vaccine_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            pstmt.setInt(2, vaccineId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm dose: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Extract VaccinationRecord object từ ResultSet
     */
    private VaccinationRecord extractRecordFromResultSet(ResultSet rs) throws SQLException {
        VaccinationRecord record = new VaccinationRecord();
        record.setId(rs.getInt("id"));
        record.setPersonId(rs.getInt("person_id"));
        record.setVaccineId(rs.getInt("vaccine_id"));
        record.setDoseNumber(rs.getInt("dose_number"));
        
        Date vacDate = rs.getDate("vaccination_date");
        if (vacDate != null) {
            record.setVaccinationDate(vacDate.toLocalDate());
        }
        
        record.setVaccinationSite(rs.getString("vaccination_site"));
        record.setVaccinator(rs.getString("vaccinator"));
        record.setLotNumber(rs.getString("lot_number"));
        
        Date expDate = rs.getDate("expiry_date");
        if (expDate != null) {
            record.setExpiryDate(expDate.toLocalDate());
        }
        
        record.setSideEffects(rs.getString("side_effects"));
        
        Date nextDate = rs.getDate("next_dose_date");
        if (nextDate != null) {
            record.setNextDoseDate(nextDate.toLocalDate());
        }
        
        record.setNotes(rs.getString("notes"));
        
        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            record.setCreatedAt(createdAt.toLocalDateTime());
        }
        
        // Thông tin bổ sung
        record.setPersonName(rs.getString("person_name"));
        record.setVaccineName(rs.getString("vaccine_name"));
        
        return record;
    }
}

