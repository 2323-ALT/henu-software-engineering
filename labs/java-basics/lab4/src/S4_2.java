/**
 * 实验题目2：使用 final 关键字修饰类中的变量、方法及该类，测试并查看结果。
 * 练习目标：final 关键字的应用
 */
public class S4_2 {

    // final 修饰常量（不可更改）
    final int MAX_SIZE = 100;

    // final 修饰方法（不可被子类重写）
    public final void showMax() {
        System.out.println("MAX_SIZE = " + MAX_SIZE);
    }

    public void show() {
        // final 修饰局部变量（只能赋值一次）
        final double PI = 3.14159;
        System.out.println("PI = " + PI);

        // 下面这行代码如果取消注释，会编译报错：无法再次为 final 变量赋值
        // PI = 3.14;
    }

    public static void main(String[] args) {
        S4_2 obj = new S4_2();
        obj.showMax();
        obj.show();

        // 注意：下面这行代码如果取消注释，会编译报错：无法再次为 final 变量赋值
        // obj.MAX_SIZE = 200;

        System.out.println("final 关键字演示完毕！");
    }
}

/*
 * 注意：
 * 1. final 修饰变量 -> 该变量为常量，不能被重新赋值
 * 2. final 修饰方法 -> 该方法不能被子类重写（override）
 * 3. final 修饰类   -> 该类不能被继承（如 java.lang.String 就是 final 类）
 *
 * 下面示范 final 修饰类（此类无法被继承）：
 */

// final class FinalDemo {
//     // 无法被继承
// }

// class SubFinalDemo extends FinalDemo { // 编译报错！
// }
