import java.util.Scanner;

public class S6_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("请输入三角形第一条边: ");
            double a = scanner.nextDouble();
            System.out.print("请输入三角形第二条边: ");
            double b = scanner.nextDouble();
            System.out.print("请输入三角形第三条边: ");
            double c = scanner.nextDouble();

            // 检查是否能构成三角形
            if (a + b <= c || a + c <= b || b + c <= a) {
                throw new ArithmeticException("三条边不能构成三角形");
            }

            double s = (a + b + c) / 2;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.println("三角形面积: " + area);

        } catch (ArithmeticException e) {
            System.out.println("捕获到运行时异常: " + e.getMessage());
            System.out.println("异常类型: " + e.getClass().getName());
        } catch (Exception e) {
            System.out.println("发生其他异常: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("程序执行完毕");
        }
    }
}
