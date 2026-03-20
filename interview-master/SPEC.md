# InterviewMaster - 智能面试题库系统

## 1. 项目概述

### 1.1 项目定位
一款面向开发者的智能面试题库平台，支持在线答题、代码编写、广告变现、数据分析等功能。

### 1.2 核心功能
- **题库练习**：支持多语言、多岗位在线答题
- **在线编码**：内置代码编辑器，支持主流语言
- **智能评测**：提交后自动评分并给出详细解答
- **题目征集**：用户可提交题目，后台审核
- **广告系统**：广告位管理、投放策略
- **数据大盘**：用户、题目、运营数据分析

---

## 2. 系统架构

### 2.1 技术栈

| 层级 | 技术选型 | 说明 |
|------|----------|------|
| **前端** | Vue3 + Vite + TypeScript | 响应式管理后台 + SPA用户端 |
| **后端** | Spring Boot 3 + MyBatis-Plus | RESTful API |
| **数据库** | MySQL 8 + Redis | 主数据 + 缓存 |
| **搜索引擎** | Elasticsearch | 题目全文检索 |
| **代码执行** | Docker + 沙箱 | 在线代码运行 |
| **爬虫** | Python + Scrapy | 定时抓取题目 |
| **文件存储** | MinIO / 阿里OSS | 图片/文件存储 |
| **消息队列** | RabbitMQ | 异步任务 |
| **搜索爬取** | Elasticsearch | 题目搜索 |

### 2.2 系统架构图

```
┌─────────────────────────────────────────────────────────────────┐
│                        用户端 (Vue3)                            │
│   /home  /quiz/:id  /practice  /submit  /rankings              │
└─────────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      Nginx 负载均衡                              │
└─────────────────────────────────────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        ▼                     ▼                     ▼
┌───────────────┐    ┌───────────────┐    ┌───────────────┐
│  用户端 API   │    │  管理后台 API │    │  代码执行服务  │
│  :8081        │    │  :8082        │    │  :8083        │
└───────────────┘    └───────────────┘    └───────────────┘
        │                     │                     │
        └─────────────────────┼─────────────────────┘
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      Spring Cloud Gateway                        │
│                      (API 网关 + 鉴权)                            │
└─────────────────────────────────────────────────────────────────┘
                              │
        ┌─────────────────────┼─────────────────────┐
        ▼                     ▼                     ▼
┌───────────────┐    ┌───────────────┐    ┌───────────────┐
│  用户服务     │    │  题目服务     │    │  广告服务     │
│  - 登录注册   │    │  - CRUD       │    │  - 广告位管理 │
│  - 用户画像   │    │  - 搜索       │    │  - 投放策略   │
│  - 做题记录   │    │  - 推荐       │    │  - 收益统计   │
└───────────────┘    └───────────────┘    └───────────────┘
        │                     │                     │
        ▼                     ▼                     ▼
┌─────────────────────────────────────────────────────────────────┐
│                     MySQL 8 + Redis + ES                         │
└─────────────────────────────────────────────────────────────────┘
```

---

## 3. 数据库设计

### 3.1 ER 图

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│    用户       │────▶│   用户做题记录 │◀────│    题目       │
│   users      │     │ quiz_records │     │  questions   │
└──────────────┘     └──────────────┘     └──────────────┘
       │                    │                    │
       │                    │                    ▼
       │                    │            ┌──────────────┐
       │                    │            │   题目选项    │
       │                    │            │question_opts │
       │                    │            └──────────────┘
       │                    │                    │
       │                    ▼                    ▼
       │             ┌──────────────┐     ┌──────────────┐
       │             │   题目收藏    │     │   代码答案    │
       │             │  favorites    │     │code_answers  │
       │             └──────────────┘     └──────────────┘
       │
       ▼
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│   题目提交    │────▶│   用户提交    │────▶│   管理员审核  │
│user_submits  │     │ user_reports │     │   audits     │
└──────────────┘     └──────────────┘     └──────────────┘
```

### 3.2 核心表结构

```sql
-- 用户表
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    avatar VARCHAR(500),
    phone VARCHAR(20),
    role TINYINT DEFAULT 1 COMMENT '1:普通用户 2:VIP 3:管理员',
    status TINYINT DEFAULT 1 COMMENT '1:正常 2:禁用',
    total_score INT DEFAULT 0 COMMENT '总积分',
    total_time INT DEFAULT 0 COMMENT '总练习时长(秒)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
);

