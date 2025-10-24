package vn.vaccination.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Model class cho Inventory (Tồn kho vaccine)
 */
public class Inventory {
    private int id;
    private int vaccineId;
    private String lotNumber;
    private int quantity;
    private LocalDate manufacturingDate;
    private LocalDate expiryDate;
    private LocalDate importDate;
    private double importPrice;
    private String supplier;
    private String storageLocation;
    private InventoryStatus status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // For display purposes
    private String vaccineName;
    private String vaccineCode;

    public enum InventoryStatus {
        AVAILABLE("Khả dụng"),
        LOW_STOCK("Sắp hết"),
        OUT_OF_STOCK("Hết hàng"),
        EXPIRED("Hết hạn"),
        RESERVED("Đã đặt trước");

        private final String displayName;

        InventoryStatus(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }

        public static InventoryStatus fromString(String status) {
            return InventoryStatus.valueOf(status);
        }
    }

    // Constructors
    public Inventory() {
        this.status = InventoryStatus.AVAILABLE;
    }

    public Inventory(int vaccineId, String lotNumber, int quantity, LocalDate expiryDate) {
        this();
        this.vaccineId = vaccineId;
        this.lotNumber = lotNumber;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.importDate = LocalDate.now();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVaccineId() {
        return vaccineId;
    }

    public void setVaccineId(int vaccineId) {
        this.vaccineId = vaccineId;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        updateStatus();
    }

    public LocalDate getManufacturingDate() {
        return manufacturingDate;
    }

    public void setManufacturingDate(LocalDate manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
        updateStatus();
    }

    public LocalDate getImportDate() {
        return importDate;
    }

    public void setImportDate(LocalDate importDate) {
        this.importDate = importDate;
    }

    public double getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(double importPrice) {
        this.importPrice = importPrice;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public InventoryStatus getStatus() {
        return status;
    }

    public void setStatus(InventoryStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getVaccineCode() {
        return vaccineCode;
    }

    public void setVaccineCode(String vaccineCode) {
        this.vaccineCode = vaccineCode;
    }

    public String getStatusDisplay() {
        return status != null ? status.getDisplayName() : "";
    }

    public boolean isExpired() {
        return expiryDate != null && expiryDate.isBefore(LocalDate.now());
    }

    public boolean isExpiringSoon() {
        if (expiryDate == null) return false;
        LocalDate threeMonthsLater = LocalDate.now().plusMonths(3);
        return expiryDate.isBefore(threeMonthsLater) && !isExpired();
    }

    private void updateStatus() {
        if (isExpired()) {
            this.status = InventoryStatus.EXPIRED;
        } else if (quantity == 0) {
            this.status = InventoryStatus.OUT_OF_STOCK;
        } else if (quantity < 10) {
            this.status = InventoryStatus.LOW_STOCK;
        } else {
            this.status = InventoryStatus.AVAILABLE;
        }
    }

    public String getFormattedPrice() {
        return String.format("%,.0f đ", importPrice);
    }
}

