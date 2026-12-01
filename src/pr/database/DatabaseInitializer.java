
package pr.database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void createTables() {

        String[] queries = {

            "CREATE TABLE IF NOT EXISTS donors (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT NOT NULL, " +
            "age INTEGER, " +
            "blood_group TEXT, " +
            "contact TEXT)",

            "CREATE TABLE IF NOT EXISTS donations (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "donor_id INTEGER, " +
            "blood_group TEXT, " +
            "units INTEGER, " +
            "donation_date TEXT)",

            "CREATE TABLE IF NOT EXISTS inventory (" +
            "blood_group TEXT PRIMARY KEY, " +
            "units INTEGER DEFAULT 0)",

            "CREATE TABLE IF NOT EXISTS hospital_requests (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "hospital_name TEXT, " +
            "blood_group TEXT, " +
            "units INTEGER, " +
            "request_type TEXT, " +
            "status TEXT DEFAULT 'PENDING')",

            "CREATE TABLE IF NOT EXISTS expiry_records (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "blood_group TEXT, " +
            "units INTEGER, " +
            "expiry_date TEXT)"
        };

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            for (String query : queries) {
                stmt.execute(query);
            }

            System.out.println("All database tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        createTables();
    }
}
