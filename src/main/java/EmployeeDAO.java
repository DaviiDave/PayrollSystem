import java.sql.*;


public class EmployeeDAO {

    private final String url = "jdbc:mysql://localhost:3307/payroll_system";
    private final String user = "root";
    private final String password = "Dave2024#";

    public boolean updateDepartment(String id, String newDept) throws SQLException{

        String sql = "UPDATE employees SET department = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newDept);
            pstmt.setString(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    public boolean updateEmpType(String id, String newEmpType) throws SQLException{
        String sql = "UPDATE employees SET emp_type = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newEmpType);
            pstmt.setString(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean updateEmail(String id, String newEmail) throws SQLException{
        String sql = "UPDATE employees SET email = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newEmail);
            pstmt.setString(2, id);
            return pstmt.executeUpdate() > 0;
        }
    }
    public boolean hireEmployee(String id, String fName, String lName, String type, String deprt, double bsalary, int hours, String email_add) throws SQLException {
        // Added the VALUES part with 8 placeholders
        String sql = "INSERT INTO employees (id, first_name, last_name, emp_type, department, base_salary, hours_worked, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Use the 'emp' object to get the data
            pstmt.setString(1, id);
            pstmt.setString(2, fName);
            pstmt.setString(3, lName);
            pstmt.setString(4, type);
            pstmt.setString(5, deprt);
            pstmt.setDouble(6, bsalary);
            pstmt.setInt(7, hours); // Note the sequence number 7
            pstmt.setString(8, email_add);

            return pstmt.executeUpdate() > 0;
        }
    }
    public boolean fireEmployee(String id) throws SQLException {
        // One simple command: delete where the ID matches
        String sql = "DELETE FROM employees WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);

            // If it deleted 1 row, it returns true. If ID didn't exist, it returns false.
            return pstmt.executeUpdate() > 0;
        }
    }
    public String searchEmployeeById(String id) throws SQLException {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Return a formatted string for the GUI to display
                    return String.format("Name: %s %s | Dept: %s | Salary: $%.2f",
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("department"),
                            rs.getDouble("base_salary"));
                }
            }
        }
        return "Employee not found.";
    }
        }



