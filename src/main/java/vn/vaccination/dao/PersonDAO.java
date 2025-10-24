package vn.vaccination.dao;

import vn.vaccination.model.Person;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class để quản lý dữ liệu Person
 */
public class PersonDAO {
    private final Connection connection;

    public PersonDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm người dân mới
     */
    public boolean insert(Person person) {
        String sql = """
            INSERT INTO person (citizen_id, full_name, date_of_birth, gender, 
                phone_number, email, address, occupation, health_insurance_number)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, person.getCitizenId());
            pstmt.setString(2, person.getFullName());
            pstmt.setDate(3, Date.valueOf(person.getDateOfBirth()));
            pstmt.setString(4, person.getGender());
            pstmt.setString(5, person.getPhoneNumber());
            pstmt.setString(6, person.getEmail());
            pstmt.setString(7, person.getAddress());
            pstmt.setString(8, person.getOccupation());
            pstmt.setString(9, person.getHealthInsuranceNumber());
            
            int affected = pstmt.executeUpdate();
            
            if (affected > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        person.setId(rs.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Lỗi thêm person: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật thông tin người dân
     */
    public boolean update(Person person) {
        String sql = """
            UPDATE person SET citizen_id = ?, full_name = ?, date_of_birth = ?, 
                gender = ?, phone_number = ?, email = ?, address = ?, 
                occupation = ?, health_insurance_number = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, person.getCitizenId());
            pstmt.setString(2, person.getFullName());
            pstmt.setDate(3, Date.valueOf(person.getDateOfBirth()));
            pstmt.setString(4, person.getGender());
            pstmt.setString(5, person.getPhoneNumber());
            pstmt.setString(6, person.getEmail());
            pstmt.setString(7, person.getAddress());
            pstmt.setString(8, person.getOccupation());
            pstmt.setString(9, person.getHealthInsuranceNumber());
            pstmt.setInt(10, person.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật person: " + e.getMessage());
        }
        return false;
    }

    /**
     * Xóa người dân
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM person WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa person: " + e.getMessage());
        }
        return false;
    }

    /**
     * Lấy tất cả người dân
     */
    public List<Person> findAll() {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM person ORDER BY full_name";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                persons.add(extractPersonFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy danh sách person: " + e.getMessage());
        }
        
        return persons;
    }

    /**
     * Tìm người dân theo ID
     */
    public Person findById(int id) {
        String sql = "SELECT * FROM person WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractPersonFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm person: " + e.getMessage());
        }
        
        return null;
    }

    /**
     * Tìm kiếm người dân theo từ khóa
     */
    public List<Person> search(String keyword) {
        List<Person> persons = new ArrayList<>();
        String sql = """
            SELECT * FROM person 
            WHERE full_name LIKE ? OR citizen_id LIKE ? OR phone_number LIKE ?
            ORDER BY full_name
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    persons.add(extractPersonFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm person: " + e.getMessage());
        }
        
        return persons;
    }

    /**
     * Kiểm tra CCCD đã tồn tại chưa
     */
    public boolean isCitizenIdExists(String citizenId, int excludeId) {
        String sql = "SELECT COUNT(*) FROM person WHERE citizen_id = ? AND id != ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, citizenId);
            pstmt.setInt(2, excludeId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi kiểm tra citizen_id: " + e.getMessage());
        }
        
        return false;
    }

    /**
     * Lấy tổng số người dân
     */
    public int getCount() {
        String sql = "SELECT COUNT(*) FROM person";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đếm person: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Extract Person object từ ResultSet
     */
    private Person extractPersonFromResultSet(ResultSet rs) throws SQLException {
        Person person = new Person();
        person.setId(rs.getInt("id"));
        person.setCitizenId(rs.getString("citizen_id"));
        person.setFullName(rs.getString("full_name"));
        
        Date dob = rs.getDate("date_of_birth");
        if (dob != null) {
            person.setDateOfBirth(dob.toLocalDate());
        }
        
        person.setGender(rs.getString("gender"));
        person.setPhoneNumber(rs.getString("phone_number"));
        person.setEmail(rs.getString("email"));
        person.setAddress(rs.getString("address"));
        person.setOccupation(rs.getString("occupation"));
        person.setHealthInsuranceNumber(rs.getString("health_insurance_number"));
        
        return person;
    }
}

