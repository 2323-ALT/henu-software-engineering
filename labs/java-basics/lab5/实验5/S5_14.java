import java.util.*;
public class S5_14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer, Integer> countMap = new HashMap<>();

        System.out.println("请输入整数(输入0结束):");
        while (true) {
            int num = scanner.nextInt();
            if (num == 0) {
                break;
            }
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        int maxCount = 0;
        for (int count : countMap.values()) {
            if (count > maxCount) {
                maxCount = count;
            }
        }

        System.out.println("出现频率最高的数字：");
        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() == maxCount) {
                System.out.print(entry.getKey() + " ");
            }
        }
        scanner.close();
    }
}