package vn.vaccination.service;

import vn.vaccination.dao.VaccinationRecordDAO;
import vn.vaccination.dao.VaccineDAO;
import vn.vaccination.model.Vaccine;
import vn.vaccination.model.VaccinationRecord;

import java.time.LocalDate;
import java.util.List;

/**
 * Service class để xử lý business logic cho VaccinationRecord
 */
public class VaccinationRecordService {
    private final VaccinationRecordDAO recordDAO;
    private final VaccineDAO vaccineDAO;

    public VaccinationRecordService() {
        this.recordDAO = new VaccinationRecordDAO();
        this.vaccineDAO = new VaccineDAO();
    }

    /**
     * Thêm hồ sơ tiêm chủng mới
     */
    public boolean addRecord(VaccinationRecord record) {
        // Validate dữ liệu
        if (!validateRecord(record)) {
            return false;
        }

        // Kiểm tra số mũi đã tiêm
        int currentDose = recordDAO.getDoseCount(record.getPersonId(), record.getVaccineId());
        Vaccine vaccine = vaccineDAO.findById(record.getVaccineId());
        
        if (vaccine != null && currentDose >= vaccine.getNumberOfDoses()) {
            throw new IllegalArgumentException(
                "Người này đã hoàn thành đủ " + vaccine.getNumberOfDoses() + " mũi vắc xin " + vaccine.getName() + "!");
        }

        // Tự động tính ngày hẹn mũi tiếp theo nếu chưa đủ mũi
        if (vaccine != null && record.getDoseNumber() < vaccine.getNumberOfDoses()) {
            if (record.getNextDoseDate() == null && vaccine.getDosageInterval() > 0) {
                LocalDate nextDate = record.getVaccinationDate().plusDays(vaccine.getDosageInterval());
                record.setNextDoseDate(nextDate);
            }
        }

        return recordDAO.insert(record);
    }

    /**
     * Cập nhật hồ sơ tiêm chủng
     */
    public boolean updateRecord(VaccinationRecord record) {
        // Validate dữ liệu
        if (!validateRecord(record)) {
            return false;
        }

        return recordDAO.update(record);
    }

    /**
     * Xóa hồ sơ tiêm chủng
     */
    public boolean deleteRecord(int id) {
        return recordDAO.delete(id);
    }

    /**
     * Lấy tất cả hồ sơ tiêm chủng
     */
    public List<VaccinationRecord> getAllRecords() {
        return recordDAO.findAll();
    }

    /**
     * Tìm hồ sơ theo ID
     */
    public VaccinationRecord getRecordById(int id) {
        return recordDAO.findById(id);
    }

    /**
     * Lấy hồ sơ tiêm chủng của một người
     */
    public List<VaccinationRecord> getRecordsByPerson(int personId) {
        return recordDAO.findByPersonId(personId);
    }

    /**
     * Lấy hồ sơ tiêm chủng của một vắc xin
     */
    public List<VaccinationRecord> getRecordsByVaccine(int vaccineId) {
        return recordDAO.findByVaccineId(vaccineId);
    }

    /**
     * Tìm kiếm hồ sơ tiêm chủng
     */
    public List<VaccinationRecord> searchRecords(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllRecords();
        }
        return recordDAO.search(keyword.trim());
    }

    /**
     * Lấy tổng số hồ sơ tiêm chủng
     */
    public int getTotalRecords() {
        return recordDAO.getCount();
    }

    /**
     * Lấy số mũi đã tiêm của một người cho một vắc xin
     */
    public int getDoseCount(int personId, int vaccineId) {
        return recordDAO.getDoseCount(personId, vaccineId);
    }

    /**
     * Validate dữ liệu record
     */
    private boolean validateRecord(VaccinationRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Thông tin hồ sơ tiêm chủng không được để trống!");
        }

        if (record.getPersonId() <= 0) {
            throw new IllegalArgumentException("Vui lòng chọn người dân!");
        }

        if (record.getVaccineId() <= 0) {
            throw new IllegalArgumentException("Vui lòng chọn vắc xin!");
        }

        if (record.getDoseNumber() <= 0) {
            throw new IllegalArgumentException("Số mũi tiêm phải lớn hơn 0!");
        }

        if (record.getVaccinationDate() == null) {
            throw new IllegalArgumentException("Ngày tiêm không được để trống!");
        }

        if (record.getVaccinationDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ngày tiêm không được là ngày trong tương lai!");
        }

        if (record.getVaccinationSite() == null || record.getVaccinationSite().trim().isEmpty()) {
            throw new IllegalArgumentException("Địa điểm tiêm không được để trống!");
        }

        return true;
    }
}

