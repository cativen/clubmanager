package com.club.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.club.common.constant.MessageConstants;
import com.club.common.constant.StatusConstants;
import com.club.common.exception.BusinessException;
import com.club.entity.Activity;
import com.club.entity.ActivitySignup;
import com.club.entity.Club;
import com.club.entity.User;
import com.club.mapper.ActivityMapper;
import com.club.mapper.ActivitySignupMapper;
import com.club.mapper.ClubMapper;
import com.club.mapper.UserMapper;
import com.club.service.ActivityService;
import com.club.service.AuthService;
import com.club.service.dto.activity.ActivityCreateDTO;
import com.club.service.vo.ActivityVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 活动服务实现类
 *
 * @author 开发团队
 * @date 2025-11-30
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ActivityServiceImpl implements ActivityService {

    private final ActivityMapper activityMapper;
    private final ActivitySignupMapper activitySignupMapper;
    private final ClubMapper clubMapper;
    private final UserMapper userMapper;
    private final AuthService authService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createActivity(ActivityCreateDTO dto) {
        Long currentUserId = authService.getCurrentUserId();

        // 验证社团是否存在
        Club club = clubMapper.selectById(dto.getClubId());
        if (club == null) {
            throw new BusinessException(MessageConstants.CLUB_NOT_FOUND);
        }

        // 创建活动
        Activity activity = new Activity();
        BeanUtils.copyProperties(dto, activity);
        activity.setPublisherId(currentUserId);
        activity.setCurrentParticipants(0);
        activity.setStatus(StatusConstants.ACTIVITY_PENDING);

        activityMapper.insert(activity);
        log.info("创建活动成功，活动ID: {}", activity.getId());

        return activity.getId();
    }

    @Override
    public IPage<ActivityVO> getActivityList(int page, int size, Long clubId, Integer status) {
        Page<Activity> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Activity> wrapper = new LambdaQueryWrapper<>();

        if (clubId != null) {
            wrapper.eq(Activity::getClubId, clubId);
        }
        if (status != null) {
            wrapper.eq(Activity::getStatus, status);
        }

        wrapper.orderByDesc(Activity::getCreateTime);

        IPage<Activity> activityPage = activityMapper.selectPage(pageParam, wrapper);

        // 转换为VO
        return activityPage.convert(activity -> {
            ActivityVO vo = new ActivityVO();
            BeanUtils.copyProperties(activity, vo);
            vo.setActivityId(activity.getId());

            // 查询社团名称
            Club club = clubMapper.selectById(activity.getClubId());
            if (club != null) {
                vo.setClubName(club.getClubName());
            }

            // 查询发布人姓名
            User publisher = userMapper.selectById(activity.getPublisherId());
            if (publisher != null) {
                vo.setPublisherName(publisher.getNickname());
            }

            return vo;
        });
    }

    @Override
    public ActivityVO getActivityDetail(Long activityId) {
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            throw new BusinessException(MessageConstants.ACTIVITY_NOT_FOUND);
        }

        ActivityVO vo = new ActivityVO();
        BeanUtils.copyProperties(activity, vo);
        vo.setActivityId(activity.getId());

        // 查询社团名称
        Club club = clubMapper.selectById(activity.getClubId());
        if (club != null) {
            vo.setClubName(club.getClubName());
        }

        // 查询发布人姓名
        User publisher = userMapper.selectById(activity.getPublisherId());
        if (publisher != null) {
            vo.setPublisherName(publisher.getNickname());
        }

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void signupActivity(Long activityId) {
        Long currentUserId = authService.getCurrentUserId();

        // 验证活动是否存在
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            throw new BusinessException(MessageConstants.ACTIVITY_NOT_FOUND);
        }

        // 检查活动状态
        if (!StatusConstants.ACTIVITY_APPROVED.equals(activity.getStatus())) {
            throw new BusinessException("活动未通过审核，无法报名");
        }

        // 检查是否已报名
        LambdaQueryWrapper<ActivitySignup> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActivitySignup::getActivityId, activityId)
                .eq(ActivitySignup::getUserId, currentUserId)
                .eq(ActivitySignup::getStatus, 1);

        if (activitySignupMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("您已报名该活动");
        }

        // 检查人数是否已满
        if (activity.getCurrentParticipants() >= activity.getMaxParticipants()) {
            throw new BusinessException("活动报名人数已满");
        }

        // 创建报名记录
        ActivitySignup signup = new ActivitySignup();
        signup.setActivityId(activityId);
        signup.setUserId(currentUserId);
        signup.setStatus(1);
        //signup.setCheckedIn(0);

        activitySignupMapper.insert(signup);

        // 更新活动参与人数
        activity.setCurrentParticipants(activity.getCurrentParticipants() + 1);
        activityMapper.updateById(activity);

        log.info("用户报名活动成功，用户ID: {}, 活动ID: {}", currentUserId, activityId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelSignup(Long activityId) {
        Long currentUserId = authService.getCurrentUserId();

        // 查询报名记录
        LambdaQueryWrapper<ActivitySignup> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActivitySignup::getActivityId, activityId)
                .eq(ActivitySignup::getUserId, currentUserId)
                .eq(ActivitySignup::getStatus, 1);

        ActivitySignup signup = activitySignupMapper.selectOne(wrapper);
        if (signup == null) {
            throw new BusinessException("未找到报名记录");
        }

        // 取消报名
        signup.setStatus(2);
        activitySignupMapper.updateById(signup);

        // 更新活动参与人数
        Activity activity = activityMapper.selectById(activityId);
        if (activity != null) {
            activity.setCurrentParticipants(activity.getCurrentParticipants() - 1);
            activityMapper.updateById(activity);
        }

        log.info("用户取消报名成功，用户ID: {}, 活动ID: {}", currentUserId, activityId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approveActivity(Long activityId, Integer status) {
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            throw new BusinessException(MessageConstants.ACTIVITY_NOT_FOUND);
        }

        activity.setStatus(status);
        activityMapper.updateById(activity);

        log.info("活动审核完成，活动ID: {}, 状态: {}", activityId, status);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteActivity(Long activityId) {
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) {
            throw new BusinessException(MessageConstants.ACTIVITY_NOT_FOUND);
        }

        activityMapper.deleteById(activityId);
        log.info("删除活动成功，活动ID: {}", activityId);
    }
}
