import java.sql.*;
import java.util.Scanner;

public class InventoryDatabase {

    private static final String URL = "jdbc:sqlite:inventory.db";

    // Establish database connection
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Create product table
    static void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS products (
                id INTEGER PRIMARY KEY,
                name TEXT NOT NULL,
                price REAL NOT NULL,
                quantity INTEGER NOT NULL
            )
            """;

        try (Connection con = getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);
            System.out.println("Inventory table ready.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Add product
    static void addProduct(int id, String name,
                           double price, int quantity) {

        String sql = """
            INSERT INTO products(id, name, price, quantity)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, quantity);

            ps.executeUpdate();

            System.out.println("Product added successfully.");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search product
    static void searchProduct(int id) {

        String sql = "SELECT * FROM products WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\nProduct Details");
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Price: " + rs.getDouble("price"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));
                } else {
                    System.out.println("Product not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Update stock
    static void updateStock(int id, int quantity) {

        String sql =
            "UPDATE products SET quantity = ? WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Stock updated successfully.");
            else
                System.out.println("Product not found.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Delete discontinued product
    static void deleteProduct(int id) {

        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product deleted successfully.");
            else
                System.out.println("Product not found.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Display all products
    static void displayProducts() {

        String sql = "SELECT * FROM products";

        try (Connection con = getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\nID\tName\t\tPrice\tQuantity");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t\t" +
                    rs.getDouble("price") + "\t" +
                    rs.getInt("quantity")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createTable();

        while (true) {

            System.out.println("\n--- INVENTORY MANAGEMENT ---");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Display Products");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter product name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    addProduct(id, name, price, quantity);
                    break;

                case 2:
                    System.out.print("Enter product ID: ");
                    searchProduct(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter product ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter new quantity: ");
                    int newQuantity = sc.nextInt();

                    updateStock(updateId, newQuantity);
                    break;

                case 4:
                    System.out.print("Enter product ID: ");
                    deleteProduct(sc.nextInt());
                    break;

                case 5:
                    displayProducts();
                    break;

                case 6:
                    System.out.println("Exiting Inventory System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}