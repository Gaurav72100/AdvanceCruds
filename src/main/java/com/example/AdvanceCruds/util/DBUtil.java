package com.example.AdvanceCruds.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String url ="jdbc:postgresql://localhost:5433/crudadvance";
    private static final String username="postgres";
    private static  final String password="in2it@123";



    public static Connection getConnections() throws SQLException {
        return DriverManager.getConnection(url,username,password);
    }
}
