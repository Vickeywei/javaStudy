# Day 21：MyBatis-Plus 集成与实战

> 日期：第3周 第7天 | 目标：掌握 MyBatis-Plus 核心功能和项目整合

---

## 📖 上午理论学习（2小时）

### 1. MyBatis-Plus 概述 [20min]
- [ ] 什么是 MyBatis-Plus
- [ ] 为什么使用 MyBatis-Plus
- [ ] 特性概述（无侵入、损耗小、强大的 CRUD 操作）

### 2. 核心 CRUD 方法 [50min]
- [ ] BaseMapper 常用方法
  - insert(T)
  - deleteById(id)
  - deleteByMap(map)
  - delete(wrapper)
  - updateById(entity)
  - update(wrapper)
  - selectById(id)
  - selectBatchIds(ids)
  - selectByMap(map)
  - selectList(wrapper)
  - selectPage(page)
- [ ] 条件构造器 QueryWrapper / UpdateWrapper
- [ ] 常用注解
  - @TableName
  - @TableId
  - @TableField
  - @Version（乐观锁）
  - @EnumValue
  - @TableLogic（逻辑删除）

### 3. 自动填充和乐观锁 [50min]
- [ ] MetaObjectHandler 自动填充
- [ ] 乐观锁实现原理（version 字段）
- [ ] 逻辑删除 vs 物理删除

---

## 💻 下午实战练习（3小时）

### 练习 1：Spring Boot 集成 MyBatis-Plus [45min]

**Step 1：添加依赖**

```xml
<!-- pom.xml -->
<dependencies>
    <!-- MyBatis-Plus -->
    <dependency>
        <groupId>com.baomidou</groupId>
        <artifactId>mybatis-plus-spring-boot3-starter</artifactId>
        <version>3.5.5</version>
    </dependency>
    
    <!-- MySQL Driver -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>
    
    <!-- Druid 连接池 -->
    <dependency>
        <groupId>com.alibaba</groupId>
        <artifactId>druid-spring-boot-3-starter</artifactId>
        <version>1.2.20</version>
    </dependency>
    
    <!-- Lombok -->
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

**Step 2：配置 application.yml**

```yaml
spring:
  datasource:
    type: com.alibaba.druid.pool.DruidDataSource
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/user_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 123456

mybatis-plus:
  mapper-locations: classpath*:/mapper/**/*.xml
  configuration:
    map-underscore-to-camel-case: true  # 开启驼峰映射
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl  # 打印 SQL
  global-config:
    db-config:
      id-type: auto              # 主键自增
      logic-delete-field: deleted # 全局逻辑删除字段
      logic-delete-value: 1       # 删除值
      logic-not-delete-value: 0  # 未删除值
```

**Step 3：启动类**

```java
@SpringBootApplication
@MapperScan("com.example.mapper")
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

**任务**：
- [ ] 创建 Spring Boot 项目
- [ ] 集成 MyBatis-Plus
- [ ] 配置数据源

---

### 练习 2：实现用户 CRUD 接口 [75min]

**Step 1：实体类**

```java
@Data
@TableName("sys_user")
public class User {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String username;
    
    private String password;
    
    private String email;
    
    private String phone;
    
    private Integer status;
    
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    
    @TableLogic
    private Integer deleted;
}
```

**Step 2：Mapper 接口**

```java
public interface UserMapper extends BaseMapper<User> {
}
```

**Step 3：Service 层**

```java
public interface UserService extends IService<User> {
    // 自定义方法
}

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> 
                              implements UserService {
    
    // 直接继承 IService 的通用方法
    // save(), saveBatch(), removeById(), updateById(), 
    // list(), getById(), page() 等
    
    // 自定义方法示例
    public User getUserByUsername(String username) {
        return this.lambdaQuery()
                .eq(User::getUsername, username)
                .one();
    }
}
```

**Step 4：Controller 层**

```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // 新增用户
    @PostMapping
    public Result<User> create(@RequestBody @Valid User user) {
        // 密码加密（实际项目）
        user.setPassword(Md5Utils.md5Hex(user.getPassword()));
        user.setStatus(1);
        userService.save(user);
        return Result.success(user);
    }
    
    // 分页查询
    @GetMapping
    public Result<Page<User>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            String username,
            String email) {
        
        IPage<User> page = new Page<>(pageNum, pageSize);
        
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(username)) {
            wrapper.like(User::getUsername, username);
        }
        if (StringUtils.hasText(email)) {
            wrapper.eq(User::getEmail, email);
        }
        
        IPage<User> result = userService.page(page, wrapper);
        return Result.success(result);
    }
    
    // 详情
    @GetMapping("/{id}")
    public Result<User> get(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error("用户不存在");
        }
        return Result.success(user);
    }
    
    // 更新
    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, 
                               @RequestBody User user) {
        user.setId(id);
        userService.updateById(user);
        return Result.success(null);
    }
    
    // 删除（逻辑删除）
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.removeById(id);  // 自动逻辑删除
        return Result.success(null);
    }
}
```

