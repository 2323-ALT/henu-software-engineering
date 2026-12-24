package Test4;

public class Test2 {

    //方法重载

    public static int max(int a, int b) {
        return a > b ? a : b;
    }

    public static double max(double a, double b) {
        return a > b ? a : b;
    }

    public static double max(double a, double b, double c) {
        return max(max(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println("两个整数最大值：" + max(5, 10));
        System.out.println("两个小数最大值：" + max(3.14, 2.71));
        System.out.println("三个小数最大值：" + max(1.5, 2.8, 3.2));
    }
}
