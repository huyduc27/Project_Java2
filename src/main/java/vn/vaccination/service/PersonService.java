package vn.vaccination.service;

import vn.vaccination.dao.PersonDAO;
import vn.vaccination.model.Person;

import java.util.List;

/**
 * Service class để xử lý business logic cho Person
 */
public class PersonService {
    private final PersonDAO personDAO;

    public PersonService() {
        this.personDAO = new PersonDAO();
    }

    /**
     * Thêm người dân mới
     */
    public boolean addPerson(Person person) {
        // Validate dữ liệu
        if (!validatePerson(person)) {
            return false;
        }

        // Kiểm tra CCCD đã tồn tại chưa
        if (personDAO.isCitizenIdExists(person.getCitizenId(), 0)) {
            throw new IllegalArgumentException("CCCD/CMND đã tồn tại trong hệ thống!");
        }

        return personDAO.insert(person);
    }

    /**
     * Cập nhật thông tin người dân
     */
    public boolean updatePerson(Person person) {
        // Validate dữ liệu
        if (!validatePerson(person)) {
            return false;
        }

        // Kiểm tra CCCD đã tồn tại chưa (trừ chính nó)
        if (personDAO.isCitizenIdExists(person.getCitizenId(), person.getId())) {
            throw new IllegalArgumentException("CCCD/CMND đã tồn tại trong hệ thống!");
        }

        return personDAO.update(person);
    }

    /**
     * Xóa người dân
     */
    public boolean deletePerson(int id) {
        return personDAO.delete(id);
    }

    /**
     * Lấy tất cả người dân
     */
    public List<Person> getAllPersons() {
        return personDAO.findAll();
    }

    /**
     * Tìm người dân theo ID
     */
    public Person getPersonById(int id) {
        return personDAO.findById(id);
    }

    /**
     * Tìm kiếm người dân
     */
    public List<Person> searchPersons(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllPersons();
        }
        return personDAO.search(keyword.trim());
    }

    /**
     * Lấy tổng số người dân
     */
    public int getTotalPersons() {
        return personDAO.getCount();
    }

    /**
     * Validate dữ liệu person
     */
    private boolean validatePerson(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("Thông tin người dân không được để trống!");
        }

        if (person.getCitizenId() == null || person.getCitizenId().trim().isEmpty()) {
            throw new IllegalArgumentException("CCCD/CMND không được để trống!");
        }

        if (person.getFullName() == null || person.getFullName().trim().isEmpty()) {
            throw new IllegalArgumentException("Họ và tên không được để trống!");
        }

        if (person.getDateOfBirth() == null) {
            throw new IllegalArgumentException("Ngày sinh không được để trống!");
        }

        if (person.getGender() == null || person.getGender().trim().isEmpty()) {
            throw new IllegalArgumentException("Giới tính không được để trống!");
        }

        return true;
    }
}

