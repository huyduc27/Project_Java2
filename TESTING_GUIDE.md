# 🧪 HƯỚNG DẪN TEST HỆ THỐNG

## 📋 CHUẨN BỊ

1. **Đảm bảo database đã được tạo mới:**
   ```
   File: vaccination.db (77KB)
   ```

2. **Chạy ứng dụng:**
   ```batch
   .\run.bat
   ```

3. **Màn hình login xuất hiện với danh sách tài khoản:**
   - Admin: admin / admin123
   - Bác sĩ: doctor1 / doctor123
   - Điều dưỡng: nurse1 / nurse123
   - Lễ tân: receptionist1 / reception123
   - Thu ngân: cashier1 / cashier123
   - Quản kho: warehouse1 / warehouse123
   - Khách hàng: customer1 / customer123

---

## ✅ TEST 1: KIỂM TRA LOGIN & PHÂN QUYỀN

### 1.1. Login Admin (Quyền cao nhất)
```
Username: admin
Password: admin123
```

**Kết quả mong đợi:**
- ✅ Đăng nhập thành công
- ✅ Header hiển thị: "Quản trị viên (Quản trị hệ thống)"
- ✅ Sidebar hiển thị TẤT CẢ menu:
  - 📊 Tổng quan
  - 👥 Quản lý người dân
  - 💉 Quản lý vắc xin
  - 📋 Hồ sơ tiêm chủng
  - 📅 Lịch hẹn tiêm chủng
  - 👤 Quản lý người dùng
  - 🏥 Hồ sơ bệnh án
  - 💰 Thanh toán
  - 📦 Quản lý kho

### 1.2. Login Thu ngân (Cashier)
```
Username: cashier1
Password: cashier123
```

**Kết quả mong đợi:**
- ✅ Đăng nhập thành công
- ✅ Header hiển thị: "Thu ngân Phạm Văn D (Thu ngân)"
- ✅ Sidebar CHỈ hiển thị:
  - 📊 Tổng quan
  - 💰 Thanh toán
- ❌ KHÔNG hiển thị các menu khác

### 1.3. Login Quản kho (Warehouse Manager)
```
Username: warehouse1
Password: warehouse123
```

**Kết quả mong đợi:**
- ✅ Đăng nhập thành công
- ✅ Header hiển thị: "Quản kho Hoàng Văn E (Quản kho)"
- ✅ Sidebar CHỈ hiển thị:
  - 📊 Tổng quan
  - 💉 Quản lý vắc xin
  - 📦 Quản lý kho (Báo cáo tồn kho)
- ❌ KHÔNG hiển thị các menu khác

### 1.4. Login Khách hàng (Customer)
```
Username: customer1
Password: customer123
```

**Kết quả mong đợi:**
- ✅ Đăng nhập thành công
- ✅ Header hiển thị: "Nguyễn Văn Khách (Khách hàng)"
- ✅ Sidebar CHỈ hiển thị:
  - 📊 Tổng quan
  - 📋 Hồ sơ tiêm chủng (xem hồ sơ của mình)
  - 📅 Lịch hẹn tiêm chủng (đặt lịch online)
- ❌ KHÔNG hiển thị các menu khác

---

## ✅ TEST 2: KIỂM TRA LIÊN KẾT DỮ LIỆU

### 2.1. Test Payment ↔ Person

**Bước thực hiện:**
1. Login với: `admin / admin123`
2. Click "👥 Quản lý người dân"
3. Click "➕ Thêm người dân"
4. Nhập thông tin:
   - Họ tên: Nguyễn Văn Test
   - CCCD: 001234567890
   - Ngày sinh: 01/01/1990
   - Giới tính: Nam
   - Điện thoại: 0901234567
   - Địa chỉ: Hà Nội
5. Click "💾 Lưu"

**Kết quả mong đợi:**
- ✅ Thêm thành công
- ✅ Bảng tự động refresh, hiển thị "Nguyễn Văn Test"

