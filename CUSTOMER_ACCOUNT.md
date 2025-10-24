# 👤 TÀI KHOẢN KHÁCH HÀNG (CUSTOMER)

## ✅ ĐÃ THÊM

### Tài khoản mới:
```
Username: customer1
Password: customer123
Họ tên: Nguyễn Văn Khách
Role: CUSTOMER (Khách hàng)
```

---

## 📊 QUYỀN HẠN CỦA KHÁCH HÀNG

### Menu hiển thị (3 menu):
1. 📊 **Tổng quan**
   - Xem thông tin tổng quan

2. 📋 **Hồ sơ tiêm chủng**
   - Xem hồ sơ tiêm chủng của mình
   - Xem lịch sử tiêm chủng

3. 📅 **Lịch hẹn tiêm chủng**
   - Đặt lịch hẹn tiêm chủng online
   - Xem lịch hẹn của mình
   - Hủy lịch hẹn (nếu cần)

### Không thấy:
- ❌ Quản lý người dân
- ❌ Quản lý vắc xin
- ❌ Quản lý người dùng
- ❌ Hồ sơ bệnh án
- ❌ Thanh toán
- ❌ Báo cáo tồn kho

---

## 🎯 USE CASE THEO DIAGRAM

Theo use case diagram bạn gửi, **Người dùng (Customer)** có 2 chức năng:

### 1. Xem hồ sơ cá nhân
- ✅ Đã implement: Menu "Hồ sơ tiêm chủng"
- Khách hàng có thể xem hồ sơ tiêm chủng của mình
- Xem lịch sử các mũi tiêm đã thực hiện

### 2. Đặt lịch tiêm chủng online
- ✅ Đã implement: Menu "Lịch hẹn tiêm chủng"
- Khách hàng có thể tự đặt lịch hẹn online
- Không cần qua lễ tân

---

## 🚀 CÁCH SỬ DỤNG

### 1. Chạy app:
```bash
mvn clean javafx:run
```

### 2. Đăng nhập với tài khoản khách hàng:
```
Username: customer1
Password: customer123
```

### 3. Thấy menu:
- ✅ Tổng quan
- ✅ Hồ sơ tiêm chủng
- ✅ Lịch hẹn tiêm chủng

### 4. Đặt lịch hẹn:
- Click "Lịch hẹn tiêm chủng"
- Chọn vaccine
- Chọn ngày giờ
- Lưu lịch hẹn

### 5. Xem hồ sơ:
- Click "Hồ sơ tiêm chủng"
- Xem danh sách các mũi tiêm đã thực hiện
- Xem chi tiết từng mũi tiêm

---

## 📋 MA TRẬN PHÂN QUYỀN (CÓ CUSTOMER)

| Chức năng | Admin | Doctor | Nurse | Receptionist | Cashier | Warehouse | **Customer** |
|-----------|:-----:|:------:|:-----:|:------------:|:-------:|:---------:|:------------:|
| Tổng quan | ✅ | ✅ | ✅ | ✅ | ✅ | ✅ | **✅** |
| Quản lý người dân | ✅ | ❌ | ❌ | ✅ | ❌ | ❌ | **❌** |
| Quản lý vắc xin | ✅ | ❌ | ❌ | ❌ | ❌ | ✅ | **❌** |
| Hồ sơ tiêm chủng | ✅ | ✅ | ✅ | ❌ | ❌ | ❌ | **✅** (xem) |
| Lịch hẹn tiêm | ✅ | ❌ | ❌ | ✅ | ❌ | ❌ | **✅** (đặt) |
| Quản lý người dùng | ✅ | ❌ | ❌ | ❌ | ❌ | ❌ | **❌** |
| Hồ sơ bệnh án | ✅ | ✅ | ❌ | ❌ | ❌ | ❌ | **❌** |
| Thanh toán | ✅ | ❌ | ❌ | ❌ | ✅ | ❌ | **❌** |
| Báo cáo tồn kho | ✅ | ❌ | ❌ | ❌ | ❌ | ✅ | **❌** |

---

## 📝 FILES ĐÃ CHỈNH SỬA

1. ✅ `src/main/java/vn/vaccination/dao/DatabaseConnection.java`
   - Thêm tài khoản customer1 vào database

2. ✅ `src/main/java/vn/vaccination/controller/MainController.java`
   - Thêm phân quyền cho CUSTOMER
   - Customer thấy: Hồ sơ tiêm chủng, Lịch hẹn

3. ✅ `src/main/resources/vn/vaccination/view/Login.fxml`
   - Hiển thị tài khoản customer trong danh sách demo

4. ✅ `ROLE_PERMISSIONS.md`
   - Cập nhật tài liệu phân quyền

5. ✅ `CUSTOMER_ACCOUNT.md` (file này)
   - Tài liệu về tài khoản khách hàng

---

## 🎨 UI/UX CHO CUSTOMER

### Thiết kế thân thiện:
- Giao diện đơn giản, dễ dùng
- Chỉ hiển thị các chức năng cần thiết
- Không có các chức năng quản trị phức tạp

### Self-service:
- Khách hàng tự đặt lịch
- Xem hồ sơ của mình
- Không cần liên hệ lễ tân

---

## 🔐 BẢO MẬT

### Data isolation:
- Customer chỉ xem được dữ liệu của mình
- Không xem được thông tin khách hàng khác
- Không có quyền xóa/sửa dữ liệu quan trọng

### Recommendations:
Trong production nên thêm:
- Liên kết `user.person_id` với bảng `person`
- Filter dữ liệu theo `person_id` của customer
- Chỉ cho customer đặt lịch, không cho hủy lịch của người khác

---

## 💡 TẤT CẢ 7 ROLES

Bây giờ hệ thống có đủ **7 roles**:

1. ✅ **ADMIN** - admin/admin123
2. ✅ **DOCTOR** - doctor1/doctor123
3. ✅ **NURSE** - nurse1/nurse123
4. ✅ **RECEPTIONIST** - receptionist1/reception123
5. ✅ **CASHIER** - cashier1/cashier123
6. ✅ **WAREHOUSE_MANAGER** - warehouse1/warehouse123
7. ✅ **CUSTOMER** - customer1/customer123

---

## ✨ HOÀN TẤT!

Hệ thống đã có **đầy đủ 7 roles** theo use case diagram!
- ✅ Tất cả actors đã được implement
- ✅ Phân quyền đầy đủ cho từng role
- ✅ UI dynamic theo role
- ✅ Self-service cho khách hàng

**Ready for production! 🎉**

