package com.club.service.dto.activity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 创建活动DTO
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@Schema(description = "创建活动请求")
public class ActivityCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "社团ID不能为空")
    @Schema(description = "社团ID", required = true)
    private Long clubId;

    @NotBlank(message = "活动标题不能为空")
    @Schema(description = "活动标题", required = true)
    private String title;

    @Schema(description = "活动内容")
    private String content;

    @Schema(description = "活动地点")
    private String location;

    @NotNull(message = "开始时间不能为空")
    @Schema(description = "开始时间", required = true)
    private LocalDateTime startTime;

    @NotNull(message = "结束时间不能为空")
    @Schema(description = "结束时间", required = true)
    private LocalDateTime endTime;

    @NotNull(message = "报名截止时间不能为空")
    @Schema(description = "报名截止时间", required = true)
    private LocalDateTime signupDeadline;

    @Schema(description = "最大参与人数")
    private Integer maxParticipants;
}
