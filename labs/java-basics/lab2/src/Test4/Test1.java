package Test4;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入学生个数：");
        int count = scanner.nextInt();
        String top1Name = "";
        double top1Score = -1;
        String top2Name = "";
        double top2Score = -1;
        for (int i = 0; i < count; i++) {
            System.out.print("请输入第" + (i + 1) + "个学生的名字：");
            String name = scanner.next();
            System.out.print("请输入第" + (i + 1) + "个学生的分数：");
            double score = scanner.nextDouble();
            if (score > top1Score) {
                top2Score = top1Score;
                top2Name = top1Name;
                top1Score = score;
                top1Name = name;
            } else if (score > top2Score) {
                top2Score = score;
                top2Name = name;
            }
        }
        System.out.println("最高分学生：" + top1Name + "，分数：" + top1Score);
        System.out.println("第二高分学生：" + top2Name + "，分数：" + top2Score);
        scanner.close();
    }
}
