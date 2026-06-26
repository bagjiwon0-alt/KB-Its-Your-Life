package org.scoula.jdbc_ex.dao;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.scoula.jdbc_ex.common.JDBCUtil;
import org.scoula.jdbc_ex.domain.UserVo;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserDaoTest {

    UserDao dao = new UserDaoImpl();

    static void tearDown(){
        JDBCUtil.close();
    }

    @Test
    void create() throws SQLException {
        UserVo user = new UserVo("app","1234","app","admin");
        int count = dao.create(user);
        Assertions.assertEquals(1, count);
    }

    @Test
    void getList() {
    }

    @Test
    void get() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}