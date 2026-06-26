package org.scoula.board.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.scoula.board.dto.BoardDTO;
import org.scoula.board.service.BoardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Log4j2
@Controller // servletConfig가서 'board.controller' 경로 추가 해줘야함(ContollerScan에다가)
@RequiredArgsConstructor
@RequestMapping("/board")
public class BoardController {

    final BoardService service;

    @GetMapping("/list")
    public void list(Model model){
        List<BoardDTO> list= service.getList();
        model.addAttribute("list", list);   // jsp로 보내기 위해 함수에서 받아온 매개변수인 model에 list를 담아줌
        // 호출할 jsp를 지정하지 않으면(보통 return을 통해 지정), 요청된 주소를 사용
        // 여기선 리턴값이 없는 void니까 요청된 주소 그대로 이용.
        // -> /boar/list 를 이용함.
        // view resolver(뷰 해결사, 어떤 뷰를 불러야하는지 해결해주는애) -> ServletConfig에서 만든거. 앞뒤로 전체 경로 만들어주는 애

    }
    @GetMapping("/create")  // create 글쓰기 jsp화면보여주는 걸로 매핑해라
    public void create() {
        log.info("create");
    }

    @PostMapping("/create") //완료버튼같은거 눌렀을때 쓴 내용을 DTO로 받아서 service로 전달해라
    public String create(BoardDTO board) {
        log.info("create: " + board);
        service.create(board);
        // db처리 후 list를 보여달라고 다시 요청하도록 리다이랙트!
        return "redirect:/board/list";
    }


}
