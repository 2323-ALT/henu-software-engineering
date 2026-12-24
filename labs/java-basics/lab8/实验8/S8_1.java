public class S8_1 {
    public static void main(String[] args) {
        TicketSeller seller = new TicketSeller();
        Thread window1 = new Thread(seller, "窗口1");
        Thread window2 = new Thread(seller, "窗口2");
        Thread window3 = new Thread(seller, "窗口3");
        Thread window4 = new Thread(seller, "窗口4");
        Thread window5 = new Thread(seller, "窗口5");
        
        window1.start();
        window2.start();
        window3.start();
        window4.start();
        window5.start();
    }
}

class TicketSeller implements Runnable {
    private int tickets = 138;
    
    @Override
    public void run() {
        while (tickets > 0) {
            synchronized (this) {
                if (tickets > 0) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.out.println(Thread.currentThread().getName() + "售出第" + tickets + "张票");
                    tickets--;
                }
            }
        }
    }
}