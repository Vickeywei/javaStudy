# Day 5：异常处理、泛型、枚举

> 日期：第1周 第5天 | 目标：掌握 Java 高级特性

---

## 📖 上午理论学习（2小时）

### 1. 异常处理 [60min]
- [ ] 异常体系结构（Throwable、Error、Exception）
- [ ] 编译时异常 vs 运行时异常
- [ ] 异常处理方式
  - try-catch-finally
  - throws 声明异常
  - throw 抛出异常
- [ ] 自定义异常

### 2. 泛型 [40min]
- [ ] 泛型的概念
- [ ] 泛型类、泛型接口、泛型方法
- [ ] 泛型通配符
  - `<?>` 无限制
  - `<? extends T>` 上限
  - `<? super T>` 下限

### 3. 枚举 [20min]
- [ ] 枚举的定义和使用
- [ ] 枚举常用方法
- [ ] 枚举实现接口

---

## 💻 下午实战练习（3小时）

### 练习 1：异常处理练习 [60min]

```java
public class ExceptionDemo {
    public static void main(String[] args) {
        // 1. try-catch 捕获异常
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("除数不能为0：" + e.getMessage());
        }
        
        // 2. 多个 catch
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);  // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组索引越界");
        } catch (Exception e) {
            System.out.println("其他异常：" + e.getMessage());
        } finally {
            System.out.println("finally 总是执行");
        }
        
        // 3. throws 声明异常
        try {
            method1();
        } catch (FileNotFoundException e) {
            System.out.println("文件未找到");
        }
    }
    
    public static void method1() throws FileNotFoundException {
        // 继续抛出异常
        throw new FileNotFoundException("文件不存在");
    }
}

// 自定义异常
class BusinessException extends RuntimeException {
    public BusinessException() {
    }
    
    public BusinessException(String message) {
        super(message);
    }
}
```

**任务**：
- [ ] 练习 try-catch-finally
- [ ] 创建自定义异常类
- [ ] 理解 throws 和 throw 的区别

---

### 练习 2：泛型练习 [60min]

```java
// 泛型类
class Box<T> {
    private T content;
    
    public void set(T content) {
        this.content = content;
    }
    
    public T get() {
        return content;
    }
}

// 泛型接口
interface Repository<T> {
    void save(T entity);
    T findById(Long id);
}

// 泛型实现类
class UserRepository implements Repository<User> {
    @Override
    public void save(User entity) {
        System.out.println("保存用户：" + entity);
    }
    
    @Override
    public User findById(Long id) {
        return new User();
    }
}

// 泛型方法
class GenericMethod {
    public static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.println(item);
        }
    }
    
    public static <T extends Number> void printNumber(T num) {
        System.out.println("数字：" + num);
    }
}

// 测试
public class GenericTest {
    public static void main(String[] args) {
        // 泛型类
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        String str = stringBox.get();
        
        Box<Integer> intBox = new Box<>();
        intBox.set(100);
        
        // 泛型方法
        String[] names = {"Tom", "Jerry"};
        GenericMethod.printArray(names);
        
        // 泛型通配符
        printElement(stringBox);
    }
    
    // ? extends T：只能读取，不能写入
    public static void printElement(Box<? extends Number> box) {
        Number num = box.get();  // 可以读取
        // box.set(10);  // 编译错误：不能写入
    }
}
```

**任务**：
- [ ] 创建泛型类
- [ ] 实现泛型接口
- [ ] 编写泛型方法
- [ ] 理解通配符的使用

---

### 练习 3：枚举练习 [45min]

```java
// 1. 基本枚举
enum Season {
    SPRING, SUMMER, AUTUMN, WINTER
}

// 2. 带属性的枚举
enum Level {
    LOW(1, "低"),
    MEDIUM(2, "中"),
    HIGH(3, "高");
    
    private final int code;
    private final String desc;
    
    Level(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
    
    public int getCode() {
        return code;
    }
    
    public String getDesc() {
        return desc;
    }
    
    // 根据 code 获取枚举
    public static Level fromCode(int code) {
        for (Level level : values()) {
            if (level.code == code) {
                return level;
            }
        }
        return null;
    }
}

// 3. 枚举实现接口
interface Description {
    String getDescription();
}

enum Color implements Description {
    RED {
        @Override
        public String getDescription() {
            return "红色";
        }
    },
    GREEN {
        @Override
        public String getDescription() {
            return "绿色";
        }
    };
}

// 测试
public class EnumTest {
    public static void main(String[] args) {
        // 使用枚举
        Season season = Season.SPRING;
        System.out.println(season.name());
        System.out.println(season.ordinal());
        
        // 遍历枚举
        for (Season s : Season.values()) {
            System.out.println(s);
        }
        
        // 枚举属性
        System.out.println(Level.HIGH.getCode());
        System.out.println(Level.fromCode(2));
        
        // 枚举实现接口
        System.out.println(Color.RED.getDescription());
    }
}
```

**任务**：
- [ ] 定义基本枚举
- [ ] 创建带属性的枚举
- [ ] 实现枚举与接口结合

---

## 📚 晚间总结（1小时）

### 笔记整理
- [ ] 异常处理机制流程图
- [ ] 泛型通配符对比
- [ ] 枚举常用方法

---

## ❓ 自测题

1. final、finally、finalize 的区别？
2. try-catch-finally 中 finally 一定会执行吗？
3. 泛型中 `<T>` 和 `<?>` 的区别？
4. 枚举的 ordinal() 方法返回什么？
5. 自定义异常通常继承哪个类？

---

## 📎 参考资料

- 尚硅谷 Java 基础视频
- 《Java 核心技术》卷 I
