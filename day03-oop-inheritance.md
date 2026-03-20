# Day 3：面向对象进阶 - 继承与多态

> 日期：第1周 第3天 | 目标：掌握继承、抽象类、接口、多态

---

## 📖 上午理论学习（2小时）

### 1. 继承 [45min]
- [ ] 继承的概念和意义
- [ ] extends 关键字
- [ ] 子类不能继承的内容
  - 构造器（但可以调用）
  - private 成员
  - 静态成员
- [ ] 方法重写（Override）
- [ ] super 关键字

### 2. 抽象类 [45min]
- [ ] 抽象方法和抽象类
- [ ] abstract 关键字
- [ ] 抽象类的特征
  - 不能实例化
  - 可以有抽象方法和普通方法
  - 构造器有意义（供子类调用）

### 3. 接口 [30min]
- [ ] 接口的概念
- [ ] interface 关键字
- [ ] 接口成员
  - JDK 7：常量、抽象方法
  - JDK 8：默认方法、静态方法
  - JDK 9：私有方法

---

## 💻 下午实战练习（3小时）

### 练习 1：继承实现 [60min]

```java
// 1. 父类：Person
public class Person {
    protected String name;  // protected 子类可见
    protected int age;
    
    public Person() {
    }
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " 正在吃饭");
    }
    
    public void sleep() {
        System.out.println(name + " 正在睡觉");
    }
}

// 2. 子类：Student
public class Student extends Person {
    private String studentId;
    private String major;
    private double score;
    
    public Student() {
    }
    
    public Student(String name, int age, String studentId) {
        super(name, age);  // 调用父类构造器
        this.studentId = studentId;
    }
    
    // 方法重写
    @Override
    public void eat() {
        System.out.println(name + " 学生在食堂吃饭");
    }
    
    // 子类特有方法
    public void study() {
        System.out.println(name + " 正在学习");
    }
    
    public void exam() {
        System.out.println(name + " 考试得了 " + score + " 分");
    }
}

// 3. 测试
public class Test {
    public static void main(String[] args) {
        Student s = new Student("张三", 20, "S001");
        s.eat();     // 调用重写后的方法
        s.study();   // 子类特有方法
        s.sleep();   // 继承自父类的方法
    }
}
```

**任务**：
- [ ] 创建 Person 父类
- [ ] 创建 Student 子类
- [ ] 使用 super 调用父类构造器
- [ ] 实现方法重写

---

### 练习 2：抽象类实现 [45min]

```java
// 抽象类：Animal
public abstract class Animal {
    private String name;
    
    public Animal() {
    }
    
    public Animal(String name) {
        this.name = name;
    }
    
    // 抽象方法：没有方法体
    public abstract void cry();
    
    // 抽象类可以有普通方法
    public void eat() {
        System.out.println(name + " 正在吃东西");
    }
    
    public String getName() {
        return name;
    }
}

// 具体子类：Dog
public class Dog extends Animal {
    public Dog() {
    }
    
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void cry() {
        System.out.println(getName() + " 汪汪叫");
    }
}

// 具体子类：Cat
public class Cat extends Animal {
    public Cat() {
    }
    
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void cry() {
        System.out.println(getName() + " 喵喵叫");
    }
}

// 测试
public class Test {
    public static void main(String[] args) {
        // Animal a = new Animal();  // 错误：抽象类不能实例化
        Animal dog = new Dog("旺财");
        dog.cry();  // 运行时调用 Dog 的 cry()
        dog.eat();
        
        Animal cat = new Cat("咪咪");
        cat.cry();
    }
}
```

**任务**：
- [ ] 创建抽象类 Animal
- [ ] 创建 Dog、Cat 子类
- [ ] 理解抽象类的使用场景

---

### 练习 3：接口实现 [60min]

```java
// 接口：Flyable（可飞行的）
public interface Flyable {
    // 接口中的属性都是常量
    String NAME = "飞机";
    
    // 抽象方法
    void fly();
    
    // JDK 8 默认方法
    default void takeOff() {
        System.out.println("起飞");
    }
    
    default void land() {
        System.out.println("降落");
    }
    
    // 静态方法
    static void check() {
        System.out.println("检查飞行状态");
    }
}

// 接口：Swimable（可游泳的）
public interface Swimable {
    void swim();
}

// 实现类：Airplane
public class Airplane implements Flyable {
    private String model;
    
    public Airplane(String model) {
        this.model = model;
    }
    
    @Override
    public void fly() {
        System.out.println(model + " 正在飞行");
    }
}

// 实现类：Amphibian（水陆两栖）
public class Amphibian implements Flyable, Swimable {
    @Override
    public void fly() {
        System.out.println("两栖动物在空中滑翔");
    }
    
    @Override
    public void swim() {
        System.out.println("两栖动物在水中游泳");
    }
}

// 测试
public class Test {
    public static void main(String[] args) {
        Flyable f = new Airplane("波音747");
        f.fly();
        f.takeOff();
        
        Amphibian a = new Amphibian();
        a.fly();
        a.swim();
    }
}
```

**任务**：
- [ ] 创建 Flyable 接口
- [ ] 实现类实现接口
- [ ] 理解接口的多实现
- [ ] 理解默认方法和静态方法

---

### 练习 4：多态 [45min]

```java
// 父类：Animal
public class Animal {
    public void cry() {
        System.out.println("动物发出声音");
    }
}

// 子类：Dog
public class Dog extends Animal {
    @Override
    public void cry() {
        System.out.println("汪汪汪");
    }
}

// 子类：Cat
public class Cat extends Animal {
    @Override
    public void cry() {
        System.out.println("喵喵喵");
    }
}

// 测试：多态
public class Test {
    // 方法参数多态
    public static void animalCry(Animal animal) {
        animal.cry();  // 运行时决定调用哪个类的方法
    }
    
    public static void main(String[] args) {
        // 父类引用指向子类对象
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        
        a1.cry();  // 输出：汪汪汪
        a2.cry();  // 输出：喵喵喵
        
        // 传递不同对象
        animalCry(new Dog());  // 汪汪汪
        animalCry(new Cat());  // 喵喵喵
    }
}
```

**多态的好处**：
1. 替换性：父类可以替换子类
2. 扩展性：增加子类不影响原有代码
3. 灵活性：方法参数可以使用父类类型

**任务**：
- [ ] 理解多态的概念
- [ ] 实现方法参数多态
- [ ] 理解向上转型和向下转型

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] 继承 vs 实现接口的区别
- [ ] 抽象类 vs 接口的区别
- [ ] 多态的三个必要条件

---

## ❓ 自测题

1. Java 中继承和接口的区别？
2. 抽象类和接口的区别？
3. 方法重写和方法重载的区别？
4. 什么是向上转型和向下转型？
5. 多态的实现原理？

---

## 📎 参考资料

- 尚硅谷 Java 基础视频：P41-60
- 《Java 核心技术》卷 I：第4章
