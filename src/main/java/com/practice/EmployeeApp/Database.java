package com.practice.EmployeeApp;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {
    private static Database instance;
    private Connection conn;

    private Database() {
        try {
            // Keep same driver/url/credentials as previous code
            String driver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/kodnest";
            String user = "root";
            String pass = "sanju";
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static synchronized Connection getConnection() {
        if (instance == null) {
            instance = new Database();
        }
        return instance.conn;
    }
}
