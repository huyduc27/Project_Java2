# 🔄 SƠ ĐỒ LUỒNG DỮ LIỆU HỆ THỐNG

## 📊 CẤU TRÚC TỔNG QUAN

```
┌─────────────────────────────────────────────────────────────────┐
│                      HỆ THỐNG QUẢN LÝ TIÊM CHỦNG                │
└─────────────────────────────────────────────────────────────────┘
                                  │
                                  ▼
        ┌─────────────────────────────────────────────┐
        │          LOGIN & AUTHENTICATION             │
        │  - UserDAO.validateLogin()                  │
        │  - UserService.login()                      │
        └─────────────────────────────────────────────┘
                                  │
                                  ▼
        ┌─────────────────────────────────────────────┐
        │     MAIN CONTROLLER (Role-based UI)         │
        │  - updateUIBasedOnRole()                    │
        │  - setButtonVisibility()                    │
        └─────────────────────────────────────────────┘
                                  │
        ┌─────────────────────────┴────────────────────────┐
        ▼                         ▼                        ▼
   ┌────────┐              ┌──────────┐            ┌──────────┐
   │ ADMIN  │              │ DOCTOR   │            │ CASHIER  │
   │  (ALL) │              │ NURSE    │            │ ...      │
   └────────┘              └──────────┘            └──────────┘
```

---

## 🔗 LIÊN KẾT DỮ LIỆU GIỮA CÁC MODULE

### 1️⃣ PERSON (Trung tâm hệ thống)

```
                    ┌──────────────────┐
                    │      PERSON      │
                    │  (Người dân)     │
                    └──────────────────┘
                            │
        ┌───────────────────┼───────────────────┐
        │                   │                   │
        ▼                   ▼                   ▼
┌───────────────┐   ┌────────────────┐   ┌──────────────┐
│ VACCINATION   │   │  APPOINTMENT   │   │   PAYMENT    │
│   RECORD      │   │  (Lịch hẹn)    │   │ (Thanh toán) │
│ (Hồ sơ tiêm)  │   └────────────────┘   └──────────────┘
└───────────────┘            │                   │
        │                    │                   │
        │                    ▼                   │
        │            ┌──────────────┐            │
        └───────────▶│   VACCINE    │◀───────────┘
                     │  (Vắc xin)   │
                     └──────────────┘
                             │
                             ▼
                     ┌──────────────┐
                     │  INVENTORY   │
                     │ (Tồn kho)    │
                     └──────────────┘
```

**SQL Relationships:**
```sql
vaccination_record.person_id → person.id
vaccination_record.vaccine_id → vaccine.id

appointment.person_id → person.id
appointment.vaccine_id → vaccine.id

payment.person_id → person.id

inventory.vaccine_id → vaccine.id
```

---

### 2️⃣ PAYMENT MODULE (Thanh toán)

```
┌─────────────────────────────────────────────────────────┐
│                   PAYMENT FLOW                          │
└─────────────────────────────────────────────────────────┘

Lễ tân/Khách hàng                Thu ngân (Cashier)
       │                                │
       ▼                                ▼
┌──────────────┐                ┌──────────────────┐
│  APPOINTMENT │───────────────▶│  PAYMENT         │
│  (Đặt lịch)  │                │  (Ghi nhận TT)   │
└──────────────┘                └──────────────────┘
       │                                │
       │                                ├─── person_id (FK → person)
       ▼                                ├─── appointment_id (FK → appointment)
┌──────────────┐                        ├─── cashier_id (FK → user)
│ VACCINATION  │                        └─── invoice_number (UNIQUE)
│   RECORD     │                                │
│ (Tiêm xong)  │───────────────────────────────┤
└──────────────┘                                │
                                                ▼
                                     ┌──────────────────────┐
                                     │  STATISTICS          │
                                     │  - Today Revenue     │
                                     │  - Month Revenue     │
                                     │  - Total Revenue     │
                                     └──────────────────────┘
```

**Code Implementation:**
```java
// PaymentDAO.java
public List<Payment> getAllPayments() {
    String sql = """
        SELECT py.*, 
               p.full_name as person_name,    -- JOIN Person
               u.full_name as cashier_name    -- JOIN User
        FROM payment py
        LEFT JOIN person p ON py.person_id = p.id
        LEFT JOIN user u ON py.cashier_id = u.id
        ORDER BY py.payment_date DESC
    """;
}

// Auto-refresh in Controller
handleAdd() {
    paymentService.addPayment(payment);
    loadPayments();      // ✅ Refresh danh sách
    loadStatistics();    // ✅ Refresh thống kê
}
```

---

### 3️⃣ VACCINATION RECORD FLOW (Hồ sơ tiêm chủng)

