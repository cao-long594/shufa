package com.calligraphy.controller;

import com.calligraphy.common.Result;
import com.calligraphy.entity.User;
import com.calligraphy.service.UserService;
import com.calligraphy.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginDTO dto) {
        User user = userService.login(dto.getUsername(), dto.getPassword());
        if (user == null) {
            return Result.error(401, "用户名或密码错误");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), "user");
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("username", user.getUsername());
        userInfo.put("nickname", user.getNickname());
        userInfo.put("avatar", user.getAvatar());
        userInfo.put("email", user.getEmail());
        userInfo.put("phone", user.getPhone());
        userInfo.put("signature", user.getSignature());
        data.put("userInfo", userInfo);
        return Result.success("登录成功", data);
    }

    @PostMapping("/register")
    public Result<?> register(@RequestBody User user) {
        if (userService.existsByUsername(user.getUsername())) {
            return Result.error(400, "用户名已存在");
        }
        user.setStatus(1);
        user.setAvatar("https://picsum.photos/100/100");
        user.setSignature("这个人很懒，什么都没写");
        userService.save(user);
        return Result.success("注册成功", null);
    }

    @GetMapping("/info")
    public Result<?> getUserInfo(HttpServletRequest request) {
        Integer userId = (Integer) request.getAttribute("userId");
        User user = userService.getById(userId);
        if (user == null) {
            return Result.error(404, "用户不存在");
        }
        user.setPassword(null);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result<?> updateUserInfo(HttpServletRequest request, @RequestBody User user) {
        Integer userId = (Integer) request.getAttribute("userId");
        user.setId(userId);
        user.setPassword(null);
        user.setUsername(null);
        userService.updateById(user);
        return Result.success("更新成功", user);
    }

    @Data
    static class LoginDTO {
        private String username;
        private String password;
    }
}
