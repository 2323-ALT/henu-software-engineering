/**
 * 实验题目9：自定义异常类
 * 设计一个类，在类中能够处理自定义异常类并测试
 * 练习目标：自定义异常类的使用
 */

// 自定义异常类1：年龄不合法异常（继承 Exception，受检异常）
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// 自定义异常类2：余额不足异常（继承 RuntimeException，非受检异常）
class InsufficientBalanceException extends RuntimeException {
    private double amount;

    public InsufficientBalanceException(String message, double amount) {
        super(message);
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}

// 用户类（演示自定义异常的抛出与捕获）
class User {
    private String name;
    private int age;
    private double balance;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // 设置年龄，若年龄不合法（<0 或 >150），抛出自定义异常
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("年龄不合法：" + age + "，年龄范围应在 0~150 之间！");
        }
        this.age = age;
        System.out.println(name + " 的年龄设置成功：" + age + " 岁");
    }

    // 消费方法，若余额不足，抛出自定义异常
    public void consume(double amount) {
        if (amount > balance) {
            throw new InsufficientBalanceException(
                    "余额不足！当前余额：" + balance + " 元，需要：" + amount + " 元", amount);
        }
        balance -= amount;
        System.out.printf("%s 消费 %.2f 元成功，剩余余额：%.2f 元%n", name, amount, balance);
    }

    public String getName() { return name; }
    public double getBalance() { return balance; }
}

// 主测试类
public class S4_9 {
    public static void main(String[] args) {

        System.out.println("===== 测试自定义受检异常 InvalidAgeException =====");

        User user1 = new User("Alice", 500.0);

        // 正常设置年龄
        try {
            user1.setAge(25);
        } catch (InvalidAgeException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        // 设置非法年龄（负数）
        try {
            user1.setAge(-5);
        } catch (InvalidAgeException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        // 设置非法年龄（超过 150）
        try {
            user1.setAge(200);
        } catch (InvalidAgeException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        System.out.println();
        System.out.println("===== 测试自定义运行时异常 InsufficientBalanceException =====");

        User user2 = new User("Bob", 300.0);

        // 正常消费
        try {
            user2.consume(100.0);
        } catch (InsufficientBalanceException e) {
            System.out.println("捕获异常：" + e.getMessage());
        }

        // 余额不足
        try {
            user2.consume(500.0);
        } catch (InsufficientBalanceException e) {
            System.out.println("捕获异常：" + e.getMessage());
            System.out.printf("本次尝试消费金额：%.2f 元%n", e.getAmount());
        }

        // finally 块演示
        System.out.println();
        System.out.println("===== finally 块演示 =====");
        try {
            user2.consume(-10.0); // 消费负数，也触发余额不足（因为 -10 < 200，不会触发；此处演示 finally）
            System.out.println("消费成功");
        } catch (InsufficientBalanceException e) {
            System.out.println("捕获异常：" + e.getMessage());
        } finally {
            System.out.println("finally 块：无论是否发生异常，都会执行。");
            System.out.printf("%s 当前余额：%.2f 元%n", user2.getName(), user2.getBalance());
        }
    }
}
