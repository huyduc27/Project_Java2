package vn.vaccination.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Model class đại diện cho hồ sơ tiêm chủng
 */
public class VaccinationRecord {
    private int id;
    private int personId;
    private int vaccineId;
    private int doseNumber; // Mũi thứ mấy
    private LocalDate vaccinationDate;
    private String vaccinationSite; // Địa điểm tiêm
    private String vaccinator; // Người tiêm
    private String lotNumber; // Số lô vắc xin
    private LocalDate expiryDate; // Hạn sử dụng
    private String sideEffects; // Tác dụng phụ
    private LocalDate nextDoseDate; // Ngày hẹn mũi tiếp theo
    private String notes; // Ghi chú
    private LocalDateTime createdAt;
    
    // Thông tin bổ sung từ join
    private String personName;
    private String vaccineName;

    public VaccinationRecord() {
    }

    public VaccinationRecord(int id, int personId, int vaccineId, int doseNumber,
                             LocalDate vaccinationDate, String vaccinationSite, 
                             String vaccinator, String lotNumber, LocalDate expiryDate,
                             String sideEffects, LocalDate nextDoseDate, String notes,
                             LocalDateTime createdAt) {
        this.id = id;
        this.personId = personId;
        this.vaccineId = vaccineId;
        this.doseNumber = doseNumber;
        this.vaccinationDate = vaccinationDate;
        this.vaccinationSite = vaccinationSite;
        this.vaccinator = vaccinator;
        this.lotNumber = lotNumber;
        this.expiryDate = expiryDate;
        this.sideEffects = sideEffects;
        this.nextDoseDate = nextDoseDate;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public int getVaccineId() {
        return vaccineId;
    }

    public void setVaccineId(int vaccineId) {
        this.vaccineId = vaccineId;
    }

    public int getDoseNumber() {
        return doseNumber;
    }

    public void setDoseNumber(int doseNumber) {
        this.doseNumber = doseNumber;
    }

    public LocalDate getVaccinationDate() {
        return vaccinationDate;
    }

    public void setVaccinationDate(LocalDate vaccinationDate) {
        this.vaccinationDate = vaccinationDate;
    }

    public String getVaccinationSite() {
        return vaccinationSite;
    }

    public void setVaccinationSite(String vaccinationSite) {
        this.vaccinationSite = vaccinationSite;
    }

    public String getVaccinator() {
        return vaccinator;
    }

    public void setVaccinator(String vaccinator) {
        this.vaccinator = vaccinator;
    }

    public String getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(String lotNumber) {
        this.lotNumber = lotNumber;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getSideEffects() {
        return sideEffects;
    }

    public void setSideEffects(String sideEffects) {
        this.sideEffects = sideEffects;
    }

    public LocalDate getNextDoseDate() {
        return nextDoseDate;
    }

    public void setNextDoseDate(LocalDate nextDoseDate) {
        this.nextDoseDate = nextDoseDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    @Override
    public String toString() {
        return "VaccinationRecord{" +
                "id=" + id +
                ", personId=" + personId +
                ", vaccineId=" + vaccineId +
                ", doseNumber=" + doseNumber +
                ", vaccinationDate=" + vaccinationDate +
                '}';
    }
}

