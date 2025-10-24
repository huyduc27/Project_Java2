package vn.vaccination.service;

import vn.vaccination.dao.MedicalRecordDAO;
import vn.vaccination.model.MedicalRecord;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service class để xử lý business logic cho Medical Record
 */
public class MedicalRecordService {
    private final MedicalRecordDAO medicalRecordDAO;

    public MedicalRecordService() {
        this.medicalRecordDAO = new MedicalRecordDAO();
    }

    /**
     * Thêm hồ sơ bệnh án mới
     */
    public boolean addMedicalRecord(MedicalRecord record) {
        // Validate
        if (record.getPersonId() <= 0) {
            System.err.println("Person ID không hợp lệ");
            return false;
        }
        
        if (record.getDoctorId() <= 0) {
            System.err.println("Doctor ID không hợp lệ");
            return false;
        }
        
        if (record.getVisitDate() == null) {
            System.err.println("Ngày khám không được để trống");
            return false;
        }
        
        if (record.getVisitDate().isAfter(LocalDate.now())) {
            System.err.println("Ngày khám không được trong tương lai");
            return false;
        }
        
        return medicalRecordDAO.addMedicalRecord(record);
    }

    /**
     * Cập nhật hồ sơ bệnh án
     */
    public boolean updateMedicalRecord(MedicalRecord record) {
        // Validate
        if (record.getId() <= 0) {
            System.err.println("Medical Record ID không hợp lệ");
            return false;
        }
        
        if (record.getPersonId() <= 0) {
            System.err.println("Person ID không hợp lệ");
            return false;
        }
        
        if (record.getDoctorId() <= 0) {
            System.err.println("Doctor ID không hợp lệ");
            return false;
        }
        
        if (record.getVisitDate() == null) {
            System.err.println("Ngày khám không được để trống");
            return false;
        }
        
        return medicalRecordDAO.updateMedicalRecord(record);
    }

    /**
     * Xóa hồ sơ bệnh án
     */
    public boolean deleteMedicalRecord(int recordId) {
        return medicalRecordDAO.deleteMedicalRecord(recordId);
    }

    /**
     * Lấy hồ sơ bệnh án theo ID
     */
    public Optional<MedicalRecord> getMedicalRecordById(int recordId) {
        return medicalRecordDAO.getMedicalRecordById(recordId);
    }

    /**
     * Lấy hồ sơ bệnh án theo person
     */
    public List<MedicalRecord> getMedicalRecordsByPerson(int personId) {
        return medicalRecordDAO.getMedicalRecordsByPerson(personId);
    }

    /**
     * Lấy hồ sơ bệnh án theo doctor
     */
    public List<MedicalRecord> getMedicalRecordsByDoctor(int doctorId) {
        return medicalRecordDAO.getMedicalRecordsByDoctor(doctorId);
    }

    /**
     * Lấy tất cả hồ sơ bệnh án
     */
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordDAO.getAllMedicalRecords();
    }

    /**
     * Tìm kiếm hồ sơ bệnh án
     */
    public List<MedicalRecord> searchMedicalRecords(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllMedicalRecords();
        }
        return medicalRecordDAO.searchMedicalRecords(keyword);
    }
}

