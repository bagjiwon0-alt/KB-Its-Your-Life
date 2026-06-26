package org.scoula.controller;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller     // 스프링아, 나 싱글톤 빈으로 등록해줘
@Log4j2     // 콘솔에 내가 원하는 멥시지로 출력 가능
public class HomeController {
    // 주소: (/), 방법: get방법
    // 하나의 http요청당 서버에서는 메서드 하나랑 연결

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("name","박은진이똥꼬");
        log.info("첫페이지 호출됨..------------------");
        return "home";
    }

}
