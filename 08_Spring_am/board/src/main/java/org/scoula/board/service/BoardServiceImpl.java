package org.scoula.board.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.scoula.board.domain.BoardVO;
import org.scoula.board.dto.BoardDTO;
import org.scoula.board.mapper.BoardMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service    // 스프링 시작할때 스캔해서 싱글톤으로 만들어줌
@RequiredArgsConstructor    // == @AutoWired  // 👈 롬복이 아래 final 필드를 모아서 생성자를 만들어 줌!
@Log4j2
public class BoardServiceImpl implements BoardService{

//    @Autowired (얘 대신에 @RequiredArgsConstructor 써줬음)
    final private BoardMapper mapper;



    @Override
    public List<BoardDTO> getList() {
        // 전처리하고
        // db처리해달라고 요청
        // db처리 싱글톤 객체를 여기에서 써야함.

        return mapper.getList().stream().map(BoardDTO::of).toList();
        // List<BoardVO> -> Stream<BoardVO> -> Stream<BoardDTO> -> List<BoardDTO> 순서
        // BoardDTO::of -> of()메서드 : VO를 DTO로 바꿔주라고 BoardDTO.java에서 함수 맹글어놨엇음
        // List에는 map기능 사용 불가 -> Stream에서 map사용할수 있어서 stream()이용해서 Stream으로 바꿔줌.
    }

    @Override
    public BoardDTO get(Long no) {
        BoardDTO board = BoardDTO.of(mapper.get(no));
        return null;
    }

    @Override
    public void create(BoardDTO board) {
        BoardVO vo = board.toVO();
        mapper.create(vo);  // DTO에서 VO로 바뀐 vo를 갖다가 mapper.create()에 넣어서 insert문 실행돼서 tbl_board에 추가 해줌
        board.setNo(vo.getNo());    // vo(db에서 받아왔으니까 vo사용)에서 받아온 PK를 DTO의 PK로 설정
    }

    @Override
    public boolean update(BoardDTO board) {
        return false;
    }

    @Override
    public boolean delete(Long no) {
        return false;
    }
}




