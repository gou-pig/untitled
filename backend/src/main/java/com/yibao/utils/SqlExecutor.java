package com.yibao.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SqlExecutor {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java SqlExecutor <sql_script_path>");
            System.exit(1);
        }
        
        String sqlScriptPath = args[0];
        String url = "jdbc:mysql://localhost:3306/yibao?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
        String username = "root";
        String password = "123456";
        
        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             BufferedReader reader = new BufferedReader(new FileReader(sqlScriptPath))) {
            
            StringBuilder sqlBuffer = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sqlBuffer.append(line);
                if (line.endsWith(";")) {
                    String sql = sqlBuffer.toString();
                    stmt.executeUpdate(sql);
                    System.out.println("Executed: " + sql);
                    sqlBuffer.setLength(0);
                }
            }
            
            System.out.println("SQL script executed successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}