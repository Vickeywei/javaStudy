-- Interview Master 测试数据
USE interview_db;

-- 插入分类
INSERT IGNORE INTO categories (name, parent_id, type, sort_order, status) VALUES
-- 语言分类
('Java', 0, 'language', 1, 1),
('Python', 0, 'language', 2, 1),
('Go', 0, 'language', 3, 1),
('JavaScript', 0, 'language', 4, 1),
('C++', 0, 'language', 5, 1),
-- 岗位分类
('后端开发', 0, 'position', 10, 1),
('前端开发', 0, 'position', 11, 1),
('全栈开发', 0, 'position', 12, 1),
('算法工程师', 0, 'position', 13, 1),
-- 难度
('简单', 0, 'difficulty', 20, 1),
('中等', 0, 'difficulty', 21, 1),
('困难', 0, 'difficulty', 22, 1);

-- 插入管理员
INSERT IGNORE INTO users (username, password, email, role, status, total_score) VALUES
('admin', '0192023a7bbd73250516f069df18b500', 'admin@interview.com', 3, 1, 1000),
('test', '098f6bcd4621d373cade4e832627b4f6', 'test@interview.com', 1, 1, 500);

-- 插入题目
INSERT IGNORE INTO questions (title, content, type, difficulty, answer, score, source, tags, status, created_by) VALUES
-- 选择题
('关于Java中的String，以下说法正确的是？', '以下关于Java中String类的说法，哪个是正确的？\n\nA. String是不可变类\nB. String是可变类\nC. String可以使用+进行拼接\nD. StringBuffer是线程安全的', 1, 1, 'A,C,D', 10, '原创', 'Java,String', 2, 1),
('Python中list和tuple的区别是？', '关于Python中list和tuple的区别，说法错误的是？\n\nA. list是可变的，tuple是不可变的\nB. 两者都可以存储任意类型的数据\nC. tuple支持增删改操作\nD. tuple可以作为字典的key', 1, 1, 'C', 10, '原创', 'Python,基础', 2, 1),
('Go语言中的make和new的区别是？', '关于Go语言中make和new的区别，说法正确的是？\n\nA. new返回指针，make返回引用\nB. make用于slice、map、channel\nC. new用于初始化值类型\nD. 以上都正确', 1, 2, 'D', 10, '原创', 'Go,基础', 2, 1),
('以下哪个不是Java的基本数据类型？', '在Java中，以下哪个不是基本数据类型？\n\nA. int\nB. String\nC. boolean\nD. double', 1, 1, 'B', 10, '原创', 'Java,基础', 2, 1),
('MySQL中索引的作用是？', '关于MySQL索引的说法，错误的是？\n\nA. 加快查询速度\nB. 会占用额外的存储空间\nC. 对所有操作都有加速作用\nD. 可以提高数据更新的效率', 1, 2, 'D', 10, '原创', 'MySQL,索引', 2, 1),
('Redis支持的数据结构有哪些？', '以下哪些是Redis支持的数据结构？（多选）\n\nA. String\nB. List\nC. Set\nD. Hash', 1, 1, 'A,B,C,D', 10, '原创', 'Redis,数据结构', 2, 1),
('Spring Boot的自动装配原理是？', '关于Spring Boot自动装配原理，说法正确的是？\n\nA. 通过@EnableAutoConfiguration注解启用\nB. Spring Boot会扫描META-INF/spring.factories\nC. 根据条件注解@Conditional判断是否生效\nD. 以上都正确', 1, 2, 'D', 10, '原创', 'SpringBoot,原理', 2, 1),
('HTTP状态码404表示？', '在HTTP协议中，状态码404表示什么？\n\nA. 服务器内部错误\nB. 请求的资源不存在\nC. 请求超时\nD. 权限不足', 1, 1, 'B', 10, '原创', 'HTTP,网络', 2, 1),
('Docker容器与虚拟机的区别是？', '关于Docker容器和传统虚拟机的区别，说法错误的是？\n\nA. 容器更轻量级\nB. 容器共享宿主机内核\nC. 容器需要完整操作系统\nD. 容器启动更快', 1, 2, 'C', 10, '原创', 'Docker,容器', 2, 1),
('Git中如何撤销最后一次提交？', '在Git中，想要撤销最后一次提交但保留修改，应该使用什么命令？\n\nA. git revert HEAD\nB. git reset --hard HEAD\nC. git reset --soft HEAD\nD. git checkout HEAD', 1, 2, 'C', 10, '原创', 'Git,版本控制', 2, 1),

