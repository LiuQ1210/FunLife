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
    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    @Override
    public Result<Map<String, String>> authLogin(AuthDTO authDTO) {
        // 1. 验证手机号或密码是否正确
        User user = authMapper.selectUserByCellPhone(authDTO.getCellPhone());
        if(user == null){
            return Result.fail("手机号或密码错误");
        }
        String goalPassword = authMapper.selectPasswordByCellPhone(authDTO.getCellPhone());
        if(!passwordEncoder.matches(authDTO.getPassword(), goalPassword)) {
            return Result.fail("手机号或密码错误");
        }
        String token = jwtUtil.generateToken(user.getUsername());
        return Result.success(Map.of("token", token));
    }
    @Override
    public Result<Map<String, String>> authRegister(AuthDTO authDTO) {
        String bcryptPassword = passwordEncoder.encode(authDTO.getPassword());
        User user = new User();
        user.setCellPhone(authDTO.getCellPhone());
        log.debug("User: CellPhone: {}", user.getCellPhone());
        user.setPassword(bcryptPassword);
        // 随机生成用户名
        user.setUsername("user" + System.currentTimeMillis());
        authMapper.insertUser(user);
        String token = jwtUtil.generateToken(authDTO.getCellPhone());
        return Result.success(Map.of("token", token));
    }

    @Override
    public Result<Void> authLogout(String header) {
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
