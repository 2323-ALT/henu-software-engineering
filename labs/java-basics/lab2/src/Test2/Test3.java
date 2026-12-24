package Test2;

import java.util.Scanner;
import java.time.YearMonth;

public class Test3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入年份：");
        int year = scanner.nextInt();
        System.out.print("请输入月份：");
        int month = scanner.nextInt();
        YearMonth yearMonth = YearMonth.of(year, month);
        System.out.println(year + "年" + month + "月有" + yearMonth.lengthOfMonth() + "天");
        scanner.close();
    }
}
