# Day 8：HTTP 协议与计算机网络基础

> 日期：第2周 第1天 | 目标：掌握 HTTP 协议和网络基础知识

---

## 📖 上午理论学习（2小时）

### 1. HTTP 协议概述 [30min]
- [ ] HTTP 是什么（超文本传输协议）
- [ ] HTTP 工作原理（请求-响应模型）
- [ ] URL 组成（protocol、host、port、path、query）

### 2. HTTP 请求 [45min]
- [ ] 请求行（方法、URL、版本）
- [ ] 请求头（Accept、Content-Type、User-Agent、Cookie）
- [ ] 请求体（GET vs POST）
- [ ] 常见请求方法（GET、POST、PUT、DELETE、HEAD、OPTIONS）

### 3. HTTP 响应 [45min]
- [ ] 响应状态行（版本、状态码、状态信息）
- [ ] 响应头（Content-Type、Set-Cookie、Cache-Control）
- [ ] 响应体
- [ ] 常见状态码（200、301、302、404、500）

---

## 💻 下午实战练习（3小时）

### 练习 1：使用 curl 发送请求 [45min]

```bash
# GET 请求
curl https://httpbin.org/get

# POST 请求
curl -X POST https://httpbin.org/post \
  -H "Content-Type: application/json" \
  -d '{"name": "Tom", "age": 20}'

# 带 Header
curl -X GET https://httpbin.org/headers \
  -H "Authorization: Bearer token123" \
  -H "Accept: application/json"

# 查看详细请求信息
curl -v https://httpbin.org/get
```

**任务**：
- [ ] 安装 curl（macOS/Linux 自带）
- [ ] 练习各种请求方法
- [ ] 观察请求和响应详细信息

---

### 练习 2：使用 Postman 测试 API [60min]

**任务**：
- [ ] 下载安装 Postman
- [ ] 发送 GET 请求测试
- [ ] 发送 POST 请求（JSON、表单）
- [ ] 设置请求头和认证
- [ ] 保存请求到 Collections

---

### 练习 3：理解 Cookie 和 Session [45min]

**Cookie 机制**：
```
客户端                    服务器
   |--- 请求 ----------> |
   |                    创建 Session
   |<-- Set-Cookie --- |
   |  (JSESSIONID)     |
   |--- Cookie -------> |
   |  (JSESSIONID)     |
   |<-- 响应 ---------- |
```

```java
// 服务器端设置 Cookie
Cookie cookie = new Cookie("username", "Tom");
cookie.setMaxAge(7 * 24 * 3600);  // 7天
cookie.setPath("/");
response.addCookie(cookie);

// 服务器端读取 Cookie
Cookie[] cookies = request.getCookies();
if (cookies != null) {
    for (Cookie c : cookies) {
        if ("username".equals(c.getName())) {
            String value = c.getValue();
        }
    }
}
```

**任务**：
- [ ] 理解 Cookie 工作原理
- [ ] 理解 Session 机制
- [ ] 了解 Cookie 和 Session 的区别

---

### 练习 4：TCP/IP 基础知识 [30min]

**理解网络分层**：
```
应用层    → HTTP、FTP、DNS        ← 程序员接触
传输层    → TCP、UDP              ← 连接管理
网络层    → IP                    ← 路由
数据链路层 → MAC 地址             ← 网卡
物理层    → 光纤、电缆
```

**TCP vs UDP**：
| 特性 | TCP | UDP |
|------|-----|-----|
| 连接 | 面向连接 | 无连接 |
| 可靠性 | 可靠 | 不可靠 |
| 速度 | 慢 | 快 |
| 场景 | HTTP、邮件 | 视频、语音 |

**任务**：
- [ ] 理解三次握手
- [ ] 理解四次挥手

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] HTTP 请求和响应格式
- [ ] 常见状态码汇总
- [ ] Cookie 和 Session 区别

---

## ❓ 自测题

1. GET 和 POST 的区别？
2. HTTP 状态码 301 和 302 的区别？
3. Cookie 和 Session 的区别？
4. TCP 和 UDP 的区别？
5. 三次握手的过程？

---

## 📎 参考资料

- 《HTTP 权威指南》
- 菜鸟教程：HTTP 教程
