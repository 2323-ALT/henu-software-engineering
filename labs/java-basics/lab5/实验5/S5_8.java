import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class S5_8 {
    static void main(String[] args) {
        // 题目中的字符串
        String text = "中华人民共和国成立于 1949 年 10 月 1 日";
        //设计正则表达式
        String regex = "\\d+";
        //提取
        System.out.println("按数字组提:");
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}



