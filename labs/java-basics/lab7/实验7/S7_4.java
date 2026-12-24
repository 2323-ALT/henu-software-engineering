import java.io.*;
import java.util.*;

class Student implements Comparable<Student> {
    private String name;
    private int score;
    
    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
    
    public String getName() {
        return name;
    }
    
    public int getScore() {
        return score;
    }
    
    @Override
    public int compareTo(Student other) {
        return Integer.compare(other.score, this.score);
    }
    
    @Override
    public String toString() {
        return name + "," + score;
    }
}

public class S7_4 {
    public static void main(String[] args) {
        String filePath = "students.txt";
        
        writeKeyboardInput(filePath);
        readFileContent(filePath);
        appendStudentInfo(filePath);
        readFileContent(filePath);
    }
    
    public static void writeKeyboardInput(String filePath) {
        Scanner scanner = new Scanner(System.in);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            System.out.println("请输入内容（输入exit结束）：");
            String line;
            while (!(line = scanner.nextLine()).equals("exit")) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        scanner.close();
    }
    
    public static void readFileContent(String filePath) {
        System.out.println("\n文件内容：");
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void appendStudentInfo(String filePath) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        
        System.out.println("\n请输入5个学生信息（姓名,成绩）：");
        for (int i = 0; i < 5; i++) {
            System.out.print("学生" + (i + 1) + ": ");
            String input = scanner.nextLine();
            String[] parts = input.split(",");
            if (parts.length == 2) {
                String name = parts[0].trim();
                int score = Integer.parseInt(parts[1].trim());
                students.add(new Student(name, score));
            }
        }
        
        Collections.sort(students);
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            bw.newLine();
            bw.write("---学生成绩排名（从高到低）---");
            bw.newLine();
            for (Student student : students) {
                bw.write(student.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        scanner.close();
    }
}