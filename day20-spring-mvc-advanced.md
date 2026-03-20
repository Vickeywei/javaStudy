# Day 20：Spring MVC 高级特性

> 日期：第3周 第6天 | 目标：掌握拦截器、异常处理、文件上传

---

## 📖 上午理论学习（2小时）

### 1. HandlerInterceptor 拦截器 [45min]
- [ ] 拦截器执行流程
  ```
  preHandle → Controller → postHandle → afterCompletion
  ```
- [ ] 三个方法详解
  - preHandle：返回 true 继续，返回 false 短路
  - postHandle：视图渲染之前调用
  - afterCompletion：请求完成（无论成功失败）
- [ ] 拦截器 vs 过滤器（Filter）
  - 归属：Servlet vs Spring
  - 链执行：Filter 链 vs Interceptor 链
  - 作用范围：所有请求 vs Handler 请求

### 2. 异常处理 [45min]
- [ ] @ExceptionHandler
- [ ] @ControllerAdvice / @RestControllerAdvice
- [ ] HandlerExceptionResolver 体系
- [ ] Spring Boot 默认异常处理

### 3. 文件上传下载 [30min]
- [ ] 文件上传原理（MultipartResolver）
- [ ] 大文件上传配置
- [ ] 文件下载实现

---

## 💻 下午实战练习（3小时）

### 练习 1：登录拦截器 [60min]

**目标**：实现登录验证拦截器

**Step 1：实现 HandlerInterceptor**

```java
@Component
public class LoginInterceptor implements HandlerInterceptor {
    
    @Override
    public boolean preHandle(HttpServletRequest request, 
                            HttpServletResponse response, 
                            Object handler) throws Exception {
        // 1. 检查是否为静态资源
        if (handler instanceof ResourceHttpRequestHandler) {
            return true;
        }
        
        // 2. 获取 Token
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            token = request.getParameter("token");
        }
        
        // 3. 验证 Token（简化版）
        if (token == null || !token.startsWith("Bearer ")) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write("{\"code\":401,\"message\":\"未登录\"}");
            return false;
        }
        
        // 4. 解析用户信息并放入请求属性
        String realToken = token.substring(7);
        // 实际项目中应解析 JWT 或查询 Redis
        request.setAttribute("userId", realToken);
        
        return true;
    }
    
    @Override
    public void postHandle(HttpServletRequest request, 
                          HttpServletResponse response, 
                          Object handler, 
                          ModelAndView modelAndView) throws Exception {
        // 可统一处理返回值
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, 
                               HttpServletResponse response, 
                               Object handler, 
                               Exception ex) throws Exception {
        // 清理资源，记录请求耗时等
        Long startTime = (Long) request.getAttribute("startTime");
        long duration = System.currentTimeMillis() - startTime;
        System.out.println("请求处理耗时: " + duration + "ms");
    }
}
```

**Step 2：注册拦截器**

```java
@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Autowired
    private LoginInterceptor loginInterceptor;
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/api/**")           // 拦截路径
                .excludePathPatterns(                  // 排除路径
                    "/api/user/login",
                    "/api/user/register",
                    "/error",
                    "/static/**"
                );
    }
}
```

**任务**：
- [ ] 实现登录拦截器
- [ ] 配置拦截路径和排除路径
- [ ] 测试拦截效果

---

### 练习 2：全局异常处理 [60min]