```
┌─────────────────────────────────────────────────────────┐
│              VACCINATION RECORD FLOW                    │
└─────────────────────────────────────────────────────────┘

Lễ tân                   Điều dưỡng/Bác sĩ
   │                            │
   ▼                            ▼
┌──────────┐            ┌──────────────────┐
│  PERSON  │           │  VACCINATION      │
│ (Đăng ký)│◀──────────│  RECORD           │
└──────────┘           │  (Ghi nhận tiêm)  │
                       └──────────────────┘
   │                            │
   │                            ├─── person_id (FK → person)
   ▼                            ├─── vaccine_id (FK → vaccine)
┌──────────┐                    └─── lot_number
│ VACCINE  │                            │
│ (Chọn)   │◀───────────────────────────┘
└──────────┘
   │
   ▼
┌──────────┐
│INVENTORY │  (Tự động trừ số lượng)
│ (Giảm)   │
└──────────┘
```

**Code Implementation:**
```java
// VaccinationRecordDAO.java
public List<VaccinationRecord> findAll() {
    String sql = """
        SELECT vr.*, 
               p.full_name as person_name,   -- JOIN Person
               v.name as vaccine_name        -- JOIN Vaccine
        FROM vaccination_record vr
        JOIN person p ON vr.person_id = p.id
        JOIN vaccine v ON vr.vaccine_id = v.id
        ORDER BY vr.vaccination_date DESC
    """;
}

// Controller auto-refresh
handleSave() {
    recordService.saveRecord(record);
    loadRecords();  // ✅ Refresh ngay
}
```

---

### 4️⃣ INVENTORY MANAGEMENT (Quản lý kho)

```
┌─────────────────────────────────────────────────────────┐
│              INVENTORY MANAGEMENT FLOW                  │
└─────────────────────────────────────────────────────────┘

Quản kho (Warehouse Manager)
           │
           ├──────────────┬──────────────┬──────────────┐
           ▼              ▼              ▼              ▼
    ┌──────────┐   ┌──────────┐   ┌──────────┐   ┌──────────┐
    │  IMPORT  │   │  EXPORT  │   │ INVENTORY│   │  REPORT  │
    │ (Nhập)   │   │ (Xuất)   │   │ (Xem TK) │   │ (Báo cáo)│
    └──────────┘   └──────────┘   └──────────┘   └──────────┘
           │              │              │              │
           └──────────────┴──────────────┴──────────────┘
                                  │
                                  ▼
                     ┌─────────────────────────┐
                     │     INVENTORY           │
                     │  - vaccine_id (FK)      │
                     │  - lot_number           │
                     │  - quantity             │
                     │  - expiry_date          │
                     └─────────────────────────┘
                                  │
                                  ▼
                     ┌─────────────────────────┐
                     │  INVENTORY_TRANSACTION  │
                     │  - inventory_id (FK)    │
                     │  - transaction_type     │
                     │  - quantity             │
                     └─────────────────────────┘
```

**Code Implementation:**
```java
// InventoryDAO.java
public List<Inventory> getInventoryByVaccine(int vaccineId) {
    String sql = """
        SELECT i.*, 
               v.name as vaccine_name,        -- JOIN Vaccine
               v.manufacturer                 
        FROM inventory i
        JOIN vaccine v ON i.vaccine_id = v.id
        WHERE i.vaccine_id = ?
    """;
}

// Controller auto-refresh
handleSaveInventory() {
    inventoryService.addInventory(inventory);
    loadInventoryData();  // ✅ Refresh tồn kho
    loadTransactions();   // ✅ Refresh lịch sử
}
```

---

### 5️⃣ USER ROLES & PERMISSIONS

```
┌─────────────────────────────────────────────────────────┐
│                  USER ROLE MAPPING                      │
└─────────────────────────────────────────────────────────┘

       ┌────────┐
       │  USER  │
       │  TABLE │
       └────────┘
            │
            ├── role = ADMIN ────────────▶ Access ALL
            │
            ├── role = DOCTOR ───────────▶ Medical Record + Vaccination Record
            │
            ├── role = NURSE ────────────▶ Vaccination Record
            │
            ├── role = RECEPTIONIST ─────▶ Person + Appointment
            │
            ├── role = CASHIER ──────────▶ Payment + Revenue Statistics
            │
            ├── role = WAREHOUSE_MANAGER ▶ Vaccine + Inventory Report
            │
            └── role = CUSTOMER ─────────▶ Own Records + Appointment (Online)
```

**Code Implementation:**
```java
// MainController.java
private void updateUIBasedOnRole() {
    User currentUser = UserService.getCurrentUser();
    User.UserRole role = currentUser.getRole();
    
    // Thanh toán - Thu ngân, Admin
    setButtonVisibility(btnPayment, 
        role == User.UserRole.CASHIER || 
        role == User.UserRole.ADMIN);
    
    // Quản lý kho - Quản kho, Admin
    setButtonVisibility(btnInventory, 
        role == User.UserRole.WAREHOUSE_MANAGER || 
        role == User.UserRole.ADMIN);
    
    // ... các role khác
}
```

---

## 🔄 AUTO-REFRESH MECHANISM

