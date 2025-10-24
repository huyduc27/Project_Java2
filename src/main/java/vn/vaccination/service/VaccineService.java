package vn.vaccination.service;

import vn.vaccination.dao.VaccineDAO;
import vn.vaccination.model.Vaccine;

import java.util.List;

/**
 * Service class để xử lý business logic cho Vaccine
 */
public class VaccineService {
    private final VaccineDAO vaccineDAO;

    public VaccineService() {
        this.vaccineDAO = new VaccineDAO();
    }

    /**
     * Thêm vắc xin mới
     */
    public boolean addVaccine(Vaccine vaccine) {
        // Validate dữ liệu
        if (!validateVaccine(vaccine)) {
            return false;
        }

        // Kiểm tra mã vắc xin đã tồn tại chưa
        if (vaccineDAO.isCodeExists(vaccine.getCode(), 0)) {
            throw new IllegalArgumentException("Mã vắc xin đã tồn tại trong hệ thống!");
        }

        return vaccineDAO.insert(vaccine);
    }

    /**
     * Cập nhật thông tin vắc xin
     */
    public boolean updateVaccine(Vaccine vaccine) {
        // Validate dữ liệu
        if (!validateVaccine(vaccine)) {
            return false;
        }

        // Kiểm tra mã vắc xin đã tồn tại chưa (trừ chính nó)
        if (vaccineDAO.isCodeExists(vaccine.getCode(), vaccine.getId())) {
            throw new IllegalArgumentException("Mã vắc xin đã tồn tại trong hệ thống!");
        }

        return vaccineDAO.update(vaccine);
    }

    /**
     * Xóa vắc xin
     */
    public boolean deleteVaccine(int id) {
        return vaccineDAO.delete(id);
    }

    /**
     * Lấy tất cả vắc xin
     */
    public List<Vaccine> getAllVaccines() {
        return vaccineDAO.findAll();
    }

    /**
     * Lấy tất cả vắc xin đang hoạt động
     */
    public List<Vaccine> getActiveVaccines() {
        return vaccineDAO.findAllActive();
    }

    /**
     * Tìm vắc xin theo ID
     */
    public Vaccine getVaccineById(int id) {
        return vaccineDAO.findById(id);
    }

    /**
     * Tìm kiếm vắc xin
     */
    public List<Vaccine> searchVaccines(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllVaccines();
        }
        return vaccineDAO.search(keyword.trim());
    }

    /**
     * Lấy tổng số vắc xin
     */
    public int getTotalVaccines() {
        return vaccineDAO.getCount();
    }

    /**
     * Validate dữ liệu vaccine
     */
    private boolean validateVaccine(Vaccine vaccine) {
        if (vaccine == null) {
            throw new IllegalArgumentException("Thông tin vắc xin không được để trống!");
        }

        if (vaccine.getCode() == null || vaccine.getCode().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã vắc xin không được để trống!");
        }

        if (vaccine.getName() == null || vaccine.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên vắc xin không được để trống!");
        }

        if (vaccine.getManufacturer() == null || vaccine.getManufacturer().trim().isEmpty()) {
            throw new IllegalArgumentException("Nhà sản xuất không được để trống!");
        }

        if (vaccine.getPreventDisease() == null || vaccine.getPreventDisease().trim().isEmpty()) {
            throw new IllegalArgumentException("Bệnh phòng ngừa không được để trống!");
        }

        if (vaccine.getNumberOfDoses() <= 0) {
            throw new IllegalArgumentException("Số mũi tiêm phải lớn hơn 0!");
        }

        if (vaccine.getPrice() < 0) {
            throw new IllegalArgumentException("Giá không được âm!");
        }

        return true;
    }
}

