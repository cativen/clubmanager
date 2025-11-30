package com.club.common.exception;

import lombok.Getter;

/**
 * 认证异常类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Getter
public class AuthException extends RuntimeException {

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误信息
     */
    private final String message;

    /**
     * 构造方法
     */
    public AuthException(String message) {
        super(message);
        this.code = 401;
        this.message = message;
    }

    /**
     * 构造方法（自定义错误码）
     */
    public AuthException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }
}
