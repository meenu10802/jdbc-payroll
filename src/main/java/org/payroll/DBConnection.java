package org.payroll;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static final String URL = "jdbc:mysql://localhost:3306/payroll_service";
    static final String USER = "root";
    static final String PASSWORD = "password"; // change your password

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
