# TÍNH NĂNG MỚI - HỆ THỐNG QUẢN LÝ TIÊM CHỦNG

## 🎉 Các chức năng mới đã được thêm vào

Dựa trên use case diagram, hệ thống đã được mở rộng với các chức năng sau:

---

## 🔐 1. HỆ THỐNG ĐĂNG NHẬP & PHÂN QUYỀN

### Đăng nhập
- Màn hình đăng nhập hiện đại với giao diện thân thiện
- Xác thực người dùng với username và password
- Hỗ trợ nhiều role khác nhau

### Phân quyền theo vai trò
Hệ thống hỗ trợ 7 loại người dùng với quyền hạn khác nhau:

1. **ADMIN (Quản trị viên)**
   - Quản lý toàn bộ hệ thống
   - Quản lý người dùng
   - Xem tất cả báo cáo

2. **DOCTOR (Bác sĩ)**
   - Quản lý hồ sơ bệnh án
   - Xem hồ sơ tiêm chủng
   - Ghi nhận phiên tiêm

3. **NURSE (Điều dưỡng)**
   - Ghi nhận phiên tiêm chủng
   - Xem hồ sơ người dân

4. **RECEPTIONIST (Lễ tân)**
   - Quản lý hồ sơ khách hàng
   - Quản lý lịch hẹn tiêm chủng

5. **CASHIER (Thu ngân)**
   - Ghi nhận thanh toán
   - Xem thống kê doanh thu
   - Quản lý hóa đơn

6. **WAREHOUSE_MANAGER (Quản kho)**
   - Quản lý tồn kho vaccine
   - Nhập/xuất kho
   - Xem báo cáo tồn kho

7. **CUSTOMER (Khách hàng)**
   - Xem hồ sơ cá nhân
   - Đặt lịch tiêm chủng online

### Tài khoản demo
```
Admin:        admin / admin123
Bác sĩ:       doctor1 / doctor123
Điều dưỡng:   nurse1 / nurse123
Lễ tân:       receptionist1 / reception123
Thu ngân:     cashier1 / cashier123
Quản kho:     warehouse1 / warehouse123
```

---

## 👤 2. QUẢN LÝ NGƯỜI DÙNG (ADMIN)

### Chức năng
- ➕ Thêm người dùng mới
- ✏️ Sửa thông tin người dùng
- 🗑️ Xóa người dùng (soft delete)
- 🔑 Reset mật khẩu
- 🔍 Tìm kiếm người dùng
- 👁️ Xem chi tiết người dùng

### Thông tin quản lý
- Username (duy nhất)
- Password
- Họ và tên
- Email
- Số điện thoại
- Vai trò (Role)
- Trạng thái (Hoạt động/Khóa)

---

## 🏥 3. QUẢN LÝ HỒ SƠ BỆNH ÁN (BÁC SĨ)

### Chức năng
- ➕ Thêm hồ sơ bệnh án mới
- ✏️ Cập nhật hồ sơ bệnh án
- 👁️ Xem chi tiết hồ sơ
- 🗑️ Xóa hồ sơ bệnh án
- 🔍 Tìm kiếm theo bệnh nhân, chẩn đoán

### Thông tin lưu trữ
- Ngày khám
- Bệnh nhân
- Bác sĩ khám
- Triệu chứng
- Chẩn đoán
- Điều trị
- Dị ứng
- Bệnh mãn tính
- Ghi chú

---

## 💰 4. QUẢN LÝ THANH TOÁN (THU NGÂN)

### Chức năng
- ➕ Ghi nhận thanh toán mới
- 👁️ Xem chi tiết giao dịch
- 🗑️ Xóa giao dịch
- 🔍 Tìm kiếm theo khách hàng, số hóa đơn
- 📊 Xem thống kê doanh thu

### Thống kê doanh thu
- Doanh thu hôm nay
- Doanh thu tháng này
- Tổng doanh thu

### Phương thức thanh toán
- Tiền mặt
- Chuyển khoản
- Thẻ tín dụng
- MoMo
- VNPay
- ZaloPay

### Thông tin thanh toán
- Số hóa đơn (tự động)
- Khách hàng
- Số tiền
- Phương thức thanh toán
- Ngày thanh toán
- Thu ngân
- Mô tả
- Trạng thái

---

## 📦 5. QUẢN LÝ TỒN KHO VACCINE (QUẢN KHO)

### Chức năng
- ➕ Nhập kho mới
- 📤 Xuất kho
- ✏️ Cập nhật thông tin tồn kho
- 🗑️ Xóa lô hàng
- 👁️ Xem chi tiết lô hàng
- 🔍 Tìm kiếm theo vaccine, số lô
- 📊 Báo cáo tồn kho

### Lọc theo trạng thái
- Tất cả
- Khả dụng
- Sắp hết
- Hết hàng
- Sắp hết hạn
- Hết hạn

### Cảnh báo tự động
- ⚠️ Vaccine sắp hết hạn (trong vòng 90 ngày)
- ⚠️ Vaccine sắp hết hàng (số lượng ≤ 10)

### Thông tin tồn kho
- Vaccine (mã, tên)
- Số lô
- Số lượng
- Ngày sản xuất
- Ngày hết hạn
- Ngày nhập kho
- Giá nhập
- Nhà cung cấp
- Vị trí lưu trữ
- Trạng thái
- Ghi chú

### Lịch sử giao dịch
Hệ thống tự động ghi lại:
- Nhập kho
- Xuất kho
- Điều chỉnh
- Trả lại
- Hủy hết hạn

---

## 🎨 CẢI TIẾN GIAO DIỆN

