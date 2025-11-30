package com.club.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.common.result.PageResult;
import com.club.common.result.Result;
import com.club.service.ClubMemberService;
import com.club.service.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 社团成员控制器
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Tag(name = "社团成员管理", description = "成员申请、审批、退出相关接口")
@RestController
@RequestMapping("/api/club/member")
@RequiredArgsConstructor
public class ClubMemberController {

    private final ClubMemberService clubMemberService;

    /**
     * 申请加入社团
     */
    @Operation(summary = "申请加入社团", description = "学生申请加入社团")
    @PostMapping("/apply/{clubId}")
    public Result<Void> applyToJoin(
            @Parameter(description = "社团ID") @PathVariable Long clubId) {
        clubMemberService.applyToJoin(clubId);
        return Result.success();
    }

    /**
     * 批准加入申请
     */
    @Operation(summary = "批准加入", description = "社长或管理员批准成员加入")
    @PostMapping("/approve/{memberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PRESIDENT')")
    public Result<Void> approveMember(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        clubMemberService.approveMember(memberId);
        return Result.success();
    }

    /**
     * 拒绝加入申请
     */
    @Operation(summary = "拒绝加入", description = "社长或管理员拒绝成员加入")
    @PostMapping("/reject/{memberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN', 'PRESIDENT')")
    public Result<Void> rejectMember(
            @Parameter(description = "成员ID") @PathVariable Long memberId) {
        clubMemberService.rejectMember(memberId);
        return Result.success();
    }

    /**
     * 退出社团
     */
    @Operation(summary = "退出社团", description = "成员退出社团")
    @PostMapping("/leave/{clubId}")
    public Result<Void> leaveClub(
            @Parameter(description = "社团ID") @PathVariable Long clubId) {
        clubMemberService.leaveClub(clubId);
        return Result.success();
    }

    /**
     * 获取社团成员列表
     */
    @Operation(summary = "成员列表", description = "获取社团成员列表")
    @GetMapping("/list/{clubId}")
    public Result<PageResult<UserVO>> getClubMembers(
            @Parameter(description = "社团ID") @PathVariable Long clubId,
            @Parameter(description = "页码") @RequestParam(defaultValue = "1") int page,
            @Parameter(description = "每页数量") @RequestParam(defaultValue = "10") int size) {

        IPage<UserVO> memberPage = clubMemberService.getClubMembers(clubId, page, size);
        return Result.success(PageResult.build(memberPage));
    }

    /**
     * 设置社长
     */
    @Operation(summary = "设置社长", description = "管理员设置社团社长")
    @PostMapping("/setPresident")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Result<Void> setPresident(
            @Parameter(description = "社团ID") @RequestParam Long clubId,
            @Parameter(description = "用户ID") @RequestParam Long userId) {
        clubMemberService.setPresident(clubId, userId);
        return Result.success();
    }
}
