package org.scoula.board.domain;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data // 게터세터등등..
@NoArgsConstructor // 기본생성자
@AllArgsConstructor // 전체생성자
@Builder
public class BoardVO
{
    private Long no;
    private String title;
    private String content;
    private String writer;
    private Date regDate;
    private Date updateDate;
}
