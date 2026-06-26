package org.scoula.ex03.controller;

import lombok.extern.log4j.Log4j2;
import org.scoula.ex03.dto.SampleDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

// instance: 클래스 -> 객체
// -> new 클래스명();   객체생성을 개발자가 직접 함

// IoC(Inversion of Control, 제어의 역전):
// -> 프레임워크(Spring Container)가 객체를 생성하고 관리
// -> 이 때, 생성된 객체를 Bean이라고 함.

@Controller  // Spring MVC 컨트롤러임을 선언 - 컴포넌트 스캔 대상
            // 현재 클래스가 컨트롤러임을 알수있음 -> 요청, 응답처리 -> bean등록

@RequestMapping("/sample")     // 클래스 레벨 - 모든 메서드의 기본 URL 경로 설정
@Log4j2                        // 로깅을 위한 Lombok 어노테이션
public class SampleController {

    @RequestMapping("")        // 메서드 레벨 - 세부 경로 ("" = 기본 경로만 사용)
    public void basic() {
        // void 리턴 = RequestMapping과 동일한 이름의 JSP 자동 매핑
        log.info("basic............");
        // /sample 요청 시 /WEB-INF/views/sample.jsp로 forward
    }

    // HTTP 메서드를 명시적으로 지정하는 방식 - 다중 메서드 허용
    @RequestMapping(value = "/basic", method = {RequestMethod.GET, RequestMethod.POST})
    // /sample/basic 으로 GET 혹은 POST 요청이 오면 해당 메소드와 연결
    public void basicGet() {
        log.info("basic get............");
        // GET과 POST 요청 모두 처리 가능
    }

    @GetMapping("/ex07")
    public @ResponseBody SampleDTO ex07() {
        log.info("/ex07........");
        SampleDTO dto = new SampleDTO();
        dto.setAge(10);
        dto.setName("홍길동");
        return dto;
    }
}