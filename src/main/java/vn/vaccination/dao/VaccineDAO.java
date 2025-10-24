package vn.vaccination.dao;

import vn.vaccination.model.Vaccine;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class để quản lý dữ liệu Vaccine
 */
public class VaccineDAO {
    private final Connection connection;

    public VaccineDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm vắc xin mới
     */
    public boolean insert(Vaccine vaccine) {
        String sql = """
            INSERT INTO vaccine (code, name, manufacturer, origin, prevent_disease,
                number_of_doses, dosage_interval, age_group, price, description, is_active)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, vaccine.getCode());
            pstmt.setString(2, vaccine.getName());
            pstmt.setString(3, vaccine.getManufacturer());
            pstmt.setString(4, vaccine.getOrigin());
            pstmt.setString(5, vaccine.getPreventDisease());
            pstmt.setInt(6, vaccine.getNumberOfDoses());
            pstmt.setInt(7, vaccine.getDosageInterval());
            pstmt.setString(8, vaccine.getAgeGroup());
            pstmt.setDouble(9, vaccine.getPrice());
            pstmt.setString(10, vaccine.getDescription());
            pstmt.setBoolean(11, vaccine.isActive());
            
            int affected = pstmt.executeUpdate();
            
            if (affected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        vaccine.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thêm vaccine: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật thông tin vắc xin
     */
    public boolean update(Vaccine vaccine) {
        String sql = """
            UPDATE vaccine SET code = ?, name = ?, manufacturer = ?, origin = ?,
                prevent_disease = ?, number_of_doses = ?, dosage_interval = ?,
                age_group = ?, price = ?, description = ?, is_active = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, vaccine.getCode());
            pstmt.setString(2, vaccine.getName());
            pstmt.setString(3, vaccine.getManufacturer());
            pstmt.setString(4, vaccine.getOrigin());
            pstmt.setString(5, vaccine.getPreventDisease());
            pstmt.setInt(6, vaccine.getNumberOfDoses());
            pstmt.setInt(7, vaccine.getDosageInterval());
            pstmt.setString(8, vaccine.getAgeGroup());
            pstmt.setDouble(9, vaccine.getPrice());
            pstmt.setString(10, vaccine.getDescription());
            pstmt.setBoolean(11, vaccine.isActive());
            pstmt.setInt(12, vaccine.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật vaccine: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa vắc xin
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM vaccine WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa vaccine: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy tất cả vắc xin
     */
    public List<Vaccine> findAll() {
        List<Vaccine> vaccines = new ArrayList<>();
        String sql = "SELECT * FROM vaccine ORDER BY name";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                vaccines.add(extractVaccineFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách vaccine: " + e.getMessage());
        }
        
        return vaccines;
    }

    /**
     * Lấy tất cả vắc xin đang hoạt động
     */
    public List<Vaccine> findAllActive() {
        List<Vaccine> vaccines = new ArrayList<>();
        String sql = "SELECT * FROM vaccine WHERE is_active = 1 ORDER BY name";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                vaccines.add(extractVaccineFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách vaccine: " + e.getMessage());
        }
        
        return vaccines;
    }

    /**
     * Tìm vắc xin theo ID
     */
    public Vaccine findById(int id) {
        String sql = "SELECT * FROM vaccine WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractVaccineFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm vaccine: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * Tìm kiếm vắc xin theo từ khóa
     */
    public List<Vaccine> search(String keyword) {
        List<Vaccine> vaccines = new ArrayList<>();
        String sql = """
            SELECT * FROM vaccine 
            WHERE name LIKE ? OR code LIKE ? OR prevent_disease LIKE ?
            ORDER BY name
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    vaccines.add(extractVaccineFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm vaccine: " + e.getMessage());
        }
        
        return vaccines;
    }

    /**
     * Kiểm tra mã vắc xin đã tồn tại chưa
     */
    public boolean isCodeExists(String code, int excludeId) {
        String sql = "SELECT COUNT(*) FROM vaccine WHERE code = ? AND id != ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, code);
            pstmt.setInt(2, excludeId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi kiểm tra code: " + e.getMessage());
        }
        
        return false;
    }

    /**
     * Lấy tổng số vắc xin
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM vaccine";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm vaccine: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Extract Vaccine object từ ResultSet
     */
    private Vaccine extractVaccineFromResultSet(ResultSet rs) throws SQLException {
        Vaccine vaccine = new Vaccine();
        vaccine.setId(rs.getInt("id"));
        vaccine.setCode(rs.getString("code"));
        vaccine.setName(rs.getString("name"));
        vaccine.setManufacturer(rs.getString("manufacturer"));
        vaccine.setOrigin(rs.getString("origin"));
        vaccine.setPreventDisease(rs.getString("prevent_disease"));
        vaccine.setNumberOfDoses(rs.getInt("number_of_doses"));
        vaccine.setDosageInterval(rs.getInt("dosage_interval"));
        vaccine.setAgeGroup(rs.getString("age_group"));
        vaccine.setPrice(rs.getDouble("price"));
        vaccine.setDescription(rs.getString("description"));
        vaccine.setActive(rs.getBoolean("is_active"));
        
        return vaccine;
    }
}

