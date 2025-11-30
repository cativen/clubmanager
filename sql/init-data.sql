-- ============================
-- 社团管理系统初始化数据
-- ============================

USE clubmanager_db;

-- ============================
-- 1. 初始化角色数据
-- ============================
INSERT INTO `role` (`id`, `role_name`, `role_code`, `description`, `status`, `create_time`, `update_time`) VALUES
(1, '系统管理员', 'ADMIN', '拥有系统所有权限', 1, NOW(), NOW()),
(2, '社长', 'PRESIDENT', '社团负责人，管理社团事务', 1, NOW(), NOW()),
(3, '普通学生', 'STUDENT', '普通用户，可以加入社团和报名活动', 1, NOW(), NOW());

-- ============================
-- 2. 初始化用户数据
-- ============================
-- 密码均为：admin123 / student123（BCrypt加密）
INSERT INTO `user` (`id`, `username`, `password`, `nickname`, `email`, `phone`, `gender`, `status`, `create_time`, `update_time`) VALUES
(1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', 'admin@clubmanager.com', '13800000000', 1, 1, NOW(), NOW()),
(2, 'student', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '张三', 'zhangsan@student.com', '13800000001', 1, 1, NOW(), NOW()),
(3, 'student2', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '李四', 'lisi@student.com', '13800000002', 2, 1, NOW(), NOW());

-- ============================
-- 3. 初始化用户角色关联
-- ============================
INSERT INTO `user_role` (`user_id`, `role_id`, `create_time`, `update_time`) VALUES
(1, 1, NOW(), NOW()),  -- admin → 系统管理员
(2, 3, NOW(), NOW()),  -- student → 普通学生
(3, 3, NOW(), NOW());  -- student2 → 普通学生

-- ============================
-- 4. 初始化社团数据（示例）
-- ============================
INSERT INTO `club` (`id`, `club_name`, `description`, `logo`, `president_id`, `establish_date`, `member_count`, `status`, `create_time`, `update_time`) VALUES
(1, '计算机协会', '专注于编程、算法、人工智能等技术领域的学习和交流', 'https://via.placeholder.com/150', 2, '2024-09-01', 15, 1, NOW(), NOW()),
(2, '篮球社', '组织篮球训练、比赛，提升学生身体素质', 'https://via.placeholder.com/150', 3, '2024-09-10', 20, 1, NOW(), NOW());

-- ============================
-- 5. 初始化社团成员数据
-- ============================
INSERT INTO `club_member` (`club_id`, `user_id`, `role_type`, `join_status`, `join_time`, `create_time`, `update_time`) VALUES
(1, 2, 2, 1, NOW(), NOW(), NOW()),  -- 张三 → 计算机协会社长
(2, 3, 2, 1, NOW(), NOW(), NOW());  -- 李四 → 篮球社社长

-- ============================
-- 6. 初始化活动数据（示例）
-- ============================
INSERT INTO `activity` (`id`, `club_id`, `publisher_id`, `title`, `content`, `location`, `start_time`, `end_time`, `max_participants`, `current_participants`, `status`, `create_time`, `update_time`) VALUES
(1, 1, 2, '编程入门讲座', '面向新生的编程基础讲座，涵盖Python、Java等语言', '教学楼A101', '2025-12-15 14:00:00', '2025-12-15 16:00:00', 50, 0, 1, NOW(), NOW()),
(2, 2, 3, '校园篮球友谊赛', '与兄弟院校进行篮球友谊赛', '体育馆', '2025-12-20 15:00:00', '2025-12-20 17:00:00', 30, 0, 1, NOW(), NOW());

-- ============================
-- 7. 初始化公告数据（示例）
-- ============================
INSERT INTO `announcement` (`id`, `club_id`, `publisher_id`, `title`, `content`, `status`, `create_time`, `update_time`) VALUES
(1, 1, 2, '计算机协会招新通知', '欢迎对编程、算法、AI感兴趣的同学加入我们！', 1, NOW(), NOW()),
(2, 2, 3, '篮球社冬季训练安排', '每周三、周六下午3点在体育馆集合训练', 1, NOW(), NOW());

-- ============================
-- 数据初始化完成
-- ============================
