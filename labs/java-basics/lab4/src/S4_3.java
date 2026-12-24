/**
 * 实验题目3：会员薪资管理
 * 兼职会员继承会员类，实现工作人员接口
 * 练习目标：接口与继承的综合应用
 */

// 工作人员接口
interface Staff {
    // 获取工资（由实现类自定义）
    double getSalary();
    // 显示工作信息
    void showWorkInfo();
}

// 会员类
class Member {
    private String name;
    private static final double MONTHLY_FEE = 1500.0; // 每月会费

    public Member(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public double getMonthlyFee() {
        return MONTHLY_FEE;
    }

    public void showMemberInfo() {
        System.out.println("会员姓名：" + name);
        System.out.printf("每月会费：%.2f 元%n", MONTHLY_FEE);
    }
}

// 兼职员工类：继承会员类，同时实现工作人员接口
class PartTimeEmployee extends Member implements Staff {
    private double salary; // 每月工资（随机生成，1000~3000）

    public PartTimeEmployee(String name) {
        super(name);
        // 随机生成工资，范围 1000~3000
        this.salary = 1000 + Math.random() * 2000;
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void showWorkInfo() {
        System.out.printf("工资收入：%.2f 元%n", salary);
    }

    // 计算净收入（工资 - 会费）
    public void showNetIncome() {
        double netIncome = salary - getMonthlyFee();
        System.out.printf("净收入（工资 - 会费）：%.2f 元%n", netIncome);
        if (netIncome < 0) {
            System.out.println("加油干吧！");
        } else {
            System.out.printf("本月实际收入：%.2f 元%n", netIncome);
        }
    }
}

// 主测试类
public class S4_3 {
    public static void main(String[] args) {
        System.out.println("===== 兼职员工1 =====");
        PartTimeEmployee emp1 = new PartTimeEmployee("张三");
        emp1.showMemberInfo();
        emp1.showWorkInfo();
        emp1.showNetIncome();

        System.out.println();
        System.out.println("===== 兼职员工2 =====");
        PartTimeEmployee emp2 = new PartTimeEmployee("李四");
        emp2.showMemberInfo();
        emp2.showWorkInfo();
        emp2.showNetIncome();

        System.out.println();
        System.out.println("===== 兼职员工3（低工资情况演示）=====");
        // 手动设置一个低工资员工，演示工资不足以支付会费的情况
        PartTimeEmployee emp3 = new PartTimeEmployee("王五") {
            // 匿名子类，重写getSalary返回低工资
        };
        // 用反射或直接构造不方便，这里直接创建并强制演示
        // 下面单独演示低工资场景
        System.out.println("（低工资场景：工资 800 元）");
        double lowSalary = 800.0;
        double fee = 1500.0;
        double net = lowSalary - fee;
        System.out.printf("工资收入：%.2f 元%n", lowSalary);
        System.out.printf("每月会费：%.2f 元%n", fee);
        System.out.printf("净收入（工资 - 会费）：%.2f 元%n", net);
        if (net < 0) {
            System.out.println("加油干吧！");
        }
    }
}
