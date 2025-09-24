package ums.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ums.dto.LoginRequest;
import ums.models.Student;
import ums.services.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    // We inject StudentService via the constructor.
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 🔹 Endpoint for Student Login
    // This method handles a POST request to the /api/student/login URL.
    // It expects a JSON body with 'id' and 'password'.
    // 🔹 Endpoint for Student Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        if (studentService.login(loginRequest.getId(), loginRequest.getPassword())) {
            Student student = studentService.getStudent(loginRequest.getId());
            return ResponseEntity.ok(student); // Returns the Student object as JSON
        }
        return ResponseEntity.status(401).body("Login failed. Invalid ID or password.");
    }
    // 🔹 Endpoint to View My Details
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentDetails(@PathVariable int id) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.status(404).body(null);
    }

    // 🔹 Endpoint to View My Marks
    @GetMapping("/{id}/marks")
    public ResponseEntity<Double> getStudentMarks(@PathVariable int id) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            return ResponseEntity.ok(student.getGrade());
        }
        return ResponseEntity.status(404).body(null);
    }
}