-- 编程题
('两数之和', '给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出和为目标值 target 的那两个整数，并返回它们的数组下标。\n\n你可以假设每种输入只会对应一个答案，且同样的元素不能被重复利用。\n\n示例：\n输入：nums = [2,7,11,15], target = 9\n输出：[0,1]\n解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。', 2, 1, '遍历数组，使用哈希表存储已访问的元素及其下标，时间复杂度O(n)。', 20, 'LeetCode', '算法,数组', 2, 1),
('反转链表', '给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。\n\n示例：\n输入：1->2->3->4->5\n输出：5->4->3->2->1', 2, 2, '使用双指针或递归反转链表，注意边界条件处理。', 20, 'LeetCode', '算法,链表', 2, 1),
('合并两个有序数组', '给你两个有序数组 nums1 和 nums2，请你将它们合并成一个有序数组。\n\n示例：\n输入：nums1 = [1,2,3], nums2 = [2,5,6]\n输出：[1,2,2,3,5,6]', 2, 1, '使用双指针从后往前合并，避免移动元素。', 20, 'LeetCode', '算法,数组', 2, 1),
('实现单例模式', '请你实现一个Singleton类：\n1. Singleton类构造函数是私有的\n2. Singleton类可以被多次继承\n3. getInstance()方法返回Singleton的唯一实例\n\n确保线程安全', 2, 3, '使用双重检查锁定（DCL）或静态内部类实现。', 30, '原创', '设计模式,Java', 2, 1),
('二叉树的中序遍历', '给定一个二叉树的根节点 root ，返回它的中序遍历结果。\n\n示例：\n    1\n   / \\\n  2   3\n /\\\n4  5\n\n输出：[4,2,5,1,3]', 2, 2, '使用递归或迭代（栈）实现中序遍历。', 20, 'LeetCode', '算法,二叉树', 2, 1),
('有效的括号', '给定一个只包括 ''(''，'')''，''{''，''}''，''[''，'']'' 的字符串 s ，判断字符串是否有效。\n\n有效字符串需满足：\n1. 左括号必须用相同类型的右括号闭合。\n2. 左括号必须以正确的顺序闭合。', 2, 1, '使用栈，遇到左括号入栈，遇到右括号检查栈顶是否匹配。', 20, 'LeetCode', '算法,栈', 2, 1),
('实现快速排序', '实现快速排序算法，对数组进行升序排序。\n\n要求：\n1. 实现原地排序\n2. 时间复杂度平均O(nlogn)\n3. 空间复杂度O(logn)', 2, 2, '选择基准元素，分区递归排序，注意基准选择和分区策略。', 20, '原创', '算法,排序', 2, 1),
('合并区间', '以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi]。请你合并所有重叠的区间。\n\n示例：\n输入：intervals = [[1,3],[2,6],[8,10],[15,18]]\n输出：[[1,6],[8,10],[15,18]]', 2, 2, '按起点排序，然后遍历合并重叠区间。', 20, 'LeetCode', '算法,数组', 2, 1),
('实现LRU缓存', '请你设计并实现一个满足 LRU (最近最少使用) 缓存约束的数据结构。\n\nLRUCache 类：\n1. LRUCache(int capacity) - 初始化 LRU 缓存\n2. int get(int key) - 获取值\n3. void put(int key, int value) - 存入键值对', 2, 3, '使用HashMap+双向链表实现O(1)时间复杂度。', 30, 'LeetCode', '设计,缓存', 2, 1),
('字符串反转', '编写一个函数，将输入字符串反转过来。\n\n示例：\n输入：hello\n输出：olleh', 2, 1, '可以使用双指针交换或语言自带API。', 10, 'LeetCode', '算法,字符串', 2, 1);