-- 题目分类表
CREATE TABLE categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '分类名称: Java/Python/Go',
    parent_id BIGINT DEFAULT 0 COMMENT '父分类ID',
    type VARCHAR(20) NOT NULL COMMENT 'language:语言 position:岗位 difficulty:难度',
    sort_order INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 题目表
CREATE TABLE questions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL COMMENT '题目描述',
    content_html TEXT COMMENT 'HTML格式内容',
    type TINYINT NOT NULL COMMENT '1:选择题 2:编程题 3:简答题',
    difficulty TINYINT NOT NULL COMMENT '1:简单 2:中等 3:困难',
    answer TEXT COMMENT '答案解析',
    answer_html TEXT COMMENT 'HTML格式答案',
    code_template VARCHAR(2000) COMMENT '编程题代码模板',
    code_language VARCHAR(50) COMMENT '支持语言: java,python,go,js',
    test_cases TEXT COMMENT '测试用例 JSON',
    score INT DEFAULT 10 COMMENT '分值',
    source VARCHAR(100) COMMENT '来源: leetcode牛客原创',
    tags VARCHAR(500) COMMENT '标签: 数组,链表,算法',
    view_count INT DEFAULT 0,
    submit_count INT DEFAULT 0,
    correct_count INT DEFAULT 0,
    like_count INT DEFAULT 0,
    is_original TINYINT DEFAULT 1 COMMENT '1:原创 2:转载',
    status TINYINT DEFAULT 1 COMMENT '1:待审核 2:已发布 3:已下架',
    created_by BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_type (type),
    INDEX idx_difficulty (difficulty),
    INDEX idx_status (status),
    INDEX idx_created (created_at),
    FULLTEXT idx_title_content (title, content)
);

-- 题目-分类关联表
CREATE TABLE question_category (
    question_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    PRIMARY KEY (question_id, category_id)
);

-- 题目选项表(选择题)
CREATE TABLE question_options (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    question_id BIGINT NOT NULL,
    option_key VARCHAR(10) NOT NULL COMMENT 'A/B/C/D',
    option_content VARCHAR(500) NOT NULL,
    is_correct TINYINT DEFAULT 0 COMMENT '1:正确 0:错误',
    INDEX idx_question (question_id)
);

-- 用户做题记录表
CREATE TABLE quiz_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    answer_text TEXT COMMENT '用户答案',
    code_text TEXT COMMENT '用户代码',
    is_correct TINYINT COMMENT '1:正确 2:错误 3:运行超时',
    score DECIMAL(5,2) COMMENT '得分',
    time_spent INT COMMENT '用时(秒)',
    submit_type TINYINT DEFAULT 1 COMMENT '1:练习 2:考试 3:挑战',
    ip_address VARCHAR(50),
    user_agent VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_user (user_id),
    INDEX idx_question (question_id),
    INDEX idx_user_question (user_id, question_id)
);

-- 题目收藏表
CREATE TABLE favorites (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_question (user_id, question_id)
);

-- 用户提交题目表
CREATE TABLE user_submissions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    answer TEXT COMMENT '参考答案',
    category_id BIGINT COMMENT '建议分类',
    difficulty TINYINT COMMENT '建议难度',
    status TINYINT DEFAULT 1 COMMENT '1:待审核 2:已采纳 3:未通过',
    reviewer_id BIGINT,
    review_remark VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reviewed_at TIMESTAMP,
    INDEX idx_user (user_id),
    INDEX idx_status (status)
);

-- 题目评论表
CREATE TABLE comments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    question_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    parent_id BIGINT DEFAULT 0 COMMENT '父评论ID',
    content TEXT NOT NULL,
    like_count INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_question (question_id)
);

-- 积分记录表
CREATE TABLE score_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    type VARCHAR(20) NOT NULL COMMENT 'earn:获得 spend:消耗',
    source VARCHAR(50) NOT NULL COMMENT 'daily:每日签到 quiz:答题 correct:答对',
    score INT NOT NULL,
    balance INT NOT NULL COMMENT '余额',
    description VARCHAR(200),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 广告位表
