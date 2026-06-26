package org.scoula.module2.dao;

import org.scoula.module2.domain.City;
import org.scoula.module2.domain.Country;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CityDao {
    Connection conn;

    public CityDao(Connection conn) {
        this.conn = conn;
    }

    //city테이블에 데이터를 삽입 처리 기능 구현
    //문제 5-2. insert()메서드를 완성하여 데이터 삽입 처리를 구현하시오.
    //     조건1) try-catch를 이용하여 "하나 이상의 예외처리"를 하시오.
    //     조건2) db처리와 관련된 모든 객체(conn 제외)에 대해 "자원해제 처리"를 하시오.
    //     조건3) city테이블에 넣을 데이터는 "sql문에 직접 필드 타입에 맞게 넣어" SQL문을 완성하시오.
    //     조건4) 해당 메서드에서 데이터 삽입 처리후 결과는 반환하지 않는다.
    public void insert(City city) throws SQLException {
        //SQL문 완성
        String sql = "INSERT INTO city(Name, CountryCode, District, Population) VALUES (?,?,?,?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, city.getName());
            pstmt.setString(2, city.getCountryCode());
            pstmt.setString(3, city.getDistrict());
            pstmt.setInt(4, city.getPopulation());
            // int count = pstmt.executeUpdate();
        }


    } //insert기능 구현

    //city테이블에서 검색하여 UI에 반환 처리 기능 구현
    //문제 6-1. selectList()메서드를 완성하여 데이터 검색 처리를 구현하시오.
    //   조건1)  try-catch를 이용하여 "하나 이상의 예외처리"를 하시오.
    //   조건2)  db처리와 관련된 모든 객체(conn 제외)에 대해 "자원해제 처리"를 하시오.
    //   조건3)  지정한 SQL문을 사용하여 쿼리를 실행한다.
    //   조건4)  해당 메서드에서 데이터 검색 처리후 결과 목록은 List<City>타입으로 반환한다.
    //   조건5)  필요하다면 추가 메서드를 작성하여 완성할 수 있다.
    public List<City> selectList(int size) throws SQLException {
        String sql = "SELECT * FROM city ORDER BY population DESC LIMIT ?";
        City city = null;
        List<City> cityList = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, size);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    city = new City();
                    city.setId(rs.getInt(1));
                    city.setName(rs.getString(2));
                    city.setCountryCode(rs.getString(3));
                    city.setDistrict(rs.getString(4));
                    city.setPopulation(rs.getInt(5));
                    cityList.add(city);
                }
            }
        }

        return cityList;
    }

    //city테이블에서 검색하여 UI에 반환 처리 기능 구현
    //문제 7-1. selectOne()메서드를 완성하여 데이터 검색 처리를 구현하시오.
    //   조건1)  try-catch를 이용하여 "하나 이상의 예외처리"를 하시오.
    //   조건2)  db처리와 관련된 모든 객체(conn 제외)에 대해 "자원해제 처리"를 하시오.
    //   조건3)  전달받은 City의 id로 검색한다.
    //   조건4)  해당 메서드에서 데이터 검색 처리후 결과 City를 반환한다.
    //   조건5)  필요하다면 추가 메서드를 작성하여 완성할 수 있다.
    public City selectOne(int id) throws SQLException {
        String sql = "SELECT * FROM city WHERE ID = ?";
        City city = null;
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    city = new City();
                    city.setId(rs.getInt(1));
                    city.setName(rs.getString(2));
                    city.setCountryCode(rs.getString(3));
                    city.setDistrict(rs.getString(4));
                    city.setPopulation(rs.getInt(5));
                }
            }
        }

        return city;
    }

    //city, country테이블을 조회하여 UI에 반환 처리 기능 구현
    //문제 8-2. getCountry()메서드를 완성하여  city, Country테이블을 조인 검색 처리를 구현하시오.
    //   조건1)  try-catch를 이용하여 "하나 이상의 예외처리"를 하시오.
    //   조건2)  db처리와 관련된 모든 객체(conn 제외)에 대해 "자원해제 처리"를 하시오.
    //   조건3)  전달받은 Country의 code을 조건으로 city, country테이블을 조인 검색 처리 후 결과 Country를 반환한다.
    //   조건4)  필요하다면 추가 메서드를 작성하여 완성할 수 있다.
    //   조건5)  해당 코드에 대한 검색 결과가 없는 경우 null을 반환한다.
    public Country getCountry(String code) throws SQLException {
        String sql = "SELECT Code, CO.Name, Continent, SurfaceArea, ID, CI.Name, District, CI.Population " +
                "FROM city CI " +
                "JOIN country CO ON CI.CountryCode = CO.Code " +
                "WHERE Code = ?" +
                "LIMIT 1";
        Country country = null;
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    country = new Country();
                    country.setCode(rs.getString(1));
                    country.setName(rs.getString(2));
                    country.setContinent(rs.getString(3));
                    country.setSurfaceArea(rs.getInt(4));
                }
                return country;
            }
        }
    }

    public List<City> selectThings(String code) throws SQLException {
        String sql = "SELECT Code, CO.Name, Continent, SurfaceArea, ID, CI.Name, District, CI.Population " +
                "FROM city CI " +
                "JOIN country CO ON CI.CountryCode = CO.Code " +
                "WHERE Code = ?";
        City city = null;
        List<City> cityList = new ArrayList<>();
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, code);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    city = new City();
                    city.setId(rs.getInt("ID"));
                    city.setName(rs.getString("CO.Name"));
                    city.setDistrict(rs.getString("District"));
                    city.setPopulation(rs.getInt("Population"));

                    cityList.add(city);
                }
                return cityList;
            }
        }

    }


}
