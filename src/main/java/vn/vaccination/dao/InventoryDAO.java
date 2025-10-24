package vn.vaccination.dao;

import vn.vaccination.model.Inventory;
import vn.vaccination.model.Inventory.InventoryStatus;
import vn.vaccination.model.InventoryTransaction;
import vn.vaccination.model.InventoryTransaction.TransactionType;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO class để thao tác với bảng inventory và inventory_transaction
 */
public class InventoryDAO {
    private final Connection connection;

    public InventoryDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    /**
     * Thêm inventory mới
     */
    public boolean addInventory(Inventory inventory) {
        String sql = """
            INSERT INTO inventory (vaccine_id, lot_number, quantity, manufacturing_date, 
                expiry_date, import_date, import_price, supplier, storage_location, status, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, inventory.getVaccineId());
            pstmt.setString(2, inventory.getLotNumber());
            pstmt.setInt(3, inventory.getQuantity());
            pstmt.setString(4, inventory.getManufacturingDate() != null ? inventory.getManufacturingDate().toString() : null);
            pstmt.setString(5, inventory.getExpiryDate().toString());
            pstmt.setString(6, inventory.getImportDate().toString());
            pstmt.setDouble(7, inventory.getImportPrice());
            pstmt.setString(8, inventory.getSupplier());
            pstmt.setString(9, inventory.getStorageLocation());
            pstmt.setString(10, inventory.getStatus().name());
            pstmt.setString(11, inventory.getNotes());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm inventory: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cập nhật inventory
     */
    public boolean updateInventory(Inventory inventory) {
        String sql = """
            UPDATE inventory 
            SET vaccine_id = ?, lot_number = ?, quantity = ?, manufacturing_date = ?, 
                expiry_date = ?, import_date = ?, import_price = ?, supplier = ?, 
                storage_location = ?, status = ?, notes = ?, updated_at = ?
            WHERE id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, inventory.getVaccineId());
            pstmt.setString(2, inventory.getLotNumber());
            pstmt.setInt(3, inventory.getQuantity());
            pstmt.setString(4, inventory.getManufacturingDate() != null ? inventory.getManufacturingDate().toString() : null);
            pstmt.setString(5, inventory.getExpiryDate().toString());
            pstmt.setString(6, inventory.getImportDate().toString());
            pstmt.setDouble(7, inventory.getImportPrice());
            pstmt.setString(8, inventory.getSupplier());
            pstmt.setString(9, inventory.getStorageLocation());
            pstmt.setString(10, inventory.getStatus().name());
            pstmt.setString(11, inventory.getNotes());
            pstmt.setString(12, LocalDateTime.now().toString());
            pstmt.setInt(13, inventory.getId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi cập nhật inventory: " + e.getMessage());
            return false;
        }
    }

    /**
     * Xóa inventory
     */
    public boolean deleteInventory(int inventoryId) {
        String sql = "DELETE FROM inventory WHERE id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, inventoryId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi xóa inventory: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lấy inventory theo ID
     */
    public Optional<Inventory> getInventoryById(int inventoryId) {
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE i.id = ?
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, inventoryId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy inventory: " + e.getMessage());
        }
        
        return Optional.empty();
    }

    /**
     * Lấy inventory theo vaccine
     */
    public List<Inventory> getInventoryByVaccine(int vaccineId) {
        List<Inventory> inventories = new ArrayList<>();
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE i.vaccine_id = ?
            ORDER BY i.expiry_date ASC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, vaccineId);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                inventories.add(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy inventory: " + e.getMessage());
        }
        
        return inventories;
    }

    /**
     * Lấy tất cả inventory
     */
    public List<Inventory> getAllInventory() {
        List<Inventory> inventories = new ArrayList<>();
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            ORDER BY i.expiry_date ASC
        """;
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                inventories.add(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy tất cả inventory: " + e.getMessage());
        }
        
        return inventories;
    }

    /**
     * Lấy inventory sắp hết hạn
     */
    public List<Inventory> getExpiringSoonInventory(int daysThreshold) {
        List<Inventory> inventories = new ArrayList<>();
        LocalDate thresholdDate = LocalDate.now().plusDays(daysThreshold);
        
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE i.expiry_date <= ? AND i.expiry_date >= ? AND i.quantity > 0
            ORDER BY i.expiry_date ASC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, thresholdDate.toString());
            pstmt.setString(2, LocalDate.now().toString());
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                inventories.add(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy inventory sắp hết hạn: " + e.getMessage());
        }
        
        return inventories;
    }

    /**
     * Lấy inventory sắp hết
     */
    public List<Inventory> getLowStockInventory(int threshold) {
        List<Inventory> inventories = new ArrayList<>();
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE i.quantity <= ? AND i.quantity > 0
            ORDER BY i.quantity ASC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, threshold);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                inventories.add(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy inventory sắp hết: " + e.getMessage());
        }
        
        return inventories;
    }

    /**
     * Tính tổng số lượng vaccine theo loại
     */
    public int getTotalQuantityByVaccine(int vaccineId) {
        String sql = """
            SELECT SUM(quantity) FROM inventory 
            WHERE vaccine_id = ? AND status = 'AVAILABLE'
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, vaccineId);
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tính tổng số lượng: " + e.getMessage());
        }
        
        return 0;
    }

    /**
     * Xuất kho (giảm số lượng)
     */
    public boolean exportInventory(int inventoryId, int quantity, int userId, Integer vaccinationRecordId, String notes) {
        try {
            connection.setAutoCommit(false);
            
            // Lấy inventory hiện tại
            Optional<Inventory> inventoryOpt = getInventoryById(inventoryId);
            if (inventoryOpt.isEmpty()) {
                connection.rollback();
                return false;
            }
            
            Inventory inventory = inventoryOpt.get();
            if (inventory.getQuantity() < quantity) {
                connection.rollback();
                System.err.println("Không đủ số lượng tồn kho");
                return false;
            }
            
            // Cập nhật số lượng
            inventory.setQuantity(inventory.getQuantity() - quantity);
            if (!updateInventory(inventory)) {
                connection.rollback();
                return false;
            }
            
            // Thêm transaction log
            InventoryTransaction transaction = new InventoryTransaction(
                inventoryId, TransactionType.EXPORT, quantity, userId
            );
            transaction.setVaccinationRecordId(vaccinationRecordId);
            transaction.setNotes(notes);
            
            if (!addInventoryTransaction(transaction)) {
                connection.rollback();
                return false;
            }
            
            connection.commit();
            return true;
            
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                System.err.println("Lỗi rollback: " + ex.getMessage());
            }
            System.err.println("Lỗi xuất kho: " + e.getMessage());
            return false;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Lỗi set auto commit: " + e.getMessage());
            }
        }
    }

    /**
     * Thêm inventory transaction
     */
    public boolean addInventoryTransaction(InventoryTransaction transaction) {
        String sql = """
            INSERT INTO inventory_transaction (inventory_id, transaction_type, quantity, 
                transaction_date, user_id, vaccination_record_id, notes)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, transaction.getInventoryId());
            pstmt.setString(2, transaction.getTransactionType().name());
            pstmt.setInt(3, transaction.getQuantity());
            pstmt.setString(4, transaction.getTransactionDate().toString());
            pstmt.setInt(5, transaction.getUserId());
            
            if (transaction.getVaccinationRecordId() != null) {
                pstmt.setInt(6, transaction.getVaccinationRecordId());
            } else {
                pstmt.setNull(6, Types.INTEGER);
            }
            
            pstmt.setString(7, transaction.getNotes());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm inventory transaction: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lấy transaction history
     */
    public List<InventoryTransaction> getTransactionHistory(Integer inventoryId, Integer userId) {
        List<InventoryTransaction> transactions = new ArrayList<>();
        StringBuilder sql = new StringBuilder("""
            SELECT it.*, u.full_name as user_name, v.name as vaccine_name, i.lot_number
            FROM inventory_transaction it
            LEFT JOIN user u ON it.user_id = u.id
            LEFT JOIN inventory i ON it.inventory_id = i.id
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE 1=1
        """);
        
        if (inventoryId != null) {
            sql.append(" AND it.inventory_id = ?");
        }
        if (userId != null) {
            sql.append(" AND it.user_id = ?");
        }
        
        sql.append(" ORDER BY it.transaction_date DESC");
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql.toString())) {
            int paramIndex = 1;
            if (inventoryId != null) {
                pstmt.setInt(paramIndex++, inventoryId);
            }
            if (userId != null) {
                pstmt.setInt(paramIndex++, userId);
            }
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                transactions.add(extractTransactionFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy transaction history: " + e.getMessage());
        }
        
        return transactions;
    }

    /**
     * Tìm kiếm inventory
     */
    public List<Inventory> searchInventory(String keyword) {
        List<Inventory> inventories = new ArrayList<>();
        String sql = """
            SELECT i.*, v.name as vaccine_name, v.code as vaccine_code
            FROM inventory i
            LEFT JOIN vaccine v ON i.vaccine_id = v.id
            WHERE v.name LIKE ? OR v.code LIKE ? OR i.lot_number LIKE ? OR i.supplier LIKE ?
            ORDER BY i.expiry_date ASC
        """;
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchPattern = "%" + keyword + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            pstmt.setString(4, searchPattern);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                inventories.add(extractInventoryFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi tìm kiếm inventory: " + e.getMessage());
        }
        
        return inventories;
    }

    /**
     * Extract Inventory object from ResultSet
     */
    private Inventory extractInventoryFromResultSet(ResultSet rs) throws SQLException {
        Inventory inventory = new Inventory();
        inventory.setId(rs.getInt("id"));
        inventory.setVaccineId(rs.getInt("vaccine_id"));
        inventory.setLotNumber(rs.getString("lot_number"));
        inventory.setQuantity(rs.getInt("quantity"));
        
        String manufacturingDate = rs.getString("manufacturing_date");
        if (manufacturingDate != null) {
            inventory.setManufacturingDate(LocalDate.parse(manufacturingDate));
        }
        
        String expiryDate = rs.getString("expiry_date");
        if (expiryDate != null) {
            inventory.setExpiryDate(LocalDate.parse(expiryDate));
        }
        
        String importDate = rs.getString("import_date");
        if (importDate != null) {
            inventory.setImportDate(LocalDate.parse(importDate));
        }
        
        inventory.setImportPrice(rs.getDouble("import_price"));
        inventory.setSupplier(rs.getString("supplier"));
        inventory.setStorageLocation(rs.getString("storage_location"));
        inventory.setStatus(InventoryStatus.valueOf(rs.getString("status")));
        inventory.setNotes(rs.getString("notes"));
        
        String createdAt = rs.getString("created_at");
        if (createdAt != null) {
            inventory.setCreatedAt(LocalDateTime.parse(createdAt.replace(" ", "T")));
        }
        
        String updatedAt = rs.getString("updated_at");
        if (updatedAt != null) {
            inventory.setUpdatedAt(LocalDateTime.parse(updatedAt.replace(" ", "T")));
        }
        
        // Set display names
        inventory.setVaccineName(rs.getString("vaccine_name"));
        inventory.setVaccineCode(rs.getString("vaccine_code"));
        
        return inventory;
    }

    /**
     * Extract InventoryTransaction object from ResultSet
     */
    private InventoryTransaction extractTransactionFromResultSet(ResultSet rs) throws SQLException {
        InventoryTransaction transaction = new InventoryTransaction();
        transaction.setId(rs.getInt("id"));
        transaction.setInventoryId(rs.getInt("inventory_id"));
        transaction.setTransactionType(TransactionType.valueOf(rs.getString("transaction_type")));
        transaction.setQuantity(rs.getInt("quantity"));
        
        String transactionDate = rs.getString("transaction_date");
        if (transactionDate != null) {
            transaction.setTransactionDate(LocalDateTime.parse(transactionDate.replace(" ", "T")));
        }
        
        transaction.setUserId(rs.getInt("user_id"));
        
        int vaccinationRecordId = rs.getInt("vaccination_record_id");
        if (!rs.wasNull()) {
            transaction.setVaccinationRecordId(vaccinationRecordId);
        }
        
        transaction.setNotes(rs.getString("notes"));
        
        // Set display names
        transaction.setUserName(rs.getString("user_name"));
        transaction.setVaccineName(rs.getString("vaccine_name"));
        transaction.setLotNumber(rs.getString("lot_number"));
        
        return transaction;
    }
}

