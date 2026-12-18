package config;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        DatabaseConnection db = new DatabaseConnection();

        try (Connection connection = db.getConnection()) {

            System.out.println("MySQL Connected Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}