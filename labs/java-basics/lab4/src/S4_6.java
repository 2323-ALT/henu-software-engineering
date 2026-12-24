/**
 * 实验题目6：匿名内部类
 * 补充代码，使输出结果为"实现了Inner接口的匿名内部类！"
 * 练习目标：匿名内部类的使用
 */

// 接口 Inner（题目已给出）
interface Inner {
    void introduce();
}

// 外部类 Outer（需补全 method() 方法）
class Outer {
    // 静态方法，返回一个实现了 Inner 接口的匿名内部类对象
    public static Inner method() {
        return new Inner() {
            @Override
            public void introduce() {
                System.out.println("实现了Inner接口的匿名内部类！");
            }
        };
    }
}

// 测试类（题目已给出）
class InnerClassTest {
    public static void main(String[] args) {
        Outer.method().introduce();
    }
}

// 主测试类（与题目保持一致，同时提供入口）
public class S4_6 {
    public static void main(String[] args) {
        // 直接调用 InnerClassTest 的逻辑
        Outer.method().introduce();
    }
}
