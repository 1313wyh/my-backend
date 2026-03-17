package com.studyroom.controller;

import com.studyroom.common.Result;
import com.studyroom.entity.User;
import com.studyroom.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        User dbUser = userMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<User>()
                        .eq("username", user.getUsername())
                        .eq("password", user.getPassword())
        );

        if (dbUser == null) {
            return Result.error("用户名或密码错误");
        }

        dbUser.setPassword(null);
        return Result.success(dbUser);
    }

    @GetMapping("/list")
    public Result<List<User>> list() {
        List<User> list = userMapper.selectList(null);
        // 清除每个用户的密码，避免返回给前端
        list.forEach(u -> u.setPassword(null));
        // 添加这一行，返回结果
        return Result.success(list);
    }
}