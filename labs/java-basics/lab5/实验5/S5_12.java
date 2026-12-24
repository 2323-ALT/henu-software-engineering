import java.util.HashSet;
public class S5_12 {
    public static void main(String[] args) {
        HashSet<Person> personSet = new HashSet<>();

        Person p1 = new Person("张三", 20);
        Person p2 = new Person("张三", 25);
        Person p3 = new Person("李四", 22);

        personSet.add(p1);
        personSet.add(p2);
        personSet.add(p3);

        System.out.println("集合元素数量：" + personSet.size());
        System.out.println("集合全部元素：");
        for (Person p : personSet) {
            System.out.println(p);
        }
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return name.equals(person.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

