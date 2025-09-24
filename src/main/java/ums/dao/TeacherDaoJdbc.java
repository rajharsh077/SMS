package ums.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ums.models.Teacher;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TeacherDaoJdbc implements TeacherDao {

    @Autowired
    private DataSource dataSource;

    @Override
    public boolean create(Teacher teacher) {
        String sql = "INSERT INTO teachers (id, name, subject, salary, password) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, teacher.getId());
            pstmt.setString(2, teacher.getName());
            pstmt.setString(3, teacher.getSubject());
            pstmt.setDouble(4, teacher.getSalary());
            pstmt.setString(5, teacher.getPassword());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error creating teacher: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Teacher findById(int id) {
        String sql = "SELECT * FROM teachers WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Teacher(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("subject"),
                        rs.getDouble("salary"),
                        rs.getString("password")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error finding teacher by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Teacher> findAll() {
        String sql = "SELECT * FROM teachers";
        List<Teacher> teachers = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                teachers.add(new Teacher(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("subject"),
                        rs.getDouble("salary"),
                        rs.getString("password")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error listing teachers: " + e.getMessage());
        }
        return teachers;
    }

    @Override
    public boolean update(Teacher teacher) {
        String sql = "UPDATE teachers SET name = ?, subject = ?, salary = ?, password = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, teacher.getName());
            pstmt.setString(2, teacher.getSubject());
            pstmt.setDouble(3, teacher.getSalary());
            pstmt.setString(4, teacher.getPassword());
            pstmt.setInt(5, teacher.getId());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error updating teacher: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM teachers WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting teacher: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean verifyLogin(int id, String password) {
        String sql = "SELECT * FROM teachers WHERE id = ? AND password = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.err.println("Error verifying teacher login: " + e.getMessage());
            return false;
        }
    }

    @Override
    public String getReport(int id) {
        Teacher t = findById(id);
        if (t != null) {
            return "Teacher Report: ID=" + t.getId() + ", Name=" + t.getName() + ", Subject=" + t.getSubject() + ", Salary=" + t.getSalary();
        }
        return "Teacher not found.";
    }

    @Override
    public boolean updateSalary(int id, double salary) {
        String sql = "UPDATE teachers SET salary = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, salary);
            pstmt.setInt(2, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0; // Return true if at least one row was affected

        } catch (SQLException e) {
            System.err.println("Error updating salary: " + e.getMessage());
            return false; // Return false on error
        }
    }

}