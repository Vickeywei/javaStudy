-- Interview Master 数据库初始化脚本

CREATE DATABASE IF NOT EXISTS interview_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE interview_db;

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    avatar VARCHAR(255),
    role TINYINT DEFAULT 1 COMMENT '1:普通用户 2:VIP 3:管理员',
    status TINYINT DEFAULT 1 COMMENT '1:正常 2:禁用',
    total_score INT DEFAULT 100,
    used_score INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 分类表
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    parent_id BIGINT DEFAULT 0,
    sort_order INT DEFAULT 0,
    type VARCHAR(20) DEFAULT 'category' COMMENT 'language/position/difficulty/category',
    status TINYINT DEFAULT 1 COMMENT '1:正常 2:禁用',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 题目表
CREATE TABLE IF NOT EXISTS questions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    type TINYINT DEFAULT 1 COMMENT '1:选择题 2:编程题 3:简答题',
    difficulty TINYINT DEFAULT 1 COMMENT '1:简单 2:中等 3:困难',
    answer TEXT,
    score INT DEFAULT 10,
    source VARCHAR(50),
    tags VARCHAR(200),
    status TINYINT DEFAULT 1 COMMENT '1:待审核 2:已发布 3:已下架',
    created_by BIGINT,
    submit_count INT DEFAULT 0,
    collect_count INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_difficulty (difficulty),
    INDEX idx_created_by (created_by)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 选择题选项表
CREATE TABLE IF NOT EXISTS question_options (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    question_id BIGINT NOT NULL,
    option_key VARCHAR(10),
    option_content TEXT,
    is_correct TINYINT DEFAULT 0,
    FOREIGN KEY (question_id) REFERENCES questions(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 练习记录表
CREATE TABLE IF NOT EXISTS quiz_records (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    score DOUBLE,
    time_spent INT COMMENT '耗时(秒)',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (question_id) REFERENCES questions(id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 收藏表
CREATE TABLE IF NOT EXISTS favorites (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_question (user_id, question_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (question_id) REFERENCES questions(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 提交记录表
CREATE TABLE IF NOT EXISTS submissions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    code TEXT,
    language INT COMMENT '1:Java 2:Python 3:C++ 4:JavaScript',
    status TINYINT DEFAULT 1 COMMENT '1:待评测 2:通过 3:失败',
    result TEXT,
    score DOUBLE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (question_id) REFERENCES questions(id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 广告位表
CREATE TABLE IF NOT EXISTS ad_positions (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100),
    width INT,
    height INT,
    default_price DECIMAL(10,2),
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 广告主表
CREATE TABLE IF NOT EXISTS advertisers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    company_name VARCHAR(100),
    contact_name VARCHAR(50),
    email VARCHAR(100),
    phone VARCHAR(20),
    balance DECIMAL(10,2) DEFAULT 0,
    status TINYINT DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 广告表
CREATE TABLE IF NOT EXISTS ads (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    advertiser_id BIGINT NOT NULL,
    position_id BIGINT,
    title VARCHAR(200),
    content TEXT,
    link_url VARCHAR(500),
    type TINYINT COMMENT '1:图片 2:文字 3:视频',
    daily_budget DECIMAL(10,2),
    total_budget DECIMAL(10,2),
    show_count INT DEFAULT 0,
    click_count INT DEFAULT 0,
    status TINYINT DEFAULT 1 COMMENT '1:待审核 2:投放中 3:暂停 4:过期',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (advertiser_id) REFERENCES advertisers(id),
    FOREIGN KEY (position_id) REFERENCES ad_positions(id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 爬虫日志表
CREATE TABLE IF NOT EXISTS spider_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    source VARCHAR(50),
    status VARCHAR(20),
    message TEXT,
    questions_count INT DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 积分变动记录表
CREATE TABLE IF NOT EXISTS score_logs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    change_amount INT,
    reason VARCHAR(100),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认管理员
INSERT IGNORE INTO users (username, password, email, role, status) VALUES
('admin', 'admin123', 'admin@example.com', 3, 1),
('vipuser', 'vip123', 'vip@example.com', 2, 1),
('test', 'test123', 'test@example.com', 1, 1);

-- 插入示例分类
INSERT IGNORE INTO categories (name, sort_order) VALUES
('算法', 1),
('数据结构', 2),
('系统设计', 3),
('数据库', 4),
('网络', 5);

-- 插入示例广告位
INSERT IGNORE INTO ad_positions (code, name, width, height, default_price) VALUES
('home_banner', '首页Banner', 750, 200, 100.00),
('sidebar_right', '右侧边栏', 300, 250, 50.00),
('list_top', '列表页顶部', 750, 100, 80.00);

-- 插入示例题目
INSERT IGNORE INTO questions (title, content, type, difficulty, answer, score, source, status, created_by) VALUES
('两数之和', '给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。', 1, 1, 'A,B', 10, 'LeetCode', 2, 1),
('反转链表', '给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。', 2, 2, '', 20, 'LeetCode', 2, 1),
('有效的括号', '给定一个只包括 ''(''，'')''，''{''，''}''，''[''，'']'' 的字符串 s ，判断字符串是否表示一个有效的括号组合。', 1, 2, 'B', 10, 'LeetCode', 2, 1);
