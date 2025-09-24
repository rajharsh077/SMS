package ums.services;

import java.util.List;
import org.springframework.stereotype.Service;
import ums.dao.AdminDao;
import ums.dao.StudentDao;
import ums.dao.TeacherDao;
import ums.models.Student;
import ums.models.Teacher;

@Service
public class AdminService {
    private final AdminDao adminDao;

    // We only inject the AdminDao here, as this service is just for the admin.
    public AdminService(AdminDao adminDao) {
        this.adminDao = adminDao;
    }

    // 🔹 Admin login
    public boolean login(String username, String password) {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            return false;
        }
        return adminDao.verifyLogin(username, password);
    }
}