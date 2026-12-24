public class S8_2 {
    public static void main(String[] args) {
        RaceTrack track = new RaceTrack(50);
        Thread rabbit = new Thread(new Rabbit(track), "兔子");
        Thread turtle = new Thread(new Turtle(track), "乌龟");
        
        rabbit.start();
        turtle.start();
    }
}

class RaceTrack {
    private int totalDistance;
    private boolean finished = false;
    private String winner = "";
    
    public RaceTrack(int distance) {
        this.totalDistance = distance;
    }
    
    public synchronized boolean finish(String name) {
        if (!finished) {
            finished = true;
            winner = name;
            System.out.println("============================");
            System.out.println(name + "到达终点！");
            return true;
        }
        return false;
    }
    
    public boolean isFinished() {
        return finished;
    }
    
    public String getWinner() {
        return winner;
    }
    
    public int getTotalDistance() {
        return totalDistance;
    }
}

class Rabbit implements Runnable {
    private RaceTrack track;
    
    public Rabbit(RaceTrack track) {
        this.track = track;
    }
    
    @Override
    public void run() {
        int currentDistance = 0;
        boolean rested = false;
        while (currentDistance < track.getTotalDistance() && !track.isFinished()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            currentDistance += 1;
            System.out.println("兔子跑了 " + currentDistance + " 米");
            
            if (currentDistance >= 40 && !rested && currentDistance < track.getTotalDistance()) {
                System.out.println("兔子在 40 米处开始休息...");
                rested = true;
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            
            if (currentDistance >= track.getTotalDistance()) {
                track.finish("兔子");
            }
        }
    }
}

class Turtle implements Runnable {
    private RaceTrack track;
    
    public Turtle(RaceTrack track) {
        this.track = track;
    }
    
    @Override
    public void run() {
        int currentDistance = 0;
        while (currentDistance < track.getTotalDistance() && !track.isFinished()) {
            try {
                Thread.sleep(333);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            currentDistance += 1;
            System.out.println("乌龟跑了 " + currentDistance + " 米");
            
            if (currentDistance >= track.getTotalDistance()) {
                track.finish("乌龟");
            }
        }
    }
}