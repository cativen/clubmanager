package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("log_operation")
@Schema(description = "操作日志实体")
public class LogOperation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日志ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "日志ID")
    private Long id;

    /**
     * 操作用户ID
     */
    @TableField("user_id")
    @Schema(description = "操作用户ID")
    private Long userId;

    /**
     * 用户名
     */
    @TableField("username")
    @Schema(description = "用户名")
    private String username;

    /**
     * 操作类型
     */
    @TableField("operation")
    @Schema(description = "操作类型")
    private String operation;

    /**
     * 请求方法
     */
    @TableField("method")
    @Schema(description = "请求方法")
    private String method;

    /**
     * 请求参数
     */
    @TableField("params")
    @Schema(description = "请求参数")
    private String params;

    /**
     * 返回结果
     */
    @TableField("result")
    @Schema(description = "返回结果")
    private String result;

    /**
     * 状态（0=失败，1=成功）
     */
    @TableField("status")
    @Schema(description = "状态（0=失败，1=成功）")
    private Integer status;

    /**
     * 错误信息
     */
    @TableField("error_msg")
    @Schema(description = "错误信息")
    private String errorMsg;

    /**
     * 操作时间
     */
    @TableField("operation_time")
    @Schema(description = "操作时间")
    private LocalDateTime operationTime;
}
