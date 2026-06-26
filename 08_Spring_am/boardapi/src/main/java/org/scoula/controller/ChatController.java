package org.scoula.controller;

import lombok.extern.log4j.Log4j2;
import org.scoula.domain.GreetingMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@Log4j2
public class ChatController {

    // topic마다 설정
    // 앞에 /app이 붙어서 설정됨
    // 브라우저에서 메세지보낼때는 /app/hello로 보내야함
    @MessageMapping("/hello")
    @SendTo("topic/greetings")
    public GreetingMessage greeting(GreetingMessage message) {
        System.out.println("서버에서 전달받은 이름: " + message);
        return message;     // 리턴이 브로드캐스팅할 데이터임.
        // 가입한 모든 브라우저들에게 등록한 이름(홍길동)을 보냄
        // 브라우저는 이름을 받아서 화면에 "홍길동님이 입장하셨습니다"라고 띄워줌  -> 이건 JS로
    }

    @MessageMapping("/chat")        // /app/chat 이면 SEND가 왔다. -
    @SendTo("topic/chat")// -> 데이터 처리 후 /topic/chat에 가입한 브라우저들에게 데이터 전송해줌
    public GreetingMessage chat(GreetingMessage message) {
        System.out.println("서버에서 전달받은 이름과 메세지는: " + message);
        return message;     // 리턴이 브로드캐스팅할 데이터
        // 가입한 모든 브라우저들에게 등록한 이름(홍길동)을 보냄
        // 브라우저는 이름, 메세지를 받아서 화면에 "홍길동" "메세지내용" 띄워줌  -> 이건 JS로
    }
}