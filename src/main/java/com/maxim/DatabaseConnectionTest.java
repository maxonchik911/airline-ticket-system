package com.maxim;

import com.maxim.util.DatabaseManager;
import java.sql.Connection;

public class DatabaseConnectionTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseManager.getConnection()) {
            System.out.println("Connection successful!");
        } catch (Exception e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}