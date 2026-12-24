# Java 编程基础 · 从零开始学

> **面向：大一大二零基础学生 | 目标：学完能写 JDBC，无缝衔接 SpringBoot**

---

## 0. 课程定位与目标

### 你不需要任何编程基础

这本教材从「什么是变量」开始讲，每一行代码都有注释，每个概念都配生活类比。跟着走就行。

### 学完后你能做什么？

```
本教材 → JDBC 数据库编程 → MyBatis-Plus → SpringBoot 项目开发

你不需要：
  ✗ 背下所有 API（用到再查）
  ✗ 理解 JVM 底层原理（大三大四再深入）
  ✗ 学会 Swing/JavaFX 图形界面（Java 后端开发用不到）

你需要：
  ✓ 能独立写出带类的 Java 程序
  ✓ 理解面向对象的三个核心思想
  ✓ 能处理基本的输入验证和异常
  ✓ 能用 JDBC 连数据库执行 SQL
```

### 学习路径（由浅入深）

```
第一步 ██ Java 基础语法 + 环境搭建
第二步 ████ 面向对象（封装、继承、多态、super/this、转型）
第三步 ██ 控制流 + 输入验证
第四步 ███ 集合框架（List/Set/Map）+ 泛型 + 异常处理
第五步 ████ JDBC 数据库操作 → 进入框架学习
```

### 核心重点 vs 了解即可

| 内容 | 重要程度 | 说明 |
|------|:-------:|------|
| 基本数据类型、变量、运算符 | ⭐⭐⭐ 核心 | 写任何代码都要用 |
| 面向对象三大特性 | ⭐⭐⭐ 核心 | Java 的灵魂 |
| 集合框架（List/Set/Map） | ⭐⭐⭐ 核心 | 面试必考，日常开发必用 |
| 向上转型/向下转型 | ⭐⭐⭐ 核心 | 多态的关键、面向接口编程基础 |
| 条件语句、循环 | ⭐⭐⭐ 核心 | 程序逻辑基础 |
| 数组与字符串操作 | ⭐⭐⭐ 核心 | 日常开发高频 |
| 异常处理 | ⭐⭐⭐ 核心 | 程序健壮性保障 |
| HashMap/HashSet 原理 | ⭐⭐⭐ 核心 | 去重、键值对存储 |
| 泛型 + 包装类 | ⭐⭐⭐ 核心 | `<类型>` 语法、Integer/Double 包装类、自动装箱拆箱 |
| LinkedList/TreeMap/TreeSet | ⭐⭐ 掌握 | 知道什么时候用即可 |
| 内部类、匿名类 | ⭐⭐ 掌握 | 看懂就行，用到再深入 |
| 单例模式 | ⭐ 了解 | 面试常问，开发中用框架自带的 |

---

## 1. Java 基础语法与环境搭建

### 1.1 Java 是什么？

**一句话**：Java 是一种「写一次，到处跑」的编程语言。

```
你写的 Java 代码 → 编译成字节码（.class 文件）
                         ↓
          Windows 的 JVM 能跑
          macOS 的 JVM 能跑
          Linux 的 JVM 能跑

同一份代码，不用改，三平台都能运行。
这就是「Write Once, Run Anywhere」。
```

**Java 的三大版本：**

| 版本 | 全称 | 用途 | 你要学吗 |
|------|------|------|:-------:|
| Java SE | Standard Edition | 桌面应用、基础语法 | ✅ 必学 |
| Java EE | Enterprise Edition | 企业级 Web 应用（SpringBoot 属于这个） | ✅ 下一步 |
| Java ME | Micro Edition | 嵌入式设备 | ❌ 不用 |

**你需要下载的**：JDK（Java Development Kit），不是 JRE（Java Runtime Environment）。
- JDK = JRE + 开发工具（编译器 javac、打包工具 jar 等）
- 你写代码需要 JDK，别人运行你的程序只需要 JRE

### 1.2 环境搭建（三步搞定）

#### 第一步：安装 JDK

```
推荐版本：JDK 17（LTS 长期支持版本，稳定且主流框架都支持）

下载地址：https://adoptium.net/download/
（选择 Temurin JDK 17，免费开源，无需注册）

安装后验证：
  打开终端（Windows 按 Win+R 输入 cmd，Mac 打开 Terminal）
  输入：java -version
  输出：openjdk version "17.0.x" ... ← 看到这个说明装好了
  
  输入：javac -version
  输出：javac 17.0.x ← 编译器也装好了
```

#### 第二步：安装 IDE

```
推荐 IntelliJ IDEA Community Edition（免费版足够用）

下载地址：https://www.jetbrains.com/idea/download/

为什么选 IDEA？
  ① 代码提示最智能（写错了立刻红线提示）
  ② 自动导包（不用手动写 import）
  ③ 集成了终端、Git、数据库工具
  ④ 所有大厂都在用
```

#### 第三步：创建第一个项目

```
① 打开 IDEA → New Project
② 填入项目名：HelloJava
③ Location：选一个你容易找到的文件夹
④ Language：Java
⑤ Build system：IntelliJ
⑥ JDK：选刚才安装的 JDK 17
⑦ 点击 Create
⑧ 右键 src 文件夹 → New → Java Class → 输入 HelloJava
```

### 1.3 第一个 Java 程序

```java
// 文件名必须和 public 类名完全一致：HelloJava.java
public class HelloJava {
    // main 方法是程序的入口，写法固定，记住就行
    public static void main(String[] args) {
        System.out.println("Hello, Java!");  // 打印一行文字
    }
}
```

**每一行的意思：**

| 代码 | 解释 |
|------|------|
| `public class HelloJava` | 定义一个名为 HelloJava 的公共类 |
| `public static void main(String[] args)` | 主方法，程序从这里开始执行 |
| `System.out.println(...)` | 向控制台打印一行内容并换行 |
| `// 这是单行注释` | 给人看的说明文字，编译器会忽略 |
| `/* 这是多行注释 */` | 跨越多行的注释 |

> 🔑 **核心重点**：main 方法的写法是固定的，少一个字母程序就启动不了。一开始不理解没关系，先记住写法。

### 1.4 基本数据类型

**类比：不同类型的容器装不同的东西——**

```
你搬家时需要不同的箱子：
  装书的纸箱、装碗的泡沫箱、装衣服的编织袋…

Java 里也需要不同类型的「变量」：
  int：装整数（1, 2, 100, -5）
  double：装小数（3.14, -0.5, 2.0）
  char：装单个字符（'A', '中', '9'）
  boolean：装真/假（true, false）
  String：装一串字符（"Hello", "张三"）← 不是基本类型但是最常用
```

```java
// 基本数据类型 — 8 种，记住常用的 4 种就够了
public class DataTypeDemo {
    public static void main(String[] args) {
        // 整数类型（4 种，记住 int 就行）
        byte b = 127;           // 范围：-128 ~ 127，极少用
        short s = 32767;        // 范围：-32768 ~ 32767，极少用
        int i = 2147483647;     // ⭐ 最常用，约 ±21 亿
        long l = 9999999999L;   // 后面要加 L，极大整数

        // 小数类型（2 种）
        float f = 3.14f;        // 后面加 f，精度较低
        double d = 3.1415926;   // ⭐ 最常用的浮点类型

        // 字符类型
        char c = 'A';           // 单引号，只能放一个字符
        char chinese = '中';    // 中文也是一个字符

        // 布尔类型
        boolean flag = true;    // 只有 true 或 false
        boolean isOK = false;   // ⭐ 条件判断必用

        // 字符串（不是基本类型，但最常用）
        String name = "张三";   // 双引号，可以放多个字符
        String empty = "";      // 空字符串，长度为 0
    }
}
```

| 类型 | 占用字节 | 范围 | 常用度 | 示例 |
|------|:---:|------|:-----:|------|
| `int` | 4 | ±21 亿 | ⭐⭐⭐ | `int age = 20;` |
| `long` | 8 | 很大 | ⭐⭐ | `long id = 100001L;` |
| `double` | 8 | 很大 | ⭐⭐⭐ | `double price = 9.99;` |
| `char` | 2 | 0~65535 | ⭐⭐ | `char grade = 'A';` |
| `boolean` | 1 | true/false | ⭐⭐⭐ | `boolean ok = true;` |
| `byte` | 1 | -128~127 | ⭐ | 文件读写时用到 |
| `short` | 2 | ±32767 | ⭐ | 几乎不用 |
| `float` | 4 | — | ⭐ | 精度低，不推荐 |

> 🔑 **核心重点**：初学者记住 `int`、`double`、`boolean`、`String`（严格来说是类）就够了。

### 1.4.5 基本类型 vs 引用类型 — 最容易被忽略的核心概念

**一句话：基本类型存的是「值本身」，引用类型存的是「门牌号（地址）」。**

```
类比：你家住址

基本类型 = 你直接站在家门口（值就在那里）
  int a = 10;  → 变量 a 里面直接就是 10

引用类型 = 你手里拿着一张写着地址的纸条（纸条上写的是门牌号）
  String s = "hello";  → 变量 s 里存的不是 "hello"，是 "hello" 在内存里的地址！
```

**内存布局直观对比：**

```
栈内存（变量名存在这里）        堆内存（对象存在这里）

int a = 10:
  ┌───┐
  │ a │ = 10          ← 值直接存在栈里
  └───┘

String s = "hello":
  ┌───┐
  │ s │ = 0xA1B2      ← 栈里存的是地址（引用）
  └───┘
               ↘
        ┌──────────────┐
        │ "hello"      │ ← 真正的字符串对象在堆里
        │ 地址 0xA1B2  │
        └──────────────┘

int[] arr = {1, 2, 3}:
  ┌─────┐
  │ arr │ = 0xC3D4     ← 栈里还是地址
  └─────┘
               ↘
        ┌──────────────┐
        │ [1, 2, 3]    │ ← 数组对象在堆里
        │ 地址 0xC3D4  │
        └──────────────┘
```

**七个核心区别：**

```java
public class TypeDifferenceDemo {
    public static void main(String[] args) {
        // ── 区别1：默认值不同 ──
        int x;              // 局部变量没默认值，不赋值不能直接用
        int[] arr = new int[3];
        System.out.println(arr[0]);  // 0（引用类型成员默认 null，基本类型成员默认 0/false）

        // ── 区别2：存储位置不同 ──
        int a = 10;         // 10 直接存在栈里
        String s = "hi";    // 栈里存地址，堆里才是 "hi"

        // ── 区别3：赋值行为不同（最重要！）──
        int m = 10;
        int n = m;          // 拷贝一份值给 n → n=10
        n = 20;             // 改 n 不影响 m → m 还是 10

        int[] arr1 = {1, 2, 3};
        int[] arr2 = arr1;  // 拷贝的是「地址」！不是数组本身
        arr2[0] = 999;      // 改 arr2 的[0]，arr1 也变了！
        System.out.println(arr1[0]);  // 999 ← arr1 也变了！

        // ── 区别4：== 比较的含义不同 ──
        // 基本类型：比的是值
        System.out.println(10 == 10);    // true

        // 引用类型：比的是地址（是不是同一个对象）
        String s1 = new String("hello");
        String s2 = new String("hello");
        System.out.println(s1 == s2);    // false！地址不同
        System.out.println(s1.equals(s2)); // true！内容相同

        // ── 区别5：方法传参行为不同 ──
        changeInt(x);       // 传的是值的拷贝，外面不变
        changeArray(arr);   // 传的是地址的拷贝，指向同一个数组，会变！

        // ── 区别6：能否为 null ──
        // int cannotBeNull = null;    // 编译错误！基本类型不能是 null
        String canBeNull = null;      // 引用类型可以是 null（空地址）

        // ── 区别7：泛型支持 ──
        // ArrayList<int> list = new ArrayList<>();  // 编译错误！
        ArrayList<Integer> list = new ArrayList<>(); // 必须用包装类
    }

    static void changeInt(int val) { val = 999; }       // 不影响外面
    static void changeArray(int[] arr) { arr[0] = 999; } // 会影响外面！
}
```

| 对比项 | 基本类型 | 引用类型 |
|-------|---------|---------|
| 包含哪些 | `int, double, boolean, char...` | `String, int[], ArrayList, Student...` |
| 存什么 | 值本身 | 对象的地址（引用） |
| 存在哪 | 栈内存 | 引用在栈，对象在堆 |
| 默认值 | 0 / 0.0 / false | null |
| `==` 比较什么 | 比较值 | 比较地址（是否是同一个对象） |
| 赋值行为 | 拷贝值，互不影响 | 拷贝地址，指向同一个对象 |
| 方法传参 | 传值的拷贝，外面不变 | 传地址的拷贝，指向同一个对象 |
| 能否为 null | ❌ 不能 | ✅ 可以（空指针异常要小心） |

> 🔑 **核心重点**：这八个区别中最容易踩坑的就是**赋值行为**——两个引用类型变量指向同一个对象，改一个另一个也变。这也是面试高频题 "为什么 String 比较要用 equals 而不是 ==" 的根源。

### 1.5 变量与常量

```java
// 变量：可以改变值的容器
public class VariableDemo {
    public static void main(String[] args) {
        // 变量的声明和赋值（可以分开，也可以合并）
        int age;              // 声明一个 int 变量
        age = 20;             // 赋值
        int score = 95;       // 声明 + 赋值合并

        // 变量可以随时改变
        age = 21;             // age 的值变成 21

        // 常量：一旦赋值就不能改
        final double PI = 3.14159;  // final 关键字定义常量
        // PI = 3.14;               // 报错！常量不能修改

        final int MAX_SCORE = 100;   // 常量名通常全大写
        
        // 变量命名规则（重要！）
        // ✅ 正确：字母/下划线/美元符号开头，后面可以跟数字
        // ❌ 错误：数字开头、包含空格、使用关键字
    }
}
```

> 🔑 **核心重点**：变量名不能以数字开头，不能使用 Java 关键字（如 int、class、public）。驼峰命名法：首字母小写，后面每个单词首字母大写，如 `studentName`、`maxScore`。

### 1.6 运算符与表达式

#### 算术运算符

```java
int a = 10, b = 3;
System.out.println(a + b);   // 13   加
System.out.println(a - b);   // 7    减
System.out.println(a * b);   // 30   乘
System.out.println(a / b);   // 3    ⚠️ 整数除法，结果是 3 不是 3.33！
System.out.println(a % b);   // 1    取余（模）
System.out.println(10.0 / 3); // 3.333333... 浮点数除法

// 自增自减（面试常考，实际少用）
int x = 5;
x++;       // x 变成 6（后置自增）
++x;       // x 变成 7（前置自增）
x--;       // x 变成 6（后置自减）

int y = x++;   // y=6, x=7。先赋值再自增
int z = ++x;   // z=8, x=8。先自增再赋值
```

#### 比较运算符（结果是 boolean）

```java
int a = 10, b = 20;
System.out.println(a == b);   // false  等于
System.out.println(a != b);   // true   不等于
System.out.println(a > b);    // false  大于
System.out.println(a < b);    // true   小于
System.out.println(a >= b);   // false  大于等于
System.out.println(a <= b);   // true   小于等于
```

#### 逻辑运算符

```java
boolean isStudent = true;
boolean hasDiscount = false;

System.out.println(isStudent && hasDiscount);  // false  与：两个都 true 才 true
System.out.println(isStudent || hasDiscount);  // true   或：一个 true 就 true
System.out.println(!isStudent);                // false  非：取反

// 短路特性（重要）
// && 前面是 false 时，后面不执行（短路与）
// || 前面是 true 时，后面不执行（短路或）
```

#### 赋值运算符与三元运算符

```java
int x = 10;
x += 5;    // x = x + 5 → 15
x -= 3;    // x = x - 3 → 12
x *= 2;    // x = x * 2 → 24
x /= 4;    // x = x / 4 → 6

// 三元运算符：条件 ? 值1 : 值2
int score = 85;
String result = score >= 60 ? "及格" : "不及格";  // "及格"
int max = a > b ? a : b;  // 取两个数中的较大值
```

### 1.7 数组与字符串基础

#### 数组

