package com.club.service.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 活动视图对象
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@Schema(description = "活动信息")
public class ActivityVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "活动ID")
    private Long activityId;

    @Schema(description = "社团ID")
    private Long clubId;

    @Schema(description = "社团名称")
    private String clubName;

    @Schema(description = "发布人ID")
    private Long publisherId;

    @Schema(description = "发布人姓名")
    private String publisherName;

    @Schema(description = "活动标题")
    private String title;

    @Schema(description = "活动内容")
    private String content;

    @Schema(description = "活动地点")
    private String location;

    @Schema(description = "开始时间")
    private LocalDateTime startTime;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "报名截止时间")
    private LocalDateTime signupDeadline;

    @Schema(description = "最大人数")
    private Integer maxParticipants;

    @Schema(description = "当前人数")
    private Integer currentParticipants;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "是否已报名")
    private Boolean isSignedUp;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
