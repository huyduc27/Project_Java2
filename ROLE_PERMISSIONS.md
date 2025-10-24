# PHÂN QUYỀN THEO VAI TRÒ - HỆ THỐNG QUẢN LÝ TIÊM CHỦNG

## 📋 TỔNG QUAN

Hệ thống phân quyền động - Mỗi vai trò chỉ thấy các chức năng phù hợp với công việc của mình.

---

## 👤 CÁC VAI TRÒ VÀ QUYỀN HẠN

### 🔴 1. ADMIN (Quản trị viên)
**Tài khoản:** `admin / admin123`

**Quyền truy cập:** ✅ TẤT CẢ CHỨC NĂNG

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 👥 Quản lý người dân
- ✅ 💉 Quản lý vắc xin
- ✅ 📋 Hồ sơ tiêm chủng
- ✅ 📅 Lịch hẹn tiêm chủng
- ✅ 👤 Quản lý người dùng
- ✅ 🏥 Hồ sơ bệnh án
- ✅ 💰 Thanh toán
- ✅ 📦 Quản lý kho

**Nhiệm vụ:**
- Quản lý toàn bộ hệ thống
- Thêm/sửa/xóa người dùng
- Phân quyền
- Xem tất cả báo cáo

---

### 🔵 2. DOCTOR (Bác sĩ)
**Tài khoản:** `doctor1 / doctor123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 📋 Hồ sơ tiêm chủng (xem, ghi nhận)
- ✅ 🏥 Hồ sơ bệnh án (quản lý đầy đủ)

**Nhiệm vụ:**
- Khám bệnh và ghi nhận hồ sơ bệnh án
- Chẩn đoán, kê đơn điều trị
- Ghi nhận dị ứng, bệnh mãn tính
- Xem và ghi nhận phiên tiêm chủng

---

### 🟢 3. NURSE (Điều dưỡng)
**Tài khoản:** `nurse1 / nurse123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 📋 Hồ sơ tiêm chủng (ghi nhận phiên tiêm)

**Nhiệm vụ:**
- Ghi nhận phiên tiêm chủng
- Cập nhật tác dụng phụ
- Ghi nhận lô vaccine đã sử dụng

---

### 🟡 4. RECEPTIONIST (Lễ tân)
**Tài khoản:** `receptionist1 / reception123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 👥 Quản lý người dân (CRUD khách hàng)
- ✅ 📅 Lịch hẹn tiêm chủng (đặt lịch, hủy lịch)

**Nhiệm vụ:**
- Đăng ký khách hàng mới
- Cập nhật thông tin khách hàng
- Đặt lịch hẹn tiêm chủng
- Quản lý lịch hẹn

---

### 🟠 5. CASHIER (Thu ngân)
**Tài khoản:** `cashier1 / cashier123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 💰 Thanh toán (ghi nhận, xem doanh thu)

**Nhiệm vụ:**
- Ghi nhận thanh toán
- Tạo hóa đơn
- Xem thống kê doanh thu (hôm nay, tháng này, tổng)
- Quản lý phương thức thanh toán

---

