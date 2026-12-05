package com.qliu.funlife.mapper;

import com.qliu.funlife.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("select * from user where id = 1")
    User getUser();
}