```
┌─────────────────────────────────────────────────────────┐
│           AUTO-REFRESH TRONG MỖI CONTROLLER             │
└─────────────────────────────────────────────────────────┘

User Action                 Controller Method              Result
    │                              │                          │
    ▼                              ▼                          ▼
┌────────┐                  ┌──────────────┐         ┌──────────────┐
│ Click  │───────────────▶  │ handleSave() │────────▶│ Database     │
│ Save   │                  └──────────────┘         │ INSERT/UPDATE│
└────────┘                         │                  └──────────────┘
                                   │                          │
                                   ▼                          │
                            ┌──────────────┐                 │
                            │ loadData()   │◀────────────────┘
                            └──────────────┘
                                   │
                                   ▼
                            ┌──────────────┐
                            │ TableView    │
                            │ REFRESH ✅   │
                            └──────────────┘
```

**Tất cả Controllers đều implement:**
```java
@FXML
private void handleSave() {
    try {
        service.save(data);
        loadData();           // ✅ Step 1: Refresh data
        loadStatistics();     // ✅ Step 2: Refresh statistics (if any)
        showSuccess();
    } catch (Exception e) {
        loadData();           // ✅ Refresh dù có lỗi
        showError();
    }
}

@FXML
private void handleDelete() {
    service.delete(id);
    loadData();               // ✅ Refresh after delete
}

@FXML
private void handleRefresh() {
    loadData();               // ✅ Manual refresh button
}
```

---

## 📈 STATISTICS & REPORTING

```
┌─────────────────────────────────────────────────────────┐
│              STATISTICS CALCULATION                     │
└─────────────────────────────────────────────────────────┘

                    ┌──────────────┐
                    │   DATABASE   │
                    └──────────────┘
                            │
        ┌───────────────────┼───────────────────┐
        ▼                   ▼                   ▼
┌───────────────┐   ┌────────────────┐   ┌──────────────┐
│ COUNT(*)      │   │ SUM(amount)    │   │ SUM(quantity)│
│ FROM person   │   │ FROM payment   │   │ FROM inventory│
└───────────────┘   └────────────────┘   └──────────────┘
        │                   │                   │
        ▼                   ▼                   ▼
┌───────────────┐   ┌────────────────┐   ┌──────────────┐
│ Total Persons │   │ Today Revenue  │   │ Total Stock  │
│ Total Records │   │ Month Revenue  │   │ Expiring Soon│
│ Appointments  │   │ Total Revenue  │   │ Low Stock    │
└───────────────┘   └────────────────┘   └──────────────┘
```

**Implementation:**
```java
// PaymentService.java
public double getTodayRevenue() {
    LocalDateTime startOfDay = LocalDateTime.now().toLocalDate().atStartOfDay();
    LocalDateTime endOfDay = startOfDay.plusDays(1);
    return getRevenueByDateRange(startOfDay, endOfDay);
}

// PaymentDAO.java
public double getRevenueByDateRange(LocalDateTime start, LocalDateTime end) {
    String sql = """
        SELECT SUM(amount) as total
        FROM payment
        WHERE payment_date BETWEEN ? AND ?
        AND status = 'COMPLETED'
    """;
}
```

---

## 🎯 DATA INTEGRITY CHECKS

```
┌─────────────────────────────────────────────────────────┐
│              FOREIGN KEY CONSTRAINTS                    │
└─────────────────────────────────────────────────────────┘

payment.person_id ────────────▶ person.id ✅
payment.appointment_id ───────▶ appointment.id ✅
payment.vaccination_record_id ▶ vaccination_record.id ✅
payment.cashier_id ───────────▶ user.id ✅

vaccination_record.person_id ─▶ person.id ✅
vaccination_record.vaccine_id ▶ vaccine.id ✅

appointment.person_id ────────▶ person.id ✅
appointment.vaccine_id ───────▶ vaccine.id ✅

inventory.vaccine_id ─────────▶ vaccine.id ✅

medical_record.person_id ─────▶ person.id ✅
medical_record.doctor_id ─────▶ user.id ✅

user.person_id ───────────────▶ person.id ✅ (optional)
```

**UNIQUE Constraints:**
```sql
user.username       UNIQUE ✅
user.email          UNIQUE ✅
payment.invoice_number UNIQUE ✅
inventory(vaccine_id, lot_number) UNIQUE ✅
```

---

## ✅ KẾT LUẬN

### Tất cả module đã liên kết chặt chẽ:
1. ✅ Foreign Key constraints đầy đủ
2. ✅ SQL JOIN để lấy thông tin liên quan
3. ✅ Auto-refresh sau mỗi thao tác
4. ✅ Statistics update real-time
5. ✅ Data integrity được đảm bảo

### Luồng dữ liệu hoạt động mượt mà:
- Person → Appointment → Vaccination Record → Payment
- Vaccine → Inventory → Vaccination Record
- User → Role → UI Permissions

### Không có data orphan:
- Mọi payment đều có person + cashier
- Mọi record đều có person + vaccine
- Mọi appointment đều có person + vaccine