```java
// 数组 = 一组相同类型的变量，用连续的内存存起来
// 类比：一栋宿舍楼，每间房住一个人

// 方式一：声明 + 分配空间 + 赋值
int[] scores = new int[5];    // 5 个 int 的数组，默认值都是 0
scores[0] = 90;               // 下标从 0 开始
scores[1] = 85;
scores[2] = 78;
scores[3] = 92;
scores[4] = 88;

// 方式二：声明 + 直接初始化
int[] numbers = {1, 2, 3, 4, 5};           // 长度自动为 5
String[] names = {"张三", "李四", "王五"};  // 字符串数组

// 获取数组长度
System.out.println(scores.length);  // 5

// 遍历数组
for (int i = 0; i < scores.length; i++) {
    System.out.printf("第 %d 个成绩：%d%n", i + 1, scores[i]);
}

// 增强 for 循环（更简洁，但不能获取下标）
for (int score : scores) {
    System.out.println(score);
}

// 二维数组（数组的数组）
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
System.out.println(matrix[1][1]);  // 5（第 2 行第 2 列）
```

#### String 常用操作

```java
String s1 = "Hello";
String s2 = "World";

// 拼接
String s3 = s1 + " " + s2;             // "Hello World"
String s4 = s1.concat(s2);             // "HelloWorld"

// 长度
System.out.println(s1.length());       // 5

// 获取指定位置的字符（下标从 0 开始）
System.out.println(s1.charAt(0));      // 'H'

// 比较内容（⚠️ 用 equals，不能用 ==）
String a = "hello";
String b = "hello";
String c = new String("hello");
System.out.println(a == b);            // true（字符串常量池）
System.out.println(a == c);            // false（比较的是地址！）
System.out.println(a.equals(c));       // true（比较的是内容，✅ 用这个）

// 判断是否包含
System.out.println(s1.contains("ell")); // true

// 截取子串
System.out.println(s1.substring(1, 4)); // "ell"（从索引1到3，不含4）

// 分割
String csv = "张三,李四,王五";
String[] arr = csv.split(",");         // ["张三", "李四", "王五"]

// 去除前后空格
String dirty = "  hello  ";
System.out.println(dirty.trim());      // "hello"

// 大小写转换
System.out.println(s1.toUpperCase());  // "HELLO"
System.out.println(s1.toLowerCase());  // "hello"

// 替换
System.out.println(s1.replace('l', 'L')); // "HeLLo"
```

> 🔑 **核心重点**：比较两个 String 的内容必须用 `equals()`，不能用 `==`！`==` 比较的是内存地址。

### 1.8 基础输入输出

```java
import java.util.Scanner;  // ⚠️ 导包！放在类定义之前

public class InputDemo {
    public static void main(String[] args) {
        // 1. 创建 Scanner 对象（System.in 表示从键盘读取）
        Scanner scanner = new Scanner(System.in);

        // 2. 读取不同类型的数据
        System.out.print("请输入姓名：");
        String name = scanner.nextLine();    // 读取一行字符串

        System.out.print("请输入年龄：");
        int age = scanner.nextInt();          // 读取整数

        System.out.print("请输入身高（米）：");
        double height = scanner.nextDouble(); // 读取小数

        // 3. 输出结果
        System.out.printf("%s，%d 岁，身高 %.2f 米%n", name, age, height);
        // printf 格式化输出：%s=字符串, %d=整数, %.2f=保留2位小数, %n=换行

        // 4. 关闭 Scanner（释放资源）
        scanner.close();
    }
}
```

```
运行结果：
请输入姓名：张三
请输入年龄：20
请输入身高（米）：1.75
张三，20 岁，身高 1.75 米
```

> 🔑 **核心重点**：用 `nextInt()` 读取整数后，如果接着用 `nextLine()` 读字符串，需要多写一个 `scanner.nextLine()` 吃掉回车符。

### 1.9 包与导入 — 为什么需要 import

```java
// 包（package）= Java 组织类的方式，类似文件夹。
// import = 告诉编译器「我要用其他包里定义的类」。

// 方式①：导入单个类
import java.util.Scanner;   // 导入 Scanner 类

// 方式②：导入整个包（不推荐，但初学方便）
import java.util.*;         // 导入 java.util 包下所有类

// 方式③：不导入，直接用全限定名（太长了，不推荐）
// java.util.Scanner scanner = new java.util.Scanner(System.in);

public class ImportDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // 因为上面 import 了，直接写类名
        scanner.close();
    }
}
```

| 包 | 常用类 | 什么时候需要 import |
|-----|--------|-------------------|
| `java.lang` | String, Math, System, Integer | **无需** import（JVM 自动导入） |
| `java.util` | Scanner, ArrayList, Arrays | 需要 import |
| `java.io` | File, BufferedReader | 需要 import |
| `java.sql` | Connection, ResultSet | 需要 import |

> 🔑 **核心重点**：IDEA 会帮你自动导包（写类名后按 Alt+Enter），刚开始手动写 import 也行，但不需要死记。

### 1.10 常用工具类速览

#### ArrayList — 动态数组

```java
import java.util.ArrayList;  // 使用前必须 import

// ArrayList = 大小可变的数组。不像 int[] 定死了长度。
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();  // 创建一个空的字符串列表

        names.add("张三");     // 添加到末尾
        names.add("李四");
        names.add("王五");
        names.add(0, "赵六");  // 在索引 0 处插入

        System.out.println(names.get(0));    // 赵六（按索引查，O(1)）
        System.out.println(names.size());    // 4（列表大小）
        System.out.println(names.contains("张三")); // true（是否包含）

        names.remove("李四");   // 删除元素
        names.remove(0);        // 删除索引 0 的元素

        // 遍历 ArrayList
        for (String name : names) {
            System.out.println(name);
        }
    }
}
```

| ArrayList vs 普通数组 | 数组 `int[]` | ArrayList |
|---------------------|------------|-----------|
| 长度 | 创建时固定，不能变 | 可以动态增长 |
| 存储类型 | 基本类型 + 引用类型 | 只能是引用类型（如 `Integer` 不是 `int`） |
| 插入/删除 | 手动搬元素 | `add()`/`remove()` 自动处理 |
| 常用度 | 已知大小不变时用 | 大部分场景首选 |

> 🔑 **核心重点**：后面学类关系时会用到 `ArrayList`，现在知道怎么创建、添加、遍历就行。更高级的集合（HashMap、Set）等学完基础再深入。

#### Arrays 工具类

```java
import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 9};
        
        Arrays.sort(arr);                    // 排序
        System.out.println(Arrays.toString(arr));  // [1, 2, 5, 8, 9]
        
        int idx = Arrays.binarySearch(arr, 5);  // 二分查找（必须先排序）
        System.out.println("5 的下标：" + idx);   // 2
        
        int[] copy = Arrays.copyOf(arr, 3);     // 复制前 3 个
        System.out.println(Arrays.toString(copy)); // [1, 2, 5]
    }
}
```

### 1.11 集合框架全家福 — 数据结构的 Java 实现

**一句话**：List、Set、Map 是 Java 帮我们封装好的数据结构，不需要手写链表和哈希表。

```
集合框架的家族树：

Collection 接口（装单个元素）
├── List 接口（有序，可重复）
│   ├── ArrayList（数组实现，查 O(1)，增删慢）
│   └── LinkedList（双向链表实现，增删头尾 O(1)）
├── Set 接口（无序，不可重复）
│   ├── HashSet（哈希表实现，增删查 O(1)）
│   └── TreeSet（红黑树实现，元素自动排序）
Map 接口（键值对，key→value）
├── HashMap（哈希表实现，增删查 O(1)）
└── TreeMap（红黑树实现，key 自动排序）
```

| 接口 | 常用实现类 | 底层结构 | 特点 | 一句话选型 |
|------|----------|---------|------|----------|
| List | ArrayList | 数组 | 查 O(1)，增删 O(n) | 需要快速按位置查 |
| List | LinkedList | 双向链表 | 头尾增删 O(1) | 频繁头尾增删 |
| Set | HashSet | 哈希表 | 增删查 O(1)，无重复 | 需要去重 |
| Set | TreeSet | 红黑树 | 增删查 O(log n)，自动排序 | 去重 + 排序 |
| Map | HashMap | 哈希表 | put/get O(1) | 需要键值对快速存取 |
| Map | TreeMap | 红黑树 | put/get O(log n)，key 自动排序 | 键值对 + 按 key 排序 |

### 1.12 LinkedList — 双向链表

```java
import java.util.LinkedList;

// LinkedList 底层是双向链表，对比 ArrayList 底层是数组
public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        // 尾部插入（和 ArrayList 一样）
        list.add("张三");
        list.add("李四");
        list.addLast("王五");   // 等价于 add

        // 头部插入（ArrayList 没有这个方法！）
        list.addFirst("赵六");   // [赵六, 张三, 李四, 王五]

        // 头部删除 → O(1)（ArrayList 要 O(n)）
        String first = list.removeFirst();
        System.out.println("移除头部：" + first);  // 赵六

        // 尾部删除 → O(1)
        String last = list.removeLast();
        System.out.println("移除尾部：" + last);   // 王五

        // 获取头部和尾部（不删除）
        System.out.println("头部：" + list.getFirst());  // 张三
        System.out.println("尾部：" + list.getLast());   // 李四

        // 按索引获取（⚠️ O(n)！比 ArrayList 的 O(1) 慢）
        System.out.println(list.get(0));  // 张三
    }
}
```

**LinkedList vs ArrayList — 什么时候用谁？**

```
LinkedList 优势：
  ✅ 头尾插入删除 O(1)（如队列、栈操作）
  ✅ addFirst / addLast / removeFirst / removeLast

LinkedList 劣势：
  ❌ 按索引 get O(n)（需要从头遍历）
  ❌ 占用更多内存（每个节点多存两个指针）

ArrayList 优势：
  ✅ 按索引 get O(1)
  ✅ 内存紧凑

实战选择：
  需要快速随机访问 → ArrayList（90% 的场景）
  频繁在头部增删 → LinkedList（实现队列/栈时）
  不确定 → 先用 ArrayList
```

### 1.13 HashSet — 去重神器

**一句话：HashSet 内部就是一个只有 key 没有 value 的 HashMap。**

```java
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();  // 向上转型：Set 接口引用

        set.add("张三");   // O(1)
        set.add("李四");
        set.add("王五");
        set.add("张三");   // 重复！不会加进去

        System.out.println(set.size());     // 3（重复的没进去）
        System.out.println(set);            // [李四, 张三, 王五]（顺序不确定！）

        System.out.println(set.contains("张三")); // true（O(1)！）
        System.out.println(set.contains("赵六")); // false

        set.remove("李四");   // O(1)

        // 遍历（顺序不确定，和插入顺序不同）
        for (String name : set) {
            System.out.println(name);
        }
    }
}
```

**HashSet 是怎么去重的？（408 考点联动）**

```
HashSet 底层 = HashMap
  add(e) 实际调用的是 map.put(e, PRESENT)（PRESENT 是一个占位对象）

去重原理（结合数据结构 §7 哈希表）：
  ① 计算元素的 hashCode() → 找到桶位置
  ② 桶位置没有元素 → 直接放进去
  ③ 桶位置有元素 → 用 equals() 比较
     相同 → 不插入（去重）
     不同 → 挂在链表/红黑树上（哈希冲突）
```

> 🔑 **核心重点**：HashSet 的 add/remove/contains 都是 O(1)！为什么？因为底层是哈希表。和数据结构文档 §7 的 HashMap 原理一模一样。

### 1.14 HashMap — 键值对，用的最多的集合

```java
import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        // 创建一个 HashMap：key 是学号，value 是姓名
        Map<String, String> studentMap = new HashMap<>();

        // 添加键值对
        studentMap.put("S001", "张三");
        studentMap.put("S002", "李四");
        studentMap.put("S003", "王五");

        // 通过 key 获取 value → O(1)
        String name = studentMap.get("S001");
        System.out.println(name);  // 张三

        System.out.println(studentMap.get("S999")); // null（key 不存在）

        // 判断 key 是否存在
        System.out.println(studentMap.containsKey("S002"));  // true

        // 判断 value 是否存在
        System.out.println(studentMap.containsValue("王五")); // true

        // 更新（key 相同会覆盖）
        studentMap.put("S001", "张三丰");  // 学号 S001 的值被覆盖
        System.out.println(studentMap.get("S001")); // 张三丰

        // 删除
        studentMap.remove("S003");  // 删除 S003

        System.out.println(studentMap.size());  // 2

        // 遍历方式一：遍历所有 key
        for (String key : studentMap.keySet()) {
            System.out.println(key + " → " + studentMap.get(key));
        }

        // 遍历方式二：同时遍历 key 和 value（推荐）
        for (Map.Entry<String, String> entry : studentMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        // 遍历方式三：只遍历 value
        for (String value : studentMap.values()) {
            System.out.println(value);
        }
    }
}
```

```java
// 实际案例：统计字符串中每个字符出现的次数
import java.util.HashMap;
import java.util.Map;

public class CharCount {
    public static void main(String[] args) {
        String str = "hello world";
        Map<Character, Integer> countMap = new HashMap<>();

        for (char c : str.toCharArray()) {
            // getOrDefault：如果 key 存在返回 value，不存在返回默认值 0
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            System.out.println(entry.getKey() + " 出现了 " + entry.getValue() + " 次");
        }
        // h→1, e→1, l→3, o→2, 空格→1, w→1, r→1, d→1
    }
}
```

> 🔑 **核心重点**：HashMap 的 get/put/containsKey 都是 O(1)，靠哈希表实现。key 必须正确重写 equals() 和 hashCode()，否则查不到！

### 1.15 TreeMap & TreeSet — 自带排序

**TreeMap**：key 自动排序的 Map（底层是红黑树，和数据结构 §5 对应）。

```java
import java.util.TreeMap;
import java.util.Map;

public class TreeMapDemo {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();

        map.put("zhang", 90);
        map.put("li", 85);
        map.put("wang", 95);
        map.put("chen", 78);

        // 输出时 key 会按字典序自动排序！
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
        // chen → 78, li → 85, wang → 95, zhang → 90
    }
}
```

**TreeSet**：元素自动排序的 Set。

```java
import java.util.TreeSet;
import java.util.Set;

public class TreeSetDemo {
    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();
        set.add(5);
        set.add(2);
        set.add(8);
        set.add(1);

        System.out.println(set);  // [1, 2, 5, 8]  ← 自动排序！

        // 额外功能：获取最小值和最大值
        TreeSet<Integer> ts = (TreeSet<Integer>) set;
        System.out.println("最小：" + ts.first());  // 1
        System.out.println("最大：" + ts.last());   // 8
    }
}
```

| 操作 | HashMap/HashSet | TreeMap/TreeSet |
|------|:---:|:---:|
| 增/删/查 | O(1) | O(log n) |
| 元素顺序 | 不确定 | 自动排序 |
| 底层 | 哈希表 | 红黑树 |
| 何时用 | 只需快速存取 | 需要排序/范围查询 |

### 1.16 Iterator — 遍历集合的通用方式

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        // 方式①：for-each（底层就是 Iterator）
        for (String item : list) {
            System.out.println(item);
        }

        // 方式②：显式使用 Iterator
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {          // 还有下一个元素吗？
            String item = it.next();    // 取出下一个元素
            System.out.println(item);
        }

        // Iterator 的真正优势：遍历时可以安全删除
        Iterator<String> it2 = list.iterator();
        while (it2.hasNext()) {
            String item = it2.next();
            if (item.equals("B")) {
                it2.remove();  // ✅ 安全删除（不会 ConcurrentModificationException）
            }
        }
        System.out.println(list);  // [A, C]

        // ❌ 这样删除会报错！
        // for (String item : list) {
        //     if (item.equals("B")) list.remove(item); // 运行时抛异常！
        // }
    }
}
```

> 🔑 **核心重点**：for-each 本质就是 Iterator 语法糖。遍历时如果想删除元素，必须用 Iterator，否则会抛 `ConcurrentModificationException`。

### 1.17 泛型 — `<>` 到底是什么

**一句话：泛型 = 给容器贴上类型标签，编译器帮你检查类型是否匹配。**

```
没泛型之前（Java 5 以前）：
  ArrayList list = new ArrayList();     // 什么都能往里放
  list.add("hello");
  list.add(123);                         // 能编译，但运行时容易炸
  String s = (String) list.get(1);      // ClassCastException！

