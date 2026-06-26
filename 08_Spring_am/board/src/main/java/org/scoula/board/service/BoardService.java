package org.scoula.board.service;

import org.scoula.board.dto.BoardDTO;

import java.util.List;

public interface BoardService {
    // MyBatis용 인터페이스(BoardMapper)에 정의된 메서드는 다 만들어줘야함
    // mybatis 처리하기 전 전처리/후처리 용도


    public List<BoardDTO> getList();
    public BoardDTO get(Long no);
    public void create(BoardDTO board);
    public boolean update(BoardDTO board);
    public boolean delete(Long no);
}
