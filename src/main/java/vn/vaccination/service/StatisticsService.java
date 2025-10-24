package vn.vaccination.service;

import vn.vaccination.dao.AppointmentDAO;
import vn.vaccination.dao.PersonDAO;
import vn.vaccination.dao.VaccinationRecordDAO;
import vn.vaccination.dao.VaccineDAO;

import java.util.HashMap;
import java.util.Map;

/**
 * Service class để xử lý thống kê
 */
public class StatisticsService {
    private final PersonDAO personDAO;
    private final VaccineDAO vaccineDAO;
    private final VaccinationRecordDAO recordDAO;
    private final AppointmentDAO appointmentDAO;

    public StatisticsService() {
        this.personDAO = new PersonDAO();
        this.vaccineDAO = new VaccineDAO();
        this.recordDAO = new VaccinationRecordDAO();
        this.appointmentDAO = new AppointmentDAO();
    }

    /**
     * Lấy thống kê tổng quan
     */
    public Map<String, Integer> getOverviewStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        
        stats.put("totalPersons", personDAO.getCount());
        stats.put("totalVaccines", vaccineDAO.getCount());
        stats.put("totalRecords", recordDAO.getCount());
        stats.put("totalAppointments", appointmentDAO.getCount());
        stats.put("scheduledAppointments", appointmentDAO.getCountByStatus("SCHEDULED"));
        stats.put("completedAppointments", appointmentDAO.getCountByStatus("COMPLETED"));
        stats.put("cancelledAppointments", appointmentDAO.getCountByStatus("CANCELLED"));
        
        return stats;
    }

    /**
     * Lấy thống kê theo trạng thái lịch hẹn
     */
    public Map<String, Integer> getAppointmentStatusStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        
        stats.put("SCHEDULED", appointmentDAO.getCountByStatus("SCHEDULED"));
        stats.put("COMPLETED", appointmentDAO.getCountByStatus("COMPLETED"));
        stats.put("CANCELLED", appointmentDAO.getCountByStatus("CANCELLED"));
        stats.put("NO_SHOW", appointmentDAO.getCountByStatus("NO_SHOW"));
        
        return stats;
    }
}