### 🟣 6. WAREHOUSE_MANAGER (Quản kho)
**Tài khoản:** `warehouse1 / warehouse123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 💉 Quản lý vắc xin (Xem, Thêm, Sửa, Xóa vaccine)
- ✅ 📦 Báo cáo tồn kho (xem cảnh báo, báo cáo)

**Nhiệm vụ:**
- Quản lý thông tin vaccine (CRUD)
- Xem báo cáo tồn kho
- Xem cảnh báo tồn kho (sắp hết hạn, sắp hết hàng)
- Nhập/xuất kho thông qua module Inventory

---

### ⚪ 7. CUSTOMER (Khách hàng)
**Tài khoản:** `customer1 / customer123`

**Menu hiển thị:**
- ✅ 📊 Tổng quan
- ✅ 📋 Hồ sơ tiêm chủng (xem hồ sơ của mình)
- ✅ 📅 Lịch hẹn tiêm chủng (đặt lịch online)

**Nhiệm vụ:**
- Xem hồ sơ tiêm chủng của mình
- Đặt lịch hẹn tiêm chủng online
- Xem lịch sử lịch hẹn của mình

---

## 🔒 CƠ CHẾ PHÂN QUYỀN

### Cách hoạt động:

1. **Khi đăng nhập:**
   - System lưu thông tin user hiện tại
   - Controller kiểm tra role

2. **Khi hiển thị menu:**
   - `MainController.updateUIBasedOnRole()` được gọi
   - Mỗi button được check quyền
   - Nếu không có quyền → ẩn button (visible = false, managed = false)

3. **Phân quyền chi tiết:**
```java
// Ví dụ: Quản lý người dân
if (role == RECEPTIONIST || role == ADMIN) {
    btnPersonManagement.setVisible(true);
} else {
    btnPersonManagement.setVisible(false);
}
```

---

## 📝 MA TRẬN PHÂN QUYỀN

| Chức năng | Admin | Doctor | Nurse | Receptionist | Cashier | Warehouse | Customer |
|-----------|:-----:|:------:|:-----:|:------------:|:-------:|:---------:|:--------:|
| Tổng quan | ✅ | ✅ | ✅ | ✅ | ✅ | ✅ | ✅ |
| Quản lý người dân | ✅ | ❌ | ❌ | ✅ | ❌ | ❌ | ❌ |
| Quản lý vắc xin | ✅ | ❌ | ❌ | ❌ | ❌ | ✅ | ❌ |
| Hồ sơ tiêm chủng | ✅ | ✅ | ✅ | ❌ | ❌ | ❌ | ✅ (xem) |
| Lịch hẹn tiêm | ✅ | ❌ | ❌ | ✅ | ❌ | ❌ | ✅ (đặt) |
| Quản lý người dùng | ✅ | ❌ | ❌ | ❌ | ❌ | ❌ | ❌ |
| Hồ sơ bệnh án | ✅ | ✅ | ❌ | ❌ | ❌ | ❌ | ❌ |
| Thanh toán | ✅ | ❌ | ❌ | ❌ | ✅ | ❌ | ❌ |
| Báo cáo tồn kho | ✅ | ❌ | ❌ | ❌ | ❌ | ✅ | ❌ |

---

## 🎯 DEMO - CÁCH KIỂM TRA

### Bước 1: Đăng nhập với Admin
```
Username: admin
Password: admin123
```
➡️ **Kết quả:** Thấy TẤT CẢ 9 menu

### Bước 2: Đăng xuất và đăng nhập với Bác sĩ
```
Username: doctor1
Password: doctor123
```
➡️ **Kết quả:** Chỉ thấy 3 menu:
- Tổng quan
- Hồ sơ tiêm chủng
- Hồ sơ bệnh án

### Bước 3: Đăng xuất và đăng nhập với Thu ngân
```
Username: cashier1
Password: cashier123
```
➡️ **Kết quả:** Chỉ thấy 2 menu:
- Tổng quan
- Thanh toán

### Bước 4: Đăng xuất và đăng nhập với Quản kho
```
Username: warehouse1
Password: warehouse123
```
➡️ **Kết quả:** Chỉ thấy 3 menu:
- Tổng quan
- Quản lý vắc xin (để quản lý thông tin vaccine)
- Báo cáo tồn kho (để xem cảnh báo và báo cáo)

### Bước 5: Đăng xuất và đăng nhập với Khách hàng
```
Username: customer1
Password: customer123
```
➡️ **Kết quả:** Chỉ thấy 3 menu:
- Tổng quan
- Hồ sơ tiêm chủng (xem của mình)
- Lịch hẹn tiêm chủng (đặt lịch online)

### Bước 6: Thử các role khác tương tự

---

## 🔧 CODE REFERENCE

### File phân quyền:
- **Model:** `src/main/java/vn/vaccination/model/User.java`
  - Enum `UserRole` định nghĩa các role
  - Method `hasPermission()` kiểm tra quyền

- **Controller:** `src/main/java/vn/vaccination/controller/MainController.java`
  - Method `updateUIBasedOnRole()` cập nhật UI theo role
  - Method `setButtonVisibility()` ẩn/hiện button

- **FXML:** `src/main/resources/vn/vaccination/view/Main.fxml`
  - Tất cả buttons có `fx:id` để controller điều khiển

---

## ✨ ĐẶC ĐIỂM NỔI BẬT

✅ **Dynamic UI** - UI thay đổi theo role
✅ **Tự động** - Không cần code phức tạp
✅ **Bảo mật** - Không có button = không truy cập được
✅ **Dễ mở rộng** - Thêm role mới rất đơn giản
✅ **User-friendly** - User chỉ thấy những gì mình cần

---

## 🚀 MỞ RỘNG

### Thêm role mới:

1. **Thêm vào enum UserRole** (User.java):
```java
NEW_ROLE("Tên hiển thị")
```

2. **Cập nhật phân quyền** (MainController.java):
```java
setButtonVisibility(btnSomething, 
    role == UserRole.NEW_ROLE || 
    role == UserRole.ADMIN);
```

3. **Tạo tài khoản** (DatabaseConnection.java):
```sql
INSERT INTO user (username, password, full_name, role)
VALUES ('newrole1', 'password', 'Name', 'NEW_ROLE')
```

---

## 📞 GHI CHÚ

- Tất cả roles đều thấy **Tổng quan**
- **Admin** có quyền truy cập TẤT CẢ chức năng
- Nếu cần thêm quyền, chỉnh sửa trong `MainController.updateUIBasedOnRole()`
- Button bị ẩn = Không còn tồn tại trong UI (managed = false)

**Hệ thống đã sẵn sàng với phân quyền hoàn chỉnh! 🎉**