**目标**：统一异常处理和错误响应

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    
    // 1. 处理业务异常
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        log.error("业务异常: {}", e.getMessage());
        return Result.error(e.getCode(), e.getMessage());
    }
    
    // 2. 处理参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValidException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        log.error("参数校验异常: {}", message);
        return Result.error(400, message);
    }
    
    // 3. 处理绑定异常
    @ExceptionHandler(BindException.class)
    public Result<Void> handleBindException(BindException e) {
        String message = e.getBindingResult().getFieldError().getDefaultMessage();
        return Result.error(400, message);
    }
    
    // 4. 处理运行时异常
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e) {
        log.error("系统异常: ", e);
        return Result.error(500, "系统异常，请稍后重试");
    }
    
    // 5. 处理其他异常
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e) {
        log.error("未知异常: ", e);
        return Result.error(500, "未知异常");
    }
}
```

**自定义异常类**：

```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusinessException extends RuntimeException {
    private Integer code = 400;
    
    public BusinessException(String message) {
        super(message);
    }
    
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }
}
```

**任务**：
- [ ] 创建全局异常处理器
- [ ] 实现自定义异常类
- [ ] 配置异常处理优先级

---

### 练习 3：文件上传下载 [60min]

**目标**：实现文件上传下载功能

**文件上传 Controller**：

```java
@RestController
@RequestMapping("/api/file")
public class FileController {
    
    private static final String UPLOAD_PATH = "/data/uploads/";
    
    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("文件为空");
        }
        
        // 1. 获取文件名和扩展名
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        
        // 2. 生成新文件名（UUID + 时间戳）
        String newFilename = UUID.randomUUID().toString() + 
                            System.currentTimeMillis() + suffix;
        
        // 3. 创建目录
        File dir = new File(UPLOAD_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        try {
            // 4. 保存文件
            file.transferTo(new File(UPLOAD_PATH + newFilename));
            
            // 5. 返回文件访问路径
            String url = "/uploads/" + newFilename;
            return Result.success(url);
        } catch (IOException e) {
            throw new BusinessException("文件上传失败");
        }
    }
    
    // 多文件上传
    @PostMapping("/upload/multiple")
    public Result<List<String>> uploadMultiple(MultipartFile[] files) {
        List<String> urls = new ArrayList<>();
        
        for (MultipartFile file : files) {
            // ... 相同逻辑
            urls.add("/uploads/" + newFilename);
        }
        
        return Result.success(urls);
    }
}
```

**文件下载 Controller**：

```java
@GetMapping("/download")
public void download(String filename, HttpServletResponse response) {
    File file = new File(UPLOAD_PATH + filename);
    if (!file.exists()) {
        throw new BusinessException("文件不存在");
    }
    
    try (FileInputStream fis = new FileInputStream(file);
         ServletOutputStream os = response.getOutputStream()) {
        
        // 设置响应头
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", 
                         "attachment;filename=" + URLEncoder.encode(filename, "UTF-8"));
        
        // 写入响应流
        byte[] buffer = new byte[1024];
        int len;
        while ((len = fis.read(buffer)) != -1) {
            os.write(buffer, 0, len);
        }
    } catch (IOException e) {
        throw new BusinessException("文件下载失败");
    }
}
```

**配置文件上传**：

```yaml
spring:
  servlet:
    multipart:
      enabled: true
      max-file-size: 10MB
      max-request-size: 50MB
```

**任务**：
- [ ] 实现单文件上传
- [ ] 实现多文件上传
- [ ] 实现文件下载
- [ ] 配置上传大小限制

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`HandlerExceptionResolver` 体系**
   - ExceptionHandlerExceptionResolver
   - ResponseStatusExceptionResolver
   - DefaultHandlerExceptionResolver

2. **`MultipartResolver`**
   - 文件上传解析原理

3. **`拦截器链路执行`**
   - Execution chain 源码

### 笔记整理

- [ ] 对比拦截器和过滤器
- [ ] 整理文件上传流程

---

## ❓ 自测题

1. 拦截器的 preHandle 返回 false 会怎样？
2. @ControllerAdvice 的作用范围？
3. Spring MVC 默认如何处理异常？
4. 文件上传的原理是什么？
5. 如何限制上传文件大小？

---

## 📎 参考资料

- [Spring MVC 拦截器](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#mvc-handlermapping-interceptor)
- [异常处理](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#mvc-exceptionhandlers)
- [文件上传](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html#mvc-multipart)