有了泛型：
  ArrayList<String> list = new ArrayList<>();  // 只能放 String
  list.add("hello");     // ✅ 
  // list.add(123);      // ❌ 编译就直接报错！不用等到运行才发现
```

**`<>` 里的类型参数就是「这个容器只装什么东西」的声明。**

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class GenericDemo {
    public static void main(String[] args) {
        // 泛型语法：类名<类型参数>
        ArrayList<String> names = new ArrayList<>();   // 只装 String
        ArrayList<Integer> scores = new ArrayList<>(); // 只装 Integer

        names.add("张三");
        // names.add(100);  // 编译错误！Type mismatch
        String name = names.get(0);  // 不需要强转！直接拿到 String

        // HashMap 需要两个类型参数
        Map<String, Integer> map = new HashMap<>();
        map.put("张三", 90);     // key=String, value=Integer
        Integer score = map.get("张三");  // 不需要强转
    }
}
```

#### 基本类型的包装类 — 为什么写 Integer 而不是 int

```
泛型尖括号里只能放引用类型，不能直接放基本类型。
所以 int → Integer, double → Double, char → Character …

| 基本类型 | 包装类      | 示例 |
|---------|------------|------|
| int     | Integer    | `ArrayList<Integer>` |
| double  | Double     | `ArrayList<Double>` |
| boolean | Boolean    | `ArrayList<Boolean>` |
| char    | Character  | `ArrayList<Character>` |
| long    | Long       | `ArrayList<Long>` |

自动装箱/拆箱（Java 5+ 自动完成）：
  list.add(100);        // 100 自动装箱为 Integer.valueOf(100)
  int x = list.get(0);  // 自动拆箱为 int
```

#### 泛型方法 — 不用为每种类型写同一份代码

```java
// 不用泛型：需要为 String 和 Integer 各写一个方法
// public static void printArray(String[] arr) { ... }
// public static void printArray(Integer[] arr) { ... }

// ✅ 用泛型方法：一份代码搞定所有类型
public class GenericMethodDemo {
    // <T> 声明这是一个泛型方法，T 是类型占位符
    public static <T> void printArray(T[] arr) {
        for (T item : arr) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String[] strArr = {"A", "B", "C"};
        Integer[] intArr = {1, 2, 3};

        printArray(strArr);  // T 自动推断为 String
        printArray(intArr);  // T 自动推断为 Integer
    }
}
```

> 🔑 **核心重点**：初学阶段理解三点就够了——① `<>` 是类型约束，编译期检查；② 集合用 `Integer` 不是 `int`；③ 以后学框架时泛型无处不在（`List<User>`、`Optional<T>` 等）。高级泛型（如 `<? extends T>`、`<? super T>`）大三大四再深入。

---

### 💡 第 1 章 FAQ：新手最常踩的 6 个坑

**Q1：基本类型和引用类型到底区别在哪？**

A：基本类型存值本身，引用类型存地址纸条。

```
int a = 10;    → 栈里直接存了 10
String s = "hi"; → 栈里存的是堆里 "hi" 的门牌号

赋值时：
  int b = a; b = 20  → a 还是 10（互不影响）
  String s2 = s; s2 = "hello" → s 还是 "hi"（s2 指向了新对象）
  
但数组/对象不同：
  int[] arr2 = arr1; arr2[0] = 999 → arr1[0] 也变了！
  因为拷贝的是地址，指向的是同一个数组对象
```

**Q2：-128~127 缓存到底是干嘛的？**

A：省内存省性能。这 256 个 Integer 对象在 JVM 启动时就创建好了，你用的时候直接拿，不用 new。

```java
Integer a = 100;   // 缓存命中，不 new
Integer b = 100;   // 同一个缓存对象，a == b 为 true
Integer c = 200;   // 超出 127，new Integer(200)
Integer d = 200;   // 又 new 一个，c == d 为 false！
```

**Q3：Integer 能「改值」吗？a = a + 1 之后变成什么？**

A：不能改。Integer 和 String 一样不可变。

```java
Integer a = 100;
a = a + 1;     // a 指向了缓存池里的 Integer(101)，原来的 100 没动
// 过程：a.intValue()=100 → 100+1=101 → Integer.valueOf(101)取缓存 → a 指向新地址
```

**Q4：为什么用 Integer 而不是 int？ArrayList<int> 为什么不行？**

A：泛型尖括号里必须是引用类型，不能用基本类型。`int → Integer`，`double → Double`，`char → Character`，Java 会自动装箱拆箱。

**Q5：String 比较到底怎么比？**

A：内容用 `equals()`，地址用 `==`。两个 `new String("a")` 用 `==` 比是 false（地址不同），用 `equals` 比是 true（逐字符比较）。

**Q6：String 底层为什么用 byte[] 不用 char[]？**

A：JDK 9 改的。纯英文/数字（Latin-1）用 1 字节存，混入中文才切 2 字节，省一半内存。

**Q7：变量里到底存的是什么？是对象本身还是别的？**

A：变量里存的是地址，不是对象本身。

```
引用类型变量 = 一张写有门牌号的纸条

Person p = new Person("张三", 25, ...);
p 这个变量里存的是：0x999（堆内存地址）
0x999 这个地址指向的堆里，才是真正的 Person 对象

多个变量可以指向同一个地址：
  Person a = new Person("张三", 25, ...);   // a → 0x111
  Person b = a;                              // b → 0x111（复制门牌号）
  b.setName("李四");                          // 通过 b 找到 0x111 改了 name
  System.out.println(a.getName());            // "李四" ← a 也看到了，因为同一个对象！
```

**Q8：一个地址可以有多个变量指向吗？**

A：可以。无数个变量可以指向同一个地址。它们存的门牌号一模一样，找到的是同一个人。

```java
Person p1 = new Person("张三", 25, ...);  // p1 → 0x999
Person p2 = p1;                           // p2 → 0x999（同一张门牌号）
Person p3 = p1;                           // p3 → 0x999
// p1、p2、p3 三个变量，三张纸条，写的都是 0x999
// 指向堆里同一个 Person 对象
```

**Q9：改对象内部和改变量指向有什么区别？（最重要的区别）**

```java
Person p1 = new Person("张三", 25, ...);  // p1 → 0x111
Person p2 = p1;                           // p2 → 0x111

// ─── 改对象内部（通过 setter 改字段）───
p2.setName("李四");  // p2 拿着 0x111 找到对象，把 name 字段改了
System.out.println(p1.getName());  // "李四" ← p1 也变了！
// 因为 p1 和 p2 指向同一个对象，改的是对象内部的字段

// ─── 改变量指向（重新赋值）───
p2 = new Person("王五", 30, ...);  // p2 → 0x222（指向了新对象）
System.out.println(p1.getName());  // "李四" ← p1 还在 0x111，没变！
// p2 的纸条被换成了新的门牌号，但 p1 的纸条还是原来的

// 结论：
//   改对象内部 → 所有指向它的变量都受影响
//   改变量指向 → 只改这一个变量，其他变量不受影响
```

**Q10：obj 明明是 Person 传进来的，为什么还要强转？**

A：方法头写死了 `equals(Object obj)`，p2 传进来后被装进了 Object 的盒子。你只能调 Object 的方法，拿不到 Person 的字段。

```java
@Override
public boolean equals(Object obj) {  // 方法头写死了 Object
    // obj 的"编译时标签"是 Object
    // 但 obj 实际指向的是 Person（运行时类型）
    // obj.age  → 报错！编译器只看标签，Object 没有 age

    Person other = (Person) obj;
    // 强制转型 = 给 obj 重新贴一张 Person 标签
    // obj 和 other 存的是同一个地址，指向同一个对象
    // 只是标签不同：obj 的标签是 Object，other 的标签是 Person
    // other.age → 没问题！Person 有 age
}
```

---

### 第 1 章小结

| 掌握程度 | 内容 |
|:-------:|------|
| ⭐⭐⭐ 必会 | int、double、boolean、String 的声明和使用 |
| ⭐⭐⭐ 必会 | 算术运算符、比较运算符、逻辑运算符 |
| ⭐⭐⭐ 必会 | 数组的创建和遍历 |
| ⭐⭐⭐ 必会 | String 的 equals、length、charAt、substring |
| ⭐⭐⭐ 必会 | Scanner 读取用户输入 |
| ⭐⭐⭐ 必会 | import 导包的基本用法 |
| ⭐⭐⭐ 必会 | ArrayList 创建、添加、遍历 |
| ⭐⭐⭐ 必会 | LinkedList 的头尾操作（addFirst/removeFirst） |
| ⭐⭐⭐ 必会 | HashSet 去重、contains |
| ⭐⭐⭐ 必会 | HashMap 的 put/get/遍历三种方式 |
| ⭐⭐⭐ 必会 | 集合框架基本结构（List/Set/Map） |
| ⭐⭐⭐ 必会 | Iterator 遍历和删除 |
| ⭐⭐⭐ 必会 | 泛型的 `<类型>` 语法和基本类型包装类 |
| ⭐⭐  掌握 | TreeMap/TreeSet 的自动排序 |
| ⭐⭐  掌握 | Arrays 工具类的 sort/toString |
| ⭐⭐  了解 | 基本类型 vs 引用类型的区别 |
| ⭐ 了解 | 短路与/或的特性 |

**自测题：**

1. 以下代码的输出是什么？
```java
int x = 5;
int y = x++ + ++x;
System.out.println(y);
```

2. String 比较内容用什么方法？为什么不能用 `==`？

3. 写出声明一个包含 4 个学生名字的数组的代码。

4. ArrayList 和 LinkedList 的区别是什么？什么时候用谁？

5. 写出用 HashMap 统计 "abcaab" 中每个字符出现次数的代码。

6. 写出`向上转型（List<String> list = new ArrayList<>()）`相比 `ArrayList<String> list = ...` 有什么好处？

---

## 2. 面向对象编程核心概念

### 2.1 为什么需要面向对象？

**类比：造一辆汽车**

```
面向过程（C 语言的思路）：
  把造车分解为一堆步骤：造轮胎 → 造发动机 → 造方向盘 → 组装
  代码就是一大堆函数，数据和操作是分离的。

面向对象（Java 的思路）：
  先把车拆成一堆零件类：
    轮胎类（属性：尺寸、品牌；方法：充气、漏气）
    发动机类（属性：马力、排量；方法：启动、熄火）
    方向盘类（属性：材质；方法：左转、右转）
  每个零件既包含数据，也包含操作数据的方法。

面向对象的核心好处：
  ① 代码更容易理解和维护（每个类管好自己的事）
  ② 更容易复用（轮胎类可以用在不同车上）
  ③ 更贴近现实世界的思维方式
```

### 2.2 类与对象

**类 = 设计图，对象 = 根据设计图造出来的实物。**

```java
// 类的定义（设计图）
public class Student {
    // 属性（成员变量）—— 描述对象有什么
    String name;      // 姓名
    int age;          // 年龄
    double score;     // 分数

    // 方法（成员方法）—— 描述对象能做什么
    public void introduce() {
        System.out.printf("我叫 %s，今年 %d 岁，成绩 %.1f 分%n",
                          name, age, score);
    }

    public boolean isPassed() {
        return score >= 60;   // 返回是否及格
    }
}
```

```java
// 对象的创建和使用
public class StudentTest {
    public static void main(String[] args) {
        // 创建对象（根据设计图造实物）
        Student stu1 = new Student();     // stu1 是一个 Student 对象
        Student stu2 = new Student();     // 可以创建多个对象

        // 给对象的属性赋值
        stu1.name = "张三";
        stu1.age = 20;
        stu1.score = 85.5;

        stu2.name = "李四";
        stu2.age = 21;
        stu2.score = 55.0;

        // 调用对象的方法
        stu1.introduce();         // 我叫 张三，今年 20 岁，成绩 85.5 分
        System.out.println(stu1.isPassed());  // true
        System.out.println(stu2.isPassed());  // false
    }
}
```

> 🔑 **核心重点**：一个 `.java` 文件可以放多个类，但只能有一个 `public class`，且文件名必须和 `public class` 同名。

### 2.3 构造方法

**构造方法是创建对象时自动调用的特殊方法，用来给属性赋初始值。**

```java
public class Student {
    String name;
    int age;
    double score;

    // 无参构造方法（不写参数）
    public Student() {
        name = "未知";
        age = 0;
        score = 0.0;
        System.out.println("一个新学生对象被创建了！");
    }

    // 有参构造方法（带参数，可以直接赋初始值）
    public Student(String n, int a, double s) {
        name = n;
        age = a;
        score = s;
    }

    // 有参构造方法（只传姓名和年龄，成绩默认 0）
    public Student(String n, int a) {
        name = n;
        age = a;
        score = 0.0;
    }

    public void introduce() {
        System.out.printf("%s，%d 岁，%.1f 分%n", name, age, score);
    }
}
```

```java
public class ConstructorDemo {
    public static void main(String[] args) {
        Student s1 = new Student();                  // 调用无参构造
        Student s2 = new Student("张三", 20, 85.5);  // 调用有参构造
        Student s3 = new Student("李四", 21);         // 调用两个参数的构造

        s1.introduce();  // 未知，0 岁，0.0 分
        s2.introduce();  // 张三，20 岁，85.5 分
        s3.introduce();  // 李四，21 岁，0.0 分
    }
}
```

**构造方法的特点：**

| 特点 | 说明 |
|------|------|
| 方法名和类名完全一样 | `Student` 类的构造方法是 `Student()` |
| 没有返回值类型 | 连 `void` 都不能写 |
| 可以重载 | 同一个类可以有多个构造方法（参数不同） |
| 自动调用 | `new Student()` 时自动执行 |
| 默认构造方法 | 如果你一个都不写，Java 会自动提供一个无参的空构造 |
| this 关键字 | 在构造方法里用 `this.name = name` 区分参数和成员变量 |

```java
// 使用 this 区分成员变量和参数（推荐写法）
public class Student {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;  // this.name 是成员变量，name 是参数
        this.age = age;    // this.age 是成员变量，age 是参数
    }
}
```

### 2.4 方法重载

**同一个类中，方法名相同但参数不同（个数/类型/顺序不同），就是重载。**

```java
public class Calculator {
    // 两个整数相加
    public int add(int a, int b) {
        return a + b;
    }

    // 三个整数相加（参数个数不同 → 重载）
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // 两个小数相加（参数类型不同 → 重载）
    public double add(double a, double b) {
        return a + b;
    }

    // 一个整数和一个小数（参数顺序/类型不同 → 重载）
    public double add(int a, double b) {
        return a + b;
    }
}
```

> 🔑 **核心重点**：重载只看参数列表（个数、类型、顺序），不看返回值类型。构造方法也可以重载。

### 2.5 封装 — 把数据藏起来

**类比：你取钱不需要知道 ATM 机内部怎么运转，只需要插卡、输密码、取钱。**

```java
public class BankAccount {
    // 私有属性（外面不能直接访问）
    private String accountNumber;
    private double balance;

    // 构造方法
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // 公开的方法（通过方法来操作私有属性）
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {   // 存钱
        if (amount > 0) {
            balance += amount;
            System.out.printf("存入 %.2f，余额 %.2f%n", amount, balance);
        } else {
            System.out.println("存款金额必须大于 0！");
        }
    }

    public boolean withdraw(double amount) {  // 取钱
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.printf("取出 %.2f，余额 %.2f%n", amount, balance);
            return true;
        } else {
            System.out.println("余额不足或金额无效！");
            return false;
        }
    }
}
```

```java
public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("6222", 1000.0);

        // ✅ 通过方法来操作
        account.deposit(500);     // 存入 500.00，余额 1500.00
        account.withdraw(200);    // 取出 200.00，余额 1300.00

        // ❌ 不能直接访问私有属性
        // account.balance = 99999;  // 编译错误！

        System.out.println("当前余额：" + account.getBalance());  // 1300.0
    }
}
```

**封装的三个好处：**
1. **保护数据**：防止外部直接修改（如存一个负数余额）
2. **控制访问**：通过 getter/setter 方法验证数据的合法性
3. **隐藏实现**：内部改了实现方式，外部调用不受影响

