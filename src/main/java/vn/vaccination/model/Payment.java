package vn.vaccination.model;

import java.time.LocalDateTime;

/**
 * Model class cho Payment (Thanh toán)
 */
public class Payment {
    private int id;
    private int personId;
    private Integer appointmentId;
    private Integer vaccinationRecordId;
    private double amount;
    private PaymentMethod paymentMethod;
    private LocalDateTime paymentDate;
    private int cashierId;
    private String description;
    private PaymentStatus status;
    private String invoiceNumber;

    // For display purposes
    private String personName;
    private String cashierName;

    public enum PaymentMethod {
        CASH("Tiền mặt"),
        BANK_TRANSFER("Chuyển khoản"),
        CREDIT_CARD("Thẻ tín dụng"),
        MOMO("MoMo"),
        VNPAY("VNPay"),
        ZALOPAY("ZaloPay");

        private final String displayName;

        PaymentMethod(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }

        public static PaymentMethod fromString(String method) {
            return PaymentMethod.valueOf(method);
        }
    }

    public enum PaymentStatus {
        COMPLETED("Hoàn thành"),
        PENDING("Đang chờ"),
        CANCELLED("Đã hủy"),
        REFUNDED("Đã hoàn tiền");

        private final String displayName;

        PaymentStatus(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }

        public static PaymentStatus fromString(String status) {
            return PaymentStatus.valueOf(status);
        }
    }

    // Constructors
    public Payment() {
        this.status = PaymentStatus.COMPLETED;
        this.paymentDate = LocalDateTime.now();
    }

    public Payment(int personId, double amount, PaymentMethod paymentMethod, int cashierId) {
        this();
        this.personId = personId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.cashierId = cashierId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public Integer getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Integer appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Integer getVaccinationRecordId() {
        return vaccinationRecordId;
    }

    public void setVaccinationRecordId(Integer vaccinationRecordId) {
        this.vaccinationRecordId = vaccinationRecordId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public int getCashierId() {
        return cashierId;
    }

    public void setCashierId(int cashierId) {
        this.cashierId = cashierId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getCashierName() {
        return cashierName;
    }

    public void setCashierName(String cashierName) {
        this.cashierName = cashierName;
    }

    public String getPaymentMethodDisplay() {
        return paymentMethod != null ? paymentMethod.getDisplayName() : "";
    }

    public String getStatusDisplay() {
        return status != null ? status.getDisplayName() : "";
    }

    public String getFormattedAmount() {
        return String.format("%,.0f đ", amount);
    }
}

