package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class SQLdb {



        // Using H2 in-memory DB (Free, lightweight, no server setup needed)
        private static final String DB_URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";

        public static Connection getConnection() throws Exception {
            return DriverManager.getConnection(DB_URL, "sa", "");
        }

        // Helper method to execute SELECT queries and get a single String result
        public static String getSingleValue(String query, String columnName) {
            try (Connection conn = getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(query)) {
                if (rs.next()) {
                    return rs.getString(columnName);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

}
