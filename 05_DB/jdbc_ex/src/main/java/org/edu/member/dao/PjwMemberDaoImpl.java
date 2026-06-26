package org.edu.member.dao;

import org.edu.member.common.JDBCUtil;
import org.edu.member.vo.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PjwMemberDaoImpl implements MemberDao {

    // JDBCUtil을 통해 Connection객체 가져오기
    private Connection conn = JDBCUtil.getConnection();

    // 회원 등록
    @Override
    public int create(Member member) throws SQLException {
        // Statement를 사용하는 경우 sql문
        /*
        String sql = "INSERT INTO members VALUES (DEFAULT, "
                + member.getMemberId() + ", "
                + member.getMemberPw() +", "
                + member.getMemberName()+ ", "
                + member.getMemberRole()+", 'N');";
         */
        // PreparedStatement
        // - Statement의 자식으로 좀 더 향상된 기능을 제공
        // - ? (위치 홀더)를 이용하여 sql에 작성되어지는 리터럴을 동적으로 제어
        // -> 오타 위험 감소, 가독성 상승

        // sql문 작성 시 세미콜론(;)은 안쓰는 것이 관례
        String sql = "INSERT INTO members VALUES (DEFAULT, ?, ?, ?, ?, ?, 'N')";
        // try-with-resources문을 사용하여 작업이 끝나면 close()가 자동 호출된
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1,member.getMemberId());
            pstmt.setString(2,member.getMemberPw());
            pstmt.setString(3,member.getMemberName());
            pstmt.setString(4,member.getMemberRole());
            pstmt.setInt(5,member.getDeptNo());
            // SELECT : executeQuery();  -> ResultSet 반환
            // DML(SELECT빼고) : executeUpdate();  -> 성공한 행의 개수 반환(int)
            int result = pstmt.executeUpdate();
            // 성공시 커밋
            if( result > 0 ) conn.commit();

            return result;  // 성공한 행의 개수 반환
        }

    }

    // 정보 수정
    @Override
    public int update(Member member) throws SQLException {
        String sql = "UPDATE members Set name = ?, role = ? WHERE id = ?";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1,member.getMemberName());
            pstmt.setString(2,member.getMemberRole());
            pstmt.setString(3,member.getMemberId());
            // SELECT : executeQuery();  -> ResultSet 반환
            // DML(SELECT빼고) : executeUpdate();  -> 성공한 행의 개수 반환(int)
            int result = pstmt.executeUpdate();
            // 성공시 커밋
            if( result > 0 ) conn.commit();

            return result;  // 성공한 행의 개수 반환
        }
    }

    @Override
    public int delete(Member member) throws SQLException {
        String sql = "DELETE FROM members WHERE id = ?";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1,member.getMemberId());
            // SELECT : executeQuery();  -> ResultSet 반환
            // DML(SELECT빼고) : executeUpdate();  -> 성공한 행의 개수 반환(int)
            int result = pstmt.executeUpdate();
            // 성공시 커밋
            if( result > 0 ) conn.commit();

            return result;  // 성공한 행의 개수 반환
        }
    }

    // getList(): 회원목록 전체 조회
    // get(): 회원번호가 일치하는 회원 1명조회
    @Override
    public Member get(Member member) throws SQLException {
        String sql = "SELECT * FROM members WHERE no = ?";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setInt(1,member.getMemberNo());
            Member selectedMem = new Member();
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()){
                    selectedMem.setMemberNo(rs.getInt("no"));
                    selectedMem.setMemberId(rs.getString("id"));
                    selectedMem.setMemberPw(rs.getString("password"));
                    selectedMem.setMemberName(rs.getString("name"));
                    selectedMem.setMemberRole(rs.getString("role"));
                    selectedMem.setDeptNo(rs.getInt("dept_no"));
                }

                return selectedMem;
            }
        }
    }

    @Override
    public int getCount() throws SQLException {
        String sql = "SELECT count(*) AS 전체행수 FROM members";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            ResultSet rs = pstmt.executeQuery();
            int count = 0;
            while (rs.next()) {
                // System.out.println(rs.getInt("전체행수"));
                count= rs.getInt("전체행수");
            }
            return count;
        }
    }

    @Override
    public void getList() throws SQLException {
        String sql = "SELECT * FROM members";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                System.out.println(rs.getString("name"));
            }
        }
    }

    // 숙제할때 써놨었음
//    @Override
//    public void getDept(Member member) throws SQLException {
//        String sql = "SELECT no, name, d.dept_no, dept_name FROM members m INNER JOIN departments d ON m.dept_no = d.dept_no WHERE m.no = ?";
//        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
//            pstmt.setInt(1,member.getMemberNo());
//            try (ResultSet rs = pstmt.executeQuery()){
//                if (rs.next()) {
//                    System.out.println("회원번호 : " + rs.getInt(1));
//                    System.out.println("이름 : " + rs.getString(2));
//                    System.out.println("부서번호 : " + rs.getInt(3));
//                    System.out.println("부서이름 : " + rs.getString(4));
//                }
//            }
//        }
//    }


    @Override
    public Member getDeptName(int memberNo) throws SQLException {
        return null;
    }
}
