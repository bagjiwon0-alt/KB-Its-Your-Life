package org.scoula.board.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.scoula.board.dto.BoardDTO;
import org.scoula.board.mapper.BoardMapper;
import org.scoula.config.RootConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;

@Log4j2
@ContextConfiguration(classes = RootConfig.class)
@ExtendWith(SpringExtension.class)  //JUnit5에서 테스트 환경을 확장하기 위해 사용하는 어노테이션
// @RequiredArgsConstructor  // --> Test환경에서는 생성자 의존성 주입방식 지원XXX -> @Autowired 방법 써야함
public class BoardServiceTest {

    @Autowired
    private BoardService boardService;

    @Test
    @DisplayName("getList()-> service")
    public void getList(){
        log.info("안뇽");
        List<BoardDTO> list = boardService.getList();
        for(BoardDTO dto: list){
            log.info("no는 {}이다",dto.getNo());
            log.info("title은 {}이다",dto.getTitle());
        }
    }

    @Test
    @DisplayName("get() -> Service에서")
    public void get(){
        BoardDTO board = boardService.get(2L);
        log.info(board.getNo());
        log.info(board.getTitle());
    }

    @Test
    @DisplayName("create service")
    public void create(){
        BoardDTO board = BoardDTO.builder()
                .title("서비스 추가 제목")
                .content("서비스 추가 내용")
                .writer("서비스 추가 작가")
                .build();
        Long no = boardService.create(board);
        log.info("DTO 넘버:{}",no);
        log.info("DTO 제목:{}",board.getTitle());
    }

    @Test
    @DisplayName("service, update")
    public void update(){
        BoardDTO board = BoardDTO.builder()
                .no(2L)
                .title("서비스, 수정딘 제목")
                .content("서비스, 수정된 컨텐트")
                .writer("서비스, 수정된 라이터")
                .build();
        boolean right = boardService.update(board);
        log.info("영향받은거 하나 맞아? -> {}", right);
        log.info("일단 board제목정보 : {}", board.getTitle());
        log.info("BoardServiceTest.getList()수행해서 전체 리스트 확인해랑");
    }

    @Test
    @DisplayName("service, delete")
    public void delete(){
        boolean right = boardService.delete(2L);
        log.info("삭제 됐으면 true야. 답 -> {}", right);
    }






}
