package ums.dao;

import java.util.List;
import ums.models.Teacher;

public interface TeacherDao {
    boolean create(Teacher teacher);
    String getReport(int id);
    Teacher findById(int id);
    List<Teacher> findAll();
    boolean update(Teacher teacher);
    boolean delete(int id);
    boolean verifyLogin(int id, String password);
    boolean updateSalary(int id, double salary);
}