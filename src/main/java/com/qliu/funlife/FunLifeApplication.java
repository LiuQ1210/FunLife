package com.qliu.funlife;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.qliu.funlife.mapper")
public class FunLifeApplication {

    public static void main(String[] args) {
        SpringApplication.run(FunLifeApplication.class, args);
    }

}
