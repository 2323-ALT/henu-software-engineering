/**
 * 实验题目1：创建 Animal 类，定义 Monkey 子类继承 Animal 类，重写部分方法。
 * 练习目标：类的继承和方法重写
 */

// Animal 父类
class Animal {
    private String name;
    private int age;
    private String species;
    private String habitat;

    // 带参构造方法
    public Animal(String name, int age, String species, String habitat) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.habitat = habitat;
    }

    // Getter 方法
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSpecies() { return species; }
    public String getHabitat() { return habitat; }

    // 发出声音
    public void makeSound() {
        System.out.println("The " + species + " makes a sound.");
    }

    // 显示基本信息
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Species: " + species);
        System.out.println("Habitat: " + habitat);
    }

    // 吃东西
    public void eat() {
        System.out.println("The " + species + " is eating.");
    }
}

// Monkey 子类，继承 Animal
class Monkey extends Animal {
    private String hobby;
    private double weight;

    // 带参构造方法，使用 super 调用父类构造方法
    public Monkey(String name, int age, String species, String habitat, String hobby, double weight) {
        super(name, age, species, habitat);
        this.hobby = hobby;
        this.weight = weight;
    }

    // 重写 makeSound() 方法
    @Override
    public void makeSound() {
        System.out.println("The monkey says 'Ooh ooh ah ah'.");
    }

    // 重写 eat() 方法
    @Override
    public void eat() {
        System.out.println("The monkey is eating bananas.");
    }

    // 猴子爬树
    public void climbTree() {
        System.out.println("The monkey " + getName() + " is climbing a tree.");
    }

    // 重写 displayInfo()，显示猴子详细信息
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Hobby: " + hobby);
        System.out.println("Weight: " + weight + " kg");
    }
}

// 主测试类
public class S4_1 {
    public static void main(String[] args) {
        // 创建 Animal 对象
        Animal animal = new Animal("Leo", 5, "Lion", "Savanna");
        System.out.println("=== Animal Info ===");
        animal.displayInfo();
        animal.makeSound();
        animal.eat();

        System.out.println();

        // 创建 Monkey 对象
        Monkey monkey = new Monkey("Koko", 3, "Monkey", "Rainforest", "Climbing", 8.5);
        System.out.println("=== Monkey Info ===");
        monkey.displayInfo();
        monkey.makeSound();
        monkey.eat();
        monkey.climbTree();
    }
}
