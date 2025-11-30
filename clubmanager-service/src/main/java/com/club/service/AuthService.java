package com.club.service;

import com.club.service.dto.auth.LoginRequest;
import com.club.service.dto.auth.LoginResponse;
import com.club.service.dto.auth.RegisterRequest;

/**
 * 认证服务接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
public interface AuthService {

    /**
     * 用户登录
     *
     * @param request 登录请求
     * @return 登录响应（包含Token和用户信息）
     */
    LoginResponse login(LoginRequest request);

    /**
     * 用户注册
     *
     * @param request 注册请求
     * @return 用户ID
     */
    Long register(RegisterRequest request);

    /**
     * 获取当前登录用户ID
     *
     * @return 用户ID
     */
    Long getCurrentUserId();

    /**
     * 获取当前登录用户名
     *
     * @return 用户名
     */
    String getCurrentUsername();
}
