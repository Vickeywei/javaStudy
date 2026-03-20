# 第3周：Spring + Spring Boot 详细学习计划

---

## 📅 Day 15：Spring IoC 容器

### 上午（2h）
- [ ] 理解 IoC（控制反转）和 DI（依赖注入）概念
- [ ] Spring 容器启动流程（BeanFactory vs ApplicationContext）
- [ ] Bean 的生命周期（创建 → 初始化 → 销毁）

### 下午（3h）
- [ ] **练习1**：XML 配置方式创建 Bean
  ```java
  // 创建 UserService、UserDao 接口及实现类
  // 通过 XML 注入依赖
  ```
- [ ] **练习2**：注解方式替代 XML（@Component、@Autowired）
- [ ] **练习3**：Bean 作用域（singleton/prototype）

### 晚间（1h）
- [ ] 阅读 Spring 源码：`AbstractApplicationContext.refresh()`
- [ ] 整理笔记：IoC 核心原理图

---

## 📅 Day 16：Spring AOP 面向切面编程

### 上午（2h）
- [ ] AOP 核心概念（切面、切点、通知、连接点）
- [ ] 动态代理 JDK vs CGLIB 原理
- [ ] Spring AOP 和 AspectJ 区别

### 下午（3h）
- [ ] **练习1**：基于 XML 配置 AOP
  ```java
  // 日志切面：记录方法执行前后
  // 事务切面：自动开启/提交事务
  ```
- [ ] **练习2**：注解方式 @Aspect、@Before、@AfterReturning
- [ ] **练习3**：执行顺序控制（@Order）

### 晚间（1h）
- [ ] 阅读：JdkDynamicAopProxy 源码
- [ ] 手写一个基于 JDK 动态代理的日志框架

---

## 📅 Day 17：Spring Boot 快速入门

### 上午（2h）
- [ ] Spring Boot vs Spring 区别
- [ ] 自动装配原理（@SpringBootApplication、@EnableAutoConfiguration）
- [ ] starter 机制和 pom 依赖传递

### 下午（3h）
- [ ] **练习1**：创建第一个 Spring Boot 项目
  ```bash
  # 使用 Spring Initializr
  # 添加 web、JDBC、MySQL 依赖
  ```
- [ ] **练习2**：自定义 starter
  ```java
  // 创建 hello-spring-boot-starter
  // 定义配置属性类 HelloProperties
  // 实现自动配置类
  ```
- [ ] **练习3**：YAML/Properties 配置文件绑定

### 晚间（1h）
- [ ] 分析 Spring Boot 自动装配源码：`EnableAutoConfiguration`

---

## 📅 Day 18：Spring Boot 核心特性

### 上午（2h）
- [ ] Spring Boot Actuator 端点
- [ ] 外化配置（Environment、@Value、@ConfigurationProperties）
- [ ] profile 多环境配置

### 下午（3h）
- [ ] **练习1**：实现 profile 多环境切换
  ```yaml
  # application-dev.yml
  # application-prod.yml
  ```
- [ ] **练习2**：Actuator 端点配置与安全
- [ ] **练习3**：自定义 Banner、启动 logo

### 晚间（1h）
- [ ] 整理：Spring Boot 启动流程思维导图
- [ ] 阅读：`SpringApplication.run()` 源码

---

## 📅 Day 19：Spring MVC 核心原理

### 上午（2h）
- [ ] Spring MVC 请求处理流程图
- [ ] DispatcherServlet 核心原理
- [ ] @RequestMapping 处理器映射

### 下午（3h）
- [ ] **练习1**：REST API 设计最佳实践
  ```java
  @GetMapping("/users")
  @PostMapping("/users")
  @PutMapping("/users/{id}")
  @DeleteMapping("/users/{id}")
  ```
- [ ] **练习2**：参数绑定（@RequestParam、@PathVariable、@RequestBody）
- [ ] **练习3**：统一响应封装（ResultVO）

### 晚间（1h）
- [ ] 阅读：DispatcherServlet 源码流程
- [ ] 手写一个微型 MVC 框架

---

## 📅 Day 20：Spring MVC 高级特性