CREATE TABLE ad_positions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) NOT NULL UNIQUE COMMENT '位置代码: home_banner, quiz_side',
    name VARCHAR(100) NOT NULL COMMENT '位置名称',
    description VARCHAR(200),
    width INT,
    height INT,
    default_price DECIMAL(10,2) COMMENT '默认单价(元/天)',
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 广告主表
CREATE TABLE advertisers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(100) NOT NULL,
    contact_user VARCHAR(50),
    contact_phone VARCHAR(20),
    contact_email VARCHAR(100),
    balance DECIMAL(10,2) DEFAULT 0 COMMENT '账户余额',
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 广告创意表
CREATE TABLE ads (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    advertiser_id BIGINT NOT NULL,
    title VARCHAR(100) NOT NULL,
    type TINYINT NOT NULL COMMENT '1:图片 2:文字 3:视频',
    content TEXT COMMENT '广告内容/图片URL',
    link_url VARCHAR(500) COMMENT '跳转链接',
    start_date DATE,
    end_date DATE,
    daily_budget DECIMAL(10,2) COMMENT '每日预算',
    total_budget DECIMAL(10,2) COMMENT '总预算',
    click_count INT DEFAULT 0,
    show_count INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:待审核 2:投放中 3:暂停 4:过期',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_dates (start_date, end_date)
);

-- 广告投放记录表
CREATE TABLE ad_delivery_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ad_id BIGINT NOT NULL,
    position_code VARCHAR(50) NOT NULL,
    user_id BIGINT COMMENT '如果已登录',
    ip_address VARCHAR(50),
    click_url VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_ad (ad_id),
    INDEX idx_position (position_code),
    INDEX idx_created (created_at)
);

