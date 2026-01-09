package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionEst {
    private static final String URL="jdbc:mysql://localhost:3306/jdbcpractise";
    private static final String USER="root";
    private static final String PASSWORD="rootroot";
    public static Connection getConnection(){
        Connection con = null;
        try{
             con= DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return con;
    }
}
