# 🚀 BẮT ĐẦU TẠI ĐÂY - START HERE

## Chào mừng đến với Hệ thống Quản lý Tiêm chủng Việt Nam! 👋

Đây là hệ thống quản lý tiêm chủng hoàn chỉnh được xây dựng bằng **Java 21** và **JavaFX**, theo hướng **OOP** với đầy đủ các chức năng.

---

## 📚 Tài liệu có sẵn

Dự án này có **6 file tài liệu** chi tiết:

| File | Mô tả | Dành cho |
|------|-------|----------|
| **QUICKSTART.md** ⚡ | Hướng dẫn chạy nhanh nhất | Người mới bắt đầu |
| **INSTALLATION.md** 🔧 | Hướng dẫn cài đặt chi tiết | Tất cả môi trường |
| **USER_MANUAL.md** 📖 | Hướng dẫn sử dụng chi tiết | Người dùng cuối |
| **README.md** 📄 | Tổng quan hệ thống | Developers |
| **FEATURES.md** ✨ | Danh sách 100+ tính năng | Testers/PMs |
| **PROJECT_SUMMARY.md** 📊 | Tóm tắt kỹ thuật | Technical review |

---

## 🎯 Bạn muốn làm gì?

### 1️⃣ Tôi muốn chạy ngay ứng dụng!
👉 **Đọc file: [QUICKSTART.md](QUICKSTART.md)**
- Hướng dẫn nhanh nhất (5-10 phút)
- Dễ nhất với IntelliJ IDEA

### 2️⃣ Tôi gặp lỗi khi chạy
👉 **Đọc file: [INSTALLATION.md](INSTALLATION.md)**
- Hướng dẫn chi tiết cho mọi IDE
- Xử lý lỗi thường gặp
- Nhiều cách chạy khác nhau

### 3️⃣ Tôi muốn biết cách sử dụng
👉 **Đọc file: [USER_MANUAL.md](USER_MANUAL.md)**
- Hướng dẫn từng bước
- Ví dụ cụ thể
- Tips & Tricks

### 4️⃣ Tôi muốn hiểu kiến trúc hệ thống
👉 **Đọc file: [README.md](README.md)**
- Kiến trúc 3-tier
- Design patterns
- Database schema

### 5️⃣ Tôi muốn xem danh sách tính năng
👉 **Đọc file: [FEATURES.md](FEATURES.md)**
- 100+ tính năng chi tiết
- Validation rules
- Business logic

### 6️⃣ Tôi muốn review technical
👉 **Đọc file: [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)**
- Metrics & Statistics
- Code quality
- Technology stack

---

## ⚡ Hướng dẫn siêu nhanh (3 bước)

### Cách chạy đơn giản nhất:

**Bước 1:** Cài IntelliJ IDEA Community (miễn phí)
- Link: https://www.jetbrains.com/idea/download/

**Bước 2:** Mở project
- Open → Chọn thư mục `Project_Java`

**Bước 3:** Chạy
- Mở file `MainApp.java` → Click chuột phải → Run

✅ **Xong!**

---

## 📦 Cấu trúc project

```
Project_Java/
│
├── 📄 START_HERE.md          ← BẠN ĐANG Ở ĐÂY
├── 📄 QUICKSTART.md           ← ĐỌC TIẾP ĐÂY
├── 📄 INSTALLATION.md
├── 📄 USER_MANUAL.md
├── 📄 README.md
├── 📄 FEATURES.md
├── 📄 PROJECT_SUMMARY.md
│
├── 🔧 pom.xml                 ← Maven config
├── ⚙️ run.bat                 ← Windows launcher
├── ⚙️ run.sh                  ← Linux/Mac launcher
│
└── 📁 src/
    ├── main/java/            ← Java source code
    │   └── vn/vaccination/
    │       ├── MainApp.java       ← ENTRY POINT
    │       ├── model/             ← 4 models
    │       ├── dao/               ← 5 DAOs
    │       ├── service/           ← 5 services
    │       └── controller/        ← 5 controllers
    │
    └── main/resources/       ← FXML & CSS
        └── vn/vaccination/
            ├── view/              ← 5 FXML files
            └── style.css          ← Global styles
```

---

## 🎯 Chức năng chính

### 1. Quản lý Người dân 👥
- Thêm, sửa, xóa, tìm kiếm người dân
- Lưu thông tin: CCCD, tên, ngày sinh, SĐT, email, địa chỉ...

### 2. Quản lý Vắc xin 💉
- Quản lý danh mục vắc xin
- 6 vắc xin mẫu có sẵn (COVID-19, viêm gan B, BCG...)
- Cấu hình số mũi, khoảng cách, giá...

### 3. Hồ sơ Tiêm chủng 📋
- Ghi nhận lịch sử tiêm chủng
- Tự động kiểm tra số mũi
- Tự động tính ngày hẹn mũi tiếp

