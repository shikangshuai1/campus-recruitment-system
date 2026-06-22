/*
 Navicat Premium Dump SQL

 Source Server         : SSM
 Source Server Type    : MySQL
 Source Server Version : 80013 (8.0.13)
 Source Host           : localhost:3306
 Source Schema         : campus-job

 Target Server Type    : MySQL
 Target Server Version : 80013 (8.0.13)
 File Encoding         : 65001

 Date: 07/05/2026 16:43:43
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for company_info
-- ----------------------------
DROP TABLE IF EXISTS `company_info`;
CREATE TABLE `company_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '关联sys_user表的id(企业账号)',
  `company_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '企业名称',
  `industry` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属行业',
  `scale` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司规模(例如：1000人以上)',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '公司地址',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '公司简介',
  `contact_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系人电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '企业信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of company_info
-- ----------------------------
INSERT INTO `company_info` VALUES (1, 4, '阿里巴巴集团', '互联网/电子商务', '10000人以上', '浙江省杭州市余杭区文一西路969号', '全球知名的科技公司...', '0571-85022088', '119@163.cn');
INSERT INTO `company_info` VALUES (2, 5, '腾讯科技', '互联网/游戏', '10000人以上', '广东省深圳市南山区深南大道10000号', '领先的互联网增值服务提供商...', '0755-86013388', '112@qq.com');
INSERT INTO `company_info` VALUES (3, 1004, '美团', '互联网', '10000人以上', '深圳', '全球领先企业', '123456', '1100@163.com');
INSERT INTO `company_info` VALUES (4, 1001, '饿了吗', '外卖', '10000人以上', '深圳', '发展前途无限', '123456', '123456789@Gmail.com');

-- ----------------------------
-- Table structure for job_application
-- ----------------------------
DROP TABLE IF EXISTS `job_application`;
CREATE TABLE `job_application`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `student_id` bigint(20) NOT NULL COMMENT '关联sys_user(学生)的id',
  `job_id` bigint(20) NOT NULL COMMENT '关联job_post的id',
  `company_id` bigint(20) NOT NULL COMMENT '冗余字段：企业ID，方便查询',
  `status` tinyint(4) NULL DEFAULT 0 COMMENT '投递状态：0-待查看, 1-已查看, 2-邀请面试, 3-已拒绝',
  `apply_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '投递时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '简历投递/申请记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job_application
-- ----------------------------
INSERT INTO `job_application` VALUES (1, 2, 1, 1, 0, '2025-12-26 08:30:00');
INSERT INTO `job_application` VALUES (2, 3, 3, 2, 1, '2025-12-26 09:15:00');
INSERT INTO `job_application` VALUES (3, 1000, 4, 1001, 4, '2026-03-01 13:53:46');
INSERT INTO `job_application` VALUES (4, 1000, 5, 1001, 3, '2026-03-01 14:18:31');
INSERT INTO `job_application` VALUES (5, 2, 2, 1, 0, '2026-03-01 15:09:49');
INSERT INTO `job_application` VALUES (6, 1000, 6, 1001, 4, '2026-03-01 15:25:56');
INSERT INTO `job_application` VALUES (7, 1000, 7, 4, 1, '2026-03-01 19:57:33');
INSERT INTO `job_application` VALUES (8, 2, 7, 4, 4, '2026-03-01 19:57:51');
INSERT INTO `job_application` VALUES (9, 1002, 7, 4, 0, '2026-03-01 20:15:18');
INSERT INTO `job_application` VALUES (10, 1000, 8, 1001, 3, '2026-03-02 19:25:18');
INSERT INTO `job_application` VALUES (11, 1000, 9, 1001, 0, '2026-03-02 19:28:37');
INSERT INTO `job_application` VALUES (12, 1000, 19, 1001, 0, '2026-03-04 12:47:43');
INSERT INTO `job_application` VALUES (13, 1000, 17, 1001, 4, '2026-03-04 20:59:02');
INSERT INTO `job_application` VALUES (14, 1000, 20, 1004, 0, '2026-03-09 13:26:04');
INSERT INTO `job_application` VALUES (15, 1000, 18, 1001, 4, '2026-03-13 10:41:11');
INSERT INTO `job_application` VALUES (16, 1002, 18, 1001, 1, '2026-03-17 20:48:07');
INSERT INTO `job_application` VALUES (17, 1000, 15, 1001, 4, '2026-03-17 20:54:41');
INSERT INTO `job_application` VALUES (18, 1005, 22, 1001, 0, '2026-05-06 10:28:17');

-- ----------------------------
-- Table structure for job_favorite
-- ----------------------------
DROP TABLE IF EXISTS `job_favorite`;
CREATE TABLE `job_favorite`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `student_id` bigint(20) NOT NULL COMMENT '关联sys_user(学生)的id',
  `job_id` bigint(20) NOT NULL COMMENT '关联job_post的id',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '职位收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job_favorite
-- ----------------------------
INSERT INTO `job_favorite` VALUES (1, 2, 2, '2025-12-26 20:00:00');

-- ----------------------------
-- Table structure for job_post
-- ----------------------------
DROP TABLE IF EXISTS `job_post`;
CREATE TABLE `job_post`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `company_id` bigint(20) NOT NULL COMMENT '关联company_info的id',
  `job_title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '职位名称',
  `job_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '全职' COMMENT '职位类型(全职/实习)',
  `salary_range` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '薪资范围(如: 15k-25k)',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '工作地点',
  `requirement` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '职位要求及描述',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-已下架, 1-招聘中',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '职位信息发布表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of job_post
-- ----------------------------
INSERT INTO `job_post` VALUES (4, 1001, '宇宙飞船驾驶员', '全职', '100K', '木星', '胆子大', 1, '2026-03-01 13:25:12');
INSERT INTO `job_post` VALUES (5, 1001, '图书管理员', '全职', '3k-5k', '河南', '有耐心', 1, '2026-03-01 14:08:51');
INSERT INTO `job_post` VALUES (11, 1001, 'web前端工程师', '全职', '20-20k', '西安', '硕士及以上', 1, '2026-03-02 22:15:56');
INSERT INTO `job_post` VALUES (12, 1001, '测试工程师', '实习', '1-2k', '海南', '专科及以上', 1, '2026-03-02 22:17:09');
INSERT INTO `job_post` VALUES (13, 1001, '测试工程师', '实习', '1-3k', '河北', '专科及以上', 1, '2026-03-02 22:17:53');
INSERT INTO `job_post` VALUES (14, 1001, '助理软件工程师', '全职', '本科及以上', '杭州', '本科及以上', 1, '2026-03-02 22:18:16');
INSERT INTO `job_post` VALUES (15, 1001, '助理算法工程师（视觉图像处理）', '实习', '2-4k', '上海', '数学类、计算机类', 1, '2026-03-02 22:19:06');
INSERT INTO `job_post` VALUES (16, 1001, '嵌入式软件工程师', '实习', '8-12k', '全国', '计算机科学与技术 软件工程 网络工程 ', 1, '2026-03-02 22:19:57');
INSERT INTO `job_post` VALUES (17, 1001, '软件售前工程师', '全职', '4-9k', '内蒙', '计算机科学与技术', 1, '2026-03-02 22:20:43');
INSERT INTO `job_post` VALUES (18, 1001, '现场技术支持助理工程师', '全职', '5-8k', '全国', '机械、电气、计算机、软件类专业', 1, '2026-03-02 22:21:23');
INSERT INTO `job_post` VALUES (20, 1004, '美团运营', '全职', '1-2k', '深圳', '吃苦耐劳', 1, '2026-03-04 14:14:22');
INSERT INTO `job_post` VALUES (22, 1001, 'java', '实习', '3k', '南阳', '吃苦耐佬', 1, '2026-05-06 10:27:44');

-- ----------------------------
-- Table structure for stu_award
-- ----------------------------
DROP TABLE IF EXISTS `stu_award`;
CREATE TABLE `stu_award`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `award_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '奖项名称',
  `award_date` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '获奖时间',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '奖项描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户获奖经历表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of stu_award
-- ----------------------------
INSERT INTO `stu_award` VALUES (1, 2, '蓝桥杯全国软件和信息技术专业人才大赛一等奖', '2025-12-29 00:00:00', 'Java软件开发大学A组省级一等奖');
INSERT INTO `stu_award` VALUES (4, 2, '阿斯顿', '2026-03', '');
INSERT INTO `stu_award` VALUES (5, 1000, '国家励志奖学金', '2026-02', '颜值与实力并存的美男子');
INSERT INTO `stu_award` VALUES (6, 1000, '国家相声演员', '2026-02', '著名相声住处人');
INSERT INTO `stu_award` VALUES (8, 1000, '奖学金', '2026-03', '简简单单');

-- ----------------------------
-- Table structure for stu_education
-- ----------------------------
DROP TABLE IF EXISTS `stu_education`;
CREATE TABLE `stu_education`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `school_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学校名称',
  `major` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '专业名称',
  `degree` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学历(本科,硕士,专科等)',
  `start_date` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '入学时间',
  `end_date` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '毕业时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户学历信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of stu_education
-- ----------------------------
INSERT INTO `stu_education` VALUES (1, 2, '清华大学', '计算机科学与技术', '本科', '2020-09-01', '2024-07-01');
INSERT INTO `stu_education` VALUES (2, 3, '北京大学', '软件工程', '硕士', '2021-09-01', '2024-07-01');
INSERT INTO `stu_education` VALUES (3, 1000, '南阳师范学院', '软件工程', '本科', '2024', '2026');
INSERT INTO `stu_education` VALUES (5, 1000, '牛津大学', 'ai', '大专', '2020', '2024');
INSERT INTO `stu_education` VALUES (6, 1000, '剑桥大学', 'ai', '硕士', '2026', '2029');

-- ----------------------------
-- Table structure for stu_profile
-- ----------------------------
DROP TABLE IF EXISTS `stu_profile`;
CREATE TABLE `stu_profile`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '关联sys_user表的id',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `gender` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '男' COMMENT '性别',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户基本信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of stu_profile
-- ----------------------------
INSERT INTO `stu_profile` VALUES (1, 2, '张三', '男', '13800138000', 'zhangsan@qq.com', '2025-12-27 10:00:00');
INSERT INTO `stu_profile` VALUES (2, 3, '李四', '女', '13900139000', 'lisi@qq.com', '2025-12-27 10:00:00');
INSERT INTO `stu_profile` VALUES (3, 1000, '小三', '男', '21321321', '123213123', '2026-03-04 20:57:45');
INSERT INTO `stu_profile` VALUES (4, 1001, '网易', '男', '1232131231', '1232132@Gmail.com', '2026-03-11 13:52:28');
INSERT INTO `stu_profile` VALUES (5, 4, '阿里巴巴', '女', '111000', 'Alibaba@163.com', '2026-03-11 13:52:31');
INSERT INTO `stu_profile` VALUES (6, 1002, '小四', '女', '2134124324', '123721687', '2026-03-01 20:15:33');

-- ----------------------------
-- Table structure for stu_project
-- ----------------------------
DROP TABLE IF EXISTS `stu_project`;
CREATE TABLE `stu_project`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL,
  `project_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目名称',
  `project_role` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '担任角色',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '项目描述及职责',
  `start_date` date NULL DEFAULT NULL COMMENT '开始时间',
  `end_date` date NULL DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户项目经历表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of stu_project
-- ----------------------------
INSERT INTO `stu_project` VALUES (1, 2, '就业引航平台', '后端开发', '使用SpringBoot+Vue开发的校园招聘系统...', '2023-08-01', '2023-11-01');
INSERT INTO `stu_project` VALUES (2, 1000, '美团外卖', '后端工程师', '负责美团核心代码', NULL, NULL);
INSERT INTO `stu_project` VALUES (3, 1000, '饿了吗', '负责核心代码端', '保密', NULL, NULL);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名(账号)',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `role_type` tinyint(4) NOT NULL DEFAULT 1 COMMENT '角色权限：0-管理员, 1-普通用户(学生), 2-企业用户',
  `status` tinyint(4) NULL DEFAULT 1 COMMENT '状态：0-禁用, 1-正常',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1006 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '123456', 0, 1, '2025-12-04 10:00:00');
INSERT INTO `sys_user` VALUES (2, 'student1', '123456', 1, 1, '2025-12-04 11:00:00');
INSERT INTO `sys_user` VALUES (3, 'student2', '123456', 1, 1, '2025-12-04 12:00:00');
INSERT INTO `sys_user` VALUES (4, 'company_alibaba', '123456', 2, 1, '2025-12-04 13:00:00');
INSERT INTO `sys_user` VALUES (5, 'company_tencent', '123456', 2, 1, '2025-12-04 14:00:00');
INSERT INTO `sys_user` VALUES (1000, 'test01', '123456', 1, 1, '2026-03-01 12:58:54');
INSERT INTO `sys_user` VALUES (1001, 'hr_test', '123', 2, 1, '2026-03-01 13:24:25');
INSERT INTO `sys_user` VALUES (1002, 'test02', '123', 1, 1, '2026-03-01 20:15:09');
INSERT INTO `sys_user` VALUES (1004, 'hr_test02', '123', 2, 1, '2026-03-04 13:31:24');
INSERT INTO `sys_user` VALUES (1005, 'test03', '123', 1, 1, '2026-03-12 22:32:47');

SET FOREIGN_KEY_CHECKS = 1;
