import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class S5_6 {
    static void main(String[] args) {
        //1.当前日期与目标日期
        LocalDate today = LocalDate.now();
        LocalDate snakeSpring = LocalDate.of(2025,1,29);
        //2.计算天数差
        long daysToSnakeSpring = ChronoUnit.DAYS.between(today, snakeSpring);
        //3.输出结果
        System.out.println("距离蛇年春节还有" + daysToSnakeSpring + "天");
    }
}
