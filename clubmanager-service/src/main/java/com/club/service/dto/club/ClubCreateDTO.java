package com.club.service.dto.club;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * 创建社团DTO
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Data
@Schema(description = "创建社团请求")
public class ClubCreateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "社团名称不能为空")
    @Schema(description = "社团名称", required = true)
    private String clubName;

    @Schema(description = "社团简介")
    private String description;

    @Schema(description = "社团Logo")
    private String logo;

    @NotNull(message = "社长ID不能为空")
    @Schema(description = "社长ID", required = true)
    private Long presidentId;

    @Schema(description = "成立日期")
    private LocalDate establishDate;
}
