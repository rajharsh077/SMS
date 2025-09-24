package ums.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/")
    public String showHomePage() {
        return "index"; // This returns index.html
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; // This returns login.html
    }

    @GetMapping("/admin-dashboard")
    public String showAdminDashboard() {
        return "admin-dashboard"; // Serves the admin-dashboard.html page
    }

    @GetMapping("/student-dashboard")
    public String showStudentDashboard() {
        return "student-dashboard"; // Returns student-dashboard.html
    }

    @GetMapping("/teacher-dashboard")
    public String showTeacherDashboard() {
        return "teacher-dashboard"; // Serves the teacher-dashboard.html page
    }

}