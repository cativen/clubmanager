-- ============================
-- 社团管理系统数据库初始化脚本
-- 数据库版本：MySQL 8.0+
-- 字符集：utf8mb4
-- ============================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS clubmanager_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE clubmanager_db;

-- ============================
-- 1. 用户表
-- ============================
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码（加密）',
  `nickname` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `avatar` VARCHAR(255) DEFAULT NULL COMMENT '头像URL',
  `gender` TINYINT DEFAULT 0 COMMENT '性别（0=未知，1=男，2=女）',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态（0=禁用，1=正常）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '删除标记（0=未删除，1=已删除）',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户表';

-- ============================
-- 2. 角色表
-- ============================
DROP TABLE IF EXISTS `role`;
CREATE TABLE `role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` VARCHAR(50) NOT NULL COMMENT '角色名称',
  `role_code` VARCHAR(50) NOT NULL COMMENT '角色编码',
  `description` VARCHAR(200) DEFAULT NULL COMMENT '角色描述',
  `sort` INT DEFAULT 0 COMMENT '排序',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='角色表';

-- 初始化角色数据
INSERT INTO `role` (`id`, `role_name`, `role_code`, `description`, `sort`) VALUES
(1, '系统管理员', 'ADMIN', '拥有所有系统权限', 1),
(2, '社长', 'PRESIDENT', '社团负责人，管理社团和活动', 2),
(3, '普通学生', 'STUDENT', '普通注册用户', 3);

-- ============================
-- 3. 用户角色关联表
-- ============================
DROP TABLE IF EXISTS `user_role`;
CREATE TABLE `user_role` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `role_id` BIGINT NOT NULL COMMENT '角色ID',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_role` (`user_id`, `role_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_role_id` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户角色关联表';

-- ============================
-- 4. 社团表
-- ============================
DROP TABLE IF EXISTS `club`;
CREATE TABLE `club` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '社团ID',
  `club_name` VARCHAR(100) NOT NULL COMMENT '社团名称',
  `description` TEXT COMMENT '社团简介',
  `logo` VARCHAR(255) DEFAULT NULL COMMENT '社团Logo URL',
  `president_id` BIGINT DEFAULT NULL COMMENT '社长用户ID',
  `establish_date` DATE DEFAULT NULL COMMENT '成立日期',
  `member_count` INT NOT NULL DEFAULT 0 COMMENT '成员数量',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态（0=停用，1=正常）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '删除标记（0=未删除，1=已删除）',
  PRIMARY KEY (`id`),
  KEY `idx_president` (`president_id`),
  KEY `idx_status` (`status`),
  KEY `idx_create_time` (`create_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='社团表';

