package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 登录日志实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("log_login")
@Schema(description = "登录日志实体")
public class LogLogin implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日志ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "日志ID")
    private Long id;

    /**
     * 用户ID
     */
    @TableField("user_id")
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 用户名
     */
    @TableField("username")
    @Schema(description = "用户名")
    private String username;

    /**
     * 登录IP
     */
    @TableField("ip_address")
    @Schema(description = "登录IP")
    private String ipAddress;

    /**
     * 浏览器信息
     */
    @TableField("user_agent")
    @Schema(description = "浏览器信息")
    private String userAgent;

    /**
     * 登录状态（0=失败，1=成功）
     */
    @TableField("login_status")
    @Schema(description = "登录状态（0=失败，1=成功）")
    private Integer loginStatus;

    /**
     * 提示信息
     */
    @TableField("message")
    @Schema(description = "提示信息")
    private String message;

    /**
     * 登录时间
     */
    @TableField("login_time")
    @Schema(description = "登录时间")
    private LocalDateTime loginTime;
}