#### Object 类 — 所有类的老祖宗

**Java 中所有类都默认继承 Object 类。Object 提供了几个重要方法：**

```java
public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("张三", 20, 85.5);
        Student s2 = new Student("张三", 20, 85.5);

        // toString()：默认返回「类名@哈希码」，一般要重写
        System.out.println(s1.toString());  // 默认：Student@1b6d3586

        // equals()：默认比较地址（==），一般要重写比较内容
        System.out.println(s1.equals(s2));  // false（地址不同！）

        // hashCode()：默认返回对象内存地址的整数表示
        System.out.println(s1.hashCode());
    }
}
```

```java
// 重写 toString 和 equals（IDEA 可以自动生成，右键 → Generate）
public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;           // 同一个对象
        if (!(obj instanceof Student)) return false;  // 类型不匹配
        Student other = (Student) obj;
        return this.age == other.age && this.name.equals(other.name);
    }
}
```

#### 重写 equals 的铁律（面试必追问！）

**Object.equals() 的官方契约有四条，违反一条 HashMap 就废了：**

```
① 自反性：x.equals(x) 必须返回 true
② 对称性：x.equals(y) 返回 true，则 y.equals(x) 也必须返回 true
③ 传递性：x.equals(y) && y.equals(z) → x.equals(z) 必须 true
④ 一致性：只要对象没变，多次调用 equals 结果必须一致
⑤ 非空性：x.equals(null) 必须返回 false

核心规则：重写 equals 必须同时重写 hashCode，否则 HashMap 会翻车。
```

**手写 equals 的标准五步模板：**

```java
@Override
public boolean equals(Object obj) {
    // ① 判空 + 类型检查（一行双关）
    if (obj == null || getClass() != obj.getClass()) return false;
    // ② 自反性：同一个对象直接 true
    if (this == obj) return true;
    // ③ 强制转型（前面 getClass() 已保证类型一致）
    Student other = (Student) obj;
    // ④ 比较每个关键字段（基本类型用 ==，引用类型用 equals）
    if (age != other.age) return false;
    if (!name.equals(other.name)) return false;
    // ⑤ 全通过 → 相等
    return true;
}
```

**`instanceof` vs `getClass()` 用哪个？**

```
instanceof：允许子类对象 == 父类对象（违反对称性风险）
  例：Dog extends Animal
      new Dog().equals(new Animal())  // 可能返回 true！
      但 new Animal().equals(new Dog())  // 一定返回 false！（对称性破了）

getClass()：严格比较字节码类型，只有完全相同的类才相等 ✅ 推荐
```

**兄弟规则：重写 equals 必须重写 hashCode**

```java
// equals 相等的两个对象，hashCode 必须相等！
// 如果不遵守，HashMap 会这样翻车：

Map<Student, String> map = new HashMap<>();
map.put(new Student("张三", 20), "A");
map.get(new Student("张三", 20));  // null！除非重写了 hashCode

// 标准手写 hashCode（配合上面的 equals）
@Override
public int hashCode() {
    int result = name.hashCode();       // 引用类型取 hashCode
    result = 31 * result + age;         // 基本类型直接加，乘 31 散列效果更好
    return result;
}
// 为什么乘 31？质数，散列均匀。JVM 会把 31 * x 优化为 (x << 5) - x，很快。
```

> 🔑 **核心重点**：实际开发中 IDEA 的 Generate → equals() and hashCode() 一键生成，不需要手写。但面试一定会问你「为什么重写 equals 必须重写 hashCode？」答案背下来：**HashMap 先通过 hashCode 定位桶，再用 equals 比对具体值。两个对象 equals 相等但 hashCode 不同 → 定位到不同桶 → 永远找不到。**

> 🔑 **核心重点**：初学阶段知道 Object 是所有类的父类、toString 和 equals 的用途即可。实际开发中 IDEA 帮你自动生成 equals/hashCode/toString。

### 2.6 访问修饰符

```java
public class AccessDemo {
    public    String pub = "public";       // 任何地方都能访问
    private   String pri = "private";      // 只有本类内部能访问
    protected String pro = "protected";    // 本类 + 子类 + 同包
              String def = "default";      // 不写修饰符 = 同包访问

    // 通常的封装模式：属性用 private，通过 public 的 getter/setter 访问
    private int age;

    public int getAge() {      // getter：获取值
        return age;
    }

    public void setAge(int age) {  // setter：设置值（可以加验证）
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("年龄不合法！");
        }
    }
}
```

| 修饰符 | 同类 | 同包 | 子类 | 任何地方 |
|-------|:---:|:---:|:---:|:-------:|
| `private` | ✅ | ❌ | ❌ | ❌ |
| (default) | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

> 🔑 **核心重点**：初学者记住两点就够了——属性用 `private`，对外暴露的方法用 `public`。

### 2.7 继承 — 把共同的抽出来

**类比：学生和老师都是人，都有姓名和年龄，抽取到「人」类中。**

```java
// 父类（基类）—— 把共同的东西放在这里
public class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void introduce() {
        System.out.printf("我叫 %s，今年 %d 岁", name, age);
    }
}
```

```java
// 子类（派生类）—— extends 关键字表示继承
public class Student extends Person {
    private String studentId;   // 学生特有的属性
    private double score;

    // 子类的构造方法必须先调用父类的构造方法
    public Student(String name, int age, String studentId, double score) {
        super(name, age);  // super() 必须写在第一行，调用父类构造
        this.studentId = studentId;
        this.score = score;
    }

    // 子类可以有自己的方法
    public void study() {
        System.out.println(name + " 正在学习...");
    }

    // 方法重写（Override）：子类重新定义父类的方法
    @Override  // 这个注解用来检查是否正确重写了父类方法
    public void introduce() {
        super.introduce();  // 先调用父类的 introduce
        System.out.printf("，学号 %s，成绩 %.1f%n", studentId, score);
    }
}
```

```java
// Teacher 类也继承 Person
public class Teacher extends Person {
    private String title;  // 职称

    public Teacher(String name, int age, String title) {
        super(name, age);
        this.title = title;
    }

    @Override
    public void introduce() {
        super.introduce();
        System.out.printf("，%s%n", title);
    }

    public void teach() {
        System.out.println(name + " 老师正在上课...");
    }
}
```

```java
public class InheritanceDemo {
    public static void main(String[] args) {
        Student stu = new Student("张三", 20, "S001", 85.5);
        Teacher tea = new Teacher("李老师", 35, "教授");

        stu.introduce();  // 我叫 张三，今年 20 岁，学号 S001，成绩 85.5
        stu.study();      // 张三 正在学习...

        tea.introduce();  // 我叫 李老师，今年 35 岁，教授
        tea.teach();      // 李老师 老师正在上课...
    }
}
```

**继承的关键规则：**

| 规则 | 说明 |
|------|------|
| Java 单继承 | 一个类只能继承一个直接父类（但可以实现多个接口） |
| `super()` | 子类构造方法第一条语句必须是 `super()`，用于调用父类构造方法 |
| 方法重写 | 子类可以重新定义父类的方法，方法签名必须相同 |
| `@Override` | 建议加这个注解，编译器会帮你检查是否正确重写 |
| 访问权限 | 子类不能降低父类方法的访问权限（只能放大不能缩小） |

#### super 和 this 的关键区别（面试必问！）

**一句话：this 指向当前对象，super 指向父类部分。**

```java
public class Animal {
    protected String type = "动物";

    public Animal() {
        System.out.println("Animal 构造方法执行");
    }

    public void eat() {
        System.out.println("吃东西…");
    }
}

public class Dog extends Animal {
    private String type = "狗";  // 和父类的 type 同名！

    public Dog() {
        super();       // ① super()：调用父类构造（必须第一行）
        System.out.println("Dog 构造方法执行");
    }

    public void bark() {
        System.out.println(super.type);  // ② super.字段：访问父类的 type（输出"动物"）
        System.out.println(this.type);   //     this.字段：访问自己的 type（输出"狗"）
        System.out.println(type);        //     省略：默认 this.type（输出"狗"）
    }

    @Override
    public void eat() {
        super.eat();   // ③ super.方法()：调用父类被重写的方法
        System.out.println("狗在吃骨头…");
    }
}
```

```java
public class SuperThisDemo {
    public static void main(String[] args) {
        Dog dog = new Dog();
        // 输出：
        // Animal 构造方法执行    ← super() 调用了父类构造
        // Dog 构造方法执行

        dog.eat();
        // 输出：
        // 吃东西…               ← super.eat() 调用了父类方法
        // 狗在吃骨头…            ← 自己的方法

        dog.bark();
        // 输出：
        // 动物                   ← super.type（父类字段）
        // 狗                     ← this.type（自己的字段）
    }
}
```

| 关键字 | 指向 | 使用场景 | 示例 |
|-------|------|---------|------|
| `this` | 当前对象自己 | ① 区分成员变量和参数 ② 调用本类其他构造 ③ 返回当前对象 | `this.name = name;` |
| `super` | 父类部分 | ① 调用父类构造（必须第一行）② 访问父类被重写的方法 ③ 访问父类被隐藏的字段 | `super(name, age);` |
| `this()` | 调用本类其他构造 | 构造方法里 `this(参数)` 调用另一个重载构造 | `this("张三", 0);` |
| `super()` | 调用父类构造 | 子类构造第一条语句，不写则自动调用父类无参构造 | `super();` |

> 🔑 **核心重点**：`super()` 和 `this()` 都必须放在构造方法的第一行，**不能同时用**（因为只能有一个第一行）。如果父类没有无参构造，子类构造中必须显式用 `super(参数)` 调用有参构造。

> 🔑 **核心重点**：什么时候用继承？当两个类满足「is-a」关系时。Student is a Person ✅，Car is a Engine ❌（应该是 has-a 关系）。**继承要慎用，能用组合代替的优先用组合。**

### 2.8 多态 — 同一个方法，不同表现

**一句话**：父类引用指向子类对象，调用方法时执行的是子类重写后的版本。

```java
public class PolymorphismDemo {
    public static void main(String[] args) {
        // 多态：父类引用指向子类对象
        Person p1 = new Student("张三", 20, "S001", 85.5);
        Person p2 = new Teacher("李老师", 35, "教授");

        // 调用同一个方法，执行的是子类重写后的版本
        p1.introduce();  // 执行 Student 的 introduce
        p2.introduce();  // 执行 Teacher 的 introduce

        // 多态的好处：统一的处理方式
        Person[] people = {p1, p2};
        for (Person p : people) {
            p.introduce();  // 不需要判断类型，自动调用正确的版本
        }

        // ⚠️ 多态的限制：只能调用父类定义的方法
        // p1.study();  // 编译错误！Person 类型没有 study 方法
        // 如果需要调用子类特有的方法，必须向下转型
        if (p1 instanceof Student) {
            Student s = (Student) p1;
            s.study();  // 张三 正在学习...
        }
    }
}
```

**多态的三个条件：**
1. 有继承关系（Student extends Person）
2. 子类重写父类方法（`@Override introduce`）
3. 父类引用指向子类对象（`Person p = new Student()`）

> 🔑 **核心重点**：多态是 Java 面试最高频考点之一。一句话总结——**编译看左边，运行看右边**。编译时看引用类型（Person），运行时看实际对象类型（Student）。

#### 向上转型 vs 向下转型（面试必问！）

```java
// === 向上转型（Upcasting）— 自动的，安全的 ===
// 子类对象赋值给父类引用，不需要显式转换
Student student = new Student("张三", 20, "S001", 85.5);
Person person = student;     // ↑ 向上转型，自动完成
// person 只能调用 Person 里定义的方法，不能调用 Student 特有的 study()

// === 向下转型（Downcasting）— 强制的，有风险 ===
// 父类引用转回子类引用，需要显式转换
Person p = new Student("张三", 20, "S001", 85.5);
Student s = (Student) p;     // ↓ 向下转型，必须强制写 (Student)
s.study();                   // 现在可以调用 Student 特有方法了

// ⚠️ 错误向下转型会抛 ClassCastException！
Person p2 = new Teacher("李老师", 35, "教授");
// Student s2 = (Student) p2;  // 运行时报错！Teacher 不能转 Student

// ✅ 安全做法：instanceof 检查再转
if (p2 instanceof Student) {
    Student s2 = (Student) p2;  // 安全，不会执行到这里
} else {
    System.out.println("p2 不是 Student 类型");
}
```

**为什么写 `List<String> list = new ArrayList<>()` 而不是 `ArrayList<String> list = new ArrayList<>()`？**

```
这是面试高频题，答案就是「面向接口编程」+ 向上转型：

✅ List<String> list = new ArrayList<>();  （推荐）
   好处：面向接口编程，哪天想换成 LinkedList 只需改 new 后面的部分
   list = new LinkedList<>();  // 代码其他部分不用改！

❌ ArrayList<String> list = new ArrayList<>();  （不推荐）
   坏处：把实现类写死了，换成 LinkedList 要改所有引用类型

记忆口诀：
   等到具体使用时能发挥啥功能就用啥接口
  
类比：你买了个 USB 充电器，接口是 USB（对标 List 接口），
      具体哪个厂造的（ArrayList/LinkedList）不重要，
      只要符合 USB 标准就能用。
```

| 概念 | 写法 | 说明 |
|------|------|------|
| 向上转型 | `Person p = new Student()` | 自动的，子→父，安全 |
| 向下转型 | `Student s = (Student) p` | 强制的，父→子，有风险 |
| 面向接口 | `List<String> l = new ArrayList<>()` | 推荐写法，方便替换实现 |
| 面向实现 | `ArrayList<String> l = new ArrayList<>()` | 不够灵活，写死实现类 |

> 🔑 **核心重点**：`List<String> l = new ArrayList<>()` 是标准的接口引用写法。但注意——`new List<>()` 是**错的**！List 是接口不能实例化。右边 new 必须是具体实现类。

### 2.9 接口 — 定义行为规范

**类比：USB 接口是一种规范，任何设备只要符合 USB 规范，就能插进 USB 口使用。**

```java
// 接口：定义行为规范（只有方法声明，没有方法体）
public interface Flyable {
    void fly();          // 接口中的方法默认是 public abstract
    void land();
}

public interface Chargeable {
    int CHARGING_TIME = 120;  // 接口中的变量默认是 public static final
    void charge();
}
```

```java
// 一个类可以实现多个接口（弥补了单继承的不足）
public class Bird implements Flyable {
    public void fly() {
        System.out.println("鸟在飞...");
    }
    public void land() {
        System.out.println("鸟落地了");
    }
}

// 无人机既会飞，又能充电
public class Drone implements Flyable, Chargeable {
    public void fly() {
        System.out.println("无人机在飞...");
    }
    public void land() {
        System.out.println("无人机降落了");
    }
    public void charge() {
        System.out.println("无人机充电中...（约" + CHARGING_TIME + "分钟）");
    }
}
```

```java
public class InterfaceDemo {
    public static void main(String[] args) {
        Flyable b = new Bird();
        b.fly();   // 鸟在飞...

        Flyable d = new Drone();
        d.fly();   // 无人机在飞...

        // 接口也是多态的类型
        Flyable[] flyers = {b, d};
        for (Flyable f : flyers) {
            f.fly();
        }

        // 要把 Drone 当 Chargeable 使用，用 Chargeable 引用
        Chargeable charger = new Drone();
        charger.charge();  // 无人机充电中...
    }
}
```

| 对比项 | 接口 (interface) | 抽象类 (abstract class) |
|-------|-----------------|----------------------|
| 方法 | 默认全部是抽象方法（Java 8+ 可以有 default 方法） | 可以有抽象方法，也可以有普通方法 |
| 变量 | 只能是 public static final 常量 | 可以有普通变量 |
| 构造方法 | 没有 | 有，但不能直接实例化 |
| 多实现 | 一个类可以实现多个接口 | 一个类只能继承一个抽象类 |
| 关键字 | `implements` | `extends` |
| 设计理念 | "能做什么"的能力规范 | "是什么"的继承关系 |

> 🔑 **核心重点**：接口是 Java 框架的基石。Spring 的依赖注入、MyBatis 的 Mapper 接口，底层全是用接口实现的。**初学阶段搞懂接口怎么定义、怎么实现就够了。**

