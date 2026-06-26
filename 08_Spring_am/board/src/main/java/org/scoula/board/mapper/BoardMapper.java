package org.scoula.board.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Select;
import org.scoula.board.domain.BoardVO;

// db에 필요한 작업을 위해서 추상메서드 미리 만들어놓기
public interface BoardMapper {
    //@Select("select * from tbl_board order by no desc")
    // 예) 전체 리스트를 db에서 검색
    // row하나당 BoardVO에 세팅하고
    // 그 BoardVO를 모두 List에 add
    public List<BoardVO> getList();

    BoardVO get(Long no);

    public void create(BoardVO board);
}
