import java.util.*;
public class S5_15 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("li", "123");
        map.put("wang", "456");
        map.put("zhao", "789");
        map.put("zhang", "987");
        map.put("liu", "654");

        System.out.println("li:" + map.get("li"));
        System.out.println("wang:" + map.get("wang"));
        System.out.println("zhao:" + map.get("zhao"));
        System.out.println("zhang:" + map.get("zhang"));
        System.out.println("liu:" + map.get("liu"));

    }
}
