package com.club.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.club.service.dto.activity.ActivityCreateDTO;
import com.club.service.vo.ActivityVO;

/**
 * 活动服务接口
 *
 * @author 开发团队
 * @date 2025-11-30
 */
public interface ActivityService {

    /**
     * 创建活动
     *
     * @param dto 创建请求
     * @return 活动ID
     */
    Long createActivity(ActivityCreateDTO dto);

    /**
     * 分页查询活动列表
     *
     * @param page 页码
     * @param size 每页数量
     * @param clubId 社团ID（可选）
     * @param status 状态（可选）
     * @return 分页结果
     */
    IPage<ActivityVO> getActivityList(int page, int size, Long clubId, Integer status);

    /**
     * 获取活动详情
     *
     * @param activityId 活动ID
     * @return 活动信息
     */
    ActivityVO getActivityDetail(Long activityId);

    /**
     * 报名活动
     *
     * @param activityId 活动ID
     */
    void signupActivity(Long activityId);

    /**
     * 取消报名
     *
     * @param activityId 活动ID
     */
    void cancelSignup(Long activityId);

    /**
     * 审核活动
     *
     * @param activityId 活动ID
     * @param status 审核状态
     */
    void approveActivity(Long activityId, Integer status);

    /**
     * 删除活动
     *
     * @param activityId 活动ID
     */
    void deleteActivity(Long activityId);
}
