package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/uber_db";
        String username = "root";
        String password = "art12112002"; 

        return DriverManager.getConnection(url, username, password);
        
    }

    
    
}
