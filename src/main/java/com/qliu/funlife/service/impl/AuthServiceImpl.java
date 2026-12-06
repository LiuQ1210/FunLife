package com.qliu.funlife.service.impl;

import com.qliu.funlife.common.RedisComment;
import com.qliu.funlife.common.Result;
import com.qliu.funlife.dto.AuthDTO;
import com.qliu.funlife.entity.User;
import com.qliu.funlife.mapper.AuthMapper;
import com.qliu.funlife.service.AuthService;
import com.qliu.funlife.utils.JWTUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthMapper authMapper;

    @Override
    public Result<Map<String, String>> authLogin(AuthDTO authDTO) {
        // 1. 验证手机号或密码是否正确
        User user = authMapper.selectUserByCellPhone(authDTO.getCellPhone());
        if(user == null){
            return Result.fail(401, "手机号或密码错误");
        }
        if(!passwordEncoder.matches(authDTO.getPassword(), user.getPassword())) {
            return Result.fail(401, "手机号或密码错误");
        }
        if(user.getStatus() != 0){
            return Result.fail(403, "用户状态异常");
        }
        String token = jwtUtil.generateToken(user.getCellPhone());
        return Result.success(Map.of("token", token));
    }
    @Override
    public Result<Map<String, String>> authRegister(AuthDTO authDTO) {
        try {
            User user = authMapper.selectUserByCellPhone(authDTO.getCellPhone());
            if (user != null) {
                return Result.fail(409, "手机号已存在");
            }
            if (authDTO.getPassword() == null || authDTO.getPassword().isEmpty()) {
                return Result.fail(400, "密码不能为空");
            }
            String bcryptPassword = passwordEncoder.encode(authDTO.getPassword());
            User newUser = new User();
            newUser.setCellPhone(authDTO.getCellPhone());
            newUser.setPassword(bcryptPassword);
            // 随机生成用户名
            newUser.setUsername("user" + System.currentTimeMillis());
            authMapper.insertUser(newUser);
        }catch (DuplicateKeyException e) {
            return Result.fail(409, "手机号已存在");
        }
        String token = jwtUtil.generateToken(authDTO.getCellPhone());
        return Result.success(Map.of("token", token));
    }

    @Override
    public Result<Void> authLogout(String header) {
        if (header == null || !header.startsWith("Bearer ")) {
            return Result.fail(401, "未登录或登录已过期");
        }
        String token = header.substring(7);
        Claims claims = jwtUtil.extractClaims(token);
        long ttl = claims.getExpiration().getTime() - System.currentTimeMillis();
        String authKey = RedisComment.AUTH_TOKEN_KEY_PREFIX + token;
        if(ttl > 0){
            stringRedisTemplate.opsForValue().set(authKey, "1", ttl, TimeUnit.MILLISECONDS);
        }
        return Result.success();
    }
}
