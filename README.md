# HỆ THỐNG QUẢN LÝ TIÊM CHỦNG VIỆT NAM

Hệ thống quản lý tiêm chủng được xây dựng bằng JavaFX 21, theo hướng lập trình hướng đối tượng (OOP), cung cấp đầy đủ các chức năng quản lý tiêm chủng cho Việt Nam.

## 🌟 Tính năng chính

### 1. **Quản lý người dân**
- Thêm, sửa, xóa thông tin người dân
- Tìm kiếm theo tên, CCCD/CMND, số điện thoại
- Lưu trữ thông tin: CCCD, họ tên, ngày sinh, giới tính, số điện thoại, email, địa chỉ, nghề nghiệp, số BHYT

### 2. **Quản lý vắc xin**
- Quản lý danh mục vắc xin
- Thông tin chi tiết: mã vắc xin, tên, nhà sản xuất, xuất xứ, bệnh phòng ngừa
- Cấu hình số mũi tiêm, khoảng cách giữa các mũi, độ tuổi khuyến cáo, giá tiền
- Trạng thái hoạt động của vắc xin

### 3. **Quản lý hồ sơ tiêm chủng**
- Ghi nhận lịch sử tiêm chủng của người dân
- Thông tin mũi tiêm: ngày tiêm, địa điểm, người tiêm, số lô, hạn sử dụng
- Ghi nhận tác dụng phụ
- Tự động tính ngày hẹn mũi tiếp theo
- Kiểm tra số mũi đã tiêm so với quy định

### 4. **Quản lý lịch hẹn tiêm chủng**
- Đặt lịch hẹn tiêm chủng
- Quản lý trạng thái: Đã đặt lịch, Hoàn thành, Đã hủy, Không đến
- Tìm kiếm lịch hẹn theo ngày, trạng thái, người dân

### 5. **Thống kê và báo cáo**
- Thống kê tổng quan: số người dân, vắc xin, hồ sơ, lịch hẹn
- Thống kê theo trạng thái lịch hẹn
- Hiển thị thống kê nhanh trên sidebar

## 🏗️ Kiến trúc hệ thống

Hệ thống được xây dựng theo mô hình 3 lớp (3-tier architecture):

```
├── Model Layer (vn.vaccination.model)
│   ├── Person.java              # Model người dân
│   ├── Vaccine.java             # Model vắc xin
│   ├── VaccinationRecord.java   # Model hồ sơ tiêm chủng
│   └── Appointment.java         # Model lịch hẹn
│
├── DAO Layer (vn.vaccination.dao)
│   ├── DatabaseConnection.java  # Singleton quản lý kết nối DB
│   ├── PersonDAO.java           # Data access cho Person
│   ├── VaccineDAO.java          # Data access cho Vaccine
│   ├── VaccinationRecordDAO.java # Data access cho Record
│   └── AppointmentDAO.java      # Data access cho Appointment
│
├── Service Layer (vn.vaccination.service)
│   ├── PersonService.java       # Business logic cho Person
│   ├── VaccineService.java      # Business logic cho Vaccine
│   ├── VaccinationRecordService.java # Business logic cho Record
│   ├── AppointmentService.java  # Business logic cho Appointment
│   └── StatisticsService.java   # Service thống kê
│
├── Controller Layer (vn.vaccination.controller)
│   ├── MainController.java      # Controller màn hình chính
│   ├── PersonManagementController.java
│   ├── VaccineManagementController.java
│   ├── RecordManagementController.java
│   └── AppointmentManagementController.java
│
└── View Layer (src/main/resources/vn/vaccination/view)
    ├── Main.fxml                # Giao diện chính
    ├── PersonManagement.fxml    # Giao diện quản lý người dân
    ├── VaccineManagement.fxml   # Giao diện quản lý vắc xin
    ├── RecordManagement.fxml    # Giao diện quản lý hồ sơ
    ├── AppointmentManagement.fxml # Giao diện quản lý lịch hẹn
    └── style.css                # CSS styling
```

## 🔧 Công nghệ sử dụng

- **Java**: 21
- **JavaFX**: 21.0.1
- **Database**: SQLite 3.44.0.0
- **Build Tool**: Maven
- **Design Pattern**: DAO Pattern, Singleton Pattern, MVC Pattern

## 📦 Cài đặt và chạy

### Yêu cầu hệ thống
- Java JDK 21 trở lên
- Maven 3.6+ (hoặc sử dụng Maven wrapper đi kèm)

### Cách chạy

1. **Clone hoặc tải source code**

2. **Build project với Maven:**
```bash
mvn clean install
```

3. **Chạy ứng dụng:**
```bash
mvn javafx:run
```

Hoặc chạy trực tiếp từ IDE (IntelliJ IDEA, Eclipse, VS Code):
- Mở project
- Chạy file `MainApp.java`

## 💾 Cơ sở dữ liệu

Hệ thống sử dụng SQLite với cấu trúc 4 bảng chính:

1. **person**: Lưu thông tin người dân
2. **vaccine**: Danh mục vắc xin
3. **vaccination_record**: Hồ sơ tiêm chủng
4. **appointment**: Lịch hẹn tiêm chủng

Database được tự động khởi tạo khi chạy ứng dụng lần đầu với tên file `vaccination.db`.

## 🎨 Giao diện

Giao diện được thiết kế theo Material Design với:
- Màu chủ đạo: Blue (#2196F3)
- Layout hiện đại với sidebar menu
- Responsive và dễ sử dụng
- Icons trực quan
- Form validation đầy đủ

## 📊 Dữ liệu mẫu

Hệ thống đi kèm 6 vắc xin mẫu:
1. Vắc xin Pfizer-BioNTech COVID-19
2. Vắc xin AstraZeneca COVID-19
3. Vắc xin viêm gan B
4. Vắc xin BCG (phòng lao)
5. Vắc xin ba (Bạch hầu, Ho gà, Uốn ván)
6. Vắc xin MMR (Sởi, Quai bị, Rubella)

## 🔐 Validation và Business Rules

- **Kiểm tra CCCD trùng lặp**: Không cho phép nhập trùng CCCD/CMND
- **Kiểm tra mã vắc xin**: Mã vắc xin phải duy nhất
- **Kiểm tra số mũi tiêm**: Tự động kiểm tra và cảnh báo khi đã đủ số mũi
- **Tự động tính ngày hẹn**: Dựa trên khoảng cách giữa các mũi
- **Validate ngày**: Ngày tiêm không được trong tương lai, ngày hẹn không được trong quá khứ

## 🚀 Tính năng nổi bật

- **Tự động hóa**: Tính toán ngày hẹn mũi tiếp theo
- **Thống kê realtime**: Cập nhật số liệu theo thời gian thực
- **Tìm kiếm nhanh**: Tìm kiếm trên nhiều trường
- **Giao diện thân thiện**: Dễ sử dụng, trực quan
- **OOP Design**: Code sạch, dễ bảo trì và mở rộng

## 📝 License

Dự án mã nguồn mở cho mục đích học tập và nghiên cứu.

## 👥 Hỗ trợ

Nếu gặp vấn đề hoặc cần hỗ trợ, vui lòng tạo issue trên repository.

---

**Phát triển bởi:** Hệ thống Quản lý Tiêm chủng Việt Nam  
**Phiên bản:** 1.0.0  
**Ngày cập nhật:** 2025

