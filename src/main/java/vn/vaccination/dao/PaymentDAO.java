package vn.vaccination.dao;

import vn.vaccination.model.Payment;
import vn.vaccination.model.Payment.PaymentMethod;
import vn.vaccination.model.Payment.PaymentStatus;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO class để thao tác với bảng payment
 */
public class PaymentDAO {
    private final Connection connection;

    public PaymentDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm thanh toán mới
     */
    public boolean addPayment(Payment payment) {
        String sql = """
            INSERT INTO payment (person_id, appointment_id, vaccination_record_id, amount, 
                payment_method, payment_date, cashier_id, description, status, invoice_number)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, payment.getPersonId());
            
            if (payment.getAppointmentId() != null) {
                pstmt.setInt(2, payment.getAppointmentId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            
            if (payment.getVaccinationRecordId() != null) {
                pstmt.setInt(3, payment.getVaccinationRecordId());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            
            pstmt.setDouble(4, payment.getAmount());
            pstmt.setString(5, payment.getPaymentMethod().name());
            pstmt.setString(6, payment.getPaymentDate().toString());
            pstmt.setInt(7, payment.getCashierId());
            pstmt.setString(8, payment.getDescription());
            pstmt.setString(9, payment.getStatus().name());
            pstmt.setString(10, payment.getInvoiceNumber());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm payment: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật thanh toán
     */
    public boolean updatePayment(Payment payment) {
        String sql = """
            UPDATE payment 
            SET person_id = ?, appointment_id = ?, vaccination_record_id = ?, amount = ?, 
                payment_method = ?, payment_date = ?, cashier_id = ?, description = ?, 
                status = ?, invoice_number = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, payment.getPersonId());
            
            if (payment.getAppointmentId() != null) {
                pstmt.setInt(2, payment.getAppointmentId());
            } else {
                pstmt.setNull(2, Types.INTEGER);
            }
            
            if (payment.getVaccinationRecordId() != null) {
                pstmt.setInt(3, payment.getVaccinationRecordId());
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            
            pstmt.setDouble(4, payment.getAmount());
            pstmt.setString(5, payment.getPaymentMethod().name());
            pstmt.setString(6, payment.getPaymentDate().toString());
            pstmt.setInt(7, payment.getCashierId());
            pstmt.setString(8, payment.getDescription());
            pstmt.setString(9, payment.getStatus().name());
            pstmt.setString(10, payment.getInvoiceNumber());
            pstmt.setInt(11, payment.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật payment: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa thanh toán
     */
    public boolean deletePayment(int paymentId) {
        String sql = "DELETE FROM payment WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, paymentId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa payment: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lấy thanh toán theo ID
     */
    public Optional<Payment> getPaymentById(int paymentId) {
        String sql = """
            SELECT py.*, p.full_name as person_name, u.full_name as cashier_name
            FROM payment py
            LEFT JOIN person p ON py.person_id = p.id
            LEFT JOIN user u ON py.cashier_id = u.id
            WHERE py.id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, paymentId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(extractPaymentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy payment: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Lấy thanh toán theo person
     */
    public List<Payment> getPaymentsByPerson(int personId) {
        List<Payment> payments = new ArrayList<>();
        String sql = """
            SELECT py.*, p.full_name as person_name, u.full_name as cashier_name
            FROM payment py
            LEFT JOIN person p ON py.person_id = p.id
            LEFT JOIN user u ON py.cashier_id = u.id
            WHERE py.person_id = ?
            ORDER BY py.payment_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, personId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                payments.add(extractPaymentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy payments: " + e.getMessage());
        }
        
        return payments;
    }

    /**
     * Lấy tất cả thanh toán
     */
    public List<Payment> getAllPayments() {
        List<Payment> payments = new ArrayList<>();
        String sql = """
            SELECT py.*, p.full_name as person_name, u.full_name as cashier_name
            FROM payment py
            LEFT JOIN person p ON py.person_id = p.id
            LEFT JOIN user u ON py.cashier_id = u.id
            ORDER BY py.payment_date DESC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                payments.add(extractPaymentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy tất cả payments: " + e.getMessage());
        }
        
        return payments;
    }

    /**
     * Tính tổng doanh thu
     */
    public double getTotalRevenue() {
        String sql = "SELECT SUM(amount) FROM payment WHERE status = 'COMPLETED'";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tính doanh thu: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Tính doanh thu theo khoảng thời gian
     */
    public double getRevenueByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        String sql = """
            SELECT SUM(amount) FROM payment 
            WHERE status = 'COMPLETED' AND payment_date BETWEEN ? AND ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, startDate.toString());
            pstmt.setString(2, endDate.toString());
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tính doanh thu: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Generate invoice number
     */
    public String generateInvoiceNumber() {
        String sql = "SELECT COUNT(*) FROM payment";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                int count = rs.getInt(1) + 1;
                return String.format("INV%06d", count);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tạo invoice number: " + e.getMessage());
        }
        
        return "INV000001";
    }

    /**
     * Tìm kiếm thanh toán
     */
    public List<Payment> searchPayments(String keyword) {
        List<Payment> payments = new ArrayList<>();
        String sql = """
            SELECT py.*, p.full_name as person_name, u.full_name as cashier_name
            FROM payment py
            LEFT JOIN person p ON py.person_id = p.id
            LEFT JOIN user u ON py.cashier_id = u.id
            WHERE p.full_name LIKE ? OR py.invoice_number LIKE ? OR py.description LIKE ?
            ORDER BY py.payment_date DESC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                payments.add(extractPaymentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm payments: " + e.getMessage());
        }
        
        return payments;
    }

    /**
     * Extract Payment object from ResultSet
     */
    private Payment extractPaymentFromResultSet(ResultSet rs) throws SQLException {
        Payment payment = new Payment();
        payment.setId(rs.getInt("id"));
        payment.setPersonId(rs.getInt("person_id"));
        
        int appointmentId = rs.getInt("appointment_id");
        if (!rs.wasNull()) {
            payment.setAppointmentId(appointmentId);
        }
        
        int vaccinationRecordId = rs.getInt("vaccination_record_id");
        if (!rs.wasNull()) {
            payment.setVaccinationRecordId(vaccinationRecordId);
        }
        
        payment.setAmount(rs.getDouble("amount"));
        payment.setPaymentMethod(PaymentMethod.valueOf(rs.getString("payment_method")));
        
        String paymentDate = rs.getString("payment_date");
        if (paymentDate != null) {
            payment.setPaymentDate(LocalDateTime.parse(paymentDate.replace(" ", "T")));
        }
        
        payment.setCashierId(rs.getInt("cashier_id"));
        payment.setDescription(rs.getString("description"));
        payment.setStatus(PaymentStatus.valueOf(rs.getString("status")));
        payment.setInvoiceNumber(rs.getString("invoice_number"));
        
        // Set display names
        payment.setPersonName(rs.getString("person_name"));
        payment.setCashierName(rs.getString("cashier_name"));
        
        return payment;
    }
}

