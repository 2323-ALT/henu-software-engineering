import java.util.ArrayList;
import java.util.List;

class Account {
    private Account currentAccount;
    private String userName;
    private double balance;
    private String password;

    // 构造方法
    public Account(String currentAccount, String userName, double balance, String password) {
        this.currentAccount = null;
        this.userName = userName;
        this.balance = balance;
        this.password = password;
    }
    // getter和setter方法
    public Account getAccountNumber() {
        return currentAccount;
        }
        public String getUserName() {
            return userName;
        }

        public double getBalance() {
            return balance;
        }

        public String getPassword() {
            return password;
        }

        // 存款方法
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("存款成功！当前余额：" + balance);
            } else {
                System.out.println("存款金额必须大于0！");
            }
        }

        // 取款方法
        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("取款金额必须大于0！");
            } else if (amount > balance) {
                System.out.println("余额不足！当前余额：" + balance);
            } else {
                balance -= amount;
                System.out.println("取款成功！当前余额：" + balance);
            }
        }
    }

class ATM {
    private List<Account> accountList;
    private Account currentLoginAccount;
    //初始化账户列表
    public ATM() {
        accountList = new ArrayList<>();
        currentLoginAccount = null;
    }

    public void addAccount(Account account) {
        accountList.add(account);
    }

    //登录方法
    public boolean login(String accountNumber, String password) {
        for (Account acc : accountList) {
            if (acc.getAccountNumber().equals(accountNumber) && acc.getPassword().equals(password)) {
                currentLoginAccount = acc;
                System.out.println("登录成功" + acc.getUserName());
                return true;
            }
        }

        System.out.println("账号或密码错误,登录失败");
        currentLoginAccount = null;
        return false;
    }
    //存款方法
    public void deposit(double amount) {
        if(currentLoginAccount == null) {
            System.out.println("请先登录账户");
            return;
        }
        currentLoginAccount.deposit(amount);
    }

    //取款方法
    public void withdraw(double amount) {
        if(currentLoginAccount == null) {
            System.out.println("请先登录账户");
            return;
        }
        currentLoginAccount.deposit(amount);
    }

    //退出登录方法
    public void logout() {
        if(currentLoginAccount != null) {
            System.out.println("已退出登录");
            currentLoginAccount = null;
        }
    }
}

public class S3_6 {
    static void main(String[] args) {
                // 1. 创建ATM对象
                ATM atm = new ATM();

                // 2. 创建账户并添加到ATM
                Account acc1 = new Account("62220001", "张三", 1000.0, "123456");
                Account acc2 = new Account("62220002", "李四", 5000.0, "abcdef");
                atm.addAccount(acc1);
                atm.addAccount(acc2);

                // 3. 测试登录（错误密码）
                System.out.println("=== 测试登录（错误密码）===");
                atm.login("62220001", "111111");

                // 4. 测试登录（正确密码）
                System.out.println("\n=== 测试登录（正确密码）===");
                atm.login("62220001", "123456");

                // 5. 测试存款
                System.out.println("\n=== 测试存款 ===");
                atm.deposit(500);

                // 6. 测试取款（余额不足）
                System.out.println("\n=== 测试取款（余额不足）===");
                atm.withdraw(2000);

                // 7. 测试取款（正常取款）
                System.out.println("\n=== 测试取款（正常取款）===");
                atm.withdraw(800);

                // 8. 测试退出登录后操作
                System.out.println("\n=== 测试退出登录后操作 ===");
                atm.logout();
                atm.deposit(100);
            }
    }