### 2.10 静态成员与单例模式

#### static 关键字

```java
public class MathUtils {
    // 静态常量
    public static final double PI = 3.14159;

    // 静态方法：属于类，不属于对象。直接通过类名调用
    public static int max(int a, int b) {
        return a > b ? a : b;
    }

    // 静态变量：所有对象共享同一份
    private static int objectCount = 0;

    public MathUtils() {
        objectCount++;  // 每创建一个对象，计数器加 1
    }

    public static int getObjectCount() {
        return objectCount;
    }
}
```

```java
public class StaticDemo {
    public static void main(String[] args) {
        // 静态方法和变量直接用类名调用，不需要创建对象
        System.out.println(MathUtils.PI);    // 3.14159
        System.out.println(MathUtils.max(10, 20));  // 20

        // 非静态方法需要通过对象调用
        // MathUtils.MAX(10, 20);  // 如果 max 不是静态的就报错

        // 静态变量被所有对象共享
        MathUtils u1 = new MathUtils();
        MathUtils u2 = new MathUtils();
        System.out.println(MathUtils.getObjectCount());  // 2
    }
}
```

| 对比 | 静态 (static) | 非静态 (实例) |
|------|-------------|-------------|
| 归属 | 属于类 | 属于对象 |
| 调用方式 | `类名.方法()` | `对象.方法()` |
| 访问限制 | 静态方法只能访问静态成员 | 实例方法能访问静态+实例成员 |
| 内存 | 只存一份 | 每个对象存一份 |

#### 单例模式（面试必问）

**一句话**：确保一个类只有一个实例，并提供全局访问点。

```java
// 懒汉式单例（用到时才创建）
public class Singleton {
    // ① 私有化构造方法，防止外部 new
    private Singleton() {}

    // ② 声明一个私有静态变量，但不立即创建
    private static Singleton instance;

    // ③ 提供一个公共的静态方法，用来获取唯一实例
    public static Singleton getInstance() {
        if (instance == null) {        // 第一次调用才创建
            instance = new Singleton();
        }
        return instance;
    }
}
```

```
为什么需要单例？

场景：数据库连接池
  如果每个请求都创建一个连接池 → 1000 个请求 = 1000 个连接池 → 内存爆炸
  用单例模式 → 全局只有一个连接池 → 所有请求共享

框架中无所不在：
  Spring 容器中的 Bean 默认都是单例
  MyBatis 的 SqlSessionFactory 是单例
```

> 🔑 **核心重点**：单例模式记住一个私有构造方法 + 一个静态获取方法。Spring 框架帮你管理单例，实际开发中很少手写，但面试必问原理。

---

### 💡 第 2 章 FAQ：面向对象最绕的 7 个问题

**Q1：`this` 在 equals 里到底是谁？**

A：谁调了 equals，this 就是谁。

```java
s1.equals(s2);
// this = s1（调用者）
// obj = s2（参数）
```

**Q2：`Objects.equals(a, b)` 和直接 `a.equals(b)` 有什么区别？**

A：Objects.equals 帮你做了空判断。直接 `a.equals(b)` 如果 a 是 null 会抛空指针，Objects.equals 不会。

```java
String a = null, b = "hello";
a.equals(b);           // 崩了！NullPointerException
Objects.equals(a, b);  // 安全，返回 false
```

**Q3：重写 equals 时为什么里面还有 equals？调的是哪个 equals？**

A：调的是 String 的 equals，不是你自己的 equals。

```java
Objects.equals(name, other.name)
// name 的类型是 String → 实际执行 String.equals()
// 不是 Student.equals()！

// 嵌套规则：谁的类型，调用谁的 equals
```

**Q4：为什么重写 equals 必须重写 hashCode？**

A：HashMap 找东西分两步——① hashCode 算桶位置 ② equals 在桶里比对。如果 equals 相等但 hashCode 不同，第一步就走到不同的桶了，第二步根本没机会执行。

```java
Student s1 = new Student("张三", 20);  // hashCode = 12345（地址）
Student s2 = new Student("张三", 20);  // hashCode = 67890（不同地址）
s1.equals(s2);  // true（字段一样）

map.put(s1, "A");
map.get(s2);    // null！s2.hashCode=67890 定位到另一个桶，是空的
```

**Q5：为什么 hashCode 不同但 equals 一样？**

A：因为 Object 的默认 hashCode 用的是内存地址。两个 new 出来的对象地址必然不同，所以 hashCode 不同。如果你只重写 equals（比内容）不重写 hashCode（还是比地址），就会出现这个矛盾。解决方法：hashCode 也用 equals 比较的那些字段来计算。

```java
@Override
public int hashCode() {
    return Objects.hash(name, age);
    // name 和 age 都相等 → 算出的数一定相等
}
```

**Q6：hashCode 值是能算出来的吗？**

A：能。String 的 hashCode 有固定公式：

```
"张三".hashCode() = '张'*31 + '三' = 24352*31 + 19977 = 774889
任何时候、任何机器、算一万次都是同一个数。
```

**Q7：String 的 equals 需要我自己定义吗？它内部怎么比的？**

A：不需要。String 的 equals 是 JDK 自带写好的，逐字符比较。它先比长度，长度一样就一个一个字符比，全相等返回 true。

---

### 🔨 手把手实战：重写 equals + hashCode 完整步骤

```java
// Person 类：包含四种不同类型的字段，用来演示 equals + hashCode 怎么全写对
public class Person {
    private String name;          // 引用类型：存 "张三"、"李四" 这种字符串值
    private int age;              // 基本类型：存 20、25 这种整数
    private double salary;        // 基本类型：存 10000.0 这种小数（特殊，不能直接用 ==）
    private String[] tags;        // 数组类型：存 {"Java", "MySQL"} 这种多个字符串

    // 构造方法、getter/setter 略（IDEA 可以一键生成，不用手写）

    // ═══════════════════════════════════════════════════════════════
    // 第 1 步：重写 equals
    // 规则：obj 从 Object 类型 → 转成 Person 类型 → 逐一比较每个字段
    // ═══════════════════════════════════════════════════════════════
    @Override
    public boolean equals(Object obj) {
        // ── 检查①：是同一个对象吗？──────────────────────────
        // this 是当前对象（谁调了 equals，this 就是谁）
        // 假设调了 p1.equals(p2)，那 this = p1，obj = p2
        //   ↑ p1 调用了 equals 方法        ↑ p2 被传进去作为参数
        // equals 是定义在 Person 类里的方法
        // p1 是 Person 类型的对象 → p1 当然可以调自己类里的方法
        // equals(Object obj) 这个方法头里的 obj = p2
        // 后面代码里每次出现 obj，指的都是 p2
        // 如果 this 和 obj 的内存地址一样 → 就是同一个对象 → 直接 true
        // 这步省掉了后续所有字段比较，算是个"快速通道"
        if (this == obj) return true;

        // ── 检查②：传进来的东西是 null 或者类型不对吗？─────
        // obj == null：传了个 null 进来 → 不可能相等 → false
        // getClass() != obj.getClass()：
        //   getClass() 返回这个对象真正的类名（字节码）
        //   比如 this 是 Person，obj 是 Student，那类名就不同
        //   类名不同 → 一定不相等 → false
        //   为什么不用 instanceof？
        //     instanceof 会把子类也算成 true（Dog instanceof Animal → true）
        //     但 Dog 和 Animal 的 equals 不能互相比较（对称性会破）
        //     getClass() 只认完全相同的类，更严格，面试推荐写法
        if (obj == null || getClass() != obj.getClass()) return false;

        // ── 检查③：强制转型 ─────────────────────────────
        // 走到这里，obj 一定不是 null、类型也一定和 this 相同
        // 但 obj 的类型声明是 Object（看方法头：equals(Object obj)）
        // Object 类型不能直接访问 name、age 这些 Person 的字段
        // 所以必须把 obj "转"成 Person 类型，赋给 other
        // 这样 other 就变成了 Person 类型，可以访问 name、age 等字段了
        // Person other = (Person) obj 的意思是：
        //   "我把 obj 强制当成 Person 来用，并且给这个'Person'起名叫 other"
        //
        // 举例：p1.equals(p2) 假设 p2 在堆里的地址是 0x999
        //   obj = p2 = 0x999（类型是 Object，不能直接拿 .age）
        //   (Person) obj → 告诉编译器：0x999 这个地址指向的东西是 Person
        //   Person other = (Person) obj → other 也指向 0x999
        //   现在 other.age 就能拿到 p2 的 age 了
        Person other = (Person) obj;

        // ── 检查④：逐一比较每个关键字段 ──────────────────
         // ⚠️  技巧速查：
         //      int / long / boolean    → 用 ==
         //      double / float          → 用 Double.compare() / Float.compare()
         //      String / 其他引用类型    → 用 Objects.equals()
         //      数组                     → 用 Arrays.equals()

         // ── 为什么要连续比四次？────────────────────────────────
         // 这四行代码用 &&（并且）连在了一起，意思是：
         //
         //   return  结果① && 结果② && 结果③ && 结果④;
         //
         // Java 执行顺序：从左到右依次判断
         //   - 如果①是 false → ②③④都不执行了，直接返回 false（短路特性）
         //   - 只有四个全部是 true → 整体返回 true
         //
         // 通俗地说：equals 的意思是"两个对象完全一样"
         //   你要检查：age 一样吗？salary 一样吗？name 一样吗？tags 一样吗？
         //   有一个不一样 → 就不是同一个"内容" → 返回 false
         //   四个完全一样 → 是同一个"内容" → 返回 true

          // 比较①：age（int 类型）─────────────────────────
          // int 是基本类型，存的就是值本身，直接用 == 比
          // 20 == 20 → true     25 == 20 → false
          //
          // age 是 this.age（p1 的年龄）
          // other.age 是转型后的 obj 的年龄（p2 的年龄）
          // 所以 age == other.age 问的就是：p1 的年龄 == p2 的年龄？
          age == other.age
 
             // ⬇ 这个 && 是"并且"的意思，前面 true 了才继续往后比
             // 任何一个比较返回 false → 整体就返回 false
 
         // 比较②：salary（double 类型）────────────────────
         // double 不能用 ==！计算机存小数有精度误差
         // 比如 0.1 + 0.2 算出来是 0.30000000000000004 不是 0.3
         // Double.compare(a, b) 比较两个 double 的二进制位
         // a 和 b 两个数的二进制位完全一样 → 返回 0 → == 0 → true
         // a 比 b 大                    → 返回 1 → == 0 → false
         // a 比 b 小                    → 返回 -1 → == 0 → false
         // 返回 0 表示相等，1 表示 a>b，-1 表示 a<b
         && Double.compare(other.salary, salary) == 0

            // ⬇ 继续，前两个都 true 才到第三个

        // 比较③：name（String 类型）─────────────────────
        // name 是引用类型，存的是堆里字符串的"地址纸条"
        // 不能直接用 == 比较内容（== 比较的是地址，不是字）
        // Objects.equals(a, b) 做了三件事：
        //   ① 如果 a 和 b 都是 null → true
        //   ② 如果 a 不是 null → a.equals(b)（调 String 的逐字比较）
        //   ③ 如果 a 是 null 但 b 不是 → false
        // 好处：永远不会抛空指针
        && Objects.equals(name, other.name)

            // ⬇ 继续，前三个都 true 才到第四个

        // 比较④：tags（String[] 数组类型）────────────────
        // 数组比较不能用 equals()，数组没有重写 equals
        // 直接 arr1.equals(arr2) 比的是地址，不是内容！
        // Arrays.equals(a, b) 会遍历数组，逐一比较每个元素
        // 比如 tags = {"Java", "MySQL"}
        //   比 tags[0]："Java" == "Java" → ok
        //   比 tags[1]："MySQL" == "MySQL" → ok
        //   长度都是 2，每个元素都相等 → true
        && Arrays.equals(tags, other.tags);
    }

    // ═══════════════════════════════════════════════════════════════
    // 第 2 步：重写 hashCode
    // 规则：equals 比较了哪些字段，hashCode 就用哪些字段来算
    // ═══════════════════════════════════════════════════════════════
    @Override
    public int hashCode() {
        // Objects.hash(字段1, 字段2, ...) 把多个字段揉成一个整数
        // 内部相当于：
        //   int r = 1;
        //   r = 31 * r + (name == null ? 0 : name.hashCode());
        //   r = 31 * r + age;
        //   r = 31 * r + Double.hashCode(salary);
        // 返回后 result 里已经包含了 name、age、salary 的信息
        int result = Objects.hash(name, age, salary);

        // 但 tags 是数组字段，Objects.hash() 不会自动处理数组
        // 需要手动用 Arrays.hashCode(tags) 把数组也转成哈希值再加进来
        // 31 * result 是为了让 tags 的哈希值和前面三个字段的哈希值"混合"
        // 如果不混合，两个对象 name/age/salary 相同但 tags 不同，
        // hashCode 也会相等——那就翻车了
        result = 31 * result + Arrays.hashCode(tags);

        return result;
    }
    // 为什么每次都要乘 31？—— 三个原因
    //
    // 原因①：让每个字段的位置不一样
    //   如果三个字段直接相加不乘任何数：
    //     name.hashCode() + age + salary.hashCode()
    //     name="ab", age=5   → 假设结果是 100
    //     name="a", age=15   → 也是 100（不同数据相同哈希！冲突了）
    //   每次乘 31 再叠加，让每个字段乘了不同的次数：
    //     name 乘了 0 次 31？不对，Objects.hash 内部每个都会乘
    //     实际上：
    //       第1个字段(name)：31² * name.hashCode()  ← 乘了两次
    //       第2个字段(age)：31¹ * age               ← 乘了一次
    //       第3个字段(salary)：31⁰ * salary         ← 乘了零次
    //     每个字段的"权重"不同，位置更换后结果完全不同
    //
    // 原因②：31 是奇质数，散列均匀
    //   如果乘偶数（比如 2、4、8），大量信息被"丢弃"了
    //   31 是质数，散列效果经过几十年验证是最好的
    //
    // 原因③：JVM 把 31 * x 优化为 (x << 5) - x
    //   位运算比整数乘法快几十倍
}
 
 // ── Arrays.hashCode(tags) 有专门的哈希算法吗？ ──────────────────
// 有。它遍历数组每个元素，用同样的"乘 31 再加"公式：
//   int r = 1;
//   r = 31 * r + "Java".hashCode();    // tags[0]
//   r = 31 * r + "MySQL".hashCode();   // tags[1]
//   return r;
// 这叫"标准哈希算法"，String、List、Arrays 全都用这套公式。
// 传一个元素就乘一次 31，传十个就乘十次。
// 套路固定：初始值 1，然后 31 * 当前值 + 元素的哈希值，不断叠加。
```

```java
// 验证：两个属性完全一样的 Person 对象
Person p1 = new Person("张三", 25, 10000.0, new String[]{"Java", "MySQL"});
Person p2 = new Person("张三", 25, 10000.0, new String[]{"Java", "MySQL"});

System.out.println(p1.equals(p2));    // true ✅
System.out.println(p1.hashCode() == p2.hashCode()); // true ✅

// 放 HashMap 里测试：
Map<Person, String> map = new HashMap<>();
map.put(p1, "后端开发");
System.out.println(map.get(p2));  // "后端开发" ✅ 正确找到！
```

### 💡 深度思考：HashMap 的两层过滤和高并发架构的共通之处

