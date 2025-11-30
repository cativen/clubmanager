package com.club.controller;

import com.club.common.result.Result;
import com.club.service.AuthService;
import com.club.service.dto.auth.LoginRequest;
import com.club.service.dto.auth.LoginResponse;
import com.club.service.dto.auth.RegisterRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Tag(name = "认证管理", description = "用户登录、注册相关接口")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * 用户登录
     */
    @Operation(summary = "用户登录", description = "用户名密码登录，返回JWT Token")
    @PostMapping("/login")
    public Result<LoginResponse> login(@Validated @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return Result.success("登录成功", response);
    }

    /**
     * 用户注册
     */
    @Operation(summary = "用户注册", description = "学生用户自主注册")
    @PostMapping("/register")
    public Result<Long> register(@Validated @RequestBody RegisterRequest request) {
        Long userId = authService.register(request);
        return Result.success("注册成功", userId);
    }

    /**
     * 用户退出
     */
    @Operation(summary = "用户退出", description = "退出登录")
    @PostMapping("/logout")
    public Result<Void> logout() {
        // JWT是无状态的，前端删除Token即可
        return Result.success("退出成功", null);
    }

    /**
     * 获取当前用户信息
     */
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户的基本信息")
    @GetMapping("/current")
    public Result<Long> getCurrentUser() {
        Long userId = authService.getCurrentUserId();
        return Result.success(userId);
    }

    public static void main(String[] args) {
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        String admin123 = bCryptPasswordEncoder.encode("admin123");
        System.out.println(admin123);
    }
}
