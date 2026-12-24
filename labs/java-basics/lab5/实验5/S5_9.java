import java.util.ArrayList;
public class S5_9 {
    static void main(String[] args) {
        //1.创建ArrayList集合
        ArrayList list = new ArrayList<>();
        //2.添加元素
        list.add("hello");
        list.add(123);
        list.add(6.9);
        list.add("hello");
        list.add("");
        list.add("Hello");
        list.add(new StringBuffer("hello"));
        //3.打印元素
        System.out.println("初始元素:");
        for (Object obj : list) {
            System.out.println(obj);
        }
        //4.查找hello
        System.out.println("查找\"hello\"的位置:");
        for (int i = 0; i < list.size(); i++) {
            //取出当前元素
            Object current = list.get(i);
            //判断类型并比较
            if (current instanceof String && "hello".equals(current)) {
                System.out.println("找到\"hello\", 索引位置:" + i);
            }
        }
        //5.删除hello
        for (int i = list.size() - 1; i >= 0; i--) {
            Object current = list.get(i);
            if (current instanceof String && "hello".equals(current)) {
                list.remove(i);
            }
        }
        //删除后的集合
        System.out.println("删除hello后的集合:");
        for (Object obj : list) {
            System.out.println(obj);
        }
        //替换
        System.out.println("替换:");
        for (int i = 0; i < list.size(); i++) {
            Object current = list.get(i);
            // 判断是否为Integer类型的123
            if (current instanceof Integer && (Integer) current == 123) {
                list.set(i, 1000); // set()方法：替换指定索引的元素
            }
        }
        // 打印替换后的集合
        System.out.println("替换后的集合:");
        for (Object obj : list) {
            System.out.println(obj);
        }
    }
}