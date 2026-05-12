package com.shop.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DBConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/online_shop";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() throws SQLException {

        System.out.println("Connection created");
        return DriverManager.getConnection(URL, USER, PASSWORD);
        
    }
}
