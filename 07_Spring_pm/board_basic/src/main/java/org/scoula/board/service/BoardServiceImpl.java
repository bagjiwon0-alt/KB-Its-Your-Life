package org.scoula.board.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.scoula.board.domain.BoardVO;
import org.scoula.board.dto.BoardDTO;
import org.scoula.board.mapper.BoardMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor        // final이 붙은 필드만 모아서 생성자를 자동으로 만들어줌
public class BoardServiceImpl implements BoardService{

    private final BoardMapper boardMapper;

    @Override
    public List<BoardDTO> getList(){
        return boardMapper.getList()
                .stream().map(BoardDTO::of)
                .toList();
    }

    @Override
    public BoardDTO get(Long no){
        return BoardDTO.of(boardMapper.get(no));    // static이라서 클래스명.함수()로 사용가능(객체생성 안해도됨)
    }

    @Override
    public Long create(BoardDTO board){
        BoardVO vo = board.toVo();
        int affectedRows = boardMapper.create(vo);
        log.info("영향받은 row수: {}", affectedRows);
        Long no = vo.getNo();
        return no;
    }

    @Override
    public boolean update(BoardDTO board){
        BoardVO vo = board.toVo();
        int affectedRows = boardMapper.update(vo);
        return affectedRows == 1;
    }

    @Override
    public boolean delete(Long no){
        int affectedrows = boardMapper.delete(no);
        return affectedrows == 1;
    }

}
