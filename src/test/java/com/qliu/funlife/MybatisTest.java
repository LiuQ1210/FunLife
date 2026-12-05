package com.qliu.funlife;

import com.qliu.funlife.entity.User;
import com.qliu.funlife.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MybatisTest {

    @Autowired
    private UserService userService;

    @Test
    public void getUser(){
        System.out.println(userService.get());
    }
}
