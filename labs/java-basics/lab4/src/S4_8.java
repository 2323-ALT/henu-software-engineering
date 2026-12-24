/**
 * 实验题目8：Shape 接口 + 三角形/长方形/圆
 * 练习目标：接口的使用
 *
 * 要求：
 * (1) 定义接口 Shape，包含 double length() 方法（求周长）
 * (2) 定义 Triangle、Rectangle、Circle 类分别实现 Shape
 * (3) 定义测试类 ShapeTest，使用 Shape 变量指向不同对象，输出各图形周长
 *
 * 注意：
 * - 圆周长 PI 取 3.14
 * - 三角形需判断能否构成三角形（任意两边之和大于第三边），否则周长为 0
 * - 若输入数据中有 0 或负数，则不代表任何图形，周长为 0
 */

// 接口 Shape
interface Shape {
    double length(); // 求周长
}

// 三角形类
class Triangle implements Shape {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double length() {
        // 如果有 0 或负数，直接返回 0
        if (a <= 0 || b <= 0 || c <= 0) {
            return 0;
        }
        // 判断能否构成三角形：任意两边之和大于第三边
        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            return a + b + c;
        } else {
            return 0;
        }
    }
}

// 长方形类
class Rectangle implements Shape {
    private double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double length() {
        if (width <= 0 || height <= 0) {
            return 0;
        }
        return 2 * (width + height);
    }
}

// 圆类
class Circle implements Shape {
    private static final double PI = 3.14;
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double length() {
        if (radius <= 0) {
            return 0;
        }
        return 2 * PI * radius;
    }
}

// 测试类
class ShapeTest {
    public static void main(String[] args) {
        // 使用 Shape 接口变量
        Shape shape;

        // 测试三角形（合法）
        shape = new Triangle(3, 4, 5);
        System.out.printf("三角形（3, 4, 5）周长：%.2f%n", shape.length());

        // 测试三角形（不能构成三角形）
        shape = new Triangle(1, 2, 10);
        System.out.printf("三角形（1, 2, 10）周长（无效）：%.2f%n", shape.length());

        // 测试三角形（含负数）
        shape = new Triangle(-1, 2, 3);
        System.out.printf("三角形（-1, 2, 3）周长（含负数）：%.2f%n", shape.length());

        // 测试长方形（合法）
        shape = new Rectangle(5, 8);
        System.out.printf("长方形（5, 8）周长：%.2f%n", shape.length());

        // 测试长方形（含 0）
        shape = new Rectangle(0, 8);
        System.out.printf("长方形（0, 8）周长（含0）：%.2f%n", shape.length());

        // 测试圆（合法）
        shape = new Circle(7);
        System.out.printf("圆（半径 7）周长：%.2f%n", shape.length());

        // 测试圆（负半径）
        shape = new Circle(-3);
        System.out.printf("圆（半径 -3）周长（含负数）：%.2f%n", shape.length());
    }
}

// 主测试类入口
public class S4_8 {
    public static void main(String[] args) {
        ShapeTest.main(args);
    }
}
