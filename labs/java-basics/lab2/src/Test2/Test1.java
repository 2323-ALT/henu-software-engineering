package Test2;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String username;
        while (true) {
            System.out.print("请输入用户名（长度不小于3）：");
            username = sc.nextLine().trim();
            if (username.length() >= 3) {
                break;
            } else {
                System.out.println("输入有误！用户名长度必须不小于3，请重新输入。");
            }
        }

        String password1;
        String password2;
        while (true) {

            System.out.print("请输入密码（长度不小于6）：");
            password1 = sc.nextLine().trim();
            if (password1.length() < 6) {
                System.out.println("输入有误！密码长度必须不小于6，请重新输入。");
                continue;
            }

            System.out.print("请再次输入密码：");
            password2 = sc.nextLine().trim();


            if (password1.equals(password2)) {
                break; // 密码符合要求，退出循环
            } else {
                System.out.println("输入有误！两次输入的密码不一致，请重新输入。");
            }
        }


        System.out.println("✅ 注册成功！用户名：" + username);
        sc.close();
    }
}