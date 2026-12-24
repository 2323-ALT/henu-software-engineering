import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class S8_5 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DigitalClock clock = new DigitalClock();
            clock.setVisible(true);
        });
    }
}

class DigitalClock extends JFrame {
    private JLabel timeLabel;
    private SimpleDateFormat formatter;
    
    public DigitalClock() {
        setTitle("数字时钟");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(timeLabel, BorderLayout.CENTER);
        
        TimeUpdater updater = new TimeUpdater();
        Thread thread = new Thread(updater);
        thread.start();
    }
    
    private class TimeUpdater implements Runnable {
        @Override
        public void run() {
            while (true) {
                Date now = new Date();
                String time = formatter.format(now);
                SwingUtilities.invokeLater(() -> {
                    timeLabel.setText(time);
                });
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}