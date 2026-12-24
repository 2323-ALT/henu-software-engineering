public class S8_3 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(567);
        Thread withdrawThread = new Thread(new WithdrawThread(account), "学生取款线程");
        Thread depositThread = new Thread(new DepositThread(account), "父母存款线程");
        
        withdrawThread.start();
        depositThread.start();
    }
}

class BankAccount {
    private int balance;
    
    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
        System.out.println("初始余额: " + balance + " 元");
    }
    
    public synchronized void withdraw(int amount) throws InterruptedException {
        while (balance < amount) {
            System.out.println("余额不足(" + balance + "元)，等待存款...");
            wait();
        }
        balance -= amount;
        System.out.println("取款 " + amount + " 元，余额: " + balance + " 元");
        notify();
    }
    
    public synchronized void deposit(int amount) throws InterruptedException {
        balance += amount;
        System.out.println("存款 " + amount + " 元，余额: " + balance + " 元");
        notify();
        wait();
    }
    
    public int getBalance() {
        return balance;
    }
}

class WithdrawThread implements Runnable {
    private BankAccount account;
    
    public WithdrawThread(BankAccount account) {
        this.account = account;
    }
    
    @Override
    public void run() {
        try {
            for (int i = 0; i < 5; i++) {
                account.withdraw(500);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class DepositThread implements Runnable {
    private BankAccount account;
    
    public DepositThread(BankAccount account) {
        this.account = account;
    }
    
    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++) {
                account.deposit(2000);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}