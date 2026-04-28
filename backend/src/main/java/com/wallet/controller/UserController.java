package com.wallet.controller;

import com.wallet.common.Result;
import com.wallet.entity.User;
import com.wallet.store.DataStore;
import com.wallet.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @PostMapping("/login")
    public Result<Map<String, String>> login(@RequestBody User user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return Result.error("用户名或密码不能为空");
        }

        User storedUser = DataStore.getUserByUsername(user.getUsername());
        if (storedUser == null || !storedUser.getPassword().equals(user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        String token = JwtUtil.generateToken(user.getUsername());
        Map<String, String> data = new HashMap<>();
        data.put("token", token);
        data.put("username", user.getUsername());
        return Result.success(data);
    }

    @PostMapping("/logout")
    public Result<String> logout(@RequestAttribute(value = "username", required = false) String username) {
        return Result.success("退出成功");
    }
}