/**
 * 实验题目7：子类构造器 super 调用
 * 补全代码，使程序输出与样例一致：
 *   Parent's Constructor with a boolean parameter
 *   Son's Constructor without parameter
 *   Son's method()
 *   Parent's method()
 *
 * 练习目标：super 关键字在构造器中的使用
 */

public class S4_7 {
    public static void main(String[] args) {
        Son son = new Son();
        son.method();
    }
}

// 父类
class Parent {
    Parent() {
        System.out.println("Parent's Constructor without parameter");
    }

    Parent(boolean b) {
        System.out.println("Parent's Constructor with a boolean parameter");
    }

    public void method() {
        System.out.println("Parent's method()");
    }
}

// 子类 Son（补全部分）
class Son extends Parent {

    // 无参构造方法：显式调用父类的有参构造方法 Parent(boolean)
    Son() {
        super(true); // 调用 Parent(boolean b)，输出第一行
        System.out.println("Son's Constructor without parameter"); // 输出第二行
    }

    // 重写 method()，先输出子类内容，再调用父类 method()
    @Override
    public void method() {
        System.out.println("Son's method()");   // 输出第三行
        super.method();                          // 调用父类 method()，输出第四行
    }
}
