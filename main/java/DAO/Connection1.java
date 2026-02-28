package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection1 {

    public static Connection connectionDB() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_test?user=root&password=12345678"
                
            );
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}