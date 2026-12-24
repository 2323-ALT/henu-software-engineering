import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class S5_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList list = new ArrayList();

        // 1. 向集合中添加10个整数
        System.out.println("向集合中添加10个整数:");
        for (int i = 0; i < 10; i++) {
            // 随机生成1-5的整数，方便出现重复
            int num = (int) (Math.random() * 5 + 1);
            list.add(num);
        }
        // 打印初始集合
        System.out.println("初始集合：" + list);

        // 2. 使用Iterator遍历并查找键盘输入的元素
        System.out.println("请输入要查找的整数:");
        int target = scanner.nextInt();
        boolean found = false;

        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = it.next();
            if (obj.equals(target)) {
                found = true;
                System.out.println("找到元素：" + obj);
            }
        }
        if (!found) {
            System.out.println("集合中没有找到该元素");
        }

        // 3. 使用Iterator删除重复元素（保留第一次出现的元素）
        System.out.println("删除重复元素后:");
        ArrayList temp = new ArrayList(); // 临时集合，存不重复的元素
        Iterator iter = list.iterator();
        while (iter.hasNext()) {
            Object obj = iter.next();
            // 如果临时集合中没有这个元素，就保留
            if (!temp.contains(obj)) {
                temp.add(obj);
            } else {
                // 如果临时集合中已经有了，就从原集合中删除
                iter.remove();
            }
        }
        // 打印去重后的集合
        System.out.println("去重后的集合：" + list);

        scanner.close();
    }
}