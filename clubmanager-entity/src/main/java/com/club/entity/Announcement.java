package com.club.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 公告实体类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@TableName("announcement")
@Schema(description = "公告实体")
public class Announcement implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 公告ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "公告ID")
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
     * 公告标题
     */
    @TableField("title")
    @Schema(description = "公告标题")
    private String title;

    /**
     * 公告内容
     */
    @TableField("content")
    @Schema(description = "公告内容")
    private String content;

    /**
     * 状态（0=下线，1=发布）
     */
    @TableField("status")
    @Schema(description = "状态（0=下线，1=发布）")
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
