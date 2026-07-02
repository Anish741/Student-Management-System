import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {
    // Database connection credentials
    private static final String URL = "jdbc:mysql://localhost:3000/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password"; // Change to your local MySQL password

    private static Scanner scanner = new Scanner(System.in);

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM    ");
            System.out.println("=================================");
            System.out.println("1. Register New Student (Create)");
            System.out.println("2. Display Student Directory (Read)");
            System.out.println("3. Update Student Profile (Update)");
            System.out.println("4. Remove Student Record (Delete)");
            System.out.println("5. Exit Application");
            System.out.print("\nSelect an action (1-5): ");

            String choice = scanner.nextLine().strip();

            switch (choice) {
                case "1": addStudent(); break;
                case "2": viewStudents(); break;
                case "3": updateStudent(); break;
                case "4": deleteStudent(); break;
                case "5": 
                    System.out.println("Exiting System Registry portal. Goodbye!");
                    System.exit(0);
                default: 
                    System.out.println("❌ Error: Invalid menu selection. Choose 1-5.");
            }
        }
    }

    // 1. CREATE MODULE
    private static void addStudent() {
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine().strip();
        System.out.print("Enter Email Address: ");
        String email = scanner.nextLine().strip();
        System.out.print("Enter Enrolled Course: ");
        String course = scanner.nextLine().strip();

        // Basic Required Field Input Validation Vector
        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            System.out.println("❌ Validation Error: All fields are explicitly required.");
            return;
        }

        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, course);
            
            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("✅ Success: Student profile registered successfully!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database Error: Could not save profile. Email might be a duplicate.");
        }
    }

    // 2. READ MODULE
    private static void viewStudents() {
        String sql = "SELECT s.student_id, s.name, s.email, s.course, r.subject, r.grade " +
                     "FROM students s LEFT JOIN academic_records r ON s.student_id = r.student_id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- ENROLLED STUDENT DIRECTORY ---");
            System.out.printf("%-5s | %-20s | %-25s | %-20s | %-15s | %-5s\n", 
                    "ID", "Name", "Email", "Course", "Subject", "Grade");
            System.out.println("-".repeat(100));

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                String subject = rs.getString("subject") != null ? rs.getString("subject") : "N/A";
                String grade = rs.getString("grade") != null ? rs.getString("grade") : "N/A";

                System.out.printf("%-5d | %-20s | %-25s | %-20s | %-15s | %-5s\n",
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course"),
                        subject,
                        grade);
            }
            if (!hasData) {
                System.out.println("No active student records found in database database.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Database Error: Failed to execute search query lookup.");
        }
    }

    // 3. UPDATE MODULE
    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String idInput = scanner.nextLine().strip();
        
        try {
            int studentId = Integer.parseInt(idInput);
            System.out.print("Enter New Enrolled Course: ");
            String newCourse = scanner.nextLine().strip();

            if (newCourse.isEmpty()) {
                System.out.println("❌ Validation Error: Course updates cannot be left empty.");
                return;
            }

            String sql = "UPDATE students SET course = ? WHERE student_id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setString(1, newCourse);
                pstmt.setInt(2, studentId);
                
                int rowsUpdated = pstmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("✅ Success: Student academic profile updated cleanly!");
                } else {
                    System.out.println("❌ Error: Student ID not found in system.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Validation Error: Student ID must be a numeric value.");
        } catch (SQLException e) {
            System.out.println("❌ Database Error: Failed to alter record updates.");
        }
    }

    // 4. DELETE MODULE
    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete from registry: ");
        String idInput = scanner.nextLine().strip();

        try {
            int studentId = Integer.parseInt(idInput);
            String sql = "DELETE FROM students WHERE student_id = ?";

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setInt(1, studentId);
                int rowsDeleted = pstmt.executeUpdate();
                
                if (rowsDeleted > 0) {
                    System.out.println("✅ Success: Student and associated grade parameters safely unlinked.");
                } else {
                    System.out.println("❌ Error: Record match not found for specified ID.");
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Validation Error: Student ID parameter must be numeric.");
        } catch (SQLException e) {
            System.out.println("❌ Database Error: Operation failed to clear system row data.");
        }
    }
}