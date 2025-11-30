package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 活动报名实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("activity_signup")
@Schema(description = "活动报名实体")
public class ActivitySignup implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 报名ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "报名ID")
    private Long id;

    /**
     * 活动ID
     */
    @TableField("activity_id")
    @Schema(description = "活动ID")
    private Long activityId;

    /**
     * 用户ID
     */
    @TableField("user_id")
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 状态（1=已报名，2=已取消）
     */
    @TableField("status")
    @Schema(description = "状态（1=已报名，2=已取消）")
    private Integer status;

    /**
     * 报名时间
     */
    @TableField("signup_time")
    @Schema(description = "报名时间")
    private LocalDateTime signupTime;

    /**
     * 签到时间
     */
    @TableField("checkin_time")
    @Schema(description = "签到时间")
    private LocalDateTime checkinTime;

    /**
     * 是否已签到（0=未签到，1=已签到）
     */
    @TableField("is_checkin")
    @Schema(description = "是否已签到")
    private Integer isCheckin;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}
