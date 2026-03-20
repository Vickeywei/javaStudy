# Day 15：Spring IoC 容器

> 日期：第3周 第1天 | 目标：掌握 Spring IoC 核心原理

---

## 📖 上午理论学习（2小时）

### 1. IoC 核心概念 [30min]
- [ ] 什么是控制反转（Inversion of Control）
- [ ] 依赖注入（Dependency Injection）三种方式
  - 构造器注入
  - Setter 注入
  - 字段注入（@Autowired）
- [ ] 理解"管理" vs "使用" 对象的区别

### 2. Spring 容器 [45min]
- [ ] BeanFactory vs ApplicationContext 区别
- [ ] ApplicationContext 常见实现
  - ClassPathXmlApplicationContext
  - FileSystemXmlApplicationContext
  - AnnotationConfigApplicationContext
- [ ] 容器启动流程概述

### 3. Bean 生命周期 [45min]
- [ ] Bean 创建 → 属性填充 → 初始化 → 销毁
- [ ] Aware 接口族（BeanNameAware、ApplicationContextAware）
- [ ] BeanPostProcessor vs InitializingBean
- [ ] 完整生命周期回调图

---

## 💻 下午实战练习（3小时）

### 练习 1：XML 配置方式 [60min]

**目标**：通过 XML 配置管理 Bean

```xml
<!-- beans.xml -->
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <!-- 定义 UserDao -->
    <bean id="userDao" class="com.example.dao.impl.UserDaoImpl"/>

    <!-- 定义 UserService，注入依赖 -->
    <bean id="userService" class="com.example.service.impl.UserServiceImpl">
        <property name="userDao" ref="userDao"/>
    </bean>
</beans>
```

**任务**：
- [ ] 创建 UserDao 接口和实现类
- [ ] 创建 UserService 接口和实现类（持有 UserDao）
- [ ] 编写测试类启动容器获取 Bean
- [ ] 使用构造器注入实现相同功能

---

### 练习 2：注解方式 [60min]

**目标**：使用注解替代 XML 配置

**任务**：
- [ ] 添加组件扫描
  ```java
  @Configuration
  @ComponentScan("com.example")
  public class AppConfig {}
  ```
- [ ] 使用注解定义 Bean
  ```java
  @Component
  public class UserDaoImpl implements UserDao {}
  
  @Service
  public class UserServiceImpl implements UserService {
      @Autowired
      private UserDao userDao;
  }
  ```
- [ ] @Autowired vs @Resource 区别
- [ ] @Primary 和 @Qualifier 指定优先注入

---

### 练习 3：Bean 作用域 [30min]

**目标**：理解不同作用域

| 作用域 | 说明 | 适用场景 |
|--------|------|----------|
| singleton | 单例（默认） | 无状态 Bean |
| prototype | 多例 | 有状态 Bean |
| request | 每次请求 | Web 环境 |
| session | 每次会话 | Web 环境 |

**任务**：
- [ ] 创建 prototype 作用域的 Bean
- [ ] 对比 singleton vs prototype 行为差异
- [ ] 理解为何 prototype Bean 不被容器管理销毁

---

### 练习 4：@Bean 配置第三方 Bean [30min]

**目标**：配置非 Spring 管理的类

```java
@Configuration
public class DataSourceConfig {
    
    @Bean
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/test");
        config.setUsername("root");
        config.setPassword("123456");
        return new HikariDataSource(config);
    }
}
```

**任务**：
- [ ] 配置一个 Druid/Hikari 数据源 Bean
- [ ] 为 Bean 配置初始化和销毁方法（@Bean(initMethod, destroyMethod)）

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`AbstractApplicationContext.refresh()`**
   - 容器启动核心方法
   - 理解 BeanFactory 创建流程

2. **`BeanFactory` 接口继承图**
   - ListableBeanFactory
   - HierarchicalBeanFactory
   - AutowireCapableBeanFactory

### 笔记整理

- [ ] 画出 IoC 容器启动流程图
- [ ] 记录 Bean 生命周期回调点

---

## ❓ 自测题

1. Spring 容器中 Bean 的默认作用域是什么？
2. 构造器注入和 Setter 注入的区别？
3. BeanPostProcessor 在哪个阶段执行？
4. @Component 和 @Bean 的区别？
5. prototype Bean 每次 getBean() 会创建新实例吗？

---

## 📎 参考资料

- [Spring IoC 官方文档](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#beans)
- 尚硅谷 Java 视频：P80-100
