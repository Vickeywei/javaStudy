# Day 17：Spring Boot 快速入门

> 日期：第3周 第3天 | 目标：掌握 Spring Boot 自动装配原理

---

## 📖 上午理论学习（2小时）

### 1. Spring Boot 概述 [30min]
- [ ] 为什么需要 Spring Boot
- [ ] Spring Boot vs Spring 区别
- [ ] "约定大于配置" 理念

### 2. 自动装配原理 [60min]
- [ ] @SpringBootApplication 组合注解
  - @SpringBootConfiguration
  - @EnableAutoConfiguration
  - @ComponentScan
- [ ] @EnableAutoConfiguration 原理
  - Spring Factories 机制
  - META-INF/spring.factories
  - META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports (Spring Boot 3.x)
- [ ] 自动装配流程图

### 3. Starter 机制 [30min]
- [ ] Starter 命名规范
- [ ] Starter 包含什么
  - 自动配置类
  - 配置属性类
  - 条件注解
- [ ] 依赖传递原理

---

## 💻 下午实战练习（3小时）

### 练习 1：创建第一个 Spring Boot 项目 [60min]

**目标**：掌握项目创建和运行

```bash
# 方式1：Spring Initializr Web
https://start.spring.io/

# 方式2：IDEA 创建 Spring Boot 项目

# 方式3：命令行
curl https://start.spring.io/starter.zip \
  -d dependencies=web \
  -d javaVersion=17 \
  -d baseDir=demo | unzip - *
```

**任务**：
- [ ] 创建项目，添加依赖：web、JDBC、MySQL
- [ ] 创建 Controller 和启动类
- [ ] 运行并访问 localhost:8080

```java
@SpringBootApplication
@RestController
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot!";
    }
}
```

---

### 练习 2：自定义 Starter [90min]

**目标**：理解 Starter 机制

**Step 1：创建 hello-spring-boot-starter 模块**

```xml
<!-- pom.xml -->
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-autoconfigure</artifactId>
        <version>3.2.0</version>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-configuration-processor</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

**Step 2：配置属性类**

```java
@ConfigurationProperties(prefix = "hello")
public class HelloProperties {
    private String prefix = "Hello";
    private String suffix = "!";
    
    // getters and setters
}
```

**Step 3：自动配置类**

```java
@Configuration
@ConditionalOnMissingBean(HelloService.class)
@EnableConfigurationProperties(HelloProperties.class)
public class HelloAutoConfiguration {
    
    @Bean
    public HelloService helloService(HelloProperties properties) {
        return new HelloService(properties);
    }
}
```

**Step 4：注册自动配置**

```properties
# src/main/resources/META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
com.example.autoconfigure.HelloAutoConfiguration
```

**任务**：
- [ ] 按上述步骤创建自定义 Starter
- [ ] 在另一个项目引入并使用
- [ ] 通过 application.yml 配置参数

---

### 练习 3：YAML 配置绑定 [30min]

**目标**：掌握配置绑定各种方式

```yaml
# application.yml
server:
  port: 8080
  servlet:
    context-path: /api

spring:
  application:
    name: user-service
  
# 自定义配置
hello:
  prefix: "你好"
  suffix: "，世界"
```

**任务**：
- [ ] @ConfigurationProperties 绑定
- [ ] @Value 绑定并对比区别
- [ ] 嵌套属性绑定

```java
@ConfigurationProperties(prefix = "hello")
@Data
public class HelloProperties {
    private String prefix;
    private String suffix;
}

@Service
public class HelloService {
    @Value("${hello.prefix:Hello}")
    private String prefix;
}
```

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`EnableAutoConfiguration`**
   - 找到自动装配入口

2. **`SpringFactoriesLoader`**
   - 加载 spring.factories

3. **`HttpEncodingAutoConfiguration`**
   - 分析一个具体的自动配置类

### 笔记整理

- [ ] 画出 Spring Boot 启动流程图
- [ ] 总结自动装配的关键点

---

## ❓ 自测题

1. @SpringBootApplication 由哪三个注解组成？
2. Spring Boot 3.x 如何注册自动配置？
3. @ConditionalOnMissingBean 的作用？
4. Starter 的自动配置类何时生效？
5. 为什么 Spring Boot 的 jar 可以直接运行？

---

## 📎 参考资料

- [Spring Boot 官方文档](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- 雷丰阳 Spring Boot 视频