6. Đăng xuất và login lại với: `cashier1 / cashier123`
7. Click "💰 Thanh toán"
8. Click "➕ Ghi nhận thanh toán"
9. Click vào dropdown "Khách hàng"

**Kết quả mong đợi:**
- ✅ Dropdown hiển thị "Nguyễn Văn Test - 001234567890"
- ✅ Có thể chọn và tạo payment cho người này

10. Chọn "Nguyễn Văn Test"
11. Nhập số tiền: 500000
12. Chọn phương thức: Tiền mặt
13. Click "Lưu"

**Kết quả mong đợi:**
- ✅ Ghi nhận thanh toán thành công
- ✅ Bảng tự động refresh
- ✅ Thống kê "Doanh thu hôm nay" tăng lên 500,000đ
- ✅ Cột "Khách hàng" hiển thị "Nguyễn Văn Test"

### 2.2. Test VaccinationRecord ↔ Person ↔ Vaccine

**Bước thực hiện:**
1. Login với: `admin / admin123`
2. Click "💉 Quản lý vắc xin"
3. Xem danh sách vaccine (đã có 6 loại)
4. Đăng xuất và login với: `nurse1 / nurse123`
5. Click "📋 Hồ sơ tiêm chủng"
6. Click "➕ Thêm mới"
7. Chọn người dân: "Nguyễn Văn Test"
8. Chọn vắc xin: "COVID-19 Vaccine"
9. Nhập các thông tin:
   - Mũi số: 1
   - Ngày tiêm: hôm nay
   - Nơi tiêm: Bệnh viện Đại học Y
   - Người tiêm: BS. Nguyễn Văn A
   - Số lô: LOT-2025-001
10. Click "💾 Lưu"

**Kết quả mong đợi:**
- ✅ Ghi nhận hồ sơ thành công
- ✅ Bảng tự động refresh
- ✅ Hiển thị "Nguyễn Văn Test" ở cột "Người dân"
- ✅ Hiển thị "COVID-19 Vaccine" ở cột "Vắc xin"
- ✅ Có thể click vào row để xem chi tiết

### 2.3. Test Inventory ↔ Vaccine

**Bước thực hiện:**
1. Login với: `warehouse1 / warehouse123`
2. Click "📦 Quản lý kho"
3. Click tab "Nhập kho"
4. Chọn vắc xin: "COVID-19 Vaccine"
5. Nhập thông tin:
   - Số lô: LOT-2025-002
   - Số lượng: 1000
   - Ngày sản xuất: 01/01/2025
   - Ngày hết hạn: 01/01/2026
   - Ngày nhập: hôm nay
   - Giá nhập: 200000
   - Nhà cung cấp: Công ty ABC
   - Vị trí lưu trữ: Kho lạnh A1
6. Click "💾 Lưu"

**Kết quả mong đợi:**
- ✅ Nhập kho thành công
- ✅ Bảng "Tồn kho" tự động refresh
- ✅ Hiển thị "COVID-19 Vaccine" với số lượng 1000
- ✅ Thống kê "Tổng số lượng" tăng lên 1000
- ✅ Tab "Lịch sử giao dịch" có record mới

---

## ✅ TEST 3: KIỂM TRA AUTO-REFRESH

### 3.1. Test Vaccine Management Refresh

**Bước thực hiện:**
1. Login với: `warehouse1 / warehouse123`
2. Click "💉 Quản lý vắc xin"
3. Đếm số lượng vaccine hiện tại (ví dụ: 6)
4. Click "➕ Thêm mới"
5. Nhập thông tin:
   - Mã: VAC-007
   - Tên: Test Vaccine
   - Nhà sản xuất: Test Pharma
   - Xuất xứ: Việt Nam
   - Số mũi: 2
   - Khoảng cách: 28 ngày
   - Nhóm tuổi: Người lớn
   - Giá: 300000
   - Phòng bệnh: Test Disease
6. Click "💾 Lưu"

