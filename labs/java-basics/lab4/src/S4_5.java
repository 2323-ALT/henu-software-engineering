/**
 * 实验题目5：员工和经理多态涨工资
 * 员工每次涨 10%，经理每次涨 20%，利用多态实现
 * 练习目标：多态的运用
 */

// 员工类
class Employee {
    private String name;    // 姓名
    private int age;        // 年龄
    private String id;      // 工号
    private double salary;  // 工资
    private int workYears;  // 工龄

    public Employee(String name, int age, String id, double salary, int workYears) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.salary = salary;
        this.workYears = workYears;
    }

    // Getter / Setter
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getId() { return id; }
    public double getSalary() { return salary; }
    public int getWorkYears() { return workYears; }
    public void setSalary(double salary) { this.salary = salary; }

    // 涨工资方法（员工涨 10%）
    public void raiseSalary() {
        salary *= 1.10;
        System.out.printf("%s（员工）工资上涨 10%%，涨后工资：%.2f 元%n", name, salary);
    }

    // 显示信息
    public void displayInfo() {
        System.out.printf("姓名：%s | 年龄：%d | 工号：%s | 工资：%.2f | 工龄：%d 年%n",
                name, age, id, salary, workYears);
    }
}

// 经理类，继承员工类
class Manager extends Employee {

    public Manager(String name, int age, String id, double salary, int workYears) {
        super(name, age, id, salary, workYears);
    }

    // 重写涨工资方法（经理涨 20%）
    @Override
    public void raiseSalary() {
        setSalary(getSalary() * 1.20);
        System.out.printf("%s（经理）工资上涨 20%%，涨后工资：%.2f 元%n", getName(), getSalary());
    }

    @Override
    public void displayInfo() {
        System.out.print("[经理] ");
        super.displayInfo();
    }
}

// 主测试类
public class S4_5 {
    public static void main(String[] args) {
        // 创建员工和经理对象
        Employee emp1 = new Employee("张三", 28, "E001", 5000.0, 3);
        Employee emp2 = new Employee("李四", 32, "E002", 6000.0, 5);
        Manager mgr1 = new Manager("王五", 40, "M001", 12000.0, 10);
        Manager mgr2 = new Manager("赵六", 45, "M002", 15000.0, 15);

        // 使用多态：Employee 数组同时存放员工和经理
        Employee[] staff = {emp1, emp2, mgr1, mgr2};

        System.out.println("===== 涨工资前 =====");
        for (Employee e : staff) {
            e.displayInfo();
        }

        System.out.println();
        System.out.println("===== 开始涨工资（多态调用）=====");
        for (Employee e : staff) {
            e.raiseSalary(); // 多态：员工调用员工版，经理调用经理版
        }

        System.out.println();
        System.out.println("===== 涨工资后 =====");
        for (Employee e : staff) {
            e.displayInfo();
        }
    }
}
