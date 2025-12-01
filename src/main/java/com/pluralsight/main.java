package com.pluralsight;

import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = "root";
        String password = "Msleeann1!";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            String query = "SELECT ProductName FROM products";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            ResultSet results = preparedStatement.executeQuery();

            while (results.next()) {
                String productName = results.getString("ProductName");
                System.out.println(productName);
            }
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}





