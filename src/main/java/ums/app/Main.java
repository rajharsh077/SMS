// package ums.app;

// import java.util.Scanner;

// import ums.dao.AdminDao;
// import ums.dao.AdminDaoJdbc;
// import ums.dao.StudentDao;
// import ums.dao.StudentDaoJdbc;
// import ums.dao.TeacherDao;
// import ums.dao.TeacherDaoJdbc;
// import ums.models.Student;
// import ums.models.Teacher;
// import ums.services.AdminService;
// import ums.services.StudentService;
// import ums.services.TeacherService;

// public class Main {
//     public static void main(String[] args) {
//         StudentDao studentDao = new StudentDaoJdbc();
//         TeacherDao teacherDao = new TeacherDaoJdbc();
//         AdminDao adminDao = new AdminDaoJdbc();
//         StudentService studentService = new StudentService(studentDao);
//         TeacherService teacherService = new TeacherService(teacherDao);
//         AdminService adminService = new AdminService(adminDao, studentDao, teacherDao);

//         Scanner sc = new Scanner(System.in);
//         System.out.println("=== Welcome to Student Management System ===");
//         boolean running = true;
//         while (running) {
//             System.out.println("\n1) Admin Login\n2) Student Login\n3) Teacher Login\n4) Exit");
//             System.out.print("Select: ");
//             int ch = safeInt(sc);
//             switch (ch) {
//                 case 1 -> adminMenu(sc, adminService, studentService, teacherService);
//                 case 2 -> studentMenu(sc, studentService);
//                 case 3 -> teacherMenu(sc, teacherService, studentService);
//                 case 4 -> running = false;
//                 default -> System.out.println("Invalid choice.");
//             }
//         }
//         System.out.println("Bye");
//     }

//     private static void adminMenu(Scanner sc, AdminService adminService,
//                                   StudentService studentService, TeacherService teacherService) {
//         System.out.print("Admin username: "); String u = sc.next();
//         System.out.print("Password: "); String p = sc.next();
//         if (!adminService.login(u, p)) { System.out.println("Login failed"); return; }

//         boolean back=false;
//         while(!back){
//             System.out.println("\n-- Admin Menu --");
//             System.out.println("1) Add Student");
//             System.out.println("2) View All Students");
//             System.out.println("3) Delete Student");
//             System.out.println("4) Add Teacher");
//             System.out.println("5) View All Teachers");
//             System.out.println("6) Delete Teacher");
//             System.out.println("7) View Student Reports");
//             System.out.println("8) View Teacher Reports");
//             System.out.println("9) View Specific Student Report");
//             System.out.println("10) View Specific Teacher Report");
//             System.out.println("11) Update Teacher Salary");
//             System.out.println("0) Logout");
//             System.out.print("Select: ");

//             int ch = safeInt(sc);
//             switch(ch){
//                 case 1 -> {
//                     System.out.print("ID: "); int id = safeInt(sc);
//                     sc.nextLine();
//                     System.out.print("Name: "); String name = sc.nextLine();
//                     System.out.print("Course: "); String course = sc.nextLine();
//                     System.out.print("Grade (double): "); double grade = safeDouble(sc);
//                     System.out.print("Password: "); String pass = sc.next();
//                     studentService.addStudent(new Student(id, name, course, grade, pass));
//                     System.out.println("Student added.");
//                 }
//                 case 2 -> studentService.listStudents()
//                         .forEach(s -> System.out.println(s));
//                 case 3 -> {
//                     System.out.print("Student ID to delete: "); int id = safeInt(sc);
//                     studentService.deleteStudent(id);
//                     System.out.println("Student deleted.");
//                 }
//                 case 4 -> {
//                     System.out.print("ID: "); int id = safeInt(sc);
//                     sc.nextLine();
//                     System.out.print("Name: "); String name = sc.nextLine();
//                     System.out.print("Subject: "); String subject = sc.nextLine();
//                     System.out.print("Salary (double): "); double salary = safeDouble(sc);
//                     System.out.print("Password: "); String pass = sc.next();
//                     teacherService.addTeacher(new Teacher(id, name, subject, salary, pass));
//                     System.out.println("Teacher added.");
//                 }
//                 case 5 -> teacherService.listTeachers()
//                         .forEach(t -> System.out.println(t));
//                 case 6 -> {
//                     System.out.print("Teacher ID to delete: "); int id = safeInt(sc);
//                     teacherService.deleteTeacher(id);
//                     // System.out.println("Teacher deleted.");
//                 }
//                 case 7 -> studentService.listStudents()
//                         .forEach(s -> System.out.println("Report => " + s));
//                 case 8 -> teacherService.listTeachers()
//                         .forEach(t -> System.out.println("Report => " + t));
//                 case 9 -> {
//                     System.out.print("Student ID: "); int id = safeInt(sc);
//                     Student s = studentService.getStudent(id);
//                     System.out.println(s != null ? s : "Not found");
//                 }
//                 case 10 -> {
//                     System.out.print("Teacher ID: "); int id = safeInt(sc);
//                     Teacher t = teacherService.getTeacher(id);
//                     System.out.println(t != null ? t : "Not found");
//                 }
//                 case 11 -> {
//                     System.out.print("Teacher ID: "); int id = safeInt(sc);
//                     System.out.print("New Salary: "); double sal = safeDouble(sc);
//                     teacherService.updateSalary(id, sal);
//                 }
//                 case 0 -> back = true;
//                 default -> System.out.println("Invalid.");
//             }
//         }
//     }

