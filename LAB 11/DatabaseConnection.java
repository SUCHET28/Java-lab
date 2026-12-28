import java.sql.*;

public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:example.db";

    public static Connection getConnection() throws SQLException {

        Connection con = DriverManager.getConnection(URL);

        Statement st = con.createStatement();

        st.executeUpdate(
            "CREATE TABLE IF NOT EXISTS people (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT NOT NULL, " +
            "age INTEGER NOT NULL)"
        );

        st.close();

        return con;
    }
}