package org.scoula.mapper;

import org.apache.ibatis.annotations.Select;

public interface TimeMapper {

    @Select("SELECT sysdate()")
    public String getTime();

    // sql문만 db테이블별로 따로 xml파일로 만들어서 관리
    public String getTime2();

}
