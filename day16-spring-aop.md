# Day 16：Spring AOP 面向切面编程

> 日期：第3周 第2天 | 目标：掌握 AOP 核心原理与代理模式

---

## 📖 上午理论学习（2小时）

### 1. AOP 核心概念 [40min]
- [ ] 什么是 AOP（面向切面编程）
- [ ] 核心术语
  - **Aspect（切面）**：横切关注点的模块化
  - **Join Point（连接点）**：程序执行的某个位置
  - **Pointcut（切点）**：匹配连接点的表达式
  - **Advice（通知）**：切面执行的逻辑
  - **Weaving（织入）**：将切面应用到目标对象的过程
- [ ] 理解"业务逻辑"和"横切逻辑"分离

### 2. 通知类型 [40min]
| 类型 | 说明 | 执行时机 |
|------|------|----------|
| @Before | 前置通知 | 方法执行前 |
| @AfterReturning | 后置通知 | 方法正常返回后 |
| @AfterThrowing | 异常通知 | 方法抛出异常后 |
| @After | 最终通知 | 方法执行后（无论成功失败） |
| @Around | 环绕通知 | 包裹方法执行前后 |

### 3. 动态代理原理 [40min]
- [ ] JDK 动态代理（基于接口）
  - `Proxy.newProxyInstance()`
  - `InvocationHandler`
- [ ] CGLIB 动态代理（基于继承）
  - `Enhancer`
  - `MethodInterceptor`
- [ ] Spring AOP 如何选择代理方式

---

## 💻 下午实战练习（3小时）

### 练习 1：基于 XML 配置 AOP [60min]

**目标**：使用 XML 配置实现日志切面

```xml
<!-- aop-config.xml -->
<beans>
    <!-- 目标对象 -->
    <bean id="userService" class="com.example.service.UserServiceImpl"/>
    
    <!-- 切面类 -->
    <bean id="logAspect" class="com.example.aspect.LogAspect"/>
    
    <!-- AOP 配置 -->
    <aop:config>
        <aop:aspect ref="logAspect">
            <!-- 切点表达式 -->
            <aop:pointcut id="pointcut" 
                expression="execution(* com.example.service.*.*(..))"/>
            
            <!-- 前置通知 -->
            <aop:before method="before" pointcut-ref="pointcut"/>
            <!-- 后置通知 -->
            <aop:after-returning method="afterReturning" 
                pointcut-ref="pointcut" returning="result"/>
        </aop:aspect>
    </aop:config>
</beans>
```

**任务**：
- [ ] 创建 UserService 接口和实现类
- [ ] 创建 LogAspect 切面类
- [ ] 实现前置通知：记录方法名和参数
- [ ] 实现后置通知：记录返回值

---

### 练习 2：注解方式 AOP [60min]

**目标**：使用注解实现事务切面

```java
@Aspect
@Component
public class TransactionAspect {
    
    // 切点：所有 Service 层的增删改方法
    @Pointcut("execution(* com.example.service..*.*(..)) && " +
              "!execution(* com.example.service..*get*(..))")
    public void transactionPointcut() {}
    
    @Around("transactionPointcut()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("开启事务...");
        try {
            Object result = pjp.proceed();
            System.out.println("提交事务...");
            return result;
        } catch (Exception e) {
            System.out.println("回滚事务...");
            throw e;
        } finally {
            System.out.println("关闭连接...");
        }
    }
}
```

**任务**：
- [ ] 引入 spring-boot-starter-aop 依赖
- [ ] 创建 @Aspect 切面类
- [ ] 实现环绕通知模拟事务控制
- [ ] 使用 @Order 控制切面执行顺序

---

### 练习 3：执行顺序控制 [30min]

**目标**：理解多个切面的执行顺序

```java
@Aspect
@Component
@Order(1)  // 数字越小优先级越高
public class LogAspect2 {
    @Before("execution(* com.example.service.*.*(..))")
    public void log2() {
        System.out.println("LogAspect2 - Before");
    }
}
```

**任务**：
- [ ] 创建两个切面，添加 @Order
- [ ] 观察执行顺序
- [ ] 理解 Order 的优先级规则

---

### 练习 4：手写 JDK 动态代理 [30min]

**目标**：手动实现动态代理，理解底层原理

```java
public class JDKProxyDemo {
    
    public static void main(String[] args) {
        // 创建目标对象
        UserService target = new UserServiceImpl();
        
        // 创建代理对象
        UserService proxy = (UserService) Proxy.newProxyInstance(
            target.getClass().getClassLoader(),
            target.getClass().getInterfaces(),
            (proxy1, method, args1) -> {
                System.out.println("Before: " + method.getName());
                Object result = method.invoke(target, args1);
                System.out.println("After: " + method.getName());
                return result;
            }
        );
        
        proxy.addUser("Tom");
    }
}
```

**任务**：
- [ ] 手写上述代码并运行
- [ ] 对比代理对象和目标对象的类型
- [ ] 理解为何需要接口

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`JdkDynamicAopProxy`**
   - JDK 代理实现
   - invoke() 方法流程

2. **`CglibAopProxy`**
   - CGLIB 代理实现
   - Enhancer 使用

3. **`ReflectiveMethodInvocation`**
   - AOP 调用链实现

### 笔记整理

- [ ] 画出 AOP 执行流程图
- [ ] 对比 JDK 和 CGLIB 代理的优缺点

---

## ❓ 自测题

1. AOP 中 Join Point 和 Pointcut 的区别？
2. @Around 通知如何获取方法参数？
3. Spring AOP 默认使用哪种代理方式？为什么？
4. 同一个类中方法调用另一个方法，AOP 会生效吗？为什么？
5. 如何让 private 方法也能被 AOP 增强？

---

## 📎 参考资料

- [Spring AOP 官方文档](https://docs.spring.io/spring-framework/docs/current/reference/html/core.html#aop)
- 尚硅谷 Java 视频：P101-120
