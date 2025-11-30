package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 活动实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("activity")
@Schema(description = "活动实体")
public class Activity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "活动ID")
    private Long id;

    /**
     * 所属社团ID
     */
    @TableField("club_id")
    @Schema(description = "所属社团ID")
    private Long clubId;

    /**
     * 发布人ID
     */
    @TableField("publisher_id")
    @Schema(description = "发布人ID")
    private Long publisherId;

    /**
     * 活动标题
     */
    @TableField("title")
    @Schema(description = "活动标题")
    private String title;

    /**
     * 活动内容详情
     */
    @TableField("content")
    @Schema(description = "活动内容详情")
    private String content;

    /**
     * 活动地点
     */
    @TableField("location")
    @Schema(description = "活动地点")
    private String location;

    /**
     * 活动开始时间
     */
    @TableField("start_time")
    @Schema(description = "活动开始时间")
    private LocalDateTime startTime;

    /**
     * 活动结束时间
     */
    @TableField("end_time")
    @Schema(description = "活动结束时间")
    private LocalDateTime endTime;

    /**
     * 报名截止时间
     */
    @TableField("signup_deadline")
    @Schema(description = "报名截止时间")
    private LocalDateTime signupDeadline;

    /**
     * 最大参与人数（NULL=不限）
     */
    @TableField("max_participants")
    @Schema(description = "最大参与人数")
    private Integer maxParticipants;

    /**
     * 当前报名人数
     */
    @TableField("current_participants")
    @Schema(description = "当前报名人数")
    private Integer currentParticipants;

    /**
     * 状态（0=待审核，1=已通过，2=已拒绝，3=已结束）
     */
    @TableField("status")
    @Schema(description = "状态（0=待审核，1=已通过，2=已拒绝，3=已结束）")
    private Integer status;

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

    /**
     * 删除标记（0=未删除，1=已删除）
     */
    @TableField("deleted")
    @TableLogic
    @Schema(description = "删除标记")
    private Integer deleted;
}