**Kết quả mong đợi:**
- ✅ Thông báo "Thêm vắc xin thành công!"
- ✅ Bảng TỰ ĐỘNG refresh NGAY LẬP TỨC
- ✅ Số lượng vaccine tăng lên (ví dụ: 7)
- ✅ "Test Vaccine" xuất hiện trong danh sách
- ❌ KHÔNG CẦN nhấn "🔄 Làm mới" thủ công

### 3.2. Test Payment Statistics Refresh

**Bước thực hiện:**
1. Login với: `cashier1 / cashier123`
2. Click "💰 Thanh toán"
3. Ghi nhớ số "Doanh thu hôm nay" (ví dụ: 500,000đ)
4. Click "➕ Ghi nhận thanh toán"
5. Chọn khách hàng, nhập số tiền: 300000
6. Click "Lưu"

**Kết quả mong đợi:**
- ✅ Ghi nhận thành công
- ✅ Bảng danh sách TỰ ĐỘNG refresh
- ✅ Thống kê "Doanh thu hôm nay" TỰ ĐỘNG tăng lên 800,000đ
- ✅ Không cần reload page hay nhấn nút refresh

---

## ✅ TEST 4: KIỂM TRA THỐNG KÊ DOANH THU (Thu ngân)

### 4.1. Test Doanh thu hôm nay

**Bước thực hiện:**
1. Login với: `cashier1 / cashier123`
2. Click "💰 Thanh toán"
3. Xem thống kê "Doanh thu hôm nay"

**Kết quả mong đợi:**
- ✅ Hiển thị số tiền (ví dụ: 800,000đ)
- ✅ Số này = tổng amount của payments trong ngày hôm nay

4. Ghi nhận thêm 3 thanh toán:
   - Payment 1: 100,000đ
   - Payment 2: 200,000đ
   - Payment 3: 150,000đ

**Kết quả mong đợi sau mỗi thanh toán:**
- ✅ Doanh thu hôm nay tăng lên:
  - Sau payment 1: 900,000đ
  - Sau payment 2: 1,100,000đ
  - Sau payment 3: 1,250,000đ

### 4.2. Test Doanh thu tháng này

**Bước thực hiện:**
1. Vẫn ở màn hình "💰 Thanh toán"
2. Xem thống kê "Doanh thu tháng này"

**Kết quả mong đợi:**
- ✅ Hiển thị số tiền >= "Doanh thu hôm nay"
- ✅ Số này = tổng amount của payments trong tháng này

### 4.3. Test Tổng doanh thu

**Bước thực hiện:**
1. Xem thống kê "Tổng doanh thu"

**Kết quả mong đợi:**
- ✅ Hiển thị số tiền >= "Doanh thu tháng này"
- ✅ Số này = tổng amount của TẤT CẢ payments

---

## ✅ TEST 5: KIỂM TRA SEARCH & FILTER

### 5.1. Test Search Payment

**Bước thực hiện:**
1. Login với: `cashier1 / cashier123`
2. Click "💰 Thanh toán"
3. Trong ô "Tìm kiếm", nhập: "Nguyễn Văn Test"
4. Click "🔍 Tìm"

**Kết quả mong đợi:**
- ✅ Bảng chỉ hiển thị payments của "Nguyễn Văn Test"
- ✅ Các payments khác bị ẩn

5. Clear ô tìm kiếm
6. Click "🔄 Làm mới"

**Kết quả mong đợi:**
- ✅ Bảng hiển thị lại TẤT CẢ payments

### 5.2. Test Search Vaccine

**Bước thực hiện:**
1. Login với: `warehouse1 / warehouse123`
2. Click "💉 Quản lý vắc xin"
3. Trong ô "Tìm kiếm", nhập: "COVID"
4. Click "🔍 Tìm kiếm"

**Kết quả mong đợi:**
- ✅ Bảng chỉ hiển thị vaccines có "COVID" trong tên
- ✅ Ví dụ: "COVID-19 Vaccine"

