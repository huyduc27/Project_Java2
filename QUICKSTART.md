# 🚀 HƯỚNG DẪN NHANH - QUICK START

## Cách đơn giản nhất để chạy (Khuyến nghị)

### 1️⃣ Sử dụng IntelliJ IDEA (Miễn phí - Dễ nhất)

#### Bước 1: Tải IntelliJ IDEA
- Tải: https://www.jetbrains.com/idea/download/
- Chọn phiên bản **Community** (miễn phí)
- Cài đặt như bình thường

#### Bước 2: Mở Project
1. Khởi động IntelliJ IDEA
2. Chọn **Open** hoặc **Open or Import**
3. Chọn thư mục `Project_Java`
4. Click **OK**

#### Bước 3: Đợi IntelliJ chuẩn bị
- IntelliJ sẽ tự động nhận diện Maven project
- Đợi tải dependencies (góc dưới phải có progress bar)
- Lần đầu có thể mất 2-5 phút

#### Bước 4: Chạy
1. Tìm file `MainApp.java` trong project tree:
   ```
   src/main/java/vn/vaccination/MainApp.java
   ```
2. Click chuột phải vào file
3. Chọn **Run 'MainApp.main()'**

✅ **Xong!** Ứng dụng sẽ khởi động!

---

## 2️⃣ Sử dụng VS Code (Nếu đã quen)

#### Bước 1: Cài Extension
1. Mở VS Code
2. Cài đặt extension: **Extension Pack for Java**

#### Bước 2: Mở Project
1. File → Open Folder
2. Chọn thư mục `Project_Java`

#### Bước 3: Chạy
1. Mở file `MainApp.java`
2. Nhấn **F5** hoặc click **Run** button

---

## 3️⃣ Sử dụng Command Line (Nâng cao)

### Điều kiện:
- Đã cài **JDK 21**
- Đã cài **Maven**

### Windows:
```batch
cd D:\Project_Java
run.bat
```

### macOS/Linux:
```bash
cd Project_Java
chmod +x run.sh
./run.sh
```

---

## ❓ Nếu gặp lỗi

### Lỗi: "No JDK found"
**Giải pháp:**
1. Cài JDK 21: https://www.oracle.com/java/technologies/downloads/#java21
2. Trong IntelliJ: File → Project Structure → Project → Chọn JDK 21

### Lỗi: "Module not found"
**Giải pháp:**
1. Trong IntelliJ: File → Invalidate Caches → Invalidate and Restart
2. Hoặc: Build → Rebuild Project

### Lỗi: "JavaFX not found"
**Giải pháp:**
- Đảm bảo chạy qua Maven: `mvn javafx:run`
- Hoặc trong IntelliJ, dùng Maven panel: Plugins → javafx → javafx:run

---

## 📱 Sử dụng ứng dụng

### Màn hình chính
- **Menu bên trái**: Các chức năng chính
- **Thống kê nhanh**: Hiển thị ở góc dưới bên trái
- **Vùng làm việc**: Bên phải

### Các chức năng chính:

#### 1. Quản lý Người dân
- Click "👥 Quản lý người dân"
- **Thêm mới**: Click "➕ Thêm mới"
- **Sửa**: Click vào hàng trong bảng, chỉnh sửa, click "💾 Lưu"
- **Xóa**: Chọn hàng, click "🗑️ Xóa"
- **Tìm kiếm**: Gõ từ khóa, click "🔍 Tìm kiếm"

#### 2. Quản lý Vắc xin
- Click "💉 Quản lý vắc xin"
- Tương tự như quản lý người dân
- **Lưu ý**: Hệ thống đã có sẵn 6 vắc xin mẫu

#### 3. Hồ sơ Tiêm chủng
- Click "📋 Hồ sơ tiêm chủng"
- **Thêm hồ sơ tiêm**:
  1. Chọn người dân từ dropdown
  2. Chọn vắc xin
  3. Nhập thông tin mũi tiêm
  4. Click "💾 Lưu"
- Hệ thống tự động kiểm tra số mũi đã tiêm

#### 4. Lịch hẹn Tiêm chủng
- Click "📅 Lịch hẹn tiêm chủng"
- **Đặt lịch mới**:
  1. Chọn người dân
  2. Chọn vắc xin
  3. Chọn ngày giờ
  4. Nhập địa điểm
  5. Click "💾 Lưu"

---

## 💡 Tips & Tricks

### 1. Thêm dữ liệu test nhanh
- Thêm vài người dân trước
- Sau đó thêm hồ sơ tiêm chủng cho họ
- Cuối cùng đặt lịch hẹn

### 2. Xem thống kê
- Thống kê tự động cập nhật ở sidebar
- Mỗi lần thêm/xóa/sửa, số liệu sẽ thay đổi

### 3. Tìm kiếm nhanh
- Không cần click nút tìm kiếm
- Chỉ cần gõ và nhấn Enter

### 4. Chọn nhanh trong dropdown
- ComboBox hỗ trợ gõ để tìm
- Gõ tên người hoặc mã vắc xin

---

## 📞 Hỗ trợ

Nếu cần hỗ trợ thêm:
1. Đọc file **INSTALLATION.md** (hướng dẫn chi tiết)
2. Đọc file **FEATURES.md** (danh sách tính năng)
3. Đọc file **README.md** (tổng quan hệ thống)

---

## ✅ Checklist

- [ ] Đã cài JDK 21
- [ ] Đã cài IntelliJ IDEA (hoặc IDE khác)
- [ ] Đã mở project
- [ ] Đã đợi dependencies tải xong
- [ ] Đã chạy MainApp.java
- [ ] Ứng dụng đã hiện lên

**Nếu đã check hết ✅ → Bạn đã sẵn sàng sử dụng!**

---

**Thời gian cài đặt trung bình:** 5-10 phút (bao gồm tải dependencies)  
**Khó khăn:** ⭐ (1/5) - Rất dễ với IntelliJ IDEA

