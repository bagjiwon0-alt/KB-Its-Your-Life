package org.edu.member.service;

import org.edu.member.dao.MemberDao;
import org.edu.member.dao.MemberDaoImpl;
import org.edu.member.dao.PjwMemberDaoImpl;
import org.edu.member.vo.Member;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class MemberService {
    private Scanner sc = new Scanner(System.in);

    // 수업용
//    private MemberDao dao = new MemberDaoImpl();
    //숙제용
    private MemberDao dao = new PjwMemberDaoImpl();


    public void displayMenu() {


        int menu = 0; // 메뉴 선택용 변수

        do {
            try {
                System.out.println("[메인 메뉴]");
                System.out.println("1. 회원 등록");
                System.out.println("2. 회원 목록 조회");
                System.out.println("3. 회원 정보 조회");
                System.out.println("4. 회원 수정");
                System.out.println("5. 회원 삭제");
                System.out.println("6. 회원 부서정보 조회");
                System.out.println("0. 종료");
                System.out.print("메뉴 선택 >> ");

                menu = sc.nextInt();
                sc.nextLine(); // 입력 버퍼 개행문자 제거
                System.out.println(); // 줄바꿈

                switch (menu) {
                    case 1:
                        create();
                        break;
                    case 2:
                        getList();
                        break;
                    case 3:
                        get();
                        break;
                    case 4:
                        update();
                        break;
                    case 5:
                        delete();
                        break;
                    case 6:
                        getDeptName();
                        break;

                    case 0:
                        System.out.println("[프로그램 종료]");
                        break;
                    default:
                        System.out.println("잘못 입력하셨습니다. 메뉴를 다시 선택해주세요.");
                }

            } catch (Exception e) {
                sc.nextLine(); // 잘못된 입력 제거
                // System.out.println("회원 등록 실패");
                e.printStackTrace();
            }
        }while(menu != 0);
    }

    // 회원등록
    private void create() throws SQLException{
        System.out.println("=== 회원 등록 ===");

        // 아이디, 비밀번호, 이름, 권한 입력받아 변수에 저장
        System.out.print("아이디를 입력하세요:");
        String memberId = sc.next();
        System.out.println();
        System.out.print("비밀번호를 입력하세요:");
        String memberPw = sc.next();
        while (memberPw.length() < 3){
            System.out.println("비밀번호 3자리 이상이요, 다시 입력 : ");
            memberPw = sc.next();
        }
        System.out.println();
        System.out.print("이름을 입력하세요:");
        String memberName = sc.next();
        System.out.println();
        System.out.print("권한을 입력하세요:");
        String memberRole = sc.next();
        System.out.println();
        System.out.print("부서번호를 입력하세요:");
        int memberDeptNo = sc.nextInt();
        System.out.println();
        // 멤버 객체 생성 후 전달
        Member member = new Member();
        member.setMemberId(memberId);
        member.setMemberPw(memberPw);
        member.setMemberName(memberName);
        member.setMemberRole(memberRole);
        member.setDeptNo(memberDeptNo);

        int result = dao.create(member);

        // 회원등록 성공시: "OOO님의 가입을 환영합니다"
        // 회원등록 실패시: "회원 등록 실패"
        if (result == 1) System.out.println(memberName + "님의 가입을 환영합니다");
        else {
            System.out.println("회원 등록 실패");
        }

    }

    // 회원 정보 삭제
    private void update() throws SQLException{
        System.out.println("회원 정보 수정");
        // 회원번호 입력받아 일치하는 회원의 이름, 권한 수정
        System.out.print("아이디를 입력하세요: ");
        String memberId = sc.next();
        System.out.println();
        System.out.print(" 수정할 이름: ");
        String newName = sc.next();
        System.out.println();
        System.out.print(" 수정할 권한: ");
        String newRole = sc.next();
        System.out.println();

        Member member = new Member();
        member.setMemberId(memberId);
        member.setMemberName(newName);
        member.setMemberRole(newRole);

        int result = dao.update(member);
        if (result == 1) System.out.println("수정된 이름: "+newName+" 수정된 권한: "+newRole);
        else {
            System.out.println("수정 등록 실패");
        }
    }

    // 회원 정보 수정
    private void delete() throws SQLException{
        System.out.println("회원 정보 삭제");
        // 회원번호 입력받아 일치하는 회원의 이름, 권한 수정
        System.out.print("아이디를 입력하세요: ");
        String memberId = sc.next();
        System.out.println();

        Member member = new Member();
        member.setMemberId(memberId);

        int result = dao.delete(member);
        if (result == 1) System.out.println(memberId+"님의 정보 삭제");
        else {
            System.out.println("수정 등록 실패");
        }
    }

    // 회원 정보 조회
    private void get() throws SQLException{
        System.out.println("=== 회원 정보 조회 ===");
        System.out.print("회원 번호를 입력하세요: ");
        int memNo = sc.nextInt();

        Member member = new Member();

        member.setMemberNo(memNo);
        Member result = dao.get(member);
        if (result.getMemberNo() != 0) {
            System.out.println("** 회원 정보 **");
            System.out.println("회원번호: " + result.getMemberNo());
            System.out.println("id: " + result.getMemberId());
            System.out.println("pw(앞두자리만 보여줄게): " + result.getMemberPw().substring(0,2) + "******");
            System.out.println("이름: " + result.getMemberName());
            System.out.println("역할: " + result.getMemberRole());
            System.out.println("---------------------");
        } else {
            System.out.println("그런 회원은 없는데요");
        }
    }

    // 전체 회원 이름 조회
    private void getList() throws SQLException{
        System.out.println("=== 전체 회원 이름 조회 ===");
        dao.getList();
        System.out.println("---------------------");
//        int count = dao.getCount();
//        System.out.println(count);
//        for (int i = 0; i < count; i++){
//            Member result = dao.getList();
//        }
    }

    // 회원번호가 일치하는 회원의 번호, 이름, 부서코드, 부서명 조회
    private void getDeptName() throws SQLException{
        System.out.println("=== 회원 부서정보 조회 ===");
        System.out.print("검색할 회원번호 입력: ");
        int memNo = sc.nextInt();
//        Member member = new Member();
//        member.setMemberNo(memNo);
//        dao.getDept(member);
//        System.out.println("---------------------");
        Member member = dao.getDeptName(memNo);
        if (member == null){
            System.out.println("일치하는 회원이 없습니다. ");
        } else {
            System.out.println(member);
        }
    }

}

//