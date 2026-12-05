package com.qliu.funlife.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private int id;

    private String username;

    private String cellPhone;

    private String password;

    private int type;

    private int status;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    public int creater;

    public int updater;

    public User(){}
}
