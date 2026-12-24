class TV {
    private static int nextId = 1;
    private final int productId;
    private boolean isOn;
    private int volume;
    private int channel;

    public TV() {
        this.productId = nextId++;  //自动分配编号
        this.isOn = false;
        this.volume = 10;  //默认音量10
        this.channel = 1;  //默认频道1
    }

    public void power() {
        isOn = !isOn;
        if(isOn) {
            System.out.println("电视机已开机");
        } else {
            System.out.println("电视机已关机");
        }
    }

    public void volumeUp() {
        if(!isOn) {
            System.out.println("请先开机");
            return;
        }
        if(volume < 100) {
            volume++;
            System.out.println("当前音量为" + volume);
        } else {
            System.out.println("音量已达到最大");
        }
    }

    public void volumeDown() {
        if(!isOn) {
            System.out.println("请先开机");
            return;
        }
        if(volume > 0) {
            volume--;
            System.out.println("当前音量为" + volume);
        } else {
            System.out.println("音量已达到最小");
        }
    }

    public void changeChannel(int newChannel) {
        if(!isOn) {
            System.out.println("请先开机");
            return;
        }
        if(newChannel >= 1 && newChannel <= 20) {
            this.channel = newChannel;
            System.out.println("当前频道为:" + channel);
        } else {
            System.out.println("频道范围需在1-20之间");
        }
    }

    public int getProductId() {
        return productId;
    }

    public static int getNextId() {
        return nextId;
    }

    public void showStatus() {
        System.out.println("电视机状态为:");
        System.out.println("编号:" + productId);
        System.out.println("开关状态为:" + (isOn ? "开机" : "关机"));
        System.out.println("音量为:" + volume);
        System.out.println("频道为:" + channel);
    }
}

public class S3_4 {
    static void main(String[] args) {
        TV tv1 = new TV();
        tv1.power();
        tv1.volumeUp();
        tv1.changeChannel(5);
        tv1.showStatus();

        TV tv2 = new TV();
        tv2.power();
        tv2.volumeDown();
        tv2.changeChannel(10);
        tv2.showStatus();
        System.out.println("下一个待分配的编号是:" + TV.getNextId());
    }
}
