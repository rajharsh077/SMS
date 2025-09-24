package ums.services;

import java.util.List;
import org.springframework.stereotype.Service;
import ums.dao.TeacherDao;
import ums.models.Teacher;

@Service
public class TeacherService {
    private final TeacherDao teacherDao;

    public TeacherService(TeacherDao teacherDao) {
        this.teacherDao = teacherDao;
    }

    public boolean addTeacher(Teacher t) {
        if (t == null || t.getId() <= 0 || t.getName() == null || t.getName().isEmpty()) {
            return false;
        }
        return teacherDao.create(t);
    }

    public Teacher getTeacher(int id) {
        if (id <= 0) {
            return null;
        }
        return teacherDao.findById(id);
    }

    public List<Teacher> listTeachers() {
        return teacherDao.findAll();
    }

    public boolean updateTeacher(Teacher t) {
        if (t == null || t.getId() <= 0) {
            return false;
        }
        return teacherDao.update(t);
    }

    public boolean deleteTeacher(int id) {
        if (id <= 0) {
            return false;
        }
        return teacherDao.delete(id);
    }

    public boolean login(int id, String password) {
        if (id <= 0 || password == null || password.isEmpty()) {
            return false;
        }
        return teacherDao.verifyLogin(id, password);
    }

    public boolean updateSalary(int id, double salary) {
        if (id <= 0 || salary <= 0) {
            return false;
        }
        // Check if the teacher exists before attempting the update
        if (teacherDao.findById(id) == null) {
            return false;
        }
        return teacherDao.updateSalary(id, salary);
    }


    public String getReport(int id) {
        return teacherDao.getReport(id);
    }
}