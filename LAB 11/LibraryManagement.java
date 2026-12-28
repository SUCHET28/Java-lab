import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {

    private static final String URL =
        "jdbc:sqlite:library.db";

    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Create database tables and insert sample books
    static void createTables() {

        String books = """
            CREATE TABLE IF NOT EXISTS books (
                id INTEGER PRIMARY KEY,
                title TEXT NOT NULL,
                available INTEGER DEFAULT 1
            )
            """;

        String loans = """
            CREATE TABLE IF NOT EXISTS loans (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                book_id INTEGER NOT NULL,
                student_name TEXT NOT NULL,
                issue_date TEXT NOT NULL,
                due_date TEXT NOT NULL,
                return_date TEXT,
                FOREIGN KEY(book_id) REFERENCES books(id)
            )
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute(books);
            stmt.execute(loans);

            // Insert sample books only if they do not exist
            stmt.executeUpdate("""
                INSERT OR IGNORE INTO books VALUES
                (101, 'Java Programming', 1),
                (102, 'Python Programming', 1),
                (103, 'Database Systems', 1)
                """);

            System.out.println("Library database ready.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Issue a book
    static void issueBook(int bookId, String student,
                          String issueDate, String dueDate) {

        String checkSql =
            "SELECT available FROM books WHERE id = ?";

        String insertSql = """
            INSERT INTO loans
            (book_id, student_name, issue_date, due_date)
            VALUES (?, ?, ?, ?)
            """;

        String updateSql =
            "UPDATE books SET available = 0 WHERE id = ?";

        try (Connection con = getConnection()) {

            con.setAutoCommit(false);

            try (
                PreparedStatement check =
                    con.prepareStatement(checkSql);
                PreparedStatement insert =
                    con.prepareStatement(insertSql);
                PreparedStatement update =
                    con.prepareStatement(updateSql)
            ) {

                check.setInt(1, bookId);

                try (ResultSet rs = check.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Book not found.");
                        con.rollback();
                        return;
                    }

                    if (rs.getInt("available") == 0) {
                        System.out.println("Book is already issued.");
                        con.rollback();
                        return;
                    }
                }

                insert.setInt(1, bookId);
                insert.setString(2, student);
                insert.setString(3, issueDate);
                insert.setString(4, dueDate);
                insert.executeUpdate();

                update.setInt(1, bookId);
                update.executeUpdate();

                con.commit();

                System.out.println("Book issued successfully.");

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Return a book
    static void returnBook(int loanId, String returnDate) {

        String findSql = """
            SELECT book_id FROM loans
            WHERE id = ? AND return_date IS NULL
            """;

        String returnSql = """
            UPDATE loans SET return_date = ?
            WHERE id = ? AND return_date IS NULL
            """;

        String availableSql = """
            UPDATE books SET available = 1
            WHERE id = ?
            """;

        try (Connection con = getConnection()) {

            con.setAutoCommit(false);

            try (
                PreparedStatement find =
                    con.prepareStatement(findSql);
                PreparedStatement updateReturn =
                    con.prepareStatement(returnSql);
                PreparedStatement updateBook =
                    con.prepareStatement(availableSql)
            ) {

                find.setInt(1, loanId);

                int bookId;

                try (ResultSet rs = find.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println(
                            "Active loan record not found."
                        );
                        con.rollback();
                        return;
                    }

                    bookId = rs.getInt("book_id");
                }

                updateReturn.setString(1, returnDate);
                updateReturn.setInt(2, loanId);
                updateReturn.executeUpdate();

                updateBook.setInt(1, bookId);
                updateBook.executeUpdate();

                con.commit();

                System.out.println("Book returned successfully.");

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display overdue loans
    static void displayOverdue() {

        String sql = """
            SELECT loans.id, books.title, loans.student_name,
                   loans.due_date
            FROM loans
            JOIN books ON loans.book_id = books.id
            WHERE loans.return_date IS NULL
              AND date(loans.due_date) < date('now')
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- OVERDUE BOOKS ---");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    "Loan ID: " + rs.getInt("id") +
                    "\nBook: " + rs.getString("title") +
                    "\nStudent: " + rs.getString("student_name") +
                    "\nDue Date: " + rs.getString("due_date") +
                    "\n---------------------"
                );
            }

            if (!found) {
                System.out.println("No overdue books.");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display all books
    static void displayBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- LIBRARY BOOKS ---");

            while (rs.next()) {

                String status =
                    rs.getInt("available") == 1
                    ? "Available" : "Issued";

                System.out.println(
                    "ID: " + rs.getInt("id") +
                    ", Title: " + rs.getString("title") +
                    ", Status: " + status
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createTables();

        while (true) {

            System.out.println("\n--- LIBRARY MANAGEMENT ---");
            System.out.println("1. Display Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Overdue Loans");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayBooks();
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String student = sc.nextLine();

                    System.out.print("Enter Issue Date (YYYY-MM-DD): ");
                    String issueDate = sc.nextLine();

                    System.out.print("Enter Due Date (YYYY-MM-DD): ");
                    String dueDate = sc.nextLine();

                    issueBook(bookId, student, issueDate, dueDate);
                    break;

                case 3:
                    System.out.print("Enter Loan ID: ");
                    int loanId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Return Date (YYYY-MM-DD): ");
                    String returnDate = sc.nextLine();

                    returnBook(loanId, returnDate);
                    break;

                case 4:
                    displayOverdue();
                    break;

                case 5:
                    System.out.println("Exiting Library System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}