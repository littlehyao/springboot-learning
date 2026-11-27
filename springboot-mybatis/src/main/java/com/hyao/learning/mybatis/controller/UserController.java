package com.hyao.learning.mybatis.controller;

import com.hyao.learning.mybatis.entity.UserInfo;
import com.hyao.learning.mybatis.mapper.UserInfoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserInfoMapper userInfoMapper;

    @PostMapping("/queryUser")
    public UserInfo queryUser(@RequestBody Map<String, Object> params) {
        Object username = params.get("username");
        return userInfoMapper.queryUserByUsername(username.toString());
    }
}
