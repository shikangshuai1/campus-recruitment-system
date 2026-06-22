# 🎓 校园招聘系统

基于 **Spring Boot + Vue + Element UI + MyBatis** 的校园招聘管理平台，支持学生、企业和管理员三种角色，实现岗位发布、简历投递、用户管理等核心功能。

## ✨ 功能模块

| 角色 | 功能 |
|------|------|
| **学生** | 注册登录、个人档案管理（教育经历/获奖/项目经验）、简历投递、查看岗位、申请记录 |
| **企业** | 注册登录、企业信息维护、发布招聘岗位、查看/处理简历 |
| **管理员** | 用户管理、岗位审核与管理 |

## 🛠 技术栈

### 后端

- **Spring Boot 2.7** — 主框架
- **MyBatis** — ORM 持久层
- **MySQL** — 关系型数据库
- **FastJSON** — JSON 序列化

### 前端

- **Vue 2.6** — 渐进式框架
- **Vue Router 3** — 前端路由
- **Element UI 2** — 组件库
- **Axios** — HTTP 请求

## 📁 项目结构

```
CampusManage/
├── Campus/                     # 后端 Spring Boot 项目
│   ├── src/main/java/com/nynu/campus/
│   │   ├── controller/         # 接口控制器
│   │   │   ├── JobApplicationController.java
│   │   │   ├── JobPostController.java
│   │   │   ├── ResumeController.java
│   │   │   ├── StuAwardController.java
│   │   │   ├── StuProfileController.java
│   │   │   └── UserController.java
│   │   ├── entity/             # 数据实体
│   │   │   ├── CompanyInfo.java
│   │   │   ├── JobApplication.java
│   │   │   ├── JobPost.java
│   │   │   ├── StuAward.java
│   │   │   ├── StuEducation.java
│   │   │   ├── StuProfile.java
│   │   │   ├── StuProject.java
│   │   │   └── SysUser.java
│   │   └── mapper/             # MyBatis Mapper 接口
│   └── src/main/resources/
│       └── application.yml     # 应用配置
├── vue/campus-ui/              # 前端 Vue 项目
│   └── src/
│       ├── views/              # 页面视图
│       │   ├── Login.vue       # 登录
│       │   ├── Register.vue    # 注册
│       │   ├── Home.vue        # 首页
│       │   ├── JobList.vue     # 岗位列表
│       │   ├── JobAdd.vue      # 发布岗位
│       │   ├── Profile.vue     # 个人档案
│       │   ├── ResumeHandle.vue # 简历处理
│       │   ├── MyApplyList.vue  # 我的申请
│       │   ├── AdminJob.vue    # 岗位管理
│       │   ├── AdminUser.vue   # 用户管理
│       │   ├── CompanyProfile.vue # 企业资料
│       │   └── UserList.vue    # 用户列表
│       ├── router/index.js     # 路由配置
│       └── main.js             # 入口文件
└── campus-job.sql              # 数据库初始化脚本
```

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- MySQL 5.7+
- Node.js 14+
- Maven 3.6+

### 1. 数据库

在 MySQL 中创建数据库并导入初始化脚本：

```sql
CREATE DATABASE IF NOT EXISTS `campus-job` DEFAULT CHARSET utf8mb4;
USE `campus-job`;
SOURCE campus-job.sql;
```

### 2. 后端启动

```bash
cd Campus
mvn spring-boot:run
```

默认运行在 `http://localhost:8080`

### 3. 前端启动

```bash
cd vue/campus-ui
npm install
npm run serve
```

默认运行在 `http://localhost:8081`

## 📌 配置说明

数据库连接信息在 `Campus/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus-job
    username: root
    password: root
```

请根据本地环境修改数据库用户名和密码。

## 📝 毕设说明

本项目为南阳师范学院（NYNU）计算机专业毕业设计项目，旨在为高校提供一个校园招聘管理平台，连接学生与企业，简化求职与招聘流程。

---

> 仅供学习交流使用