```java
// ═══════════════════════════════════════════════════════════
// 完整可跑案例：用 Java 模拟 Redis + MySQL 防超卖
// 和 HashMap 的 hashCode + equals 两层过滤是同一个思想
// ═══════════════════════════════════════════════════════════

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class HashMapToArchitectureDemo {

    // ─── 模拟 Redis（内存缓存，判段库存是否够）───
    static class MockRedis {
        // key=商品ID, value=库存
        static Map<String, Integer> stock = new HashMap<>();

        static {
            stock.put("iphone", 2);  // 只有 2 台
            stock.put("book", 100);   // 100 本
        }

        // 对应 hashCode：快速判断，挡住大部分请求
        public static boolean tryDeduct(String productId) {
            Integer remain = stock.get(productId);
            if (remain == null || remain <= 0) {
                return false;  // 没库存了，直接挡掉（类似 hashCode 不在这个桶）
            }
            stock.put(productId, remain - 1);  // 扣减（不保证绝对准确，快就行）
            return true;
        }
    }

    // ─── 模拟 MySQL（实际生成订单，绝对准确）───
    static class MockMySQL {
        static AtomicInteger orderId = new AtomicInteger(1);

        // 对应 equals：精确校验，生成持久化数据
        public static boolean createOrder(String userId, String productId) {
            // 实际项目这里会：
            //   ① 用数据库行锁 SELECT ... FOR UPDATE
            //   ② 二次校验库存
            //   ③ INSERT 订单表
            //   ④ UPDATE 库存表（扣减到数据库）
            System.out.printf("[MySQL] 用户 %s 购买 %s → 订单 %s 已生成 ✅%n",
                    userId, productId, "ORD" + orderId.getAndIncrement());
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println("═══════ 100 个并发请求同时抢购 iPhone ═══════");
        System.out.println("  iPhone 库存：2 台");
        System.out.println("  Book  库存：100 本\n");

        // 模拟高并发：100 个人同时抢 iPhone
        for (int i = 1; i <= 100; i++) {
            String userId = "user_" + i;
            String productId = "iphone";

            // 第一步：Redis 扛并发（快，类似 hashCode）
            if (MockRedis.tryDeduct(productId)) {
                // 第二步：只有 Redis 放行了才走到 MySQL（慢，类似 equals）
                // 100 个人中只有前 2 个能走到这里！
                MockMySQL.createOrder(userId, productId);
            } else {
                System.out.printf("[Redis] 用户 %s 抢购失败，库存不足 ✗%n", userId);
            }
        }

        System.out.println("\n═══════ 结果对比 ═══════");
        System.out.println("  Redis 处理了 100 次请求（毫秒级，扛住并发）");
        System.out.println("  MySQL 只处理了 2 个订单（精确写入，不会被冲垮）");
    }
}
```

```
运行结果（只看前几个和最后几个）：

═══════ 100 个并发请求同时抢购 iPhone ═══════

[Redis] 用户 user_1 扣减库存成功 ✓
[MySQL] 用户 user_1 购买 iphone → 订单 ORD1 已生成 ✅

[Redis] 用户 user_2 扣减库存成功 ✓
[MySQL] 用户 user_2 购买 iphone → 订单 ORD2 已生成 ✅

[Redis] 用户 user_3 抢购失败，库存不足 ✗
[Redis] 用户 user_4 抢购失败，库存不足 ✗
[Redis] 用户 user_5 抢购失败，库存不足 ✗
...
[Redis] 用户 user_100 抢购失败，库存不足 ✗

═══════ 结果对比 ═══════
  Redis 处理了 100 次请求（毫秒级，扛住并发）
  MySQL 只处理了 2 个订单（精确写入，不会被冲垮）
```

**回看 HashMap 的原理，是不是一模一样？**

```
                        ↓ 第一步（快，挡掉大部分）    ↓ 第二步（慢，精确处理）
HashMap 的 put：         hashCode 算桶位置          →  equals 确认 key
高并发防超卖：           Redis 扣减库存              →  MySQL 生成订单
消息队列的去重：         布隆过滤器（类似hashCode）   →  Redis SETNX 精确判重
CDN 加速：               CDN 节点缓存命中           →  回源站获取最新数据

共同的设计思想：
  「用廉价操作挡掉绝大多数无效流量，
   让昂贵操作专注于处理少量必须处理的请求。」

这就是你在学的一个 hashCode 原理，能延伸到后端架构中最核心的设计模式之一。
不仅仅是语法——是思想。
```

---

### 第 2 章小结

| 掌握程度 | 内容 |
|:-------:|------|
| ⭐⭐⭐ 必会 | 定义类、创建对象、调用方法 |
| ⭐⭐⭐ 必会 | 构造方法、this 关键字 |
| ⭐⭐⭐ 必会 | 封装：private 属性 + public getter/setter |
| ⭐⭐⭐ 必会 | 继承：extends、super、方法重写 |
| ⭐⭐⭐ 必会 | super vs this 的使用方式和区别 |
| ⭐⭐⭐ 必会 | 多态：父类引用指向子类对象 |
| ⭐⭐⭐ 必会 | 向上转型 / 向下转型 / instanceof 安全检查 |
| ⭐⭐⭐ 必会 | 面向接口编程（List<X> list = new ArrayList<>()） |
| ⭐⭐⭐ 必会 | 接口：implements、多实现 |
| ⭐⭐ 掌握 | 方法重载、static 关键字 |
| ⭐⭐ 掌握 | Object 类（toString、equals） |
| ⭐⭐ 掌握 | 单例模式的基本写法 |
| ⭐ 了解 | abstract 抽象类 |

**自测题：**

1. `super()` 必须写在子类构造方法的第几行？为什么？

2. 以下代码输出什么？
```java
Person p = new Student("张三", 20, "S001", 85.5);
p.introduce();
System.out.println(p instanceof Student);
System.out.println(p instanceof Person);
System.out.println(p instanceof Teacher);
```

3. 接口和抽象类有什么区别？

---

## 3. 控制流与输入验证

### 3.1 条件语句

#### if-else

```java
public class IfElseDemo {
    public static void main(String[] args) {
        int score = 85;

        // 单分支 if
        if (score >= 60) {
            System.out.println("及格了！");
        }

        // 双分支 if-else
        if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }

        // 多分支 if-else if-else
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 80) {
            System.out.println("良好");
        } else if (score >= 70) {
            System.out.println("中等");
        } else if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }
    }
}
```

#### switch

```java
public class SwitchDemo {
    public static void main(String[] args) {
        int dayOfWeek = 3;

        // 传统 switch（Java 14 之前）
        switch (dayOfWeek) {
            case 1:
                System.out.println("星期一");
                break;  // ⚠️ 必须有 break，否则会穿透到下一个 case
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
            case 7:
                System.out.println("周末");
                break;
            default:
                System.out.println("输入有误");
        }

        // 增强 switch（Java 14+，箭头语法，不需要 break）
        String dayName = switch (dayOfWeek) {
            case 1 -> "星期一";
            case 2 -> "星期二";
            case 3 -> "星期三";
            case 4 -> "星期四";
            case 5 -> "星期五";
            case 6, 7 -> "周末";     // 多个值合并
            default -> "输入有误";
        };
        System.out.println(dayName);
    }
}
```

> 🔑 **核心重点**：switch 支持 byte、short、int、char、String 和枚举类型。传统 switch 每个 case 后面必须有 `break`，否则会「穿透」。

### 3.2 循环结构

```java
public class LoopDemo {
    public static void main(String[] args) {
        // === for 循环：知道循环次数时用 ===
        // 语法：for(初始化; 条件; 更新) { 循环体 }
        for (int i = 1; i <= 5; i++) {
            System.out.println("第 " + i + " 次循环");
        }

        // === while 循环：不知道循环次数时用 ===
        // 先判断条件，条件为 true 才执行循环体
        int count = 1;
        while (count <= 5) {
            System.out.println("count = " + count);
            count++;
        }

        // === do-while 循环：至少执行一次 ===
        // 先执行循环体，再判断条件
        int x = 10;
        do {
            System.out.println("x = " + x);  // 至少输出一次
            x++;
        } while (x < 5);  // 条件不满足，但身体已经执行了一次

        // === for-each（增强 for 循环）：遍历数组/集合用 ===
        int[] scores = {90, 85, 78, 92, 88};
        for (int score : scores) {
            System.out.print(score + " ");
        }
        // 输出：90 85 78 92 88

        // === 循环控制 ===
        for (int i = 1; i <= 10; i++) {
            if (i == 3) continue;  // 跳过本次循环的剩余部分
            if (i == 8) break;     // 跳出整个循环
            System.out.print(i + " ");
        }
        // 输出：1 2 4 5 6 7
    }
}
```

**三种循环的选择：**

| 场景 | 推荐 | 原因 |
|------|------|------|
| 已知循环次数 | `for` | 结构紧凑，初始化/条件/更新都在一行 |
| 未知循环次数 | `while` | 条件单独控制，逻辑清晰 |
| 至少执行一次 | `do-while` | 先执行再判断 |
| 遍历数组/集合 | `for-each` | 代码简洁，不会越界 |

### 3.3 方法参数传递与返回值

```java
public class MethodDemo {
    // 无参无返回值
    public void sayHello() {
        System.out.println("Hello!");
    }

    // 有参有返回值
    public int add(int a, int b) {
        return a + b;
    }

    // 多个参数
    public double calcAverage(int[] scores) {
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return (double) sum / scores.length;  // 转 double 得到小数结果
    }

    // Java 中的参数传递：基本类型传值，引用类型传引用
    public void modifyInt(int x) {
        x = 100;  // 不影响外部变量
    }

    public void modifyArray(int[] arr) {
        arr[0] = 999;  // 会影响外部数组！
    }
}
```

```java
public class MethodTest {
    public static void main(String[] args) {
        MethodDemo demo = new MethodDemo();
        demo.sayHello();

        int result = demo.add(10, 20);
        System.out.println("10 + 20 = " + result);  // 30

        // 参数传递测试
        int a = 10;
        demo.modifyInt(a);
        System.out.println(a);  // 10（没变！基本类型传的是值的副本）

        int[] arr = {1, 2, 3};
        demo.modifyArray(arr);
        System.out.println(arr[0]);  // 999（变了！引用类型传的是地址）
    }
}
```

> 🔑 **核心重点**：Java 没有指针，参数传递规则——基本类型传值（拷贝一份），引用类型传引用（传对象的地址）。**背下来就行。**

### 3.4 输入验证技术

**实际项目中最容易被忽略但也最重要的部分——用户输入什么你都接不住还写什么程序？**

```java
import java.util.Scanner;

public class InputValidation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 验证整数输入
        int age = getValidAge(scanner);
        System.out.println("年龄：" + age);

        // 验证字符串非空
        String name = getValidName(scanner);
        System.out.println("姓名：" + name);

        scanner.close();
    }

    // 获取有效年龄（0-150）
    public static int getValidAge(Scanner scanner) {
        int age;
        while (true) {
            System.out.print("请输入年龄（0-150）：");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                scanner.nextLine();  // 吃掉回车
                if (age >= 0 && age <= 150) {
                    return age;
                } else {
                    System.out.println("错误：年龄必须在 0-150 之间！");
                }
            } else {
                System.out.println("错误：请输入一个整数！");
                scanner.next();  // 清除无效输入
            }
        }
    }

    // 获取非空姓名
    public static String getValidName(Scanner scanner) {
        String name;
        while (true) {
            System.out.print("请输入姓名：");
            name = scanner.nextLine().trim();  // 去掉前后空格
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("错误：姓名不能为空！");
        }
    }
}
```

#### 常见数据校验场景

```java
// 校验工具类
public class ValidationUtils {
    // 校验手机号（简单版）
    public static boolean isPhoneNumber(String str) {
        return str != null && str.matches("1[3-9]\\d{9}");
        // 以 1 开头，第二位 3-9，后面 9 位数字
    }

    // 校验邮箱
    public static boolean isEmail(String str) {
        return str != null && str.matches("\\w+@\\w+\\.\\w+");
        // 包含 @ 和 .
    }

    // 校验是否在范围内
    public static boolean inRange(int value, int min, int max) {
        return value >= min && value <= max;
    }

    // 校验字符串长度
    public static boolean validLength(String str, int minLen, int maxLen) {
        return str != null && str.length() >= minLen && str.length() <= maxLen;
    }
}
```

```java
// 综合案例：学生信息录入系统
public class StudentRegistration {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = getInput(scanner, "姓名", 2, 20);
        int age = getAge(scanner);
        String phone = getPhone(scanner);

        System.out.println("\n===== 录入成功 =====");
        System.out.printf("姓名：%s%n年龄：%d%n手机：%s%n", name, age, phone);
        scanner.close();
    }

    private static String getInput(Scanner scanner, String field, int min, int max) {
        String input;
        while (true) {
            System.out.printf("请输入%s（%d-%d个字符）：", field, min, max);
            input = scanner.nextLine().trim();
            if (input.length() >= min && input.length() <= max) {
                return input;
            }
            System.out.printf("错误：%s长度需在%d-%d之间！%n", field, min, max);
        }
    }

    private static int getAge(Scanner scanner) {
        while (true) {
            System.out.print("请输入年龄：");
            if (scanner.hasNextInt()) {
                int age = scanner.nextInt();
                scanner.nextLine();
                if (age >= 0 && age <= 150) return age;
                System.out.println("错误：年龄范围 0-150！");
            } else {
                System.out.println("错误：请输入数字！");
                scanner.next();
            }
        }
    }

    private static String getPhone(Scanner scanner) {
        String phone;
        while (true) {
            System.out.print("请输入手机号：");
            phone = scanner.nextLine().trim();
            if (ValidationUtils.isPhoneNumber(phone)) return phone;
            System.out.println("错误：手机号格式不正确！(1开头的11位数字)");
        }
    }
}
```

---

### 第 3 章小结

| 掌握程度 | 内容 |
|:-------:|------|
| ⭐⭐⭐ 必会 | if-else、switch 的选择和使用 |
| ⭐⭐⭐ 必会 | for、while、for-each 循环 |
| ⭐⭐⭐ 必会 | break 和 continue 的区别 |
| ⭐⭐⭐ 必会 | 输入验证的基本写法 |
| ⭐⭐ 掌握 | 参数传递的本质（基本类型 vs 引用类型） |
| ⭐ 了解 | do-while 的使用场景 |

**自测题：**

1. 写一个程序，输出 1-100 中能被 3 整除但不能被 5 整除的所有数字。

2. `break` 和 `continue` 有什么区别？各写一个例子。

---

## 4. 类关系特性与异常处理

### 4.1 类之间的关系

**三大关系：关联、聚合、组合。一句话区分——**

```
关联（Association）：A 知道 B
  学生 ↔ 老师（多对多，独立存在）

聚合（Aggregation）：A 包含 B，但 B 可以独立存在
  班级 ◇→ 学生（班级没了，学生还在）

组合（Composition）：A 包含 B，B 不能独立存在
  人 ◆→ 心脏（人没了，心脏也没了）

记忆口诀：聚合 = 弱拥有（has-a），组合 = 强拥有（part-of）
```

```java
// 关联：学生和课程——多对多关系，各自独立
import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Course> courses = new ArrayList<>();  // 一个学生可以选多门课

    public void enroll(Course course) {
        courses.add(course);
    }
}

public class Course {
    private String name;
    private List<Student> students = new ArrayList<>();  // 一门课可以有多个学生

    public void addStudent(Student stu) {
        students.add(stu);
    }
}
```

```java
// 聚合：班级和学生——班级没了，学生还在
import java.util.ArrayList;
import java.util.List;

public class ClassRoom {
    private String name;
    private List<Student> students;

    public ClassRoom(String name) {
        this.name = name;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student stu) {
        students.add(stu);
    }
    // 销毁班级时，students 对象还在（学生还在学校系统里）
}
```

```java
// 组合：文档和段落——文档删了，段落也没了
import java.util.ArrayList;
import java.util.List;

public class Document {
    private String title;
    private List<Paragraph> paragraphs;

    public Document(String title) {
        this.title = title;
        this.paragraphs = new ArrayList<>();
    }

    public void addParagraph(String text) {
        paragraphs.add(new Paragraph(text));  // 段落随文档一起创建
    }
    // 文档删除时，其所有段落也一起删除
}

class Paragraph {
    private String text;
    public Paragraph(String text) { this.text = text; }
}
```

### 4.2 内部类与匿名类

#### 内部类

```java
// 内部类 = 定义在另一个类的内部的类
public class Outer {
    private String outerField = "外部类的字段";

    // 成员内部类
    class Inner {
        public void display() {
            // 内部类可以直接访问外部类的所有成员（包括 private）
            System.out.println("访问：" + outerField);
        }
    }

    public void test() {
        Inner inner = new Inner();
        inner.display();
    }
}
```

```java
// 使用内部类
public class InnerClassDemo {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();  // 通过外部类对象创建内部类对象
        inner.display();  // 访问：外部类的字段
    }
}
```

