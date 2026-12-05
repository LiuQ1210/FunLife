package com.qliu.funlife.controller;

import com.qliu.funlife.common.Result;
import com.qliu.funlife.dto.AuthDTO;
import com.qliu.funlife.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public Result<Map<String, String>> authLogin(@RequestBody AuthDTO authDTO) {
        log.info("User login: cellPhone={}, password={}", authDTO.getCellPhone(), authDTO.getPassword());
        return authService.authLogin(authDTO);
    }

    @PostMapping("/logout")
    public Result<Void> authLogout(@RequestHeader("Authorization") String header) {
        log.info("User logout");
        return authService.authLogout(header);
    }

    @PostMapping("/register")
    public Result<Map<String, String>> authRegister(@RequestBody AuthDTO authDTO) {
        log.info("User register: cellPhone={}, password={}", authDTO.getCellPhone(), authDTO.getPassword());
        return authService.authRegister(authDTO);
    }
}
