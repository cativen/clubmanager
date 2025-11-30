package com.club.service.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 社团视图对象
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@Schema(description = "社团信息")
public class ClubVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "社团ID")
    private Long clubId;

    @Schema(description = "社团名称")
    private String clubName;

    @Schema(description = "社团简介")
    private String description;

    @Schema(description = "社团Logo")
    private String logo;

    @Schema(description = "社长ID")
    private Long presidentId;

    @Schema(description = "社长姓名")
    private String presidentName;

    @Schema(description = "成立日期")
    private LocalDate establishDate;

    @Schema(description = "成员数量")
    private Integer memberCount;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
