package com.qliu.funlife.service;

import com.qliu.funlife.dto.UserLoginDTO;
import com.qliu.funlife.entity.User;


public interface UserService {

    public void getUser();

    public User get();

    void userLogin(UserLoginDTO userInfo);


}
