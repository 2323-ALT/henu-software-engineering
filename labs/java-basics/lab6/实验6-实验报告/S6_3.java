// 自定义异常类
class NotTriangleException extends Exception {
    private double a, b, c;

    public NotTriangleException(double a, double b, double c) {
        super("边长为 " + a + ", " + b + ", " + c + " 的三条边无法构成三角形");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public NotTriangleException(String message) {
        super(message);
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
}

// 三角形计算类
class Triangle {
    private double a, b, c;

    public Triangle(double a, double b, double c) throws NotTriangleException {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new NotTriangleException("边长必须为正数");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new NotTriangleException(a, b, c);
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double calculateArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public void display() {
        System.out.println("三角形边长: a=" + a + ", b=" + b + ", c=" + c);
        System.out.println("三角形面积: " + calculateArea());
    }
}

// 测试类
public class S6_3 {
    public static void main(String[] args) {
        // 测试用例
        double[][] testCases = {
            {3, 4, 5},      // 正常三角形
            {1, 2, 3},      // 无法构成三角形
            {5, 5, 5},      // 等边三角形
            {-1, 2, 3},     // 负数边长
            {2, 2, 3.5}     // 扁平三角形
        };

        for (int i = 0; i < testCases.length; i++) {
            double a = testCases[i][0];
            double b = testCases[i][1];
            double c = testCases[i][2];
            System.out.println("===== 测试 " + (i + 1) + ": a=" + a + ", b=" + b + ", c=" + c + " =====");

            try {
                Triangle triangle = new Triangle(a, b, c);
                triangle.display();
            } catch (NotTriangleException e) {
                System.out.println("捕获到自定义异常: " + e.getMessage());
                System.out.println("异常类型: " + e.getClass().getName());
            }
            System.out.println();
        }
    }
}
