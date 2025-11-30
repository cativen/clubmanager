package com.club.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.service.vo.UserVO;

/**
 * 社团成员服务接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
public interface ClubMemberService {

    /**
     * 申请加入社团
     *
     * @param clubId 社团ID
     */
    void applyToJoin(Long clubId);

    /**
     * 批准加入申请
     *
     * @param memberId 成员ID
     */
    void approveMember(Long memberId);

    /**
     * 拒绝加入申请
     *
     * @param memberId 成员ID
     */
    void rejectMember(Long memberId);

    /**
     * 退出社团
     *
     * @param clubId 社团ID
     */
    void leaveClub(Long clubId);

    /**
     * 获取社团成员列表
     *
     * @param clubId 社团ID
     * @param page 页码
     * @param size 每页数量
     * @return 成员列表
     */
    IPage<UserVO> getClubMembers(Long clubId, int page, int size);

    /**
     * 设置社长
     *
     * @param clubId 社团ID
     * @param userId 用户ID
     */
    void setPresident(Long clubId, Long userId);
}
