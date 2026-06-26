package org.scoula.board.mapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.scoula.board.domain.BoardVO;
import org.scoula.config.RootConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Date;

@Log4j2
@ContextConfiguration(classes=RootConfig.class)
@ExtendWith(SpringExtension.class)
public class BoardMapperTest {
    @Autowired
    private BoardMapper boardMapper;

    @Test
    @DisplayName("!!!getList테스트할게유")
    public void getList() {
        for (BoardVO board: boardMapper.getList()){
            log.info("BoardVO no는!!!!! : {}", board.getNo());
            log.info("BoardVO title는!!!!! : {}", board.getTitle());
        }
    }

    @Test
    @DisplayName("!!!!get테스트~~~~~~~~")
    public void get(){
        BoardVO board = boardMapper.get(1L);
        log.info("제목이 뭔지 아십니까? {} 입니다",board.getTitle());
    }

    @Test
    @DisplayName("CREATE 해볼게")
    public void create(){
        BoardVO board = BoardVO.builder()
                .title("새로운 제목이야~~~~")
                .content("새로운 컨텐트야~~~~")
                .writer("새로운 라이터야~~~~")
                .build();

        boardMapper.create(board);
        long no = board.getNo();
        log.info("멋진데? {} :", board.getTitle());
        log.info("겟 넘버: {}", board.getNo());

    }

    @Test
    @DisplayName("바보")
    public void update(){
        Date now = new Date();
        BoardVO board = BoardVO.builder()
                .title("수정된 제목")
                .content("수정된 컨텐트")
                .writer("수정된 작가")
                .updateDate(now)
                .no(1L)
                .build();

        boardMapper.update(board);
        log.info(now);
        log.info(board);
//        BoardVO updatedVO = boardMapper.get(1L);
     //   log.info(updatedVO.getUpdateDate());
       // log.info(updatedVO.getTitle());

    }

    @Test
    @DisplayName("delete")
    public void delete(){
        boardMapper.delete(1L);
        log.info("삭제완료");
    }



}
