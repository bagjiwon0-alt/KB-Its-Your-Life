package org.scoula.module2;

import org.scoula.module2.dao.CityDao;
import org.scoula.module2.domain.City;
import org.scoula.module2.domain.Country;
import org.scoula.module2.util.JDBCUtil;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner sc;
    CityDao cityDao;


    public Main() {
        sc = new Scanner(System.in);
        cityDao = new CityDao(JDBCUtil.getConnection());
    }

    public static void main(String[] args) throws SQLException {
        Main main = new Main();
        main.run();
    }

    public void run() throws SQLException {
        while (true) {
            int choice = selectMenu();

            if (choice == 1) {
                insertData();
            } else if (choice == 2) {
                showList();
            } else if (choice == 3) {
                showOne();
            } else if (choice == 4) {
                showCountry();
            } else if (choice == 5) {
                onClose();
            } else {
                System.out.println("선택이 올바르지 않음.");
            }
        }

    }

    private void showList() throws SQLException {
        System.out.print("추출할 도시수>>  ");
        int size = sc.nextInt();

        List<City> list = cityDao.selectList(size);
        System.out.println("전체 도시수 : " + list.size());

        // 결과 출력 (헤더)
        System.out.println("----------- 도시 목록 ------------");
        for (City city : list) {
            printCity(city);
        }
    }

    // 문제 6-2. printCity()를 완성하시오.
    // 조건1) 한 개의 City 정보를 출력하고, 줄을 바꾼다.
    // 조건2) 출력 형식은 문제 pdf의 화면처럼 출력한다.
    public void printCity(City city) {
        System.out.println("아이디>> " + city.getId() + ",   국가코드>> " + city.getCountryCode() + ",   지역명>> " + city.getName() + ",   인구수>> " + city.getPopulation());
    }

    // 문제 7-2. showOne()을 완성하시오.
    // 조건1) 추출할 도시의 ID를 사용자로부터 입력 받는다.
    // 조건2) 해당 ID로 하나의 City를 찾는다.
    // 조건3) 데이터가 있으면 printCity()를 이용하여 출력한다.
    // 조건4) 데이터가 없다면 "해당 도시가 없습니다."를 출력한다.
    // 조건5) 입력 형식 및 출력 형식은 문제 pdf의 화면처럼 처리한다.
    public void showOne() throws SQLException {
        System.out.print("추출할 도시 ID>>  ");
        int id = sc.nextInt();
        City selectedCity = cityDao.selectOne(id);
        if (selectedCity == null) {
            System.out.println("해당 도시가 없습니다.");
        } else {
            System.out.println("아이디>> " + selectedCity.getId() + ",   국가코드>> " + selectedCity.getCountryCode() + ",   지역명>> " + selectedCity.getName() + ",   인구수>> " + selectedCity.getPopulation());
        }

    }

    public void insertData() throws SQLException {
        City city = new City();
//--------주석 해제후 실행 --------
        city.setName("Win");
        city.setCountryCode("OMN");
        city.setDistrict("Center");
        city.setPopulation(1000);
//--------주석 해제후 실행 --------
        cityDao.insert(city);
        System.out.println("삽입처리 호출 완료됨.");
    }


    // 문제 8-3. showCountry()를 완성하시오.
    // 조건1) 국가 코드를 사용자로부터 입력 받는다.
    // 조건2) 입력받은 국가 코드를 매개변수로 CityDao의 getCountry()를 호출하여 검색 처리 결과를 반환받는다.
    // 조건3) 주어진 화면과 동일하게 출력한다.
    // 조건4) 해당 국가 코드에 해당하는 국가의 검색 결과가 없는 경우 "해당 국가가 없습니다."을 출력한다.
    public void showCountry() throws SQLException {
        System.out.print("국가 코드>>  ");
        String code = sc.next();
        Country selectedCountry = cityDao.getCountry(code);
        if (selectedCountry == null) {
            System.out.println("해당 도시가 없습니다.");
        } else {
            System.out.println("국가코드: " + selectedCountry.getCode());
            System.out.println("국가명: " + selectedCountry.getName());
            System.out.println("대륙: " + selectedCountry.getContinent());
            System.out.println("면적: " + selectedCountry.getSurfaceArea());
        }
        System.out.println("---------------------");
        List<City> cityList = cityDao.selectThings(code);
        for (City city : cityList) {
            System.out.println("City id: " + city.getId());
            System.out.println("도시명: " + city.getName());
            System.out.println("권역: " + city.getDistrict());
            System.out.println("인구수: " + city.getPopulation());
            System.out.println("---------------------");
        }

    }


    public int selectMenu() {
        System.out.println("1) City 추가, 2) City 목록 보기, 3) 상세 보기, 4) Country정보 검색, 5) 종료");
        System.out.print("선택>> ");
        return sc.nextInt();
    }

    public void onClose() {
        sc.close();
        JDBCUtil.close();
        System.exit(0);
    }

}
