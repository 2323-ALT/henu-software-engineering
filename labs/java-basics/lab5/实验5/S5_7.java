import java.util.Scanner;

public class S5_7 {
    static void main(String[] args) {
        //获取键盘输入
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入年份:");
        int year = scanner.nextInt();

        //判断平年闰年
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + "年的二月有29天");
        } else {
            System.out.println(year + "年的二月有28天");
        }
        scanner.close();
    }
}
