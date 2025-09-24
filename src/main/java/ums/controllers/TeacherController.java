package ums.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ums.models.Student;
import ums.models.Teacher;
import ums.services.StudentService;
import ums.services.TeacherService;
import ums.dto.LoginRequest; // Assuming you have created this DTO

import java.util.List;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;
    private final StudentService studentService;

    // We inject both TeacherService and StudentService via the constructor.
    public TeacherController(TeacherService teacherService, StudentService studentService) {
        this.teacherService = teacherService;
        this.studentService = studentService;
    }

    // 🔹 Endpoint for Teacher Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (teacherService.login(loginRequest.getId(), loginRequest.getPassword())) {
            Teacher teacher = teacherService.getTeacher(loginRequest.getId());
            return ResponseEntity.ok(teacher); // Return the teacher object
        }
        return ResponseEntity.status(401).body("Login failed. Invalid ID or password.");
    }

    // 🔹 Endpoint to View My Details
    @GetMapping("/{id}")
    public ResponseEntity<Teacher> getTeacherDetails(@PathVariable int id) {
        Teacher teacher = teacherService.getTeacher(id);
        if (teacher != null) {
            return ResponseEntity.ok(teacher);
        }
        return ResponseEntity.status(404).body(null);
    }

    // 🔹 Endpoint to View a Student Report
    // In your TeacherController.java

    // 🔹 Endpoint to View a Student Report
    @GetMapping("/student/report/{id}")
    public ResponseEntity<?> getStudentReport(@PathVariable int id) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            // Here, we create a formatted string with only the details the teacher needs.
            String report = String.format("Student Report\nID: %d\nName: %s\nCourse: %s\nGrade: %.2f",
                    student.getId(), student.getName(), student.getCourse(), student.getGrade());
            return ResponseEntity.ok(report);
        }
        return ResponseEntity.status(404).body("Student not found.");
    }
    // 🔹 Endpoint to Set Marks for a Student
    @PutMapping("/student/{id}/marks")
    public ResponseEntity<String> setStudentMarks(@PathVariable int id, @RequestParam double grade) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            student.setGrade(grade);
            studentService.updateStudent(student);
            return ResponseEntity.ok("Marks updated successfully for student " + student.getName());
        }
        return ResponseEntity.status(404).body("Student not found. Marks cannot be updated.");
    }
}
