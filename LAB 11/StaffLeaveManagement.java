import java.sql.*;
import java.util.Scanner;

public class StaffLeaveManagement {

    private static final String URL =
        "jdbc:sqlite:staff_leave.db";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Create leave request table
    static void createTable() {

        String sql = """
            CREATE TABLE IF NOT EXISTS leave_requests (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                employee_id INTEGER NOT NULL,
                employee_name TEXT NOT NULL,
                start_date TEXT NOT NULL,
                end_date TEXT NOT NULL,
                reason TEXT NOT NULL,
                status TEXT DEFAULT 'PENDING'
            )
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);
            System.out.println("Leave database ready.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Add leave request
    static void addLeave(int empId, String name,
                         String start, String end, String reason) {

        String sql = """
            INSERT INTO leave_requests
            (employee_id, employee_name, start_date,
             end_date, reason, status)
            VALUES (?, ?, ?, ?, ?, 'PENDING')
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, name);
            ps.setString(3, start);
            ps.setString(4, end);
            ps.setString(5, reason);

            ps.executeUpdate();

            System.out.println("Leave request submitted.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Update approval status
    static void updateStatus(int requestId, String status) {

        String sql = """
            UPDATE leave_requests
            SET status = ?
            WHERE id = ?
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.toUpperCase());
            ps.setInt(2, requestId);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Leave status updated.");
            else
                System.out.println("Request not found.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display pending leave requests
    static void displayPending() {

        String sql = """
            SELECT * FROM leave_requests
            WHERE status = 'PENDING'
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- PENDING LEAVE REQUESTS ---");

            while (rs.next()) {
                System.out.println(
                    "Request ID: " + rs.getInt("id") +
                    "\nEmployee: " + rs.getString("employee_name") +
                    "\nEmployee ID: " + rs.getInt("employee_id") +
                    "\nFrom: " + rs.getString("start_date") +
                    "\nTo: " + rs.getString("end_date") +
                    "\nReason: " + rs.getString("reason") +
                    "\nStatus: " + rs.getString("status") +
                    "\n-------------------------"
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display leave history of an employee
    static void displayHistory(int empId) {

        String sql = """
            SELECT * FROM leave_requests
            WHERE employee_id = ?
            ORDER BY id DESC
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- EMPLOYEE LEAVE HISTORY ---");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println(
                        "Request ID: " + rs.getInt("id") +
                        "\nEmployee: " + rs.getString("employee_name") +
                        "\nFrom: " + rs.getString("start_date") +
                        "\nTo: " + rs.getString("end_date") +
                        "\nReason: " + rs.getString("reason") +
                        "\nStatus: " + rs.getString("status") +
                        "\n-------------------------"
                    );
                }

                if (!found) {
                    System.out.println("No leave history found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createTable();

        while (true) {

            System.out.println("\n--- STAFF LEAVE MANAGEMENT ---");
            System.out.println("1. Add Leave Request");
            System.out.println("2. Update Approval Status");
            System.out.println("3. View Pending Requests");
            System.out.println("4. View Employee Leave History");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Employee ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Start Date (YYYY-MM-DD): ");
                    String start = sc.nextLine();

                    System.out.print("End Date (YYYY-MM-DD): ");
                    String end = sc.nextLine();

                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    addLeave(empId, name, start, end, reason);
                    break;

                case 2:
                    System.out.print("Enter Request ID: ");
                    int requestId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter status (APPROVED/REJECTED): ");
                    String status = sc.nextLine();

                    if (status.equalsIgnoreCase("APPROVED") ||
                        status.equalsIgnoreCase("REJECTED")) {
                        updateStatus(requestId, status);
                    } else {
                        System.out.println("Invalid status.");
                    }
                    break;

                case 3:
                    displayPending();
                    break;

                case 4:
                    System.out.print("Enter Employee ID: ");
                    displayHistory(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Exiting Leave Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}