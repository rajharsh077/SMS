package ums.dao;

import java.util.List;
import ums.models.Student;

public interface StudentDao {
    boolean create(Student s);
    String getReport(int id);
    Student findById(int id);
    List<Student> findAll();
    boolean update(Student s);
    boolean delete(int id);
    boolean verifyLogin(int id, String password);
}