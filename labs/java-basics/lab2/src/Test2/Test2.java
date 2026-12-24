package Test2;

import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入您的出生年份：");
        int year = scanner.nextInt();
        String[] zodiacs = {"猴", "鸡", "狗", "猪", "鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊"};
        int index = year % 12;
        System.out.println("您的属相是：" + zodiacs[index]);
        scanner.close();
    }
}