#### 匿名内部类（初学了解即可）

```java
// 匿名内部类 = 没有名字的类，通常用来快速实现接口
public class AnonymousDemo {
    public static void main(String[] args) {
        // 不用匿名类：需要单独写一个类实现 Runnable
        // 用匿名类：当场实现，用完即弃
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("匿名内部类实现的线程");
            }
        });
        thread.start();
    }
}
```

> 🔑 **核心重点**：初学者看懂内部类就行，不需要自己写。以后学 SpringBoot 时，匿名内部类常用在参数回调。**Java 8 后多数匿名内类场景被 Lambda 表达式替代了。**

### 4.3 异常处理机制

**类比：开车遇到故障 → 不能直接熄火，要打个双闪靠边停。**

```java
// 没有异常处理时的问题
public class NoExceptionHandling {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        int result = a / b;    // ArithmeticException！程序直接崩溃
        System.out.println(result);  // 这行永远不会执行
        System.out.println("程序结束");  // 永远不会打印
    }
}
```

#### try-catch-finally

```java
public class TryCatchDemo {
    public static void main(String[] args) {
        try {
            // 可能抛出异常的代码
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);     // ArrayIndexOutOfBoundsException

            int result = 10 / 0;            // ArithmeticException（不会执行到这里）
        } catch (ArrayIndexOutOfBoundsException e) {
            // 捕获数组越界异常
            System.out.println("数组越界了！" + e.getMessage());
        } catch (ArithmeticException e) {
            // 捕获算术异常
            System.out.println("算术异常：" + e.getMessage());
        } catch (Exception e) {
            // 捕获所有其他异常（必须写在最后）
            System.out.println("其他异常：" + e);
        } finally {
            // 无论是否发生异常，finally 块都会执行
            System.out.println("finally 块：清理资源");
        }

        System.out.println("程序正常结束");
    }
}
```

**异常类的继承关系（重要！）：**

```
Throwable
├── Error（系统级错误，不处理）如 OutOfMemoryError
└── Exception
    ├── RuntimeException（运行时异常，不强制处理）
    │   ├── NullPointerException（空指针）
    │   ├── ArrayIndexOutOfBoundsException（数组越界）
    │   ├── ArithmeticException（算术异常）
    │   └── ClassCastException（类型转换异常）
    └── 受检异常（编译时必须处理）
        ├── IOException（IO 异常）
        ├── SQLException（数据库异常）
        └── FileNotFoundException（文件未找到）

记忆：RuntimeException 及其子类 = 可以不写 try-catch
      其他 Exception 子类 = 必须写 try-catch 或 throws
```

#### throws 关键字

```java
import java.io.*;

public class ThrowsDemo {
    // throws：告诉调用者"我可能抛异常，你处理"
    public static void readFile(String path) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(path));
        String line = reader.readLine();
        System.out.println(line);
        reader.close();
    }

    public static void main(String[] args) {
        try {
            readFile("test.txt");
        } catch (IOException e) {
            System.out.println("读文件失败：" + e.getMessage());
        }
    }
}
```

### 4.4 自定义异常

```java
// 自定义异常：继承 Exception（受检异常）或 RuntimeException（运行时异常）
public class AgeException extends Exception {
    public AgeException(String message) {
        super(message);  // 把消息传给父类
    }
}

public class StudentService {
    public void setAge(int age) throws AgeException {
        if (age < 0 || age > 150) {
            throw new AgeException("年龄 " + age + " 不合法！（应在0-150之间）");
        }
        System.out.println("年龄设置成功：" + age);
    }
}
```

```java
public class CustomExceptionDemo {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        try {
            service.setAge(-5);   // 抛出 AgeException
        } catch (AgeException e) {
            System.out.println("捕获到自定义异常：" + e.getMessage());
        }

        try {
            service.setAge(20);   // 正常执行
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

### 4.5 异常处理最佳实践

```java
public class BestPractice {
    // ✅ 1. 使用 try-with-resources 自动关闭资源（Java 7+）
    public static String readFirstLine(String path) {
        // BufferedReader 实现了 AutoCloseable，会自动关闭
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            return reader.readLine();
        } catch (IOException e) {
            System.out.println("读取失败：" + e.getMessage());
            return null;
        }
        // 不需要 finally 里的 reader.close()，自动搞定
    }

    // ✅ 2. 尽早抛出，延迟捕获
    // 底层方法只负责发现问题并抛出，上层调用方决定怎么处理
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("除数不能为零");
        }
        return a / b;
    }

    // ❌ 3. 不要吞异常（写个空 catch 什么都不做）
    // 错误示例：
    // try { doSomething(); } catch (Exception e) { }  ← 千万别这样！

    // ✅ 4. 记录有意义的日志
    // 捕获异常时至少打印一下信息，方便排查问题
    public static void handleExample() {
        try {
            throw new RuntimeException("测试异常");
        } catch (RuntimeException e) {
            System.err.println("操作失败：" + e.getMessage());
            e.printStackTrace();  // 打印完整堆栈（调试用）
        }
    }
}
```

> 🔑 **核心重点**：编译时看到红色波浪线提示异常 → 加 try-catch 或者方法签名加 throws。写 try-catch 时 finally 块是可选的，主要用来释放资源（关文件、关数据库连接等）。

---

### 第 4 章小结

| 掌握程度 | 内容 |
|:-------:|------|
| ⭐⭐⭐ 必会 | try-catch-finally 的基本写法 |
| ⭐⭐⭐ 必会 | 区分受检异常和非受检异常 |
| ⭐⭐⭐ 必会 | throws 的使用 |
| ⭐⭐⭐ 必会 | try-with-resources 自动关闭资源 |
| ⭐⭐ 掌握 | 自定义异常的创建和使用 |
| ⭐⭐ 掌握 | 关联、聚合、组合的区别 |
| ⭐ 了解 | 内部类和匿名内部类 |

**自测题：**

1. 以下代码能否编译通过？为什么？
```java
try {
    int[] arr = new int[3];
    arr[5] = 10;
} catch (IOException e) {
    System.out.println("IO异常");
}
```

2. 聚合和组合的区别是什么？各举一个现实生活的例子。

---

## 5. JDBC 基础与数据库操作

### 5.1 数据库基础概念

```
数据库（Database）：存放数据的仓库
表（Table）：仓库中的货架，每张表存一类数据
行（Row）：表中的一条记录，如一个学生的信息
列（Column）：表的一个字段，如学生的姓名

类比：Excel 文件
  数据库 = 一个 Excel 文件
  表 = 一个 Sheet
  行 = 一行数据
  列 = 一列数据
```

**SQL 四大操作（CRUD）：**

| 操作 | 英文 | SQL 示例 |
|------|------|---------|
| 增 | Create | `INSERT INTO student VALUES(...)` |
| 查 | Read | `SELECT * FROM student WHERE id=1` |
| 改 | Update | `UPDATE student SET name='张三' WHERE id=1` |
| 删 | Delete | `DELETE FROM student WHERE id=1` |

> 详细的 SQL 语法见 `05-MySQL数据库系统教学.md`，本章聚焦 JDBC 连接和操作。

### 5.2 JDBC 架构

**JDBC = Java Database Connectivity，Java 连接数据库的标准接口。**

```
你的 Java 代码
     ↓ 调用 JDBC 接口
DriverManager（驱动管理器）
     ↓ 加载驱动
MySQL 驱动（mysql-connector-java.jar）
     ↓ 和 MySQL 通信
MySQL 数据库服务器

关键点：JDBC 是接口标准，驱动是具体实现。
换 Oracle → 只需换驱动 jar，代码不用改。
```

### 5.3 连接数据库的完整步骤

#### 第一步：导入依赖（Maven pom.xml）

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.0.33</version>
</dependency>
```

#### 第二步：连接并执行查询

```java
import java.sql.*;

public class JdbcBasicDemo {
    public static void main(String[] args) {
        // JDBC 连接的六个步骤
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // ① 加载驱动（MySQL 8.0+ 可以省略这一步，自动加载）
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ② 建立连接
            String url = "jdbc:mysql://localhost:3306/test_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "123456";
            conn = DriverManager.getConnection(url, user, password);

            // ③ 创建 Statement 对象
            stmt = conn.createStatement();

            // ④ 执行 SQL 查询
            String sql = "SELECT id, name, age FROM student";
            rs = stmt.executeQuery(sql);

            // ⑤ 处理结果集
            while (rs.next()) {
                int id = rs.getInt("id");         // 根据列名获取
                String name = rs.getString("name");
                int age = rs.getInt("age");
                System.out.printf("ID:%d 姓名:%s 年龄:%d%n", id, name, age);
            }

        } catch (ClassNotFoundException e) {
            System.out.println("驱动类找不到！");
        } catch (SQLException e) {
            System.out.println("数据库操作失败：" + e.getMessage());
        } finally {
            // ⑥ 关闭资源（倒序关闭，且每个都要判空）
            try { if (rs != null)   rs.close(); }   catch (SQLException e) { e.printStackTrace(); }
            try { if (stmt != null) stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}
```

**连接 URL 格式说明：**

```
jdbc:mysql://主机地址:端口号/数据库名?参数1=值1&参数2=值2

jdbc:mysql://localhost:3306/test_db   ← 本机 MySQL，数据库 test_db，默认端口 3306
参数（可选）：
  useSSL=false         ← 关闭 SSL（本地开发用）
  serverTimezone=UTC   ← 设置时区
  characterEncoding=utf-8  ← 编码
```

### 5.4 PreparedStatement — 防 SQL 注入

**为什么不用 Statement？因为会有 SQL 注入风险！**

```java
// ❌ 危险：拼接字符串 → SQL 注入
public class SqlInjectionDemo {
    public static void main(String[] args) {
        // 假设用户输入：' OR '1'='1' --
        String userInput = "' OR '1'='1' --";
        String sql = "SELECT * FROM user WHERE username='" + userInput + "'";
        // 最终 SQL：SELECT * FROM user WHERE username='' OR '1'='1' --'
        // 1='1' 永远为 true → 查出所有用户！
    }
}
```

```java
// ✅ 正确：使用 PreparedStatement 预编译
public class PreparedStatementDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/test_db";
        String user = "root";
        String password = "123456";

        // 用 try-with-resources 自动关闭资源（推荐写法）
        String insertSql = "INSERT INTO student(name, age) VALUES(?, ?)";
        String querySql = "SELECT * FROM student WHERE name = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            // === 插入数据 ===
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, "张三");   // 第1个?用"张三"
                pstmt.setInt(2, 20);           // 第2个?用20
                int rows = pstmt.executeUpdate();  // 返回影响行数
                System.out.println("插入了 " + rows + " 行");
            }

            // === 查询数据 ===
            try (PreparedStatement pstmt = conn.prepareStatement(querySql)) {
                pstmt.setString(1, "张三");
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        int age = rs.getInt("age");
                        System.out.printf("ID:%d 姓名:%s 年龄:%d%n", id, name, age);
                    }
                }
            }

            // === 更新数据 ===
            String updateSql = "UPDATE student SET age = ? WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setInt(1, 25);       // age = 25
                pstmt.setString(2, "张三"); // WHERE name = '张三'
                int rows = pstmt.executeUpdate();
                System.out.println("更新了 " + rows + " 行");
            }

            // === 删除数据 ===
            String deleteSql = "DELETE FROM student WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setString(1, "张三");
                int rows = pstmt.executeUpdate();
                System.out.println("删除了 " + rows + " 行");
            }

        } catch (SQLException e) {
            System.out.println("数据库操作失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

**PreparedStatement 的三层好处：**
1. **安全**：防 SQL 注入（参数值不会和 SQL 语法混淆）
2. **高效**：预编译，相同 SQL 只用编译一次
3. **简洁**：`setXxx(pos, value)` 比字符串拼接清晰多了

### 5.5 事务管理

**事务 = 一组操作，要么全成功，要么全失败。**

```
类比：银行转账
  A 账户扣 100 元 + B 账户加 100 元

如果只扣了 A 的钱，加钱的时候系统崩了 → A 损失 100 元！
用事务：扣钱成功后出问题 → 自动回滚（撤销扣钱操作）
```

```java
public class TransactionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/test_db";
        String user = "root";
        String password = "123456";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // 默认是自动提交，先关闭
            conn.setAutoCommit(false);

            try {
                // 操作1：A 账户扣 100（使用 PreparedStatement）
                String sql1 = "UPDATE account SET balance = balance - 100 WHERE name = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql1)) {
                    pstmt.setString(1, "A");
                    pstmt.executeUpdate();
                }

                // 操作2：B 账户加 100
                String sql2 = "UPDATE account SET balance = balance + 100 WHERE name = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(sql2)) {
                    pstmt.setString(1, "B");
                    pstmt.executeUpdate();
                }

                // 两个操作都成功 → 提交事务
                conn.commit();
                System.out.println("转账成功！");

            } catch (SQLException e) {
                // 任何一步失败 → 回滚
                conn.rollback();
                System.out.println("转账失败！已回滚：" + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("连接失败：" + e.getMessage());
        }
    }
}
```

> 🔑 **核心重点**：事务的四个特性（ACID）——原子性、一致性、隔离性、持久性。关掉自动提交后，必须手动 commit 或 rollback，否则数据不会生效。

### 5.6 数据库操作常见问题

| 问题 | 原因 | 解决 |
|------|------|------|
| `ClassNotFoundException` | 缺少 MySQL 驱动 jar | Maven 的 pom.xml 检查 mysql-connector-j 依赖 |
| `Communications link failure` | MySQL 服务未启动 | `mysql.server start` 或系统服务中启动 MySQL |
| `Access denied` | 用户名或密码错 | 检查用户名密码，确认该用户有数据库访问权限 |
| `Unknown database` | 数据库名拼写错 | `SHOW DATABASES;` 查看存在的数据库 |
| `Table doesn't exist` | 表名拼写错 | `SHOW TABLES;` 查看数据库中的表 |
| `Column 'xxx' not found` | 列名拼写错 | `DESC table_name;` 查看表结构 |
| 中文乱码 | 编码问题 | URL 加 `characterEncoding=utf-8` |
| `ResultSet closed` | 结果集已被关闭 | 检查是否在关闭后还在使用 RS |
| 忘记释放连接 | 连接泄露 | 用 try-with-resources 自动关闭 |

---

### 第 5 章小结

| 掌握程度 | 内容 |
|:-------:|------|
| ⭐⭐⭐ 必会 | JDBC 六步操作流程 |
| ⭐⭐⭐ 必会 | PreparedStatement 的 CRUD 操作 |
| ⭐⭐⭐ 必会 | try-with-resources 管理数据库资源 |
| ⭐⭐⭐ 必会 | 理解 SQL 注入和防御方式 |
| ⭐⭐ 掌握 | 事务的基本使用（commit/rollback） |
| ⭐ 了解 | JDBC 驱动的加载原理 |

**自测题：**

1. Statement 和 PreparedStatement 的区别是什么？为什么推荐使用后者？

2. 使用 JDBC 往 student 表中插入一条记录的完整代码写出来。

---

## 6. 学习资源与工具推荐

### 开发工具

