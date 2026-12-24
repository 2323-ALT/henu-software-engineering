package Test5;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        int[] array = {12, 45, 67, 89, 34, 56, 78, 23, 90, 15};
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入要查找的数：");
        int target = scanner.nextInt();
        int index = search(array, target);
        if (index != -1) {
            System.out.println("找到该数，下标为：" + index);
        } else {
            System.out.println("未找到该数");
        }
        scanner.close();
    }

    public static int search(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }
}
