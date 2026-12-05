package com.qliu.funlife.mapper;

import com.qliu.funlife.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AuthMapper {

    User selectUserByCellPhone(String cellPhone);

    String selectPasswordByCellPhone(String cellPhone);

    void insertUser(User user);
}
