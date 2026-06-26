package org.scoula.module2.domain;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//문제 8-1.
// VO 객체로 사용할 Country를 완성하세요.
// Lombok 어노테이션 설정
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Country {
    private String code;
    private String name;
    private String continent;
    private int surfaceArea;
}
