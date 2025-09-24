package ums.services;

import org.springframework.stereotype.Service;

import ums.dao.AdminDao;
import ums.dao.StudentDao;
import ums.dao.TeacherDao;

@Service
public class AdminService {
    private final AdminDao adminDao;
    private final TeacherDao teacherDao;
    private final StudentDao studentDao;

    public AdminService(AdminDao adminDao, TeacherDao teacherDao, StudentDao studentDao) {
        this.adminDao = adminDao;
        this.teacherDao = teacherDao;
        this.studentDao = studentDao;
    }

    // 🔹 Admin login
    public boolean login(String username, String password) {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return adminDao.verifyLogin(username, password);
    }

    // 🔹 Update teacher salary
    public boolean updateTeacherSalary(int teacherId, double newSalary) {
        if (newSalary < 0) {
            return false;
        }
        return teacherDao.updateSalary(teacherId, newSalary);
    }
}