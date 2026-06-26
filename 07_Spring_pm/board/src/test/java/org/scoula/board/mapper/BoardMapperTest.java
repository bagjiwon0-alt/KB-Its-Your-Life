package org.scoula.board.mapper;

import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.scoula.board.domain.BoardVO;
import org.scoula.config.RootConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {RootConfig.class})
@Log4j2
class BoardMapperTest {

    @Autowired
    private BoardMapper boardMapper;

    @Test
    @DisplayName("BoardMapper의 목록 불러오기")
    public void getList() {
        for(BoardVO board : boardMapper.getBoardList()) {
            log.info(board);
        }
    }

    @Test
    @DisplayName("BoardMapper의 단일 조회")
    void get() {
        BoardVO board = boardMapper.get(1L);
        log.info(board);
    }

    @Test
    @DisplayName("등록기능구현")
    void create() {
        BoardVO board = BoardVO.builder()
                .title("새로 작성하는 글")
                .content("새로 작성하는 내용")
                .writer("생성된 게시글 번호: {}").build();

        boardMapper.create(board);
        log.info("생성된 게시글: {}", board);
        log.info("새로 생성된 거의 아이디: {}", board.getNo());
    }

    @Test
    @DisplayName("UPDATE합니다")
    void update() {
        BoardVO board = BoardVO.builder()
                .no(2L)
                .title("수정제목")
                .content("수정내용")
                .writer("user00")
                .build();
        int count = boardMapper.update(board);
//        이거 테스트할때 쓰는거같음
        assertEquals(2,count);
        log.info("몇개 수정됐게~: {}", count);
    }

    @Test
    void delete() {
        int count = boardMapper.delete(2L);

        assertEquals(1,count);
        log.info("삭제된 행의 수 : {}", count);

        BoardVO deleteBoard = boardMapper.get(2L);
        log.info("삭제된거 맞으면 null :{}", deleteBoard);
    }
}