### Màn hình chính
- Hiển thị tên người dùng và vai trò
- Nút đăng xuất
- Menu động theo quyền hạn

### Màn hình đăng nhập
- Giao diện hiện đại, thân thiện
- Hiển thị danh sách tài khoản demo
- Xử lý lỗi rõ ràng

### Bảng dữ liệu
- Các nút hành động (Xem/Sửa/Xóa) trực quan
- Màu sắc phân biệt rõ ràng
- Responsive với kích thước cửa sổ

### Thẻ thống kê
- Thống kê trực quan với card đẹp mắt
- Cập nhật real-time
- Màu sắc phù hợp với nội dung

---

## 🗄️ CƠ SỞ DỮ LIỆU

### Bảng mới được thêm vào

1. **user** - Người dùng hệ thống
2. **medical_record** - Hồ sơ bệnh án
3. **payment** - Thanh toán
4. **inventory** - Tồn kho vaccine
5. **inventory_transaction** - Giao dịch kho

### Dữ liệu mẫu
Hệ thống tự động tạo:
- 6 tài khoản demo cho các role khác nhau
- Dữ liệu vaccine mẫu
- Database schema hoàn chỉnh

---

## 🚀 CÁCH SỬ DỤNG

### Khởi động ứng dụng
```bash
# Sử dụng Maven
mvn clean javafx:run

# Hoặc sử dụng file batch (Windows)
run.bat
```

### Quy trình làm việc

#### 1. Đăng nhập
- Chọn tài khoản phù hợp với vai trò của bạn
- Nhập username và password
- Hệ thống sẽ chuyển đến màn hình chính

#### 2. Admin
- Quản lý người dùng → Thêm/sửa/xóa tài khoản
- Reset mật khẩu cho người dùng
- Xem tất cả chức năng của hệ thống

#### 3. Bác sĩ
- Quản lý hồ sơ bệnh án → Ghi nhận khám bệnh
- Xem lịch sử khám của bệnh nhân
- Ghi nhận phiên tiêm chủng

#### 4. Lễ tân
- Quản lý người dân → Đăng ký khách hàng mới
- Quản lý lịch hẹn → Đặt lịch tiêm chủng

#### 5. Thu ngân
- Quản lý thanh toán → Ghi nhận thanh toán
- Xem thống kê doanh thu
- In/xuất hóa đơn

#### 6. Quản kho
- Quản lý kho → Nhập kho vaccine mới
- Xuất kho khi có phiên tiêm
- Xem cảnh báo tồn kho
- Báo cáo tồn kho

#### 7. Điều dưỡng
- Ghi nhận phiên tiêm chủng
- Cập nhật hồ sơ tiêm chủng

---

## 🔒 BẢO MẬT

### Xác thực
- Yêu cầu đăng nhập để truy cập hệ thống
- Session management
- Auto logout khi đóng ứng dụng

### Phân quyền
- Kiểm tra quyền trước khi truy cập chức năng
- Ẩn menu không có quyền
- Validate dữ liệu đầu vào

### Mật khẩu
- Yêu cầu tối thiểu 6 ký tự
- Có thể reset bởi Admin
- Hỗ trợ đổi mật khẩu

---

## 📝 GHI CHÚ KỸ THUẬT

### Công nghệ sử dụng
- JavaFX 21 - Giao diện
- SQLite - Database
- Maven - Build tool
- Java 21 - Programming language

### Kiến trúc
- MVC Pattern
- Service Layer Pattern
- DAO Pattern
- Singleton Pattern (Database Connection)

### Database
- SQLite embedded database
- File: `vaccination.db`
- Tự động tạo schema khi khởi động
- Tự động tạo dữ liệu mẫu

---

## 🐛 XỬ LÝ LỖI

### Validate đầu vào
- Kiểm tra trường bắt buộc
- Kiểm tra định dạng dữ liệu
- Kiểm tra ràng buộc nghiệp vụ

### Thông báo lỗi
- Hiển thị rõ ràng, dễ hiểu
- Hướng dẫn người dùng cách khắc phục
- Log lỗi vào console để debug

### Xử lý ngoại lệ
- Try-catch ở tất cả các điểm quan trọng
- Rollback transaction khi có lỗi
- Graceful degradation

---

## 🎯 TÍNH NĂNG NỔI BẬT

✅ **Hoàn thiện use case diagram**
- Tất cả actors đã được implement
- Tất cả use cases đã có chức năng tương ứng

✅ **Hệ thống phân quyền mạnh mẽ**
- 7 roles với quyền hạn riêng biệt
- Dynamic UI dựa trên role

✅ **Quản lý kho thông minh**
- Cảnh báo tự động
- Lịch sử giao dịch đầy đủ
- FIFO (First In First Out)

✅ **Báo cáo và thống kê**
- Doanh thu real-time
- Tồn kho real-time
- Dashboard trực quan

✅ **UI/UX hiện đại**
- Giao diện đẹp mắt
- Dễ sử dụng
- Responsive

---

## 📞 HỖ TRỢ

Nếu gặp vấn đề hoặc có câu hỏi, vui lòng:
1. Kiểm tra log trong console
2. Xem file START_HERE.md
3. Xem file USER_MANUAL.md

---

## 🎉 KẾT LUẬN

Hệ thống quản lý tiêm chủng đã được nâng cấp toàn diện với:
- ✅ Hệ thống đăng nhập và phân quyền
- ✅ 4 module quản lý mới (User, Medical Record, Payment, Inventory)
- ✅ UI/UX được cải thiện
- ✅ Các chức năng theo use case diagram đã hoàn thiện

**Tất cả các chức năng đều được thiết kế đầy đủ, logic và phù hợp với yêu cầu!**

