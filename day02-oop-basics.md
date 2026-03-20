# Day 2：面向对象基础 - 类与对象

> 日期：第1周 第2天 | 目标：掌握面向对象编程核心概念

---

## 📖 上午理论学习（2小时）

### 1. 面向对象概述 [30min]
- [ ] 面向过程 vs 面向对象
- [ ] 面向对象三大特性：封装、继承、多态
- [ ] 类和对象的关系

### 2. 类和对象的定义 [45min]
- [ ] 类的定义（属性、方法、构造器）
- [ ] 对象的创建和使用
- [ ] 内存分析（栈、堆、方法区）

### 3. 封装 [45min]
- [ ] 为什么要封装
- [ ] private 访问修饰符
- [ ] getter/setter 方法
- [ ] this 关键字

---

## 💻 下午实战练习（3小时）

### 练习 1：定义类和创建对象 [60min]

```java
// 1. 定义 Student 类
public class Student {
    // 属性（特征）
    private String name;
    private int age;
    private String gender;
    private double score;
    
    // 构造器
    public Student() {
    }
    
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // 方法（行为）
    public void study() {
        System.out.println(name + " 正在学习...");
    }
    
    public void exam() {
        System.out.println(name + " 考试得了 " + score + " 分");
    }
    
    // getter/setter
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            System.out.println("年龄不合法");
            return;
        }
        this.age = age;
    }
    
    // 省略其他 getter/setter...
}

// 2. 测试类
public class StudentTest {
    public static void main(String[] args) {
        // 创建对象
        Student s1 = new Student();
        s1.setName("张三");
        s1.setAge(20);
        s1.setScore(95.5);
        
        // 调用方法
        s1.study();
        s1.exam();
        
        // 使用有参构造
        Student s2 = new Student("李四", 22);
        s2.study();
    }
}
```

**任务**：
- [ ] 创建 Student 类
- [ ] 实现构造器重载
- [ ] 在 age 的 setter 中添加年龄合法性校验
- [ ] 创建对象并调用方法

---

### 练习 2：实现图书管理系统 - 图书类 [60min]

```java
public class Book {
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int stock;
    
    public Book() {
    }
    
    public Book(String isbn, String title, String author, double price) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = 0;
    }
    
    // 售卖方法
    public double sell(int quantity) {
        if (quantity > stock) {
            System.out.println("库存不足！");
            return 0;
        }
        stock -= quantity;
        return price * quantity;
    }
    
    // 入库方法
    public void addStock(int quantity) {
        if (quantity > 0) {
            stock += quantity;
        }
    }
    
    // 打印图书信息
    public void display() {
        System.out.println("ISBN：" + isbn);
        System.out.println("书名：" + title);
        System.out.println("作者：" + author);
        System.out.println("价格：" + price);
        System.out.println("库存：" + stock);
    }
    
    // getters and setters
    // ...
}
```

**任务**：
- [ ] 创建 Book 类
- [ ] 实现 sell（售卖）和 addStock（入库）方法
- [ ] 创建测试类验证功能

---

### 练习 3：理解 this 关键字 [30min]

```java
public class ThisDemo {
    private String name;
    private int age;
    
    // this 区分成员变量和局部变量
    public void setName(String name) {
        this.name = name;  // this.name 表示成员变量
    }
    
    // this 调用构造器
    private String gender;
    private double score;
    
    public ThisDemo() {
    }
    
    public ThisDemo(String name) {
        this();  // 调用无参构造
        this.name = name;
    }
    
    public ThisDemo(String name, int age, String gender, double score) {
        this(name);  // 调用有参构造
        this.age = age;
        this.gender = gender;
        this.score = score;
    }
}
```

**任务**：
- [ ] 理解 this 的三种用法
- [ ] 使用 this 调用构造器简化代码

---

### 练习 4：代码测试与调试 [30min]

**任务**：
- [ ] 使用 IDEA 断点调试
- [ ] 观察对象创建时内存的变化
- [ ] 练习 F7（Step Into）、F8（Step Over）

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] 面向对象三大特性总结
- [ ] this 关键字作用
- [ ] 构造器重载规则

---

## ❓ 自测题

1. 面向对象和面向过程的区别？
2. 类和对象的关系？
3. 为什么需要封装？
4. this 关键字的作用？
5. 构造器能否被继承？

---

## 📎 参考资料

- 尚硅谷 Java 基础视频：P20-40
- 《Java 核心技术》卷 I
