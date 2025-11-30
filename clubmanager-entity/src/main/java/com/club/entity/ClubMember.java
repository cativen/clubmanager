package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 社团成员实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("club_member")
@Schema(description = "社团成员实体")
public class ClubMember implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 成员ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "成员ID")
    private Long id;

    /**
     * 社团ID
     */
    @TableField("club_id")
    @Schema(description = "社团ID")
    private Long clubId;

    /**
     * 用户ID
     */
    @TableField("user_id")
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 角色类型（1=普通成员，2=社长）
     */
    @TableField("role_type")
    @Schema(description = "角色类型（1=普通成员，2=社长）")
    private Integer roleType;

    /**
     * 状态（0=待审批，1=已通过，2=已拒绝）
     */
    @TableField("status")
    @Schema(description = "状态（0=待审批，1=已通过，2=已拒绝）")
    private Integer status;

    /**
     * 申请理由
     */
    @TableField("apply_reason")
    @Schema(description = "申请理由")
    private String applyReason;

    /**
     * 拒绝理由
     */
    @TableField("reject_reason")
    @Schema(description = "拒绝理由")
    private String rejectReason;

    /**
     * 加入时间（审批通过时间）
     */
    @TableField("join_time")
    @Schema(description = "加入时间")
    private LocalDateTime joinTime;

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
