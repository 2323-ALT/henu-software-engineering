/**
 * 实验题目4：抽象类 Spaceship
 * 设计抽象类 Spaceship，CargoShip 和 FighterShip 继承并实现抽象方法
 * 练习目标：抽象类的使用
 */

// 抽象类：宇宙飞船
abstract class Spaceship {
    private int engineNum;      // 引擎数量
    private int crewCapacity;   // 乘员容量

    // 构造方法
    public Spaceship(int engineNum, int crewCapacity) {
        this.engineNum = engineNum;
        this.crewCapacity = crewCapacity;
    }

    // Getter 方法
    public int getEngineNum() { return engineNum; }
    public int getCrewCapacity() { return crewCapacity; }

    // 抽象方法：输出飞船基本信息
    public abstract void display();
}

// 货船类
class CargoShip extends Spaceship {

    public CargoShip(int engineNum, int crewCapacity) {
        super(engineNum, crewCapacity);
    }

    @Override
    public void display() {
        System.out.println("=== 货船信息 ===");
        System.out.println("引擎数量：" + getEngineNum());
        System.out.println("乘员容量：" + getCrewCapacity());
    }
}

// 战斗机类
class FighterShip extends Spaceship {

    public FighterShip(int engineNum, int crewCapacity) {
        super(engineNum, crewCapacity);
    }

    @Override
    public void display() {
        System.out.println("=== 战斗机信息 ===");
        System.out.println("引擎数量：" + getEngineNum());
        System.out.println("乘员容量：" + getCrewCapacity());
    }
}

// 主测试类
public class S4_4 {
    public static void main(String[] args) {
        // 创建 CargoShip 对象
        CargoShip cargo = new CargoShip(4, 20);
        // 向上转型：将 CargoShip 引用赋值给 Spaceship 类型
        Spaceship ship1 = cargo;
        ship1.display();

        System.out.println();

        // 创建 FighterShip 对象
        FighterShip fighter = new FighterShip(2, 2);
        // 向上转型：将 FighterShip 引用赋值给 Spaceship 类型
        Spaceship ship2 = fighter;
        ship2.display();

        System.out.println();
        System.out.println("=== 多态演示（数组方式）===");
        Spaceship[] ships = {
            new CargoShip(6, 50),
            new FighterShip(3, 4)
        };
        for (Spaceship s : ships) {
            s.display();
            System.out.println();
        }
    }
}
