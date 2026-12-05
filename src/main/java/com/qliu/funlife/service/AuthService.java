package com.qliu.funlife.service;

import com.qliu.funlife.common.Result;
import com.qliu.funlife.dto.AuthDTO;

import java.util.Map;

public interface AuthService {


    Result<Map<String, String>> authLogin(AuthDTO authDTO);

    Result<Map<String, String>> authRegister(AuthDTO authDTO);

    Result<Void> authLogout(String header);
}
