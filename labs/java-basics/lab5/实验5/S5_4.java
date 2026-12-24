import java.util.Scanner;
public class S5_4 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入要反转的字符串:");
        String input = scanner.nextLine();

        StringBuffer sb = new StringBuffer(input);
        String reverseStr = sb.reverse().toString();

        System.out.println("反转后的字符串为:" + reverseStr);
        scanner.close();
    }
}







