import java.io.IOException;
import java.util.Scanner;
public class S5_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String username, password, confirmPassword, phone;

        // 注册环节
        while (true) {
            System.out.print("请输入用户名：");
            username = scanner.nextLine();
            System.out.print("请输入密码：");
            password = scanner.nextLine();
            System.out.print("请确认密码：");
            confirmPassword = scanner.nextLine();
            System.out.print("请输入手机号码：");
            phone = scanner.nextLine();

            if (password.equals(confirmPassword)) {
                System.out.println("注册成功");
                break;
            } else {
                System.out.println("密码不一致，请重新注册");
            }
        }

        // 登录环节（3次机会）
        int chance = 3;
        while (chance > 0) {
            System.out.print("\n请输入用户名：");
            String inputUser = scanner.nextLine();
            System.out.print("请输入密码：");
            String inputPwd = scanner.nextLine();

            // 密码不区分大小写比较
            if (inputUser.equals(username) && inputPwd.equalsIgnoreCase(password)) {
                System.out.println("登录成功");
                // 打开Windows计算器
                try {
                    Runtime.getRuntime().exec("calc.exe");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            } else {
                chance--;
                if (chance > 0) {
                    System.out.println("密码错误，请重新输入！剩余机会：" + chance + "次");
                } else {
                    System.out.println("登录失败，无法再继续登录");
                }
            }
        }

        scanner.close();
    }
}
