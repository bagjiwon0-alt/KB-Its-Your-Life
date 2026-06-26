package edu.employeedb.test;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionTest {

    @Test
    @DisplayName("employeedb 데이터베이스에 접속한다. ")
    public void testConnection() throws SQLException, ClassNotFoundException{
        // 메모리에 mysql 클래스 올려놓기
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://127.0.0.1:3306/employeedb";
        String id = "pjw";
        String pw = "pjw";
        Connection conn = DriverManager.getConnection(url, id, pw);
        System.out.println("DB 연결 성공");
        conn.close();
    }
}