-- 插入题目选项
INSERT IGNORE INTO question_options (question_id, option_key, option_content, is_correct) VALUES
-- 第1题
(1, 'A', 'String是不可变类', 1),
(1, 'B', 'String是可变类', 0),
(1, 'C', 'String可以使用+进行拼接', 1),
(1, 'D', 'StringBuffer是线程安全的', 1),
-- 第2题
(2, 'A', 'list是可变的，tuple是不可变的', 1),
(2, 'B', '两者都可以存储任意类型的数据', 1),
(2, 'C', 'tuple支持增删改操作', 0),
(2, 'D', 'tuple可以作为字典的key', 1),
-- 第3题
(3, 'A', 'new返回指针，make返回引用', 1),
(3, 'B', 'make用于slice、map、channel', 1),
(3, 'C', 'new用于初始化值类型', 1),
(3, 'D', '以上都正确', 1),
-- 第4题
(4, 'A', 'int', 0),
(4, 'B', 'String', 1),
(4, 'C', 'boolean', 0),
(4, 'D', 'double', 0),
-- 第5题
(5, 'A', '加快查询速度', 1),
(5, 'B', '会占用额外的存储空间', 1),
(5, 'C', '对所有操作都有加速作用', 0),
(5, 'D', '可以提高数据更新的效率', 0),
-- 第6题
(6, 'A', 'String', 1),
(6, 'B', 'List', 1),
(6, 'C', 'Set', 1),
(6, 'D', 'Hash', 1),
-- 第7题
(7, 'A', '通过@EnableAutoConfiguration注解启用', 1),
(7, 'B', 'Spring Boot会扫描META-INF/spring.factories', 1),
(7, 'C', '根据条件注解@Conditional判断是否生效', 1),
(7, 'D', '以上都正确', 1),
-- 第8题
(8, 'A', '服务器内部错误', 0),
(8, 'B', '请求的资源不存在', 1),
(8, 'C', '请求超时', 0),
(8, 'D', '权限不足', 0),
-- 第9题
(9, 'A', '容器更轻量级', 1),
(9, 'B', '容器共享宿主机内核', 1),
(9, 'C', '容器需要完整操作系统', 0),
(9, 'D', '容器启动更快', 1),
-- 第10题
(10, 'A', 'git revert HEAD', 0),
(10, 'B', 'git reset --hard HEAD', 0),
(10, 'C', 'git reset --soft HEAD', 1),
(10, 'D', 'git checkout HEAD', 0);

-- 插入广告位
INSERT IGNORE INTO ad_positions (code, name, width, height, default_price, status) VALUES
('home_banner', '首页Banner', 1920, 400, 500.00, 1),
('quiz_side', '答题页侧边栏', 200, 300, 200.00, 1),
('quiz_top', '答题页顶部', 728, 90, 300.00, 1),
('result_popup', '结果页弹窗', 400, 300, 1000.00, 1),
('list_side', '列表页侧边', 200, 200, 150.00, 1);

-- 插入广告主
INSERT IGNORE INTO advertisers (company_name, contact_name, phone, email, balance, status) VALUES
('XX科技', '张三', '13800138000', 'zhangsan@xxtech.com', 10000.00, 1),
('YY教育', '李四', '13900139000', 'lisi@yyedu.com', 5000.00, 1);

-- 插入广告
INSERT IGNORE INTO ads (advertiser_id, title, type, content, link_url, daily_budget, total_budget, status) VALUES
(1, 'Java进阶课程限时优惠', 2, '点击领取1000元优惠券', 'https://example.com/java', 100.00, 3000.00, 2),
(1, 'Spring Cloud微服务实战', 1, '/images/ad1.jpg', 'https://example.com/spring', 200.00, 5000.00, 2),
(2, 'Python数据分析课程', 2, '限时免费试听', 'https://example.com/python', 150.00, 4000.00, 2);

-- 插入做题记录示例
INSERT IGNORE INTO quiz_records (user_id, question_id, score, time_spent) VALUES
(1, 1, 10, 30),
(1, 2, 0, 45),
(1, 11, 20, 120),
(2, 1, 10, 25),
(2, 3, 10, 60);

-- 插入收藏示例
INSERT IGNORE INTO favorites (user_id, question_id) VALUES
(1, 11),
(1, 12),
(1, 15),
(2, 11);
