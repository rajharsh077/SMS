package ums.services;

import java.util.List;
import org.springframework.stereotype.Service;
import ums.dao.StudentDao;
import ums.models.Student;

@Service
public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public boolean addStudent(Student s) {
        if (s == null || s.getId() <= 0 || s.getName() == null || s.getName().isEmpty()) {
            return false;
        }
        return studentDao.create(s);
    }

    public Student getStudent(int id) {
        if (id <= 0) {
            return null;
        }
        return studentDao.findById(id);
    }

    public List<Student> listStudents() {
        return studentDao.findAll();
    }

    public boolean updateStudent(Student s) {
        if (s == null || s.getId() <= 0) {
            return false;
        }
        return studentDao.update(s);
    }

    public boolean deleteStudent(int id) {
        if (id <= 0) {
            return false;
        }
        return studentDao.delete(id);
    }

    public boolean login(int id, String password) {
        if (id <= 0 || password == null || password.isEmpty()) {
            return false;
        }
        return studentDao.verifyLogin(id, password);
    }

    public String getReport(int id) {
        return studentDao.getReport(id);
    }
}