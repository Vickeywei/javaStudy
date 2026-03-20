# Day 1：Java 环境搭建与基础语法

> 日期：第1周 第1天 | 目标：掌握 Java 开发环境配置和基础语法

---

## 📖 上午理论学习（2小时）

### 1. Java 概述 [20min]
- [ ] Java 发展历史（Java 8/11/17/21）
- [ ] JVM、JDK、JRE 区别
- [ ] Java 平台版本选择建议

### 2. 开发环境搭建 [40min]
- [ ] JDK 下载与安装（推荐 JDK 17+）
- [ ] 环境变量配置（PATH、CLASSPATH）
- [ ] IDEA 安装与配置
- [ ] 第一个 Hello World 程序

### 3. 基础语法 [60min]
- [ ] 变量和数据类型
  - 基本数据类型（byte, short, int, long, float, double, boolean, char）
  - 引用数据类型
- [ ] 运算符
  - 算术运算符、关系运算符、逻辑运算符
  - 位运算符、三元运算符
- [ ] 注释与编码规范

---

## 💻 下午实战练习（3小时）

### 练习 1：IDEA 入门 [30min]

**任务**：
- [ ] 创建第一个 Java 项目
- [ ] 创建第一个类并运行
- [ ] 常用快捷键练习
  - `psvm` - main 方法
  - `sout` - System.out.println()
  - `Ctrl + D` - 复制行
  - `Ctrl + Y` - 删除行
  - `Ctrl + Alt + L` - 格式化代码

---

### 练习 2：数据类型练习 [60min]

```java
public class DataTypeDemo {
    public static void main(String[] args) {
        // 基本数据类型
        byte b = 127;
        short s = 32767;
        int i = 2147483647;
        long l = 9223372036854775807L;  // 需要加 L
        float f = 3.14f;  // 需要加 f
        double d = 3.1415926;
        boolean flag = true;
        char c = 'A';
        
        // 类型转换
        int num = 100;
        double dNum = num;  // 自动类型转换
        
        double d2 = 3.99;
        int i2 = (int)d2;  // 强制类型转换（截断）
        
        // 字符串转基本类型
        String str = "123";
        int parseInt = Integer.parseInt(str);
    }
}
```

**任务**：
- [ ] 编写上述代码并运行
- [ ] 理解自动类型转换和强制类型转换
- [ ] 了解精度丢失问题

---

### 练习 3：运算符练习 [60min]

```java
public class OperatorDemo {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;
        
        // 算术运算符
        System.out.println("a + b = " + (a + b));  // 13
        System.out.println("a - b = " + (a - b));  // 7
        System.out.println("a * b = " + (a * b));  // 30
        System.out.println("a / b = " + (a / b));  // 3（整数除法）
        System.out.println("a % b = " + (a % b));  // 1
        
        // 自增自减
        int c = 5;
        System.out.println(++c);  // 6（前自增）
        System.out.println(c++);  // 6（后自增），c 变为 7
        
        // 逻辑运算
        boolean b1 = true;
        boolean b2 = false;
        System.out.println(b1 && b2);  // false
        System.out.println(b1 || b2);  // true
        System.out.println(!b1);        // false
        
        // 三元运算符
        int max = (a > b) ? a : b;
        System.out.println("max = " + max);
    }
}
```

**任务**：
- [ ] 运行上述代码，观察结果
- [ ] 区分 ++a 和 a++ 的区别 ++ 在前先++并且先加再参与运算 ++在后 后加加 先运算再+1
- [ ] 理解 & 和 &&、| 和 || 的区别 与位运算符和逻辑运算符，后两者会短路，前者不会短路会进行按位与和按位或运算

---

### 练习 4：Scanner 用户交互 [30min]

```java
import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("请输入姓名：");
        String name = scanner.nextLine();
        
        System.out.print("请输入年龄：");
        int age = scanner.nextInt();
        
        System.out.print("请输入身高（米）：");
        double height = scanner.nextDouble();
        
        System.out.println("姓名：" + name);
        System.out.println("年龄：" + age);
        System.out.println("身高：" + height);
        
        scanner.close();
    }
}
```

**任务**：
- [ ] 实现用户输入交互
- [ ] 练习各种 nextXxx() 方法

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] Java 基本数据类型汇总表
- [ ] 运算符优先级
- [ ] IDEA 常用快捷键

---

## ❓ 自测题

1. JDK、JRE、JVM 的区别？
2. Java 中 float 和 double 的区别？单精度浮点数 内存小 精度小和双精度浮点数 内存大，精度稿
3. ++i 和 i++ 的区别？
4. & 和 && 的区别？
5. 如何配置 JAVA_HOME 环境变量？

---

## 📎 参考资料

- 菜鸟教程：Java 基础语法
- IDEA 官方文档
