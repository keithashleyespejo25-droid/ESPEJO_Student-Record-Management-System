package com.example.studentmgmt;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connect() {
        try {
            // Note: Update these credentials for your local environment
            return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/studentdb",
                "postgres",
                "ashley25"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