-- ============================
-- 5. 社团成员表
-- ============================
DROP TABLE IF EXISTS `club_member`;
CREATE TABLE `club_member` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '成员ID',
  `club_id` BIGINT NOT NULL COMMENT '社团ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `role_type` TINYINT NOT NULL DEFAULT 1 COMMENT '角色类型（1=普通成员，2=社长）',
  `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态（0=待审批，1=已通过，2=已拒绝）',
  `apply_reason` VARCHAR(500) DEFAULT NULL COMMENT '申请理由',
  `reject_reason` VARCHAR(500) DEFAULT NULL COMMENT '拒绝理由',
  `join_time` DATETIME DEFAULT NULL COMMENT '加入时间（审批通过时间）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '删除标记（0=未删除，1=已删除）',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_club_user` (`club_id`, `user_id`, `deleted`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='社团成员表';

-- ============================
-- 6. 活动表
-- ============================
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '活动ID',
  `club_id` BIGINT NOT NULL COMMENT '所属社团ID',
  `publisher_id` BIGINT NOT NULL COMMENT '发布人ID',
  `title` VARCHAR(200) NOT NULL COMMENT '活动标题',
  `content` TEXT COMMENT '活动内容详情',
  `location` VARCHAR(200) DEFAULT NULL COMMENT '活动地点',
  `start_time` DATETIME NOT NULL COMMENT '活动开始时间',
  `end_time` DATETIME NOT NULL COMMENT '活动结束时间',
  `signup_deadline` DATETIME NOT NULL COMMENT '报名截止时间',
  `max_participants` INT DEFAULT NULL COMMENT '最大参与人数（NULL=不限）',
  `current_participants` INT NOT NULL DEFAULT 0 COMMENT '当前报名人数',
  `status` TINYINT NOT NULL DEFAULT 0 COMMENT '状态（0=待审核，1=已通过，2=已拒绝，3=已结束）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '删除标记（0=未删除，1=已删除）',
  PRIMARY KEY (`id`),
  KEY `idx_club_id` (`club_id`),
  KEY `idx_publisher` (`publisher_id`),
  KEY `idx_status` (`status`),
  KEY `idx_start_time` (`start_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='活动表';

-- ============================
-- 7. 活动报名表
-- ============================
DROP TABLE IF EXISTS `activity_signup`;
CREATE TABLE `activity_signup` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '报名ID',
  `activity_id` BIGINT NOT NULL COMMENT '活动ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态（1=已报名，2=已取消）',
  `signup_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '报名时间',
  `checkin_time` DATETIME DEFAULT NULL COMMENT '签到时间',
  `is_checkin` TINYINT NOT NULL DEFAULT 0 COMMENT '是否已签到（0=未签到，1=已签到）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_activity_user` (`activity_id`, `user_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='活动报名表';

-- ============================
-- 8. 公告表
-- ============================
DROP TABLE IF EXISTS `announcement`;
CREATE TABLE `announcement` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `club_id` BIGINT NOT NULL COMMENT '所属社团ID',
  `publisher_id` BIGINT NOT NULL COMMENT '发布人ID',
  `title` VARCHAR(200) NOT NULL COMMENT '公告标题',
  `content` TEXT NOT NULL COMMENT '公告内容',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态（0=下线，1=发布）',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '删除标记（0=未删除，1=已删除）',
  PRIMARY KEY (`id`),
  KEY `idx_club_id` (`club_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='公告表';

-- ============================
-- 9. 登录日志表
-- ============================
DROP TABLE IF EXISTS `log_login`;
CREATE TABLE `log_login` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` BIGINT DEFAULT NULL COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `ip_address` VARCHAR(50) DEFAULT NULL COMMENT '登录IP',
  `user_agent` VARCHAR(500) DEFAULT NULL COMMENT '浏览器信息',
  `login_status` TINYINT NOT NULL DEFAULT 1 COMMENT '登录状态（0=失败，1=成功）',
  `message` VARCHAR(200) DEFAULT NULL COMMENT '提示信息',
  `login_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_login_time` (`login_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='登录日志表';

-- ============================
-- 10. 操作日志表
-- ============================
DROP TABLE IF EXISTS `log_operation`;
CREATE TABLE `log_operation` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` BIGINT DEFAULT NULL COMMENT '操作用户ID',
  `username` VARCHAR(50) DEFAULT NULL COMMENT '用户名',
  `operation` VARCHAR(100) NOT NULL COMMENT '操作类型',
  `method` VARCHAR(200) DEFAULT NULL COMMENT '请求方法',
  `params` TEXT COMMENT '请求参数',
  `result` TEXT COMMENT '返回结果',
  `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态（0=失败，1=成功）',
  `error_msg` TEXT COMMENT '错误信息',
  `operation_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_operation_time` (`operation_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='操作日志表';

-- ============================
-- 初始化测试数据
-- ============================

-- 创建管理员用户（密码：admin123，BCrypt加密）
-- $2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi 对应 admin123
INSERT INTO `user` (`id`, `username`, `password`, `nickname`, `email`, `status`) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '系统管理员', 'admin@example.com', 1);

-- 分配管理员角色
INSERT INTO `user_role` (`user_id`, `role_id`) VALUES (1, 1);

-- ============================
-- 数据库初始化完成
-- ============================
