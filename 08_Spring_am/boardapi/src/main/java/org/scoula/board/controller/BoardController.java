package org.scoula.board.controller;


import io.swagger.annotations.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.scoula.board.dto.BoardDTO;
import org.scoula.board.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller // jsp, json(data) 바로 전달 가능
@RestController // json으로만 전달 가능
@RequestMapping("/api/board")
@Log4j2
@RequiredArgsConstructor
@Api(tags = "게시글 관리")
public class BoardController {

    // @Autowired
    // controller 클래스에서 서비스 싱글톤객체를 찾아서 넣어라
    // 필요한 라이브러리에 이 클래스가 의존적이다 (dependency)
    // 의존성 주입 (Dependency Injection) DI

    // 과거) 개발자가 new 객체 생성후 위치 찾음
    // 현재) 스프링이 알아서 함
    // -> 프로그래밍 제어를 프로그래머가 안하고 스프링같은 프레임워크가 해서
    // 프로그래밍 제어가 역전됨
    // 제어의 역전 (Inversion of Control, IoC)

    final private BoardService service; // 주소주입 (DI)

    @ApiOperation(value = "게시글 목록", notes = "게시글 목록을 얻는 API")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "성공적으로요청이처리되었습니다.", response = BoardDTO.class),
            @ApiResponse(code = 400, message = "잘못된요청입니다."),
            @ApiResponse(code = 500, message = "서버에서오류가발생했습니다.")
    })
    @GetMapping("") // /api/board
    public List<BoardDTO> getList() {
        return service.getList(); // List<BoardDTO>을 json으로 바꿔서 전달
    }

    @ApiOperation(value = "상세정보얻기", notes = "게시글상제정보를얻는API")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "성공적으로요청이처리되었습니다.", response = BoardDTO.class),
            @ApiResponse(code = 400, message = "잘못된요청입니다."),
            @ApiResponse(code = 500, message = "서버에서오류가발생했습니다.")
    })
    @GetMapping("/{no}")
    public ResponseEntity<BoardDTO> get(@ApiParam(value = "게시글 ID", required = true, example = "1")
                                        @PathVariable Long no) {
        return ResponseEntity.ok(service.get(no));
    }

    @ApiOperation(value = "게시글 생성", notes = "게시글 생성 API")
    @PostMapping("") // /api/board, 전달데이터 타입이 json인 경우
    public ResponseEntity<BoardDTO> create(
            @ApiParam(value = "게시글 객체", required = true)
            @RequestBody BoardDTO board) {
        return ResponseEntity.ok(service.create(board));
    }

    @ApiOperation(value = "게시글수정", notes = "게시글수정API")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "성공적으로요청이처리되었습니다.", response = BoardDTO.class),
            @ApiResponse(code = 400, message = "잘못된요청입니다."),
            @ApiResponse(code = 500, message = "서버에서오류가발생했습니다.")
    })
    @PutMapping("/{no}")
    public ResponseEntity<BoardDTO> update(@ApiParam(value = "게시글ID", required = true, example = "1")
                                           @PathVariable Long no,
                                           @ApiParam(value = "게시글객체", required = true)
                                           @RequestBody BoardDTO board) {
        return ResponseEntity.ok(service.update(board));
    }

    @ApiOperation(value = "게시글삭제", notes = "게시글삭제API")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "성공적으로요청이처리되었습니다."),
            @ApiResponse(code = 400, message = "잘못된요청입니다."),
            @ApiResponse(code = 500, message = "서버에서오류가발생했습니다.")
    })
    @DeleteMapping("/{no}")
    public ResponseEntity<BoardDTO> delete(@ApiParam(value = "게시글ID", required = true, example = "1")
                                               @PathVariable Long no)
    {
        return ResponseEntity.ok(service.delete(no));
    }


//    @GetMapping("/test") // /WEB-INF/views/test.jsp
//    public void test(){
//        System.out.println("test");
//    }
//
//    public @ResponseBody test2(){
//        System.out.println("test2");
//        BoardDTO dto = new BoardDTO();
//        return dto;
//    }
}