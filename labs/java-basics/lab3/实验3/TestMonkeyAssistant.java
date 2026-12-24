class MonkeyAssistant {
    private String name;
    private int age;
    private double weight;
    private String hobby;
    private double temperature;

    // 1. 无参构造方法（默认构造，用于assistant1）
    public MonkeyAssistant() {
        this.temperature = 0.0;
    }

    // 2. 带参构造方法：接收名字、年龄、体重，温度默认0.0
    public MonkeyAssistant(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.temperature = 0.0;
    }

    // 3. climbTree()：打印爬树行为
    public void climbTree() {
        System.out.println("Monkey " + name + " is climbing a tree.");
    }

    // 4. printDetails()：打印猴子的详细信息
    public void printDetails() {
        System.out.println("猴子信息：");
        System.out.println("名字：" + name);
        System.out.println("年龄：" + age + " 岁");
        System.out.println("体重：" + weight + " kg");
        System.out.println("爱好：" + hobby);
//        System.out.println("当前温度：" + temperature + " ℃");
    }

    // 5. setTemperature()：设置当前温度
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    // 6. 摄氏度转华氏度（double参数）：公式 F = C * 1.8 + 32
    public double celsiusToFahrenheit(double celsius) {
        return celsius * 1.8 + 32;
    }

    // 7. 摄氏度转华氏度（int参数，方法重载）
    public double celsiusToFahrenheit(int celsius) {
        return celsius * 1.8 + 32;
    }

    // 8. 华氏度转摄氏度（double参数）：公式 C = (F - 32) / 1.8
    public double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    // 9. 华氏度转摄氏度（int参数，方法重载）
    public double fahrenheitToCelsius(int fahrenheit) {
        return (fahrenheit - 32) / 1.8;
    }

    // 为了给assistant1设置名字、年龄等，补充setter方法
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }
}

public class TestMonkeyAssistant {
    public static void main(String[] args) {
        // 1. 创建assistant1：无参构造，手动补充属性
        MonkeyAssistant assistant1 = new MonkeyAssistant();
        assistant1.setName("悟空");
        assistant1.setAge(5);
        assistant1.setWeight(15.5);
        assistant1.setHobby("吃桃子");
//        assistant1.setTemperature(25.0);

        // 2. 创建assistant2:带参构造
        MonkeyAssistant assistant2 = new MonkeyAssistant("皮皮", 2, 48.0);
        assistant2.setHobby("爬树");
//        assistant2.setTemperature(30.0);

        // 3. 调用printDetails()，打印详细信息
        System.out.println("=== assistant1 详细信息 ===");
        assistant1.printDetails();
        System.out.println("\n=== assistant2 详细信息 ===");
        assistant2.printDetails();

        // 4. 调用climbTree()方法
        System.out.println("\n=== 爬树行为 ===");
        assistant1.climbTree();
        assistant2.climbTree();

        // 5. 温度转换测试
        System.out.println("\n=== 温度转换测试 ===");
        // 摄氏度转华氏度
        double c1 = 25.0;
        double f1 = assistant1.celsiusToFahrenheit(c1);
        System.out.println(c1 + " ℃ 转换为华氏度：" + f1 + " ℉");

        int c2 = 30;
        double f2 = assistant2.celsiusToFahrenheit(c2);
        System.out.println(c2 + " ℃ 转换为华氏度：" + f2 + " ℉");

        // 华氏度转摄氏度
        double f3 = 77.0;
        double c3 = assistant1.fahrenheitToCelsius(f3);
        System.out.println(f3 + " ℉ 转换为摄氏度：" + c3 + " ℃");

        int f4 = 86;
        double c4 = assistant2.fahrenheitToCelsius(f4);
        System.out.println(f4 + " ℉ 转换为摄氏度：" + c4 + " ℃");
    }
}