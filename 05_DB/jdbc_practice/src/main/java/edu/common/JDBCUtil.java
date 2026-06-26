package edu.common;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtil {
    // 수업 JDBCUtil 참고하여 작성
    static Connection conn = null;
    static {
        try {
            // Properties 객체 생성
            Properties properties = new Properties();
            // 지금 실행 중인 JDBCUtil 파일의 실제 컴퓨터 내 위치(경로)를 기반으로 탐색을 시작해줘
            //내 클래스 신분증(JDBCUtil.class)을 기준으로 빌드된 프로젝트 내부(src/main/resources)를 뒤져서 지정한 파일의 내용을 쏙 빼내어 자바 스트림(데이터 통로)으로 넘겨줍니다.
            properties.load(JDBCUtil.class.getResourceAsStream("/application.properties"));
            String driver = properties.getProperty("driver");
            String url = properties.getProperty("url");
            String id = properties.getProperty("id");
            String pw = properties.getProperty("password");

            // 클래스 메모리에 드라이버 로드
            Class.forName(driver);
            // conn연결
            conn = DriverManager.getConnection(url, id, pw);
        }   catch (Exception e){
            e.printStackTrace();
        }
    }

    // getConnection() : Connection객체를 반환
    public static Connection getConnection(){
        // JDBCUtil을 보자마자 static칸에서 conn 생성
        // -> 바로 getConnection() 실행 + conn return 가능
        return conn;
    }

    // close() 미리 만들어놓기
    public static void close(){
        try{
            if (conn != null ){
                conn.close();
                conn = null;
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }


}
