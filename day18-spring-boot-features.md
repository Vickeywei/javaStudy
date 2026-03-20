# Day 18：Spring Boot 核心特性

> 日期：第3周 第4天 | 目标：掌握配置管理和 Actuator

---

## 📖 上午理论学习（2小时）

### 1. Spring Boot Actuator [45min]
- [ ] 什么是 Actuator
- [ ] 核心端点
  - `/actuator/health` - 健康检查
  - `/actuator/info` - 应用信息
  - `/actuator/beans` - Bean 列表
  - `/actuator/mappings` - URL 映射
  - `/actuator/env` - 环境变量
- [ ] 开启和配置端点
- [ ] 端点安全配置

### 2. 外化配置 [45min]
- [ ] 配置加载顺序（优先级）
  1. 命令行参数
  2. SPRING_APPLICATION_JSON
  3. ServletConfig/ServletContext 参数
  4. JNDI
  5. Java System properties
  6. OS 环境变量
  7. RandomValuePropertySource
  8. jar 包外部的 application-{profile}.properties/yml
  9. jar 包内部的 application-{profile}.properties/yml
  10. jar 包外部的 application.properties/yml
  11. jar 包内部的 application.properties/yml
  12. @PropertySource
  13. SpringApplication.setDefaultProperties
- [ ] @ConfigurationProperties vs @Value
- [ ] Relaxed Binding 宽松绑定

### 3. Profile 多环境配置 [30min]
- [ ] profile 概念
- [ ] 激活 profile 方式
  - application.yml 激活
  - 命令行激活
  - 环境变量激活

---

## 💻 下午实战练习（3小时）

### 练习 1：Profile 多环境配置 [60min]

**目标**：掌握多环境配置切换

```yaml
# application.yml（公共配置）
server:
  port: 8080

spring:
  profiles:
    active: dev  # 默认激活 dev

# application-dev.yml（开发环境）
server:
  port: 8080
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dev_db
    username: dev
    password: dev123

# application-prod.yml（生产环境）
server:
  port: 80
spring:
  datasource:
    url: jdbc:mysql://prod-server:3306/prod_db
    username: prod
    password: xxxxxx
```

**任务**：
- [ ] 创建 application-dev.yml
- [ ] 创建 application-prod.yml
- [ ] 通过命令行切换环境
  ```bash
  java -jar app.jar --spring.profiles.active=prod
  ```
- [ ] 通过环境变量激活
  ```bash
  export SPRING_PROFILES_ACTIVE=prod
  ```

---

### 练习 2：Actuator 端点配置 [60min]

**目标**：掌握监控和管理端点

```xml
<!-- pom.xml -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-actuator</artifactId>
    </dependency>
</dependencies>
```

```yaml
# application.yml
management:
  endpoints:
    web:
      exposure:
        include: "*"  # 暴露所有端点
      base-path: /actuator
  endpoint:
    health:
      show-details: always  # 显示详细健康信息
    info:
      enabled: true
  info:
    env:
      enabled: true

info:
  app:
    name: user-service
    version: 1.0.0
    author: developer
```

**任务**- [ ] 引入 actuator 依赖
- [ ] 配置并访问各端点
- [ ] 编写自定义健康检查指标
  ```java
  @Component
  public class MyHealthIndicator implements HealthIndicator {
      @Override
      public Health health() {
          return Health.up()
              .withDetail("database", "OK")
              .withDetail("redis", "OK")
              .build();
      }
  }
  ```

---

### 练习 3：自定义配置属性 [30min]

**目标**：深入理解配置绑定

```java
// 配置属性类
@ConfigurationProperties(prefix = "myapp")
@Data
public class MyAppProperties {
    private String name;
    private Integer age;
    
    private Server server = new Server();
    private List<String> servers = new ArrayList<>();
    private Map<String, String> tags = new HashMap<>();
    
    @Data
    public static class Server {
        private String host;
        private Integer port;
    }
}
```

```yaml
# 对应配置
myapp:
  name: test
  age: 18
  server:
    host: localhost
    port: 8080
  servers:
    - server1
    - server2
  tags:
    env: dev
    version: v1
```

**任务**：
- [ ] 创建配置属性类
- [ ] 启用配置属性扫描
- [ ] 在 Service 中注入并使用

---

### 练习 4：自定义 Banner [30min]

**目标**：个性化启动画面

```bash
# banner.txt 放在 src/main/resources/
______          _      ______     __         __
|  ___|        | |     | ___ \   \ \       / /
| |_ _   _ _ __| |_    | |_/ /__  \ \     / / 
|  _| | | | '__| __|   |  __/ _ \  \ \   / /  
| | | |_| | |  | |_    | | | (_) |  \ \_/ /   
\_|  \__,_|_|   \__|   \_|  \___/    \___/   
                                            
Spring Boot ${spring-boot.version}
```

**任务**：
- [ ] 在线生成 Banner：https://patorjk.com/software/taag/
- [ ] 添加动态时间显示 `${spring.boot.formatted-version}`
- [ ] 关闭 Banner（生产环境）

```java
public static void main(String[] args) {
    SpringApplication app = new SpringApplication(DemoApplication.class);
    app.setBannerMode(Banner.Mode.OFF);
    app.run(args);
}
```

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`SpringApplication.run()` 源码流程**
   - 环境准备
   - Banner 打印
   - 容器创建
   - 刷新容器
   - 执行 Runners

2. **`Environment`**
   - 属性加载顺序
   - PropertyResolver

3. **`Actuator` 端点源码**
   - HealthEndpoint
   - InfoEndpoint

### 笔记整理

- [ ] 整理 Spring Boot 启动全流程
- [ ] 总结配置优先级

---

## ❓ 自测题

1. Spring Boot 配置的优先级顺序？
2. 如何关闭特定端点？
3. @ConfigurationProperties 和 @Value 的区别？
4. 如何自定义健康检查指标？
5. 生产环境应该关闭哪些 Actuator 端点？

---

## 📎 参考资料

- [Spring Boot Actuator](https://docs.spring.io/spring-boot/docs/current/reference/html/actuator.html)
- [外部化配置](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.external-config)
- 雷丰阳 Spring Boot 视频
