package Test2;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入行驶公里数：");
        double distance = scanner.nextDouble();
        double fare;
        if (distance <= 2) {
            fare = 5;
        } else if (distance <= 9) {
            fare = 5 + (distance - 2) * 1.3;
        } else {
            fare = 5 + (9 - 2) * 1.3 + (distance - 9) * 2;
        }
        fare += 1;
        System.out.println("所需出租车费用为：" + String.format("%.2f", fare) + "元");
        scanner.close();
    }
}