| 工具 | 用途 | 推荐度 |
|------|------|:-----:|
| [IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/) | Java 开发 IDE | ⭐⭐⭐ |
| [Visual Studio Code](https://code.visualstudio.com/) | 轻量编辑器 | ⭐⭐ |
| [DBeaver](https://dbeaver.io/) | 数据库管理工具 | ⭐⭐⭐ |
| [Maven](https://maven.apache.org/) | 项目管理与构建 | ⭐⭐⭐ |
| [Git](https://git-scm.com/) | 版本控制 | ⭐⭐⭐ |


### 练习建议

```
每天练习路线：

1. 先看书/视频，理解概念（30 分钟）
2. 照着代码敲一遍（15 分钟）
3. 关掉文档，自己重写一遍（15 分钟）
4. 试着改一改，加个新功能（15 分钟）

关键原则：一定要自己敲代码！看十遍不如敲一遍。
```

---

## 7. 面试高频题 20 道（大厂 P5 必问）

> 学完这本教材，下面 20 道题至少能答对 15 道，面试基础轮稳过。

### 基础语法篇

**1. `==` 和 `equals()` 的区别？**

- `==` 比较的是栈里的值。基本类型比较值，引用类型比较地址。
- `equals()` 是 Object 的方法，默认也是比较地址，但 String/Integer 等重写了它来比较内容。
- **关键**：String 必须用 `equals()` 比较内容，不能用 `==`。
- 你自定义的类如果不重写 `equals()`，两个属性一模一样的对象 `equals` 会是 false。

**2. String 为什么是不可变的？StringBuilder 和 StringBuffer 的区别？JDK 9 为什么改 byte[]？**

- String 底层：JDK 8 以前 `private final char[]`，JDK 9 起改为 `private final byte[]` + `coder` 标记。
  - 全是拉丁字符（英文/数字）→ 1 字节编码（Latin-1），省一半内存。
  - 混入中文等 → 自动切 2 字节编码（UTF-16），无损兼容。
  - byte 够用吗？够。Latin-1 用 1 字节（0~255 覆盖所有英文+符号），中文用 2 字节，各走各的 `coder` 通道。
- 不可变：所有修改操作（`+`、`concat`、`replace`）都返回新对象，原对象不变。
- 不可变的好处：缓存 hash、字符串常量池、线程安全。
- StringBuilder：可变，**非线程安全**，性能好，单线程用。
- StringBuffer：可变，**线程安全**（方法加 synchronized），性能差，一般不用。

```java
String s = "hello";
s = s + " world";  // 实际创建了新对象！原 "hello" 变成垃圾

StringBuilder sb = new StringBuilder("hello");
sb.append(" world");  // 同一个对象，高效
```

**3. `final` 关键字的作用？**

- `final` 修饰类：类不能被继承（如 String 类就是 final 的）。
- `final` 修饰方法：方法不能被重写。
- `final` 修饰变量：基本类型值不可改，引用类型引用不可改（但对象内容可以改）。

**4. 方法重载（Overload）和重写（Override）的区别？**

| 对比 | 重载 Overload | 重写 Override |
|------|-------------|-------------|
| 发生位置 | 同一个类 | 父子类之间 |
| 参数列表 | 必须不同 | 必须相同 |
| 返回类型 | 可以不同 | 相同或协变 |
| 访问权限 | 无关 | 不能更严 |
| 静态方法 | 可以被重载 | 不能被重写（只能隐藏） |
| 多态时期 | 编译期多态 | 运行期多态 |
| 英文记忆 | **O**verload → **O**ne class | **O**verride → **R**elated classes |

**5. String 中 `new String("abc")` 和直接写 `"abc"` 的区别？**

```java
String s1 = "abc";           // 从字符串常量池拿（没有就创建一个放进池）
String s2 = "abc";           // 同一个池里的 "abc"
String s3 = new String("abc"); // 堆上新建对象，不管池里有没有
System.out.println(s1 == s2);  // true（同一个池对象）
System.out.println(s1 == s3);  // false（一个池对象，一个堆对象）
System.out.println(s1.equals(s3)); // true（内容一样）
```

---

### 面向对象篇

**6. 接口和抽象类的区别？（面试最高频 No.1）**

| 对比 | 抽象类 | 接口 |
|------|-------|------|
| 关键字 | `abstract class` | `interface` |
| 构造方法 | 有 | 没有 |
| 普通方法 | 可以有 | Java 8+ 可有 default/static 方法 |
| 多继承 | 单继承 | 多实现 |
| 设计理念 | "是什么" | "能做什么" |
| 变量 | 普通成员变量 | 默认 public static final |
| 什么时候用 | 有共性的代码复用 | 定义行为规范/能力 |

**7. 构造方法可以被重写（Override）吗？可以被重载（Overload）吗？**

- ❌ 不能被重写：构造方法不属于类的实例方法，父子类构造方法名不同。
- ✅ 可以被重载：同一个类里写多个不同参数的构造方法。

**8. 如果父类只有有参构造，子类怎么办？**

```java
class Parent {
    public Parent(String name) { }  // 只有有参构造，无参构造没了
}
class Child extends Parent {
    public Child(String name) {
        super(name);  // 必须显式调用父类有参构造！否则编译报错
    }
}
```

**9. 静态方法可以被重写吗？**

❌ 不能。静态方法属于类，不属于对象，编译时就确定调用哪个版本了。子类定义同名静态方法叫「隐藏」父类方法，不叫重写。

---

### 集合框架篇

**10. ArrayList 和 LinkedList 的区别？**

| 对比 | ArrayList | LinkedList |
|------|----------|-----------|
| 底层 | 动态数组 | 双向链表 |
| 按索引查 | O(1) | O(n) |
| 头尾增删 | O(n) | O(1) |
| 内存 | 紧凑 | 每个节点多存两个指针 |
| 实现接口 | List | List + Deque（可作队列/栈） |

**11. HashMap 的 put 过程是什么样的？（高频！）**

**先用一个具体例子跑一遍，再看抽象步骤：**

```
假设 HashMap 初始数组长度 = 16（下标 0~15）

① put("张三", 90)
   "张三".hashCode() → 假设算出来 = 774889
   774889 % 16 = 9  → 放到数组下标 9 的位置
   数组[9] 是空的 → 直接放进去
   
   数组：[空,空,空,空,空,空,空,空,空, ("张三",90) ,空,空,空,空,空,空]
                                           ↑下标9

② put("李四", 85)
   "李四".hashCode() → 假设 = 842061
   842061 % 16 = 13 → 放到数组下标 13 的位置
   数组[13] 是空的 → 直接放进去
   
   数组：[..., ("张三",90), 空,空,空, ("李四",85), 空,空]
             ↑9                        ↑13

③ put("王五", 95)  ← 假设 hashCode 算出来也是 9！冲突了！
   "王五".hashCode() % 16 = 9
   数组[9] 已经有 ("张三",90) 了！怎么办？
   
   Step A：先比 key。"王五".equals("张三") → false，key 不同
   Step B：把 ("王五",95) 挂在 ("张三",90) 后面形成链表
   
   数组[9]：("张三",90) → ("王五",95) → null
                       ↑新来的挂在后面

④ put("张三", 99)  ← key 相同！
   "张三".hashCode() % 16 = 9
   数组[9] 已经有一条链表了
   遍历链表：("张三",90) → "张三".equals("张三") → true！
   覆盖 value：90 变成 99
   数组[9]：("张三",99) → ("王五",95) → null
```

**现在用抽象语言总结（面试时这样说）：**

```
HashMap 插入一个键值对 (key, value) 经历了四步：

Step 1：计算下标
  调用 key.hashCode() 得到哈希值 → 用 (n-1) & hash 算出桶的下标
  （等价于取模，但位运算更快）

Step 2：桶为空 → 直接放
  数组[下标] == null → 封装成 Node，放进去，结束

Step 3：桶不为空 → 处理冲突
  遍历这个桶上的链表（或红黑树），逐个比对：
    a) 如果某个节点的 key 和当前 key「相等」（先比 hashCode 再比 equals）
       → 覆盖旧 value，返回旧值
    b) 如果遍历完链表都没找到相同的 key
       → 把新节点挂在链表末尾
       → 挂完后如果链表长度 ≥ 8，且数组长度 ≥ 64，则把链表转为红黑树

Step 4：检查扩容
  put 完成后，如果 HashMap 的元素总数 > 数组容量 × 0.75
  → 数组扩容为原来的 2 倍 → 所有元素重新计算位置（rehash）
```

| 阶段 | 做什么 | 为什么 |
|------|--------|--------|
| 算下标 | `(n-1) & hash` | 位运算代替取模，更快 |
| 桶空 | 直接塞进去 | 最快的情况，O(1) |
| 冲突—覆盖 | key 相同 → 替换 value | put 的语义：同一个 key 存新值 |
| 冲突—追加 | key 不同 → 挂链表尾 | 哈希冲突不可避免 |
| 链表转红黑树 | 长度 ≥ 8 且 n ≥ 64 | 防止链表太长退化为 O(n) |
| 扩容 | size > n × 0.75 | 装填因子过高性能下降 |

**12. 为什么重写 equals() 必须重写 hashCode()？**

**先看问题现场——只重写 equals 不重写 hashCode 会发生什么：**

```java
// Student 类：重写了 equals（名字年龄一样就算同一个人）
// 但是没重写 hashCode！用的是 Object 默认的 hashCode（返回内存地址）

Map<Student, String> map = new HashMap<>();

Student s1 = new Student("张三", 20);
Student s2 = new Student("张三", 20);  // 属性完全一样，equals 返回 true

System.out.println(s1.equals(s2));  // true（逻辑上同一个人）

// 但是！hashCode 不同！
System.out.println(s1.hashCode());  // 比如 1234567（内存地址算出来的）
System.out.println(s2.hashCode());  // 比如 8910111（不同对象不同地址）

// 现在 put 和 get
map.put(s1, "A班");

// 查找 s2：
//   HashMap 第一步：用 s2.hashCode() 算桶下标 → 8910111 % 16 = 某个桶
//   HashMap 第二步：去那个桶找 → 空的！因为 s1 在 1234567 % 16 的桶里
//   结论：找不到！
map.get(s2);  // null！！明明 equals 相等，却拿不到值！
```

**为什么会这样？因为 HashMap 的查找分两步：**

```
HashMap 的 get(key) 流程：
  
  ┌─ 第1步：算桶位置 ──────────────────┐
  │  用 key.hashCode() % 数组长度        │
  │  → 找到数组下标（去哪个桶找）        │
  └─────────────────────────────────────┘
                ↓
  ┌─ 第2步：在桶里比对 ──────────────────┐
  │  遍历桶里的链表，用 key.equals() 逐   │
  │  个比较，找到 equals 返回 true 的就   │
  │  是要找的                             │
  └─────────────────────────────────────┘

如果第一步的 hashCode 不同 → 定位到不同的桶 → 第二步根本没机会执行！
```

**所以 equals 和 hashCode 的约定（背下来）：**

```
① 如果 a.equals(b) == true，则 a.hashCode() 必须等于 b.hashCode()
② 如果 a.hashCode() == b.hashCode()，a.equals(b) 可以不等（哈希冲突是允许的）
③ 重写 equals 就必须重写 hashCode，否则 HashMap/HashSet 全部翻车
```

```java
// ✅ 正确的做法：equals 和 hashCode 一起重写
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Student)) return false;
    Student other = (Student) obj;
    return age == other.age && Objects.equals(name, other.name);
}

@Override
public int hashCode() {
    return Objects.hash(name, age);  // IDEA 一键生成，保证 equals 相等时 hashCode 一定相等
}
```

> 🔑 **核心重点**：把 HashMap 想象成图书馆——hashCode 是「书架编号」，equals 是「书的内容」。两个一样的书必须放在同一个书架上（hashCode 相等），否则你按编号找到书架，书不在那里。但同一个书架上可以放不同的书（哈希冲突）。

---

### 异常篇

**13. 受检异常和运行时异常的区别？**

| 对比 | 受检异常 Checked | 运行时异常 Unchecked |
|------|-----------------|---------------------|
| 父类 | Exception（除 RuntimeException） | RuntimeException |
| 编译检查 | 必须处理（try-catch 或 throws） | 可以不处理 |
| 示例 | IOException, SQLException | NullPointerException, ArrayIndexOutOfBounds |
| 理念 | 程序可预见的异常（文件不存在） | 程序员写错了（空指针） |

**14. final、finally、finalize 的区别？**

- `final`：关键字，修饰类/方法/变量。
- `finally`：try-catch 后执行，不管是否有异常都执行。
- `finalize`：Object 方法，对象被 GC 回收前调用（JDK 9 已废弃，基本不用）。

---

### JDBC 篇

**15. JDBC 连接数据库的六步？**

```
① 加载驱动：Class.forName("com.mysql.cj.jdbc.Driver")
② 建连接：DriverManager.getConnection(url, user, password)
③ 创建 Statement/PreparedStatement
④ 执行 SQL：executeQuery / executeUpdate
⑤ 处理结果集：ResultSet 遍历
⑥ 释放资源：rs.close() → stmt.close() → conn.close()（倒序）
```

**16. Statement 和 PreparedStatement 的区别？**

| 对比 | Statement | PreparedStatement |
|------|----------|------------------|
| SQL 注入 | 有风险 | 安全 |
| 预编译 | 不支持 | 支持（相同 SQL 只编译一次） |
| 参数 | 字符串拼接 | `?` 占位符 + setXxx() |
| 性能 | 差 | 好（批量操作差距更大） |
| 可读性 | 差（一堆引号和加号） | 好（? 清晰） |

---

### 其他高频

**17. 自动装箱和自动拆箱是什么？**

```java
Integer i = 100;     // 自动装箱：Integer.valueOf(100)
int j = i;           // 自动拆箱：i.intValue()

// ⚠️ 注意：Integer 缓存了 -128~127，所以
Integer a = 127, b = 127;
System.out.println(a == b);  // true（缓存池拿的同一个对象！）
Integer c = 128, d = 128;
System.out.println(c == d);  // false（超出缓存范围，new 的新对象）
```

**18. Collections 工具类的常用方法？**

```java
Collections.sort(list);              // 排序
Collections.reverse(list);           // 反转
Collections.shuffle(list);           // 打乱
Collections.max(list);               // 最大值
Collections.min(list);               // 最小值
Collections.frequency(list, obj);    // 出现次数
```

**19. 为什么集合中只能放引用类型，不能放基本类型？**

泛型的类型参数必须是引用类型（泛型擦除后，类型参数被替换为 Object）。Java 用包装类（Integer、Double 等）解决这个问题，并提供了自动装箱/拆箱语法糖。

**20. HashMap 是线程安全的吗？非线程安全的集合怎么变安全？**

❌ HashMap 非线程安全。多线程并发 put 可能导致数据丢失甚至死循环（JDK 7 resize 头插法反转链表）。

线程安全的替代方案：
- `Collections.synchronizedMap(new HashMap<>())` — 粗粒度锁，性能差
- `ConcurrentHashMap` — 分段锁/CAS，推荐使用（面试追问时提即可）

---

## 8. 教材总复习自测题

### 基础语法（共 5 题）

1. 下列变量名哪个不合法？
   A) `_count` B) `2name` C) `studentName` D) `MAX_VALUE`

2. `int x = 5; x += x++ + ++x;` 执行后 x 的值是多少？

3. 写一段代码，交换两个 int 变量的值（不能用临时变量）。

### 面向对象（共 5 题）

4. 写出一个包含私有属性的类，提供 getter/setter 方法。

5. `super()` 调用必须放在构造方法的第几行？

6. 以下代码输出什么？
```java
class A { int x = 10; }
class B extends A { int x = 20; }
A obj = new B();
System.out.println(obj.x);
```

7. 接口中的方法默认是什么修饰符？

### 集合框架（共 4 题）

8. 用 HashMap 写一个方法，接收一个整数数组，返回每个数字出现的次数。

9. ArrayList 和 LinkedList 底层分别是什么数据结构？各自有什么优劣？

10. 以下代码输出什么？
```java
Set<String> set = new HashSet<>();
set.add("hello");
set.add("hello");
set.add("world");
System.out.println(set.size());
```

11. `List<String> list = new ArrayList<>()` 中为什么左边的类型是 List 而不是 ArrayList？

### 多态与转型（共 2 题）

12. 向上转型和向下转型的区别是什么？各写一个例子。

13. 以下代码能否编译通过？如果能，运行结果是什么？
```java
class Animal { }
class Dog extends Animal { }
Animal a = new Dog();
Dog d = (Dog) a;
Animal a2 = new Animal();
Dog d2 = (Dog) a2;
```

### 控制流与异常（共 3 题）

14. `while(true)` 死循环如何安全退出？

15. 以下代码有什么问题？
```java
try { int x = 10/0; }
catch (IOException e) { System.out.println("异常"); }
```

### JDBC（共 2 题）

16. 为什么用 PreparedStatement 而不是 Statement？

17. 事务的四个特性（ACID）是什么？

---

> **📚 学完这本教材，下一步：**
> - 打开 `00-JDBC数据库连接教学.md`，动手写第一个数据库程序
> - 打开 `05-MySQL数据库系统教学.md`，深入学习 SQL
> - 打开 `11-SpringBoot核心框架教学.md`，进入框架学习