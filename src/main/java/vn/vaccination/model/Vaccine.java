package vn.vaccination.model;

/**
 * Model class đại diện cho vắc xin
 */
public class Vaccine {
    private int id;
    private String code; // Mã vắc xin
    private String name;
    private String manufacturer;
    private String origin; // Xuất xứ
    private String preventDisease; // Bệnh phòng ngừa
    private int numberOfDoses; // Số mũi tiêm
    private int dosageInterval; // Khoảng cách giữa các mũi (ngày)
    private String ageGroup; // Độ tuổi khuyến cáo
    private double price;
    private String description;
    private boolean isActive; // Còn sử dụng hay không

    public Vaccine() {
    }

    public Vaccine(int id, String code, String name, String manufacturer, String origin,
                   String preventDisease, int numberOfDoses, int dosageInterval, 
                   String ageGroup, double price, String description, boolean isActive) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.manufacturer = manufacturer;
        this.origin = origin;
        this.preventDisease = preventDisease;
        this.numberOfDoses = numberOfDoses;
        this.dosageInterval = dosageInterval;
        this.ageGroup = ageGroup;
        this.price = price;
        this.description = description;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getPreventDisease() {
        return preventDisease;
    }

    public void setPreventDisease(String preventDisease) {
        this.preventDisease = preventDisease;
    }

    public int getNumberOfDoses() {
        return numberOfDoses;
    }

    public void setNumberOfDoses(int numberOfDoses) {
        this.numberOfDoses = numberOfDoses;
    }

    public int getDosageInterval() {
        return dosageInterval;
    }

    public void setDosageInterval(int dosageInterval) {
        this.dosageInterval = dosageInterval;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return name + " (" + code + ")";
    }
}

