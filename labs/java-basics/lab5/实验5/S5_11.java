import java.util.*;

public class S5_11 {
    static void main(String[] args) {
        Random random = new Random();
        int max = 450;
        int min = 350;
        //1.使用ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        while(list.size() < 10)  {
            int num = min +random.nextInt(max - min + 1);
            if (!list.contains(num)) {
                list.add(num);
            }
        }
        System.out.println("生成的十个随机整数为:" + list);

        //2.利用Set
        Set<Integer> hashSet = new HashSet<>();
        while (hashSet.size() < 10) {
            int num = min +random.nextInt(max - min + 1);
            hashSet.add(num);
        }
        System.out.println("生成的十个随机整数为:" + hashSet);



    }
}
