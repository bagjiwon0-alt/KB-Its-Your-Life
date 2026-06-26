package org.edu.member.vo;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
// VO(Value Object): 값 자체를 표현하고 의미를 갖는 객체
public class Member {
    private int memberNo;
    private String memberId;
    private String memberPw;
    private String memberName;
    private String memberRole;
    private char deletedYn;


    // 부서
    private int deptNo;
    private String deptName;

}
