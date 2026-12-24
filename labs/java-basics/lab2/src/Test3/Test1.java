package Test3;

public class Test1 {
    public static void main(String[] args) {
        {
            System.out.println("for循环版本");
            double sum = 0;
            double factorial = 1;
            for (int i = 1; i <= 20; i++) {
                factorial *= i;
                if (i == 1) {
                    sum += 1 / factorial;
                } else if (i % 2 == 0) {
                    sum += 1 / factorial;
                } else {
                    sum -= 1 / factorial;
                }
            }
            System.out.println("前 20 项之和为：" + sum);
        }

        {
            System.out.println("do-while循环版本");

            double sum = 0;
            double factorial = 1;
            int i = 1;
            do {
                factorial *= i;
                if (i == 1) {
                    sum += 1 / factorial;
                } else if (i % 2 == 0) {
                    sum += 1 / factorial;
                } else {
                    sum -= 1 / factorial;
                }
                i++;
            } while (i <= 20);
            System.out.println("前 20 项之和为：" + sum);

        }
    }
}
