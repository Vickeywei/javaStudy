# Day 6：Lambda 表达式与函数式编程

> 日期：第1周 第6天 | 目标：掌握 Lambda 表达式和函数式接口

---

## 📖 上午理论学习（2小时）

### 1. 函数式接口 [30min]
- [ ] 什么是函数式接口
- [ ] @FunctionalInterface 注解
- [ ] 常见函数式接口
  - Runnable、Callable
  - Supplier<T>（无参返回）
  - Consumer<T>（消费参数，无返回）
  - Function<T,R>（输入T返回R）
  - Predicate<T>（输入T返回boolean）
  - BiFunction、BiConsumer、BiPredicate

### 2. Lambda 表达式 [60min]
- [ ] Lambda 语法
  - `(parameters) -> expression`
  - `(parameters) -> { statements; }`
- [ ] Lambda 省略写法
  - 参数类型省略
  - 单参数括号省略
  - 单语句 return 省略
- [ ] Lambda 作用域
  - 访问局部变量（隐式 final）
  - 访问成员变量
  - 访问静态变量

### 3. 方法引用 [30min]
- [ ] 静态方法引用：`ClassName::staticMethod`
- [ ] 实例方法引用：`instance::instanceMethod`
- [ ] 构造方法引用：`ClassName::new`

---

## 💻 下午实战练习（3小时）

### 练习 1：函数式接口使用 [45min]

```java
import java.util.function.*;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        // Supplier：无参数返回
        Supplier<String> supplier = () -> "Hello Supplier";
        System.out.println(supplier.get());
        
        // Consumer：消费数据，无返回
        Consumer<String> consumer = s -> System.out.println("消费：" + s);
        consumer.accept("苹果");
        
        // 链式 Consumer
        Consumer<String> c1 = s -> System.out.println("C1:" + s);
        Consumer<String> c2 = s -> System.out.println("C2:" + s);
        consumer.andThen(c2).accept("测试");
        
        // Function：输入T返回R
        Function<Integer, String> function = i -> "数字：" + i;
        System.out.println(function.apply(100));
        
        // Predicate：返回boolean
        Predicate<Integer> isEven = i -> i % 2 == 0;
        System.out.println("10是偶数：" + isEven.test(10));
        
        // 组合 Predicate
        Predicate<Integer> isPositive = i -> i > 0;
        Predicate<Integer> result = isPositive.and(isEven);
        System.out.println("10是正偶数：" + result.test(10));
        
        // BiFunction：两个参数
        BiFunction<Integer, Integer, String> biFunc = (a, b) -> "和：" + (a + b);
        System.out.println(biFunc.apply(5, 3));
    }
}
```

**任务**：
- [ ] 练习各种函数式接口
- [ ] 理解 Predicate 组合方法

---

### 练习 2：Lambda 实战 - 集合操作 [60min]

```java
import java.util.*;
import java.util.stream.*;

public class LambdaCollectionDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Tom", "Jerry", "Mike", "Alice", "Bob");
        
        // 1. forEach 遍历
        names.forEach(name -> System.out.println(name));
        names.forEach(System.out::println);  // 方法引用
        
        // 2. filter 过滤
        List<String> result = names.stream()
            .filter(s -> s.length() > 3)
            .collect(Collectors.toList());
        System.out.println("长度大于3的：" + result);
        
        // 3. map 转换
        List<String> upperCase = names.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("大写：" + upperCase);
        
        // 4. sorted 排序
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9);
        List<Integer> sorted = numbers.stream()
            .sorted()
            .collect(Collectors.toList());
        System.out.println("排序后：" + sorted);
        
        // 5. limit 和 skip
        List<Integer> limited = numbers.stream()
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("前3个：" + limited);
        
        // 6. reduce 聚合
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("总和：" + sum);
        
        // 7. groupingBy 分组
        List<User> users = Arrays.asList(
            new User("Tom", 20),
            new User("Jerry", 22),
            new User("Mike", 20)
        );
        
        Map<Integer, List<User>> grouped = users.stream()
            .collect(Collectors.groupingBy(User::getAge));
        System.out.println("按年龄分组：" + grouped);
        
        // 8. findFirst/findAny
        Optional<String> first = names.stream()
            .filter(s -> s.startsWith("T"))
            .findFirst();
        System.out.println("T开头：" + first.orElse("无"));
    }
}

class User {
    private String name;
    private int age;
    
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
}
```

**任务**：
- [ ] 练习 Stream API 各方法
- [ ] 实现复杂数据处理

---

### 练习 3：方法引用 [45min]

```java
import java.util.function.*;

public class MethodReferenceDemo {
    public static void main(String[] args) {
        // 1. 静态方法引用
        Function<Double, Long> staticRef = Math::round;
        System.out.println("四舍五入：" + staticRef.apply(3.5));
        
        // 2. 实例方法引用（对象实例）
        String str = "Hello";
        Supplier<Integer> lenRef = str::length;
        System.out.println("字符串长度：" + lenRef.get());
        
        // 3. 实例方法引用（类）
        Function<String, Integer> instanceRef = String::length;
        System.out.println("字符串长度：" + instanceRef.apply("World"));
        
        // 4. 构造方法引用
        Supplier<Student> studentSupplier = Student::new;
        Student s = studentSupplier.get();
        
        Function<String, Student> studentFunc = Student::new;
        Student s2 = studentFunc.apply("张三");
        
        // 5. 数组构造方法引用
        Function<Integer, int[]> arrayRef = int[]::new;
        int[] arr = arrayRef.apply(10);
    }
}

class Student {
    private String name;
    
    public Student() {
    }
    
    public Student(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "Student{name='" + name + "'}";
    }
}
```

**任务**：
- [ ] 区分四种方法引用
- [ ] 使用方法引用简化代码

---

### 练习 4：实战 - 用户管理 [30min]

```java
public class UserManager {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
            new User("张三", "男", 25, 5000),
            new User("李四", "女", 30, 8000),
            new User("王五", "男", 28, 6000),
            new User("赵六", "女", 35, 12000),
            new User("钱七", "男", 22, 4000)
        );
        
        // 1. 找出工资大于6000的员工
        users.stream()
            .filter(u -> u.getSalary() > 6000)
            .forEach(System.out::println);
        
        // 2. 计算平均工资
        double avgSalary = users.stream()
            .mapToInt(User::getSalary)
            .average()
            .orElse(0);
        System.out.println("平均工资：" + avgSalary);
        
        // 3. 按工资排序
        users.stream()
            .sorted(Comparator.comparingInt(User::getSalary).reversed())
            .forEach(System.out::println);
        
        // 4. 按性别分组
        Map<String, List<User>> byGender = users.stream()
            .collect(Collectors.groupingBy(User::getGender));
        System.out.println("按性别分组：" + byGender);
    }
}
```

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] 常见函数式接口汇总
- [ ] Lambda 省略规则
- [ ] 方法引用四种形式

---

## ❓ 自测题

1. 什么是函数式接口？
2. @FunctionalInterface 的作用？
3. forEach 和 stream().forEach 的区别？
4. map 和 flatMap 的区别？
5. 方法引用 `String::compareTo` 是什么类型？

---

## 📎 参考资料

- 尚硅谷 Java 8 新特性视频
- 《Java 实战》第4版
