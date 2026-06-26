package org.scoula.jdbc_ex.dao;

import org.scoula.jdbc_ex.domain.UserVo;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface UserDao {

    // 추상메서드
    // 구현할 기능 : CRUD

    // 회원 등록
    int create(UserVo user) throws SQLException
    ;
    // 회원 목록 조회
    List<UserVo> getList() throws SQLException
    ;
    // 회원 정보 조회
    Optional<UserVo> get(String id) throws SQLException
    ;
    // 회원 수정
    int update(UserVo user) throws SQLException
    ;
    // 회원 삭제
    int delete(String id) throws SQLException
    ;





}
