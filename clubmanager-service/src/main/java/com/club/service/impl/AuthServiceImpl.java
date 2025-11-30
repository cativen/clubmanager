package com.club.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.club.common.constant.MessageConstants;
import com.club.common.constant.RoleConstants;
import com.club.common.constant.StatusConstants;
import com.club.common.exception.BusinessException;
import com.club.common.utils.JwtUtils;
import com.club.entity.Role;
import com.club.entity.User;
import com.club.entity.UserRole;
import com.club.mapper.RoleMapper;
import com.club.mapper.UserMapper;
import com.club.mapper.UserRoleMapper;
import com.club.service.AuthService;
import com.club.service.dto.auth.LoginRequest;
import com.club.service.dto.auth.LoginResponse;
import com.club.service.dto.auth.RegisterRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 认证服务实现类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserMapper userMapper;
    private final UserRoleMapper userRoleMapper;
    private final RoleMapper roleMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    /**
     * 用户登录
     */
    @Override
    public LoginResponse login(LoginRequest request) {
        // 根据用户名查询用户
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));

        // 用户不存在
        if (user == null) {
            throw new BusinessException(MessageConstants.LOGIN_ERROR);
        }

        // 用户被禁用
        if (user.getStatus().equals(StatusConstants.USER_DISABLED)) {
            throw new BusinessException("该账号已被禁用");
        }

        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(MessageConstants.LOGIN_ERROR);
        }

        // 查询用户角色
        List<String> roles = getUserRoles(user.getId());

        // 生成Token
        String token = jwtUtils.generateToken(user.getId(), user.getUsername(), String.join(",", roles));

        // 构建用户信息
        LoginResponse.UserInfo userInfo = new LoginResponse.UserInfo(
                user.getId(),
                user.getUsername(),
                user.getNickname(),
                user.getAvatar(),
                roles
        );

        log.info("用户登录成功: username={}", user.getUsername());
        return new LoginResponse(token, userInfo);
    }

    /**
     * 用户注册
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long register(RegisterRequest request) {
        // 检查用户名是否已存在
        Long count = userMapper.selectCount(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, request.getUsername()));
        if (count > 0) {
            throw new BusinessException(MessageConstants.USERNAME_EXISTS);
        }

        // 创建用户
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setNickname(request.getNickname() != null ? request.getNickname() : request.getUsername());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setStatus(StatusConstants.USER_NORMAL);

        userMapper.insert(user);

        // 分配默认角色（普通学生）
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setRoleId(RoleConstants.STUDENT_ROLE_ID);
        userRoleMapper.insert(userRole);

        log.info("用户注册成功: username={}, userId={}", user.getUsername(), user.getId());
        return user.getId();
    }

    /**
     * 获取当前登录用户ID
     */
    @Override
    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof Long) {
            return (Long) authentication.getPrincipal();
        }
        return null;
    }

    /**
     * 获取当前登录用户名
     */
    @Override
    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            return authentication.getName();
        }
        return null;
    }

    /**
     * 获取用户角色列表
     */
    private List<String> getUserRoles(Long userId) {
        List<UserRole> userRoles = userRoleMapper.selectList(new LambdaQueryWrapper<UserRole>()
                .eq(UserRole::getUserId, userId));

        List<Long> roleIds = userRoles.stream()
                .map(UserRole::getRoleId)
                .collect(Collectors.toList());

        if (roleIds.isEmpty()) {
            return List.of();
        }

        List<Role> roles = roleMapper.selectBatchIds(roleIds);
        return roles.stream()
                .map(Role::getRoleCode)
                .collect(Collectors.toList());
    }
}
