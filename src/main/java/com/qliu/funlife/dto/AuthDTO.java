package com.qliu.funlife.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthDTO {

    @NotBlank(message = "手机号不能为空")
    private String cellPhone;

    @NotBlank(message = "密码不能为空")
    private String password;
}
