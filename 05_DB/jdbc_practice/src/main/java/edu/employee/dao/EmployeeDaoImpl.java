package edu.employee.dao;

import edu.common.JDBCUtil;
import edu.employee.vo.EmployeeVO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao{
    // JDBCUtil을 통해 conn 가져오기
    private Connection conn = JDBCUtil.getConnection();

    @Override
    public List<EmployeeVO> getDepartmentEmployees(String dept) throws SQLException {
        EmployeeVO empl = null;
        List<EmployeeVO> emplList = new ArrayList<>();
        String sql = "SELECT EMP_NAME, DEPT_TITLE, JOB_NAME, COALESCE(BONUS, '보너스 없음') as BONUS, IF(ENT_YN = 'N', '재직', '퇴사') ENT_YN " +
                "FROM employee E " +
                "JOIN department D ON E.DEPT_CODE = D.DEPT_ID " +
                "JOIN job J ON E.JOB_CODE = J.JOB_CODE " +
                "WHERE D.DEPT_TITLE = ? " +
                "ORDER BY COALESCE(BONUS, 0) DESC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1,dept);
            try (ResultSet rs = pstmt.executeQuery()){
                while(rs.next()){
                    empl = new EmployeeVO();
                    empl.setEmpName(rs.getString(1));
                    empl.setDeptTitle(rs.getString(2));
                    empl.setJobName(rs.getString(3));
                    empl.setBonus(rs.getString(4));
                    empl.setEntYn(rs.getString(5));

                    emplList.add(empl);
                }
            }
        }
        return emplList;
    }

    @Override
    public List<EmployeeVO> getDepartmentAvgSalary() throws SQLException {
        List<EmployeeVO> emplList = new ArrayList<>();
        EmployeeVO empl = null;
        String sql = "SELECT D.DEPT_TITLE 부서명 , J.JOB_NAME 직급명, COUNT(DEPT_ID) 사원수 , ROUND(AVG(E.SALARY),0) 평균급여 " +
                "FROM employee E " +
                "JOIN department D ON D.DEPT_ID = E.DEPT_CODE " +
                "JOIN job J ON J.JOB_CODE = E.JOB_CODE " +
                "WHERE E.ENT_YN = 'N' " +
                "GROUP BY D.DEPT_ID, J.JOB_CODE " +
                "HAVING AVG(E.SALARY) >= 3000000 " +
                "ORDER BY 평균급여 DESC";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)){
            try (ResultSet rs = pstmt.executeQuery()){
                while (rs.next()){
                    empl = new EmployeeVO();
                    empl.setDeptTitle(rs.getString(1));
                    empl.setJobName(rs.getString(2));
                    empl.setEmployeeCount(rs.getInt(3));
                    empl.setAvgSalary(rs.getInt(4));

                    emplList.add(empl);
                }
            }
        }
        return emplList;
    }

    @Override
    public List<EmployeeVO> getWorkingEmployees() throws SQLException {
        List<EmployeeVO> emplList = new ArrayList<>();
        EmployeeVO empl = null;
        String sql = "SELECT D.DEPT_TITLE, J.JOB_NAME, E.EMP_NAME, E.SALARY " +
                "FROM employee E " +
                "LEFT JOIN department D ON E.DEPT_CODE = D.DEPT_ID " +
                "JOIN job J ON E.JOB_CODE = J.JOB_CODE " +
                "WHERE E.ENT_YN = 'N' " +
                "ORDER BY J.JOB_NAME " +
                "LIMIT 10";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            try(ResultSet rs = pstmt.executeQuery()){
                while(rs.next()){
                    empl = new EmployeeVO();
                    empl.setDeptTitle(rs.getString(1));
                    empl.setJobName(rs.getString(2));
                    empl.setEmpName(rs.getString("EMP_NAME"));
                    empl.setSalary(rs.getInt("SALARY"));

                    emplList.add(empl);
                }
            }
        }
        return emplList;
    }

    @Override
    public int increaseSalary(String deptName) throws SQLException {
        String sql1 = "SELECT DEPT_ID " +
                "FROM department " +
                "WHERE DEPT_TITLE = ? ";
        String deptNo = null;
        try(PreparedStatement pstmt = conn.prepareStatement(sql1)){
            pstmt.setString(1,deptName);
            try (ResultSet rs = pstmt.executeQuery()){
                if (rs.next()){
                    deptNo = rs.getString(1);
                }
            }
        }
//        System.out.println(deptN  o);
        String sql2 = "UPDATE employee " +
                "SET SALARY = SALARY * 1.1 " +
                "WHERE DEPT_CODE = ?";
        int count = 0;
        try(PreparedStatement pstmt = conn.prepareStatement(sql2)){
            conn.setAutoCommit(false);
            pstmt.setString(1, deptNo);
            count = pstmt.executeUpdate();
            if (count>0) {
                conn.commit();
            }else {
                conn.rollback();
            }
        }
//        System.out.println(count);
        return count;
    }

    @Override
    public List<EmployeeVO> getEmployeesWithoutPhone() throws SQLException{
        List<EmployeeVO> emplList = new ArrayList<>();
        EmployeeVO empl = null;
        String sql = "SELECT EMP_NAME, COALESCE(PHONE,'없음') PHONE, DEPT_TITLE " +
                "FROM employee E " +
                "LEFT JOIN department D ON E.DEPT_CODE = D.DEPT_ID " +
                "WHERE PHONE IS NULL " +
                "ORDER BY EMP_NAME DESC";
        try(PreparedStatement pstmt = conn.prepareStatement(sql)){
            try(ResultSet rs = pstmt.executeQuery()){
                while(rs.next()){
                    empl = new EmployeeVO();
                    empl.setEmpName(rs.getString(1));
                    empl.setPhone(rs.getString(2));
                    empl.setDeptTitle(rs.getString(3));

                    emplList.add(empl);
                }
            }
        }
        return emplList;
    }
}