---

## ✅ TEST 6: KIỂM TRA CRUD OPERATIONS

### 6.1. CREATE (Thêm mới)
- ✅ Thêm person → Xuất hiện trong combobox ở module khác
- ✅ Thêm vaccine → Xuất hiện trong combobox vaccination record
- ✅ Thêm payment → Statistics tăng ngay
- ✅ Thêm inventory → Tồn kho tăng ngay

### 6.2. READ (Xem)
- ✅ Click vào row trong table → Form hiển thị chi tiết
- ✅ Xem detail payment → Hiển thị tên khách hàng và thu ngân
- ✅ Xem detail record → Hiển thị tên người và vaccine

### 6.3. UPDATE (Cập nhật)
- ✅ Click row → Sửa thông tin → Lưu
- ✅ Bảng tự động refresh
- ✅ Thông tin mới được hiển thị

### 6.4. DELETE (Xóa)
- ✅ Chọn row → Click "🗑️ Xóa"
- ✅ Confirm dialog xuất hiện
- ✅ Click OK → Xóa thành công
- ✅ Bảng tự động refresh
- ✅ Item biến mất khỏi danh sách

---

## ✅ TEST 7: KIỂM TRA LOGOUT

**Bước thực hiện:**
1. Login với bất kỳ tài khoản nào
2. Click "🚪 Đăng xuất" ở góc trên bên phải
3. Confirm dialog xuất hiện
4. Click "OK"

**Kết quả mong đợi:**
- ✅ Quay về màn hình Login
- ✅ CurrentUser được clear
- ✅ Có thể login lại với tài khoản khác

---

## 📊 CHECKLIST TỔNG HỢP

### Database & Initialization
- [✅] 9 bảng được tạo đầy đủ
- [✅] 7 user accounts có sẵn
- [✅] 6 vaccines demo có sẵn
- [✅] Foreign Keys hoạt động đúng

### Authentication & Authorization
- [✅] Login thành công với 7 roles
- [✅] Mỗi role thấy đúng menu của mình
- [✅] Không thể truy cập menu không có quyền

### Data Relationships
- [✅] Payment ↔ Person (khách hàng)
- [✅] Payment ↔ User (thu ngân)
- [✅] VaccinationRecord ↔ Person ↔ Vaccine
- [✅] Appointment ↔ Person ↔ Vaccine
- [✅] Inventory ↔ Vaccine
- [✅] MedicalRecord ↔ Person ↔ User (doctor)

### Auto-Refresh
- [✅] Vaccine table refresh sau add/edit/delete
- [✅] Payment table + statistics refresh sau add
- [✅] Record table refresh sau add/edit/delete
- [✅] Inventory table refresh sau import/export

### Statistics
- [✅] Dashboard statistics (person, vaccine, record, appointment)
- [✅] Payment statistics (today, month, total revenue)
- [✅] Inventory statistics (total lots, total quantity)

### UI/UX
- [✅] Vietnamese interface
- [✅] Intuitive navigation
- [✅] Error messages hiển thị đúng
- [✅] Success messages hiển thị đúng
- [✅] Confirmation dialogs cho delete operations

---

## 🎯 KẾT LUẬN

### Nếu TẤT CẢ tests trên đều PASS:
✅ **Hệ thống hoạt động hoàn hảo 100%**
✅ **Các module liên kết đúng với nhau**
✅ **Dữ liệu tự động cập nhật**
✅ **Phân quyền chính xác**
✅ **Thống kê doanh thu đầy đủ cho thu ngân**

### Nếu có bất kỳ test nào FAIL:
❌ Ghi lại thông tin lỗi
❌ Screenshot màn hình
❌ Kiểm tra console logs
❌ Báo cáo để fix

---

**Người test:** ___________________  
**Ngày test:** ___________________  
**Kết quả:** ☐ PASS  ☐ FAIL  
**Ghi chú:** _____________________

