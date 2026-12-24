// 自定义异常类：三条边无法组成三角形时的异常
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

public class S6_2 {
    public static void main(String[] args) {
        // 测试1: 正常三角形
        testTriangle(3, 4, 5);

        // 测试2: 无法构成三角形
        testTriangle(1, 2, 3);

        // 测试3: 负数边长
        testTriangle(-1, 2, 3);
    }

    public static void testTriangle(double a, double b, double c) {
        try {
            if (a <= 0 || b <= 0 || c <= 0) {
                throw new NotTriangleException("边长必须为正数");
            }
            if (a + b <= c || a + c <= b || b + c <= a) {
                throw new NotTriangleException(a, b, c);
            }

            double s = (a + b + c) / 2;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("边长为 " + a + ", " + b + ", " + c + " 的三角形面积为: " + area);

        } catch (NotTriangleException e) {
            System.out.println("自定义异常: " + e.getMessage());
            System.out.println("异常信息: " + e.toString());
        }
    }
}
