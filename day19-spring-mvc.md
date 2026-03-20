# Day 19：Spring MVC 核心原理

> 日期：第3周 第5天 | 目标：掌握 Spring MVC 请求处理流程

---

## 📖 上午理论学习（2小时）

### 1. Spring MVC 请求处理流程 [45min]
- [ ] 完整流程图
  ```
  请求 → DispatcherServlet → HandlerMapping → Controller → Service → Dao
                    ↑                                              ↓
               ViewResolver ← ModelAndView ← View ← 返回值处理
  ```
- [ ] 核心组件职责
  - DispatcherServlet（前端控制器）
  - HandlerMapping（处理器映射）
  - HandlerAdapter（处理器适配器）
  - ViewResolver（视图解析器）
  - View（视图）

### 2. DispatcherServlet 原理 [45min]
- [ ] DispatcherServlet 继承结构
- [ ] doDispatch() 核心方法
- [ ] 九大组件初始化和使用

### 3. @RequestMapping 原理 [30min]
- [ ] RequestMappingHandlerMapping
- [ ] 注解解析和路径匹配
- [ ] HTTP 方法映射

---

## 💻 下午实战练习（3小时）

### 练习 1：REST API 设计最佳实践 [60min]

**目标**：掌握 RESTful API 设计规范

```java
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    // GET /api/users - 获取用户列表
    @GetMapping
    public List<User> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        // 分页查询
    }
    
    // GET /api/users/{id} - 获取单个用户
    @GetMapping("/{id}")
    public User get(@PathVariable Long id) {
        // 查询用户
    }
    
    // POST /api/users - 创建用户
    @PostMapping
    public Result<User> create(@RequestBody @Valid User user) {
        // 创建用户
    }
    
    // PUT /api/users/{id} - 更新用户
    @PutMapping("/{id}")
    public Result<User> update(@PathVariable Long id, 
                               @RequestBody @Valid User user) {
        user.setId(id);
        // 更新用户
    }
    
    // DELETE /api/users/{id} - 删除用户
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        // 删除用户
    }
}
```

**任务**：
- [ ] 实现上述 CRUD 接口
- [ ] 遵循 RESTful 命名规范
- [ ] 返回统一的 JSON 格式

---

### 练习 2：参数绑定 [60min]

**目标**：掌握各种参数接收方式

```java
@RestController
@RequestMapping("/api/test")
public class ParamController {
    
    // 1. 路径参数 @PathVariable
    @GetMapping("/users/{id}/orders/{orderId}")
    public String pathParam(@PathVariable Long id, 
                            @PathVariable String orderId) {
        return id + "-" + orderId;
    }
    
    // 2. 请求参数 @RequestParam
    @GetMapping("/search")
    public String requestParam(
            @RequestParam String name,
            @RequestParam(defaultValue = "10") Integer age,
            @RequestParam(required = false) String city) {
        return name + "-" + age + "-" + city;
    }
    
    // 3. JSON 请求体 @RequestBody
    @PostMapping("/json")
    public String requestBody(@RequestBody User user) {
        return user.toString();
    }
    
    // 4. 表单提交 @ModelAttribute
    @PostMapping("/form")
    public String form(@ModelAttribute User user) {
        return user.toString();
    }
    
    // 5. 请求头 @RequestHeader
    @GetMapping("/header")
    public String header(@RequestHeader("Authorization") String token) {
        return token;
    }
    
    // 6. Cookie @CookieValue
    @GetMapping("/cookie")
    public String cookie(@CookieValue("JSESSIONID") String sessionId) {
        return sessionId;
    }
}
```

**任务**：
- [ ] 实现各种参数绑定方式
- [ ] 使用 Postman/curl 测试
- [ ] 理解 @Valid 和 BindingResult

```java
@PostMapping("/valid")
public Result<User> valid(@RequestBody @Valid User user, 
                         BindingResult result) {
    if (result.hasErrors()) {
        // 处理校验错误
        return Result.error(result.getFieldError().getDefaultMessage());
    }
    return Result.success(user);
}
```

---

### 练习 3：统一响应封装 [60min]

**目标**：封装统一返回格式

```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Integer code;
    private String message;
    private T data;
    
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }
    
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }
    
    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null);
    }
    
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }
}
```

**任务**：
- [ ] 创建 Result 统一响应类
- [ ] 创建 ErrorEnum 错误枚举
- [ ] 让所有接口返回 Result
- [ ] 实现分页响应包装

```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private Long total;
    private List<T> records;
    private Long pageNum;
    private Long pageSize;
    
    public static <T> PageResult<T> of(Page<T> page) {
        return new PageResult<>(
            page.getTotal(),
            page.getRecords(),
            page.getCurrent(),
            page.getSize()
        );
    }
}
```

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`DispatcherServlet.doDispatch()`**
   - 请求分发核心方法

2. **`RequestMappingHandlerAdapter`**
   - 参数解析和返回值处理

3. **`HandlerMethodArgumentResolver`**
   - 参数解析器接口

4. **`HandlerMethodReturnValueHandler`**
   - 返回值处理器接口

### 笔记整理

- [ ] 画出 Spring MVC 请求处理流程图
- [ ] 列出九大组件及职责

---

## ❓ 自测题

1. Spring MVC 的九大组件有哪些？
2. @RequestBody 和 @ModelAttribute 的区别？
3. 如何实现 RESTful 的 PUT 请求部分更新？
4. @Valid 注解的校验原理？
5. 返回值类型处理器如何选择？

---

## 📎 参考资料

- [Spring MVC 官方文档](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)
- 尚硅谷 SpringMVC 视频
