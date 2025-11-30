package com.club.common.constant;

/**
 * 状态常量
 *
 * @author 开发团队
 * @date 2025-11-30
 */
public class StatusConstants {

    /**
     * 用户状态 - 禁用
     */
    public static final Integer USER_DISABLED = 0;

    /**
     * 用户状态 - 正常
     */
    public static final Integer USER_NORMAL = 1;

    /**
     * 社团成员状态 - 待审批
     */
    public static final Integer MEMBER_PENDING = 0;

    /**
     * 社团成员状态 - 已通过
     */
    public static final Integer MEMBER_APPROVED = 1;

    /**
     * 社团成员状态 - 已拒绝
     */
    public static final Integer MEMBER_REJECTED = 2;

    /**
     * 活动状态 - 待审核
     */
    public static final Integer ACTIVITY_PENDING = 0;

    /**
     * 活动状态 - 已通过
     */
    public static final Integer ACTIVITY_APPROVED = 1;

    /**
     * 活动状态 - 已拒绝
     */
    public static final Integer ACTIVITY_REJECTED = 2;

    /**
     * 活动状态 - 已结束
     */
    public static final Integer ACTIVITY_FINISHED = 3;

    /**
     * 活动报名状态 - 已报名
     */
    public static final Integer SIGNUP_ACTIVE = 1;

    /**
     * 活动报名状态 - 已取消
     */
    public static final Integer SIGNUP_CANCELLED = 2;

    /**
     * 签到状态 - 未签到
     */
    public static final Integer NOT_CHECKIN = 0;

    /**
     * 签到状态 - 已签到
     */
    public static final Integer CHECKIN = 1;

    /**
     * 登录状态 - 失败
     */
    public static final Integer LOGIN_FAILED = 0;

    /**
     * 登录状态 - 成功
     */
    public static final Integer LOGIN_SUCCESS = 1;
}
