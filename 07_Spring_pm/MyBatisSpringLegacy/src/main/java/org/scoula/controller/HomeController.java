package org.scoula.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Log4j2
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        // Model: 데이터 전달용 객체
        // -> K:V 형식으로 데이터 담아서 전달
        // -> 기본적으로 request scope

        model.addAttribute("name", "홍길동");
        // View로 전달할 데이터 Model에 추가

        // Spring에서 forward하는 방법
        // -> webapp폴더를 기준(webapp의 하위)으로 요청을 위힘할 JSP파일 경로를 return하면 된다

        // 단, SurvletConfig.java에 작성된 Prefix랑 Suffix는 제외하고 작성!!
        // resolver.setPrefix("/WEB-INF/views/");        // JSP 파일 위치 접두사
        // resolver.setSuffix(".jsp");                   // JSP 확장자 접미사

        // prefix +리턴값 + suffix로 경로 완성
        // -> View Resolver가 해준다
        return "home";		// View의 이름
    }

}