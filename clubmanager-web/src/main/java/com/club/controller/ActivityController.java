package com.club.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.common.result.PageResult;
import com.club.common.result.Result;
import com.club.service.ActivityService;
import com.club.service.dto.activity.ActivityCreateDTO;
import com.club.service.vo.ActivityVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 活动控制器
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Tag(name = "活动管理", description = "活动CRUD、报名相关接口")
@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;

    /**
     * 创建活动
     */
    @Operation(summary = "创建活动", description = "社长或管理员创建活动")
    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PRESIDENT')")
    public Result<Long> createActivity(@Validated @RequestBody ActivityCreateDTO dto) {
        Long activityId = activityService.createActivity(dto);
        return Result.success(activityId);
    }

    /**
     * 分页查询活动列表
     */
    @Operation(summary = "活动列表", description = "分页查询活动列表")
    @GetMapping("/list")
    public Result<PageResult<ActivityVO>> getActivityList(
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "社团ID") @RequestParam(required = false) Long clubId,
            @Parameter(description = "状态") @RequestParam(required = false) Integer status) {

        IPage<ActivityVO> activityPage = activityService.getActivityList(page, size, clubId, status);
        return Result.success(PageResult.build(activityPage));
    }

    /**
     * 获取活动详情
     */
    @Operation(summary = "活动详情", description = "获取活动详细信息")
    @GetMapping("/{activityId}")
    public Result<ActivityVO> getActivityDetail(
            @Parameter(description = "活动ID") @PathVariable Long activityId) {
        ActivityVO activity = activityService.getActivityDetail(activityId);
        return Result.success(activity);
    }

    /**
     * 报名活动
     */
    @Operation(summary = "报名活动", description = "用户报名参加活动")
    @PostMapping("/{activityId}/signup")
    public Result<Void> signupActivity(
            @Parameter(description = "活动ID") @PathVariable Long activityId) {
        activityService.signupActivity(activityId);
        return Result.success();
    }

    /**
     * 取消报名
     */
    @Operation(summary = "取消报名", description = "取消活动报名")
    @PostMapping("/{activityId}/cancel")
    public Result<Void> cancelSignup(
            @Parameter(description = "活动ID") @PathVariable Long activityId) {
        activityService.cancelSignup(activityId);
        return Result.success();
    }

    /**
     * 审核活动
     */
    @Operation(summary = "审核活动", description = "管理员审核活动")
    @PostMapping("/{activityId}/approve")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Result<Void> approveActivity(
            @Parameter(description = "活动ID") @PathVariable Long activityId,
            @Parameter(description = "审核状态(1=通过,2=拒绝)") @RequestParam Integer status) {
        activityService.approveActivity(activityId, status);
        return Result.success();
    }

    /**
     * 删除活动
     */
    @Operation(summary = "删除活动", description = "删除活动")
    @DeleteMapping("/{activityId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PRESIDENT')")
    public Result<Void> deleteActivity(
            @Parameter(description = "活动ID") @PathVariable Long activityId) {
        activityService.deleteActivity(activityId);
        return Result.success();
    }
}
