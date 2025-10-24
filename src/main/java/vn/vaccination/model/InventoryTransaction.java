package vn.vaccination.model;

import java.time.LocalDateTime;

/**
 * Model class cho Inventory Transaction (Giao dịch nhập/xuất kho)
 */
public class InventoryTransaction {
    private int id;
    private int inventoryId;
    private TransactionType transactionType;
    private int quantity;
    private LocalDateTime transactionDate;
    private int userId;
    private Integer vaccinationRecordId;
    private String notes;

    // For display purposes
    private String userName;
    private String vaccineName;
    private String lotNumber;

    public enum TransactionType {
        IMPORT("Nhập kho"),
        EXPORT("Xuất kho"),
        ADJUSTMENT("Điều chỉnh"),
        RETURN("Trả lại"),
        EXPIRED("Hủy hết hạn");

        private final String displayName;

        TransactionType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }

        public static TransactionType fromString(String type) {
            return TransactionType.valueOf(type);
        }
    }

    // Constructors
    public InventoryTransaction() {
        this.transactionDate = LocalDateTime.now();
    }

    public InventoryTransaction(int inventoryId, TransactionType transactionType, int quantity, int userId) {
        this();
        this.inventoryId = inventoryId;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.userId = userId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(int inventoryId) {
        this.inventoryId = inventoryId;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Integer getVaccinationRecordId() {
        return vaccinationRecordId;
    }

    public void setVaccinationRecordId(Integer vaccinationRecordId) {
        this.vaccinationRecordId = vaccinationRecordId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    public String getTransactionTypeDisplay() {
        return transactionType != null ? transactionType.getDisplayName() : "";
    }
}

