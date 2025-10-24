package vn.vaccination.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton class để quản lý kết nối database SQLite
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:vaccination.db";

    private DatabaseConnection() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            initDatabase();
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(DB_URL);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy connection: " + e.getMessage());
        }
        return connection;
    }

    /**
     * Khởi tạo cấu trúc database
     */
    private void initDatabase() {
        try (Statement stmt = connection.createStatement()) {
            // Bảng Person (Người dân)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS person (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    citizen_id TEXT UNIQUE NOT NULL,
                    full_name TEXT NOT NULL,
                    date_of_birth DATE NOT NULL,
                    gender TEXT NOT NULL,
                    phone_number TEXT,
                    email TEXT,
                    address TEXT,
                    occupation TEXT,
                    health_insurance_number TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
            """);

            // Bảng Vaccine (Vắc xin)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS vaccine (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    code TEXT UNIQUE NOT NULL,
                    name TEXT NOT NULL,
                    manufacturer TEXT NOT NULL,
                    origin TEXT,
                    prevent_disease TEXT NOT NULL,
                    number_of_doses INTEGER NOT NULL,
                    dosage_interval INTEGER,
                    age_group TEXT,
                    price REAL DEFAULT 0,
                    description TEXT,
                    is_active INTEGER DEFAULT 1,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
            """);

            // Bảng VaccinationRecord (Hồ sơ tiêm chủng)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS vaccination_record (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    person_id INTEGER NOT NULL,
                    vaccine_id INTEGER NOT NULL,
                    dose_number INTEGER NOT NULL,
                    vaccination_date DATE NOT NULL,
                    vaccination_site TEXT NOT NULL,
                    vaccinator TEXT,
                    lot_number TEXT,
                    expiry_date DATE,
                    side_effects TEXT,
                    next_dose_date DATE,
                    notes TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (person_id) REFERENCES person(id),
                    FOREIGN KEY (vaccine_id) REFERENCES vaccine(id)
                )
            """);

            // Bảng Appointment (Lịch hẹn)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS appointment (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    person_id INTEGER NOT NULL,
                    vaccine_id INTEGER NOT NULL,
                    appointment_date DATE NOT NULL,
                    appointment_time TIME NOT NULL,
                    location TEXT NOT NULL,
                    status TEXT DEFAULT 'SCHEDULED',
                    dose_number INTEGER NOT NULL,
                    notes TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (person_id) REFERENCES person(id),
                    FOREIGN KEY (vaccine_id) REFERENCES vaccine(id)
                )
            """);

            // Bảng User (Người dùng hệ thống)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS user (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT UNIQUE NOT NULL,
                    password TEXT NOT NULL,
                    full_name TEXT NOT NULL,
                    email TEXT UNIQUE,
                    phone_number TEXT,
                    role TEXT NOT NULL,
                    person_id INTEGER,
                    is_active INTEGER DEFAULT 1,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    last_login TIMESTAMP,
                    FOREIGN KEY (person_id) REFERENCES person(id)
                )
            """);

            // Bảng Medical Record (Hồ sơ bệnh án)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS medical_record (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    person_id INTEGER NOT NULL,
                    doctor_id INTEGER NOT NULL,
                    visit_date DATE NOT NULL,
                    diagnosis TEXT,
                    symptoms TEXT,
                    treatment TEXT,
                    allergies TEXT,
                    chronic_diseases TEXT,
                    notes TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (person_id) REFERENCES person(id),
                    FOREIGN KEY (doctor_id) REFERENCES user(id)
                )
            """);

            // Bảng Payment (Thanh toán)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS payment (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    person_id INTEGER NOT NULL,
                    appointment_id INTEGER,
                    vaccination_record_id INTEGER,
                    amount REAL NOT NULL,
                    payment_method TEXT NOT NULL,
                    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    cashier_id INTEGER NOT NULL,
                    description TEXT,
                    status TEXT DEFAULT 'COMPLETED',
                    invoice_number TEXT UNIQUE,
                    FOREIGN KEY (person_id) REFERENCES person(id),
                    FOREIGN KEY (appointment_id) REFERENCES appointment(id),
                    FOREIGN KEY (vaccination_record_id) REFERENCES vaccination_record(id),
                    FOREIGN KEY (cashier_id) REFERENCES user(id)
                )
            """);

            // Bảng Inventory (Quản lý tồn kho vaccine)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS inventory (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    vaccine_id INTEGER NOT NULL,
                    lot_number TEXT NOT NULL,
                    quantity INTEGER NOT NULL,
                    manufacturing_date DATE,
                    expiry_date DATE NOT NULL,
                    import_date DATE NOT NULL,
                    import_price REAL,
                    supplier TEXT,
                    storage_location TEXT,
                    status TEXT DEFAULT 'AVAILABLE',
                    notes TEXT,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (vaccine_id) REFERENCES vaccine(id),
                    UNIQUE(vaccine_id, lot_number)
                )
            """);

            // Bảng Inventory Transaction (Giao dịch nhập/xuất kho)
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS inventory_transaction (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    inventory_id INTEGER NOT NULL,
                    transaction_type TEXT NOT NULL,
                    quantity INTEGER NOT NULL,
                    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    user_id INTEGER NOT NULL,
                    vaccination_record_id INTEGER,
                    notes TEXT,
                    FOREIGN KEY (inventory_id) REFERENCES inventory(id),
                    FOREIGN KEY (user_id) REFERENCES user(id),
                    FOREIGN KEY (vaccination_record_id) REFERENCES vaccination_record(id)
                )
            """);

            // Thêm dữ liệu mẫu vắc xin nếu chưa có
            stmt.execute("""
                INSERT OR IGNORE INTO vaccine (code, name, manufacturer, origin, prevent_disease, 
                    number_of_doses, dosage_interval, age_group, price, description, is_active)
                VALUES 
                    ('COVID-19-01', 'Vắc xin Pfizer-BioNTech COVID-19', 'Pfizer/BioNTech', 'Mỹ/Đức', 
                     'COVID-19', 2, 21, 'Từ 12 tuổi trở lên', 0, 'Vắc xin phòng COVID-19', 1),
                    ('COVID-19-02', 'Vắc xin AstraZeneca COVID-19', 'AstraZeneca', 'Anh-Thụy Điển', 
                     'COVID-19', 2, 28, 'Từ 18 tuổi trở lên', 0, 'Vắc xin phòng COVID-19', 1),
                    ('HBV-01', 'Vắc xin viêm gan B', 'Various', 'Việt Nam', 
                     'Viêm gan B', 3, 30, 'Trẻ sơ sinh', 150000, 'Vắc xin phòng viêm gan B', 1),
                    ('BCG-01', 'Vắc xin BCG', 'Various', 'Việt Nam', 
                     'Lao', 1, 0, 'Trẻ sơ sinh', 50000, 'Vắc xin phòng bệnh lao', 1),
                    ('DPT-01', 'Vắc xin ba', 'Various', 'Việt Nam', 
                     'Bạch hầu, Ho gà, Uốn ván', 3, 30, 'Trẻ 2-4 tháng tuổi', 100000, 'Vắc xin phòng bạch hầu, ho gà, uốn ván', 1),
                    ('MMR-01', 'Vắc xin sởi, quai bị, rubella', 'Various', 'Việt Nam', 
                     'Sởi, Quai bị, Rubella', 2, 90, 'Trẻ từ 9 tháng tuổi', 200000, 'Vắc xin phòng sởi, quai bị, rubella', 1)
            """);

            // Thêm tài khoản admin mặc định (password: admin123)
            stmt.execute("""
                INSERT OR IGNORE INTO user (username, password, full_name, email, role, is_active)
                VALUES ('admin', 'admin123', 'Quản trị viên', 'admin@vaccination.vn', 'ADMIN', 1)
            """);

            // Thêm các tài khoản demo khác
            stmt.execute("""
                INSERT OR IGNORE INTO user (username, password, full_name, email, role, is_active)
                VALUES 
                    ('doctor1', 'doctor123', 'BS. Nguyễn Văn A', 'doctor1@vaccination.vn', 'DOCTOR', 1),
                    ('nurse1', 'nurse123', 'Điều dưỡng Trần Thị B', 'nurse1@vaccination.vn', 'NURSE', 1),
                    ('receptionist1', 'reception123', 'Lễ tân Lê Thị C', 'reception1@vaccination.vn', 'RECEPTIONIST', 1),
                    ('cashier1', 'cashier123', 'Thu ngân Phạm Văn D', 'cashier1@vaccination.vn', 'CASHIER', 1),
                    ('warehouse1', 'warehouse123', 'Quản kho Hoàng Văn E', 'warehouse1@vaccination.vn', 'WAREHOUSE_MANAGER', 1),
                    ('customer1', 'customer123', 'Nguyễn Văn Khách', 'customer1@vaccination.vn', 'CUSTOMER', 1)
            """);

            System.out.println("Khởi tạo database thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi khởi tạo database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Lỗi đóng connection: " + e.getMessage());
        }
    }
}

