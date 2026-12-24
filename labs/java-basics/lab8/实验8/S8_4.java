public class S8_4 {
    public static void main(String[] args) {
        PrintController controller = new PrintController();
        Thread numberThread = new Thread(new NumberPrinter(controller), "数字线程");
        Thread letterThread = new Thread(new LetterPrinter(controller), "字母线程");
        
        numberThread.start();
        letterThread.start();
    }
}

class PrintController {
    private boolean numberTurn = true;
    
    public synchronized void printNumbers(int num1, int num2) throws InterruptedException {
        while (!numberTurn) {
            wait();
        }
        System.out.print(num1 + "，" + num2 + "，");
        numberTurn = false;
        notify();
    }
    
    public synchronized void printLetters(char letter1, char letter2) throws InterruptedException {
        while (numberTurn) {
            wait();
        }
        System.out.print(letter1 + "，" + letter2 + "，");
        numberTurn = true;
        notify();
    }
}

class NumberPrinter implements Runnable {
    private PrintController controller;
    
    public NumberPrinter(PrintController controller) {
        this.controller = controller;
    }
    
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 26; i += 2) {
                controller.printNumbers(i, i + 1);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

class LetterPrinter implements Runnable {
    private PrintController controller;
    
    public LetterPrinter(PrintController controller) {
        this.controller = controller;
    }
    
    @Override
    public void run() {
        try {
            for (char c = 'A'; c <= 'Z'; c += 2) {
                controller.printLetters(c, (char)(c + 1));
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}