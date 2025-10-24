# HƯỚNG DẪN CÀI ĐẶT VÀ CHẠY HỆ THỐNG

## Yêu cầu hệ thống

1. **Java Development Kit (JDK) 21**
   - Tải về từ: https://www.oracle.com/java/technologies/downloads/#java21
   - Hoặc: https://adoptium.net/ (OpenJDK)

2. **Apache Maven 3.9+**
   - Tải về từ: https://maven.apache.org/download.cgi
   
3. **IDE (Khuyến nghị)**
   - IntelliJ IDEA Community (miễn phí): https://www.jetbrains.com/idea/download/
   - Eclipse IDE: https://www.eclipse.org/downloads/
   - VS Code với Java Extension Pack

## Cách 1: Chạy với IntelliJ IDEA (Khuyến nghị)

### Bước 1: Cài đặt IntelliJ IDEA
1. Tải và cài đặt IntelliJ IDEA Community Edition
2. Khởi động IntelliJ IDEA

### Bước 2: Mở Project
1. Chọn `File` → `Open`
2. Chọn thư mục `Project_Java`
3. Click `OK`

### Bước 3: Cấu hình Project
1. IntelliJ sẽ tự động detect Maven project
2. Đợi IntelliJ download các dependencies (có thể mất vài phút lần đầu)
3. Kiểm tra Project SDK:
   - `File` → `Project Structure` → `Project`
   - Chọn SDK: Java 21
   - Language level: 21

### Bước 4: Chạy Application
1. Mở file `src/main/java/vn/vaccination/MainApp.java`
2. Click chuột phải vào file hoặc trong editor
3. Chọn `Run 'MainApp.main()'`
4. Hoặc nhấn `Shift + F10`

### Bước 5: Chạy với Maven (trong IntelliJ)
1. Mở Maven tool window (View → Tool Windows → Maven)
2. Expand `vaccination-management` → `Plugins` → `javafx`
3. Double-click `javafx:run`

## Cách 2: Chạy với Eclipse

### Bước 1: Cài đặt Eclipse
1. Tải Eclipse IDE for Java Developers
2. Cài đặt và khởi động

### Bước 2: Import Project
1. `File` → `Import` → `Maven` → `Existing Maven Projects`
2. Chọn thư mục `Project_Java`
3. Click `Finish`

### Bước 3: Cài đặt e(fx)clipse Plugin
1. `Help` → `Eclipse Marketplace`
2. Tìm "e(fx)clipse"
3. Cài đặt plugin

### Bước 4: Chạy Application
1. Right-click vào project → `Run As` → `Java Application`
2. Chọn `MainApp` làm main class

## Cách 3: Chạy với VS Code

### Bước 1: Cài đặt Extensions
1. Cài đặt "Extension Pack for Java" từ Microsoft
2. Cài đặt "Maven for Java"

### Bước 2: Mở Project
1. `File` → `Open Folder`
2. Chọn thư mục `Project_Java`

### Bước 3: Chạy Application
1. Mở file `MainApp.java`
2. Click vào `Run` button ở trên main method
3. Hoặc nhấn `F5`

## Cách 4: Chạy với Command Line (Cần cài Maven)

### Bước 1: Cài đặt Maven
**Windows:**
1. Tải Maven từ https://maven.apache.org/download.cgi
2. Giải nén vào thư mục (ví dụ: `C:\Program Files\Maven`)
3. Thêm vào PATH:
   - Mở System Properties → Environment Variables
   - Thêm `C:\Program Files\Maven\bin` vào PATH
4. Kiểm tra: `mvn --version`

**macOS (với Homebrew):**
```bash
brew install maven
```

**Linux:**
```bash
sudo apt-get install maven  # Ubuntu/Debian
sudo yum install maven      # CentOS/RHEL
```

### Bước 2: Chạy Project
```bash
cd D:\Project_Java
mvn clean javafx:run
```

## Xử lý lỗi thường gặp

### Lỗi: "JavaFX runtime components are missing"
**Giải pháp:**
- Đảm bảo đang sử dụng Maven để chạy: `mvn javafx:run`
- Hoặc trong IDE, sử dụng Maven plugin để run

### Lỗi: "Module not found"
**Giải pháp:**
- Clean và rebuild project:
  ```bash
  mvn clean install
  ```
- Trong IDE: `Build` → `Rebuild Project`

### Lỗi: "SQLite connection failed"
**Giải pháp:**
- Kiểm tra quyền ghi trong thư mục project
- File `vaccination.db` sẽ được tạo tự động lần đầu chạy

### Lỗi: "Cannot find main class"
**Giải pháp:**
- Kiểm tra `module-info.java` đã có chưa
- Rebuild project
- Xóa thư mục `target` và compile lại

## Kiểm tra cài đặt

### Kiểm tra Java
```bash
java --version
```
Kết quả mong đợi: java version "21.x.x"

### Kiểm tra Maven (nếu dùng)
```bash
mvn --version
```
Kết quả mong đợi: Apache Maven 3.9.x

## Build file JAR (tùy chọn)

```bash
mvn clean package
```

File JAR sẽ được tạo trong thư mục `target/`.

## Hỗ trợ thêm

Nếu gặp vấn đề:
1. Kiểm tra JDK version phải là 21
2. Kiểm tra internet connection (để Maven download dependencies)
3. Xóa thư mục `.m2/repository` trong home directory và chạy lại
4. Thử clean project: `mvn clean` rồi chạy lại

## Cấu trúc thư mục sau khi chạy

```
Project_Java/
├── src/
├── target/              # Compiled files
├── vaccination.db       # SQLite database (tự động tạo)
├── pom.xml
└── README.md
```

---

**Lưu ý:** Lần chạy đầu tiên có thể mất vài phút để Maven download các dependencies về máy.

