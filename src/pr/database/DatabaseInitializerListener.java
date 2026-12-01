package pr.database;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DatabaseInitializerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {
        DatabaseInitializer.createTables();
        System.out.println("Lifeline database initialized successfully!");
    }
}
