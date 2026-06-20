import java.sql.*;
import java.util.*;

public class StudentManagement {
    public static void main(String args[]) throws SQLException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Connection Established.");
        StudentDAO studentDao = new StudentDAO();
        
        while (true) {
            System.out.println("\n--- Enter your Choice ---");
            System.out.println("1 - Add Student");
            System.out.println("2 - View All Students");
            System.out.println("3 - Search Student By ID");
            System.out.println("4 - Search Student By Name");
            System.out.println("5 - Update Student CGPA");
            System.out.println("6 - Delete Student");
            System.out.println("7 - View Top 5 Students");    
            System.out.println("8 - Generate Branch Report"); 
            System.out.println("9 - Exit");                   
            
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // CRITICAL FIX: Clears the leftover Enter key buffer right away
            
            switch (choice) {
                case 1: 
                    System.out.println("\n--- Enter Student Details ---");
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // Clear buffer after integer input
                    
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    
                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();
                    sc.nextLine(); // Clear buffer after integer input
                    
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine(); // Clear buffer after double input
                    
                    // Create object and save to database via DAO
                    Student st = new Student(id, name, branch, year, email, cgpa);
                    studentDao.addStudent(st);
                    break;

                case 2:
                    studentDao.viewStudent();
                    break;
                    
                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();
                    sc.nextLine(); // Clear buffer
                    studentDao.searchStudentByID(searchId);
                    break;
                    
                case 4:
                    System.out.print("Enter Student Name to search: ");
                    String searchName = sc.nextLine();
                    studentDao.searchStudentByName(searchName);
                    break;
                    
                case 5:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = sc.nextInt();
                    System.out.print("Enter New CGPA: ");
                    double newCGPA = sc.nextDouble();
                    sc.nextLine(); // Clear buffer
                    studentDao.updateStudent(updateId, newCGPA);
                    break;
                    
                case 6:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine(); // Clear buffer
                    studentDao.DeleteStudent(deleteId);
                    break;
                    
                case 7:
                    studentDao.viewTop5Students(); // Simple call to top 5 method
                    break;
                    
                case 8:
                    studentDao.generateBranchReport(); // Simple call to report method
                    break;
                    
                case 9:
                    System.out.println("Exiting Application. Goodbye!");
                    sc.close();
                    System.exit(0);
                    break;
                    
                default: 
                    System.out.println("Invalid choice. Enter a valid number between 1 and 9.");
                    break;
            }
        }
    }
}
