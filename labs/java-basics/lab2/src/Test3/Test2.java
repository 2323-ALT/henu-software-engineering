package Test3;

public class Test2 {
    public static void main(String[] args) {
        int distance = 100;
        int position = 0;
        int hours = 0;
        while (position < distance) {
            hours++;
            position += 4;
            if (position >= distance) {
                break;
            }
            position -= 1;
        }
        System.out.println("乌龟一共要" + hours + "小时才能首次到达终点");
    }
}
