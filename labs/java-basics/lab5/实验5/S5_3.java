import java.util.Scanner;
public class S5_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入一个字符串:");
        String input = scanner.nextLine();

        int upperCount = 0, lowerCount = 0, digitCount = 0, otherCount = 0;
        String upperChars = "", lowerChars = "", digitChars = "", otherChars = "";

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isUpperCase(ch)) {
                upperCount++;
                upperChars += ch;
            } else if (Character.isLowerCase(ch)) {
                lowerCount++;
                lowerChars += ch;
            } else if (Character.isDigit(ch)) {
                digitCount++;
                digitChars += ch;
            } else {
                otherCount++;
                otherChars += ch;
            }
        }

        System.out.println("大写字母：" + upperCount + "个 " + upperChars);
        System.out.println("小写字母：" + lowerCount + "个 " + lowerChars);
        System.out.println("数字：" + digitCount + "个 " + digitChars);
        System.out.println("其他字符：" + otherCount + "个 " + otherChars);
    }
}