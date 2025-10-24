package vn.vaccination.service;

import vn.vaccination.dao.InventoryDAO;
import vn.vaccination.model.Inventory;
import vn.vaccination.model.InventoryTransaction;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class để xử lý business logic cho Inventory
 */
public class InventoryService {
    private final InventoryDAO inventoryDAO;

    public InventoryService() {
        this.inventoryDAO = new InventoryDAO();
    }

    /**
     * Thêm inventory mới
     */
    public boolean addInventory(Inventory inventory) {
        // Validate
        if (inventory.getVaccineId() <= 0) {
            System.err.println("Vaccine ID không hợp lệ");
            return false;
        }
        
        if (inventory.getLotNumber() == null || inventory.getLotNumber().isBlank()) {
            System.err.println("Số lô không được để trống");
            return false;
        }
        
        if (inventory.getQuantity() < 0) {
            System.err.println("Số lượng không được âm");
            return false;
        }
        
        if (inventory.getExpiryDate() == null) {
            System.err.println("Ngày hết hạn không được để trống");
            return false;
        }
        
        if (inventory.getImportDate() == null) {
            inventory.setImportDate(LocalDate.now());
        }
        
        return inventoryDAO.addInventory(inventory);
    }

    /**
     * Cập nhật inventory
     */
    public boolean updateInventory(Inventory inventory) {
        // Validate
        if (inventory.getId() <= 0) {
            System.err.println("Inventory ID không hợp lệ");
            return false;
        }
        
        if (inventory.getVaccineId() <= 0) {
            System.err.println("Vaccine ID không hợp lệ");
            return false;
        }
        
        if (inventory.getLotNumber() == null || inventory.getLotNumber().isBlank()) {
            System.err.println("Số lô không được để trống");
            return false;
        }
        
        if (inventory.getQuantity() < 0) {
            System.err.println("Số lượng không được âm");
            return false;
        }
        
        if (inventory.getExpiryDate() == null) {
            System.err.println("Ngày hết hạn không được để trống");
            return false;
        }
        
        return inventoryDAO.updateInventory(inventory);
    }

    /**
     * Xóa inventory
     */
    public boolean deleteInventory(int inventoryId) {
        return inventoryDAO.deleteInventory(inventoryId);
    }

    /**
     * Lấy inventory theo ID
     */
    public Optional<Inventory> getInventoryById(int inventoryId) {
        return inventoryDAO.getInventoryById(inventoryId);
    }

    /**
     * Lấy inventory theo vaccine
     */
    public List<Inventory> getInventoryByVaccine(int vaccineId) {
        return inventoryDAO.getInventoryByVaccine(vaccineId);
    }

    /**
     * Lấy tất cả inventory
     */
    public List<Inventory> getAllInventory() {
        return inventoryDAO.getAllInventory();
    }

    /**
     * Lấy inventory sắp hết hạn (trong vòng N ngày)
     */
    public List<Inventory> getExpiringSoonInventory(int daysThreshold) {
        return inventoryDAO.getExpiringSoonInventory(daysThreshold);
    }

    /**
     * Lấy inventory sắp hết (số lượng <= threshold)
     */
    public List<Inventory> getLowStockInventory(int threshold) {
        return inventoryDAO.getLowStockInventory(threshold);
    }

    /**
     * Tính tổng số lượng vaccine theo loại
     */
    public int getTotalQuantityByVaccine(int vaccineId) {
        return inventoryDAO.getTotalQuantityByVaccine(vaccineId);
    }

    /**
     * Xuất kho
     */
    public boolean exportInventory(int inventoryId, int quantity, int userId, Integer vaccinationRecordId, String notes) {
        // Validate
        if (inventoryId <= 0) {
            System.err.println("Inventory ID không hợp lệ");
            return false;
        }
        
        if (quantity <= 0) {
            System.err.println("Số lượng xuất phải lớn hơn 0");
            return false;
        }
        
        if (userId <= 0) {
            System.err.println("User ID không hợp lệ");
            return false;
        }
        
        return inventoryDAO.exportInventory(inventoryId, quantity, userId, vaccinationRecordId, notes);
    }

    /**
     * Thêm inventory transaction
     */
    public boolean addInventoryTransaction(InventoryTransaction transaction) {
        // Validate
        if (transaction.getInventoryId() <= 0) {
            System.err.println("Inventory ID không hợp lệ");
            return false;
        }
        
        if (transaction.getTransactionType() == null) {
            System.err.println("Transaction type không được để trống");
            return false;
        }
        
        if (transaction.getQuantity() <= 0) {
            System.err.println("Số lượng phải lớn hơn 0");
            return false;
        }
        
        if (transaction.getUserId() <= 0) {
            System.err.println("User ID không hợp lệ");
            return false;
        }
        
        return inventoryDAO.addInventoryTransaction(transaction);
    }

    /**
     * Lấy transaction history
     */
    public List<InventoryTransaction> getTransactionHistory(Integer inventoryId, Integer userId) {
        return inventoryDAO.getTransactionHistory(inventoryId, userId);
    }

    /**
     * Tìm kiếm inventory
     */
    public List<Inventory> searchInventory(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllInventory();
        }
        return inventoryDAO.searchInventory(keyword);
    }

    /**
     * Kiểm tra cảnh báo (sắp hết hạn hoặc sắp hết hàng)
     */
    public List<String> getInventoryWarnings() {
        List<String> warnings = new ArrayList<>();
        
        // Cảnh báo sắp hết hạn (trong vòng 90 ngày)
        List<Inventory> expiringSoon = getExpiringSoonInventory(90);
        for (Inventory inv : expiringSoon) {
            warnings.add(String.format("Vaccine %s (Lô %s) sắp hết hạn: %s", 
                inv.getVaccineName(), inv.getLotNumber(), inv.getExpiryDate()));
        }
        
        // Cảnh báo sắp hết hàng (số lượng <= 10)
        List<Inventory> lowStock = getLowStockInventory(10);
        for (Inventory inv : lowStock) {
            warnings.add(String.format("Vaccine %s (Lô %s) sắp hết hàng: còn %d", 
                inv.getVaccineName(), inv.getLotNumber(), inv.getQuantity()));
        }
        
        return warnings;
    }
}