//     private static void studentMenu(Scanner sc, StudentService studentService){
//     System.out.print("Student ID: "); 
//     int id = safeInt(sc);
//     System.out.print("Password: "); 
//     String p = sc.next();
    
//     if(!studentService.login(id, p)){ 
//         System.out.println("Login failed"); 
//         return; 
//     }
    
//     Student s = studentService.getStudent(id);
//     boolean back = false;
    
//     while(!back){
//         System.out.println("\n--- Student Menu ---");
//         System.out.println("1. View My Details");
//         System.out.println("2. View My Marks");
//         System.out.println("0. Logout");
//         System.out.print("Select: ");
        
//         int ch = safeInt(sc);
//         switch(ch){
//             case 1 -> {
//                 System.out.println("ID: " + s.getId());
//                 System.out.println("Name: " + s.getName());
//                 System.out.println("Course: " + s.getCourse());
//             }
//             case 2 -> {
//                 System.out.println("Your Marks/Grade: " + s.getGrade());
//             }
//             case 0 -> back = true;
//             default -> System.out.println("Invalid choice.");
//         }
//     }
// }


//    private static void teacherMenu(Scanner sc, TeacherService teacherService, StudentService studentService){
//     System.out.print("Teacher ID: "); int id = safeInt(sc);
//     System.out.print("Password: "); String p = sc.next();
//     if(!teacherService.login(id,p)){ System.out.println("Login failed"); return; }
//     Teacher t = teacherService.getTeacher(id);

//     boolean back = false;
//     while(!back){
//         System.out.println("\n-- Teacher Menu --");
//         System.out.println("1) View My Details");
//         System.out.println("2) Set Marks for Student");
//         System.out.println("3) View Student Report");
//         System.out.println("0) Logout");
//         System.out.print("Select: ");

//         int ch = safeInt(sc);
//         switch(ch){
//             case 1 -> {
//                 System.out.println("ID: " + t.getId());
//                 System.out.println("Name: " + t.getName());
//                 System.out.println("Subject: " + t.getSubject());
//                 System.out.println("Salary: " + t.getSalary());
//             }
//             case 2 -> {
//                 System.out.print("Student ID: "); int sid = safeInt(sc);
//                 Student s = studentService.getStudent(sid);
//                 if(s == null){
//                     System.out.println("Student not found!");
//                 } else {
//                     System.out.print("Enter new marks/grade: "); double g = safeDouble(sc);
//                     s.setGrade(g);
//                     studentService.updateStudent(s);
//                     System.out.println("Marks updated for student " + s.getName());
//                 }
//             }
//             case 3 -> {
//                 System.out.print("Student ID: "); int sid = safeInt(sc);
//                 Student s = studentService.getStudent(sid);
//                 if(s == null) {
//                     System.out.println("Student not found!");
//                 } else {
//                     System.out.println("Report => " + s);
//                 }
//             }
//             case 0 -> back = true;
//             default -> System.out.println("Invalid.");
//         }
//     }
// }


//     private static int safeInt(Scanner sc){
//         while(!sc.hasNextInt()){ System.out.print("Enter number: "); sc.next(); }
//         return sc.nextInt();
//     }
//     private static double safeDouble(Scanner sc){
//         while(!sc.hasNextDouble()){ System.out.print("Enter decimal: "); sc.next(); }
//         return sc.nextDouble();
//     }
// }
