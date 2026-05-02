package com.calligraphy.controller.admin;

import com.calligraphy.common.Result;
import com.calligraphy.entity.SysAdmin;
import com.calligraphy.service.SysAdminService;
import com.calligraphy.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminLoginController {

    @Autowired
    private SysAdminService adminService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginDTO dto) {
        SysAdmin admin = adminService.login(dto.getUsername(), dto.getPassword());
        if (admin == null) {
            return Result.error(401, "用户名或密码错误");
        }
        String token = jwtUtil.generateToken(admin.getId(), admin.getUsername(), "admin");
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        Map<String, Object> adminInfo = new HashMap<>();
        adminInfo.put("id", admin.getId());
        adminInfo.put("username", admin.getUsername());
        adminInfo.put("nickname", admin.getNickname());
        adminInfo.put("avatar", admin.getAvatar());
        data.put("adminInfo", adminInfo);
        return Result.success("登录成功", data);
    }

    @GetMapping("/info")
    public Result<?> getAdminInfo(HttpServletRequest request) {
        Integer adminId = (Integer) request.getAttribute("userId");
        SysAdmin admin = adminService.getById(adminId);
        if (admin == null) {
            return Result.error(404, "管理员不存在");
        }
        admin.setPassword(null);
        return Result.success(admin);
    }

    /**
     * 更新管理员个人信息
     */
    @PutMapping("/profile")
    public Result<?> updateProfile(HttpServletRequest request, @RequestBody ProfileDTO dto) {
        Integer adminId = (Integer) request.getAttribute("userId");
        SysAdmin admin = adminService.getById(adminId);
        if (admin == null) {
            return Result.error(404, "管理员不存在");
        }
        
        // 更新允许修改的字段
        if (StringUtils.hasText(dto.getNickname())) {
            admin.setNickname(dto.getNickname());
        }
        if (dto.getAvatar() != null) {
            admin.setAvatar(dto.getAvatar());
        }
        if (dto.getEmail() != null) {
            admin.setEmail(dto.getEmail());
        }
        if (dto.getPhone() != null) {
            admin.setPhone(dto.getPhone());
        }
        
        adminService.updateById(admin);
        admin.setPassword(null);
        return Result.success("更新成功", admin);
    }

    /**
     * 修改密码
     */
    @PutMapping("/password")
    public Result<?> updatePassword(HttpServletRequest request, @RequestBody PasswordDTO dto) {
        Integer adminId = (Integer) request.getAttribute("userId");
        SysAdmin admin = adminService.getById(adminId);
        if (admin == null) {
            return Result.error(404, "管理员不存在");
        }
        
        // 验证旧密码
        if (!admin.getPassword().equals(dto.getOldPassword())) {
            return Result.error(400, "原密码错误");
        }
        
        // 验证新密码
        if (!StringUtils.hasText(dto.getNewPassword()) || dto.getNewPassword().length() < 6) {
            return Result.error(400, "新密码长度不能少于6位");
        }
        
        admin.setPassword(dto.getNewPassword());
        adminService.updateById(admin);
        return Result.success("密码修改成功", null);
    }

    @Data
    static class LoginDTO {
        private String username;
        private String password;
    }

    @Data
    static class ProfileDTO {
        private String nickname;
        private String avatar;
        private String email;
        private String phone;
    }

    @Data
    static class PasswordDTO {
        private String oldPassword;
        private String newPassword;
    }
}
