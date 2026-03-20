# Day 7：阶段总结与 Maven/IDEA 深入

> 日期：第1周 第7天 | 目标：掌握 Maven 使用和 IDE 高级技巧

---

## 📖 上午理论学习（2小时）

### 1. Maven 核心概念 [45min]
- [ ] Maven 是什么（项目构建工具）
- [ ] 坐标体系（groupId、artifactId、version）
- [ ] 生命周期（clean、default、site）
- [ ] 依赖管理（scope、传递依赖、冲突解决）

### 2. Maven 使用 [45min]
- [ ] Maven 命令
  - `mvn clean compile` - 编译
  - `mvn clean package` - 打包
  - `mvn clean install` - 安装到本地仓库
  - `mvn clean deploy` - 部署到远程仓库
- [ ] Maven 仓库（本地、中央、私服）
- [ ] pom.xml 核心配置

### 3. Git 基础 [30min]
- [ ] Git 安装和配置
- [ ] 常用命令
  - `git init`、`git clone`
  - `git add`、`git commit`
  - `git push`、`git pull`
  - `git branch`、`git checkout`

---

## 💻 下午实战练习（3小时）

### 练习 1：Maven 项目创建 [60min]

```bash
# 命令行创建 Maven 项目
mvn archetype:generate \
  -DgroupId=com.example \
  -DartifactId=user-management \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DinteractiveMode=false
```

```xml
<!-- pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>user-management</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.source>17</maven.compiler.source>
        <maven.compiler.target>17</maven.compiler.target>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <!-- JUnit 测试 -->
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>5.10.0</version>
            <scope>test</scope>
        </dependency>
        
        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <version>1.18.30</version>
            <scope>provided</scope>
        </dependency>
    </dependencies>
</project>
```

**任务**：
- [ ] 创建 Maven 项目
- [ ] 配置 pom.xml 依赖
- [ ] 执行 Maven 命令

---

### 练习 2：IDEA 高级技巧 [60min]

**任务**：
- [ ] 掌握常用快捷键
  - `Ctrl + Shift + Alt + T` - 重构
  - `Ctrl + Alt + M` - 提取方法
  - `Ctrl + Shift + U` - 大小写转换
  - `Shift + F6` - 重命名
- [ ] 代码模板（Live Templates）
- [ ] 断点调试技巧
  - 条件断点
  - 变量断点
  - 方法断点
- [ ] 插件安装
  - Lombok
  - MyBatisX
  - Translation

---

### 练习 3：第一周综合练习 [60min]

**目标**：综合运用本周所学知识

**练习题**：

```java
// 1. 创建一个用户类 User，包含：
//    - id, username, password, email, age, status
//    - 使用 Lombok 简化代码

// 2. 使用 ArrayList 存储多个用户对象

// 3. 实现功能：
//    - 添加用户
//    - 根据 id 删除用户
//    - 根据用户名查找用户
//    - 统计年龄大于 20 的用户数量
//    - 使用 Lambda 表达式排序

// 4. 使用 HashMap 统计用户名出现次数

// 5. 自定义异常类，处理各种异常情况

public class UserManager {
    public static void main(String[] args) {
        // 实现上述功能
    }
}
```

**任务**：
- [ ] 完成综合练习
- [ ] 整理代码提交到 Git

---

## 📚 晚间总结（1小时）

### 第一周知识点回顾

```
Java 基础
├── Day 1-2: 基础语法 + 面向对象
│   ├── 变量、数据类型、运算符
│   ├── 类、对象、封装
│   ├── 构造器、this 关键字
├── Day 3: 继承与多态
│   ├── 继承、super、方法重写
│   ├── 抽象类、接口
│   ├── 多态、向上/向下转型
├── Day 4: 集合框架
│   ├── List (ArrayList, LinkedList)
│   ├── Set (HashSet, TreeSet)
│   ├── Map (HashMap, TreeMap)
├── Day 5: 异常 + 泛型 + 枚举
│   ├── 异常处理机制
│   ├── 泛型类/接口/方法
│   ├── 枚举定义和使用
├── Day 6: Lambda + Stream
│   ├── 函数式接口
│   ├── Lambda 表达式
│   ├── Stream API
├── Day 7: 工具
│   ├── Maven 项目管理
│   ├── Git 版本控制
│   └── IDEA 技巧
```

---

## ❓ 自测题

1. Maven 的生命周期有哪些？
2. groupId、artifactId、version 的作用？
3. 依赖 scope 有哪些值？
4. Git 中 add 和 commit 的区别？
5. 如何解决 Maven 依赖冲突？

---

## 📎 参考资料

- Maven 官方文档：https://maven.apache.org/
- Git 教程：https://git-scm.com/book/zh/v2
- IDEA 技巧视频
