# 🎯 Interview Master - 在线面试题库系统

一个功能完整的在线面试题库平台，支持题目练习、广告变现、数据分析等核心功能。

## 📁 项目结构

```
interview-master/
├── frontend/
│   ├── web/          # C端用户前端 (Vue 3 + TypeScript)
│   └── admin/        # 管理后台 (Vue 3 + Element Plus)
├── backend/          # 后端服务 (Java Spring Boot)
│   └── interview-spider/  # Python爬虫服务
├── sql/              # 数据库脚本
└── docs/             # 项目文档
```

## 🚀 快速启动

### 1. 数据库初始化

```bash
mysql -u root -p < sql/init.sql
```

### 2. 后端服务

```bash
cd backend
# 修改 src/main/resources/application.yml 中的数据库配置
mvn spring-boot:run
# 服务端口: 8080
```

### 3. 前端Web (用户端)

```bash
cd frontend/web
pnpm install
pnpm dev
# 访问: http://localhost:5173
```

### 4. 前端Admin (管理后台)

```bash
cd frontend/admin
pnpm install
pnpm dev
# 访问: http://localhost:5174
```

### 5. 爬虫服务 (可选)

```bash
cd backend/interview-spider
pip install -r requirements.txt
# 手动执行
python main.py --source all
# 或启动定时任务
python main.py --schedule
```

## ✨ 核心功能

### C端用户
- 📝 题目练习 (选择题、编程题、简答题)
- 🏆 排行榜
- 📊 练习记录
- ⭐ 收藏功能
- 💰 积分系统

### 管理后台
- 📈 数据看板
- 👥 用户管理
- 📚 题目审核
- 💹 广告管理
- 🕷️ 爬虫配置

### 爬虫系统
- LeetCode 题目同步
- 牛客网题目同步
- 定时自动更新

## 🛠️ 技术栈

| 模块 | 技术 |
|------|------|
| 前端Web | Vue 3 + TypeScript + Vite |
| 前端Admin | Vue 3 + Element Plus |
| 后端 | Java Spring Boot + MyBatis-Plus |
| 数据库 | MySQL 8.0 |
| 爬虫 | Python 3 + BeautifulSoup |
| 定时任务 | APScheduler |

## 📋 数据库表

- `users` - 用户表
- `questions` - 题目表
- `question_options` - 选择题选项
- `submissions` - 提交记录
- `quiz_records` - 练习记录
- `favorites` - 收藏表
- `categories` - 分类表
- `ads` - 广告表
- `ad_positions` - 广告位表
- `advertisers` - 广告主表

## 🔐 默认账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | admin123 |
| VIP用户 | vipuser | vip123 |
| 普通用户 | test | test123 |

## 📝 API 文档

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册
- `GET /api/auth/me` - 获取当前用户

### 题目接口
- `GET /api/questions` - 题目列表
- `GET /api/questions/{id}` - 题目详情
- `POST /api/questions` - 创建题目
- `PUT /api/questions/{id}/review` - 审核题目

### 管理接口
- `GET /api/admin/users` - 用户列表
- `PUT /api/admin/users/{id}/status` - 更新用户状态
- `GET /api/admin/dashboard` - 数据看板
- `GET /api/admin/ad/statistics` - 广告统计

## 📜 License

MIT License
