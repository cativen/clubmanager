package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 社团实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("club")
@Schema(description = "社团实体")
public class Club implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 社团ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "社团ID")
    private Long id;

    /**
     * 社团名称
     */
    @TableField("club_name")
    @Schema(description = "社团名称")
    private String clubName;

    /**
     * 社团简介
     */
    @TableField("description")
    @Schema(description = "社团简介")
    private String description;

    /**
     * 社团Logo URL
     */
    @TableField("logo")
    @Schema(description = "社团Logo URL")
    private String logo;

    /**
     * 社长用户ID
     */
    @TableField("president_id")
    @Schema(description = "社长用户ID")
    private Long presidentId;

    /**
     * 成立日期
     */
    @TableField("establish_date")
    @Schema(description = "成立日期")
    private LocalDate establishDate;

    /**
     * 成员数量
     */
    @TableField("member_count")
    @Schema(description = "成员数量")
    private Integer memberCount;

    /**
     * 状态（0=停用，1=正常）
     */
    @TableField("status")
    @Schema(description = "状态（0=停用，1=正常）")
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
