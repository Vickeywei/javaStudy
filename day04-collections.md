# Day 4：集合框架

> 日期：第1周 第4天 | 目标：掌握 Java 集合框架核心类

---

## 📖 上午理论学习（2小时）

### 1. 集合概述 [20min]
- [ ] 集合 vs 数组
- [ ] 集合框架继承关系图
- [ ] Collection 接口方法

### 2. List 集合 [40min]
- [ ] ArrayList（数组结构，查询快，增删慢）
- [ ] LinkedList（链表结构，增删快，查询慢）
- [ ] 常见方法：add, remove, get, set, indexOf, contains

### 3. Set 集合 [30min]
- [ ] HashSet（哈希表，无序唯一）
- [ ] LinkedHashSet（链表+哈希，有序唯一）
- [ ] TreeSet（红黑树，排序唯一）
- [ ] 去重原理：hashCode + equals

### 4. Map 集合 [30min]
- [ ] HashMap（数组+链表+红黑树，JDK 8+）
- [ ] LinkedHashMap（有序）
- [ ] TreeMap（红黑树，排序）
- [ ] 常见方法：put, get, remove, keySet, entrySet

---

## 💻 下午实战练习（3小时）

### 练习 1：ArrayList 练习 [45min]

```java
import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        
        // 添加元素
        list.add("苹果");
        list.add("香蕉");
        list.add("橙子");
        list.add(1, "葡萄");  // 插入到指定位置
        
        System.out.println("元素个数：" + list.size());
        System.out.println("是否为空：" + list.isEmpty());
        System.out.println("包含苹果：" + list.contains("苹果"));
        
        // 遍历方式1：for 循环
        System.out.println("\n=== for 循环 ===");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        
        // 遍历方式2：增强 for
        System.out.println("\n=== 增强 for ===");
        for (String s : list) {
            System.out.println(s);
        }
        
        // 遍历方式3：Iterator
        System.out.println("\n=== Iterator ===");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String s = it.next();
            System.out.println(s);
            // it.remove();  // 迭代过程中删除
        }
        
        // 删除元素
        list.remove("香蕉");
        list.remove(0);
        
        System.out.println("\n删除后：" + list);
    }
}
```

**任务**：
- [ ] 创建 ArrayList 并练习 CRUD 操作
- [ ] 练习三种遍历方式

---

### 练习 2：LinkedList 练习 [30min]

```java
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        
        // 添加元素
        linkedList.add("A");
        linkedList.addFirst("0");  // 头部添加
        linkedList.addLast("Z");   // 尾部添加
        linkedList.push("P");      // 类似 addFirst
        
        System.out.println(linkedList);  // [0, A, P, Z]
        
        // 获取元素
        System.out.println(linkedList.getFirst());
        System.out.println(linkedList.getLast());
        System.out.println(linkedList.peek());  // 获取但不移除
        
        // 删除元素
        System.out.println(linkedList.removeFirst());
        System.out.println(linkedList.poll());  // 获取并移除头部
        
        // 实现队列功能
        // add() -> offer()
        // remove() -> poll()
        // element() -> peek()
    }
}
```

**任务**：
- [ ] 练习 LinkedList 特有方法
- [ ] 理解 ArrayList 和 LinkedList 的区别

---

### 练习 3：HashSet 去重原理 [45min]

```java
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<Student> set = new HashSet<>();
        
        Student s1 = new Student("张三", 20);
        Student s2 = new Student("李四", 22);
        Student s3 = new Student("张三", 20);  // 和 s1 内容相同
        
        set.add(s1);
        set.add(s2);
        set.add(s3);  // 能否添加成功？
        
        System.out.println("Set 大小：" + set.size());
        // 输出 2：s1 和 s3 认为是同一个对象（根据 hashCode 和 equals）
        
        // 遍历
        for (Student s : set) {
            System.out.println(s);
        }
    }
}

// Student 类需要重写 hashCode 和 equals
class Student {
    private String name;
    private int age;
    
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return age == student.age && name.equals(student.name);
    }
    
    @Override
    public String toString() {
        return "Student{name='" + name + '\'' + ", age=" + age + '}';
    }
}
```

**任务**：
- [ ] 理解 HashSet 去重原理
- [ ] 重写 Student 的 hashCode 和 equals 方法

---

### 练习 4：HashMap 练习 [60min]

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        
        // 添加元素
        map.put("苹果", 5);
        map.put("香蕉", 3);
        map.put("橙子", 8);
        map.put("苹果", 10);  // key 相同，value 覆盖
        
        System.out.println("元素个数：" + map.size());
        System.out.println("苹果数量：" + map.get("苹果"));
        
        // 遍历方式1：keySet
        System.out.println("\n=== keySet ===");
        for (String key : map.keySet()) {
            System.out.println(key + " = " + map.get(key));
        }
        
        // 遍历方式2：entrySet
        System.out.println("\n=== entrySet ===");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        
        // 其他方法
        System.out.println("包含key：" + map.containsKey("苹果"));
        System.out.println("包含value：" + map.containsValue(10));
        
        // 删除
        map.remove("香蕉");
    }
}
```

**任务**：
- [ ] 练习 HashMap 常用方法
- [ ] 两种遍历方式的对比

---

## 📚 晚间源码阅读（1小时）

### 必读源码

1. **`ArrayList`**
   - `add()` 方法实现
   - `grow()` 扩容机制

2. **`HashMap`**
   - `put()` 方法实现
   - 哈希冲突解决（链表 + 红黑树）

3. **`HashSet`**
   - 底层其实是用 HashMap

### 笔记整理
- [ ] ArrayList vs LinkedList 区别
- [ ] HashMap 底层数据结构
- [ ] HashSet 去重原理

---

## ❓ 自测题

1. ArrayList 和 LinkedList 的区别？
2. HashMap 的底层数据结构？
3. HashSet 如何保证元素唯一？
4. 什么是哈希冲突？
5. HashMap 和 HashTable 的区别？

---

## 📎 参考资料

- 尚硅谷 Java 基础视频：P80-120
- JDK 源码 ArrayList、HashMap
