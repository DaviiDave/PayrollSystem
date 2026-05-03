import javax.xml.transform.Result;
import java.sql.*;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        boolean running = true;

        while(running) {
            String url = "jdbc:mysql://localhost:3307/payroll_system";
            String user = "root";
            String password = "Dave2024#";

            System.out.println();
            System.out.println("*********************************************");
            System.out.println("Cheerio...Welcome To The Company's Database:)");
            System.out.println("*********************************************");
            System.out.println();

            System.out.print("1: Search | 2: Edit Salary | 3: Display All | 4: Edit Department | 5: Edit Employment Type | 6: Edit Email | 7: Exit System |\n8: Hire Employee | 9: Fire Employee : ");
            int choice = sc.nextInt();
            sc.nextLine();

            try (Connection conn = DriverManager.getConnection(url, user, password);) {

                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee ID: ");
                        String searchId = sc.nextLine();

                        String sql = "SELECT * FROM employees WHERE id = ?";
                        PreparedStatement pstmt = conn.prepareStatement(sql);
                        //The ? in the sql gets replaced with SearchId safely
                        pstmt.setString(1, searchId);

                        ResultSet rs = pstmt.executeQuery();

                        if (rs.next()) {
                            System.out.println("--- Employee Found ---");
                            System.out.println("ID: " + rs.getString("id"));
                            System.out.println("Name: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                            System.out.println("Dept: " + rs.getString("department"));
                            System.out.println("Status: " + rs.getString("emp_type"));
                            System.out.println("Monthly Salary: $" + rs.getDouble("base_salary"));
                        } else {
                            System.out.println("No Employee Found With SearchID Of: " + searchId);
                        }
                        break;

                    case 2:
                        System.out.print("Enter Employee ID: ");
                        String updateId = sc.nextLine();
                        System.out.print("Enter new Salary: ");
                        double newSalary = sc.nextDouble();

                        String updateSql = "UPDATE employees SET base_salary = ? WHERE id = ?";
                        PreparedStatement updatePstmt = conn.prepareStatement(updateSql);
                        updatePstmt.setDouble(1, newSalary);
                        updatePstmt.setString(2, updateId);

                        int rows = updatePstmt.executeUpdate();
                        System.out.println(rows > 0 ? "Update Successful!" : "Employee not found.");
                        break;

                    case 3:
                        String allSql = "SELECT * FROM employees";
                        Statement stmt = conn.createStatement();
                        ResultSet allRs = stmt.executeQuery(allSql);

                        while (allRs.next()) {
                            System.out.println("ID: " + allRs.getString("id") + " | First Name: " + allRs.getString("first_name") + " | Last Name: " + allRs.getString("last_name") + " | Status: " + allRs.getString("emp_type") + " | Dept: " + allRs.getString("department") + " | Monthly Salary: $" + allRs.getDouble("base_salary") + " | Hours Worked: " + allRs.getInt("hours_worked") + " | E-mail: " + allRs.getString("email"));
                        }
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        String dID = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String dept = sc.nextLine();
                        System.out.println(dao.updateDepartment(dID, dept) ? "Department Updated" : "Error During Update!");
                        break;

                    case 5:
                        System.out.print("Enter ID: ");
                        String eID = sc.nextLine();

                        System.out.print("Enter New Employment Type: ");
                        String emp_type = sc.nextLine();
                        System.out.println(dao.updateEmpType(eID, emp_type) ? "Employment Type Updated" : "Error During Update!");
                        break;

                    case 6:
                        System.out.print("Enter ID: ");
                        String emID = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String email = sc.nextLine();
                        System.out.println(dao.updateEmail(emID, email) ? "Email Updated" : "Error During Update!");
                        break;
                    case 7:
                        System.out.println("Exiting System...");
                        running = false;
                        break;

                    case 8:
                        System.out.print("ID: ");
                        String id = sc.nextLine();
                        System.out.print("First Name: ");
                        String fName = sc.nextLine();
                        System.out.print("Last Name: ");
                        String lName = sc.nextLine();
                        System.out.print("Employment Type: ");
                        String type = sc.nextLine();
                        System.out.print("Department: ");
                        String deprt = sc.nextLine();
                        System.out.print("Base Salary: ");
                        double bsalary = sc.nextDouble();
                        System.out.print("Working Hours: ");
                        int hours = sc.nextInt();
                        System.out.print("Email Address: ");
                        String email_add = sc.nextLine();

                        sc.nextLine();

                        try {
                            if (dao.hireEmployee(id, fName, lName, type, deprt, bsalary, hours, email_add)) {
                                System.out.println("Employee " + fName + " hired successfully!");
                            } else {
                                System.out.println("Error: Employee could not be added.");
                            }
                        } catch (SQLException e) {
                            System.out.println("Database Error: " + e.getMessage());
                        }
                        break;

                    case 9:
                        System.out.println("\n--- Termination Process ---");
                        System.out.print("Enter Employee ID to delete: ");
                        String fireId = sc.nextLine();

                        // Confirmation (Optional but good practice!)
                        System.out.print("Are you sure you want to delete ID " + fireId + "? (yes/no): ");
                        String confirm = sc.nextLine();

                        if (confirm.equalsIgnoreCase("yes")) {
                            try {
                                // The "Hand-off" to the DAO
                                if (dao.fireEmployee(fireId)) {
                                    System.out.println("Employee removed from the system successfully.");
                                } else {
                                    System.out.println("Error: Employee ID not found.");
                                }
                            } catch (SQLException e) {
                                System.out.println("Database error during deletion!");
                                e.printStackTrace();
                            }
                        } else {
                            System.out.println("Deletion cancelled.");
                        }
                        break;


                    default:
                        System.out.println("Invalid Choice.");
                }
            } catch (SQLException e) {
                System.out.println("Error In Database!");
                e.printStackTrace();
            }
        }
        sc.close();
        }
    }