-- 爬虫题目来源表
CREATE TABLE question_sources (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '来源名称: LeetCode, 牛客',
    base_url VARCHAR(500) NOT NULL,
    api_url VARCHAR(500),
    cookie TEXT COMMENT '登录cookie',
    parse_rule TEXT COMMENT '解析规则JSON',
    crawl_interval INT DEFAULT 86400 COMMENT '抓取间隔(秒)',
    last_crawl_time TIMESTAMP,
    status TINYINT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 4. 功能模块详解

### 4.1 用户端功能

#### 4.1.1 首页模块
- 轮播图广告位
- 热门分类快捷入口
- 每日一题推荐
- 排行榜入口
- VIP 推广区

#### 4.1.2 题库练习模块
```
功能流程：
1. 选择分类（语言 + 岗位 + 难度）
2. 题目列表（支持筛选、搜索、排序）
3. 进入答题页面
4. 选择/编程作答
5. 提交答案
6. 查看解析和评分
7. 记录本次答题

题型支持：
- 选择题：单选/多选，实时判断
- 编程题：在线代码编辑器，测试用例验证
- 简答题：文本输入，参考答案对比
```

#### 4.1.3 在线代码编辑器
```
技术选型：Monaco Editor (VSCode 同款)

功能特性：
- 语法高亮（30+语言）
- 自动补全
- 代码格式化
- 主题切换
- 一键运行
- 预设代码模板

代码执行：
- Docker 沙箱隔离
- 支持语言：Java, Python, Go, JavaScript, C++
- 超时限制：5秒
- 内存限制：256MB
```

#### 4.1.4 排行榜模块
- 总积分排行
- 正确率排行
- 连续打卡排行
- 月度榜单

#### 4.1.5 用户中心
- 个人信息
- 做题记录统计
- 错题本
- 收藏夹
- 积分明细
- 题目投稿记录

---

### 4.2 管理后台功能

#### 4.2.1 工作台
```
统计卡片：
- 今日新增用户
- 今日做题次数
- 今日广告点击
- 今日收益

趋势图：
- 7天用户增长趋势
- 7天做题趋势
- 7天广告收益趋势

待办事项：
- 待审核题目 (X条)
- 待审核投稿 (X条)
- 待审核广告 (X条)
```

#### 4.2.2 用户分析
```
维度：
- 用户规模：总用户、日活、月活、新增
- 用户质量：付费率、留存率、活跃度
- 用户画像：年龄、性别、地域（需采集）
- 用户行为：做题偏好、时间分布

图表：
- 用户增长曲线
- 用户活跃热力图
- 用户来源渠道
- 用户设备分布
```

#### 4.2.3 题目分析
```
数据指标：
- 总题库量
- 各分类题量分布
- 各难度题量分布
- 题目正确率分布
- 高频错题 TOP50
- 高频考点分析

功能：
- 题目质量评分
- 题目难度校准
- 题目去重检测
```

#### 4.2.4 广告管理系统
```
功能模块：
1. 广告位管理
   - 创建广告位
   - 设置尺寸和价格
   - 配置投放规则

2. 广告主管理
   - 广告主入驻
   - 账户充值
   - 消费明细

3. 广告投放
   - 创建广告创意
   - 设置投放策略
   - 审核广告内容

4. 数据报表
   - 展现量、点击量、点击率
   - 每日收益报表
   - 广告主消费报表
```

#### 4.2.5 题目管理
```
功能列表：
- 题目列表（支持筛选、搜索）
- 新建题目（富文本编辑器）
- 编辑题目
- 题目预览
- 题目审核
- 批量导入（Excel模板）
- 题目标签管理
- 来源管理

题型编辑：
- 选择题：选项ABCD、正确答案设置
- 编程题：代码模板、测试用例、判题逻辑
```

---

## 5. 爬虫系统设计

### 5.1 架构设计
```
┌─────────────────────────────────────────────────────┐
│                   Scheduler (定时任务)                │
│                   每天 8:00 自动执行                  │
└─────────────────────────────────────────────────────┘
                         │
                         ▼
┌─────────────────────────────────────────────────────┐
│              SourceManager (来源管理)                 │
│   支持配置: LeetCode, 牛客, 赛码网, 程序员大本营      │
└─────────────────────────────────────────────────────┘
                         │
          ┌──────────────┼──────────────┐
          ▼              ▼              ▼
    ┌───────────┐  ┌───────────┐  ┌───────────┐
    │ LeetCode  │  │ 牛客网    │  │ 其他来源  │
    │  爬虫     │  │  爬虫     │  │  爬虫     │
    └───────────┘  └───────────┘  └───────────┘
          │              │              │
          └──────────────┼──────────────┘
                         ▼
              ┌─────────────────────┐
              │  Parser (解析器)     │
              │  去重 + 格式化      │
              └─────────────────────┘
                         │
                         ▼
              ┌─────────────────────┐
              │  Storage (存储)     │
              │  写入题目待审表     │
              └─────────────────────┘
                         │
                         ▼
              ┌─────────────────────┐
              │  Notification      │
              │  通知管理员审核     │
              └─────────────────────┘
```

### 5.2 支持的爬取来源
| 来源 | 难度 | 题量/天 | 说明 |
|------|------|---------|------|
| LeetCode 中文站 | ⭐⭐⭐ | 5-10 | 每日热题 |
| 牛客网 | ⭐⭐ | 10-20 | 面经真题 |
| 赛码网 | ⭐⭐ | 5-10 | 名企真题 |
| CodeTop | ⭐⭐⭐ | 3-5 | 高频面试题 |

---

## 6. 广告系统设计

### 6.1 广告位布局
```
┌─────────────────────────────────────────────────────┐
│                   首页                               │
│  ┌─────────────────────────────────────────────┐   │
│  │              Banner 轮播广告 (1920x400)        │   │
│  └─────────────────────────────────────────────┘   │
│                                                     │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐ │
│  │   侧边栏     │  │   题库列表   │  │   侧边栏     │ │
│  │  固定广告    │  │             │  │   推荐广告    │ │
│  │  (200x300)  │  │             │  │  (200x300)  │ │
│  └─────────────┘  └─────────────┘  └─────────────┘ │
└─────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────┐
│                   答题页                             │
│  ┌───────────────────────────┐  ┌─────────────────┐ │
│  │                           │  │    顶部广告     │ │
│  │       题目区域              │  │   (728x90)     │ │
│  │                           │  ├─────────────────┤ │
│  │                           │  │    侧边栏广告    │ │
│  ├───────────────────────────┤  │   (300x250)    │ │
│  │      代码编辑器             │  │                 │ │
│  │                           │  │                 │ │
│  └───────────────────────────┘  └─────────────────┘ │
└─────────────────────────────────────────────────────┘
```

### 6.2 广告定价策略
| 广告位 | 尺寸 | 形式 | 单价(元/天) | 最低投放 |
|--------|------|------|-------------|----------|
| 首页Banner | 1920x400 | 图片/视频 | 500 | 3天 |
| 题库侧边栏 | 200x300 | 图片 | 200 | 1天 |
| 答题页顶部 | 728x90 | 图片 | 300 | 2天 |
| 答题页侧边 | 300x250 | 图片 | 250 | 2天 |
| 结果页弹窗 | 弹出 | 图片 | 1000 | 1天 |

---

## 7. API 接口设计

### 7.1 用户端 API

```
认证模块：
POST   /api/auth/register        # 注册
POST   /api/auth/login           # 登录
POST   /api/auth/logout           # 登出
GET    /api/auth/currentUser     # 获取当前用户

题库模块：
GET    /api/categories           # 获取分类树
GET    /api/questions            # 题目列表(分页)
GET    /api/questions/:id        # 题目详情
POST   /api/questions/search     # 搜索题目
GET    /api/questions/random     # 随机一题

答题模块：
POST   /api/quiz/submit          # 提交答案
GET    /api/quiz/records         # 答题记录
GET    /api/quiz/statistics      # 答题统计

用户模块：
GET    /api/user/profile          # 个人信息
PUT    /api/user/profile          # 更新信息
GET    /api/user/favorites        # 收藏列表
POST   /api/user/favorites        # 添加收藏
DELETE /api/user/favorites/:id   # 取消收藏
GET    /api/user/wrong-questions  # 错题本
GET    /api/user/rankings         # 排行榜

投稿模块：
POST   /api/submissions           # 提交题目
GET    /api/submissions           # 我的投稿
```

### 7.2 管理后台 API

```
管理认证：
POST   /api/admin/login           # 管理员登录

工作台：
GET    /api/admin/dashboard/summary    # 统计摘要
GET    /api/admin/dashboard/trend      # 趋势数据

用户管理：
GET    /api/admin/users             # 用户列表
GET    /api/admin/users/:id         # 用户详情
PUT    /api/admin/users/:id/status  # 禁用/启用

题目管理：
GET    /api/admin/questions         # 题目列表
POST   /api/admin/questions         # 新建题目
PUT    /api/admin/questions/:id     # 编辑题目
DELETE /api/admin/questions/:id    # 删除题目
PUT    /api/admin/questions/:id/publish  # 发布
GET    /api/admin/questions/pending # 待审核列表
PUT    /api/admin/questions/:id/review  # 审核

广告管理：
GET    /api/admin/ad/positions      # 广告位列表
POST   /api/admin/ad/positions      # 创建广告位
GET    /api/admin/advertisers       # 广告主列表
POST   /api/admin/advertisers       # 添加广告主
GET    /api/admin/ads               # 广告列表
POST   /api/admin/ads                # 创建广告
PUT    /api/admin/ads/:id            # 编辑广告
GET    /api/admin/ad/report         # 广告报表

爬虫管理：
GET    /api/admin/spider/sources    # 来源列表
POST   /api/admin/spider/sources    # 添加来源
POST   /api/admin/spider/trigger    # 手动触发爬取
GET    /api/admin/spider/logs       # 爬取日志
```

---

## 8. 项目工程结构

```
interview-master/
├── frontend/                      # Vue3 前端
│   ├── admin/                     # 管理后台
│   │   ├── src/
│   │   │   ├── api/               # API 接口
│   │   │   ├── components/        # 公共组件
│   │   │   ├── layouts/          # 布局组件
│   │   │   ├── router/           # 路由
│   │   │   ├── stores/           # Pinia 状态
│   │   │   ├── utils/            # 工具函数
│   │   │   ├── views/            # 页面
│   │   │   │   ├── dashboard/    # 工作台
│   │   │   │   ├── user/         # 用户分析
│   │   │   │   ├── question/     # 题目管理
│   │   │   │   ├── ad/           # 广告管理
│   │   │   │   └── system/       # 系统设置
│   │   │   └── App.vue
│   │   └── package.json
│   │
│   ├── web/                       # 用户端
│   │   ├── src/
│   │   │   ├── api/
│   │   │   ├── components/
│   │   │   ├── composables/      # 组合式函数
│   │   │   ├── router/
│   │   │   ├── stores/
│   │   │   ├── utils/
│   │   │   ├── views/
│   │   │   │   ├── home/         # 首页
│   │   │   │   ├── quiz/         # 答题
│   │   │   │   ├── practice/     # 练习
│   │   │   │   ├── rank/         # 排行
│   │   │   │   └── user/         # 个人中心
│   │   │   ├── components/       # 组件
│   │   │   │   ├── CodeEditor/   # 代码编辑器
│   │   │   │   ├── QuestionCard/
│   │   │   │   └── AdBanner/
│   │   │   └── App.vue
│   │   └── package.json
│   │
│   └── package.json              # Pnpm workspace
│
├── backend/                      # Spring Boot 后端
│   ├── interview-api/            # API 模块
│   │   └── src/main/java/
│   │       └── com/interview/api/
│   │           ├── controller/    # 控制器
│   │           ├── config/       # 配置
│   │           ├── filter/       # 过滤器
│   │           └── interceptor/   # 拦截器
│   │
│   ├── interview-common/          # 通用模块
│   │   └── src/main/java/
│   │       └── com/interview/common/
│   │           ├── entity/        # 实体
│   │           ├── dto/           # 数据传输对象
│   │           ├── vo/            # 视图对象
│   │           ├── enums/         # 枚举
│   │           ├── exception/     # 异常
│   │           └── util/          # 工具
│   │
│   ├── interview-user/            # 用户服务
│   ├── interview-question/        # 题目服务
│   ├── interview-ad/             # 广告服务
│   ├── interview-executor/        # 代码执行服务
│   │
│   └── interview-spider/          # 爬虫服务
│       └── src/main/java/
│           └── com/interview/spider/
│               ├── scheduler/     # 定时任务
│               ├── crawler/       # 爬虫
│               └── parser/       # 解析器
│
├── sql/                          # 数据库脚本
│   ├── init.sql                  # 初始化脚本
│   └── migration/                # 增量脚本
│
├── docker/                       # Docker 配置
│   ├── docker-compose.yml
│   ├── mysql/
│   ├── redis/
│   └── nginx/
│
├── docs/                         # 文档
│   ├── API.md                    # 接口文档
│   ├── DEPLOY.md                # 部署文档
│   └── GUIDE.md                 # 开发指南
│
├── SPEC.md                       # 本文档
└── README.md
```

---

## 9. 开发计划

### Phase 1: 基础架构 (2周)
- [ ] 项目脚手架搭建
- [ ] 数据库设计
- [ ] 基础CRUD开发
- [ ] 用户认证系统

### Phase 2: 核心功能 (3周)
- [ ] 题库模块开发
- [ ] 在线答题功能
- [ ] 代码编辑器集成
- [ ] 代码执行服务

### Phase 3: 管理后台 (2周)
- [ ] 工作台开发
- [ ] 用户分析模块
- [ ] 题目管理模块
- [ ] 广告管理模块

### Phase 4: 高级功能 (2周)
- [ ] 爬虫系统开发
- [ ] 广告投放系统
- [ ] 数据分析报表

### Phase 5: 优化上线 (1周)
- [ ] 性能优化
- [ ] 安全加固
- [ ] 部署上线

**预计总工期：10周**

---

## 10. 参考竞品

| 产品 | 优点 | 借鉴点 |
|------|------|--------|
| LeetCode | 题库质量高、代码体验好 | 代码执行、测试用例 |
| 牛客网 | 社区活跃、面经丰富 | 用户投稿、广告变现 |
| 赛码网 | 界面简洁、分类清晰 | 题库分类管理 |

---

*文档版本: v1.0*
*最后更新: 2026-03-20*