**任务**：
- [ ] 创建 User 实体类
- [ ] 创建 UserMapper 接口
- [ ] 创建 UserService 和实现类
- [ ] 创建 UserController
- [ ] 使用 Postman 测试 CRUD 接口

---

### 练习 3：条件构造器详解 [30min]

**目标**：掌握复杂查询

```java
// 1. 基础查询
lambdaQuery()
    .eq(User::getStatus, 1)           // status = 1
    .ne(User::getStatus, 0)           // status != 0
    .gt(User::getAge, 18)             // age > 18
    .ge(User::getAge, 18)             // age >= 18
    .lt(User::getAge, 30)             // age < 30
    .le(User::getAge, 30)             // age <= 30
    .between(User::getAge, 18, 30)    // age BETWEEN 18 AND 30
    .like(User::getUsername, "zhang")  // username LIKE '%zhang%'
    .likeLeft(User::getUsername, "zhang")  // username LIKE '%zhang'
    .likeRight(User::getUsername, "zhang") // username LIKE 'zhang%'
    .in(User::getId, Arrays.asList(1,2,3)) // id IN (1,2,3)
    .orderByDesc(User::getCreateTime)  // ORDER BY create_time DESC
    .last("LIMIT 1")                  // 追加 SQL
    .list();

// 2. 逻辑运算：and / or / nested
lambdaQuery()
    .eq(User::getStatus, 1)
    .and(w -> w.gt(User::getAge, 18).or().lt(User::getAge, 60))
    .list();

// 3. 投影（只查询指定列）
lambdaQuery()
    .select(User::getId, User::getUsername, User::getEmail)
    .list();

// 4. 条件判断
lambdaQuery()
    .eq(StringUtils.hasText(username), User::getUsername, username)
    .eq(age != null, User::getAge, age)
    .list();

// 5. UpdateWrapper 更新
UpdateWrapper<User> updateWrapper = new UpdateWrapper<>();
updateWrapper.set(User::getStatus, 0)
             .eq("username", "admin")
             .or()
             .eq("email", "admin@test.com");
userService.update(updateWrapper);
```

**任务**：
- [ ] 实现复杂条件查询
- [ ] 实现条件更新

---

### 练习 4：自动填充和乐观锁 [30min]

**自动填充配置**：

```java
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {
    
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createTime", 
                              LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "updateTime", 
                              LocalDateTime.class, LocalDateTime.now());
    }
    
    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updateTime", 
                              LocalDateTime.class, LocalDateTime.now());
    }
}
```

**乐观锁配置**：

```java
@Configuration
public class MyBatisPlusConfig {
    
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        
        // 乐观锁插件
        interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());
        
        // 分页插件
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        
        return interceptor;
    }
}
```

```java
// 实体类添加 @Version
@Data
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    
    @Version
    private Integer version;
}
```

**任务**：
- [ ] 配置自动填充
- [ ] 配置乐观锁
- [ ] 测试版本号更新

---

## 📚 晚间总结（1小时）

### 本周技术图谱

```
Spring 全家桶
├── Spring Framework
│   ├── IoC 容器
│   │   ├── Bean 生命周期
│   │   ├── 依赖注入
│   │   └── 作用域
│   └── AOP
│       ├── 动态代理
│       ├── 通知类型
│       └── 切点表达式
├── Spring Boot
│   ├── 自动装配
│   ├── Starter 机制
│   ├── 配置管理
│   └── Actuator
└── Spring MVC
    ├── 请求处理流程
    ├── 拦截器
    ├── 异常处理
    └── 文件上传
```

### 配套项目 Git 提交

```bash
git add .
git commit -m "Day21: 完成用户管理系统 CRUD"
```

---

## ❓ 自测题

1. MyBatis-Plus 的 BaseMapper 继承后有哪些常用方法？
2. 逻辑删除和物理删除的区别？
3. 乐观锁如何实现？
4. @TableField(fill = FieldFill.INSERT) 的作用？
5. QueryWrapper 和 LambdaQueryWrapper 的区别？

---

## 📎 参考资料

- [MyBatis-Plus 官方文档](https://baomidou.com/guide/)
- [MyBatis-Plus CRUD 示例](https://baomidou.com/pages/10c984/)
- [条件构造器](https://baomidou.com/pages/908d94/)
