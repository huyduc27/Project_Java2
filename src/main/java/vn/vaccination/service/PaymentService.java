package vn.vaccination.service;

import vn.vaccination.dao.PaymentDAO;
import vn.vaccination.model.Payment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class để xử lý business logic cho Payment
 */
public class PaymentService {
    private final PaymentDAO paymentDAO;

    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
    }

    /**
     * Thêm thanh toán mới
     */
    public boolean addPayment(Payment payment) {
        // Validate
        if (payment.getPersonId() <= 0) {
            System.err.println("Person ID không hợp lệ");
            return false;
        }
        
        if (payment.getAmount() <= 0) {
            System.err.println("Số tiền phải lớn hơn 0");
            return false;
        }
        
        if (payment.getPaymentMethod() == null) {
            System.err.println("Phương thức thanh toán không được để trống");
            return false;
        }
        
        if (payment.getCashierId() <= 0) {
            System.err.println("Cashier ID không hợp lệ");
            return false;
        }
        
        // Generate invoice number if not exists
        if (payment.getInvoiceNumber() == null || payment.getInvoiceNumber().isBlank()) {
            payment.setInvoiceNumber(paymentDAO.generateInvoiceNumber());
        }
        
        return paymentDAO.addPayment(payment);
    }

    /**
     * Cập nhật thanh toán
     */
    public boolean updatePayment(Payment payment) {
        // Validate
        if (payment.getId() <= 0) {
            System.err.println("Payment ID không hợp lệ");
            return false;
        }
        
        if (payment.getPersonId() <= 0) {
            System.err.println("Person ID không hợp lệ");
            return false;
        }
        
        if (payment.getAmount() <= 0) {
            System.err.println("Số tiền phải lớn hơn 0");
            return false;
        }
        
        if (payment.getPaymentMethod() == null) {
            System.err.println("Phương thức thanh toán không được để trống");
            return false;
        }
        
        return paymentDAO.updatePayment(payment);
    }

    /**
     * Xóa thanh toán
     */
    public boolean deletePayment(int paymentId) {
        return paymentDAO.deletePayment(paymentId);
    }

    /**
     * Lấy thanh toán theo ID
     */
    public Optional<Payment> getPaymentById(int paymentId) {
        return paymentDAO.getPaymentById(paymentId);
    }

    /**
     * Lấy thanh toán theo person
     */
    public List<Payment> getPaymentsByPerson(int personId) {
        return paymentDAO.getPaymentsByPerson(personId);
    }

    /**
     * Lấy tất cả thanh toán
     */
    public List<Payment> getAllPayments() {
        return paymentDAO.getAllPayments();
    }

    /**
     * Tìm kiếm thanh toán
     */
    public List<Payment> searchPayments(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllPayments();
        }
        return paymentDAO.searchPayments(keyword);
    }

    /**
     * Tính tổng doanh thu
     */
    public double getTotalRevenue() {
        return paymentDAO.getTotalRevenue();
    }

    /**
     * Tính doanh thu theo khoảng thời gian
     */
    public double getRevenueByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return paymentDAO.getRevenueByDateRange(startDate, endDate);
    }

    /**
     * Tính doanh thu hôm nay
     */
    public double getTodayRevenue() {
        LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);
        return getRevenueByDateRange(startOfDay, endOfDay);
    }

    /**
     * Tính doanh thu tháng này
     */
    public double getThisMonthRevenue() {
        LocalDateTime startOfMonth = LocalDateTime.now().withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfMonth = startOfMonth.plusMonths(1);
        return getRevenueByDateRange(startOfMonth, endOfMonth);
    }

    /**
     * Tính doanh thu năm này
     */
    public double getThisYearRevenue() {
        LocalDateTime startOfYear = LocalDateTime.now().withDayOfYear(1).toLocalDate().atStartOfDay();
        LocalDateTime endOfYear = startOfYear.plusYears(1);
        return getRevenueByDateRange(startOfYear, endOfYear);
    }

    /**
     * Generate invoice number
     */
    public String generateInvoiceNumber() {
        return paymentDAO.generateInvoiceNumber();
    }
}

