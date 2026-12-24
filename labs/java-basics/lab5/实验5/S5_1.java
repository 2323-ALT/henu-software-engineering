import java.util.Scanner;
public class S5_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("明文：");
        String plaintext = scanner.nextLine();

        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < plaintext.length(); i++) {
            char c = plaintext.charAt(i);
            ciphertext.append((char) (c + 1));
        }

        System.out.println("****************************************");
        System.out.println("加密方法：每个字符的ASCII码加1");
        System.out.println("****************************************");
        System.out.println("密文：" + ciphertext);
        System.out.println("****************************************");

        StringBuilder decryptedText = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i++) {
            char c = ciphertext.charAt(i);
            decryptedText.append((char)(c - 1));
        }

        System.out.println("解密：" + decryptedText);
        scanner.close();
    }
}