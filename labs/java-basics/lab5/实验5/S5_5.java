import java.util.Random;
import java.util.Scanner;
public class S5_5 {
    static void main(String[] args) {
        // 生成6位验证码
        String code = generateCode(6);
        System.out.println("请输入验证码: " + code);

        // 接收用户输入
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        // 验证（不区分大小写）
        if (input.equalsIgnoreCase(code)) {
            System.out.println("恭喜验证成功！");
        } else {
            System.out.println("验证失败！");
        }
        scanner.close();
    }

    // 生成指定位数的验证码
    public static String generateCode(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder code = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(chars.length());
            code.append(chars.charAt(index));
        }
        return code.toString();
    }
}

