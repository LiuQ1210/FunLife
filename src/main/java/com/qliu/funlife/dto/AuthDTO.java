package com.qliu.funlife.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthDTO {

    @NotBlank
    private String cellPhone;

    @NotBlank(message = "密码不能为空")
    private String password;
}
