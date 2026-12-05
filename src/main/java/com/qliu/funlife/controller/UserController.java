package com.qliu.funlife.controller;


import com.qliu.funlife.dto.UserLoginDTO;
import com.qliu.funlife.entity.User;
import com.qliu.funlife.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    public User getUser() {
        return userService.get();
    }

}
