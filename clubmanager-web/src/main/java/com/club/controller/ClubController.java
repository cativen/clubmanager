package com.club.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.common.result.PageResult;
import com.club.common.result.Result;
import com.club.service.ClubService;
import com.club.service.dto.club.ClubCreateDTO;
import com.club.service.vo.ClubVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 社团控制器
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Tag(name = "社团管理", description = "社团CRUD相关接口")
@RestController
@RequestMapping("/api/club")
@RequiredArgsConstructor
public class ClubController {

    private final ClubService clubService;

    /**
     * 创建社团
     */
    @Operation(summary = "创建社团", description = "管理员创建社团")
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Long> createClub(@Validated @RequestBody ClubCreateDTO dto) {
        Long clubId = clubService.createClub(dto);
        return Result.success("创建成功", clubId);
    }

    /**
     * 社团列表
     */
    @Operation(summary = "社团列表", description = "分页查询社团列表")
    @GetMapping("/list")
    public Result<PageResult<ClubVO>> getClubList(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "关键词") @RequestParam(required = false) String keyword) {
        IPage<ClubVO> clubPage = clubService.getClubList(page, size, keyword);
        return Result.success(PageResult.build(clubPage));
    }

    /**
     * 社团详情
     */
    @Operation(summary = "社团详情", description = "查询社团详细信息")
    @GetMapping("/{id}")
    public Result<ClubVO> getClubDetail(@PathVariable Long id) {
        ClubVO clubVO = clubService.getClubDetail(id);
        return Result.success(clubVO);
    }

    /**
     * 删除社团
     */
    @Operation(summary = "删除社团", description = "管理员删除社团")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Result<Void> deleteClub(@PathVariable Long id) {
        clubService.deleteClub(id);
        return Result.success("删除成功", null);
    }
}
