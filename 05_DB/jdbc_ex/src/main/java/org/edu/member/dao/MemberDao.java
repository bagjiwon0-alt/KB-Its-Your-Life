package org.edu.member.dao;

import org.edu.member.vo.Member;

import java.sql.ResultSet;
import java.sql.SQLException;

// DAO(Data Access Object): 데이터 접근 객체
// DB와 연결되어 SQL을 수행하고 결과를 반환받는 역할
public interface MemberDao {

    // 회원 등록
    int create(Member member) throws SQLException;
    int update(Member member) throws SQLException;
    int delete(Member member) throws SQLException;
    Member get(Member member) throws SQLException;
    int getCount() throws SQLException;
    void getList() throws SQLException;
//    void getDept(Member member) throws SQLException; // 숙제할때 써놨었음
    Member getDeptName(int memberNo) throws SQLException;
}
