package ums.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ums.dto.LoginRequest;
import ums.models.Student;
import ums.models.Teacher;
import ums.services.AdminService;
import ums.services.StudentService;
import ums.services.TeacherService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final StudentService studentService;
    private final TeacherService teacherService;

    public AdminController(AdminService adminService, StudentService studentService, TeacherService teacherService) {
        this.adminService = adminService;
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    // 🔹 Admin Login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        if (adminService.login(loginRequest.getUsername(), loginRequest.getPassword())) {
            return ResponseEntity.ok("Login successful");
        }
        return ResponseEntity.status(401).body("Invalid username or password.");
    }

    // 🔹 Student Operations
    @GetMapping("/students")
    public ResponseEntity<List<Student>> listStudents() {
        return ResponseEntity.ok(studentService.listStudents());
    }

    @PostMapping("/students")
    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        if (studentService.getStudent(student.getId()) != null) {
            return ResponseEntity.status(409).body("Student with ID " + student.getId() + " already exists.");
        }
        if (studentService.addStudent(student)) {
            return ResponseEntity.ok("Student added successfully.");
        }
        return ResponseEntity.status(500).body("An internal error occurred while adding student.");
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        if (studentService.deleteStudent(id)) {
            return ResponseEntity.ok("Student deleted successfully.");
        }
        return ResponseEntity.status(404).body("Student with ID " + id + " does not exist.");
    }

    @GetMapping("/students/report/{id}")
    public ResponseEntity<String> getStudentReport(@PathVariable int id) {
        String report = studentService.getReport(id);
        if (report.contains("not found")) {
            return ResponseEntity.status(404).body(report);
        }
        return ResponseEntity.ok(report);
    }

    // 🔹 Teacher Operations
    @GetMapping("/teachers")
    public ResponseEntity<List<Teacher>> listTeachers() {
        return ResponseEntity.ok(teacherService.listTeachers());
    }

    @PostMapping("/teachers")
    public ResponseEntity<String> addTeacher(@RequestBody Teacher teacher) {
        if (teacherService.getTeacher(teacher.getId()) != null) {
            return ResponseEntity.status(409).body("Teacher with ID " + teacher.getId() + " already exists.");
        }
        if (teacherService.addTeacher(teacher)) {
            return ResponseEntity.ok("Teacher added successfully.");
        }
        return ResponseEntity.status(500).body("An internal error occurred while adding teacher.");
    }

    @DeleteMapping("/teachers/{id}")
    public ResponseEntity<String> deleteTeacher(@PathVariable int id) {
        if (teacherService.deleteTeacher(id)) {
            return ResponseEntity.ok("Teacher deleted successfully.");
        }
        return ResponseEntity.status(404).body("Teacher with ID " + id + " does not exist.");
    }

    @GetMapping("/teachers/report/{id}")
    public ResponseEntity<String> getTeacherReport(@PathVariable int id) {
        String report = teacherService.getReport(id);
        if (report.contains("not found")) {
            return ResponseEntity.status(404).body(report);
        }
        return ResponseEntity.ok(report);
    }

    // 🔹 Update a teacher's salary
    @PutMapping("/teachers/salary/{id}")
    public ResponseEntity<String> updateTeacherSalary(@PathVariable int id, @RequestParam double salary) {
        boolean updated = teacherService.updateSalary(id, salary);
        if (updated) {
            return ResponseEntity.ok("Salary updated successfully.");
        }
        return ResponseEntity.status(404).body("Could not update salary. Teacher may not exist or data is invalid.");
    }
}