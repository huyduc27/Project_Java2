# 📖 HƯỚNG DẪN SỬ DỤNG CHI TIẾT

## 🎯 Mục lục
1. [Giới thiệu chung](#giới-thiệu-chung)
2. [Màn hình chính](#màn-hình-chính)
3. [Quản lý người dân](#1-quản-lý-người-dân)
4. [Quản lý vắc xin](#2-quản-lý-vắc-xin)
5. [Quản lý hồ sơ tiêm chủng](#3-quản-lý-hồ-sơ-tiêm-chủng)
6. [Quản lý lịch hẹn](#4-quản-lý-lịch-hẹn)
7. [Tips & Tricks](#tips--tricks)

---

## Giới thiệu chung

Hệ thống Quản lý Tiêm chủng là ứng dụng desktop giúp quản lý toàn bộ quy trình tiêm chủng từ đăng ký người dân, quản lý vắc xin, ghi nhận tiêm chủng đến đặt lịch hẹn.

### Các thành phần giao diện:
- **Header (Đầu trang)**: Tiêu đề hệ thống
- **Sidebar (Bên trái)**: Menu chức năng và thống kê nhanh
- **Content Area (Bên phải)**: Vùng làm việc chính

---

## Màn hình chính

### Sidebar Menu

**Menu chính:**
- 📊 **Tổng quan**: Xem thống kê tổng quan
- 👥 **Quản lý người dân**: Quản lý thông tin người dân
- 💉 **Quản lý vắc xin**: Quản lý danh mục vắc xin
- 📋 **Hồ sơ tiêm chủng**: Quản lý lịch sử tiêm chủng
- 📅 **Lịch hẹn tiêm chủng**: Quản lý lịch hẹn

**Thống kê nhanh (dưới cùng):**
- Tổng số người dân
- Tổng số vắc xin
- Tổng số hồ sơ tiêm chủng
- Số lịch hẹn đang chờ

---

## 1. Quản lý Người dân

### 1.1. Thêm người dân mới

**Các bước:**
1. Click vào **"👥 Quản lý người dân"** ở menu
2. Click nút **"➕ Thêm mới"**
3. Điền thông tin vào form:

**Thông tin bắt buộc (*):**
- CCCD/CMND *
- Họ và tên *
- Ngày sinh *
- Giới tính *

**Thông tin tùy chọn:**
- Số điện thoại
- Email
- Địa chỉ
- Nghề nghiệp
- Số bảo hiểm y tế

4. Click nút **"💾 Lưu"**

**Lưu ý:**
- CCCD/CMND phải duy nhất (không được trùng)
- Ngày sinh hợp lệ

### 1.2. Sửa thông tin người dân

**Các bước:**
1. Tìm người cần sửa trong bảng
2. Click vào hàng đó (sẽ hiển thị thông tin bên dưới)
3. Chỉnh sửa các trường cần thiết
4. Click nút **"💾 Lưu"**

### 1.3. Xóa người dân

**Các bước:**
1. Click vào hàng cần xóa trong bảng
2. Click nút **"🗑️ Xóa"**
3. Xác nhận xóa trong hộp thoại

**Cảnh báo:** Việc xóa sẽ xóa toàn bộ thông tin liên quan!

### 1.4. Tìm kiếm người dân

**Cách 1: Tìm kiếm nhanh**
1. Gõ từ khóa vào ô "Tìm kiếm..."
2. Nhấn Enter hoặc click **"🔍 Tìm kiếm"**

**Có thể tìm theo:**
- Họ tên (ví dụ: "Nguyễn")
- CCCD/CMND (ví dụ: "001")
- Số điện thoại (ví dụ: "0912")

**Cách 2: Xem tất cả**
- Xóa ô tìm kiếm và nhấn Enter

---

## 2. Quản lý Vắc xin

### 2.1. Xem danh sách vắc xin có sẵn

Hệ thống đã có sẵn 6 vắc xin phổ biến:
1. Pfizer-BioNTech COVID-19
2. AstraZeneca COVID-19
3. Viêm gan B
4. BCG (phòng lao)
5. Vắc xin ba (DPT)
6. MMR (Sởi, Quai bị, Rubella)

### 2.2. Thêm vắc xin mới

**Các bước:**
1. Click **"💉 Quản lý vắc xin"**
2. Click **"➕ Thêm mới"**
3. Điền thông tin:

**Thông tin bắt buộc (*):**
- Mã vắc xin * (ví dụ: HBV-01)
- Tên vắc xin * (ví dụ: Vắc xin viêm gan B)
- Nhà sản xuất *
- Bệnh phòng ngừa *
- Số mũi tiêm * (ví dụ: 3)

**Thông tin tùy chọn:**
- Xuất xứ
- Khoảng cách giữa các mũi (ngày)
- Độ tuổi khuyến cáo
- Giá tiền (VNĐ)
- Mô tả
- Trạng thái: Tick vào "Đang hoạt động"

4. Click **"💾 Lưu"**

**Lưu ý:**
- Mã vắc xin không được trùng
- Số mũi tiêm phải >= 1

### 2.3. Cập nhật thông tin vắc xin

**Ví dụ: Cập nhật giá vắc xin**
1. Click vào vắc xin cần sửa trong bảng
2. Sửa trường "Giá (VNĐ)"
3. Click **"💾 Lưu"**

### 2.4. Tạm ngừng sử dụng vắc xin

**Các bước:**
1. Click vào vắc xin cần tạm ngừng
2. Bỏ tick ở "Đang hoạt động"
3. Click **"💾 Lưu"**

**Lưu ý:** Vắc xin không hoạt động sẽ không hiện trong dropdown khi tạo hồ sơ/lịch hẹn mới.

---

## 3. Quản lý Hồ sơ Tiêm chủng

### 3.1. Ghi nhận tiêm chủng mới

**Các bước:**
1. Click **"📋 Hồ sơ tiêm chủng"**
2. Click **"➕ Thêm mới"**
3. Điền thông tin:

**Bước 1: Chọn người và vắc xin**
- Chọn người dân từ dropdown
- Chọn vắc xin từ dropdown
- Chọn mũi thứ mấy (1, 2, 3...)

**Bước 2: Thông tin tiêm**
- Ngày tiêm * (không được là ngày tương lai)
- Địa điểm tiêm * (ví dụ: Bệnh viện Đa khoa Hà Nội)
- Người tiêm (tên bác sĩ/y tá)
- Số lô vắc xin (ví dụ: LOT123456)
- Hạn sử dụng

**Bước 3: Thông tin bổ sung**
- Tác dụng phụ (nếu có)
- Ngày hẹn mũi tiếp (tự động tính hoặc nhập thủ công)
- Ghi chú

4. Click **"💾 Lưu"**

**Chức năng tự động:**
- ✅ Hệ thống tự động kiểm tra số mũi đã tiêm
- ✅ Cảnh báo nếu đã đủ số mũi
- ✅ Tự động tính ngày hẹn mũi tiếp (dựa vào khoảng cách)

### 3.2. Xem lịch sử tiêm của một người

**Cách 1: Tìm kiếm**
1. Gõ tên người vào ô tìm kiếm
2. Xem tất cả hồ sơ của người đó

**Cách 2: Lọc trong bảng**
- Scroll qua bảng để tìm

### 3.3. Sửa hồ sơ tiêm chủng

**Ví dụ: Cập nhật tác dụng phụ**
1. Click vào hồ sơ cần sửa
2. Điền thông tin tác dụng phụ
3. Click **"💾 Lưu"**

### 3.4. Xóa hồ sơ

**Các bước:**
1. Click vào hồ sơ cần xóa
2. Click **"🗑️ Xóa"**
3. Xác nhận

**Khi nào cần xóa?**
- Nhập nhầm thông tin
- Hủy bỏ bản ghi

---

## 4. Quản lý Lịch hẹn

### 4.1. Đặt lịch hẹn mới

**Các bước:**
1. Click **"📅 Lịch hẹn tiêm chủng"**
2. Click **"➕ Thêm mới"**
3. Điền thông tin:

**Thông tin người và vắc xin:**
- Chọn người dân *
- Chọn vắc xin *
- Mũi thứ mấy *

**Thông tin lịch hẹn:**
- Ngày hẹn * (không được là ngày quá khứ)
- Giờ hẹn * (chọn giờ và phút)
- Địa điểm * (ví dụ: Trạm Y tế Phường 1)

**Trạng thái:**
- Mặc định: SCHEDULED (Đã đặt lịch)

**Ghi chú:**
- Thông tin bổ sung (nếu có)

4. Click **"💾 Lưu"**

### 4.2. Các trạng thái lịch hẹn

| Trạng thái | Mô tả | Khi nào dùng |
|------------|-------|--------------|
| SCHEDULED | Đã đặt lịch | Mới tạo lịch hẹn |
| COMPLETED | Hoàn thành | Người dân đã đến và tiêm xong |
| CANCELLED | Đã hủy | Hủy lịch hẹn |
| NO_SHOW | Không đến | Người dân không đến theo hẹn |

### 4.3. Cập nhật trạng thái lịch hẹn

**Ví dụ: Đánh dấu hoàn thành**
1. Click vào lịch hẹn
2. Đổi trạng thái thành "COMPLETED"
3. Click **"💾 Lưu"**

**Quy trình gợi ý:**
1. Người dân đặt lịch → **SCHEDULED**
2. Người dân đến tiêm → **COMPLETED** + Tạo hồ sơ tiêm chủng
3. Người dân hủy → **CANCELLED**
4. Người dân không đến → **NO_SHOW**

### 4.4. Tìm lịch hẹn

**Tìm theo tên người:**
- Gõ tên vào ô tìm kiếm

**Tìm theo ngày:**
- Gõ ngày (ví dụ: 2025-01-15)

**Tìm theo địa điểm:**
- Gõ tên địa điểm

### 4.5. Xóa lịch hẹn

**Các bước:**
1. Click vào lịch hẹn cần xóa
2. Click **"🗑️ Xóa"**
3. Xác nhận

---

## Tips & Tricks

### 💡 Mẹo 1: Thêm dữ liệu nhanh
1. **Bước 1**: Thêm 5-10 người dân trước
2. **Bước 2**: Kiểm tra vắc xin có sẵn (đã có 6 vắc xin)
3. **Bước 3**: Tạo hồ sơ tiêm cho mỗi người
4. **Bước 4**: Đặt lịch hẹn cho mũi tiếp theo

### 💡 Mẹo 2: Sử dụng dropdown hiệu quả
- Dropdown có hỗ trợ gõ để tìm
- Ví dụ: Gõ "Nguyễn" để lọc người có họ Nguyễn

### 💡 Mẹo 3: Copy thông tin
- Khi tạo hồ sơ/lịch hẹn cho nhiều người cùng vắc xin
- Giữ nguyên vắc xin, chỉ đổi người dân

### 💡 Mẹo 4: Kiểm tra nhanh
- Xem thống kê ở sidebar để nắm tổng quan
- Không cần vào từng module

### 💡 Mẹo 5: Xử lý lỗi
- Đọc kỹ thông báo lỗi
- Kiểm tra các trường có dấu * (bắt buộc)
- Kiểm tra trùng lặp (CCCD, mã vắc xin)

---

## Quy trình làm việc gợi ý

### Quy trình tiêm chủng đầy đủ:

**1. Đăng ký người dân**
- Thêm thông tin người dân mới vào hệ thống

**2. Đặt lịch hẹn**
- Tạo lịch hẹn tiêm mũi 1
- Trạng thái: SCHEDULED

**3. Tiêm mũi 1**
- Khi người dân đến, đổi trạng thái lịch hẹn → COMPLETED
- Tạo hồ sơ tiêm chủng cho mũi 1
- Hệ thống tự động tính ngày hẹn mũi 2

**4. Đặt lịch hẹn mũi 2**
- Dựa trên ngày hẹn đã tính
- Tạo lịch hẹn mũi 2

**5. Tiêm mũi 2**
- Lặp lại bước 3

**6. Hoàn thành**
- Khi đủ số mũi theo quy định

---

## Xử lý tình huống thường gặp

### ❓ Tình huống 1: Người dân quên CCCD
**Giải pháp:** 
- Tìm theo tên hoặc số điện thoại
- Cập nhật CCCD sau

### ❓ Tình huống 2: Nhập nhầm thông tin
**Giải pháp:**
- Click vào bản ghi cần sửa
- Chỉnh sửa trực tiếp
- Lưu lại

### ❓ Tình huống 3: Người dân không đến theo hẹn
**Giải pháp:**
- Đổi trạng thái lịch hẹn → NO_SHOW
- Tạo lịch hẹn mới nếu muốn đặt lại

### ❓ Tình huống 4: Vắc xin hết hàng tạm thời
**Giải pháp:**
- Vào quản lý vắc xin
- Bỏ tick "Đang hoạt động"
- Vắc xin sẽ không hiện khi đặt lịch mới

### ❓ Tình huống 5: Muốn in giấy chứng nhận
**Hiện tại:** Tính năng chưa có, có thể mở rộng sau

---

## Phím tắt (Shortcuts)

| Phím | Chức năng |
|------|-----------|
| Tab | Di chuyển giữa các trường |
| Enter | Submit form / Tìm kiếm |
| Esc | Đóng dialog |
| Ctrl+C | Copy (trong bảng) |

---

## Câu hỏi thường gặp (FAQ)

**Q: Database lưu ở đâu?**  
A: File `vaccination.db` trong thư mục dự án

**Q: Có thể backup dữ liệu không?**  
A: Copy file `vaccination.db` để backup

**Q: Có thể xóa toàn bộ dữ liệu không?**  
A: Xóa file `vaccination.db` và khởi động lại ứng dụng

**Q: Hỗ trợ đa ngôn ngữ không?**  
A: Hiện tại chỉ tiếng Việt, có thể mở rộng sau

**Q: Có giới hạn số lượng bản ghi không?**  
A: Không giới hạn (tùy thuộc dung lượng ổ đĩa)

---

## Liên hệ hỗ trợ

Nếu gặp vấn đề:
1. Kiểm tra file INSTALLATION.md
2. Kiểm tra file QUICKSTART.md
3. Xem console output để debug

---

**Chúc bạn sử dụng hiệu quả!** 🎉