### 4. Lịch hẹn 📅
- Đặt lịch hẹn tiêm chủng
- Quản lý trạng thái (Đã đặt, Hoàn thành, Hủy...)
- Tìm kiếm theo ngày, người, địa điểm

### 5. Thống kê 📊
- Thống kê tổng quan realtime
- Hiển thị trên sidebar

---

## 💻 Yêu cầu hệ thống

**Tối thiểu:**
- ✅ Java JDK 21
- ✅ 4GB RAM
- ✅ 500MB ổ cứng

**Khuyến nghị:**
- ✅ Java JDK 21
- ✅ IntelliJ IDEA Community (hoặc IDE khác)
- ✅ 8GB RAM
- ✅ 1GB ổ cứng

---

## 🏆 Điểm nổi bật

- ✅ **100% OOP**: Encapsulation, Inheritance, Polymorphism
- ✅ **Design Patterns**: Singleton, DAO, MVC, Service Layer
- ✅ **Clean Code**: Comment tiếng Việt, tên biến rõ ràng
- ✅ **Modern UI**: Material Design, responsive layout
- ✅ **Auto-validation**: Kiểm tra dữ liệu tự động
- ✅ **Business rules**: Kiểm tra số mũi, ngày hợp lệ...
- ✅ **Sample data**: 6 vắc xin mẫu có sẵn
- ✅ **Full documentation**: 6 file hướng dẫn chi tiết

---

## 🎨 Screenshots (Giao diện mẫu)

**Màn hình chính:**
- Header màu xanh dương (#2196F3)
- Sidebar menu bên trái
- Content area rộng rãi
- Thống kê nhanh ở góc dưới

**Màn hình quản lý:**
- Search bar ở trên
- Bảng dữ liệu giữa
- Form chi tiết dưới
- Buttons màu sắc rõ ràng

---

## 🚨 Lưu ý quan trọng

1. **Lần chạy đầu tiên** sẽ mất 2-5 phút để Maven tải dependencies
2. **Database** (`vaccination.db`) sẽ tự động tạo ở thư mục project
3. **Không cần cài Maven** nếu dùng IntelliJ IDEA
4. **Internet cần thiết** cho lần chạy đầu (download dependencies)

---

## 📞 Cần giúp đỡ?

**Gặp lỗi khi chạy?**
1. Đọc [INSTALLATION.md](INSTALLATION.md) → Phần "Xử lý lỗi"
2. Kiểm tra Java version: `java --version` (phải là 21)
3. Thử rebuild: Build → Rebuild Project (trong IntelliJ)

**Không biết dùng?**
- Đọc [USER_MANUAL.md](USER_MANUAL.md)
- Xem phần "Quy trình làm việc gợi ý"

**Muốn hiểu sâu hơn?**
- Đọc [README.md](README.md) cho kiến trúc
- Đọc [FEATURES.md](FEATURES.md) cho tính năng
- Đọc [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) cho technical

---

## ✅ Checklist bắt đầu

- [ ] Đã đọc file này (START_HERE.md)
- [ ] Đã cài JDK 21
- [ ] Đã cài IntelliJ IDEA (hoặc IDE khác)
- [ ] Đã mở project
- [ ] Đã chạy MainApp.java
- [ ] Ứng dụng đã hiện lên
- [ ] Đã thử thêm người dân
- [ ] Đã thử tạo hồ sơ tiêm chủng

**Nếu đã check hết → Chúc mừng bạn! 🎉**

---

## 🎓 Dành cho sinh viên

**Nếu bạn là sinh viên học Java/OOP:**

Dự án này minh họa:
- ✅ Lập trình hướng đối tượng đầy đủ
- ✅ Design patterns thực tế
- ✅ Layered architecture
- ✅ JavaFX UI programming
- ✅ Database integration (SQLite)
- ✅ CRUD operations
- ✅ Validation & Error handling

**Có thể học được:**
- Cách tổ chức project lớn
- Cách áp dụng OOP principles
- Cách sử dụng Design Patterns
- Cách làm UI với JavaFX
- Cách kết nối database
- Cách viết code clean

---

## 🚀 Bắt đầu ngay

**Sẵn sàng chưa?**

👉 **Bước tiếp theo: Đọc [QUICKSTART.md](QUICKSTART.md)**

Hoặc nếu bạn tự tin:
1. Mở IntelliJ IDEA
2. Open project này
3. Run `MainApp.java`
4. Bắt đầu khám phá!

---

## 🎉 Lời kết

Hệ thống này được xây dựng hoàn chỉnh với:
- **24 Java classes** (4000+ dòng code)
- **5 FXML screens** (UI hiện đại)
- **100+ features** (đầy đủ chức năng)
- **6 documentation files** (hướng dẫn chi tiết)

**Status: ✅ READY TO USE**

Chúc bạn thành công! 💪

---

**P/S:** Nếu gặp bất kỳ vấn đề gì, hãy đọc file INSTALLATION.md trước nhé! 😊

