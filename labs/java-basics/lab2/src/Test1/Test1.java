package Test1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.stream.LongStream;

public class Test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numList = new ArrayList<>();

        System.out.println("请输入十个整数，按回车确认：");

        for (int i = 0; i < 10; i++) {
            System.out.print("请输入第" + (i + 1) + "个数：");
            int num = sc.nextInt();
            Collections.addAll(numList, num);
        }

        System.out.println(LongStream.range(0, numList.size()).reduce(0, (acc, index) -> acc + numList.get((int) index)));
    }
}