### 上午（2h）
- [ ] 拦截器（HandlerInterceptor）执行流程
- [ ] 异常处理（@ExceptionHandler、@ControllerAdvice）
- [ ] 文件上传下载实现

### 下午（3h）
- [ ] **练习1**：登录拦截器实现
  ```java
  // preHandle：检查 token
  // postHandle：统一处理返回值
  // afterCompletion：资源清理
  ```
- [ ] **练习2**：全局异常处理封装
  ```java
  @ControllerAdvice
  public class GlobalExceptionHandler {
      @ExceptionHandler(BusinessException.class)
      public Result<?> handle(BusinessException e) { ... }
  }
  ```
- [ ] **练习3**：文件上传（单文件/多文件）+ 本地存储

### 晚间（1h）
- [ ] 阅读：HandlerExceptionResolver 源码

---

## 📅 Day 21：MyBatis-Plus 集成与实战

### 上午（2h）
- [ ] MyBatis-Plus 核心功能（CRUD、条件构造器）
- [ ] 自动填充（MetaObjectHandler）
- [ ] 逻辑删除 vs 物理删除

### 下午（3h）
- [ ] **练习1**：整合 Spring Boot + MyBatis-Plus
  ```yaml
  # application.yml 配置
  mybatis-plus:
    mapper-locations: classpath*:/mapper/**/*.xml
    global-config:
      db-config:
        logic-delete-field: deleted
  ```
- [ ] **练习2**：实现用户管理 CRUD 接口
  ```java
  // UserMapper、UserService、UserController
  // 分页查询（IPage）
  ```
- [ ] **练习3**：条件构造器 QueryWrapper 用法

### 晚间（1h）
- [ ] 整理：今日项目代码到 Git
- [ ] 本周总结：画出 Spring 全家桶技术栈图谱

---

## 🛠️ 配套练习项目：用户管理系统

### 项目结构
```
user-management/
├── src/main/java/com/example/demo/
│   ├── controller/
│   │   └── UserController.java      # REST API
│   ├── service/
│   │   ├── UserService.java
│   │   └── impl/UserServiceImpl.java
│   ├── mapper/
│   │   ├── UserMapper.java
│   │   └── UserMapper.xml
│   ├── entity/
│   │   └── User.java
│   ├── config/
│   │   ├── WebConfig.java            # 拦截器配置
│   │   └── MyBatisPlusConfig.java
│   ├── aspect/
│   │   └── LogAspect.java            # AOP 日志
│   ├── common/
│   │   ├── Result.java               # 统一响应
│   │   └── GlobalExceptionHandler.java
│   └── DemoApplication.java
└── src/main/resources/
    ├── mapper/
    │   └── UserMapper.xml
    └── application.yml
```

### 功能清单
| 功能 | API | 说明 |
|------|-----|------|
| 新增用户 | POST /users | 用户名、邮箱、密码 |
| 用户列表 | GET /users | 分页+条件查询 |
| 用户详情 | GET /users/{id} | 单条记录 |
| 更新用户 | PUT /users/{id} | 部分更新 |
| 删除用户 | DELETE /users/{id} | 逻辑删除 |
| 文件上传 | POST /upload | 头像上传 |

---

## 📚 Day15-21 参考资源

| 日期 | 视频 | 文档 |
|------|------|------|
| Day15-16 | 尚硅谷Spring教程 P80-120 | [Spring IoC](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html) |
| Day17-18 | 雷丰阳Spring Boot | [Spring Boot Docs](https://docs.spring.io/spring-boot/docs/current/reference/html/) |
| Day19-20 | 尚硅谷SpringMVC | [Spring MVC](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html) |
| Day21 | MyBatis-Plus 官方视频 | [MyBatis-Plus Docs](https://baomidou.com/guide/) |

---

## ⚠️ 常见坑点提醒

1. **循环依赖**：Spring 默认不支持构造器循环依赖，用 @Lazy 解决
2. **AOP 失效**：private 方法、自身调用不生效
3. **Bean 覆盖**：Spring Boot 多 DATASource 冲突问题
4. **404 错**：检查 DispatcherServlet 是否正确映射
5. **事务失效**：同一类内部方法调用 @Transactional 失效（需代理）
