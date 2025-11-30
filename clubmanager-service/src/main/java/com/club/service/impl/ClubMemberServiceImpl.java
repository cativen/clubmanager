package com.club.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.club.common.constant.MessageConstants;
import com.club.common.constant.StatusConstants;
import com.club.common.exception.BusinessException;
import com.club.entity.Club;
import com.club.entity.ClubMember;
import com.club.entity.User;
import com.club.mapper.ClubMapper;
import com.club.mapper.ClubMemberMapper;
import com.club.mapper.UserMapper;
import com.club.service.AuthService;
import com.club.service.ClubMemberService;
import com.club.service.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 社团成员服务实现类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClubMemberServiceImpl implements ClubMemberService {

    private final ClubMemberMapper clubMemberMapper;
    private final ClubMapper clubMapper;
    private final UserMapper userMapper;
    private final AuthService authService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void applyToJoin(Long clubId) {
        Long currentUserId = authService.getCurrentUserId();

        // 验证社团是否存在
        Club club = clubMapper.selectById(clubId);
        if (club == null) {
            throw new BusinessException(MessageConstants.CLUB_NOT_FOUND);
        }

        // 检查是否已是成员
        LambdaQueryWrapper<ClubMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ClubMember::getClubId, clubId)
                .eq(ClubMember::getUserId, currentUserId)
                .in(ClubMember::getStatus, StatusConstants.MEMBER_PENDING, StatusConstants.MEMBER_APPROVED);

        if (clubMemberMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("您已申请或已是该社团成员");
        }

        // 创建申请记录
        ClubMember member = new ClubMember();
        member.setClubId(clubId);
        member.setUserId(currentUserId);
        member.setRoleType(1); // 普通成员
        member.setStatus(StatusConstants.MEMBER_PENDING);

        clubMemberMapper.insert(member);
        log.info("用户申请加入社团，用户ID: {}, 社团ID: {}", currentUserId, clubId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approveMember(Long memberId) {
        ClubMember member = clubMemberMapper.selectById(memberId);
        if (member == null) {
            throw new BusinessException("成员记录不存在");
        }

        member.setStatus(StatusConstants.MEMBER_APPROVED);
        member.setJoinTime(LocalDateTime.now());
        clubMemberMapper.updateById(member);

        // 更新社团成员数
        Club club = clubMapper.selectById(member.getClubId());
        if (club != null) {
            club.setMemberCount(club.getMemberCount() + 1);
            clubMapper.updateById(club);
        }

        log.info("批准成员加入，成员ID: {}", memberId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void rejectMember(Long memberId) {
        ClubMember member = clubMemberMapper.selectById(memberId);
        if (member == null) {
            throw new BusinessException("成员记录不存在");
        }

        member.setStatus(StatusConstants.MEMBER_REJECTED);
        clubMemberMapper.updateById(member);

        log.info("拒绝成员加入，成员ID: {}", memberId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void leaveClub(Long clubId) {
        Long currentUserId = authService.getCurrentUserId();

        LambdaQueryWrapper<ClubMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ClubMember::getClubId, clubId)
                .eq(ClubMember::getUserId, currentUserId)
                .eq(ClubMember::getStatus, StatusConstants.MEMBER_APPROVED);

        ClubMember member = clubMemberMapper.selectOne(wrapper);
        if (member == null) {
            throw new BusinessException("您不是该社团成员");
        }

        // 检查是否是社长
        if (member.getRoleType() == 2) {
            throw new BusinessException("社长不能退出社团，请先转让社长职位");
        }

        clubMemberMapper.deleteById(member.getId());

        // 更新社团成员数
        Club club = clubMapper.selectById(clubId);
        if (club != null && club.getMemberCount() > 0) {
            club.setMemberCount(club.getMemberCount() - 1);
            clubMapper.updateById(club);
        }

        log.info("用户退出社团，用户ID: {}, 社团ID: {}", currentUserId, clubId);
    }

    @Override
    public IPage<UserVO> getClubMembers(Long clubId, int page, int size) {
        Page<ClubMember> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<ClubMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ClubMember::getClubId, clubId)
                .eq(ClubMember::getStatus, StatusConstants.MEMBER_APPROVED)
                .orderByDesc(ClubMember::getJoinTime);

        IPage<ClubMember> memberPage = clubMemberMapper.selectPage(pageParam, wrapper);

        // 转换为UserVO
        return memberPage.convert(member -> {
            User user = userMapper.selectById(member.getUserId());
            if (user == null) {
                return null;
            }

            UserVO vo = new UserVO();
            BeanUtils.copyProperties(user, vo);
            vo.setUserId(user.getId());
            return vo;
        });
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void setPresident(Long clubId, Long userId) {
        // 验证社团和用户是否存在
        Club club = clubMapper.selectById(clubId);
        if (club == null) {
            throw new BusinessException(MessageConstants.CLUB_NOT_FOUND);
        }

        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(MessageConstants.USER_NOT_FOUND);
        }

        // 检查用户是否是社团成员
        LambdaQueryWrapper<ClubMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ClubMember::getClubId, clubId)
                .eq(ClubMember::getUserId, userId)
                .eq(ClubMember::getStatus, StatusConstants.MEMBER_APPROVED);

        ClubMember member = clubMemberMapper.selectOne(wrapper);
        if (member == null) {
            throw new BusinessException("该用户不是社团成员");
        }

        // 将原社长降为普通成员
        LambdaQueryWrapper<ClubMember> presidentWrapper = new LambdaQueryWrapper<>();
        presidentWrapper.eq(ClubMember::getClubId, clubId)
                .eq(ClubMember::getRoleType, 2);
        List<ClubMember> presidents = clubMemberMapper.selectList(presidentWrapper);
        for (ClubMember president : presidents) {
            president.setRoleType(1);
            clubMemberMapper.updateById(president);
        }

        // 设置新社长
        member.setRoleType(2);
        clubMemberMapper.updateById(member);

        // 更新社团社长ID
        club.setPresidentId(userId);
        clubMapper.updateById(club);

        log.info("设置社长成功，社团ID: {}, 新社长ID: {}", clubId, userId);
    }
}
