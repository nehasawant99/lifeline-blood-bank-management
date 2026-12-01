package pr.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.nio.file.Files;
import java.nio.file.Path;

public class DBConnection {

    private static final String DB_FOLDER =
            System.getProperty("user.home") + "/lifeline-data";

    private static final String DB_PATH =
            DB_FOLDER + "/lifeline.db";

    private static final String URL = "jdbc:sqlite:" + DB_PATH;

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            Files.createDirectories(Path.of(DB_FOLDER));
            return DriverManager.getConnection(URL);

        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
